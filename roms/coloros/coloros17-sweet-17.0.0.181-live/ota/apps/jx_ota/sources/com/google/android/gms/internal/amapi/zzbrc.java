package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
final class zzbrc {
    final int zza;
    final long zzb;
    final long zzc;
    final double zzd;

    @Nullable
    final Long zze;
    final Set zzf;

    public zzbrc(int i9, long j2, long j3, double d, @Nullable Long l4, @Nonnull Set set) {
        this.zza = i9;
        this.zzb = j2;
        this.zzc = j3;
        this.zzd = d;
        this.zze = l4;
        this.zzf = ImmutableSet.copyOf((Collection) set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbrc)) {
            return false;
        }
        zzbrc zzbrcVar = (zzbrc) obj;
        return this.zza == zzbrcVar.zza && this.zzb == zzbrcVar.zzb && this.zzc == zzbrcVar.zzc && Double.compare(this.zzd, zzbrcVar.zzd) == 0 && Objects.equals(this.zze, zzbrcVar.zze) && Objects.equals(this.zzf, zzbrcVar.zzf);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zza), Long.valueOf(this.zzb), Long.valueOf(this.zzc), Double.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.a(this.zza, "maxAttempts");
        dVarE.d("initialBackoffNanos", this.zzb);
        dVarE.d("maxBackoffNanos", this.zzc);
        dVarE.c("backoffMultiplier", this.zzd);
        dVarE.b(this.zze, "perAttemptRecvTimeoutNanos");
        dVarE.b(this.zzf, "retryableStatusCodes");
        return dVarE.toString();
    }
}
