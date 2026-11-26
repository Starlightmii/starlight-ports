#!/bin/bash

R='\033[1;31m'
G='\033[1;32m'
Y='\033[1;33m'
B='\033[1;34m'
C='\033[1;36m'
W='\033[1;37m'
N='\033[0m'

MODID="oplus-charge-limit-fix"
MODDIR="/data/adb/modules/$MODID"
SERVICE_SCRIPT="$MODDIR/service.sh"

clear
echo -e "${B}┌──────────────────────────────────────┐${N}"
echo -e "${B}│${W}    OPLUS CHARGING LIMIT FIX  ${B}│${N}"
echo -e "${B}└──────────────────────────────────────┘${N}"
echo ""

mkdir -p "$MODDIR"

cat <<EOF > "$MODDIR/module.prop"
id=$MODID
name=Oplus Charge Limit Fix
version=v1.0
versionCode=1
author=@getthefckoutofhere
description=Forced 80% charging limit for OOS/COS/RUI ports. Uses system toggle.
EOF

cat <<'EOF' > "$SERVICE_SCRIPT"
#!/system/bin/sh

while [ "$(getprop sys.boot_completed)" != "1" ]; do sleep 2; done
while [ "$(getprop sys.user.0.ce_available)" != "true" ]; do sleep 2; done
sleep 10

date >> /data/local/tmp/chargefix.log
echo "service started" >> /data/local/tmp/chargefix.log

cmd notification post ChargeFix "Charge limit service active" > /dev/null 2>&1

SWITCH="regular_charge_protection_switch_state"
NODE=""

for p in /sys/class/power_supply/battery/charging_enabled \
         /sys/class/power_supply/battery/input_suspend \
         /sys/class/power_supply/battery/batt_slate_mode
do
    if [ -f "$p" ]; then
        NODE=$p
        break
    fi
done

[ -z "$NODE" ] && exit 1

while true
do
    ENABLED=$(settings get system $SWITCH)
    LEVEL=$(cat /sys/class/power_supply/battery/capacity)

    if [ "$ENABLED" = "1" ]
    then
        if [ "$LEVEL" -ge 80 ]
        then
            [[ "$NODE" == *"input_suspend"* ]] && echo 1 > "$NODE" || echo 0 > "$NODE"
        else
            [[ "$NODE" == *"input_suspend"* ]] && echo 0 > "$NODE" || echo 1 > "$NODE"
        fi
    else
        [[ "$NODE" == *"input_suspend"* ]] && echo 0 > "$NODE" || echo 1 > "$NODE"
    fi

    sleep 40
done
EOF

chmod 755 "$SERVICE_SCRIPT"
chmod 755 "$MODDIR"
chmod 644 "$MODDIR/module.prop"
chown -R root:root "$MODDIR"

echo ""
echo -e "${G}[+] Module installed successfully${N}"
echo -e "${C}[i] Opening Support Channel...${N}"
am start -a android.intent.action.VIEW -d "https://t.me/TenseiMods" > /dev/null 2>&1
sleep 2

echo ""
echo -e "${R}!!! ATTENTION !!!${N}"
echo -e "${Y}System will reboot in 10 seconds.${N}"
echo ""

i=10
while [ $i -gt 0 ]
do
    echo -ne "\r${B}Rebooting in: ${R}$i${B} seconds...${N} "
    sleep 1
    i=$((i-1))
done

echo -e "\n${G}Rebooting now...${N}"
sleep 1
svc power reboot || reboot