#!/system/bin/sh
# bootpaths.sh — shared bootanimation target discovery.
#
# ColorOS / realme UI / OxygenOS / OPPO / OnePlus / AOSP ROMs keep the boot
# animation in different partitions. This helper finds every zip the running
# ROM actually ships so ctl.sh and post-fs-data.sh can bind all of them.
#
# Sourced by ctl.sh and post-fs-data.sh; contains functions only.

BOOT_DIR_CANDIDATES="
/my_product/media/bootanimation
/my_product/media
/my_product/etc/bootanimation
/my_product/etc
/oppo_product/media/bootanimation
/oppo_product/media
/oppo_product/etc/bootanimation
/oppo_product/etc
/my_heytap/media/bootanimation
/my_heytap/media
/my_heytap/etc/bootanimation
/my_heytap/etc
/product/media/bootanimation
/product/media
/product/etc/bootanimation
/product/etc
/system/product/media/bootanimation
/system/product/media
/system/product/etc/bootanimation
/system_ext/media/bootanimation
/system_ext/media
/system_ext/etc/bootanimation
/system/media/theme/default
/system/media/theme
/system/media/bootanimation
/system/media
/system/etc/media
/system/etc/bootanimation
/system/etc
/vendor/media/bootanimation
/vendor/media
/vendor/etc/bootanimation
/vendor/etc
/odm/media/bootanimation
/odm/media
/odm/etc/bootanimation
/odm/etc
/oem/media/bootanimation
/oem/media
/oem/etc/bootanimation
/oem/etc
/custom/media/bootanimation
/custom/media
/custom/etc/bootanimation
/custom/etc
/apex/com.android.bootanimation/etc
/data/local
/data/system/theme
/data/system/theme/bootanimation
/data/oplus/os/bootanimation
/data/oplus/os
"

# Print one existing target path per line. If the ROM has no bootanimation
# zip at all, fall back to the standard writable /data/local override.
boot_detect_targets() {
  _bp_found=0
  _bp_seen=""
  boot_detect_emit() {
    _bp_p=$1
    case " $_bp_seen " in *" $_bp_p "*) return 0 ;; esac
    _bp_seen="$_bp_seen $_bp_p"
    printf '%s\n' "$_bp_p"
    _bp_found=1
  }
  for _bp_d in $BOOT_DIR_CANDIDATES; do
    [ -d "$_bp_d" ] || continue
    for _bp_z in bootanimation.zip bootanimation-dark.zip rbootanimation.zip; do
      _bp_p="$_bp_d/$_bp_z"
      if [ -f "$_bp_p" ] || [ -L "$_bp_p" ]; then
        boot_detect_emit "$_bp_p"
      fi
    done
  done
  _bp_prop=$(getprop ro.product.bootanim.file 2>/dev/null)
  if [ -n "$_bp_prop" ]; then
    case "$_bp_prop" in
      /*) [ -f "$_bp_prop" ] && boot_detect_emit "$_bp_prop" ;;
      */*|..*) ;;
      *)
        for _bp_d in /product/media /system/media /oem/media /my_product/media /oppo_product/media /my_heytap/media; do
          _bp_p="$_bp_d/$_bp_prop"
          if [ -f "$_bp_p" ] || [ -L "$_bp_p" ]; then
            boot_detect_emit "$_bp_p"
          fi
        done
        ;;
    esac
  fi
  if [ "$_bp_found" = "0" ]; then
    printf '%s\n' /data/local/bootanimation.zip
  fi
}

# Map a target filename to the matching source zip in a variant directory.
# rbootanimation.zip prefers its own file, otherwise reuses the boot zip.
boot_source_for() {
  _bp_t=$1
  _bp_sdir=$2
  case "$(basename "$_bp_t")" in
    rbootanimation.zip)
      if [ -f "$_bp_sdir/rbootanimation.zip" ]; then
        printf '%s\n' "$_bp_sdir/rbootanimation.zip"
      else
        printf '%s\n' "$_bp_sdir/bootanimation.zip"
      fi
      ;;
    *)
      printf '%s\n' "$_bp_sdir/bootanimation.zip"
      ;;
  esac
}

# Path relative to / for Mountify mirroring (empty for /data/local).
boot_target_rel() {
  printf '%s\n' "${1#/}"
}

# Full module path that mirrors a live partition target.
# /system/x -> $MODDIR/system/x; /my_product/x -> $MODDIR/my_product/x.
boot_target_modpath() {
  case "$1" in
    /data/local/*) return 1 ;;
    /system/*) printf '%s\n' "$MODDIR/system/${1#/system/}" ;;
    /*) printf '%s\n' "$MODDIR/${1#/}" ;;
    *) return 1 ;;
  esac
}
