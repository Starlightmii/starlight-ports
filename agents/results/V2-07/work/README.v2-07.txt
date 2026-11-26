V2-07 vendor glue (apply over the NEW MIUI Global vendor tree in V2-09)

Dolby DMS (V8 LunarisDolby payload, host sha256 verified against
roms/coloros/fixes/lunarisdolby-v2/files/v8/SHA256SUMS):
  vendor/etc/init/dms-hal-2-0.rc                          0644
  vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc 0644
  vendor/etc/vintf/manifest/manifest_vendor.dolby.hardware.dms.xml 0644
  vendor/etc/media_codecs_dolby_audio.xml                 0644
  vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service     0755
  vendor/lib/libstagefrightdolby.so                       0644
  vendor/lib/vendor.dolby.hardware.dms@2.0.so             0644
  vendor/lib64/libstagefrightdolby.so                     0644
  vendor/lib64/vendor.dolby.hardware.dms@2.0.so           0644
  vendor/lib64/vendor.dolby.hardware.dms@2.0-impl.so      0644
  vendor/etc/dolby/dax-default.xml                        0644

Labels: see vendor_file_contexts.add (dms binary -> hal_audio_default_exec;
rc/xml -> vendor_configs_file; libs -> vendor_file). The dms-hal-2-0.rc
pins seclabel u:r:hal_audio_default:s0; keep that (the dms-specific type is
not defined in this policy).

Audio plumbing: the vendor audio_effects.xml must contain the DAP effect
UUID 9d4921da-8225-4f29-aefa-39537a04bcaa -> libhwdap.so. The new MIUI vendor
image has not been checked for that entry yet; V2-09/V2-08 must verify it and
add the entry (with the vendor's existing effect naming) before the first boot.

Also apply the V2-05/V2-06 files listed in README.v2-06.txt. Do not patch the
live vendor partition; copy into the assembled vendor tree before packing.
