## State
task: fix-context-velvet-20261102
status: done
last_verified: mkfs.erofs 1.8.3 RC=0 on my_product; test image mounted with Velvet 0644 root:root system_file; 0 non-ASCII in config; sha256 605f87f6
next_step: rebuild/package my_product into super; runtime Circle-to-Search check at first boot

## Log
- 2026-11-02 non-ASCII found: my_product_file_contexts L3262-3264, my_product_fs_config L3261-3263 (3 WeChat icons)
- 2026-11-02 Chinese icons are byte-identical duplicates of launch_type_scan_qrcode/my_qrcode/offline_wallet
- 2026-11-02 cust_file_contexts has NUL separators only; no non-ASCII after tr
- Task A DONE: renamed 3 icons -> wechat_scan_qrcode/my_qrcode/receive_payment.png (0644 root:root system_file); sed updated my_product_file_contexts + my_product_fs_config; all configs verified 0 non-ASCII.
- Task B: extracted Axion product.new.dat.br -> product.dat -> product.img (host), pushed+mounted erofs on device.
- Source APK: /ax_s_mnt/priv-app/Velvet/Velvet.apk (353834924 bytes). Copied to /data/DNA/DNA_V2_FINAL/my_product/priv-app/Velvet/Velvet.apk
- sha256 605f87f66183e501923f1b721eda4c62d0e71b65d060efea0c6bc9a3eb3c6a9e; package com.google.android.googlequicksearchbox; Velvet 16.36.43.sa.arm64; libs arm64-v8a only; zip test OK.
- mode 0644 root:root u:object_r:system_file:s0 (dir 0755).
- Added fs_config + file_contexts entries for dir/apk (my_product_*).
- Added missing privapp perms to privapp-permissions-google-product.xml Velvet block: QUERY_USERS, READ_DREAM_STATE, STATUS_BAR, WRITE_DREAM_STATE (XML validated).
- Pack test: mkfs.erofs 1.8.3 -zlz4hc --mount-point=/my_product ... -> RC=0, 1599422464-byte image, 0 fail/error lines; mounted test image shows Velvet 0644 root:root system_file and zero non-ASCII filenames.
- Backups: /data/DNA/v2_work/backups-20261102/ (4 config + 1 perms XML).
- Tree du -sk: 10823017 total; my_product 2146964.
