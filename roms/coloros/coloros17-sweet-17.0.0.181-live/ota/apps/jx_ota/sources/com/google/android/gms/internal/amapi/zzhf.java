package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class zzhf extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzju zzjuVar = (zzju) obj;
        zzhv zzhvVarZza = zzia.zza();
        e3 e3VarBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(zzjuVar.zze().size());
        for (Map.Entry entry : zzjuVar.zze().entrySet()) {
            e3VarBuilderWithExpectedSize.g((String) entry.getKey(), (zzhy) zzhn.zzb.reverse().convert((zzjs) entry.getValue()));
        }
        zzhvVarZza.zza(e3VarBuilderWithExpectedSize.a());
        return (zzia) zzhvVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzia zziaVar = (zzia) obj;
        zzjp zzjpVarZza = zzju.zza();
        e3 e3VarBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(zziaVar.zze().size());
        for (Map.Entry entry : zziaVar.zze().entrySet()) {
            e3VarBuilderWithExpectedSize.g((String) entry.getKey(), (zzjs) zzhn.zzb.convert((zzhy) entry.getValue()));
        }
        zzjpVarZza.zza(e3VarBuilderWithExpectedSize.a());
        return (zzju) zzjpVarZza.zzA();
    }
}
