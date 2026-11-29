package com.heytap.backup.sdk.compat;

/* JADX INFO: loaded from: classes.dex */
public class DataSizeUtils {
    private static final long ACCOUNT_FILE_SIZE = 620;
    private static final long BROWSER_FILE_SIZE = 350;
    private static final long CALENDAR_FILE_SIZE = 700;
    private static final long CALLRECORD_FILE_SIZE = 450;
    private static final long CLOCK_FILE_SIZE = 250;
    private static final long CONTACTS_BLACKLIST_FILE_SIZE = 170;
    private static final long CONTACTS_HEAD_SIZE = 30720;
    private static final long CONTACTS_TEXT_SIZE = 400;
    private static final long LAUNCHER_FILE_SIZE = 450560;
    private static final long MMS_FILE_SIZE = 256000;
    private static final long SMS_FILE_SIZE = 750;
    private static final long SYSTEM_SETTING_FILE_SIZE = 81920;
    private static final long WEATHER_FILE_SIZE = 320;

    public static long estimateSize(int i9, int i10) {
        long j2;
        if (i9 == 1) {
            return (((long) (i10 / 2)) * CONTACTS_HEAD_SIZE) + (((long) i10) * CONTACTS_TEXT_SIZE);
        }
        if (i9 == 2) {
            j2 = SMS_FILE_SIZE;
        } else if (i9 == 4) {
            j2 = MMS_FILE_SIZE;
        } else if (i9 == 8) {
            j2 = CALENDAR_FILE_SIZE;
        } else if (i9 == 272) {
            j2 = CALLRECORD_FILE_SIZE;
        } else if (i9 == 288) {
            j2 = CLOCK_FILE_SIZE;
        } else if (i9 == 304) {
            j2 = BROWSER_FILE_SIZE;
        } else if (i9 == 320) {
            j2 = WEATHER_FILE_SIZE;
        } else {
            if (i9 == 336) {
                return ACCOUNT_FILE_SIZE;
            }
            if (i9 == 352) {
                return LAUNCHER_FILE_SIZE;
            }
            if (i9 == 384) {
                return SYSTEM_SETTING_FILE_SIZE;
            }
            if (i9 != 592) {
                return 0L;
            }
            j2 = CONTACTS_BLACKLIST_FILE_SIZE;
        }
        return ((long) i10) * j2;
    }
}
