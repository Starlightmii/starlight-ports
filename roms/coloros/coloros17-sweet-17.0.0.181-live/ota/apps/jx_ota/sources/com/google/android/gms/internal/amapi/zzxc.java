package com.google.android.gms.internal.amapi;

import android.os.HandlerThread;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzxc implements b {
    final /* synthetic */ HandlerThread zza;

    public zzxc(HandlerThread handlerThread) {
        this.zza = handlerThread;
    }

    @Override // sf.b
    public final /* synthetic */ Object invoke(Object obj) {
        this.zza.quitSafely();
        return n.f10928a;
    }
}
