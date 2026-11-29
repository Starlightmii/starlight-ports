package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzayt {
    private static final zzayt zza = new zzayt(null, null, zzbcf.zza, false);

    @Nullable
    private final zzayx zzb;

    @Nullable
    private final zzavw zzc = null;
    private final zzbcf zzd;
    private final boolean zze;

    private zzayt(@Nullable zzayx zzayxVar, @Nullable zzavw zzavwVar, zzbcf zzbcfVar, boolean z10) {
        this.zzb = zzayxVar;
        y.l(zzbcfVar, ClientDataEntity.COL_STATUS);
        this.zzd = zzbcfVar;
        this.zze = z10;
    }

    public static zzayt zza(zzbcf zzbcfVar) {
        y.f("drop status shouldn't be OK", !zzbcfVar.zzm());
        return new zzayt(null, null, zzbcfVar, true);
    }

    public static zzayt zzb(zzbcf zzbcfVar) {
        y.f("error status shouldn't be OK", !zzbcfVar.zzm());
        return new zzayt(null, null, zzbcfVar, false);
    }

    public static zzayt zzc() {
        return zza;
    }

    public static zzayt zzd(zzayx zzayxVar, @Nullable zzavw zzavwVar) {
        y.l(zzayxVar, "subchannel");
        return new zzayt(zzayxVar, null, zzbcf.zza, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzayt)) {
            return false;
        }
        zzayt zzaytVar = (zzayt) obj;
        return Objects.equals(this.zzb, zzaytVar.zzb) && Objects.equals(this.zzd, zzaytVar.zzd) && this.zze == zzaytVar.zze;
    }

    public final int hashCode() {
        return Objects.hash(this.zzb, this.zzd, null, Boolean.valueOf(this.zze));
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzb, "subchannel");
        dVarE.b(null, "streamTracerFactory");
        dVarE.b(this.zzd, ClientDataEntity.COL_STATUS);
        dVarE.e("drop", this.zze);
        dVarE.b(null, "authority-override");
        return dVarE.toString();
    }

    @Nullable
    public final zzayx zze() {
        return this.zzb;
    }

    public final zzbcf zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return (this.zzb == null && this.zzd.zzm()) ? false : true;
    }

    public final boolean zzh() {
        return this.zze;
    }
}
