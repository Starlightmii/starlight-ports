package com.google.android.gms.internal.amapi;

import ag.e;
import android.content.ComponentName;
import android.content.Context;
import com.google.common.collect.ImmutableSet;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.g0;

/* JADX INFO: loaded from: classes.dex */
public final class zzvz {
    private final zzyx zza;

    public zzvz(Context context) {
        j.g(context, "context");
        int i9 = zzajd.zza;
        ComponentName componentName = new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.vanilla.environment.services.EnvironmentEndpointService");
        zzapd zzapdVarZzc = zzape.zzc();
        zzaoy zzaoyVarZzd = zzapc.zzd();
        zzaoyVarZzd.zzb("com.google.android.managementapi.environment.proto.wire.ClientEnvironmentHandler");
        zzaoyVarZzd.zza(zzajd.zze());
        zzapdVarZzc.zza(ImmutableSet.of(zzaoyVarZzd.zzd()));
        zzavn channel = zzajd.zza(context, componentName, zzapdVarZzc.zzc());
        e dispatcher = g0.f11138a;
        j.g(channel, "channel");
        j.g(dispatcher, "dispatcher");
        zzavm DEFAULT = zzavm.zza;
        j.f(DEFAULT, "DEFAULT");
        this.zza = new zzyx(channel, DEFAULT);
    }

    public final Object zza(zzzn zzznVar, c cVar) {
        return this.zza.zza(zzznVar, new zzazu(), cVar);
    }

    public final Object zzb(zzzp zzzpVar, c cVar) {
        return this.zza.zzb(zzzpVar, new zzazu(), cVar);
    }
}
