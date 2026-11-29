# Starlight ColorUI 17 — device fix round

## State
task: 2026-11-27-starlight-colorui-unified-fixes
status: done
last_verified: >
  adb dd89fda1 online. Final ctl.sh status: wallpaper=big, hold=stock,
  bootanim=cherry_blossom, bootanim_custom=(empty), about_clear=1, bind=1,
  reboot_needed=1. cmd overlay list shows [x] com.starlight.about.clear and
  [x] com.starlight.hold.stock. cmd overlay lookup resolves all four About
  drawables to the rebuilt StarlightAboutClear.apk. Settings About screenshots
  show the dark gradient first, then changing video frames (live MP4).
next_step: none

## Device state left configured
- theme=normal, wallpaper=big, bootanim=cherry_blossom, bootanim_style=cherry_blossom
- hold=stock (a concurrent WebUI action set this during the session; left untouched)
- reboot_needed=1 (boot variant restored to cherry_blossom; no reboot performed)
- /product/overlay/StarlightAboutClear.apk is bind-mounted from the updated module APK
  so the rebuilt RRO is live without a reboot; mountify will use the module copy next boot.
- user's 8 MB GPU custom boot ZIP restored under assets/bootanimation/custom/ (not active).

## Files changed
- ctl.sh
  - ns/mnt checks now use -e (the /proc/PID/ns/mnt magic symlink is not a directory)
  - lazy umount fallback for busy wallpaper mounts
  - refresh() now calls apply_wallpaper, so wallpaper=off is not immediately rebound
  - apply_wallpaper with no argument reads config (apply/refresh honour off)
  - bootanim frames logs the installed source
  - status adds about_clear=1/0
  - new `log|ui-log LEVEL MESSAGE` command, does not touch `logs`
- webroot/app.js
  - base64 chunks are decoded to binary before append; size verified; 32 KiB file chunks
  - sendBytes (GPU boot ZIP) uses the same chunk decoder
  - dynamic Custom (GPU) boot card from status.bootanim_custom
  - init always starts Dashboard; stale localStorage/hash ignored unless tab clicked this session
  - uiLog() calls ctl.sh log UI for import/theme/wallpaper/boot/feature actions
  - mock bootanim frames handling fixed
- rro/assets/clear/about_device_top_bg_normal.png (1080x660 dark gradient)
- rro/assets/clear/about_device_top_video_placeholder_17.png (328x328 dark gradient)
- rro/assets/clear/about_device_top_video_last_frame_17.png (1080x1080 dark gradient)
- rro/assets/clear/brand_logo.png (663x183 transparent)
- system/product/overlay/StarlightAboutClear.apk (rebuilt 156355 bytes)
- manifest.yaml / README.md (record fixes + log command)

## Log
- read ctl.sh, webroot/app.js, rro/build.sh, module config and device state
- device config at start differed from prompt: hold=galaxy, bootanim=custom, bootanim_custom=gpu-generated
- Settings.apk resources: bg_normal is shape XML; placeholder 328x328; last_frame 1080x1080; brand_logo 663x183; card 240dp @ 440dpi = 660px
- generated gradient PNGs and ran rro/build.sh -> StarlightAboutClear.apk 156355 bytes
- pushed ctl.sh, app.js, APK to /data/adb/modules/starlight_colorui_unified/
- bind-mounted new APK over /product/overlay/StarlightAboutClear.apk; disabled+enabled overlay
- `cmd overlay lookup` returns res/drawable/*.png for all four resources
- Settings screenshots: first frame mean RGB (15.5,29.0,50.5), later frame (45.3,56.9,75.5), diff mean 30.97 -> live video after gradient fallback
- chunk test: 655336 bytes, 32 KiB chunks -> remote sha256 == local sha256 (CHUNK_DECODE_OK)
- sendBytes test: 655336 bytes, 49152-char b64 chunks -> remote sha256 == local sha256 (SENDBYTES_DECODE_OK)
- VM init test: no hash + stale activeTab=boot -> #dashboard; #boot no click -> #dashboard; #boot with click -> #boot (INIT_TAB_OK)
- VM render test: status.bootanim=custom renders "Custom (GPU)" + "gpu-generated" (CUSTOM_BOOT_CARD_OK)
- bootanim frames test with a small ZIP -> bootanim=custom, bootanim_custom=gpu-generated, files in assets/custom + system overlay
- restored cherry_blossom config and system zips; md5 matches assets/bootanimation/cherry_blossom
- wallpaper off/big test with final ctl.sh -> off bind=0, big bind=1
- all shell scripts pass sh -n; build.sh/package.sh pass bash -n; app.js passes node --check
- ctl.sh log arg parsing made POSIX-safe (no shift error when called with no args); no-arg and quoted-message tests rc=0
- final hashes: ctl.sh 8fb5e87851bf1860656d96531aae62ce; app.js 796d25d48977a2d10ea243a5229ff47d; StarlightAboutClear.apk f15431ccbce02f945c0f1a097e6a030d
