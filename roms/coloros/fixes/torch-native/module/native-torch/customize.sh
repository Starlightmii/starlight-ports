#!/system/bin/sh
# Starlight Native Torch - installer (sourced by the KernelSU installer).
ui_print "- Starlight Native Torch v2.3 (20 levels 5..500 mA, 40 ms blink)"
ui_print "- LSPosed hook writes a level file; the supervised daemon programs the LED current"
ui_print "- post-fs-data/service create the 0666 level/blink/gen files (no sysfs chmod)"
set_perm_recursive "$MODPATH/bin" 0 0 0755 0755
set_perm_recursive "$MODPATH/initrc" 0 0 0755 0644
set_perm "$MODPATH/service.sh" 0 0 0755
set_perm "$MODPATH/post-fs-data.sh" 0 0 0755
set_perm "$MODPATH/uninstall.sh" 0 0 0755
set_perm "$MODPATH/sepolicy.rule" 0 0 0644
set_perm "$MODPATH/enable-apk-overlay.sh" 0 0 0755
set_perm "$MODPATH/disable-apk-overlay.sh" 0 0 0755
ui_print "- Install/update the LSPosed module StarlightNativeTorch-v2.3.apk (scope com.android.systemui)."
