package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqn implements Runnable {
    final zzbql zza;
    final /* synthetic */ zzbrb zzb;

    public zzbqn(zzbrb zzbrbVar, zzbql zzbqlVar) {
        Objects.requireNonNull(zzbrbVar);
        this.zzb = zzbrbVar;
        this.zza = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrb zzbrbVar = this.zzb;
        zzbqz zzbqzVarZzae = zzbrbVar.zzae(zzbrbVar.zzt.zze, false, true);
        if (zzbqzVarZzae == null) {
            return;
        }
        zzbrbVar.zzg.execute(new zzbqm(this, zzbqzVarZzae));
    }
}
