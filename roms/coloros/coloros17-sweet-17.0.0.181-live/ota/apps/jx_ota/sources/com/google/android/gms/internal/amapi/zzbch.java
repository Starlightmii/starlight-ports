package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbch {

    @Nullable
    private final zzbcf zza;
    private final Object zzb;

    private zzbch(zzbcf zzbcfVar, Object obj) {
        this.zza = zzbcfVar;
        this.zzb = obj;
    }

    public static zzbch zzb(zzbcf zzbcfVar) {
        y.l(zzbcfVar, ClientDataEntity.COL_STATUS);
        zzbch zzbchVar = new zzbch(zzbcfVar, null);
        y.i(!zzbcfVar.zzm(), "cannot use OK status: %s", zzbcfVar);
        return zzbchVar;
    }

    public static zzbch zzc(Object obj) {
        return new zzbch(null, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbch)) {
            return false;
        }
        zzbch zzbchVar = (zzbch) obj;
        if (zze() == zzbchVar.zze()) {
            return zze() ? Objects.equals(this.zzb, zzbchVar.zzb) : Objects.equals(this.zza, zzbchVar.zza);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        zzbcf zzbcfVar = this.zza;
        d dVarE = y.E(this);
        if (zzbcfVar == null) {
            dVarE.b(this.zzb, "value");
        } else {
            dVarE.b(zzbcfVar, "error");
        }
        return dVarE.toString();
    }

    public final zzbcf zza() {
        zzbcf zzbcfVar = this.zza;
        return zzbcfVar == null ? zzbcf.zza : zzbcfVar;
    }

    public final Object zzd() {
        if (this.zza == null) {
            return this.zzb;
        }
        throw new IllegalStateException("No value present.");
    }

    public final boolean zze() {
        return this.zza == null;
    }
}
