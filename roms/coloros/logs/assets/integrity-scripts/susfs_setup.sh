#!/system/bin/sh
K=/data/adb/ksu/bin/ksu_susfs
$K set_cmdline_or_bootconfig /data/adb/susfs/cmdline.txt; echo set_rc=$?
$K hide_sus_mnts_for_non_su_procs 1; echo hide_rc=$?
$K add_sus_path /data/adb; echo path_rc=$?
$K enable_log 1; echo log_rc=$?
