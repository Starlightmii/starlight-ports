# Fix-reference collection (cross-referenced from failure reports) — 2026-11-30

Read all failure/fix reports, extracted every fixed component, checked against the collection, collected the genuine live-ROM gaps:

COLLECTED:
- apps/oplus/atfwd.apk (crash-loop fix target)
- vendor-boot/vendor/init/init.qcom.rc (atfwd disabled fix)
- vendor-boot/vendor/audio-effects/{vendor,system}_audio_effects.xml + soundfx lib32(16)/lib64(13) — Dolby hook
- vendor-boot/vendor/etc/extension/com.oplus.{app-features,oplus-feature}.xml (from my_product)
- overlays/starlight/ (14 Starlight Hold/About RROs, live)

VERIFIED NOT on live (build-tree artifacts only):
- /vendor/default.prop, dms-hal-2-0.rc, mi_ric.rc, atfwd seccomp policy, Settings/CTS fix RROs
- Live uses dms-sp-hal/dms-v36-hal (running), no Dolby DMS service, atfwd is an app not vendor rc.

ALREADY had (no action): screenhole my_product build.prop, vintf matrices, vendor selinux contexts, framework.jar/services.jar, my_region app-features, permissions.
