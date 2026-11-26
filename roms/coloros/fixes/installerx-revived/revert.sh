#!/system/bin/sh
# Revert InstallerX integration on the v2 work tree (device-side, no reboot).
# Run as root in adb shell:  sh revert.sh
set -e
T=/data/DNA/DNA_V2_FINAL
B=/data/DNA/v2_work/installerx-backup-2026-11-02
C=$T/config

echo "== 1. remove InstallerX files"
rm -rf "$T/system/system/priv-app/InstallerX"
rm -f  "$T/system/system/etc/permissions/privapp-permissions-com.rosan.installer.x.revived.xml"
rm -f  "$T/system/system/etc/sysconfig/installerx-hiddenapi-allowlist.xml"

echo "== 2. restore stock installer"
[ -d "$B/OppoPackageInstaller" ] || { echo "backup missing: $B/OppoPackageInstaller"; exit 1; }
rm -rf "$T/system_ext/priv-app/OppoPackageInstaller"
cp -a "$B/OppoPackageInstaller" "$T/system_ext/priv-app/"
chown -R 0:0 "$T/system_ext/priv-app/OppoPackageInstaller"
chcon -R u:object_r:system_file:s0 "$T/system_ext/priv-app/OppoPackageInstaller" 2>/dev/null || true

echo "== 3. restore configs"
cp -a "$B/system_fs_config.bak" "$C/system_fs_config"
cp -a "$B/system_file_contexts.bak" "$C/system_file_contexts"
# system_ext configs were only pruned (5 lines each); re-add them from the pristine donor list
cat >> "$C/system_ext_fs_config" <<'EOF'
system_ext/priv-app/OppoPackageInstaller 0 0 0755
system_ext/priv-app/OppoPackageInstaller/OppoPackageInstaller.apk 0 0 0644
system_ext/priv-app/OppoPackageInstaller/oat 0 0 0755
system_ext/priv-app/OppoPackageInstaller/oat/arm64 0 0 0755
system_ext/priv-app/OppoPackageInstaller/oat/arm64/OppoPackageInstaller.vdex 0 0 0644
EOF
cat >> "$C/system_ext_file_contexts" <<'EOF'
/system_ext/priv-app/OppoPackageInstaller u:object_r:system_file:s0
/system_ext/priv-app/OppoPackageInstaller/OppoPackageInstaller.apk u:object_r:system_file:s0
/system_ext/priv-app/OppoPackageInstaller/oat u:object_r:system_file:s0
/system_ext/priv-app/OppoPackageInstaller/oat/arm64 u:object_r:system_file:s0
/system_ext/priv-app/OppoPackageInstaller/oat/arm64/OppoPackageInstaller.vdex u:object_r:system_file:s0
EOF

echo "== 4. verify"
grep -c OppoPackageInstaller "$C/system_ext_fs_config" "$C/system_ext_file_contexts"
grep -c InstallerX "$C/system_fs_config" "$C/system_file_contexts" || true
echo "reverted. Rebuild images before flashing."
