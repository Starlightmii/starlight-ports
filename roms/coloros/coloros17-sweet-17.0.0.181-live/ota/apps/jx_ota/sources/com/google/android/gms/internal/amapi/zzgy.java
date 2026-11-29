package com.google.android.gms.internal.amapi;

import android.content.Context;
import e5.a;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzgy extends zzjf {
    private final a zza;
    private final y zzb;

    public zzgy(Context context, a commandListener, u coroutineDispatcher) {
        j.g(context, "context");
        j.g(commandListener, "commandListener");
        j.g(coroutineDispatcher, "coroutineDispatcher");
        this.zzb = a0.a(coroutineDispatcher);
    }

    public static final /* synthetic */ a zza(zzgy zzgyVar) {
        zzgyVar.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzjf
    public final void zzc(zzkc command, zzbvn responseObserver) {
        j.g(command, "command");
        j.g(responseObserver, "responseObserver");
        a0.p(this.zzb, null, null, new zzgx(this, command, responseObserver, null), 3);
    }
}
