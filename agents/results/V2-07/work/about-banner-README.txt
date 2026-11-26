V2-07 STARLIGHT About banner — STAGED, NOT BAKED (Settings repack required)

Staged here:
  StarlightAboutLink.apk        12,791 B  sha256 3801ca6940bff9115842a371423f9d22226545fa338a7866ee4caa716d40a8f0
  banner art/video assets (background, logo, placeholder, banner PNG/SVG,
  huiyeji.gif, ColorOS1506.mp4, starlight_banner.mp4/png/svg, tapregion)
  starlight_default.mp4        12,777,617 B  sha256 ce590f7ab1898fd9b30fee4315060ced9e34de45a23b24c7602ba6c4fec79f3c
    (new 1080px glass video/GIF banner; default clip)

The existing v2 About fix is a runtime fabricated RRO (`cmd overlay fabricate`)
plus a user-app accessibility helper; it is NOT a module but it is also not a
baked image change. To ship it themed at boot, V2-09/V2-11 must do a real
Settings.apk repack (not attempted here; apktool is not installed in the agent
environment and Settings is OPPO-signed, platform signature unavailable):

  target: com.android.settings
  drawables: about_device_top_bg_normal, about_device_top_video_last_frame_17,
             about_device_top_video_placeholder_17, brand_logo
  string: about_phone_already_last_version = "Developer: starlight"
  video: /my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4
  helper: install StarlightAboutLink.apk (com.starlight.aboutlink) and enable
          its accessibility service via Settings.Secure.enabled_accessibility_services.
  glass banner: 1080x1080 default clip starlight_default.mp4 (or GIF), centred
          text "COS 17 | STARLIGHT"; audio fade 1.5 s; muted in silent/vibrate/
          call/music/power-save/thermal/screen-off; sound only while About open.

CONTENT_RECOVERY_REQUIRED: no copy of the Settings.apk resource IDs/layout was
modified. If a repack is not approved, keep the runtime `cmd overlay fabricate`
path in a boot script instead.
