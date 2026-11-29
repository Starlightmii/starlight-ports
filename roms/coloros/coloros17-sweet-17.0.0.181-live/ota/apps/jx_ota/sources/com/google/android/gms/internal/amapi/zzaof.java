package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaof {
    private static final String[] zza = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    private static final zzaoj zzb;

    static {
        zzaoj zzaokVar;
        for (int i9 = 0; i9 < 2; i9++) {
            zzaokVar = null;
            try {
                zzaokVar = (zzaoj) Class.forName(zza[i9]).asSubclass(zzaoj.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (zzaokVar != null) {
                zzb = zzaokVar;
            }
        }
        zzaokVar = new zzaok();
        zzb = zzaokVar;
    }

    public static StackTraceElement zza(Class cls, int i9) {
        zzaog.zza(cls, "target");
        return zzb.zza(cls, 2);
    }

    public static StackTraceElement[] zzb(Class cls, int i9, int i10) {
        if (i9 > 0 || i9 == -1) {
            return zzb.zzb(cls, i9, 2);
        }
        throw new IllegalArgumentException("invalid maximum depth: 0");
    }
}
