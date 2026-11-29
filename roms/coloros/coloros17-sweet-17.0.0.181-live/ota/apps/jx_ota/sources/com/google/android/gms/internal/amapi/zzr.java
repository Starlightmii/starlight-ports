package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.f0;
import com.google.common.util.concurrent.h0;
import com.google.common.util.concurrent.k0;
import com.google.common.util.concurrent.m0;
import com.google.common.util.concurrent.t0;
import com.google.common.util.concurrent.w;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class zzr implements ServiceConnection {
    private final Context zza;
    private final zzo zzb;
    private final Executor zzc;
    private zzaf zzd;

    public zzr(Context context, zzo zzoVar) {
        f0 k0Var;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        if (executorServiceNewCachedThreadPool instanceof f0) {
            k0Var = (f0) executorServiceNewCachedThreadPool;
        } else {
            k0Var = executorServiceNewCachedThreadPool instanceof ScheduledExecutorService ? new k0((ScheduledExecutorService) executorServiceNewCachedThreadPool) : new h0(executorServiceNewCachedThreadPool);
        }
        this.zza = context;
        this.zzb = zzoVar;
        this.zzc = k0Var;
    }

    public static /* synthetic */ void zzb(zzr zzrVar, zzaf zzafVar, String str) {
        try {
            Bundle bundleZzc = zzafVar.zzc(zzrVar.zza.getPackageName(), "com.android.vending", new Bundle());
            int i9 = bundleZzc.getInt("status_code", -4);
            if (i9 == -5) {
                Log.i("dpcsupport", "Phonesky already up to date, skip self-update.");
                zzrVar.zzb.zzg();
                return;
            }
            if (i9 == -4) {
                zzrVar.zzb.zze(zzy.PLAY_STORE_SELF_UPDATE_REQUEST_FAILED);
                return;
            }
            if (i9 == 0) {
                zzrVar.zzb.zzd(zzz.PLAY_STORE_SELF_UPDATE_REQUESTED);
                return;
            }
            Log.i("dpcsupport", "Phonesky self-update failed with reason: " + (bundleZzc.containsKey("reason") ? bundleZzc.getString("reason") : "unknown"));
            zzrVar.zzb.zze(zzy.PLAY_STORE_SELF_UPDATE_FAILED);
        } catch (Exception e3) {
            zzrVar.zzb.zzf(zzy.PLAY_STORE_SELF_UPDATE_FAILED, e3);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        d0 d0Var;
        final zzaf zzafVarZza = zzae.zza(iBinder);
        this.zzd = zzafVarZza;
        if (zzafVarZza == null) {
            d0Var = a0.f6741b;
        } else {
            final String str = "com.android.vending";
            Runnable runnable = new Runnable(zzafVarZza, str) { // from class: com.google.android.gms.internal.amapi.zzp
                public final /* synthetic */ zzaf zzb;
                public final /* synthetic */ String zzc = "com.android.vending";

                @Override // java.lang.Runnable
                public final void run() {
                    zzr.zzb(this.zza, this.zzb, this.zzc);
                }
            };
            Executor executor = this.zzc;
            t0 t0Var = new t0(Executors.callable(runnable, null));
            executor.execute(t0Var);
            d0Var = t0Var;
        }
        zzq zzqVar = new zzq(this);
        d0Var.addListener(new m0(d0Var, zzqVar), w.b());
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.i("dpcsupport", "PlayInstallServiceConnection disconnected");
    }
}
