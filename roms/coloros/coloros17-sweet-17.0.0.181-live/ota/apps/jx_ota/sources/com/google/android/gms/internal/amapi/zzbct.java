package com.google.android.gms.internal.amapi;

import android.content.Intent;
import android.os.UserHandle;
import com.google.common.base.y;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbct {
    Intent zza;
    UserHandle zzb;

    public final zzbct zza(Intent intent) {
        this.zza = intent.cloneFilter();
        return this;
    }

    public final zzbct zzb(@Nullable UserHandle userHandle) {
        this.zzb = userHandle;
        return this;
    }

    public final zzbcv zzc() {
        y.p("Required property 'bindIntent' unset", this.zza != null);
        return new zzbcv(this.zza, this.zzb);
    }
}
