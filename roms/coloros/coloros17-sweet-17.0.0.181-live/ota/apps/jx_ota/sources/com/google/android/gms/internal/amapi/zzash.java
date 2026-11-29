package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzash implements zzasp {
    private final zzasp[] zza;

    public zzash(zzasp... zzaspVarArr) {
        this.zza = zzaspVarArr;
    }

    @Override // com.google.android.gms.internal.amapi.zzasp
    public final zzaso zzb(Class cls) {
        for (int i9 = 0; i9 < 2; i9++) {
            zzasp zzaspVar = this.zza[i9];
            if (zzaspVar.zzc(cls)) {
                return zzaspVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.amapi.zzasp
    public final boolean zzc(Class cls) {
        for (int i9 = 0; i9 < 2; i9++) {
            if (this.zza[i9].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
