package org.apache.commons.compress.utils;

import com.heytap.mcssdk.constant.a;
import defpackage.y6;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class TimeUtils {
    static final long HUNDRED_NANOS_PER_MILLISECOND = a.q;
    static final long WINDOWS_EPOCH_OFFSET = -116444736000000000L;

    private TimeUtils() {
    }

    public static boolean isUnixTime(long j) {
        return -2147483648L <= j && j <= 2147483647L;
    }

    @Deprecated
    public static Date ntfsTimeToDate(long j) {
        int i = y6.c;
        return new Date(Math.floorDiv(Math.addExact(j, WINDOWS_EPOCH_OFFSET), y6.b));
    }

    @Deprecated
    public static FileTime ntfsTimeToFileTime(long j) {
        return y6.a(j);
    }

    @Deprecated
    public static Date toDate(FileTime fileTime) {
        return y6.b(fileTime);
    }

    @Deprecated
    public static FileTime toFileTime(Date date) {
        int i = y6.c;
        if (date != null) {
            return FileTime.fromMillis(date.getTime());
        }
        return null;
    }

    @Deprecated
    public static long toNtfsTime(Date date) {
        int i = y6.c;
        return Math.subtractExact(date.getTime() * y6.b, WINDOWS_EPOCH_OFFSET);
    }

    public static long toUnixTime(FileTime fileTime) {
        if (fileTime != null) {
            return fileTime.to(TimeUnit.SECONDS);
        }
        return 0L;
    }

    public static FileTime truncateToHundredNanos(FileTime fileTime) {
        Instant instant = fileTime.toInstant();
        return FileTime.from(Instant.ofEpochSecond(instant.getEpochSecond(), (instant.getNano() / 100) * 100));
    }

    public static FileTime unixTimeToFileTime(long j) {
        return FileTime.from(j, TimeUnit.SECONDS);
    }

    public static boolean isUnixTime(FileTime fileTime) {
        return isUnixTime(toUnixTime(fileTime));
    }

    @Deprecated
    public static long toNtfsTime(FileTime fileTime) {
        return y6.c(fileTime);
    }

    public static long toNtfsTime(long j) {
        return Math.subtractExact(j * HUNDRED_NANOS_PER_MILLISECOND, WINDOWS_EPOCH_OFFSET);
    }
}
