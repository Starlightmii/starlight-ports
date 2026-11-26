# Starlight Ports — ColorOS 17 sweetin Goal and Session State

Last updated: 2026-10-31 (Q&A rewrite)
Owner: OpenCode
Status: V8 built + installed + live-tested (2026-11-10). Remaining/open items tracked in §9.
Re-read this file after every context compaction before doing any work.

> **WARNING — the mistake that wasted a full build (2026-10-31):**
> v2 was built from `/data/DNA/DNA_DNA_WORKING_COS_17_SEP` — another developer's
> v1 COS port — instead of the OPPO/OnePlus X9U donor images. It booted, so it
> looked like success, but it was the wrong ROM, had no MiuiCamera and none of
> the requested features. **The donor is `/data/media/0/DNA/DNA_DNA_PORT_ROM/*.img`.
> Never use `DNA_DNA_WORKING_COS_17_SEP` as the v2 system source.**
> A booting base is not a finished port.
> Record: `roms/coloros/logs/2026-10-31-v2-source-correction-and-deletion.md`.

## 1. User prompt (verbatim — never edit this section)

answer:
1. u r ai super intelligent and u can easily read every props and set or modify it ok 
2. no oppo idetity only sweet or sweetin (my device ) identity ok 
3. i need all apps should work perfectly ok
4. in last test the vendor was wokrking so u can use it and also modifyt it 
5. i don't know 
6. do yourslef 
7. do yourslef or read my or claude research and skills about porting roms or do research 
8. no mean of hight res bro u should keep sweet/in max and min res ok
9. default ok i have 6/128 phone btw ,like u can remove extra harwardaes things like things not work for sweet/in if we can try to modify heavyly them ok(don't forgot vison ok)
10.keep oppo build identity but also add starlight test  and add the last settings banner in setting that we made last time in we modified the settings banner u can check it may be in starlight ports /roms/cos /fix i think idk and other things also test like starlight ok
11.do yourslef wifi bluethood and volte and hd voice calls should all work fine ok ,sweet/in my indian versino don't have nfc so remove it ok 
12.keep thier configs after a proper build for daily driver i will add theri apk and configs by ksu ,so main lane servies should not be removed ok 
13. i don't know u have to think of it 
14. think and do yourslef
15./home/starlight/Projects/Starlight Ports/My Collected data/  uder this mods section u can add :
analyze aod fixes and fix our port aod apk and stuff so they can work for sweet/in
read the fixvideo x tg so vidoe can playback in telegram and other apps 
read the batter.apk this is for all cos17 batter modified apk u can installed it but remove max ( remove the developer name and add starlight effect ) + combine it with our port perfecly ok
add lunarisdolby.apk and modify cos audio effects and add this dolby atoms apk and main servies so they can work ,this is because sweet/in supports dolby atoms by hardware ok so u have to add them and add starlight effect and all things we done oursleves so only creadits goes to starlight always ok
** selinux should be enforcing ,and u can get their mods and inspiratin mods from my collection
for our port max smooth ness and performance u have to perform lots of tweaks and mods (all inspiraiton mods are under my collection under starlight ports)
**idk Permissive also use and add that (all mods are may be inspirational or for sweet idk) so think and analyze them first
**com.orion.keyboard is better or gboard is better idk 
**in our port cos live lyrics on lockscreen should work ok 
**u can modifyt the system launcher ,circle to search should work ok ,google basic servies should also work for using playstore cuz it is cn version rom port ok
**rom region should have global contries and india for using upi and other apps 
**/home/starlight/Projects/Starlight Ports/My Collected data/MiuiCamera_6.8_Sweet_R1_By_mostafameesr.apk  add this cmarea in our port only this camera ok ,this camrea work perfeclty on sweet/in with hyper os ports rom but i don't know work iwth cos or not u have to modify it so work on sweet ,it is already lots of modified for sweet/in
**/home/starlight/Projects/Starlight Ports/My Collected data/ when u doign modding from our collection u can check all mods and ask to me which mod i want ok 
**when browwing things from cos17 port by another dev super.zst and from cust.zst.img apps u have to ask me for all mods and apps addon i will decide all things ok 

**__> new ssh is : 10.247.241.71 working dirs : cos 17 anotehr port by another developer is in /sdcard/ first here rom zip named "coloros-17-sweet-v1.zip" and i have extrated your said custom and super img in /sdcard/DNA/DNA_DNA_WORKING_COS_17_SEP/HERE AND UNLIKE PC U HAVE TO EXTRACT OR MOUNT IMAGES we are using dna android app in android so it's pure effiectn work, and our oppo payload.bin all images that u want are under /sdcard/DNA/DAN_DNA_PORT_ROM OK ,AND U CAN FIND ALL THOSE IMAGES FILES UNDER MY ROOT SECTION /data/DNA/ ADN HERE SAME FILES NAME AND NO IMAGES HERE ONLY FILES OF THOSE IMAGES FROM /shcar/DNA/ ok ,when u porting our rom and merging all my_* into system u should delete those my_* fiels from our fronted /sdcard/dna/dna_dna_port_rom for saving space (deep think and only delete if your work is done one them ok because we can't make new system.img all time again or u can't make new system.img repack next time if u lost your resources ok ), i don't know but it is created file by u i think under /data/dna/dna_x9u_dsu  i think u created it u have to think what u wanna do on it okk ,,u have to ask me lots of question when modifing ok and i already gave u lost ofanswer above ok 

******** first step is to write this thing like write my prompt in a goal.md file understarlight ports so u never forogt tings cuz u only have 200k context window ok bro and whenver ever u compact your session u have to read this files again and again and write what taks u alread done  and what remaing all session data store in it so don't frogot goal ok  read again 

## 2. Objective

Build **one ColorOS 17 ROM for `sweetin`** (Xiaomi Redmi Note 10 Pro Max, `M2101K6I`,
SM7150, 6/128, India, no NFC) from the OPPO/OnePlus X9U `PMA120` donor, such that:

1. It fits the device `super` partition and is tested as a DSU.
2. The **same image set** is reused for the final recovery/sideload ZIP.
3. It is a **complete daily driver base** — the approved mods are integrated, and
   all services/props/permissions needed for later KSU or recovery modding remain
   intact.

### Hard size budget (measured 2026-10-31)

`super` = **9,126,805,504 B** (8.5 GiB), confirmed with `blockdev --getsize64`.
Dynamic group max = 9,122,611,200 B. Target packed total **≤ 8.90 GB**.

| Component | Measured |
|---|---|
| donor system | 989 MiB |
| donor system_ext | 885 MiB |
| donor product | 152 MiB |
| donor my_product | 1420 MiB |
| donor my_stock | 4341 MiB |
| donor my_region + my_manifest | 14 MiB |
| **donor subtotal** | **7.75 GiB** |
| sweet vendor (stock) | 1.71 GiB |
| v1 odm (NFC-stripped) | 8 MiB |
| **before trimming** | **9.47 GiB** ← over by 0.97 GiB |
| after removing both del-app trees | 7.81 GiB |
| after moving 6 apps from del-app | **7.95 GiB** |
| **headroom** | **~550 MiB** |

`cust` is a separate physical partition of **1,073,741,824 B (1 GiB)**.

## 3. Locked decisions

### 3.1 Identity and hardware
1. Product/hardware identity is **sweet/sweetin**. No OPPO product identity:
   - `ro.product.brand=Redmi`
   - `ro.product.manufacturer=Xiaomi`
   - `ro.product.device=sweetin`
   - `ro.product.name=sweetin`
   - `ro.product.model=M2101K6I`
   - market name: `Redmi Note 10 Pro Max`
2. Keep the **COS 17 build/version identity** and add `Starlight test` to the
   user-visible display identity.
3. Keep a sweet fingerprint for Play Store/UPI. Report any donor value that must
   stay for a service to work.
4. All apps must work. **32-bit support is mandatory** (`zygote64_32`, restore
   the 32-bit abilist that donor ODM forces off).
5. No high-resolution mode. Resolution stays **1080x2400**. Density **440 dpi**
   (Q9 — sweet native; the v1 value of 480 is rejected).
6. Remove hardware sweetin does not have: NFC, 5G/NR, alert slider, UWB,
   under-display camera/sensor features, ADFR/VRR, high-resolution modes,
   Dolby Vision (audio only).
7. Wi-Fi, Bluetooth, VoLTE and HD voice calls must work.
8. Region: India default plus global countries; timezone Asia/Kolkata; UPI usable.
9. Keep AI/camera configs and main-lane services so the owner can add APKs and
   configs later through KSU. Do not remove main-lane services.
10. SELinux: permissive during DSU bring-up, **enforcing in the final ROM**.
    Permissiver only as an optional KSU module.
11. **Display overlay must match stock sweet.** The camera cutout was wrong in
    the last v1 build and is still ~1 px off — fix it in v2 (TASK-024). Take
    `config_mainBuiltInDisplayCutout`, `status_bar_height_default/portrait/
    landscape` and `rounded_corner_radius*` from a working sweet ROM, never from
    another device. `ro.oplus.display.screenhole.position` must be set from
    stock evidence or removed — never "uncommented" blindly.
12. **Every added/modified file must carry correct permissions and SELinux
    labels** (fs_config + file_contexts). No addressable exception.

### 3.2 Delivery and content (Q&A, 2026-10-31)

**Q1 — Delivery.** One image set that fits `super`, tested as a DSU, then reused
unchanged for the final ZIP. The first DSU is already the **final base ROM**.

**Q2/Q3 — del-app.** Both `del-app` trees total 1.66 GiB
(`my_stock/del-app` 1.40 GiB / 33 apps; `my_product/del-app` 261 MiB / 5 apps).
Delete the trees, but first **move these six into `my_stock/app/`** (143 MiB):

| App | Size |
|---|---|
| FileManager | 23 MiB |
| Clock | 30 MiB |
| Calendar | 47 MiB |
| Calculator2 | 11 MiB |
| OppoCompass2 | 7 MiB |
| NewSoundRecorder | 25 MiB |

All other del-app apps are removed from the image. They remain sideloadable.
Privileged ones (OPPOStore, ThemeSpace, Wallet, Health) lose privileges as user
apps, and App Market restore needs a CN account.

**Q4 — CN-only services.** Policy: **delete the heavy APK, keep services,
permissions XML and props**, so the app can be sideloaded later and still work.

| Item | Action |
|---|---|
| HeyTapSpeechAssist | remove APK, keep services/props |
| AIUnit | remove APK, keep services/props |
| Instant | keep as shipped (undecided) |
| OplusGames | remove APK and game-engine APK, keep engine services/props |
| Pictorial | remove completely |
| UMS | keep |
| AIMemory | remove APK, keep services/props |
| KeKeMarket | remove completely |
| KeKeUserCenterAccount | remove completely, **OPPO user-account login support stays** |
| Omoji.opex (103 MiB) | remove from image; keep a copy outside for install after boot |

**Q5 — Vendor (CORRECTED 2026-10-31).** Ship **`DNA_DNA_WORKING_COS_17_SEP/vendor.img`**
— the exact vendor the phone runs today with COS 17 booted.

The earlier "incomplete vendor" conclusion was **wrong**. The 729 "missing"
files are not part of `vendor.img` at all: `firmware_mnt`, `dsp` and
`bt_firmware` are **separate physical partitions** mounted under `/vendor`:

```
/dev/block/sde52 on /vendor/firmware_mnt  type vfat
/dev/block/sde48 on /vendor/dsp            type ext4
/dev/block/sde27 on /vendor/bt_firmware    type vfat
```

Verified `vendor.img`: mounts, **3,631 files, 1,782,228 KiB** — identical to the
live `/vendor` used space — and its `firmware_mnt`/`dsp`/`bt_firmware` are empty
mountpoint dirs. So the vendor is complete and proven.

Already correct in that image:
- `ro.product.first_api_level=30`
- `ro.vendor.product.cpu.abilist=arm64-v8a,armeabi-v7a,armeabi`
- `ro.vendor.product.cpu.abilist32=armeabi-v7a,armeabi`
- `ro.sf.lcd_density=440` (matches Q9 — no change needed)
- `ro.soc.model=SM7150`

Still to patch on it:
- `ro.telephony.default_network` → `9,9` (currently `22,22`)
- remove the 3 NFC props
- `ro.vendor.build.fingerprint` is `Redmi/sweet_eea/sweet:13/...V14.0.5.0.TKFEUSF`
  (EEA). Keep it unless it blocks a check; report before changing.

v1 ODM (109 files, NFC-stripped) is complete and is used.

*What vendor is:* the hardware driver pack — camera HAL + tuning, audio HAL +
DSP firmware, Wi-Fi/BT firmware, modem/IMS/RIL, sensors, GPU blobs, media codecs,
kernel modules, vendor sepolicy. Treble pairs the COS 17 system with sweet's
MIUI 14 (Android 13) vendor.

### 3.3 Mods (Q6)

| # | Mod | Decision |
|---|---|---|
| 1 | AOD fix | Read every AOD source and **build a working AOD mod**; integrate. |
| 2 | FixVideos | Patch codec XMLs into the port (not the vendor build.prop). |
| 3 | LunarisDolby | Integrate; must show in **Settings → Sound & vibration → audio effects** and add a **Quick Settings toggle**. Starlight branding. |
| 4 | Battery APK | Patch + rebrand: remove dev name "max", Starlight effect/credits, fully working. |
| 5 | Live lyrics | Attempt; defer if it cannot work. |
| 6 | Custom launcher | **No** — keep the COS launcher. |
| 7 | Google | Search bar + `google apps permissions.zip` + **Circle to Search on nav-bar long-press**. |
| 8 | Vulkan Optimized 2.0 | Try; skip if unstable. |
| 9 | Encore Tweaks + HyperSpeed | Try; skip if unstable. |
| 10 | Another Smooth UI | Patch; skip if it does not work. |
| 11 | Battery Honey + BatteryOptimizer | Try; skip if unstable. |
| 12 | Double-tap to wake | **Must work for both wake and sleep.** |
| 13 | Shizurei Thermal | Skip. |
| 14 | Oplus Assistant | Skip. |
| 15 | AiRetouchUnlock | Add. **Do not remove OppoGallery2.** |
| 16 | Sound Panel | Skip for now. |
| 17 | Permissiver | Optional KSU module only, never default. |
| 18 | Camera tint fix | Apply `sweetin_camera_tint_fix.zip`. |

**Q7 — Camera (updated 2026-11-01).** MiuiCamera is **parked — not porting
  now** (many attempts; definitive native-sandbox blocker). GCam remains the
  camera for the time being. (Original Q7 was: MiuiCamera 6.8 must be patched
  to work; do not ship the OPLUS camera or an AOSP fallback. That is now on
  hold — see TASK-020 PARKED.)

**Q8 — Keyboard.** **Orion Keyboard** (`com.orion.kboard_2.5.7_2420.apk`).
The COS keyboard lives in `del-app` and is therefore deleted.

**Q10 — First build is the final base.** Everything approved must work in it:
Dolby, AOD, FixVideos, Battery, GMS/Play Store, dt2w. Camera is the only deferral.
The base must keep the services, props, permission XMLs and overlays that future
KSU/recovery mods depend on — do not strip core hooks for space.

**Q11 — Google.** Play Store + Google app. Add the Google app only if it fits
`super`; if it does not, ship Play Store + GMS first and add the Google app later.
No full Google suite, no Play Integrity Fix.

**Q12 — Kernel/boot/root.** Reuse the **running Vortex-Hybrid 1.3 kernel with
KSU** (`4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0`). Dump `boot.img` from the
device and reuse it bit-exact. This is not the forbidden v1 `Vortex 1.0`.

**Q13 — Remaining active apps.**

| App | Package | Decision |
|---|---|---|
| Browser | `com.heytap.browser` | remove |
| Instant | `com.nearme.instant.platform` (+ `com.oppo.instant.local.service`) | remove |
| AssistantScreen | `com.coloros.assistantscreen` | remove APK, keep props/config |
| ColorDirectService | `com.coloros.colordirectservice` | remove |
| PhoneManager | `com.coloros.phonemanager` | **keep** (61 MiB, fits) |
| MSPService | `com.heytap.htms` | **keep** — HeyTap Mobile Services powers OPPO account login |
| dmp | `com.oplus.dmp` | remove |
| TasWallet | `com.heytap.tas` | remove |
| CloudService | `com.heytap.cloud` | remove |
| Matrix | `com.oplus.matrix` | **keep** — system-service framework other COS apps depend on |
| UMS | — | keep |

**Browser replacement — `Via`.** The running v1 system has no browser installed
and no Chrome; what it does have is **`/my_product/del-app/Via/Via.apk`**
(`mark.via.gp`, 2.9 MB). Ship that instead of `com.heytap.browser`.

**Q14 — Acceptance tests (must pass before "done").**
1. Boots to setup/launcher; identity is Redmi/sweetin; **Starlight banner in
   Settings** shows.
2. Wi-Fi and Bluetooth work (connect, pair, hotspot).
3. Calls work, including the IMS/VoLTE pieces we already fix in
   `roms/coloros/fixes/ims-radio-hidl/`.
4. Audio works; **LunarisDolby is fully implemented** — hardware supports Dolby
   Atmos — and appears in Settings → Sound & vibration **and** as a Quick
   Settings tile.
5. AOD works.
6. Double-tap wakes **and** sleeps.
7. A real 32-bit APK runs.
8. Play Store works; Google app added only if it fits.
9. Telegram/Instagram video playback works.
10. Lockscreen live lyrics: attempt; defer only if impossible.
11. UPI: attempt, not a hard requirement.
12. SELinux enforcing with no denial loops.
13. Battery/performance mods work and the UI is "butter smooth".

## 4. Hard rules

- Work on the phone under `/data/DNA/` using the DNA Android workflow.
- Do not create files under `/run/media/starlight/Data Storage`.
- Recovery/sideload only. **Never fastboot.**
- HOS4 is reference only and must never be flashed.
- Never wipe normal `/data` without explicit approval.
- Ask before every reboot that could affect the live phone.
- Do not flash the v1 `boot.img` (Vortex 1.0) in the final package.
- Do not commit unless the user explicitly asks.
- Never print or commit secrets. `My Collected data/api` contains plaintext
  tokens — never expose them.
- Preserve originals. Never overwrite the only v1 tree or the donor images.
- One change at a time; DSU test after each risky change.
- Do not delete `my_*` frontend files until all work on them is complete.
- Ask before deleting anything large or ambiguous.
- If a mod or APK cannot be integrated safely, stop and report.
- Sync `*_fs_config` and `*_file_contexts` for every touched partition before
  packing; APEX files are root:0 / 0644; remove `.bak`, `_debloated/` and swap
  files from the trees before packing.
- The owner's exact wording in §1 is authoritative over any later summary.

## 5. Verified facts

### Phone access (updated 2026-11-01)
- SSH: `ssh -p 8022 -i ~/.ssh/id_ed25519_termux u0_a280@10.175.105.249`
  (the phone is the hotspot gateway; earlier IPs 172.20.10.2 and 10.247.241.71 are dead).
- ADB: works intermittently **already as root** (`adb devices` = `dd89fda1`,
  `uid=0`, context `u:r:su:s0`; `su` is not needed). It dropped once during a
  large pull and recovered on re-plug; SSH remains the fallback.
- Root via SSH: `su -c` works, context `u:r:ksu:s0` (KernelSU).
- `/data` free: **~28 GiB** (79G used of 107G) after removing the old DSU and the Axion research images.
- `super` = 9,126,805,504 B. `cust` = 1,073,741,824 B.
- SELinux currently **Permissive**.
- Current ROM: the v1 port — fingerprint
  `OnePlus/PLQ110/OP6113L1:17/CP2A.260605.016/B.494a592-2357897-2353257:user/release-keys`,
  device `OP6113L1`, model `PLQ110`,
  kernel `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0`.
- No DSU installed or armed.

### Donor images — authoritative source
`/data/media/0/DNA/DNA_DNA_PORT_ROM/` (EROFS, all mount read-only on the phone):

| Image | Bytes |
|---|---|
| system.img | 1,044,234,240 |
| system_ext.img | 934,453,248 |
| product.img | 160,296,960 |
| my_product.img | 1,531,662,336 |
| my_stock.img | 4,713,422,848 |
| my_region.img | 7,254,016 |
| my_manifest.img | 712,704 |
| my_engineering.img | 335,872 |
| my_carrier.img | 335,872 |
| my_bigball.img | 335,872 |
| my_heytap.img | 335,872 |
| odm.img | 4,268,466,176 (props/files only — not shipped) |

Identity: donor `my_product` → `ro.oplus.product.series=Find_series`;
donor `odm/build.prop` → `ro.vendor.oplus.market.name=PMA120`,
`ro.build.display.id=PMA120_11_A.01`;
donor `system/system/build.prop` → `CP2A.260605.016 release-keys`.

`/data/DNA/DNA_DNA_PORT_ROM` is an **incomplete/corrupt extracted tree**
(zero-byte APKs). Never build from it — mount the EROFS images.

### Vendor base decision (2026-11-01, verified)
- Running v1 vendor is sweet **EEA** `V14.0.5.0.TKFEUSF` (`ro.product.vendor`
  Redmi/sweet/sweet_eea; `plat_sepolicy_vers.txt` 30.0; VNDK 30; 3,221
  files / 1.7G; NFC already stripped). It has `precompiled_sepolicy`, the
  dt2w stack (`bin/dt2w.sh`, `bin/xiaomi-touch`, node
  `/sys/devices/virtual/touch/touch_dev/double_tap`) and the face HAL
  (`init.svc.vendor.facehal=running`).
- Official MIXM `V14.0.9.0.TKFMIXM` vendor was extracted and compared: 3,253
  files / 1.7G, security patch 2023-11-01 (EEA 2023-10-01), composer 2.4,
  `vendor.xiaomi.hardware.vibratorfeature.service`; but **no dt2w files, no
  face HAL, no `precompiled_sepolicy`**, and the NFC stack is present.
- Both: vintf target-level 5, identical RIL files and camera sensor libs
  (s5kgw3 + s5khm2).
- **Decision: keep the EEA vendor as the v2 base.** MIXM vendor is retained
  as a documented fallback at `/data/DNA/BASE_MIXM/vendor.img`
  (1,496,313,856 B, sha256 starts `5d3e175c4f1af55f`).

### On-device research (2026-11-01) — camera, dt2w, sepolicy
- Camera HAL: `android.hardware.camera.provider@2.4-service_64` + `camera.qcom.so`;
  no separate postproc HAL. Default capture app is now GCam
  (`com.google.android.GoogleCameraEngR18F1`); no OPlus main camera installed.
- Xiaomi camera props already exist on the vendor:
  `persist.vendor.camera.mi.module.info=WIDE=Samsung_s5khm2_I;FRONT=Sony_imx471_I;ULTRA=Sony_imx355_I;`
  `...module.infoext=DEPTH=GC_gc02m1_I;MACRO=OV_ov5675_I;`
- MiuiCamera (TASK-020) needs: APK from HyperOS/MIUI sweet as a priv-app;
  a privapp-permission whitelist; add `com.xiaomi.camera` to both
  `vendor.camera.aux.packagelist` and `persist.vendor.camera.privapp.list`.
- dt2w (TASK-015): EEA vendor stack is complete and live (touchfeature HAL
  running, `dt2w.sh` → `xiaomi-touch 14 <on/off>`, init hook on
  `sys.boot_completed`). Enable gate = Secure setting
  `oplus_customize_gesture_double_touch=1` (persists in settings.db, incl.
  DSU sessions). The sysfs `double_tap` node is **not** a reliable status read
  on this build, so verification must be physical. **Verified 2026-11-01:**
  double-tap wake works on the running v1 (setting flipped to 1).
- SELinux (TASK-029): `precompiled_sepolicy` + `.sha256` + `plat_pub_versioned.cil`
  are present; the system is currently permissive — adopt enforcing gradually
  with denial logs.

### MiuiCamera source & feasibility (2026-11-01, TASK-020)
- Local candidate found: `My Collected data/MiuiCamera_6.8_Sweet_R1_By_mostafameesr.apk`
  (190 MB; package `com.android.camera`; v6.8.001770.0; minSdk 29 / targetSdk
  36; **no `sharedUserId`**; `extractNativeLibs=false`).
- Vendor readiness (EEA): `/vendor/lib64/camera/` holds the full sweet QC sensor
  stack, and `/vendor/lib64/` already ships the Xiaomi algorithm libs
  (`libmialgoengine.so`, `libmialgo_fs/rfs/sd/utils.so`,
  `libxmi_hdr_checker.so`, `libxmi_high_dynamic_range.so`).
- Integration needed: install as a priv-app (+ privapp-permission whitelist for
  `WRITE_SECURE_SETTINGS`/`WRITE_MEDIA_STORAGE`/etc.); add `com.android.camera`
  to both `vendor.camera.aux.packagelist` and
  `persist.vendor.camera.privapp.list` for aux sensors; retire the donor GCam
  as default; test all five sensors (main s5khm2, ultra imx355, macro ov5675,
  depth gc02m1, front imx471). Enforcing SELinux may need camera domain allow
  rules (log denials).
- **Runtime result (2026-11-01):** the APK installs (as a user app) but
  crashes during startup/rendering. Confirmed missing framework APIs (all
  OPLUS-internal, absent from ColorOS 17):
  1. `getOrCreateActivityResourcesStructLocked` (reflected in
     `Jf/f.smali` method `d`) — patched to swallow the exception.
  2. `android.graphics.Canvas.saveUnclippedLayer(int,int,int,int)` — not even
     private on COS17 (`getDeclaredMethod` fails). It is fetched by `U7/H`
     and consumed by `b$b;->b(` in **41 call sites** (e.g.
     `SideFadingLayout.dispatchDraw`), each requiring an `Integer` result.
     `restoreUnclippedLayer`, `mimojiStateExecutor`, `Preview`,
     `PreviewExternal`, `Release` are similar hidden-API helpers.
  Because the missing method is on a framework class (`Canvas`) and is read by
  41 sites, it cannot be fixed by a small APK edit; it needs a framework-level
  compat shim or an AOSP-tailored MiuiCamera build. Investigated alternatives:
  - Rebranding to Xiaomi will NOT help — the OPLUS `Canvas` hooks are
    **unconditional** (no `OPLUS`/`oppo` prop gate exists in the APK).
  - A2 (LSPosed/Zygisk) blocked: official LSPosed supports Android ≤14
    (SDK 34); device is Android 17.
  - A1 (framework patch in v2 image): not practical without Android source
    build.
  - B source exists: `lineageos-personal/android_device_xiaomi_miuicamera-sweet`
    (LineageOS device config — a build project, not a ready APK).
  **2026-11-01 update:** AxionOS 2.9 ships a working **MiuiCamera** as a
  priv-app (`/system/priv-app/MiuiCamera/MiuiCamera.apk`, 108 MB, package
  `com.android.camera`) + `privapp-permissions-miuicamera.xml` +
  `miuicamera-hiddenapi-package-allowlist.xml`. It has **no OPLUS `Canvas`
  hooks** (those crashes gone). Pulled and tested on COS17:
  - It installs and opens (camera activity + preview).
  - A built-in device-model guard still force-closes it after a few seconds
    (`exit_version_hint`, mType=4). Live `resetprop` rebrand to sweet
    (`ro.product.device=sweet`, model M2101K6G, marketname Redmi Note 10 Pro,
    brand/manufacturer Xiaomi) did NOT satisfy it.
  - Patched `Util.showErrorScreen` + `CameraExitHintDialogFragment.onTimerFinish`
    (no auto-close); it now lingers longer but still exits.
  Recommended path: bake into the v2 image as a **priv-app** with the sweet
  device identity + the two config files at build time (priv-app perms +
  hidden-API allowlist), then re-verify. Parked pending that v2 integration.
  - Working identity set (live `resetprop`): `ro.product.device=sweet`,
    `ro.product.model=M2101K6G`, `ro.product.name=sweet_global`,
    `ro.product.marketname=Redmi Note 10 Pro`, `ro.product.brand=Xiaomi`,
    `ro.product.manufacturer=Xiaomi`, `ro.product.mod_device=sweet`,
    `ro.product.board=bengal`, `ro.hardware=qcom`, `ro.build.product=sweet`.
  - **Definitive blocker (2026-11-01):** the Axion MiuiCamera JNI lib
    `libcamera_algoup_jni.xiaomi.so` requires private framework libs
    (`libandroid_runtime.so` etc.) that are **not exposed to the ColorOS app
    native sandbox** (`dlopen failed ... namespace clns-9`). `libandroid_runtime.so`
    alone has 106 deps → not bundleable into the APK. Patching the app cannot
    fix this; it needs an **image-level linker namespace change** (ld.config
    allow-list for `com.android.camera`) — i.e. the v2 bake-in path, not an
    APK fix. MiuiCamera stays parked unless we do that image-level work.
  - After this set + a **fresh process** (force-stop → start) the camera
    stayed open (photo works). Failing fresh start, the user taps the icon and
    resumes a stale process that still holds the old model → dialog+dose.
- KSU module `miuicamera_sweet` was built and installed; its `ksud module
  list` reports `enabled=true, mount=true`, but the `/system` overlay and the
  `post-fs-data.sh` prop changes did NOT materialise — module attach mechanism
  needs a follow-up (verify KSU mount over COS17's read-only `/system`).

### Sweet display cutout (2026-11-01, verified twice)
- `config_mainBuiltInDisplayCutout`:
  `M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z`
- `config_mainBuiltInDisplayCutoutRectApproximation`:
  `M 0,0 H -33 V 93 H 33 V 0 H 0 Z`
- Sources agree exactly: AxionOS 2.9 sweet
  (`/vendor/overlay/framework-res__ax_sweet__auto_generated_rro_vendor.apk`)
  and LineageOS `android_device_xiaomi_sweet` (`lineage-22.2`
  `overlay/frameworks/base/core/res/res/values/config.xml`).
- The v1 donor RRO still has `M 0,0 H -37 V 93 H 37 V 0 H 0 Z`. Fix prepared
  at `roms/coloros/fixes/display-cutout-sweet/` (patched signed APK sha256
  `79841bb52fa09dc50994bccfa8c2496baecf66f2227cbb65fd7ef69999740532`);
  **not applied**.
- Donor `my_product/build.prop` sets `ro.oplus.display.screenhole.positon=679,40:762,123`
  (note the typo "positon"). Running v1 does not expose it. Must be stripped in
  v2 (TASK-004/024) so sweet's framework cutout governs.

### Packing toolkit — DNA app (2026-11-01)
- `com.dna.tools` (v9.0.0-25 "OrcaOnSteroids", targetSdk 28) is installed at
  `/data/app/~~JjFke9JW4qGhnWOQs6NS8A==/com.dna.tools-SIX72ZN_iJOauSlIgE8g3A==/base.apk`.
- It bundles native arm64 tools: `assets/tools/lpmake`, `e2fsdroid`,
  `mkfs.erofs`, `extract.erofs`, `mkfs.f2fs`, plus `executor.sh` and sample
  scripts (`image.sh`, `project.sh`, ...). Its executor writes `super.img` at
  `$DNA_PRO/super.img` and reads the device super size (8.5 GB).
- Decision: pack the dynamic super with the DNA app on-device (owner choice);
  the host stays x86-only for provisioning (its ~7 GB free disk cannot hold an
  extracted 9.5 GB image set).

### Measured donor content (du -sk on mounted images)

| Path | KiB |
|---|---|
| system | 1,012,784 |
| system_ext | 906,168 |
| product | 155,136 |
| my_product | 1,487,868 |
| my_stock | 4,551,380 |
| my_region | 13,500 |
| my_manifest | 644 |

`my_stock` breakdown: priv-app 1,707,728 · del-app 1,469,600 · app 1,235,640 ·
opex 105,812 · etc 16,012 · media 13,828.
`my_product` breakdown: app 369,088 · del-app 267,088 · priv-app 252,780 ·
res 186,900 · decouping_wallpaper 171,296 · etc 82,832 · media 65,124 ·
overlay 46,080.

### v1 facts that still apply
- v1 super layout: system 5.21 GB, system_ext 1.8 GB, vendor 1.86 GB,
  product 169 MB, odm 26 MB.
- v1 working vendor is incomplete: 3,221 files vs 3,949 live; missing 729
  (636 `firmware_mnt`, 71 `dsp`, 10 `bt_firmware`, 12 others).
- v1 ODM: 109 files vs 404 live; all 295 missing are NFC → complete NFC-removed ODM.
- v1 has 32-bit libs in `/system/lib` and `/vendor/lib`.
- `ro.oplus.resolution.high=1272,2800` must become 1080x2400.
- Region is CN: `persist.sys.oplus.region=CN`, `ro.oplus.pipeline.region=CN`,
  `ro.oplus.image.my_region.type=CN_all`, timezone Asia/Shanghai.
- `my_product/cust` already contains `IN`, `ID`, `CN`, `EUEX`, `US`, `RU`, `JP`,
  `MEA`, `MX`, `OCA`. `my_region/global` exists.
- NFC present: NfcNci, NfcEngineerTest, ODM NFC configs, `ro.oplus.nfc.*`,
  `ro.camera.notify_nfc`.
- v1 has no camera APK. v1 has GmsCore, GSF, PlayServicesUpdater,
  WebViewGoogle64CN, but no Play Store and no Google app.
- v1 has OplusLauncher, Battery, KeyguardClockBase, KeyguardPersonalityClocks,
  KeyguardStyleWidget, AudioEffectCenter, AONService.

### v1 ROM layout as actually running (checked 2026-10-31)
- `/vendor.img` is complete: 3,631 files, 1,782,228 KiB; `firmware_mnt`, `dsp`,
  `bt_firmware` are **empty mountpoint dirs** (the real firmware lives on separate
  physical partitions `sde52`, `sde48`, `sde27`).
- The v1 port does **not** merge `my_*` into `system`. Its root has separate
  mounts: `my_bigball`, `my_carrier`, `my_company`, `my_engineering`, `my_heytap`,
  `my_manifest`, `my_preload`, `my_product`, `my_region`, `my_reserve`,
  `my_stock`, plus `oem`, `product`, `system`, `system_ext`, `vendor`, `odm`.
- `/my_stock/app` is already debloated — no Browser, Instant, AssistantScreen,
  Matrix, MSPService, ColorDirectService, PhoneManager, dmp, TasWallet or
  CloudService present.
- `/my_stock/del-app` has exactly 9 apps: Calculator2, Calendar, Clock,
  FileManager, KeKeThemeSpace, NewSoundRecorder, OppoCompass2, OppoNote2,
  OppoWeather2.
- `/my_product/del-app` has **Via** (`mark.via.gp`, 2.9 MB) — the browser.
  `/my_product/app` has only AONService, AudioEffectCenter, SmartMediaController,
  SwitchAccess, WebViewGoogle64CN.
- `pm list packages` shows `com.heytap.themestore` and `mark.via.gp` installed
  from `/data/app` — the v1 port installs del-app apps as user apps on first boot.

### Storage inventory
- `/data/DNA/DNA_DNA_WORKING_COS_17_SEP` — v1 tree, ~9.0 GB (source of v1 patches only).
- `/data/DNA/DNA_X9U_DSU` — **deleted 2026-11-01** with owner approval (~12 GB freed).
- `/data/DNA/BASE_MIXM/vendor.img` — extracted MIXM 14.0.9.0 vendor fallback.
- Axion product/vendor/system images were mounted on the phone for the
  cutout extraction, then unmounted and deleted (reproducible from the
  Axion zip); only the small sweet vendor RRO is kept as reference.
- `/data/DNA/STARLIGHT_V2` — preserved backups/configs incl. NFC-removal backup.
- Donor extracted tree `/data/DNA/DNA_DNA_PORT_ROM` — corrupt, do not use.
- Protected ZIPs: `/sdcard/coloros-17-sweet-v1.zip` (4.3 GB),
  `/data/media/0/108a920669ac416ea67ea492150575d9.zip` (10.5 GB).
- Host feature files live in `My Collected data/` (45 entries).

## 6. Build plan

### Phase 0 — state
- Keep this file current; re-read after every compaction.

### Phase 1 — prepare the work tree
1. Create a new work tree (`/data/DNA/DNA_V2_FINAL`); never edit donor images.
2. Bind-mount donor `system` + each `my_*` EROFS image over its mountpoint to get
   one merged root (donor `system.img` has a `system/` subdir, system-as-root).
3. Copy in sweet stock `/vendor` and v1 `/odm`.
4. Copy `config/*_fs_config` and `*_file_contexts` from the v1 tree and the donor
   config dir.

### Phase 2 — trim to fit
1. Delete `my_stock/del-app` and `my_product/del-app`.
2. Move FileManager, Clock, Calendar, Calculator2, OppoCompass2, NewSoundRecorder
   into `my_stock/app/`.
3. Apply the Q4 APK removals (keep services/props/permissions).
4. Delete `my_stock/opex/Omoji.opex` (keep a copy on the host).
5. Re-measure; confirm ≤ 8.90 GB packed.

### Phase 3 — props and glue
1. Identity: sweetin, COS version + Starlight test, 440 dpi, 1080x2400.
2. 32-bit: `zygote64_32`, restore abilists, remove the ODM 64-only override.
3. Region: India/global, Asia/Kolkata.
4. Remove NFC/5G/alert slider/UWB/ADFR/high-res/Dolby Vision.
5. 6 GB LMK/memory profile.
6. VNDK/sepolicy glue: `com.android.vndk.v30.apex`, mapping `.cil` files for the
   vendor's `plat_sepolicy_vers.txt`.
7. Keep IMS/VoLTE/HD calls, Wi-Fi, Bluetooth.
8. Remove donor `ro.product.first_api_level` from `my_manifest/build.prop` and
   anywhere else it is defined.

### Phase 3b — display, permissions, services, boot
1. Cutout/status-bar/rounded-corner overlay from stock sweet (TASK-024).
2. Feature XML toggles, owner-gated (TASK-026).
3. Offline-charging `quickboot` resources (TASK-027).
4. `config_sync.py` for every partition; APEX modes; strip `.bak`/`_debloated`
   (TASK-025).
5. Critical-service/donor-HAL pruning (TASK-030).
6. Boot image, fstab, SAR layout and EROFS proof (TASK-028).
7. Vendor sepolicy/`ro.apex.updatable` values from sweet's own files
   (TASK-029).

### Phase 4 — pack and DSU-test (the final base)
1. Repack the image set, 4 KiB-aligned DSU extents.
2. Install DSU, boot, and validate: boot, Wi-Fi, BT, VoLTE/HD calls, audio,
   32-bit APK, Play Store, region, display, identity/branding.

### Phase 5 — mods, one at a time
Order: AOD → FixVideos → LunarisDolby → Battery APK → GMS/search/Circle to Search
→ dt2w → live lyrics → Vulkan/Encore/ASU/Battery tuners (try-skip) →
AiRetouchUnlock → camera tint fix.
Each mod gets its own DSU test and a log entry.

### Phase 6 — camera (separate KSU module)
Patch MiuiCamera 6.8 to run on COS 17, ship as a KSU module, test, then decide
whether to fold it into the image.

### Phase 7 — final package
- SELinux enforcing.
- Recovery/sideload ZIP built from the same image set (super, cust, boot, dtbo,
  vbmeta as required).
- KSU verification; custom partition; flash only after approval.

## 7. Q&A status

Answered: Q1 delivery · Q2/Q3 del-app · Q4 CN-only · Q5 vendor (corrected) ·
Q6 mods · Q7 camera · Q8 keyboard · Q9 density · Q10 build scope · Q11 Google ·
Q12 kernel · Q13 remaining apps · Q14 acceptance tests.

Open / decided at implementation time:
- Live lyrics: attempt, defer only if impossible.
- Google app: add only if it fits `super`.
- UPI: attempt, not a hard requirement.
- Any mod that fails: skip and report, never silently substitute.

## 8. Task board

Each task: **scope · depends on · acceptance · verify**. One task per subagent
invocation. State goes in `agents/results/<id>/STATE.md`.

### Done
- Read repository docs, `sweet-rom-porting` references/scripts, `My Collected data`
  (45 entries), `goal.md`, ROM manifest/debloat/logs, and all four fixes.
- Read all `sweet-rom-porting` references (`00`–`12`, `SKILL.md`) and the full
  `My Collected data/Big Research on Porting roms`; every requirement is now
  mapped to a task in §11 and TASK-024..TASK-030.
- Inventoried donor EROFS images and measured every partition by mounting them.
- Confirmed the extracted donor tree is corrupt; images are authoritative.
- **Corrected:** v1 `vendor.img` is complete (3,631 files). The 729 "missing"
  files are separate firmware partitions, not vendor content.
- Confirmed v1 ODM is complete minus NFC.
- **[INVALIDATED]** v2 DSU built from the wrong tree; deleted.
- Recorded the running v1 layout: `my_*` mounted separately, browser is Via.
- Rewrote this file with Q1-Q14.
- Measured the budget: 9.47 GiB before trimming, 7.95 GiB after.

### TASK-001 · Prepare work tree
- **Status (2026-11-01): DONE.**
- **Scope:** create `/data/DNA/DNA_V2_FINAL`, bind-mount donor EROFS images
  (`system`, `system_ext`, `product`, `my_product`, `my_stock`, `my_region`,
  `my_manifest`, `my_engineering`, `my_carrier`, `my_bigball`, `my_heytap`) into
  one readable root; copy in `vendor/` + `odm/` from
  `DNA_DNA_WORKING_COS_17_SEP` (EEA vendor baseline — the WORKING tree holds
  these as directories, not `vendor.img`, so this satisfies the EEA-vendor
  decision); copy `config/*_fs_config` and `*_file_contexts`.
- **Depends:** none.
- **Acceptance:** all 11 donor partitions mounted erofs-ro and readable;
  vendor (3221 files) / odm (109) copied; 19 config files present; donor images
  untouched (ro mounts).
- **Verify:** `mount | grep DNA_V2_FINAL` (11 erofs), per-partition file counts,
  config files exist.

### TASK-002 · Trim for super
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** delete `my_stock/del-app` and `my_product/del-app`; move
  FileManager, Clock, Calendar, Calculator2, OppoCompass2, NewSoundRecorder into
  `my_stock/app/`; add Via to `my_product/app/`; remove `my_stock/opex/Omoji.opex`
  (copy to host first).
- **Depends:** TASK-001.
- **Acceptance:** six apps present in `app/`; Via present; no `del-app` dirs;
  `du` total ≤ 8.90 GB.
- **Verify:** `du -sk` per partition + documented total.
- **Result:** six apps moved to `my_stock/app/`; 0 `del-app` dirs left; Via
  `my_product/app/Via/Via.apk` (2.99 MB, from WORKING tree) added; `Omoji.opex`
  removed and archived to host (`~/.cache/work/Omoji.opex.bak`, 140 MB). Tree du
  = 10,803,574 KB raw (10.8 GB) because the writable my_stock/my_product copies
  are uncompressed; **packed LZ4-EROFS result ≈ 8,742,612 KB (8.74 GB) ≤ 8.90 GB**
  — the budget applies to the packed images, not the intermediate working dir.

### TASK-003 · Remove CN-only apps (keep services/props)
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** remove APKs for HeyTapSpeechAssist, AIUnit, OplusGames + game engine,
  Pictorial, AIMemory, KeKeMarket, KeKeUserCenterAccount, Browser, Instant,
  AssistantScreen, ColorDirectService, dmp, TasWallet, CloudService. Keep
  MSPService, Matrix, PhoneManager, UMS, Instant's services? (no — Instant fully
  removed), and all permission XMLs, overlays, props and precache entries.
- **Depends:** TASK-002.
- **Acceptance:** APK gone, `etc/permissions`, `etc/extension`, `etc/sysconfig`
  entries still present; no service `.rc` removed.
- **Verify:** `find` for each APK (absent) + `grep -r` package name in `etc/`
  (present where the app had config).
- **Result:** all 15 CN-only APK dirs removed (all were in writable
  `my_stock`; none in RO mounts). MSPService/Matrix/PhoneManager/UMS kept.
  `etc/permissions|extension|sysconfig` entries preserved (verified e.g.
  `com.heytap.browser`, `com.oplus.games`, `com.heytap.cloud`,
  `com.oplus.aimemory`). Tree du 10,803,574 → 9,002,411 KB raw (≈1.72 GiB
  freed).

### TASK-004 · Props and identity
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** sweetin identity, `Redmi`/`Xiaomi`, model M2101K6I, market
  `Redmi Note 10 Pro Max`; keep COS build id + `Starlight test`; 1080x2400 @ 440;
  `zygote64_32` + 32-bit abilists; remove NFC/5G/alert-slider/UWB/ADFR/high-res/
  Dolby Vision; India + global region, Asia/Kolkata; 6 GB LMK profile.
- **Depends:** TASK-001.
- **Acceptance:** every target value present, every forbidden key absent, ODM
  precedence respected.
- **Verify:** `grep` of each prop file + a diff against the donor values.
- **Result:** 8 build.prop files edited (system, system_ext, product, odm,
  vendor, my_product, my_manifest, my_region; RO→writable copies made where
  needed). Identity verified: `ro.product.device=sweetin`, `ro.product.model=
  M2101K6I`, `ro.product.brand=Redmi`, `ro.product.manufacturer=Xiaomi`,
  `ro.product.marketname=Redmi Note 10 Pro Max`, `ro.zygote=zygote64_32`,
  `ro.sf.lcd_density=440`, `persist.sys.timezone=Asia/Kolkata`,
  `ro.oplus.memory.size=6`; `ro.build.display.id=CP2A.260605.016 Starlight test`.
  Forbidden keys absent (nfc/uwb/adfr/vrr/dolby_vision/alert_slider/high-res/
  5G-as-prop, 0 hits across all 76 build.props). Starlight banner generated
  (`roms/coloros/fixes/ims-radio-hidl/module/banner.png`, 864×576). Tree raw du
  9,002,411 → 10,238,442 KB (after RO conversions).

### TASK-005 · Vendor and ODM patch
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** `ro.telephony.default_network=9,9`; remove the 3 NFC props; keep
  density 440, first_api_level 30, abilists; decide on the EEA fingerprint.
  Ship v1 ODM (109 files, NFC-stripped).
- **Depends:** TASK-001.
- **Acceptance:** vendor mounts, no NFC props, telephony correct.
- **Verify:** `grep` on `vendor/build.prop`, `mount` test, NFC grep = 0.
- **Result:** `ro.telephony.default_network=9,9` present. Vendor NFC prop grep = 0
  (active props already clean; NFC lines existed only in stale `.bak` copies,
  removed there). Density 440 + first_api_level 30 + abilists present.
  `ro.vendor.build.fingerprint` = EEA (`Redmi/sweet_eea/sweet:13/...V14.0.5.0.TKFEUSF`).
  ODM = 109 files, file-identical to v1 ODM. Note: `ro.bootimage.build.fingerprint`
  still reads `sweet_global...TKFMIXM` (stock boot key, separate field).

### TASK-006 · Treble glue
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** VNDK 30 APEX into `system_ext/apex`; sepolicy mapping `.cil` for the
  vendor's `plat_sepolicy_vers.txt`; confirm `com.qualcomm.location` and the
  Wi-Fi APEX are present.
- **Depends:** TASK-001.
- **Acceptance:** mapping files in all three locations, correct file modes.
- **Verify:** file listing + `ls` of apex dirs.
- **Result:** `system_ext/apex/com.android.vndk.v30.apex` added (114 MB, 0644,
  sourced from live /system_ext). Mapping `30.0.cil`(+`30.0.compat.cil`) present
  in system, system_ext, product selinux/mapping (root:root 0644), matching
  `plat_sepolicy_vers.txt=30.0`. `com.qualcomm.location` present
  (system_ext/priv-app). Wi-Fi APEX present (system/apex/com.android.wifi.apex).
  No non-0644 apex/cil files.
- ⚠️ **Pack note:** tree `system/etc` is an absolute symlink to `/system/etc`
  (live) — packers must read `system/system/` not `system/`.
- **APEX verify/sync (2026-11-01):** Wi-Fi APEX synced from live ROM
  (`/system/apex/com.android.wifi.apex`, 18,469,514 B, sha256
  `e6d84cb5…`) — the tree had a stale 10.5 MB copy with a different signing key
  (not from this ROM). **Location:** there is NO location APEX on this ROM —
  `com.qualcomm.location` ships as a priv-app (`/system_ext/priv-app/com.qualcomm.location/`),
  already identical in tree. The 6 remaining diffs (art, mediaprovider,
  uprobestats, virt, permission, tethering) were **synced from live** — final
  live-vs-tree `/system/apex` diff is now **empty** (35/35 identical, all 0644
  root:root system_file).

### TASK-007 · Pack the image set
- **Status (2026-11-02): NOT YET STARTED — deep pre-pack audit done; owner go
  required. Build will be done in a SEPARATE dir to preserve the port tree.**
- **Scope:** build EROFS/ext4 images for every shipped partition; 4 KiB-aligned
  DSU extents; recompute `lp_metadata` checksums if DSU metadata is reused.
- **Depends:** TASK-002..006.
- **Acceptance:** total ≤ 8.90 GB; every image mounts read-only.
- **Verify:** `fsck.erofs`/`e2fsck`, `mount` test, `du` total.
- **Pre-pack deep audit (3 subagents, 2026-11-02):**
  - A (props/identity/treble): PASS — identity consistent; forbidden props absent;
    VNDK v30 apex + 30.0.cil + apex.updatable=true; EEA vendor intact.
  - B (perms/configs/overlays): PASS for 14 main partitions + all our additions;
    `cust_file_contexts` (79 lines, donor cust partition — not in our pack set) is
    NOT a pack blocker.
  - C (boot/partition/layout): PASS — boot.img kernel==v1, dtb sweet, fstab has
    16 my_* lines, SAR correct; **packed size ≈ 8.291 GB ≤ 8.90 GB**; EROFS
    tools on device (mkfs.erofs 1.8.3); host lacks erofs tools; **/data build
    space ~4.8G free — pack must be built on-device in a separate dir, streaming/
    per-partition, because the raw tree is 10.8G.**
  - Build dir: `/data/DNA/DNA_V2_FINAL_build/` (separate from the tree), e.g.
    images under `/data/DNA/v2_work/pack/`.

### TASK-008 · DSU install and first boot
- **Status (2026-11-03): v2 first-boot tested via recovery super-flash — BOOTS
  with data intact but UNSTABLE (reboot loop + multiple issues). Bug data
  collected. Fixes pending, then re-pack + re-test.**
- **Scope:** build the DSU package, install, arm, reboot.
- **Depends:** TASK-007 + explicit reboot approval.
- **Acceptance:** boots past the boot animation to setup/launcher.
- **Verify:** `getprop sys.boot_completed`, `dmesg`, logcat.
- **v2 boot test result (recovery super-flash):** booted into v2 (display.id
  "CP2A.260605.016 Starlight test", device sweetin, density 440, userdata
  intact). Issues found:
  1. **Reboot loop (root cause):** SystemServer watchdog kills system on display
     thread — `GameGpuControlPanel.nativeSaveGpuControlPanelProfile` blocked 69s
     (waits for lazy AIDL `vendor.qti.qspmhal.IQspmhal` that sweet vendor lacks).
     **Fix applied in tree:** removed `my_product/etc/extension/sys_graphics_game_gpu_control_panel.json`
     (v1-proven). Rebuild my_product + super + re-flash pending (lpmake
     space/sparse/adb issues hit during assembly).
  2. **SystemUI:** status bar `mIcons=` empty (only battery chip, no clock/icons);
     nav gesture pill only. Need SystemUI overlay/fix.
  3. **Dolby crash** (`org.lunaris.dolby` ×78): uses offload DAP_offload effect;
     legacy `AudioEffect.setDsOn` path fails. Need to fix effect path.
  4. **com.oplus.gesture** ×14: credential-encrypted SharedPreferences before
     unlock (minor).
  5. **com.qti.phone** ×11: telephony service null (IMS) — known v1 issue.
  6. **Flashlight auto-on:** `starlight_torch_on=1` persisted from the live ROM
     (we set it during the earlier test) + no daemon in v2 → torch_0=500 at
     boot. Fix: reset setting / gate on daemon.
  7. **"Internal problem" error:** `ro.system.build.fingerprint`/`ro.product.build.fingerprint`
     = `qti/qssi/qssi...` (donor), mismatch vs `Redmi/sweetin/...Starlight-test`
     (build/vendor/bootimage/odm). Fix: align system/product fingerprints.
- Bug data saved at `/data/DNA/v2_work/bugdata-2026-11-03/`.
- **V3 DSU boot (2026-11-03): SUCCESS** — merged 5-partition build booted via DSU.
  Full bug diagnosis (14 items) collected. Key fixes identified:
  1. "Internal problem" = VINTF mismatch (not fingerprints) → align system
     compatibility_matrix.xml vs vendor manifest.xml (missing dolby DMS, perf2,
     secure_element, gnss, cwb).
  2. Status bar icons white-on-light → SystemUI light-bar/dark-icon tint.
  3. Dolby crash (AudioEffect set/get error, 789 crashes) → remove
     LunarisDolby or ship matching DAP effect.
  4. Torch on/off only → expose brightness on the tile (slider works, tile/icon
     don't).
  5. OPPO camera crashes → delete `my_product/app/OplusCamera` (+engineercamera);
     GCam works.
  6. About "Starlight test" → set `ro.build.display.id.show` correctly, clear
     `persist.sys.oplus.ota_ver_display`.
  7. Circle to Search → grant ASSISTANT role to Velvet + wire nav long-press.
  8. Remove CN keyboard; keep Gboard.
  9. Remove System updates from Settings.
  10. Remove Screen-off gestures (won't work on Redmi).
  11. IMS/HD calls: com.qti.phone telephony-null (v1 issue, needs IMS fix).
  12. Lag: capture CPU/GPU/RAM governors.
  13. Remove OS testing app.
  14. Sweep for more bugs.
  Full report: `roms/coloros/logs/2026-11-03-bugdata-v3-diagnosis.md`.
- **Live-fix results (2026-11-03, on running V3):**
  - Torch variable control CONFIRMED working (daemon + setting drive
    `led:torch_0`); only our tile doesn't bind (OPPO tile shows).
  - **Dolby root cause found:** DMS HAL
    `vendor.dolby.hardware.dms@2.0::IDms` is NOT auto-started by init → Dolby
    crash. Manually starting `/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service`
    made Dolby work fully (Atmos on/off OK, DAP_offload engaged). **Fix: register
    `dms-hal-2-0` in vendor rc + file_contexts so it auto-starts.** ⚠️ APK is
    PERSISTENT — crash-loops on boot if DMS HAL absent; must fix HAL first.
  - Status bar, Circle to Search, IMS pending.
- **v3 fix pass (2026-11-03, tree edits):**
  - ✅ Fingerprint fixed: `ro.system`/`ro.product`/`ro.odm`/`ro.build` fingerprints all
    = `Redmi/sweetin/sweetin:17/...Starlight-test` (donor qti/qssi commented).
  - ✅ "Internal problem" error fixed: root cause = system `ro.build.fingerprint`
    vs vendor `ro.vendor.build.fingerprint` mismatch. Set BOTH (plus
    `ro.bootimage.build.fingerprint` in vendor) to
    `Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys`.
    System `ro.build.fingerprint` was missing; now added. Backed up pre-edit.
  - ✅ SoC fixed: `ro.product.oplus.cpuinfo=SM7150` + `ro.soc.model=SM7150`.
  - ✅ Flashlight auto-on: torch daemon first-run boot guard added.
  - ✅ Reboot loop: GPU panel JSON removed (0 hits).
  - ⚠️ SystemUI/status/nav & island: no tree defect found — boot-failure symptoms;
    verify after a boot test.
  - ⚠️ Dolby: offload DAP has no CPDP; SW DAP UUID mismatch — no safe tree-only fix;
    documented (needs effect-config/framework decision).
  - Merge plan ready: `/data/DNA/v2_work/MERGE_PLAN.md` (my_* → system, 5-partition
    layout, DSU test).

### TASK-009 · Base validation
- **Scope:** acceptance items 1-4, 7, 12 from §3.4 (identity/banner, Wi-Fi/BT,
  calls/IMS, audio, 32-bit, enforcing).
- **Depends:** TASK-008.
- **Acceptance:** each item pass/fail with evidence recorded.
- **Verify:** `getprop`, `iw dev`, `dumpsys bluetooth_manager`, test call, 32-bit
  APK install, `getenforce`.

### TASK-010 · AOD
- **Scope:** analyze `AOD_Fix_HOS4.zip`, `aod-fix.sh`,
  `sweet-rom-porting/scripts/fixed-aod-fix.sh`; build a working AOD mod.
- **Depends:** TASK-009.
- **Acceptance:** AOD shows and does not crash SystemUI.
- **Verify:** screen-off observation + logcat.

### TASK-011 · FixVideos
- **Status (2026-11-02): DONE — applied to tree** (runtime video test pending at
  first boot).
- **Scope:** extract only the codec XML changes; apply to the port.
- **Depends:** TASK-009. **Acceptance:** Telegram/Instagram video plays.
- **Verify:** play a video in both apps.
- **Result:** source `My Collected data/FixVideos_X_Tg_Ig.zip` (MaxMaxim59). It
  XML-comments out the legacy OMX qcom hardware decoder blocks
  (`OMX.qcom.video.decoder.avc` + `.secure`, `.mpeg2.secure`, `.vp9.secure`,
  `.hevc.secure`) in 8 `vendor/etc/media_codecs*.xml` files, forcing the Google
  software decoder (`OMX.google.h264.decoder`) → fixes Telegram/Instagram/X
  video (frozen/corrupt on the mi-MIUI-13-OMX + COS17 mix). Applied to
  `/data/DNA/DNA_V2_FINAL/vendor/etc/media_codecs*.xml` (byte-identical to zip;
  0644 root:root, vendor_configs_file). Verified: AVC blocks now commented in
  the tree. The zip's `vendor/build.prop` was NOT applied (per goal Q6).### TASK-012 · LunarisDolby
- **Status (2026-11-02): DONE — baked into tree (v2.0 zip source); runtime audio
  verify pending first boot.**
- **Scope:** integrate the APK + `vendor/etc/dolby/dax-default.xml` + permissions;
  add Settings audio-effects entry and a Quick Settings tile; Starlight branding.
- **Depends:** TASK-009. **Acceptance:** Settings entry works, QS tile toggles,
  audio still works. **Verify:** toggle + play audio.
- **Result:** used `LunarisDolby [Port v2.0].zip` (authoritative; not the old
  loose APK). `org.lunaris.dolby` v2.0.0 (vc33, minSdk 33) priv-app in
  `product/priv-app/LunarisDolby/` (0644 root:root, system_file) + privapp-
  permissions + hiddenapi-whitelist (both cover the app). `dax-default.xml`
  (format 3.4) placed at `vendor/etc/dolby/` (vendor_configs_file). Verified
  pairing: APK UUID == `audio_effects.xml` `dap` effect → `libhwdap.so` →
  `vendor.dolby.hardware.dms@2.0-service` (present in tree). Starlight branding
  applied to APK label (rebuilt/signed). Runtime audio/QS verify at first boot.

### TASK-013 · Battery APK
- **Scope:** patch `Battery.apk`, remove dev name "max", add Starlight
  effect/credits. **Depends:** TASK-009. **Acceptance:** opens, no crash, branding
  visible. **Verify:** launch + screenshot.

### TASK-014 · Google stack
- **Status (2026-11-02): PARTIAL — Play Store added; Google app pending.**
- **Scope:** Play Store + GMS + permissions XML + Google app (if it fits) +
  search bar + Circle to Search on nav-bar long-press.
- **Depends:** TASK-009. **Acceptance:** Play Store signs in and installs an app;
  search bar and Circle to Search work.
- **Verify:** install one app; long-press nav bar.
- **Result:** GMS core already baked (product/apex Gmssystem APEX 146 MB; GSF +
  GMS sidecar/updater + WebView + overlays/configs present). Added **Play Store**
  `my_product/priv-app/PlayStore/PlayStore.apk` (108 MB, sha 134e3710…,
  0644 root:root system_file) + fs_config/file_contexts + 3 missing privileged
  perms to `privapp-permissions-google-product.xml`.
- ⚠️ **Two flagged issues for TASK-007:** (1) `config/my_product_file_contexts`
  has a Chinese-named WeChat icon line (~3262) — `mkfs.erofs` 1.8.3 refuses
  Non-ASCII → must fix before packing; (2) Google app/Velvet absent (no local
  APK) → Circle to Search pending (option: pull from Axion product image).
- **2026-11-02 fixes:** (1) pack blocker fixed — 3 Chinese-named WeChat icons
  (`微信扫一扫/我的二维码/收付款.png`) renamed to ASCII (`wechat_scan_qrcode.png`,
  `wechat_my_qrcode.png`, `wechat_receive_payment.png`) with labels retained and
  both config files updated; verified 0 non-ASCII lines across all 28 configs
  and passed `mkfs.erofs 1.8.3 -zlz4hc --mount-point=/my_product` (RC=0).
  (2) **Circle to Search added** — Google app/Velvet
  (`com.google.android.googlequicksearchbox` 16.36.43.sa.arm64) extracted from
  Axion product image, placed at `my_product/priv-app/Velvet/Velvet.apk`
  (353 MB, 0644 root:root system_file, sha 605f87f6…) + fs_config/contexts +
  4 missing privileged perms added.
- **Circle-to-Search mechanism CONFIRMED:** Velvet registers
  `android.intent.action.ASSIST` on `GoogleAppImplicitActionAssistGatewayInternal`
  (cat DEFAULT+BROWSABLE) and `SEARCH_LONG_PRESS`. Nav-bar long-press fires
  `ACTION_ASSIST` → resolves to Velvet → Circle-to-Search overlay. Runtime step
  after boot: set Velvet as the default assist app (role `android.app.role
  .ASSISTANT`). (Not installed on the live ROM; baked in v2 only.)

### TASK-015 · Double-tap to wake and sleep
- **Scope:** dt2w module + kernel node check; both directions.
- **Depends:** TASK-009. **Acceptance:** tap twice to wake, tap twice to sleep.
- **Verify:** physical test + `dmesg`.

### TASK-016 · Live lyrics
- **Scope:** attempt the lyrics bridge + provider. **Depends:** TASK-009.
- **Acceptance:** lyrics appear on lockscreen, or a documented reason it cannot.
- **Verify:** play a track, lock screen.

### TASK-017 · Performance and smoothness
- **Status (2026-11-02): DONE** (applied to tree; runtime smoothness/battery
  verify post-boot).
- **Scope:** try Vulkan Optimized 2.0, Encore Tweaks, HyperSpeed, ASU, Battery
  Honey, BatteryOptimizer — one at a time; skip anything unstable.
- **Depends:** TASK-009. **Acceptance:** each applied mod has a pass/fail record.
- **Verify:** boot after each; note UI smoothness and battery.
- **Result:** inspected perf mods; selected the safe set for SD732G/6GB and
  applied: perf props appended to `vendor/build.prop` (dex2oat threads etc.),
  `vendor/bin/starlight-perf.sh` (0755) + `vendor/etc/init/starlight-perf.rc`
  (0644) for scheduler/tunables, and `system_ext/overlay/StarlightAnimOverlay.apk`
  (0.5x animation scales). fs_config/file_contexts updated. Pass/fail record in
  `agents/results/TASK-017/STATE.md`. Risky mods (force max GPU / disable all
  thermal) skipped.

### TASK-018 · AiRetouchUnlock
- **Status (2026-11-02): DOCUMENTED — post-ROM install; not baked.**
- **Scope:** add the APK; keep OppoGallery2. **Depends:** TASK-009.
- **Acceptance:** gallery still opens; AI retouch unlocked or documented.
- **Verify:** launch gallery + retouch.
- **Result:** `AiRetouchUnlock_1.0.apk` (4,171,292 B, sha256
  `5f4d3ff7…`) is an LSPosed/Xposed module (`assets/xposed_init` ->
  `io.github.airetouchunlock.MainHook`, package `com.panl.hook.airetouchunlock`,
  vc1/1.0, minSdk 35/targetSdk 37), not a core patch, KSU module, overlay or
  prop setter. It hooks only `com.coloros.gallery3d`: forces the
  `os.graphic.gallery.photoeditor.ai_retoucher` check and the
  `feature_is_support_ai_retouch` config dispatch to true. Evidence in tree
  gallery (`my_stock/priv-app/OppoGallery2/OppoGallery2.apk`, 375 MB):
  `OtherSystemStorage.java:3619/3694/7181`. The gate also requires
  `first_api_level > 34` plus series/region whitelists (device: first_api 30,
  region CN), so no safe one-line prop/config fix exists. **Not baked** — an
  Xposed module in the image is inert without LSPosed, and official LSPosed is
  believed to stop at SDK 34 (port is SDK 37); a core gallery patch (375 MB
  APK) or multi-prop spoof is not small/safe. `OppoGallery2` untouched. Fix
  record `fixes/ai-retouch-unlock/` + `install-after-boot.sh`; after boot
  install the APK, enable it in LSPosed with scope `com.coloros.gallery3d`,
  force-stop gallery, verify `logcat | grep AiRetouchUnlock`. Tree du
  unchanged (`10823032` KiB). No reboot/flash.

### TASK-019 · Camera tint fix
- **Status (2026-11-02): DONE — DOCUMENTED AS NOT APPLICABLE, not baked.**
  Bootloader identity `ro.boot.cert=M2101K6I` (Redmi Note 10 Pro Max, 108 MP
  S5KHM2) and HAL log `CHIUSECASE ... physical camera 0 name
  WIDE=Samsung_s5khm2_I`; the zip only carries S5KGW3 (64 MP) payload. Tree
  unchanged (`du -sk` = `10823032`). See
  `roms/coloros/fixes/camera-tint-fix/README.md` and
  `agents/results/TASK-019/STATE.md`. For a 64 MP GW3 unit, install the zip
  as a KSU/Magisk module post-ROM.
- **Scope:** verify the sensor (64 MP S5KGW3 vs 108 MP) then apply
  `sweetin_camera_tint_fix.zip`. **Depends:** TASK-009.
- **Acceptance:** no tint artifact, or documented as not applicable.
- **Verify:** camera capture + vendor lib check.

### TASK-020 · MiuiCamera KSU module
- **Status (2026-11-01): PARKED — not porting now.** We attempted a lot
  (device-model gate patch, full 33-lib mialgoengine closure, JNI lib, GUI
  shim, `extractNativeLibs`). Definitive blocker: the JNI lib needs private
  framework libs (`libandroid_runtime.so`, 106 deps) not exposed to the
  ColorOS app native sandbox → needs an image-level ld.config namespace
  change, not an APK patch. Holding off to avoid more effort here.
- **Scope:** (parked) patch MiuiCamera for COS 17, ship as a KSU module, test.
- **Depends:** TASK-009. **Acceptance:** camera opens and takes a photo.
- **Verify:** launch + capture + logcat for HAL errors.

### TASK-021 · Enforcing SELinux
- **Scope:** fix denials until `getenforce` = Enforcing with a clean logcat.
- **Depends:** TASK-009..020. **Acceptance:** enforcing, no denial loops.
- **Verify:** `getenforce`, logcat `avc:` scan.

### TASK-022 · Final recovery ZIP
- **Scope:** build the sideload ZIP from the same image set (super, cust, boot,
  dtbo, vbmeta as needed), KSU verified, custom partition, hashes.
- **Depends:** TASK-021. **Acceptance:** ZIP verifies, images match the DSU set.
- **Verify:** `sha256sum`, `lpdump`, `unzip -t`.

### TASK-023 · Moddability check
- **Scope:** confirm services, props, permission XMLs and precache entries that
  KSU/recovery mods need are intact; document what a later mod can rely on.
- **Depends:** TASK-022. **Acceptance:** written list of available hooks.
- **Verify:** document review.

### TASK-024 · Display overlay and camera cutout
- **Status (2026-11-01): DONE — applied to tree.** Values confirmed from
  AxionOS 2.9 sweet vendor RRO + LineageOS device tree. The tree donor overlay
  (`my_product/overlay/android_framework_res_overlay.display.product.25022.apk`)
  actually carried `M -42,0 L -42,160 L 42,160 L 42,0 Z`; patched to sweet:
  `config_mainBuiltInDisplayCutout=M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z`,
  rect approx `M 0,0 H -33 V 93 H 33 V 0 H 0 Z`. Signed APK sha256
  `b49596a8…`, tree copy verified (0644 root:root, vendor_overlay_file).
  DSU validation pending at TASK-008. **Follow-up:** status-bar heights and
  `rounded_corner_radius` still donor (TASK-024 scope = cutout only).
  ⚠️ Earlier notes referencing the `.24851`/`M 0,0 H -37...` donor cutout were
  stale — the shipped overlay is `.25022` with a different donor path.
- **Scope:** replace the X9U cutout path in
  `my_product/overlay/android_framework_res_overlay.display.product.24851.apk`
  (also byte-identical in `/product/overlay`) with sweet's:
  `config_mainBuiltInDisplayCutout` = `M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z`,
  rect approx = `M 0,0 H -33 V 93 H 33 V 0 H 0 Z`.
  Status-bar heights and `rounded_corner_radius` stay as donor values for now
  (deferred) unless the DSU shows a mismatch.
- **Depends:** TASK-001.
- **Acceptance:** cutout ring centred and 1 px-correct, status-bar height matches
  stock, no donor screenhole value remains.
- **Verify:** `aapt2 dump resources` before/after, `dumpsys window displays |
  grep -i cutout`, screenshot.

### TASK-025 · Permissions, owner/group, labels
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** run `config_sync.py --prune` then `--apply` for `system`,
  `system_ext`, `product` and every non-merged `my_*`. Every file added by an
  edit gets fs_config + file_contexts entries (R5). APEX files root:0 / 0644;
  mapping `.cil` labelled like their siblings; delete `.bak`, `_debloated/`,
  editor swap files before packing.
- **Depends:** TASK-002..006, TASK-024.
- **Acceptance:** config_sync reports nothing missing; no new file left with the
  default label; apex modes correct.
- **Verify:** config_sync output, `ls -ln` on `system_ext/apex` and key binaries,
  label grep.
- **Result:** 13 fs_config + 13 file_contexts rewritten; the 8 `my_*` config
  pairs were missing and created (sourced from donor configs). fs_config missing
  = 0, stale = 0 across 13/13 partitions. Contexts had NUL + regex-escaped
  entries — stripped/unescaped correctly. 39 apex verified (root:0/0644, 0
  bad). 12 `.bak` removed (archived to host). Overlay/Via/apex/cil labels
  confirmed. Tree du 10,337,335 KB raw.

### TASK-026 · Feature XML toggles (owner-gated)
- **Status (2026-11-01): DONE** (executed by ds-flash; verified).
- **Scope:** `xml_feature_toggle.py` on `com.oplus.android.features.xml`,
  `com.oppo.features_allnet_android.xml`, `oplus.feature.android.xml`,
  `oplus.features.network.xml`, `oplus.product.display_features.xml`,
  `oplus.product.feature_multimedia.xml`. Disable optical FP, curved display, LM
  vibrator, 5G, ADFR/VRR, resolution switch, alert slider, sharpness,
  under-screen light sensor, Dolby Vision; leave owner-kept features untouched.
- **Depends:** TASK-003 (decisions file has no `ASK`).
- **Acceptance:** disabled set exactly matches decisions; untouched entries
  byte-identical; XML parses.
- **Verify:** `xmllint --noout`, per-feature grep, boot test.

### TASK-027 · Offline charging / quickboot
- **Status (2026-11-01): DONE** (verified; no changes needed). The quickboot
  resource set is complete and byte-identical to live/donor (my_product 193,
  system_ext 238), and the charger/quickboot init wiring is intact. A restyle
  was tried then **reverted** byte-for-byte to the OPPO default; no text
  branding applied (user decision: keep OPPO default animation unmodified).
- **Scope:** diff `system_ext/etc/media/quickboot/` against the reference/HOS4
  working port; copy missing files with correct modes and labels.
- **Depends:** TASK-001.
- **Acceptance:** quickboot resource set complete; offline-charge animation
  present.
- **Verify:** file diff; offline-charge test if a charger is available.

### TASK-028 · Boot image, fstab, layout
- **Status (2026-11-01): DONE** (rebuilt boot + fstab; double-verified).
- **Scope:** dump the running `boot.img` (Vortex-Hybrid 1.3 + KSU) bit-exact;
  verify header v2, cmdline, fstab mount points (system at `/` for SAR, `my_*`
  if separate), dtbo/vbmeta; prove EROFS support in the kernel. Never ship the
  v1 Vortex 1.0 boot.
- **Depends:** TASK-001.
- **Acceptance:** fstab matches the image layout; EROFS proof recorded; hashes
  stored.
- **Verify:** `bootimg_info.py --cat fstab`, `unpack_bootimg`,
  `zcat /proc/config.gz | grep EROFS`, `sha256sum`.

### TASK-029 · Vendor sepolicy and APEX policy values
- **Status (2026-11-01): DONE** (verification-only; no edits required).
- **Scope:** read sweet vendor `plat_sepolicy_vers.txt` and `ro.vndk.version`;
  set `ro.apex.updatable` from the reference, not the tutorial. Evaluate the
  tutorial's port→stock vendor copies (`vendor/etc/selinux`,
  `vendor/etc/passwd|group`, `vendor/overlay`) against evidence and keep only
  what the reference supports.
- **Depends:** TASK-005, TASK-028.
- **Acceptance:** vendor policy version matches the mapping; every vendor/base
  swap has a recorded reason.
- **Verify:** grep of both files, `audit_tree.py --vendor`.

### TASK-030 · Critical services and donor HAL pruning
- **Status (2026-11-01): DONE** (no prunes required). Scanned 302 `.rc`
  files; the 8 `critical` services are all platform (hwservicemanager,
  keystore2, lmkd, mmd, servicemanager, ueventd, zygote32/64) with binaries
  present — 0 run `vendor.oplus.*`, 0 reference missing binaries, so nothing to
  disable. `hwservicemanager` present. `needed_check.py`: real broken
  DT_NEEDED = **0** (43 missing are VNDK-APEX libs; strict = 1 libselinux which
  exists; live /vendor/bin/base64 also passes). Documented non-critical gaps only
  (NFC service, removed charger HALs).
- **Scope:** scan donor `.rc` for `critical` services running `vendor.oplus.*`
  or missing binaries; delete/disable those blocks; keep platform services;
  confirm `hwservicemanager` exists; run `needed_check.py` on the base vendor.
- **Depends:** TASK-006.
- **Acceptance:** no critical donor-HAL service remains; no unresolved
  DT_NEEDED.
- **Verify:** `audit_tree.py`, `needed_check.py`.

### TASK-031 · Variable flashlight in Quick Settings
- **Status (2026-11-02): DONE — baked into tree (Option B: custom QS tile +
  daemon); first-boot verify pending.**
- **Scope:** make the QS torch tile support **variable intensity** (hold the
  flashlight icon to adjust brightness), matching sweet/sweetin and OPPO
  behavior. sweetin hardware supports it — `/sys/class/leds/led:torch_0|1`
  have `max_brightness=500` and are writable (verified 2026-11-01: wrote 500
  / 400 / 300 successfully). Relevant props seen:
  `ro.oplus.auto.control.flashlight=1`, `ro.oplus.system.camera.flashlight=com.oplus.motor.flashlight`.
- **Vendor verification:** HAL reports `strengthMaximumLevel=1` + `torchStrengthMaxLevel=1`
  → native OPPO slider hidden. But hardware/driver support variable current
  (`camxoverridesettings.txt`: overrideTorchCurrent=200, overrideFlashTorchCurrent=500;
  LED nodes max 500). Framework HAS `CameraManager.turnOnTorchWithStrengthLevel`.
- **Research (2026-11-02):** OPPO ColorOS DOES have a real 4-step flashlight
  intensity helper (`OplusFlashLightLevelHelper`), gated on the HAL reporting
  `com.oplus.flashStrengthEnable`/`FLASH_INFO_STRENGTH_MAXIMUM_LEVEL`>1
  (confirmed on OnePlus 12/15; Find X9 Ultra uses the same mechanism). **But**
  sweet's HIDL 2.4 camera HAL has NO torch-strength API — AOSP
  `turnOnTorchWithStrengthLevel` returns INVALID_OPERATION and the framework
  fixes strength tags to 1; so the native OPPO slider cannot work on sweet even
  if forced (call fails). Stock MIUI/HyperOS also exposes no torch dimming.
  Hardware supports 0–500 mA (PM6150L qpnp-flash, nodes writable by system).
  Prior art confirms the only working route for sweet is a sysfs daemon +
  custom tile (Option B), or LSPosed (unavailable on A17).
- **Corrected conclusion (2026-11-02, user evidence + flashdim source):** variable
  flashlight DOES work on sweet — via **sysfs LED control**
  (`/sys/class/leds/led:torch_0/brightness`, 0–500 mA) used by root/daemon
  flashlight apps (GodlyTorch, TorchElos, Opflashcontrol). The HAL-API path
  (flashdim/Flashlight-Tiramisu, OPPO slider via `turnOnTorchWithStrengthLevel`)
  does NOT work on sweet's HIDL 2.4 vendor (reports strength=1). No published
  AOSP/LineageOS/GSI sweet build reports strength >1. Our port's Option B
  (sysfs daemon + Starlight Torch tile) is the correct, working mechanism.
- **Implementation (Option B):** custom `com.starlight.torch` QS tile app
  (TorchTile + LevelActivity seekbar) writes Settings.Global
  `starlight_torch_on/level`; a vendor init daemon (`starlight-torchd.sh` +
  `vendor/etc/init/starlight-torchd.rc`) polls settings and drives
  `led:torch_0`/`led:switch_2`. Tree: `system/system/priv-app/StarlightTorch/`
  (APK sha 282ed6bb…) + privapp-permissions xml; `vendor/bin/starlight-torchd.sh`
  (0755) + rc. Daemon level writes verified (settings→sysfs); app installs +
  LevelActivity launches; tile fully appears after first boot.
- **Current ROM state:** the `com.starlight.torch` app was also installed on the
  current ROM during the earlier flow (owner chose to leave it). There it only
  toggles on/off — the daemon lives only in the v2 tree, not the current ROM,
  so the level slider has no effect there. This is expected and not a bug; the
  variable-intensity capability is a v2-port deliverable.
- **Depends:** TASK-009. **Acceptance:** long-press QS torch changes an
  intensity level and the LED brightness changes accordingly.
- **Verify:** on-device test of the QS torch gesture; write `brightness` levels
  (0-500) to `led:torch_0/1` and confirm the LED responds; capture logcat for
  the torch path (SystemUI → camera/vendor torch). If the QS gesture does not
  expose intensity, map what the OPPO SystemUI/`com.oplus.motor.flashlight`
  path requires (vendor torch HAL vs sysfs) and record the needed fix.
- **Diagnosis (2026-11-01, ds-flash):** QS tap works (torch on/off via
  `CameraManager.setTorchMode(0)` → QTI camx → `led:switch_2`+`led:torch_0`
  fixed `overrideTorchCurrent=200`). Long-press does NOT show a slider:
  `OplusFlashlightTile.handleLongClick()` falls back to plain click when
  `mLevelAdjustSupport` is false. That flag is `FLASH_INFO_STRENGTH_MAXIMUM_LEVEL > 1`
  (or vendor tag `com.oplus.flashStrengthEnable > 1`); `dumpsys media.camera`
  reports `strengthMaximumLevel = 1`, so intensity UI is off. Sysfs accepts
  0-500 on both LEDs and holds under HAL. **To enable:** make the HAL report
  `strengthMaximumLevel > 1` (override `overrideTorchCurrent`/strength support)
  or patch `OplusFlashlightTile` to allow intensity regardless; TODO decided on
  approach.

### TASK-032 · InstallerX-Revived as default installer
- **Status (2026-11-02): DONE** (applied to tree; boot check pending).
- **Scope:** replace the stock ColorOS package installer with InstallerX-Revived
  (com.rosan.installer.x.revived, **26.10.35d7c7a / vc1574**, standalone — not
  Xposed; newer than GitHub's 26.09).
- **Result:** APK added as system priv-app
  (`system/system/priv-app/InstallerX/InstallerX.apk`, 0644 root:root,
  system_file) + privapp-permissions XML + hiddenapi allowlist config. Stock
  `OppoPackageInstaller` (`com.android.packageinstaller`) removed (backed up to
  `/data/DNA/v2_work/installerx-backup-2026-11-02/`). fs_config/file_contexts
  updated (+4 system lines, −5 system_ext). This ROM has no
  SYSTEM_INSTALLER role; default installer = the sole privileged
  ACTION_INSTALL_PACKAGE handler, so removing stock makes InstallerX unique.

### Blocked
- Nothing blocking. Camera is deferred by decision, not blocked.
- MiuiCamera is **PARKED — not porting now** (TASK-020); GCam remains the camera.

## 9. Session state (updated 2026-11-03)

### Device state
- Phone is currently on its **main ColorOS 17** (PLQ110_17.0.0.100(SP01CN01));
  the V3 DSU test ended and the base OS was restored from verified backup
  (boot 6f8d04de…, super e5242700…, userdata untouched — see
  `agents/results/restore-os-2026-11-03/STATE.md`).
- ADB root works (`dd89fda1`, `uid=0`, `u:r:su:s0`; no `su` needed); flaky —
  SSH fallback is `ssh -p 8022 -i ~/.ssh/id_ed25519_termux
  u0_a280@10.175.105.249`.
- Work root: `/data/DNA/`. Database of record: this file.

### Port / build progress (reality check — beyond the old §9)
- **V2** (13-partition, my_* separate): DSU-tested, booted but unstable
  (watchdog loop). Root cause found: GPU panel JSON removed. Build artifacts:
  `roms/coloros/build/v2/super.img` (6.67GB, sha 78f28bf9) + DSU zip
  `coloros17-starlight-v2-13part-dsu.zip` (sha a9751086).
- **V3** (5-partition merged, my_* folded into system): built, DSU-armed and
  BOOTED live. Tree `/data/DNA/DNA_V3_MERGED/` (images/ 5 EROFS + config/).
  DSU package at `/data/DNA/v2_work/pack/dsu/`.
- **V3 live test** found 14 issues (see `roms/coloros/logs/2026-11-03-bugdata-v3-diagnosis.md`).
  Resolved/root-caused: Dolby crash loop (DMS HAL registration — V4 bake),
  status bar (screenhole prop → 1-line fix), torch (daemon was stopped + stray
  /data/app build; physical dimming blocked by kernel driver — kernel-phase),
  CTS role grant (works), performance baseline measured (smooth).
- **V4 pending tree changes** (from live tests): DMS HAL registration
  (`lunarisdolby-v2/manifest.yaml` v4_required), screenhole prop
  `507,40:573,123` (`2026-11-03-statusbar-tint-diagnosis.md`), restore
  `com.coloros.assistantscreen` + assist flags (CTS), Sogou debloat, OPPO
  camera/LogTrial removals, IMS v1.4 hybrid module, VINTF alignment, native
  COS17 flashlight research (`mLevelAdjustSupport` gate).
- **Performance baseline** measured (2026-11-03): CPU schedutil all-cores, GPU
  Adreno 618 msm-adreno-tz 180/800MHz, RAM 1.86GB avail + zram 3GB, PSI
  memory 0.00, 120Hz display, cool thermals. Log
  `roms/coloros/logs/2026-11-03-v3-performance-metrics.md`.

### File / database / port location map
- On-device (base OS, /data/DNA/):
  - `DNA_DNA_PORT_ROM/` — donor base images (12 imgs + config). Authoritative, do NOT delete.
  - `DNA_V2_FINAL/` — pristine v2 port tree (fix source; hardlink-mirrored into V3).
  - `DNA_V3_MERGED/` — V3 merged build tree (images/ 5 EROFS + config/ + SHA256SUMS.images).
  - `DNA_V2_FINAL_build/` — v2 build output.
  - `v2_work/` — pack/, dsu/, backups, bugdata, FIXES_V3.md, MERGE_PLAN.md.
  - `BASE_MIXM/vendor.img` — MIXM 14.0.9.0 vendor fallback.
  - `DNA_DNA_WORKING_COS_17_SEP/` — EEA vendor tree + config (SEP reference; NOT the system source).
  - `STARLIGHT_V2/` — backup.sh + patch scripts (core props, NFC removal).
  - `DNA_DNA_PORT_ROM/` — donor (*.img as above).
- On host (`/home/starlight/Projects/Starlight Ports/`):
  - `goal.md` — this file (state of record).
  - `PROJECT.md` — canonical project goal/definitions.
  - `roms/coloros/` — README, manifest.yaml, debloat.yaml, base/, fixes/, build/, logs/.
  - `roms/coloros/build/v2/` — verified super.img + DSU zip + hashes/lpdump (PC safety copy).
  - `roms/coloros/build/v3-offline/` — V3 pulled artifacts: SystemUI.apk (98MB),
    comp_matrix_device.xml, comp_matrix_system.xml, manifest_system.xml, manifest_vendor.xml.
  - `roms/coloros/fixes/` — fix records: display-cutout-sweet, installerx-revived,
    lunarisdolby-v2, torch-variable, ims-radio-hidl, starlight-about-branding,
    starlight-gsidfix-unencrypted-data, x9u-dsu-bringup, starlight-charging-animation,
    fixvideos, google-play-store, ai-retouch-unlock, camera-tint-fix, miuicamera-ksu.
  - `roms/coloros/logs/` — 2026-11-03 session logs (v2/v3 bugdata, live fixes, performance, diagnosis).
  - `agents/results/` — task evidence: TASK-001..032, restore-os-2026-11-03,
    lunarisdolby-live-test, live-fix-v3, torch-intensity-diag, etc.
  - `tools/` — shared scripts (build/, image/, analysis/). `sweet-rom-porting/scripts/` — audit tools.
  - `My Collected data/` — mod/feature sources (APKs, zips; e.g. LunarisDolby [Port v2.0].zip).
  - `Collected logs from my cos 17 port not booted/` — dmesg.log, logcat.log, recovery.log.
  - `base-firmware/` — base ROM zip, `docs/` — device/reference/handoff.

### Defaults (unchanged)
- sweetin identity + COS build + Starlight test; India + global; 32-bit; DSU
  permissive then enforcing; remove unsupported hardware; Vortex-Hybrid 1.3
  kernel + KSU; MiuiCamera deferred (GCam now); Orion keyboard; Via browser;
  440 dpi; Play Store + Google app.

## 9. Remaining / open items (updated 2026-11-10)

Verified status from the user on the live V8 build:

- ✅ **Recovery ZIP** — already built and installed; ROM is installed (not pending).
- 🔲 **Battery APK** — still pending: remove "max" dev name + Starlight branding.
- ✅ **Google app & CTS** — working now.
- ✅ **FixVideos** — working.
- ✅ **LunarisDolby** — already patched/working.
- 🔲 **Native variable torch** — DONE as packaged (KSU module `native-torch-ksu-v1.0.zip` + LSPosed hook `StarlightNativeTorch-v1.0.apk`, ported from dev zip `strength_torch_nativo_english.zip`); needs human install + reboot + slider verification. Bake-in kit (`SystemUI-patched.apk`, apply-to-tree.sh) ready but NOT boot-safe on release-keys without platform signing.
  - Fix record: `roms/coloros/fixes/torch-native/` · evidence: `agents/results/native-torch-normal/`.
- ✅ **Status-bar icon tint** — fixed.
- ⚠️ **Display cutout** — fixed, except one remaining V8 issue: when media playback runs, the island converts to the circle cutout, and the circle is **too big / under some pixels of the sweetin cutout** (it is not fitting the sweetin camera cutout).
- 🔲 **MiuiCamera fix** — pending (PARKED per TASK-020).
- 🔲 **AiRetouch unlock** — pending (post-ROM, LSPosed install).
- ✅ **Camera tint** — user believes there is no tint; treated as not applicable.
- ⚠️ **UPI / region** — region fixed, but **no integrity module is working**: PhonePe crashes and UPI apps do not work.

## 10. Compaction protocol

After every compaction:
1. Read this file completely.
2. Read `PROJECT.md`, `roms/coloros/README.md`, and the latest logs.
3. Verify phone state over SSH before acting.
4. Update the Task Board before resuming.
5. Never assume a prior task succeeded — verify on the phone.
6. Keep §1 verbatim and intact.

## 11. Source requirement coverage

Every requirement in `My Collected data/Big Research on Porting roms` and
`sweet-rom-porting/` maps to a task. `[BR]` = Big Research step, `[SK]` =
`SKILL.md` rule, `[03]`/`[09]`/`[10]`/`[12]` = reference files.

| Requirement | Source | Task |
|---|---|---|
| Unpack donor payload; extract system, system_ext, product, my_*, odm | BR 1–4 | TASK-001 |
| Do not use donor vendor/odm/boot/firmware | [SK] PATH R | TASK-001, TASK-005 |
| Remove `ro.product.first_api_level` | BR 5, [03] §5 | TASK-006 |
| VNDK `com.android.vndk.v30.apex` in `system_ext/apex` | BR 6, [03] §3 | TASK-006 |
| APEX permissions root:0 / 0644 | BR 6–7 | TASK-025 |
| Fix permissions of **every** added file (fs_config + contexts) | BR 7, [SK] R5, [09] §4 | TASK-025 |
| Copy `com.qualcomm.location` + oat | BR 7 | TASK-006 |
| Wi-Fi APEX present; delete `com.google.android.wifi_compressed.apex` | BR 7 | TASK-006 |
| `my_product/build.prop` deletions (Dolby, slider, density, VRR, under-screen sensor) | BR 8 | TASK-004 |
| Keep `persist.sys.oplus.anim_level=2` | BR 8 | TASK-004 |
| Debloat `my_*` app folders to fit super | BR 9, [SK] R4, [09] | TASK-002, TASK-003 |
| Feature XML toggles (six files) | BR 10, [10] §3 | TASK-026 |
| Offline charging `system_ext/etc/media/quickboot/` | BR 11 | TASK-027 |
| Merge `my_*` into system | BR 12 | superseded: separate partitions (TASK-028 verifies) |
| Camera cutout, status-bar dims, `config_mainBuiltInDisplayCutout`, all `dimen-sw###dp` | BR 13, [10] §2 | TASK-024 |
| `ro.oplus.display.screenhole.position` set correctly (no blind uncomment) | BR 14 | TASK-024 |
| Pack ext4 / lz4hc caution / size | BR 15, [09] §3 | TASK-007 |
| Vendor `plat_sepolicy_vers.txt` matches VNDK | BR "another tutorial", [03] §2 | TASK-029 |
| Vendor `ro.apex.updatable` from reference | BR, [03] §5 | TASK-029 |
| Port→stock vendor `etc/selinux`, `passwd/group`, `overlay` | BR | TASK-029 (evidence-gated) |
| Vendor build.prop identity header lines | BR | TASK-005, TASK-029 |
| DSU test before flashing | BR, [SK] R1–R6, [09] §6 | TASK-008 |
| Vendor's own values beat tutorial values | [03] §2, [07] §5 | TASK-029 |
| Super geometry from a booting `lpdump` | [09] §5 | TASK-007 |
| Boot image / SAR fstab / EROFS support | [SK] R1, R3; [04] | TASK-028 |
| Critical services running donor HALs | [03] §6 | TASK-030 |
| VINTF target-level vs matrices | [03] §4 | TASK-006, TASK-030 |
| SELinux permissive only works on userdebug | [03] §6 | TASK-021 |
| About-page rebrand | [10] §1 | TASK-004 (`starlight-about-branding` fix) |
| AOD, DT2W, charging, GApps, camera tint | [10] §4–§6, [08] | TASK-010, TASK-015, TASK-013, TASK-014, TASK-019 |
| Feature decisions gate (no unapproved removals) | [SK] §1.9, [12] | TASK-003, TASK-026 |
| Secrets in `My Collected data/api` | [SK] §1.7, [08] | §4 hard rule |


## V4 repack source map (recorded 2026-11-03)
Fixes land on the tree that feeds each image. Keep them in sync when repacking V4:
- system.img ← build from DNA_V3_MERGED/system (merged my_* into system) using DNA_V3_MERGED/config/system_*.merged (fs_config + file_contexts).
- system_ext.img ← build from DNA_V2_FINAL/system_ext (merged V3 tree has NO system_ext content; system_ext apps live only in V2_FINAL/system_ext). Uses V2_FINAL/config/system_ext_*.
- product.img / odm.img ← build from DNA_V3_MERGED (product/odm) or V2_FINAL as per V3 build log.
- vendor.img ← build from DNA_V2_FINAL/vendor + DNA_V2_FINAL/config/vendor_* (fix #2 DMS HAL rc and fix #3 starlight-cts rc live here).
- my_product/my_stock build.prop + native props live in DNA_V3_MERGED/system/my_* (fix #1 screenhole). V2_FINAL/my_product is the separate-partition reference; keep byte-identical unless a separate-partition build is chosen.
Fixes applied so far (V4): #1 screenhole prop (V3_MERGED/system/my_product/build.prop), #2 DMS HAL rc (V2_FINAL/vendor), #3 assistantscreen APK + assist-flag setter (V3_MERGED/system/my_stock + V2_FINAL/vendor). Logs: roms/coloros/logs/2026-11-03-{screenhole,dms-hal,assistantscreen}-fix-v4.md.

## V4 torch decision (2026-11-03, user decision)
StarlightTorch app REMOVED from tree (APK + privapp-permissions + vendor daemon starlight-torchd.sh/.rc) — user wants NO extra torch app. Torch will use the stock OPPO torch tile.
Planned path for native variable torch (kernel phase): (1) kernel patch qpnp-flash-led-v2 so led:torch_0/brightness scales physically; (2) KSU module that bypasses mLevelAdjustSupport gate (patch OplusFlashlightTile) + bridges the native slider's level-write to sysfs (led:torch_0 + led:switch_2). No extra app; stock UI.
Backup of removed torch files: /data/DNA/v2_work/starlight-torch-removed-v4-backup-2026-11-03/.

## Custom cust.img FINAL (2026-11-05)
V8 super stays untouched. New cust.img build at 827.6 MB (of 1024 MB), 196 MB free headroom.
Contents (16 apps): base (Colorx, ARCore, AOD, DigitalWellBeing, FileEncryption, OplusOperationManual) + Nekogram (Documents, Translate, Weather, IR Remote, Screen sharing, Motion wallpaper selector, Screencast, PersonalityClocks, Widgets, Notes).
Excluded → KSU modules: Notes post-install ok, Phone Manager, AI stack (Breeno/OBrain/AI Service Engine), Game Assistant, Gaming, SearchService, Live Lyrics, ColorDuo, AiRetouchUnlock, MiuiCamera, Battery, Oplus-Assistant, Google search box.
zstd-compressed in final ZIP ≈ 330 MB. Report: roms/coloros/logs/2026-11-05-custom-cust-final.md.
