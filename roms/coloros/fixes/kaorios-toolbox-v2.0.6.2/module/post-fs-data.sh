#!/system/bin/sh
# =============================================================================
# Starlight Integrity (Kaorios Toolbox 2.0.6.2) — post-fs-data.sh
#
# WHY THIS EXISTS
# ---------------
# KernelSU Next delegates module `system/` mounting to a metamodule
# (meta-overlayfs). On this device:
#
#     /data/adb/ksud module metamodule  ->  Error: Unsupported
#
# so a module's system/ folder is never overlaid onto /system automatically.
# However, overlayfs with an EROFS lowerdir works fine on this kernel, so this
# script performs the overlay itself, before zygote starts, which is exactly
# when the framework hooks have to be in place.
#
# NAMESPACE
# ---------
# The mount must happen in init's mount namespace, otherwise zygote/system_server
# (which are forked from init) will not see the patched files. When run from
# the KernelSU manager's root shell the script may be in a different namespace,
# so we re-execute ourselves inside init's namespace via nsenter.
# =============================================================================

MODDIR=${0%/*}
MODDIR=$(cd "$MODDIR" && pwd)

WORK="/data/adb/starlight_integrity"
UPPER="$WORK/upper"
WORKDIR="$WORK/work"

log() { echo "[StarlightIntegrity] $1"; }

log "module v2.0.6.2 (Kaorios Toolbox) starting"

# ---------------------------------------------------------------------------
# Re-exec inside init's mount namespace when we are not in it.
# ---------------------------------------------------------------------------
INIT_NS=$(readlink /proc/1/ns/mnt 2>/dev/null)
SELF_NS=$(readlink /proc/self/ns/mnt 2>/dev/null)

if [ -n "$INIT_NS" ] && [ "$INIT_NS" != "$SELF_NS" ]; then
  if command -v nsenter >/dev/null 2>&1; then
    log "re-executing in init mount namespace ($SELF_NS -> $INIT_NS)"
    exec nsenter -t 1 -m -- /system/bin/sh "$0" "$@" || log "nsenter exec failed"
  else
    log "WARNING: not in init namespace and nsenter unavailable"
  fi
fi

# ---------------------------------------------------------------------------
# Only run once. If the overlay is already there, nothing to do.
# ---------------------------------------------------------------------------
if grep -q " $WORK/upper " /proc/mounts 2>/dev/null; then
  log "overlay already mounted, skipping"
  exit 0
fi

# A previous manual test can leave a stale overlay stacked on /system, which
# shadows the real one and breaks directory listings. Drop any leftovers first.
if grep -q " /system " /proc/mounts 2>/dev/null && grep " /system " /proc/mounts | grep -q "overlay"; then
  _n=$(grep -c " /system " /proc/mounts)
  log "cleaning $_n stale overlay(s) on /system"
  for _i in 1 2 3 4; do
    umount -l /system 2>/dev/null
    grep -q " /system " /proc/mounts || break
  done
fi

# ---------------------------------------------------------------------------
# Boot-property spoofing — must be done before zygote starts so the
# attestation client and FBE see the spoofed values from the start.
# ---------------------------------------------------------------------------
# shellcheck source=/dev/null
[ -f "$MODDIR/props.sh" ] && . "$MODDIR/props.sh"

_resetprop=$(find /data/adb -name "resetprop" 2>/dev/null | head -n 1)
_resetprop_mode=""
if [ -z "$_resetprop" ] && [ -x "$MODDIR/system/bin/kaorihelper" ]; then
  _resetprop="$MODDIR/system/bin/kaorihelper"
  _resetprop_mode="--init"
fi
[ -z "$_resetprop" ] && _resetprop=resetprop

for item in $STARLIGHT_INTEGRITY_PROPS; do
  _key="${item%%=*}"
  _val="${item#*=}"
  if [ "$_resetprop_mode" = "--init" ]; then
    "$_resetprop" --init "$_key" "$_val" 2>/dev/null
  else
    "$_resetprop" "$_key" "$_val" 2>/dev/null
  fi
done
log "boot properties applied (pre-zygote)"
# ---------------------------------------------------------------------------
# Starlight guard: never let SELinux be forced to enforcing.
#
# The AlwaysStrong/TrickyStore module does
#     resetprop_if_diff ro.boot.selinux enforcing
# but Starlight ColorOS 17 on sweetin cannot boot enforcing (missing vendor
# sepolicy allow rules -> system_server restart -> the device lands in
# recovery). See roms/coloros/fixes/selinux-enforcing.
#
# We keep the keybox / hardware attestation but force the prop back to
# permissive so the phone stays bootable.
# ---------------------------------------------------------------------------
if [ "$(getprop ro.boot.selinux)" = "enforcing" ]; then
  log "forcing ro.boot.selinux=permissive (this ROM cannot boot enforcing)"
  "$_resetprop" ro.boot.selinux permissive 2>/dev/null
fi

# ---------------------------------------------------------------------------
# Build the upper layer from the module's system/ tree.
# ---------------------------------------------------------------------------
if [ ! -d "$MODDIR/system" ]; then
  log "no system/ dir in module, nothing to mount"
  exit 0
fi

rm -rf "$WORK" 2>/dev/null
# The upper layer is rebuilt from the module on every boot. Removing the old
# tree avoids stale files (and stale 0000 modes from older installs) surviving
# into the new overlay.
rm -rf "$UPPER" 2>/dev/null
mkdir -p "$UPPER" "$WORKDIR" || { log "cannot create $WORK"; exit 1; }

# ---------------------------------------------------------------------------
# Overlay content selection.
#
# The framework.jar / services.jar overlay is controlled by the marker file
# "enable_framework_overlay". It is shipped enabled: the Kaorios hooks live in
# those jars, so nothing works without them. Remove the marker to boot with
# stock jars (toolbox app, libs and props only).
# ---------------------------------------------------------------------------
if [ -f "$MODDIR/enable_framework_overlay" ]; then
  log "framework overlay ENABLED (framework.jar + services.jar included)"
  cp -a "$MODDIR/system/." "$UPPER/" 2>/dev/null
  cp -a "$MODDIR/system/framework/framework.jar" "$UPPER/framework/" 2>/dev/null
  cp -a "$MODDIR/system/framework/services.jar" "$UPPER/framework/" 2>/dev/null
else
  log "framework overlay DISABLED (toolbox app + libs + perms only)"
  for d in etc lib lib64 priv-app bin; do
    [ -d "$MODDIR/system/$d" ] && cp -a "$MODDIR/system/$d" "$UPPER/" 2>/dev/null
  done
fi

if [ ! -d "$UPPER/priv-app" ]; then
  log "ERROR: nothing to overlay"
  exit 1
fi

# The upper layer lives under /data, so it inherits adb_data_file labels.
# framework.jar / services.jar / priv-app / libs must be system_file or the
# platform refuses to load them (privapp whitelist check, ART verification).
chcon -R u:object_r:system_file:s0 "$UPPER" 2>/dev/null

# The privapp-permissions XML must be world-readable or PackageManager
# silently ignores it and the toolbox gets no privileged permissions.
chmod -R a+rX "$UPPER" 2>/dev/null
chmod 0644 "$UPPER/etc/permissions/com.kousei.kaorios.xml" 2>/dev/null
chmod 0644 "$UPPER/priv-app/KaoriosToolbox/KaoriosToolbox.apk" 2>/dev/null
chmod 0644 "$UPPER/framework/framework.jar" "$UPPER/framework/services.jar" 2>/dev/null
chmod 0755 "$UPPER/bin/"* 2>/dev/null
chmod 0644 "$UPPER/lib64/"*.so "$UPPER/lib/"*.so 2>/dev/null
chcon -R u:object_r:system_file:s0 "$UPPER" 2>/dev/null

# ---------------------------------------------------------------------------
# Mount the overlay over /system.
# ---------------------------------------------------------------------------
if ! mount -t overlay overlay \
      -o lowerdir=/system,upperdir="$UPPER",workdir="$WORKDIR" \
      /system 2>/dev/null; then
  log "overlay mount over /system failed"
  exit 1
fi

log "overlay mounted over /system"
log "  framework.jar = $(sha256sum /system/framework/framework.jar 2>/dev/null | cut -c1-16)"
log "  services.jar  = $(sha256sum /system/framework/services.jar 2>/dev/null | cut -c1-16)"
log "  toolbox apk   = $([ -f /system/priv-app/KaoriosToolbox/KaoriosToolbox.apk ] && echo present || echo MISSING)"
log "  libkaoripif   = $([ -f /system/lib64/libkaoripif.so ] && echo present || echo MISSING)"

# Sanity guard: if the patched jars are not readable under the overlay the
# boot would fail (system_server never starts -> device lands in recovery).
if [ -f "$UPPER/framework/framework.jar" ]; then
  if [ ! -r /system/framework/framework.jar ] || [ ! -r /system/framework/services.jar ]; then
    log "ERROR: patched jars not readable under the overlay - unmounting to keep the device bootable"
    umount -l /system 2>/dev/null
    exit 1
  fi
fi

exit 0
