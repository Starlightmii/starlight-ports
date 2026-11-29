package com.oplus.drs.core.ntp;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
class TimeStamp implements Serializable, Comparable<TimeStamp> {
    public static final String NTP_DATE_FORMAT = "EEE, MMM dd yyyy HH:mm:ss.SSS";
    protected static final long msb0baseTime = 2085978496000L;
    protected static final long msb1baseTime = -2208988800000L;
    private static final long serialVersionUID = 8139806907588338737L;
    private final long ntpTime;
    private DateFormat simpleFormatter = null;

    public TimeStamp(long j2) {
        this.ntpTime = j2;
    }

    public static long decodeNtpHexString(String str) throws NumberFormatException {
        if (str == null) {
            throw new NumberFormatException("null");
        }
        int iIndexOf = str.indexOf(46);
        if (iIndexOf != -1) {
            return (Long.parseLong(str.substring(0, iIndexOf), 16) << 32) | Long.parseLong(str.substring(iIndexOf + 1), 16);
        }
        if (str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str, 16) << 32;
    }

    public static TimeStamp getCurrentTime() {
        return getNtpTime(System.currentTimeMillis());
    }

    public static TimeStamp getNtpTime(long j2) {
        return new TimeStamp(toNtpTime(j2));
    }

    public static TimeStamp parseNtpString(String str) throws NumberFormatException {
        return new TimeStamp(decodeNtpHexString(str));
    }

    public static long toNtpTime(long j2) {
        long j3 = msb0baseTime;
        boolean z10 = j2 < msb0baseTime;
        if (z10) {
            j3 = msb1baseTime;
        }
        long j4 = j2 - j3;
        long j10 = j4 / 1000;
        long j11 = ((j4 % 1000) * 4294967296L) / 1000;
        if (z10) {
            j10 |= 2147483648L;
        }
        return j11 | (j10 << 32);
    }

    public boolean equals(Object obj) {
        return (obj instanceof TimeStamp) && this.ntpTime == ((TimeStamp) obj).ntpValue();
    }

    public Date getDate() {
        return new Date(getTime(this.ntpTime));
    }

    public long getTime() {
        return getTime(this.ntpTime);
    }

    public int hashCode() {
        long j2 = this.ntpTime;
        return (int) (j2 ^ (j2 >>> 32));
    }

    public long ntpValue() {
        return this.ntpTime;
    }

    public String toDateString() {
        if (this.simpleFormatter == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, MMM dd yyyy HH:mm:ss.SSS", Locale.US);
            this.simpleFormatter = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
        }
        return this.simpleFormatter.format(getDate());
    }

    public String toString() {
        return toString(this.ntpTime);
    }

    public static long getTime(long j2) {
        long j3 = j2 >>> 32;
        return ((j3 & 4294967295L) * 1000) + ((j3 & 2147483648L) == 0 ? msb0baseTime : msb1baseTime) + Math.round(((j2 & 4294967295L) * 1000.0d) / 4.294967296E9d);
    }

    public static String toString(long j2) {
        StringBuilder sb2 = new StringBuilder();
        String hexString = Long.toHexString((j2 >>> 32) & 4294967295L);
        for (int length = hexString.length(); length <= 7; length++) {
            sb2.append('0');
        }
        sb2.append(hexString);
        sb2.append('.');
        String hexString2 = Long.toHexString(j2 & 4294967295L);
        for (int length2 = hexString2.length(); length2 <= 7; length2++) {
            sb2.append('0');
        }
        sb2.append(hexString2);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeStamp timeStamp) {
        long j2 = this.ntpTime;
        long j3 = timeStamp.ntpTime;
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }
}
