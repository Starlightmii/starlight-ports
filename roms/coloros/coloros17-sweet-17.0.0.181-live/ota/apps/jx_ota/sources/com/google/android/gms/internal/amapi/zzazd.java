package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzazd extends zzayp {
    private static final zzbaj zza = zzbaj.zza(new zzazc());

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(zzd(), "policy");
        dVarE.a(5, "priority");
        dVarE.e("available", true);
        return dVarE.toString();
    }

    public abstract int zzb();

    public zzbaj zzc(Map map) {
        return zza;
    }

    public abstract String zzd();

    public abstract boolean zze();
}
