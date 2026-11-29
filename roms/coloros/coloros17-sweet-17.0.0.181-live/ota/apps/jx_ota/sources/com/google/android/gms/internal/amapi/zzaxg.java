package com.google.android.gms.internal.amapi;

import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaxg extends zzaxf {
    @Override // com.google.android.gms.internal.amapi.zzaxf
    @Deprecated
    public abstract zzazl zzb();

    public final zzaxg zzc(@Nullable Map map) {
        ((zzbob) zzb()).zzd(map);
        return this;
    }

    public final zzaxg zzd() {
        ((zzbob) zzb()).zze();
        return this;
    }
}
