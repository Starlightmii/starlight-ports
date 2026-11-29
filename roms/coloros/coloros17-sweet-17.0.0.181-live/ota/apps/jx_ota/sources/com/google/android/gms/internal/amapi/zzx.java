package com.google.android.gms.internal.amapi;

import android.app.PendingIntent;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInstaller;
import android.os.Handler;
import android.os.UserManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
final class zzx extends BroadcastReceiver {
    private final Context zza;
    private final ComponentName zzb;
    private final Handler zzc;
    private final DevicePolicyManager zzd;
    private final PackageInstaller zze;
    private final UserManager zzf;
    private final boolean zzg;
    private zzo zzh;
    private boolean zzi;
    private PackageInstaller.Session zzj;
    private boolean zzk = false;

    public zzx(Context context, ComponentName componentName, Handler handler, boolean z10) {
        this.zza = context;
        this.zzb = componentName;
        this.zzc = handler;
        this.zzg = z10;
        this.zzd = (DevicePolicyManager) context.getSystemService("device_policy");
        this.zze = context.getPackageManager().getPackageInstaller();
        this.zzf = (UserManager) context.getSystemService("user");
    }

    private final synchronized void zzd(zzy zzyVar) {
        if (this.zzk) {
            return;
        }
        this.zzk = true;
        this.zza.unregisterReceiver(this);
        zze();
        this.zzh.zze(zzyVar);
    }

    private final void zze() {
        if (this.zzi) {
            return;
        }
        this.zzd.clearUserRestriction(this.zzb, "ensure_verify_apps");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzf() {
        if (this.zzk) {
            return;
        }
        this.zzk = true;
        Log.i("dpcsupport", "Successfully updated Play Store.");
        this.zza.unregisterReceiver(this);
        zze();
        this.zzh.zzg();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zzc.post(new zzw(this, intent));
    }

    public final void zzc(InputStream inputStream, zzo zzoVar) {
        this.zzh = zzoVar;
        this.zza.registerReceiver(this, new IntentFilter("PLAY_STORE_UPDATE_COMPLETE"), 2);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        this.zza.registerReceiver(this, intentFilter, 2);
        boolean z10 = this.zzf.getUserRestrictions().getBoolean("ensure_verify_apps");
        this.zzi = z10;
        if (!z10) {
            this.zzd.addUserRestriction(this.zzb, "ensure_verify_apps");
        }
        try {
            PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
            sessionParams.setAppPackageName("com.android.vending");
            PackageInstaller packageInstaller = this.zze;
            int iCreateSession = packageInstaller.createSession(sessionParams);
            PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
            this.zzj = sessionOpenSession;
            OutputStream outputStreamOpenWrite = sessionOpenSession.openWrite("dpcsupport", 0L, -1L);
            byte[] bArr = new byte[65536];
            while (true) {
                int i9 = inputStream.read(bArr);
                if (i9 == -1) {
                    break;
                } else {
                    outputStreamOpenWrite.write(bArr, 0, i9);
                }
            }
            this.zzj.fsync(outputStreamOpenWrite);
            inputStream.close();
            outputStreamOpenWrite.close();
            PackageInstaller.Session session = this.zzj;
            Context context = this.zza;
            Intent intent = new Intent("PLAY_STORE_UPDATE_COMPLETE");
            boolean z11 = this.zzg;
            if (z11) {
                intent.setPackage(context.getPackageName());
            }
            session.commit(PendingIntent.getBroadcast(context, iCreateSession, intent, z11 ? 33554432 : 67108864).getIntentSender());
        } catch (IOException e3) {
            Log.e("dpcsupport", "Failed to install play store apk", e3);
            zzd(zzy.PLAY_STORE_INSTALL_FAILED);
        }
    }
}
