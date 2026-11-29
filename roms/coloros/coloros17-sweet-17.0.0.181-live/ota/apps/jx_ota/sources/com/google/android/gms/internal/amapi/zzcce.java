package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzcce extends zzarh implements zzass {
    private zzcce() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzcco) this.zza).zzc());
    }

    public final zzcce zzb(Iterable iterable) {
        zzE();
        zzcco.zzg((zzcco) this.zza, iterable);
        return this;
    }

    public final zzcce zzc(zzcdy zzcdyVar) {
        zzE();
        zzcco.zzh((zzcco) this.zza, zzcdyVar);
        return this;
    }

    public final zzcce zzd(zzcci zzcciVar) {
        zzE();
        zzcco.zzi((zzcco) this.zza, zzcciVar);
        return this;
    }

    public final zzcce zze(zzcck zzcckVar) {
        zzE();
        zzcco.zzj((zzcco) this.zza, zzcckVar);
        return this;
    }

    public final zzcce zzf(zzccm zzccmVar) {
        zzE();
        zzcco.zzk((zzcco) this.zza, zzccmVar);
        return this;
    }

    public /* synthetic */ zzcce(zzccn zzccnVar) {
        super(zzcco.zzb);
    }
}
