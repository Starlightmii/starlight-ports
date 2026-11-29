package com.google.android.managementapi.notification;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.LifecycleService;
import com.google.android.gms.internal.amapi.zzacb;
import com.google.android.gms.internal.amapi.zzajc;
import com.google.android.gms.internal.amapi.zzajd;
import com.google.android.gms.internal.amapi.zzajm;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler;
import com.google.common.base.e0;
import k5.b;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import m5.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotificationReceiverService extends LifecycleService {
    private e0 zza;
    private a zzb;

    public b5.a getAccountSetupListener() {
        return null;
    }

    public d5.a getAppRolesListener() {
        return null;
    }

    public e5.a getCommandListener() {
        return null;
    }

    public i5.a getDpcMigrationListener() {
        return null;
    }

    public OemSystemUpdateHandler getOemSystemUpdateHandler() {
        return null;
    }

    public b getPrepareEnvironmentListener() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final IBinder onBind(Intent intent) {
        j.g(intent, "intent");
        super.onBind(intent);
        e0 e0Var = this.zza;
        if (e0Var != null) {
            return (IBinder) e0Var.get();
        }
        j.n("binderSupplier");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        setupInjection();
        Context applicationContext = getApplicationContext();
        j.f(applicationContext, "getApplicationContext(...)");
        this.zzb = new a();
        getCommandListener();
        getDpcMigrationListener();
        getPrepareEnvironmentListener();
        getAccountSetupListener();
        getAppRolesListener();
        OemSystemUpdateHandler oemSystemUpdateHandler = getOemSystemUpdateHandler();
        this.zza = zzajd.zzb(this, this, k.R(new zzajc[]{null, null, null, null, null, null, null, null, oemSystemUpdateHandler != null ? new zzajc("com.google.android.managementapi.oemsystemupdate.proto.wire.SdkHostedOemSystemUpdateService", new zzacb(applicationContext, oemSystemUpdateHandler, new zzajm(applicationContext, null, 2, 0 == true ? 1 : 0))) : null, null}));
    }

    public void setupInjection() {
    }
}
