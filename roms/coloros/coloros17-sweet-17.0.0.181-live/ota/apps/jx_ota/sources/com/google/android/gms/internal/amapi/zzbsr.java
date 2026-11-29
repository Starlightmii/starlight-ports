package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzbsr {
    private final String zza;
    private final Map zzb;

    public zzbsr(String str, Map map) {
        y.l(str, "policyName");
        this.zza = str;
        y.l(map, "rawConfigValue");
        this.zzb = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbsr) {
            zzbsr zzbsrVar = (zzbsr) obj;
            if (this.zza.equals(zzbsrVar.zza) && this.zzb.equals(zzbsrVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "policyName");
        dVarE.b(this.zzb, "rawConfigValue");
        return dVarE.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final Map zzb() {
        return this.zzb;
    }
}
