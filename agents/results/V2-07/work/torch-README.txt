V2-07 native variable torch — STAGED, NOT ACTIVE

Files:
  SystemUI.apk                    98,637,041 B  sha256 e2136201cd2acf0aea1960aac2c2fa720d068bce86a98a51b0947fe177491c7c
  classes2.dex                     8,226,548 B  sha256 10a31647df7175299e20a88073ac1bee0ee749e53ce0c694cfc2e342c3ee584a
  FlashlightControllerImpl.smali      51,236 B  sha256 af691dcc2f80ae5047064544104aa7b221cc6d70f417039eb377ec7976ca85d6
  torch.rc / torch.cil / vendor_property_contexts.add  (vendor-side helper files)

Donor SystemUI in this tree:
  system_ext/priv-app/SystemUI/SystemUI.apk  116,966,274 B  sha256 94738a1e3c4a693afa44b6324ad0578f88dec946b833464751ae6b21a812d0f3
  versionName 17.99.02 (both APKs)

The versionName matches, but the APK bytes/sizes differ by ~18 MB and the
signer/signature block was not compared. The task forbids overwriting the donor
SystemUI unless the version matches — treat versionName alone as insufficient.
V2-09 must compare versionCode, signer certificate, resources and the 9 dex
files; if they differ, rebuild the FlashlightControllerImpl hook on the donor
SystemUI (smali patch + platform signature) instead of using this APK.

Do not ship an LSPosed/KSU torch module. The baked path (if approved) is the
patched SystemUI plus the vendor rc/cil; no module.
