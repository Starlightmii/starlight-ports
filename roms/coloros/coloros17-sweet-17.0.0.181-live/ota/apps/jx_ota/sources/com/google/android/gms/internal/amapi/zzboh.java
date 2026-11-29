package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzboh {

    @Nullable
    private final zzboe zza;
    private final Map zzb;
    private final Map zzc;

    @Nullable
    private final zzbra zzd;

    @Nullable
    private final Object zze;

    @Nullable
    private final Map zzf;

    public zzboh(@Nullable zzboe zzboeVar, Map map, Map map2, @Nullable zzbra zzbraVar, @Nullable Object obj, @Nullable Map map3) {
        this.zza = zzboeVar;
        this.zzb = Collections.unmodifiableMap(new HashMap(map));
        this.zzc = Collections.unmodifiableMap(new HashMap(map2));
        this.zzd = zzbraVar;
        this.zze = obj;
        this.zzf = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzboh.class == obj.getClass()) {
            zzboh zzbohVar = (zzboh) obj;
            if (Objects.equals(this.zza, zzbohVar.zza) && Objects.equals(this.zzb, zzbohVar.zzb) && Objects.equals(this.zzc, zzbohVar.zzc) && Objects.equals(this.zzd, zzbohVar.zzd) && Objects.equals(this.zze, zzbohVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "defaultMethodConfig");
        dVarE.b(this.zzb, "serviceMethodMap");
        dVarE.b(this.zzc, "serviceMap");
        dVarE.b(this.zzd, "retryThrottling");
        dVarE.b(this.zze, "loadBalancingConfig");
        return dVarE.toString();
    }

    @Nullable
    public final zzaxx zza() {
        if (this.zzc.isEmpty() && this.zzb.isEmpty() && this.zza == null) {
            return null;
        }
        return new zzbof(this, null);
    }

    @Nullable
    public final zzboe zzb(zzazz zzazzVar) {
        zzboe zzboeVar = (zzboe) this.zzb.get(zzazzVar.zzh());
        if (zzboeVar == null) {
            zzboeVar = (zzboe) this.zzc.get(zzazzVar.zzi());
        }
        return zzboeVar == null ? this.zza : zzboeVar;
    }

    @Nullable
    public final zzbra zzc() {
        return this.zzd;
    }

    @Nullable
    public final Object zzd() {
        return this.zze;
    }

    @Nullable
    public final Map zze() {
        return this.zzf;
    }
}
