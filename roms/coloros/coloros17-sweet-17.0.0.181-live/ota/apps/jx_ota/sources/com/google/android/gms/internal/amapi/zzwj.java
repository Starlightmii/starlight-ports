package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import kotlin.Result;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.g;

/* JADX INFO: loaded from: classes.dex */
public final class zzwj implements ServiceConnection {
    final /* synthetic */ Context zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ g zzc;
    final /* synthetic */ zzwk zzd;

    public zzwj(Context context, String str, g gVar, zzwk zzwkVar) {
        this.zza = context;
        this.zzb = str;
        this.zzc = gVar;
        this.zzd = zzwkVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) throws RemoteException {
        j.g(name, "name");
        j.g(service, "service");
        try {
            Bundle bundleZzc = zzae.zza(service).zzc(this.zza.getPackageName(), this.zzb, Bundle.EMPTY);
            j.d(bundleZzc);
            this.zzc.resumeWith(Result.m48constructorimpl(zzwk.zzb(this.zzd, bundleZzc)));
            this.zza.unbindService(this);
        } catch (DeadObjectException e3) {
            this.zzc.resumeWith(Result.m48constructorimpl(d.a(e3)));
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        j.g(name, "name");
        zzwk.zzc.zzb("onServiceDisconnected");
    }
}
