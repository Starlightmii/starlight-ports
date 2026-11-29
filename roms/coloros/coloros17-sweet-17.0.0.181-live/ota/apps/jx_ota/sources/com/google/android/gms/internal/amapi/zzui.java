package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzui extends zzarh implements zzass {
    private zzui() {
        throw null;
    }

    public final zzui zza(Iterable iterable) {
        zzE();
        zzuj.zze((zzuj) this.zza, iterable);
        return this;
    }

    public final zzui zzb(zzlt zzltVar) {
        zzE();
        zzuj.zzg((zzuj) this.zza, zzltVar);
        return this;
    }

    public final zzui zzc(zzavb zzavbVar) {
        zzE();
        zzuj.zzh((zzuj) this.zza, zzavbVar);
        return this;
    }

    public final zzui zzd(String str) {
        zzE();
        zzuj.zzi((zzuj) this.zza, str);
        return this;
    }

    public final zzui zze(zzlt zzltVar) {
        zzE();
        zzuj.zzj((zzuj) this.zza, zzltVar);
        return this;
    }

    public final List zzf() {
        return Collections.unmodifiableList(((zzuj) this.zza).zzd());
    }

    public /* synthetic */ zzui(zzvg zzvgVar) {
        super(zzuj.zzb);
    }
}
