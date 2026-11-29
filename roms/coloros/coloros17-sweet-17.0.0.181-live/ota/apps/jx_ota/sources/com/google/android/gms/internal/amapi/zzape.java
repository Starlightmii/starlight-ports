package com.google.android.gms.internal.amapi;

import com.google.common.base.o;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.a3;
import com.google.common.collect.e3;
import com.google.common.collect.h9;
import com.google.common.collect.u6;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzape {
    public static zzapd zzc() {
        return new zzaov();
    }

    public abstract ImmutableSet zza();

    public final ImmutableMap zzb() {
        a3 a3VarBuilder = ImmutableList.builder();
        h9 it = zza().iterator();
        while (it.hasNext()) {
            zzapc zzapcVar = (zzapc) it.next();
            e3 e3VarBuilder = ImmutableMap.builder();
            e3 e3VarBuilder2 = ImmutableMap.builder();
            e3VarBuilder2.g("service", zzapcVar.zzc());
            e3VarBuilder.g("name", ImmutableList.of(e3VarBuilder2.d()));
            zzapb zzapbVarZza = zzapcVar.zza();
            if (zzapbVarZza != null && zzapbVarZza.zzf()) {
                e3VarBuilder.i(ImmutableMap.of("retryPolicy", ImmutableMap.builder().g("maxAttempts", Double.valueOf(zzapbVarZza.zzd())).g("initialBackoff", zzapbVarZza.zzb() + "s").g("maxBackoff", zzapbVarZza.zzc() + "s").g("backoffMultiplier", Double.valueOf(zzapbVarZza.zza())).g("retryableStatusCodes", u6.j0(zzapbVarZza.zze(), new o() { // from class: com.google.android.gms.internal.amapi.zzaoz
                    @Override // com.google.common.base.o
                    public final Object apply(Object obj) {
                        return ((zzbcb) obj).name();
                    }
                })).d()));
            }
            a3VarBuilder.d(e3VarBuilder.d());
        }
        return ImmutableMap.of("methodConfig", a3VarBuilder.b());
    }
}
