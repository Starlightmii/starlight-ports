package com.google.android.gms.internal.amapi;

import android.content.Context;
import java.time.Instant;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzajm {
    private final Context zza;

    public /* synthetic */ zzajm(Context context, zzajj zzajjVar, int i9, f fVar) {
        new zzajj(null, 1, null);
        j.g(context, "context");
        this.zza = context;
    }

    public final zzaji zza(zzava flowTriggerPoint) {
        j.g(flowTriggerPoint, "flowTriggerPoint");
        zzauw builder = zzavb.zzc();
        j.g(builder, "builder");
        String value = zzajk.zza();
        j.g(value, "value");
        builder.zzb(value);
        Instant instantNow = Instant.now();
        j.f(instantNow, "instant(...)");
        zzatq zzatqVarZza = zzaum.zza(instantNow.getEpochSecond(), instantNow.getNano());
        j.f(zzatqVarZza, "toProtoTimestamp(...)");
        builder.zzc(zzatqVarZza);
        zzauy value2 = zzauy.CLOUDDPC_EXTENSIBILITY;
        j.g(value2, "value");
        builder.zza(value2);
        builder.zzd(flowTriggerPoint);
        zzarm zzarmVarZzA = builder.zzA();
        j.f(zzarmVarZzA, "build(...)");
        return zzb((zzavb) zzarmVarZzA);
    }

    public final zzaji zzb(zzavb flowData) {
        j.g(flowData, "flowData");
        Context context = this.zza;
        return new zzajo(context, flowData, new zzajq(context));
    }
}
