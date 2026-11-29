package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzakx extends zzalb {
    final /* synthetic */ zzalb zza;
    final /* synthetic */ zzalb zzb;

    public zzakx(zzalb zzalbVar, zzalb zzalbVar2) {
        this.zza = zzalbVar;
        this.zzb = zzalbVar2;
    }

    @Override // com.google.android.gms.internal.amapi.zzalb
    public final void zzb() {
        try {
            this.zza.zzb();
        } finally {
            this.zzb.zzb();
        }
    }
}
