package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class zzbag {
    private Integer zza;
    private zzbbe zzb;
    private zzbco zzc;
    private zzbao zzd;
    private ScheduledExecutorService zze;
    private zzavp zzf;
    private Executor zzg;
    private zzbad zzh;
    private zzbaw zzi;
    private IdentityHashMap zzj;

    public final zzbag zzc(zzbah zzbahVar, Object obj) {
        y.l(zzbahVar, "key");
        y.l(obj, "value");
        if (this.zzj == null) {
            this.zzj = new IdentityHashMap();
        }
        this.zzj.put(zzbahVar, obj);
        return this;
    }

    public final zzbag zzd(zzavp zzavpVar) {
        zzavpVar.getClass();
        this.zzf = zzavpVar;
        return this;
    }

    public final zzbag zze(int i9) {
        this.zza = 443;
        return this;
    }

    public final zzbag zzf(zzbad zzbadVar) {
        y.l(zzbadVar, "metricRecorder");
        this.zzh = zzbadVar;
        return this;
    }

    public final zzbag zzg(zzbaw zzbawVar) {
        this.zzi = zzbawVar;
        return this;
    }

    public final zzbag zzh(Executor executor) {
        this.zzg = executor;
        return this;
    }

    public final zzbag zzi(zzbbe zzbbeVar) {
        zzbbeVar.getClass();
        this.zzb = zzbbeVar;
        return this;
    }

    public final zzbag zzj(ScheduledExecutorService scheduledExecutorService) {
        scheduledExecutorService.getClass();
        this.zze = scheduledExecutorService;
        return this;
    }

    public final zzbag zzk(zzbao zzbaoVar) {
        zzbaoVar.getClass();
        this.zzd = zzbaoVar;
        return this;
    }

    public final zzbag zzl(zzbco zzbcoVar) {
        zzbcoVar.getClass();
        this.zzc = zzbcoVar;
        return this;
    }

    public final zzbai zzm() {
        return new zzbai(this, null);
    }
}
