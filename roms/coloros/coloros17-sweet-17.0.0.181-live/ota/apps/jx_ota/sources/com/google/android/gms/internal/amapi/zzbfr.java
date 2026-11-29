package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.UserHandle;
import com.google.common.base.y;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.n0;
import com.google.common.util.concurrent.t0;
import com.google.common.util.concurrent.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbfr extends zzbaq {
    private static final zzavg zzb;
    private final Intent zzc;

    @Nullable
    private final UserHandle zzd;
    private final Context zze;
    private final Executor zzf;
    private final Executor zzg;
    private final zzbco zzh;
    private final zzbao zzi;

    @Nullable
    private zzbfq zzj;
    private boolean zzk;
    private boolean zzl;

    @Nullable
    private zzbal zzm;

    @Nullable
    private d0 zzn;

    static {
        zzavd zzavdVarZza = zzavg.zza();
        zzavdVarZza.zzb(zzbcw.zzc, Boolean.TRUE);
        zzb = zzavdVarZza.zzc();
    }

    public zzbfr(Intent intent, zzbai zzbaiVar) {
        this.zzc = intent;
        UserHandle userHandle = (UserHandle) zzbaiVar.zzf(zzbcw.zzb);
        this.zzd = userHandle;
        Context context = (Context) zzbaiVar.zzf(zzbcw.zza);
        y.l(context, "SOURCE_ANDROID_CONTEXT");
        Context applicationContext = context.getApplicationContext();
        this.zze = userHandle != null ? zzl(applicationContext, userHandle) : applicationContext;
        Executor executorZzg = zzbaiVar.zzg();
        y.l(executorZzg, "NameResolver.Args.getOffloadExecutor()");
        this.zzf = executorZzg;
        this.zzg = new n0(executorZzg);
        this.zzh = zzbaiVar.zze();
        this.zzi = zzbaiVar.zzc();
    }

    public static /* synthetic */ zzban zze(zzbfr zzbfrVar) throws zzbcg {
        PackageManager packageManager = zzbfrVar.zze.getPackageManager();
        Intent intent = zzbfrVar.zzc;
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 268435456);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            throw new zzbcg(zzbcf.zzh.zzh("Service not found for intent ".concat(String.valueOf(intent))), null);
        }
        Intent intent2 = new Intent();
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            Iterator<String> it = categories.iterator();
            while (it.hasNext()) {
                intent2.addCategory(it.next());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ResolveInfo> it2 = listQueryIntentServices.iterator();
        while (it2.hasNext()) {
            ServiceInfo serviceInfo = it2.next().serviceInfo;
            intent2.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
            zzbct zzbctVar = new zzbct();
            zzbctVar.zza(intent2);
            zzbctVar.zzb(zzbfrVar.zzd);
            zzbcv zzbcvVarZzc = zzbctVar.zzc();
            arrayList.add(new zzaxd(Collections.singletonList(zzbcvVarZzc), zzb));
        }
        zzbam zzbamVarZzc = zzban.zzc();
        zzbamVarZzc.zza(zzbch.zzc(arrayList));
        zzbamVarZzc.zzc(zzbfrVar.zzi.zza(ImmutableMap.of()));
        return zzbamVarZzc.zzd();
    }

    public static void zzh(zzbfr zzbfrVar) {
        zzbco zzbcoVar = zzbfrVar.zzh;
        zzbcoVar.zzd();
        y.q(zzbfrVar.zzn != null);
        y.q(zzbfrVar.zzn.isDone());
        zzbal zzbalVar = zzbfrVar.zzm;
        zzbalVar.getClass();
        w.a(zzbfrVar.zzn, new zzbfn(zzbfrVar, zzbalVar), zzbcoVar);
        zzbfrVar.zzn = null;
        if (zzbfrVar.zzl) {
            zzbfrVar.zzl = false;
            zzbfrVar.zzm();
        }
    }

    public static /* synthetic */ void zzi(zzbfr zzbfrVar) {
        zzbfq zzbfqVar = zzbfrVar.zzj;
        if (zzbfqVar != null) {
            zzbfrVar.zze.unregisterReceiver(zzbfqVar);
            zzbfrVar.zzj = null;
        }
    }

    public static /* synthetic */ void zzj(zzbfr zzbfrVar) {
        y.p("Already registered!", zzbfrVar.zzj == null);
        zzbfrVar.zzj = new zzbfq(zzbfrVar);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addDataScheme("package");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        Context context = zzbfrVar.zze;
        context.registerReceiver(zzbfrVar.zzj, intentFilter);
        context.registerReceiver(zzbfrVar.zzj, new IntentFilter("android.intent.action.USER_UNLOCKED"));
    }

    private static Context zzl(Context context, UserHandle userHandle) {
        try {
            return zzbgy.zza(context, userHandle, 0);
        } catch (ReflectiveOperationException unused) {
            throw new IllegalArgumentException("TARGET_ANDROID_USER NameResolver.Arg requires SDK_INT >= R and @SystemApi visibility");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm() {
        zzbco zzbcoVar = this.zzh;
        zzbcoVar.zzd();
        if (this.zzk) {
            return;
        }
        if (this.zzn != null) {
            this.zzl = true;
            return;
        }
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.amapi.zzbfk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzbfr.zze(this.zza);
            }
        };
        Executor executor = this.zzg;
        t0 t0Var = new t0(callable);
        executor.execute(t0Var);
        this.zzn = t0Var;
        t0Var.addListener(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbfl
            @Override // java.lang.Runnable
            public final void run() {
                zzbfr.zzh(this.zza);
            }
        }, zzbcoVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final String zza() {
        return "localhost";
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzb() {
        y.p("Not started!", this.zzm != null);
        zzm();
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzc() {
        this.zzh.zzd();
        if (this.zzk) {
            return;
        }
        this.zzk = true;
        this.zzg.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbfm
            @Override // java.lang.Runnable
            public final void run() {
                zzbfr.zzi(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzd(zzbal zzbalVar) {
        y.p("Already started!", this.zzm == null);
        y.p("Resolver is shutdown", !this.zzk);
        zzbalVar.getClass();
        this.zzm = zzbalVar;
        this.zzg.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbfj
            @Override // java.lang.Runnable
            public final void run() {
                zzbfr.zzj(this.zza);
            }
        });
        zzm();
    }
}
