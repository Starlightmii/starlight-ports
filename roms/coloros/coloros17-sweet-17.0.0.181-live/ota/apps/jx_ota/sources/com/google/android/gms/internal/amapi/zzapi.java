package com.google.android.gms.internal.amapi;

import android.content.pm.PackageManager;
import com.google.common.base.e0;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.t0;
import f4.d;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzapi extends zzbcx {
    final /* synthetic */ e0 zza;
    final /* synthetic */ PackageManager zzb;
    final /* synthetic */ ImmutableSet zzc;
    final /* synthetic */ Executor zzd;

    public zzapi(e0 e0Var, PackageManager packageManager, ImmutableSet immutableSet, Executor executor) {
        this.zza = e0Var;
        this.zzb = packageManager;
        this.zzc = immutableSet;
        this.zzd = executor;
    }

    @Override // com.google.android.gms.internal.amapi.zzbcx
    public final d0 zzb(final int i9) {
        final e0 e0Var = this.zza;
        final PackageManager packageManager = this.zzb;
        final ImmutableSet immutableSet = this.zzc;
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.amapi.zzaph
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzapg(packageManager, immutableSet, d.a(((zzapf) e0Var).zza)).zza(i9);
            }
        };
        Executor executor = this.zzd;
        t0 t0Var = new t0(callable);
        executor.execute(t0Var);
        return t0Var;
    }
}
