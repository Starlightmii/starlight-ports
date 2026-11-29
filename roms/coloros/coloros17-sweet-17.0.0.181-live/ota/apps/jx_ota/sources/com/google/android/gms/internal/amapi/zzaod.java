package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaod extends RuntimeException {
    private zzaod(String str, String str2) {
        super(str);
    }

    public static zzaod zza(String str, String str2, int i9) {
        return new zzaod(zze(str, str2, i9, i9 + 1), str2);
    }

    public static zzaod zzb(String str, String str2) {
        return new zzaod(str, str2);
    }

    public static zzaod zzc(String str, String str2, int i9, int i10) {
        return new zzaod(zze(str, str2, i9, i10), str2);
    }

    public static zzaod zzd(String str, String str2, int i9) {
        return new zzaod(zze(str, str2, i9, -1), str2);
    }

    private static String zze(String str, String str2, int i9, int i10) {
        if (i10 < 0) {
            i10 = str2.length();
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(": ");
        if (i9 > 8) {
            sb2.append("...");
            sb2.append((CharSequence) str2, i9 - 5, i9);
        } else {
            sb2.append((CharSequence) str2, 0, i9);
        }
        sb2.append('[');
        sb2.append(str2.substring(i9, i10));
        sb2.append(']');
        if (str2.length() - i10 > 8) {
            sb2.append((CharSequence) str2, i10, i10 + 5);
            sb2.append("...");
        } else {
            sb2.append((CharSequence) str2, i10, str2.length());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
