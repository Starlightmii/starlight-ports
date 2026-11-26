# V10 live ROM — ColorOS/OPlus account login investigation (2026-11-24)

Device: `sweetin` / M2101K6I, serial `dd89fda1`, user 0 only.
Scope honored: account-related packages/services/props only. No KSU, no flash/reboot/fastboot/wipe, no recovery work, no identity/region resetprop, no GMS data clear.

## Result

Login fails because the account provider **`com.oplus.account` is not installed at all** on the live ROM — not disabled. The installed user-center shell `com.oplus.vip` (`KeKeUserCenter`, v99.03.0) is a trampoline: its `EmptyContainerActivity` re-launches `pkg=com.oplus.account`, which has no handler, so the app crashes on every sign-in entry. `cmd package query-services -a com.usercenter.action.service.get_user_profile` also returns *No services found*, and logcat shows unresolved providers `com.usercenter.authorities.provider.open` and `com.oplus.vip.provider.account.service.support`.

This is consistent with repo history: `2026-11-05-remaining-mods-for-cust.md:171` lists `KeKeUserCenterAccount | my_stock/priv-app | Account provider | Skip`, while `goal.md:159` says "remove completely, **OPPO user-account login support stays**". The skip removed the login support it was meant to preserve.

## Packages

Present and enabled (account-related):
- `com.oplus.vip` — `/my_stock/priv-app/KeKeUserCenter/KeKeUserCenter.apk`, trampoline, crashes
- `com.heytap.openid` — `/my_stock/priv-app/OpenID/OpenID.apk`
- `com.heytap.mcs` — `/my_stock/app/MCS/MCS.apk` (push)
- `com.heytap.htms` — `/my_stock/app/MSPService/MSPService.apk`
- `com.oneplus.membership` — `/my_stock/priv-app/OPMemberShip/OPMemberShip.apk`
- `com.oplus.acc.gac` — `/system_ext/app/CloudAccService/CloudAccService.apk`
- `com.oplus.securitypermission`, `com.oplus.credential`, `com.oplus.eid`, `com.oplus.romupdate`

Absent (no `pm path`, not in `pm list packages -u`):
- `com.oplus.account` ← blocking
- `com.heytap.usercenter` (token issuer/sign-in)
- `com.oneplus.account`, `com.heytap.cloud`, `com.finshell.wallet`

Disabled packages (`pm list packages -d`): `com.oneplus.backuprestore`, `com.oplus.ohome`, `com.google.android.projection.gearhead`, `net.oneplus.forums`, `com.google.android.gms.supervision`, `com.android.virtualization.terminal`, `com.android.nfc`. **None account-related** — no `pm enable` was warranted.

`dumpsys account`: 0 accounts; no OPlus/HeyTap authenticator registered (only Google, Microsoft, Uptodown, ColorOS calendar). No clone profile / user 999 (only `UserInfo{0:Owner}`), so no clone-profile GMS conflict.

## Actions taken on device

- Read-only discovery: `pm list packages` / `-u` / `-d` / `-f`, `pm path`, `dumpsys account`, `dumpsys package com.oplus.vip`, `cmd package query-activities`, `query-services`, `getprop`, `logcat -d -b crash` and main buffer.
- Native restore attempted (allowed scope, failed): `cmd package install-existing --user 0 com.oplus.account` → `NameNotFoundException: Package com.oplus.account doesn't exist`; same result for `com.heytap.usercenter`. No account APK exists anywhere on device (`find / -iname '*account*.apk'`), so live restoration from on-device files is impossible.
- No packages enabled/disabled, no props changed, no data cleared, no GMS touched. Crash buffer saved to `/tmp/opencode/v10-crash.txt`.

## Identity / region props (read only, unchanged)

| Prop | Value |
|---|---|
| `ro.build.display.id` | `CP2A.260605.016 Starlight build` |
| `ro.product.brand` | `Redmi` |
| `ro.product.model` | `M2101K6I` |
| `ro.product.device` | `sweetin` |
| `ro.build.version.ota` | `sweetin_11.C.20_1200_202610051631` |
| `ro.oplus.area` | *(empty)* |
| `ro.oplus.image.my_region.type` | `ROW_all` |
| `persist.sys.oplus.region` | *(empty)* |
| `ro.oppo.operator` | *(empty)* |
| `ro.boot.veritymode` | `enforcing` |
| `ro.boot.vbmeta.device_state` | `locked` |

