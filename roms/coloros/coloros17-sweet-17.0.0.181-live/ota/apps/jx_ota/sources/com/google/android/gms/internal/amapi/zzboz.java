package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzboz implements Comparable {
    final zzaxd zza;
    final double zzb;

    public zzboz(zzaxd zzaxdVar, double d) {
        this.zza = zzaxdVar;
        this.zzb = d;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Double.compare(this.zzb, ((zzboz) obj).zzb);
    }
}
