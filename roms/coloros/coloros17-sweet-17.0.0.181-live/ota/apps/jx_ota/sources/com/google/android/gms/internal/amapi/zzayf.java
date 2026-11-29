package com.google.android.gms.internal.amapi;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class zzayf {
    static {
        Charset.forName("US-ASCII");
        zzazo zzazoVar = zzazu.zza;
    }

    public static int zza(zzazu zzazuVar) {
        return zzazuVar.zza();
    }

    public static zzazp zzb(String str, zzaye zzayeVar) {
        char cCharAt = str.charAt(0);
        int i9 = zzazp.zza;
        return new zzazr(str, cCharAt == ':', zzayeVar, null);
    }

    public static zzazu zzc(int i9, Object[] objArr) {
        return new zzazu(i9, objArr);
    }

    public static Object[] zzd(zzazu zzazuVar) {
        return zzazuVar.zzh();
    }
}
