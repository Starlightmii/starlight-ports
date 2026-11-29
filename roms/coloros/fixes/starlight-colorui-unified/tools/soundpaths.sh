#!/system/bin/sh
# soundpaths.sh — map friendly UI sound slots to the real perOS sound files
# under /product/media/audio/ui (verified on-device). These are the filenames
# the ROM actually references; overriding them is what changes the sound.
# Sourced by ctl.sh. Enables the "Custom UI sounds" import/reset feature.

SOUND_SLOTS="lock unlock tick lowbattery charging dock undock camera"

sound_file_for() {
  case "$1" in
    lock)        echo "system/product/media/audio/ui/Lock.ogg" ;;
    unlock)      echo "system/product/media/audio/ui/Unlock.ogg" ;;
    tick)        echo "system/product/media/audio/ui/Effect_Tick.ogg" ;;
    lowbattery)  echo "system/product/media/audio/ui/LowBattery.ogg" ;;
    charging)    echo "system/product/media/audio/ui/charging.ogg" ;;
    dock)        echo "system/product/media/audio/ui/Dock.ogg" ;;
    undock)      echo "system/product/media/audio/ui/Undock.ogg" ;;
    camera)      echo "system/product/media/audio/ui/camera_click.ogg" ;;
    *) echo "" ;;
  esac
}

sound_default_asset() {
  _rel=$(sound_file_for "$1")
  [ -n "$_rel" ] && echo "$MODDIR/assets/sounds/default/$(basename "$_rel")"
}

sound_install() {
  _slot=$1
  _rel=$(sound_file_for "$_slot")
  [ -n "$_rel" ] || return 1
  _name=$(basename "$_rel")
  _src=""
  if [ -f "$DATA/sounds/custom/$_slot" ]; then
    _src="$DATA/sounds/custom/$_slot"
  else
    _def=$(sound_default_asset "$_slot")
    [ -f "$_def" ] && _src="$_def"
  fi
  [ -n "$_src" ] || return 1
  # Write to BOTH overlay trees: the ROM may read these sounds from /product
  # or /my_stock depending on how the audio profile is bound.
  for _base in system/product/media/audio/ui system/my_stock/media/audio/ui system/media/audio/ui; do
    _target="$MODDIR/$_base/$_name"
    mkdir -p "$MODDIR/$_base"
    if cat "$_src" > "$_target" 2>/dev/null; then
      chmod 0644 "$_target" 2>/dev/null
      chcon u:object_r:system_file:s0 "$_target" 2>/dev/null
    fi
  done
}
