package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import dc.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzbpj extends zzayu {
    private final zzavm zza;
    private final zzazu zzb;
    private final zzazz zzc;
    private final zzays zzd;

    public zzbpj(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzays zzaysVar) {
        y.l(zzazzVar, Constants.MessagerConstants.METHOD_KEY);
        this.zzc = zzazzVar;
        y.l(zzazuVar, "headers");
        this.zzb = zzazuVar;
        y.l(zzavmVar, "callOptions");
        this.zza = zzavmVar;
        y.l(zzaysVar, "pickDetailsConsumer");
        this.zzd = zzaysVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbpj.class == obj.getClass()) {
            zzbpj zzbpjVar = (zzbpj) obj;
            if (Objects.equals(this.zza, zzbpjVar.zza) && Objects.equals(this.zzb, zzbpjVar.zzb) && Objects.equals(this.zzc, zzbpjVar.zzc) && Objects.equals(this.zzd, zzbpjVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        zzavm zzavmVar = this.zza;
        zzazu zzazuVar = this.zzb;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzazuVar);
        return e.p(a.l("[method=", strValueOf, " headers=", strValueOf2, " callOptions="), String.valueOf(zzavmVar), "]");
    }

    @Override // com.google.android.gms.internal.amapi.zzayu
    public final zzavm zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzayu
    public final zzazu zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzayu
    public final zzazz zzc() {
        return this.zzc;
    }
}
