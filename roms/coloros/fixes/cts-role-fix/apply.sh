#!/system/bin/sh
# Apply the CTS role fix to the V2_FINAL vendor tree.
# Run ON DEVICE (adb root) after pushing this directory:
#   adb push roms/coloros/fixes/cts-role-fix /data/local/tmp/cts-role-fix
#   adb shell sh /data/local/tmp/cts-role-fix/apply.sh
#
# The tree lives on the host userdata, so this only works when the base OS
# (shared /data) is booted -- not inside a separate-userdata DSU.
set -e

SRC=$(dirname "$0")
TREE=/data/DNA/DNA_V2_FINAL/vendor
BACKUP=/data/DNA/v2_work/cts-fix-v4-backup-2026-11-04

if [ ! -d "$TREE" ]; then
    echo "ERROR: $TREE not found. Boot the base OS (shared /data) first." >&2
    exit 1
fi
if [ ! -f "$SRC/starlight-cts.sh" ]; then
    echo "ERROR: $SRC/starlight-cts.sh missing; push the whole fix dir." >&2
    exit 1
fi

mkdir -p "$BACKUP"
for f in bin/starlight-cts.sh etc/init/starlight-cts.rc; do
    if [ -f "$TREE/$f" ]; then
        cp -a "$TREE/$f" "$BACKUP/$(echo "$f" | tr / _)"
    fi
done

cp "$SRC/starlight-cts.sh" "$TREE/bin/starlight-cts.sh"
cp "$SRC/starlight-cts.rc" "$TREE/etc/init/starlight-cts.rc"

chown root:root "$TREE/bin/starlight-cts.sh" "$TREE/etc/init/starlight-cts.rc"
chmod 0755 "$TREE/bin/starlight-cts.sh"
chmod 0644 "$TREE/etc/init/starlight-cts.rc"
chcon u:object_r:vendor_qti_init_shell_exec:s0 "$TREE/bin/starlight-cts.sh"
chcon u:object_r:vendor_configs_file:s0 "$TREE/etc/init/starlight-cts.rc"

sh -n "$TREE/bin/starlight-cts.sh"
echo "OK  $TREE/bin/starlight-cts.sh"
ls -lZ "$TREE/bin/starlight-cts.sh" "$TREE/etc/init/starlight-cts.rc"
md5sum "$TREE/bin/starlight-cts.sh" "$TREE/etc/init/starlight-cts.rc"
echo "Backup: $BACKUP"
