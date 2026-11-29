package com.google.android.gms.internal.amapi;

import android.os.IBinder;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdg {

    @Nullable
    private volatile IBinder zza;

    @Nullable
    public final IBinder zza() {
        return this.zza;
    }

    public final void zzb(IBinder iBinder) {
        this.zza = iBinder;
    }
}
