package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.v;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbev implements v {
    final /* synthetic */ String zza;
    final /* synthetic */ d0 zzb;
    final /* synthetic */ zzbew zzc;

    public zzbev(zzbew zzbewVar, String str, d0 d0Var) {
        this.zza = str;
        this.zzb = d0Var;
        Objects.requireNonNull(zzbewVar);
        this.zzc = zzbewVar;
    }

    @Override // com.google.common.util.concurrent.v
    public final void onFailure(Throwable th) {
        this.zzc.zzb.remove(this.zza, this.zzb);
    }

    @Override // com.google.common.util.concurrent.v
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
