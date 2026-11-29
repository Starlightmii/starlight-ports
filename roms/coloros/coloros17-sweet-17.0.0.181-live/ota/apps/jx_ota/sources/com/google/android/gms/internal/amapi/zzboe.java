package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzboe {
    static final zzavk zza = zzavk.zza("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
    final Long zzb;
    final Boolean zzc;
    final Integer zzd;
    final Integer zze;
    final zzbrc zzf;
    final zzblg zzg;

    public zzboe(Map map, boolean z10, int i9, int i10) {
        zzbrc zzbrcVar;
        zzblg zzblgVar;
        this.zzb = zzbmj.zzd(map, "timeout");
        this.zzc = zzbmj.zza(map, "waitForReady");
        Integer numZzc = zzbmj.zzc(map, "maxResponseMessageBytes");
        this.zzd = numZzc;
        if (numZzc != null) {
            y.i(numZzc.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numZzc);
        }
        Integer numZzc2 = zzbmj.zzc(map, "maxRequestMessageBytes");
        this.zze = numZzc2;
        if (numZzc2 != null) {
            y.i(numZzc2.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numZzc2);
        }
        Map mapZzj = z10 ? zzbmj.zzj(map, "retryPolicy") : null;
        if (mapZzj == null) {
            zzbrcVar = null;
        } else {
            Integer numZzc3 = zzbmj.zzc(mapZzj, "maxAttempts");
            y.l(numZzc3, "maxAttempts cannot be empty");
            int iIntValue = numZzc3.intValue();
            y.e("maxAttempts must be greater than 1: %s", iIntValue, iIntValue >= 2);
            int iMin = Math.min(iIntValue, 5);
            Long lZzd = zzbmj.zzd(mapZzj, "initialBackoff");
            y.l(lZzd, "initialBackoff cannot be empty");
            long jLongValue = lZzd.longValue();
            y.h(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            Long lZzd2 = zzbmj.zzd(mapZzj, "maxBackoff");
            y.l(lZzd2, "maxBackoff cannot be empty");
            long jLongValue2 = lZzd2.longValue();
            y.h(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double dZzb = zzbmj.zzb(mapZzj, "backoffMultiplier");
            y.l(dZzb, "backoffMultiplier cannot be empty");
            double dDoubleValue = dZzb.doubleValue();
            y.i(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", dZzb);
            Long lZzd3 = zzbmj.zzd(mapZzj, "perAttemptRecvTimeout");
            y.i(lZzd3 == null || lZzd3.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lZzd3);
            Set setZzb = zzbst.zzb(mapZzj);
            y.f("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", (lZzd3 == null && setZzb.isEmpty()) ? false : true);
            zzbrcVar = new zzbrc(iMin, jLongValue, jLongValue2, dDoubleValue, lZzd3, setZzb);
        }
        this.zzf = zzbrcVar;
        Map mapZzj2 = z10 ? zzbmj.zzj(map, "hedgingPolicy") : null;
        if (mapZzj2 == null) {
            zzblgVar = null;
        } else {
            Integer numZzc4 = zzbmj.zzc(mapZzj2, "maxAttempts");
            y.l(numZzc4, "maxAttempts cannot be empty");
            int iIntValue2 = numZzc4.intValue();
            y.e("maxAttempts must be greater than 1: %s", iIntValue2, iIntValue2 >= 2);
            int iMin2 = Math.min(iIntValue2, 5);
            Long lZzd4 = zzbmj.zzd(mapZzj2, "hedgingDelay");
            y.l(lZzd4, "hedgingDelay cannot be empty");
            long jLongValue3 = lZzd4.longValue();
            y.h(jLongValue3 >= 0, "hedgingDelay must not be negative: %s", jLongValue3);
            zzblgVar = new zzblg(iMin2, jLongValue3, zzbst.zza(mapZzj2));
        }
        this.zzg = zzblgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzboe)) {
            return false;
        }
        zzboe zzboeVar = (zzboe) obj;
        return Objects.equals(this.zzb, zzboeVar.zzb) && Objects.equals(this.zzc, zzboeVar.zzc) && Objects.equals(this.zzd, zzboeVar.zzd) && Objects.equals(this.zze, zzboeVar.zze) && Objects.equals(this.zzf, zzboeVar.zzf) && Objects.equals(this.zzg, zzboeVar.zzg);
    }

    public final int hashCode() {
        return Objects.hash(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzb, "timeoutNanos");
        dVarE.b(this.zzc, "waitForReady");
        dVarE.b(this.zzd, "maxInboundMessageSize");
        dVarE.b(this.zze, "maxOutboundMessageSize");
        dVarE.b(this.zzf, "retryPolicy");
        dVarE.b(this.zzg, "hedgingPolicy");
        return dVarE.toString();
    }
}
