package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzaxq {
    public final String zza;
    public final zzaxp zzb;
    public final long zzc;

    @Nullable
    public final zzayl zzd;

    @Nullable
    public final zzayl zze;

    public /* synthetic */ zzaxq(String str, zzaxp zzaxpVar, long j2, zzayl zzaylVar, zzayl zzaylVar2, zzaxs zzaxsVar) {
        this.zza = str;
        y.l(zzaxpVar, "severity");
        this.zzb = zzaxpVar;
        this.zzc = j2;
        this.zzd = null;
        this.zze = zzaylVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzaxq) {
            zzaxq zzaxqVar = (zzaxq) obj;
            if (Objects.equals(this.zza, zzaxqVar.zza) && Objects.equals(this.zzb, zzaxqVar.zzb) && this.zzc == zzaxqVar.zzc && Objects.equals(this.zze, zzaxqVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, Long.valueOf(this.zzc), null, this.zze);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, Message.DESCRIPTION);
        dVarE.b(this.zzb, "severity");
        dVarE.d("timestampNanos", this.zzc);
        dVarE.b(null, "channelRef");
        dVarE.b(this.zze, "subchannelRef");
        return dVarE.toString();
    }
}