No region/timezone forcing and no identity resetprop performed, per owner instruction.

## GMS / Play Store (unchanged)

- `com.google.android.gms` v26.11.36, enabled, user 0 installed.
- `com.google.android.vending` v22.7.54, enabled; `com.google.android.gsf` present.
- `com.google.android.gms.supervision` is disabled (pre-existing, not touched). GMS data was not cleared.

## Crash stack (`logcat -d -b crash`, 2026-11-24 11:33:05.702 and 11:33:16.607)

```
E AndroidRuntime: Process: com.oplus.vip, PID: 6160 / 6695
E AndroidRuntime: java.lang.RuntimeException: Unable to start activity
  ComponentInfo{com.oplus.vip/com.platform.usercenter.EmptyContainerActivity}
E AndroidRuntime: Caused by: android.content.ActivityNotFoundException:
  No Activity found to handle Intent {
    act=com.usercenter.action.activity.open.interface flg=0x30800000
    xflg=0x4 pkg=com.oplus.account (has extras) mCallingUid=10305 }
E AndroidRuntime:   at com.platform.usercenter.EmptyContainerActivity.onCreate(EmptyContainerActivity.kt:36)
```
Main buffer repeats: `Failed to find provider info for com.usercenter.authorities.provider.open`, `... for com.oplus.vip.provider.account.service.support`, and `Unable to start service Intent { act=com.usercenter.action.service.get_user_profile pkg=com.oplus.vip }`.

## Proposed native fix (no module, no recovery)

1. Restore the donor `my_stock/priv-app/KeKeUserCenterAccount/` APK (package `com.oplus.account`) into the ROM build and install it for user 0. This is the account provider intentionally skipped in `2026-11-05-remaining-mods-for-cust.md:171`. Re-enable `com.heytap.usercenter` / its provider and the `com.usercenter.action.service.get_user_profile` service if the donor tree contains them.
2. Do **not** compensate with region props, identity resetprop, PIF/keybox, or clone-profile tricks.
3. Optional owner-only test if the donor APK cannot be recovered: `com.oplus.account` is also listed on Play Store ("Account Center", updated Oct 2026 per research report §5). Installing that build could resolve the missing activity, but may hit signature/version mismatches with the baked OPlus system apps and server-side token checks — treat as a test, not a final fix.

## Owner test steps (after restoring the APK)

1. `adb shell pm path com.oplus.account` → must print an APK path.
2. `adb shell cmd package resolve-activity -a com.usercenter.action.activity.open.interface -p com.oplus.account` → must resolve to a real login activity, not `com.oplus.vip/EmptyContainerActivity`.
3. Open Settings → account/user entry and sign in; capture `adb shell logcat -d -b crash` — no new `com.oplus.vip` `ActivityNotFoundException`.
4. `adb shell dumpsys account` → an OPlus/HeyTap authenticator and account should be registered.
5. Confirm GMS/Play Store still enabled and no clone profile appeared.

## Remaining blockers

- **No donor account APK available:** nothing under `/home/starlight` or on the device matches `KeKeUserCenterAccount`/`com.oplus.account`, so the live restore cannot be completed from current artifacts. Owner must supply the donor APK/tree.
- Even after restoring the APK, the research notes OPlus tokens bind to `ro.build.version.ota`, `ro.oppo.operator`, Oplus ID GUID, chipId and region. Live props are Xiaomi/device-derived (`Redmi` / `M2101K6I` / `sweetin_11.C.20_...`, `ROW_all`), so server-side token or region rejection may persist; owner forbade changing these, so it stays a flagged risk.
- Missing `com.usercenter.authorities.provider.open`, `com.oplus.vip.provider.account.service.support`, and `get_user_profile` service may require further donor components beyond `com.oplus.account`.
- `veritymode=enforcing` / `vbmeta.device_state=locked` are reported locked; if the real bootloader state differs, attestation-based login checks may still fail. Not changed here.
