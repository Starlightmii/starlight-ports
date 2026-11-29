package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
final class zzf {
    private final PackageManager zza;

    public zzf(Context context) {
        this.zza = context.getPackageManager();
    }

    public final int zza() {
        try {
            return this.zza.getPackageInfo("com.android.vending", 0).versionCode;
        } catch (PackageManager.NameNotFoundException e3) {
            throw new IllegalArgumentException("Play Store not installed", e3);
        }
    }

    public final long zzb() {
        try {
            return this.zza.getPackageInfo("com.android.vending", 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e3) {
            throw new IllegalArgumentException("Play Store not installed", e3);
        }
    }
}
