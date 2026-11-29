# Module archive scan — 2026-11-26

Read-only scan using `unzip -l/-t/-p | sha256sum`. No extraction, no device changes, no deletions. (The Read tool cannot parse binary ZIPs; `unzip` was used instead.)

## 1. ColorUI 17.0 — KayokoProject / @FifthSnow (three zips in `Downloads/`)

| Archive | Bytes | Whole SHA-256 | Entries | CRC |
|---|---:|---|---:|---|
| `ColorUI 17.0 @KayokoProject - @FifthSnow.zip` | 49,926,825 | `f32fd7e047a0973535d673fe9e0ba51bbd77c6ad9f15aeb6016019ece17bb4c8` | 42 | PASS |
| `… - @FifthSnow(1).zip` | 82,211,695 | `1a35a8fd5140f2e85e6c505ad44694e22d0082f3fca12cd002324e311169e8e7` | 48 | PASS |
| `… - @FifthSnow(2).zip` | 152,761,842 | `eaa5e7d6db74957f212bb6c0fcf2c7b1b7eaeef259ec240d2b461097a4a759a2` | 43 | PASS |

All three are valid Magisk/KSU-flashable theme modules (`id=ColorUI`, versions 17.0.0.1 / 17.0.0.3 / 17.0.0.2 respectively), Android 17 only.

Contents: RRO overlays (Launcher, SystemUI, battery/QS icons, OTA card, smart sidebar, wallpaper picker, etc.), blur/animation props in `system.prop`, and `post-fs-data.sh` bind-mounting the 00_ColorOS15 charging/ambient wallpaper MP4 from `my_product`. Variants:
- base: 47.7 MB MP4, small Launcher/SystemUI overlays, version 17001.
- (1): rewritten installer brand/Mountify gates + interactive "Material You" selector; adds `BannerSet.apk`, `Battery.apk`, `BatteryColors.apk`, `Notificationmanager.apk`, `PhoneManager.apk`, `Setting.apk`; version 17003.
- (2): 123.5 MB MP4, larger Launcher overlay, `BannerSet.apk`; version 17002.

No duplicates (all three whole-archive hashes differ). No fonts, framework patches, `service.sh`, sepolicy, SELinux, Zygisk, keystore, keybox, SusFS or Play Integrity hooks. `ro.oem_unlock_supported=0` in `system.prop` is just an OEM prop.

**Integrity impact:** none expected — overlays and a wallpaper bind-mount do not touch boot state, keybox, attestation or appcompat overrides. The (1) variant requires Mountify and had a rewritten installer; prefer base/(2) if stability matters.

## 2. Starlight GSIDFix for Android 17 sweetin

Path: `roms/coloros/fixes/starlight-gsidfix-unencrypted-data/artifacts/Starlight-GSIDFix-Android17-sweetin-v17.1-starlight.1.zip`
Size: 360,501 B; SHA-256 `e9ec01c9928de9fa3735d2f463330ae39c444accc24eff97f28fa800ffc731f3`; CRC PASS; 18 entries.

- Patches `bin/gsid` (arm64, 887,624 B, SHA `a1dfbbd5…`) from device-exported Android 17 `gsid` (`7dd2a8fb…`) at offset `0x6ad78`. Rewrites `MapImageDevice`'s "cannot use device-mapper" branch to a **loop-backend fallback**, fixing `/data must be mounted on top of device-mapper` on unencrypted `/data`. No Android/firmware hash whitelist; exact instruction check at build time only.
- `service.sh` waits for boot completion, skips during DSU or if gsid is busy, enters PID 1 mount namespace (`nsenter -t 1 -m`), copies patched gsid to tmpfs `/dev/gsid-fix17` (0700), labels it `gsid_exec`, bind-mounts over `/system/bin/gsid`, validates with `gsi_tool status` (15 s), and auto-rolls back on failure. Logs to `/data/adb/modules/GSIDFix/activation.log`.
- `rollback.sh`/`uninstall.sh` restore stock gsid. No fstab, init rc, prop, resetprop or sepolicy edits; SELinux stays Enforcing.
- Assumptions: arm64, Android 17/API 37, unencrypted F2FS `/data` on `/dev/block/sda15`, single-file GSI under `/data/gsi/`, root + `nsenter` + tmpfs + `gsi_tool`. Built from one firmware (`OS4.0.0.37.XBLCNXM`) — not generic.
- Risks from its own docs: full GSI install/boot not verified; DSU boot not verified; late activation only after boot; internal inconsistency (module targets ColorOS 17 sweetin while `customize.sh` prints HyperOS); upstream GPL-2.0 license/attribution must be preserved.

**Integrity impact:** none expected — it only replaces `gsid` after boot for DSU/GSI support; it does not touch keybox, keystore, props or boot state.

## Conclusion

### Later addition: ColorUI (3) — 17.0.0.4 / 17004
Path: `Downloads/ColorUI 17.0 @KayokoProject - @FifthSnow(3).zip`; size 116,984,134 B; SHA-256 `14bf1383d22ffa6a94dc60b7e394a1f8ea84d68b112bf678ae12f7c6d2dd8fe9`; CRC PASS; 80 entries (52 files).
- Same blur props and wallpaper bind-mount as the other three.
- 31 overlay APKs including explicit `MaterialYou`/`Normal` pairs for Launcher/Setting/SystemUI, gestural-nav overlay, Battery/PhoneManager/Notificationmanager, and the PUI icon set. Wallpaper MP4 27.4 MB.
- New: 9 `.ogg` sound replacements (USB, volume panel, low-battery, Effect_Tick, Lock/Unlock) and a bootanimation choice (OPPO Find X vs OnePlus ColorOS) via volume keys.
- Gacha season is written into the `version` string; `module.prop` ships with an empty version.
- Hard gates: brand must be OPPO/OnePlus/realme **and Mountify must be installed**, otherwise installer aborts. Android >= 14.
- Installer risks: unbounded volume-key `getevent` loops (hangs under adb/recovery), `unzip -o` re-extracts all 118 MB into the module dir, hardcoded `/my_product` bind-mount, no uninstall/restore logic.
- No keybox/keystore/Play Integrity/Zygisk/sepolicy hooks; only `set_perm … u:object_r:system_file:s0` on the 9 `.ogg` files.

Version order note: (1)=17003 is newer than (2)=17002; (3)=17004 is the newest.

None of the scanned archives modify the OTA's Play Integrity chain (appcompat overrides, `cos_keybox_file` policy, keybox, KeyMint, certified identity). They are safe to keep/use without invalidating the STRONG result, but they also do not help achieve it on V10.
