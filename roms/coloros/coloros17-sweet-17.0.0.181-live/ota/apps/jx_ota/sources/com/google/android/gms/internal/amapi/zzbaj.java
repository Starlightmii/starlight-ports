package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbaj {
    private final zzbcf zza;
    private final Object zzb;

    private zzbaj(zzbcf zzbcfVar) {
        this.zzb = null;
        y.l(zzbcfVar, ClientDataEntity.COL_STATUS);
        this.zza = zzbcfVar;
        y.i(!zzbcfVar.zzm(), "cannot use OK status: %s", zzbcfVar);
    }

    public static zzbaj zza(Object obj) {
        return new zzbaj(obj);
    }

    public static zzbaj zzb(zzbcf zzbcfVar) {
        return new zzbaj(zzbcfVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbaj.class == obj.getClass()) {
            zzbaj zzbajVar = (zzbaj) obj;
            if (Objects.equals(this.zza, zzbajVar.zza) && Objects.equals(this.zzb, zzbajVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        Object obj = this.zzb;
        if (obj != null) {
            d dVarE = y.E(this);
            dVarE.b(obj, Constants.MessagerConstants.CONFIG_KEY);
            return dVarE.toString();
        }
        d dVarE2 = y.E(this);
        dVarE2.b(this.zza, "error");
        return dVarE2.toString();
    }

    @Nullable
    public final zzbcf zzc() {
        return this.zza;
    }

    @Nullable
    public final Object zzd() {
        return this.zzb;
    }

    private zzbaj(Object obj) {
        y.l(obj, Constants.MessagerConstants.CONFIG_KEY);
        this.zzb = obj;
        this.zza = null;
    }
}
