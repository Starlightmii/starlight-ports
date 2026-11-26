#!/system/bin/sh
if [ ! -f /data/misc/oplus_hal/.cos_sweet_pkgcache_v16 ]; then
    rm -f /data/misc/oplus_hal/keybox.xml /data/misc/oplus_hal/pif.json /data/misc/oplus_hal/targets.txt /data/misc/oplus_hal/patch.txt
    touch /data/misc/oplus_hal/.cos_sweet_pkgcache_v16
    setprop sys.cos.clean_pkgcache 1
fi
if [ -f /data/system/install_sessions.xml ] && grep -qa '/data/app-staging/session_' /data/system/install_sessions.xml 2>/dev/null; then
    setprop sys.cos.clean_sessions 1
fi
for jf in /data/system/job/jobs_*.xml; do
    if [ -f "$jf" ] && grep -qa 'com.google.android.dialer' "$jf" 2>/dev/null; then
        setprop sys.cos.clean_dialer_job "$jf"
        break
    fi
done
mem_kb=""
while read k v _; do
    if [ "$k" = "MemTotal:" ]; then mem_kb="$v"; break; fi
done < /proc/meminfo
if [ -n "$mem_kb" ] && [ "$mem_kb" -lt 7000000 ]; then
    setprop persist.sys.oplus.anim_level 3
    setprop sys.cos.ram_tier 6g
else
    setprop persist.sys.oplus.anim_level 2
    setprop sys.cos.ram_tier 8g
fi
