#!/system/bin/sh
set -e
setprop ctl.stop mi_ric_run
setprop ctl.stop vendor.atfwd
setprop ctl.stop traced
setprop ctl.stop traced_probes
getprop init.svc.mi_ric_run
getprop init.svc.vendor.atfwd
getprop init.svc.traced
getprop init.svc.traced_probes
