#!/system/bin/sh
MODDIR=${0%/*}
LOG=/data/adb/sweetin_coloros17_ims_hidl.log
echo "$(date '+%Y-%m-%d %H:%M:%S') post-fs-data: deferring bind to service.sh" >> "$LOG"
# MT-SMS ack: a non-empty persist.vendor.radio.mt_sms_ack makes qcril arm a
# 0 ms ack/nack timer for every MT SMS, expire it instantly, and then refuse
# the framework SMS_ACKNOWLEDGE ("no messages to be acked"). The network never
# gets WMS_SEND_ACK and retransmits, so inbound SMS arrives 1-2 minutes late.
# The library's own default is an empty value (feature off); keep it that way.
setprop persist.vendor.radio.mt_sms_ack "" 2>/dev/null
