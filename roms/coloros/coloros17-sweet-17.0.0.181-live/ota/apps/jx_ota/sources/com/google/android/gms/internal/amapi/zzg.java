package com.google.android.gms.internal.amapi;

import android.content.pm.PackageInstaller;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class zzg extends PackageInstaller.SessionCallback {
    private int zza;
    private final PackageInstaller zzb;
    private final zzo zzc;
    private final zzac zzd;

    public zzg(PackageInstaller packageInstaller, zzo zzoVar, zzac zzacVar) {
        this.zzb = packageInstaller;
        this.zzc = zzoVar;
        this.zzd = zzacVar;
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i9, boolean z10) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i9) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i9) {
        PackageInstaller.SessionInfo sessionInfo = this.zzb.getSessionInfo(i9);
        if (sessionInfo == null || sessionInfo.getAppPackageName() == null || !sessionInfo.getAppPackageName().equals("com.android.vending")) {
            return;
        }
        Log.i("dpcsupport", "Phonesky self-update started - track session ID " + i9);
        this.zza = i9;
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i9, boolean z10) {
        int i10 = this.zza;
        if (i10 != i9) {
            return;
        }
        Log.i("dpcsupport", "Phonesky self-update finished for session " + i10);
        if (z10) {
            zzo zzoVar = this.zzc;
            zzoVar.zza(zzz.PLAY_STORE_SELF_UPDATE_REQUESTED);
            zzoVar.zzg();
        } else {
            this.zzc.zze(zzy.PLAY_STORE_SELF_UPDATE_FAILED);
        }
        this.zzb.unregisterSessionCallback(this);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i9, float f3) {
        boolean z10 = this.zzd.zzc;
    }
}
