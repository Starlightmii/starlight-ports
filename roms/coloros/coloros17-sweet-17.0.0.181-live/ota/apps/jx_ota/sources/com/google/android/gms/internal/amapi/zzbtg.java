package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public interface zzbtg {
    public static final zzbtg zza;

    static {
        zzbtg zzbifVar;
        try {
            Class.forName("java.time.Instant");
            zzbifVar = new zzblj();
        } catch (ClassNotFoundException unused) {
            zzbifVar = new zzbif();
        }
        zza = zzbifVar;
    }

    long zza();
}
