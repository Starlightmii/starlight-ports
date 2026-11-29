package com.google.android.gms.internal.amapi;

import android.content.Context;
import k5.b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzvj extends zzyr {
    private static final zzajh zza = zzajg.zza("EnvironmentListenerService");
    private final b zzb;
    private final zzajm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvj(Context applicationContext, b environmentListener, zzajm firelogFlowLoggerFactory) {
        super(null, 1, null);
        j.g(applicationContext, "applicationContext");
        j.g(environmentListener, "environmentListener");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        this.zzc = firelogFlowLoggerFactory;
    }

    private static final void zzc(zzaji zzajiVar, zzajf zzajfVar) {
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.UPDATED_ENVIRONMENT_EVENT);
        zzcbt builder = zzccc.zzc();
        j.g(builder, "builder");
        zzcdy value = zzcdy.API_LAYER_PUBLIC;
        j.g(value, "value");
        builder.zza(value);
        zzajf zzajfVar2 = zzajf.PENDING;
        int iOrdinal = zzajfVar.ordinal();
        if (iOrdinal == 0) {
            zzcbw builder2 = zzcbx.zzc();
            j.g(builder2, "builder");
            zzarm zzarmVarZzA = builder2.zzA();
            j.f(zzarmVarZzA, "build(...)");
            builder.zzc((zzcbx) zzarmVarZzA);
        } else if (iOrdinal == 1) {
            zzcby builder3 = zzcbz.zzc();
            j.g(builder3, "builder");
            zzarm zzarmVarZzA2 = builder3.zzA();
            j.f(zzarmVarZzA2, "build(...)");
            builder.zzd((zzcbz) zzarmVarZzA2);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zzcbu builder4 = zzcbv.zzc();
            j.g(builder4, "builder");
            zzccb value2 = zzccb.UPDATED_ENVIRONMENT_FAILURE_REASON_ENVIRONMENT_LISTENER_EXCEPTION;
            j.g(value2, "value");
            builder4.zza(value2);
            zzarm zzarmVarZzA3 = builder4.zzA();
            j.f(zzarmVarZzA3, "build(...)");
            builder.zzb((zzcbv) zzarmVarZzA3);
        }
        zzarm zzarmVarZzA4 = builder.zzA();
        j.f(zzarmVarZzA4, "build(...)");
        zzbwlVarZza.zzv((zzccc) zzarmVarZzA4);
        zzajiVar.zzc(zzbwlVarZza.zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzyr
    public final Object zza(zzzf zzzfVar, c cVar) {
        zzavb zzavbVarZzd = zzzfVar.zzi() ? zzzfVar.zzd() : zzavb.zze();
        j.d(zzavbVarZzd);
        zzaji zzajiVarZzb = this.zzc.zzb(zzavbVarZzd);
        try {
            zzc(zzajiVarZzb, zzajf.PENDING);
            if (zzzfVar.zzh()) {
                throw null;
            }
            zza.zzd("No event in EnvironmentEvent");
            zzc(zzajiVarZzb, zzajf.SUCCESS);
            zzzh zzzhVarZzb = zzzh.zzb();
            j.f(zzzhVarZzb, "getDefaultInstance(...)");
            return zzzhVarZzb;
        } catch (Exception e3) {
            zza.zze("Call to onEnvironmentEvent on environmentListener failed", e3);
            zzc(zzajiVarZzb, zzajf.FAILURE);
        }
    }
}
