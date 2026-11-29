package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
final class zzblg {
    final int zza;
    final long zzb;
    final Set zzc;

    public zzblg(int i9, long j2, Set set) {
        this.zza = i9;
        this.zzb = j2;
        this.zzc = ImmutableSet.copyOf((Collection) set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzblg.class == obj.getClass()) {
            zzblg zzblgVar = (zzblg) obj;
            if (this.zza == zzblgVar.zza && this.zzb == zzblgVar.zzb && Objects.equals(this.zzc, zzblgVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.a(this.zza, "maxAttempts");
        dVarE.d("hedgingDelayNanos", this.zzb);
        dVarE.b(this.zzc, "nonFatalStatusCodes");
        return dVarE.toString();
    }
}
