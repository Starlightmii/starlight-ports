package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzban {
    private final zzbch zza;
    private final zzavg zzb;

    @Nullable
    private final zzbaj zzc;

    public zzban(zzbch zzbchVar, zzavg zzavgVar, zzbaj zzbajVar) {
        this.zza = zzbchVar;
        y.l(zzavgVar, "attributes");
        this.zzb = zzavgVar;
        this.zzc = zzbajVar;
    }

    public static zzbam zzc() {
        return new zzbam();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzban)) {
            return false;
        }
        zzban zzbanVar = (zzban) obj;
        return Objects.equals(this.zza, zzbanVar.zza) && Objects.equals(this.zzb, zzbanVar.zzb) && Objects.equals(this.zzc, zzbanVar.zzc);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza.toString(), "addressesOrError");
        dVarE.b(this.zzb, "attributes");
        dVarE.b(this.zzc, "serviceConfigOrError");
        return dVarE.toString();
    }

    public final zzavg zza() {
        return this.zzb;
    }

    @Nullable
    public final zzbaj zzb() {
        return this.zzc;
    }

    public final zzbch zzd() {
        return this.zza;
    }
}
