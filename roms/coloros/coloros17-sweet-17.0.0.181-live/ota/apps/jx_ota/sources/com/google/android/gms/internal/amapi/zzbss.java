package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbss {
    final zzazd zza;

    @Nullable
    final Object zzb;

    public zzbss(zzazd zzazdVar, @Nullable Object obj) {
        y.l(zzazdVar, "provider");
        this.zza = zzazdVar;
        this.zzb = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbss.class == obj.getClass()) {
            zzbss zzbssVar = (zzbss) obj;
            if (Objects.equals(this.zza, zzbssVar.zza) && Objects.equals(this.zzb, zzbssVar.zzb)) {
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
        dVarE.b(this.zza, "provider");
        dVarE.b(this.zzb, Constants.MessagerConstants.CONFIG_KEY);
        return dVarE.toString();
    }
}
