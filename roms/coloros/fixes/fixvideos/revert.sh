#!/system/bin/sh
# Revert the TASK-011 FixVideos codec-XML patch on the v2 work tree.
# Run as root in adb shell:  sh revert.sh
# No reboot, no flash, /data untouched outside the named tree paths.
set -e

T=/data/DNA/DNA_V2_FINAL/vendor/etc
B=/data/DNA/v2_work/fixvideos-backup-2026-11-02/vendor/etc

FILES="media_codecs.xml media_codecs_vendor.xml media_codecs_v1.xml media_codecs_v2.xml \
media_codecs_system_default.xml media_codecs_performance_v1.xml \
media_codecs_performance_v2.xml media_codecs_vendor_v1.xml"

for f in $FILES; do
    [ -f "$B/$f" ] || { echo "backup missing: $B/$f"; exit 1; }
    cp -f "$B/$f" "$T/$f"
    chown 0:0 "$T/$f"
    chmod 0644 "$T/$f"
done

# The packed images take labels from config/vendor_file_contexts; this matches
# that intent and also the label the patched files had while staged on /data.
chcon u:object_r:vendor_configs_file:s0 $T/media_codecs.xml \
    "$T/media_codecs_vendor.xml" "$T/media_codecs_v1.xml" \
    "$T/media_codecs_v2.xml" "$T/media_codecs_system_default.xml" \
    "$T/media_codecs_performance_v1.xml" "$T/media_codecs_performance_v2.xml" \
    "$T/media_codecs_vendor_v1.xml" 2>/dev/null || true

echo "== restored =="
cd "$T" && sha256sum $FILES
echo "== original active OMX avc count (expect 1 per primary file) =="
for f in $FILES; do
    printf '%-42s ' "$f"
    grep -c '^[[:space:]]*<MediaCodec name="OMX.qcom.video.decoder.avc"' "$f" || true
done
echo "reverted. Repack images before flashing."
