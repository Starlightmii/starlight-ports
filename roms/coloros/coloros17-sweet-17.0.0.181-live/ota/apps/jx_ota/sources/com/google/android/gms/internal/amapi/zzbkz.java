package com.google.android.gms.internal.amapi;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
final class zzbkz implements zzbsx {
    public final String toString() {
        return "grpc-default-executor";
    }

    @Override // com.google.android.gms.internal.amapi.zzbsx
    public final /* bridge */ /* synthetic */ Object zza() {
        return Executors.newCachedThreadPool(zzblf.zzc("grpc-default-executor-%d", true));
    }

    @Override // com.google.android.gms.internal.amapi.zzbsx
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }
}
