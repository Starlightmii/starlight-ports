package com.heytap.log.core;

import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final a h = new a(0);
    public int a;
    public int b;
    public int c;
    public int d;
    public long e = 0;
    public long g = 0;
    public long f = System.currentTimeMillis();

    public static String a(long j, String str) {
        String strJ = com.heytap.log.util.a.j(com.heytap.log.util.a.e);
        String strF = com.heytap.log.util.a.f(com.heytap.log.util.a.e);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            String strB = b(str);
            sb2.append(strB);
            if (!strB.endsWith("_")) {
                sb2.append("_");
            }
        }
        if (!TextUtils.isEmpty(strJ)) {
            sb2.append(b(strJ));
            sb2.append("_");
        }
        if (!TextUtils.isEmpty(strF)) {
            sb2.append(b(strF));
            sb2.append("_");
        }
        sb.append(sb2.toString());
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) h.get();
        synchronized (simpleDateFormat) {
            sb.append(simpleDateFormat.format(new Date(j)));
            sb.append(".dog3");
        }
        Charset charset = StandardCharsets.UTF_8;
        if (!charset.newEncoder().canEncode(sb.toString())) {
            sb = new StringBuilder(new String(sb.toString().getBytes(), charset));
        }
        if (!sb.toString().endsWith(".dog3")) {
            int iLastIndexOf = sb.toString().lastIndexOf(".");
            if (iLastIndexOf > 0) {
                sb = new StringBuilder(sb.substring(0, iLastIndexOf));
            }
            sb.append(".dog3");
        }
        File file = new File(sb.toString());
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                Log.e("FileStrategy", "" + e.toString());
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? str : str.replace(".", "_").replace(":", "_");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[Catch: Exception -> 0x004d, TryCatch #0 {Exception -> 0x004d, blocks: (B:15:0x002f, B:17:0x003f, B:21:0x005d, B:20:0x004f), top: B:35:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004f A[Catch: Exception -> 0x004d, TryCatch #0 {Exception -> 0x004d, blocks: (B:15:0x002f, B:17:0x003f, B:21:0x005d, B:20:0x004f), top: B:35:0x002f }] */
    public final boolean c() {
        int year;
        int monthValue;
        int dayOfMonth;
        int hour;
        LocalDateTime localDateTimeNow;
        LocalDateTime localDateTimePlusDays;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.g;
        if (jCurrentTimeMillis < j || jCurrentTimeMillis - j >= 60000) {
            long j2 = this.f;
            long minutes = 0;
            if (jCurrentTimeMillis <= j2) {
                this.f = jCurrentTimeMillis;
                localDateTimeNow = LocalDateTime.now(ZoneId.systemDefault());
                if (localDateTimeNow.getHour() < 23) {
                    localDateTimePlusDays = localDateTimeNow.with((TemporalAdjuster) LocalTime.of(localDateTimeNow.getHour() + 1, 0, 0));
                } else {
                    localDateTimePlusDays = localDateTimeNow.with((TemporalAdjuster) LocalTime.of(0, 0, 0)).plusDays(1L);
                }
                Duration durationBetween = Duration.between(localDateTimeNow, localDateTimePlusDays);
                minutes = ((durationBetween.toMinutes() * 60) + (durationBetween.getSeconds() % 60)) * 1000;
                this.e = minutes;
                this.g = jCurrentTimeMillis;
                LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault());
                year = localDateTimeOfInstant.getYear();
                monthValue = localDateTimeOfInstant.getMonthValue();
                dayOfMonth = localDateTimeOfInstant.getDayOfMonth();
                hour = localDateTimeOfInstant.getHour();
                if (this.a == year) {
                }
                this.a = year;
                this.b = monthValue;
                this.c = dayOfMonth;
                this.d = hour;
                return true;
            }
            long j3 = this.e;
            if (j3 <= 0 || jCurrentTimeMillis - j2 >= j3) {
                this.f = jCurrentTimeMillis;
                try {
                    localDateTimeNow = LocalDateTime.now(ZoneId.systemDefault());
                    if (localDateTimeNow.getHour() < 23) {
                        localDateTimePlusDays = localDateTimeNow.with((TemporalAdjuster) LocalTime.of(localDateTimeNow.getHour() + 1, 0, 0));
                    } else {
                        localDateTimePlusDays = localDateTimeNow.with((TemporalAdjuster) LocalTime.of(0, 0, 0)).plusDays(1L);
                    }
                    Duration durationBetween2 = Duration.between(localDateTimeNow, localDateTimePlusDays);
                    minutes = ((durationBetween2.toMinutes() * 60) + (durationBetween2.getSeconds() % 60)) * 1000;
                } catch (Exception e) {
                    Log.e("FileStrategy", "nextHour: ", e);
                }
                this.e = minutes;
                this.g = jCurrentTimeMillis;
                LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault());
                year = localDateTimeOfInstant2.getYear();
                monthValue = localDateTimeOfInstant2.getMonthValue();
                dayOfMonth = localDateTimeOfInstant2.getDayOfMonth();
                hour = localDateTimeOfInstant2.getHour();
                if (this.a == year || this.b != monthValue || this.c != dayOfMonth || this.d != hour) {
                    this.a = year;
                    this.b = monthValue;
                    this.c = dayOfMonth;
                    this.d = hour;
                    return true;
                }
            }
        }
        return false;
    }
}
