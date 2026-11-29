#!/system/bin/sh
MODPATH=${MODPATH:-$(cd "$(dirname "$0")" && pwd)}
set_perm_recursive "$MODPATH" 0 0 0755 0644
chmod 0755 "$MODPATH"/*.sh
chmod 0755 "$MODPATH"/tools/*.sh 2>/dev/null
DATA=/data/adb/starlight_colorui
mkdir -p "$DATA" "$DATA/imports" "$DATA/logs" "$DATA/disabled"
for old in theme wallpaper bootanim; do
  [ -f "$MODPATH/config.$old" ] && cp -af "$MODPATH/config.$old" "$DATA/config.$old"
done
if [ -f "$DATA/config.theme" ] && [ ! -f "$DATA/config.conf" ]; then
  ot=$(cat "$DATA/config.theme" 2>/dev/null)
  ow=$(cat "$DATA/config.wallpaper" 2>/dev/null)
  ob=$(cat "$DATA/config.bootanim" 2>/dev/null)
  cat > "$DATA/config.conf" <<EOF
theme=${ot:-material}
wallpaper=${ow:-galaxy}
hold=theme
bootanim=${ob:-oneplus}
sounds=1
pui=1
gestural=1
boot_logo=1
clock=0
EOF
elif [ ! -f "$DATA/config.conf" ]; then
  cat > "$DATA/config.conf" <<'EOF'
theme=material
wallpaper=galaxy
hold=theme
bootanim=oneplus
sounds=1
pui=1
gestural=1
boot_logo=1
clock=0
EOF
fi
chmod 0644 "$DATA/config.conf" 2>/dev/null
sed -i '/^about=/d; /^banner=/d; s/^wallpaper=starlight$/wallpaper=galaxy/' "$DATA/config.conf" 2>/dev/null
grep -q '^wallpaper=' "$DATA/config.conf" 2>/dev/null || printf 'wallpaper=galaxy\n' >> "$DATA/config.conf"
grep -q '^clock=' "$DATA/config.conf" 2>/dev/null || printf 'clock=0\n' >> "$DATA/config.conf"
grep -q '^sounds=' "$DATA/config.conf" 2>/dev/null || printf 'sounds=1\n' >> "$DATA/config.conf"
SLS_STATE=/data/adb/sweet_logo_studio/state.prop
SLS_DISABLED=0
if [ -f "$SLS_STATE" ] && grep -q '^bootanim_active=1$' "$SLS_STATE" 2>/dev/null; then
  [ -f "$SLS_STATE.starlight-bak" ] || cp -af "$SLS_STATE" "$SLS_STATE.starlight-bak" 2>/dev/null
  if sed -i 's/^bootanim_active=1$/bootanim_active=0/' "$SLS_STATE" 2>/dev/null; then
    SLS_DISABLED=1
  fi
fi
for f in "$MODPATH"/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/*.mp4; do
  [ -f "$f" ] && chcon u:object_r:system_file:s0 "$f" 2>/dev/null
done
sdk=$(getprop ro.build.version.sdk)
if [ -n "$sdk" ] && [ "$sdk" -lt 34 ]; then
  abort "[!] Android 14+ required"
fi
if [ "$KSU_HAS_HOT_INSTALL" = "true" ]; then
  ui_print "- Requesting hot install..."
  MODULE_HOT_INSTALL_REQUEST=true
fi
ui_print "- Starlight ColorUI 17 v2.0 installed"
ui_print "- WebUI: open the module card in the manager (webroot/index.html)"
ui_print "- Banner: fixed banner.png in the module root (not changeable)"
ui_print "- Settings persist in $DATA (survive updates)"
ui_print "- Live reload: ctl.sh refresh (also runs after wallpaper/hold changes)"
[ "$SLS_DISABLED" = "1" ] && ui_print "- Disabled sweet_logo_studio boot logo guard (backup saved)"
