package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbax extends zzavr {
    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(zzg(), "delegate");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public void zza(@Nullable String str, @Nullable Throwable th) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzb() {
        zzg().zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzc(int i9) {
        zzg().zzc(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final boolean zzf() {
        return zzg().zzf();
    }

    public abstract zzavr zzg();
}
