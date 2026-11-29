package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbvc extends zzbva {
    private final zzbuz zza;
    private Object zzb;
    private boolean zzc;

    public zzbvc(zzbuz zzbuzVar) {
        super(null);
        this.zzc = false;
        this.zza = zzbuzVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zza(zzbcf zzbcfVar, zzazu zzazuVar) {
        if (!zzbcfVar.zzm()) {
            this.zza.setException(new zzbci(zzbcfVar, zzazuVar));
            return;
        }
        if (!this.zzc) {
            this.zza.setException(new zzbci(zzbcf.zzi.zzh("No value received for unary call"), zzazuVar));
        }
        this.zza.set(this.zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzb(zzazu zzazuVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzc(Object obj) {
        if (this.zzc) {
            throw new zzbci(zzbcf.zzi.zzh("More than one value received for unary call"), null);
        }
        this.zzb = obj;
        this.zzc = true;
    }

    @Override // com.google.android.gms.internal.amapi.zzbva
    public final void zze() {
        this.zza.zza.zzc(2);
    }
}
