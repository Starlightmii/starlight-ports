#!/system/bin/sh

G='\033[1;32m'
C='\033[1;36m'
R='\033[1;31m'
N='\033[0m'

ICON_RUN="🚀"
ICON_DONE="✅"

pretty_dump() {

PART="$1"
OUT="$2"

echo ""
printf "${C}Dump %s? (y/n): ${N}" "$PART"
read choice

[ "$choice" != "y" ] && [ "$choice" != "Y" ] && return

if [ ! -e "/dev/block/by-name/$PART" ]; then
    echo "${R}Partition not found: $PART${N}"
    return
fi

echo "${ICON_RUN} ${G}Dumping $PART...${N}"
rm -f "$OUT"

if command -v pv >/dev/null 2>&1; then
    dd if="/dev/block/by-name/$PART" bs=16M | pv -r > "$OUT"
else
    dd if="/dev/block/by-name/$PART" of="$OUT" bs=16M
fi

echo ""
echo "${ICON_DONE} ${G}Saved: $OUT${N}"
echo "---------------------------------------"
}

clear
echo "${G}=======================================${N}"
echo "${C} Super / Boot / DTBO Dump Script${N}"
echo "${C} By TenSei てんせい${N}"
echo "${G}=======================================${N}"

pretty_dump super /sdcard/super.img
pretty_dump boot  /sdcard/boot.img
pretty_dump dtbo  /sdcard/dtbo.img

echo ""
echo "${G}All done. Press Enter to exit.${N}"
read temp

