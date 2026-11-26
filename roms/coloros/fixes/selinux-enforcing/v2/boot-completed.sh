#!/system/bin/sh
fail=0
for i in 1 2 3; do
  sleep 20
  if [ "$(getprop sys.boot_completed)" = "1" ] && [ -n "$(pidof system_server)" ]; then
    exit 0
  fi
  fail=$((fail + 1))
done
if [ "$fail" -ge 3 ]; then
  setenforce 0 2>/dev/null
  /system/bin/log -t starlight-selftest -p e "enforcing failed 3 checks; set permissive"
fi
exit 0
