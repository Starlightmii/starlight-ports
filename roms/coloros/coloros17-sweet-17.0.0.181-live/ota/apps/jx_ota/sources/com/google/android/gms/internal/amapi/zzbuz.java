package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.google.common.util.concurrent.AbstractFuture;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbuz extends AbstractFuture {
    private final zzavr zza;

    public zzbuz(zzavr zzavrVar) {
        this.zza = zzavrVar;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void interruptTask() {
        this.zza.zza("GrpcFuture was cancelled", null);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "clientCall");
        return dVarE.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final boolean set(@Nullable Object obj) {
        return super.set(obj);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final boolean setException(Throwable th) {
        return super.setException(th);
    }
}
