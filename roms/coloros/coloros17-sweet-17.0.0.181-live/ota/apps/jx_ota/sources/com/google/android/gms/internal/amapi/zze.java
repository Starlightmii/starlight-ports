package com.google.android.gms.internal.amapi;

import android.app.admin.DevicePolicyManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class zze {
    private final Context zza;
    private final DevicePolicyManager zzb;

    public zze(Context context) {
        this.zza = context;
        this.zzb = (DevicePolicyManager) context.getSystemService("device_policy");
    }

    public final boolean zza() {
        return this.zzb.isDeviceOwnerApp(this.zza.getPackageName());
    }
}
