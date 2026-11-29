package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzky extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzlp zzlpVar = (zzlp) obj;
        zzld zzldVarZza = zzlf.zza();
        e3 e3VarBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(zzlpVar.zze().size());
        for (Map.Entry entry : zzlpVar.zze().entrySet()) {
            e3VarBuilderWithExpectedSize.g((String) entry.getKey(), (zzlh) zzla.zzb.reverse().convert((zzlr) entry.getValue()));
        }
        zzldVarZza.zza(e3VarBuilderWithExpectedSize.a());
        return (zzlf) zzldVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzlf zzlfVar = (zzlf) obj;
        zzln zzlnVarZza = zzlp.zza();
        e3 e3VarBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(zzlfVar.zze().size());
        for (Map.Entry entry : zzlfVar.zze().entrySet()) {
            e3VarBuilderWithExpectedSize.g((String) entry.getKey(), (zzlr) zzla.zzb.convert((zzlh) entry.getValue()));
        }
        zzlnVarZza.zza(e3VarBuilderWithExpectedSize.a());
        return (zzlp) zzlnVarZza.zzA();
    }
}
