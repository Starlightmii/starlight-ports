package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import androidx.lifecycle.y;
import com.google.common.base.e0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.collections.p;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzajd {
    public static final /* synthetic */ int zza = 0;
    private static final Duration zzb;
    private static final Executor zzc;
    private static final zzapb zzd;

    static {
        Duration durationOfSeconds = Duration.ofSeconds(10L);
        j.f(durationOfSeconds, "ofSeconds(...)");
        zzb = durationOfSeconds;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        j.f(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        zzc = executorServiceNewCachedThreadPool;
        zzapa zzapaVarZzg = zzapb.zzg();
        zzapaVarZzg.zza(2.0d);
        zzapaVarZzg.zzc(0.25f);
        zzapaVarZzg.zzf(ImmutableList.of(zzbcf.zzj.zzb()));
        zzapaVarZzg.zze(1.0f);
        zzapaVarZzg.zzd(3);
        zzd = zzapaVarZzg.zzh();
    }

    public static final zzavn zza(Context context, ComponentName componentName, zzape zzapeVar) {
        j.g(context, "context");
        j.g(componentName, "componentName");
        zzbdb zzbdbVarZze = zzbdb.zze(zzbcv.zzc(componentName), context);
        zzbdbVarZze.zzg(zzd(context));
        zzbdbVarZze.zzf(zzb.toMillis(), TimeUnit.MILLISECONDS);
        if (zzapeVar != null) {
            zzbdbVarZze.zzc(zzapeVar.zzb());
            zzbdbVarZze.zzd();
        }
        zzazj zzazjVarZza = zzbdbVarZze.zza();
        j.f(zzazjVarZza, "build(...)");
        return zzazjVarZza;
    }

    public static final e0 zzb(Context serviceContext, y serviceLifecycleOwner, List namedBindableServices) {
        j.g(serviceContext, "serviceContext");
        j.g(serviceLifecycleOwner, "serviceLifecycleOwner");
        j.g(namedBindableServices, "namedBindableServices");
        zzbdo zzbdoVarZzb = zzbdq.zzb();
        List list = namedBindableServices;
        ArrayList arrayList = new ArrayList(p.u0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzajc) it.next()).zzb());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            zzbdoVarZzb.zza((String) it2.next(), zzbdm.zzb(zzbdm.zzc(), zzd(serviceContext)));
        }
        zzbdg zzbdgVar = new zzbdg();
        zzbdf zzbdfVarZze = zzbdf.zze(zzbcv.zzd(serviceContext, serviceContext.getClass()), zzbdgVar);
        zzbdfVarZze.zzf(zzbdoVarZzb.zzb());
        ArrayList arrayList2 = new ArrayList(p.u0(list));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((zzajc) it3.next()).zza());
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            zzbdfVarZze.zzb((zzavh) it4.next());
        }
        e0 e0VarZza = zzapm.zza(zzbdfVarZze.zza(), zzbdgVar, serviceLifecycleOwner);
        j.f(e0VarZza, "attachBinderServerToServiceLifecycle(...)");
        return e0VarZza;
    }

    public static final zzazj zzc(Context context, ComponentName componentName) {
        j.g(context, "context");
        j.g(componentName, "componentName");
        zzbdb zzbdbVarZze = zzbdb.zze(zzbcv.zzc(componentName), context);
        zzbdbVarZze.zzg(zzbdm.zzc());
        zzbdbVarZze.zzf(zzb.toMillis(), TimeUnit.MILLISECONDS);
        zzazj zzazjVarZza = zzbdbVarZze.zza();
        j.f(zzazjVarZza, "build(...)");
        return zzazjVarZza;
    }

    public static final zzbdn zzd(Context context) {
        j.g(context, "context");
        zzbcx zzbcxVarZza = zzapj.zza(context, ImmutableSet.of("com.google.android.apps.work.clouddpc"), zzc);
        j.f(zzbcxVarZza, "firstPartyOnlyAllowlistAsync(...)");
        return zzbcxVarZza;
    }

    public static final zzapb zze() {
        return zzd;
    }
}
