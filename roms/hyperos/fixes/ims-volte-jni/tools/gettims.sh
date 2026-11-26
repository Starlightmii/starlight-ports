#!/system/bin/sh
dumpsys telephony_ims > /data/local/tmp/tims.txt 2>&1
echo exit=$?
wc -c /data/local/tmp/tims.txt
head -c 1500 /data/local/tmp/tims.txt
