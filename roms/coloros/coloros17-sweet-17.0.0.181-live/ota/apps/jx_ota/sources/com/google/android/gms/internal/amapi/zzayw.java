package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzayw {
    private final List zza;
    private final zzavg zzb;

    @Nullable
    private final Object zzc;

    public /* synthetic */ zzayw(List list, zzavg zzavgVar, Object obj, zzaza zzazaVar) {
        y.l(list, "addresses");
        this.zza = Collections.unmodifiableList(new ArrayList(list));
        y.l(zzavgVar, "attributes");
        this.zzb = zzavgVar;
        this.zzc = obj;
    }

    public static zzayv zzb() {
        return new zzayv();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzayw)) {
            return false;
        }
        zzayw zzaywVar = (zzayw) obj;
        return Objects.equals(this.zza, zzaywVar.zza) && Objects.equals(this.zzb, zzaywVar.zzb) && Objects.equals(this.zzc, zzaywVar.zzc);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "addresses");
        dVarE.b(this.zzb, "attributes");
        dVarE.b(this.zzc, "loadBalancingPolicyConfig");
        return dVarE.toString();
    }

    public final zzavg zza() {
        return this.zzb;
    }

    public final zzayv zzc() {
        zzayv zzayvVar = new zzayv();
        zzayvVar.zza(this.zza);
        zzayvVar.zzb(this.zzb);
        zzayvVar.zzc(this.zzc);
        return zzayvVar;
    }

    @Nullable
    public final Object zzd() {
        return this.zzc;
    }

    public final List zze() {
        return this.zza;
    }
}
