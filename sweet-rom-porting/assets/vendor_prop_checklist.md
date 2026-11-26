# vendor / base-side checklist (from the owner's tutorials 2 and 3, normalised)   [U] = unverified on sweet
Only apply to the BASE vendor you actually ship; compare with the reference port's vendor first (scripts/compare_trees.py).

1. vendor/etc/selinux/plat_sepolicy_vers.txt -> must name the version your mapping files cover (30.0 for the owner's VNDK-30 set).
2. vendor/build.prop -> `ro.vndk.version` must name an APEX you ship (com.android.vndk.v30.apex).
3. vendor/build.prop -> `ro.apex.updatable`: the tutorial sets false [U]; the owner was unsure. Copy the value the working
   reference port's vendor/build.prop has; do not guess.
4. "copy the selinux dir from the port vendor to the stock vendor" [U]: only when the reference port does it; otherwise keep the base
   vendor's own policy (the HALs and kernel were built against it).
5. vendor passwd/group ([U] tutorial 3): add only entries missing from the base (ColorOS-specific uids); never replace the file wholesale.
6. vendor/overlay: keep the base vendor's overlays (they carry sweet's cutout/battery/wifi config).
7. Add the header lines the tutorial lists to vendor/build.prop only if the reference port has them.
8. Delete nothing from vendor unless needed_check.py / audit_tree.py prove it unused.
