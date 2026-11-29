package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInstaller;
import android.os.Handler;
import android.util.Log;
import java.io.InputStream;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class zzn {
    private final ComponentName zza;
    private final Context zzb;
    private final Handler zzc;
    private final zzf zzd;
    private final zze zze;
    private final PackageInstaller zzh;
    private zzo zzl;
    private zzg zzm;
    private zzac zzn;
    private final AtomicBoolean zzf = new AtomicBoolean(false);
    private final AtomicBoolean zzg = new AtomicBoolean(false);
    private final AtomicInteger zzi = new AtomicInteger(0);
    private final AtomicInteger zzj = new AtomicInteger(0);
    private final zzo zzk = new zzk(this);

    public zzn(ComponentName componentName, Context context, Handler handler) {
        this.zzh = context.getPackageManager().getPackageInstaller();
        this.zza = componentName;
        this.zzb = context;
        this.zzc = handler;
        this.zzd = new zzf(context);
        this.zze = new zze(context);
    }

    public static /* synthetic */ void zzj(zzn zznVar) {
        if (zznVar.zzf.get()) {
            return;
        }
        zznVar.zzh.unregisterSessionCallback(zznVar.zzm);
        zznVar.zzk.zze(zzy.PLAY_STORE_SELF_UPDATE_TIMEOUT);
    }

    public static /* bridge */ /* synthetic */ void zzm(zzn zznVar, InputStream inputStream) {
        zzo zzoVar = zznVar.zzk;
        zzoVar.zzd(zzz.PLAY_STORE_PIN_INSTALL);
        Log.i("dpcsupport", "Installing Play Store.");
        zzac zzacVar = zznVar.zzn;
        if (zzacVar.zzb) {
            new zzx(zznVar.zzb, zznVar.zza, zznVar.zzc, zzacVar.zzd).zzc(inputStream, new zzm(zznVar));
        } else {
            new zzx(zznVar.zzb, zznVar.zza, zznVar.zzc, zzacVar.zzd).zzc(inputStream, zzoVar);
        }
    }

    public static /* bridge */ /* synthetic */ void zzn(zzn zznVar) {
        zznVar.zzj.incrementAndGet();
        zznVar.zzr();
    }

    public static /* bridge */ /* synthetic */ void zzo(final zzn zznVar) {
        zznVar.zzk.zzd(zzz.PLAY_STORE_SELF_UPDATE_RETRIED);
        zznVar.zzi.incrementAndGet();
        zznVar.zzc.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzi
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzs();
            }
        }, zznVar.zzn.zzg.toMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzr() {
        AtomicBoolean atomicBoolean = this.zzg;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        if (this.zzm == null) {
            this.zzm = new zzg(this.zzh, this.zzk, this.zzn);
        }
        this.zzh.registerSessionCallback(this.zzm);
        Context context = this.zzb;
        context.bindService(zzh.zza, new zzr(context, this.zzk), 1);
        this.zzc.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzj
            @Override // java.lang.Runnable
            public final void run() {
                zzn.zzj(this.zza);
            }
        }, this.zzn.zzf.toMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzs() {
        if (this.zzg.get()) {
            Log.i("dpcsupport", "Self-update is already running.");
            return;
        }
        if (this.zzn.zza) {
            zzf zzfVar = this.zzd;
            if (zzfVar.zza() >= 82980000 && (zzfVar.zza() >= 84510000 || !this.zzn.zzb || !this.zze.zza())) {
                try {
                    if (Instant.now().minusMillis(zzfVar.zzb()).isBefore(Instant.ofEpochMilli(600000L)) && zzfVar.zza() > 83600000) {
                        Log.i("dpcsupport", "Self-update is recently complete.");
                        this.zzk.zzg();
                        return;
                    }
                } catch (IllegalArgumentException unused) {
                }
                if (this.zzf.get()) {
                    Log.i("dpcsupport", "Self-update is already complete.");
                    this.zzk.zzg();
                    return;
                } else {
                    Log.i("dpcsupport", "Initiating self-update.");
                    zzr();
                    return;
                }
            }
        }
        Log.i("dpcsupport", "Self-update is not eligible.");
        if (this.zze.zza()) {
            Log.i("dpcsupport", "Downloading Play Store.");
            this.zzg.set(true);
            if (this.zzn.zzb) {
                this.zzk.zzd(zzz.PLAY_STORE_PIN_DOWNLOAD);
            }
            new zzv(this.zzb, this.zzc).zzf(new zzl(this), this.zzn.zzb);
        }
    }

    public final void zzq(zzo zzoVar, zzac zzacVar) {
        this.zzl = zzoVar;
        this.zzn = zzacVar;
        this.zzm = new zzg(this.zzh, this.zzk, zzacVar);
        zzs();
    }
}
