package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzaok implements zzaoj {
    private static final int zzc(StackTraceElement[] stackTraceElementArr, Class cls, int i9) {
        String name = cls.getName();
        boolean z10 = false;
        for (int i10 = 3; i10 < stackTraceElementArr.length; i10++) {
            if (stackTraceElementArr[i10].getClassName().equals(name)) {
                z10 = true;
            } else if (z10) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.amapi.zzaoj
    public final StackTraceElement zza(Class cls, int i9) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iZzc = zzc(stackTrace, cls, 3);
        if (iZzc != -1) {
            return stackTrace[iZzc];
        }
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzaoj
    public final StackTraceElement[] zzb(Class cls, int i9, int i10) {
        boolean z10 = true;
        if (i9 != -1 && i9 <= 0) {
            z10 = false;
        }
        zzaog.zzc(z10, "maxDepth must be > 0 or -1");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iZzc = zzc(stackTrace, cls, 3);
        if (iZzc == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - iZzc;
        if (i9 <= 0 || i9 >= length) {
            i9 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i9];
        System.arraycopy(stackTrace, iZzc, stackTraceElementArr, 0, i9);
        return stackTraceElementArr;
    }
}
