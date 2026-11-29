package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbai {
    private final int zza;
    private final zzbbe zzb;
    private final zzbco zzc;
    private final zzbao zzd;

    @Nullable
    private final ScheduledExecutorService zze;

    @Nullable
    private final zzavp zzf;

    @Nullable
    private final Executor zzg;
    private final zzbad zzh;

    @Nullable
    private final zzbaw zzi;

    @Nullable
    private final IdentityHashMap zzj;

    public /* synthetic */ zzbai(zzbag zzbagVar, zzbap zzbapVar) {
        Integer num = zzbagVar.zza;
        y.l(num, "defaultPort not set");
        this.zza = num.intValue();
        zzbbe zzbbeVar = zzbagVar.zzb;
        y.l(zzbbeVar, "proxyDetector not set");
        this.zzb = zzbbeVar;
        zzbco zzbcoVar = zzbagVar.zzc;
        y.l(zzbcoVar, "syncContext not set");
        this.zzc = zzbcoVar;
        zzbao zzbaoVar = zzbagVar.zzd;
        y.l(zzbaoVar, "serviceConfigParser not set");
        this.zzd = zzbaoVar;
        this.zze = zzbagVar.zze;
        this.zzf = zzbagVar.zzf;
        this.zzg = zzbagVar.zzg;
        this.zzh = zzbagVar.zzh != null ? zzbagVar.zzh : new zzbaf(this);
        this.zzi = zzbagVar.zzi;
        IdentityHashMap identityHashMap = zzbagVar.zzj;
        this.zzj = identityHashMap != null ? new IdentityHashMap(identityHashMap) : null;
    }

    public static zzbag zzb() {
        return new zzbag();
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.a(this.zza, "defaultPort");
        dVarE.b(this.zzb, "proxyDetector");
        dVarE.b(this.zzc, "syncContext");
        dVarE.b(this.zzd, "serviceConfigParser");
        dVarE.b(this.zzj, "customArgs");
        dVarE.b(this.zze, "scheduledExecutorService");
        dVarE.b(this.zzf, "channelLogger");
        dVarE.b(this.zzg, "executor");
        dVarE.b(null, "overrideAuthority");
        dVarE.b(this.zzh, "metricRecorder");
        dVarE.b(this.zzi, "nameResolverRegistry");
        return dVarE.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final zzbao zzc() {
        return this.zzd;
    }

    public final zzbbe zzd() {
        return this.zzb;
    }

    public final zzbco zze() {
        return this.zzc;
    }

    @Nullable
    public final Object zzf(zzbah zzbahVar) {
        IdentityHashMap identityHashMap = this.zzj;
        if (identityHashMap != null) {
            return identityHashMap.get(zzbahVar);
        }
        return null;
    }

    @Nullable
    public final Executor zzg() {
        return this.zzg;
    }

    public final ScheduledExecutorService zzh() {
        ScheduledExecutorService scheduledExecutorService = this.zze;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
    }
}
