package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbrl extends zzbrj {
    private zzbrl() {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbrj
    public final void zza(zzbrn zzbrnVar, int i9) {
        synchronized (zzbrnVar) {
            zzbrnVar.zze = 0;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbrj
    public final boolean zzb(zzbrn zzbrnVar, int i9, int i10) {
        synchronized (zzbrnVar) {
            try {
                if (zzbrnVar.zze != 0) {
                    return false;
                }
                zzbrnVar.zze = -1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ zzbrl(zzbrm zzbrmVar) {
        super(null);
    }
}
