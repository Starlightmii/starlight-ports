package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxu {
    private Object zza;

    private zzaxu() {
        throw null;
    }

    public final zzaxu zza(Object obj) {
        y.l(obj, Constants.MessagerConstants.CONFIG_KEY);
        this.zza = obj;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzaxv zzb() {
        y.p("config is not set", this.zza != null);
        return new zzaxv(zzbcf.zza, this.zza, null, 0 == true ? 1 : 0);
    }

    public /* synthetic */ zzaxu(zzaxw zzaxwVar) {
    }
}
