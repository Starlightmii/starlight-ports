package com.google.android.gms.internal.amapi;

import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaum {
    public static final /* synthetic */ int zza = 0;

    static {
        zzato zzatoVarZze = zzatq.zze();
        zzatoVarZze.zzb(-62135596800L);
        zzatoVarZze.zza(0);
        zzato zzatoVarZze2 = zzatq.zze();
        zzatoVarZze2.zzb(253402300799L);
        zzatoVarZze2.zza(999999999);
        zzato zzatoVarZze3 = zzatq.zze();
        zzatoVarZze3.zzb(0L);
        zzatoVarZze3.zza(0);
        new zzaul();
        zzb("now");
        zzb("getEpochSecond");
        zzb("getNano");
    }

    public static zzatq zza(long j2, int i9) {
        if (!zzc(j2)) {
            throw new IllegalArgumentException("Timestamp is not valid. Input seconds is too large. Seconds (" + j2 + ") must be in range [-62,135,596,800, +253,402,300,799]. ");
        }
        if (i9 <= -1000000000 || i9 >= 1000000000) {
            long j3 = i9 / 1000000000;
            long j4 = j2 + j3;
            if (!((j2 ^ j4) >= 0) && !((j3 ^ j2) < 0)) {
                throw new ArithmeticException();
            }
            i9 %= 1000000000;
            j2 = j4;
        }
        if (i9 < 0) {
            i9 += 1000000000;
            long j10 = (-1) + j2;
            if (!((j2 ^ j10) >= 0) && !((1 ^ j2) >= 0)) {
                throw new ArithmeticException();
            }
            j2 = j10;
        }
        zzato zzatoVarZze = zzatq.zze();
        zzatoVarZze.zzb(j2);
        zzatoVarZze.zza(i9);
        zzatq zzatqVar = (zzatq) zzatoVarZze.zzA();
        long jZzd = zzatqVar.zzd();
        int iZzc = zzatqVar.zzc();
        if (zzc(jZzd) && iZzc >= 0 && iZzc < 1000000000) {
            return zzatqVar;
        }
        throw new IllegalArgumentException("Timestamp is not valid. See proto definition for valid values. Seconds (" + jZzd + ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (" + iZzc + ") must be in range [0, +999,999,999].");
    }

    @Nullable
    private static Method zzb(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, null);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean zzc(long j2) {
        return j2 >= -62135596800L && j2 <= 253402300799L;
    }
}
