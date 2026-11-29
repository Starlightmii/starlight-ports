package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzcau extends zzarh implements zzass {
    private zzcau() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzcbh) this.zza).zzc());
    }

    public final zzcau zzb(Iterable iterable) {
        zzE();
        zzcbh.zzg((zzcbh) this.zza, iterable);
        return this;
    }

    public final zzcau zzc(zzcdy zzcdyVar) {
        zzE();
        zzcbh.zzh((zzcbh) this.zza, zzcdyVar);
        return this;
    }

    public final zzcau zzd(zzcay zzcayVar) {
        zzE();
        zzcbh.zzi((zzcbh) this.zza, zzcayVar);
        return this;
    }

    public final zzcau zze(zzcba zzcbaVar) {
        zzE();
        zzcbh.zzj((zzcbh) this.zza, zzcbaVar);
        return this;
    }

    public final zzcau zzf(zzcbg zzcbgVar) {
        zzE();
        zzcbh.zzk((zzcbh) this.zza, zzcbgVar);
        return this;
    }

    public /* synthetic */ zzcau(zzccd zzccdVar) {
        super(zzcbh.zzb);
    }
}
