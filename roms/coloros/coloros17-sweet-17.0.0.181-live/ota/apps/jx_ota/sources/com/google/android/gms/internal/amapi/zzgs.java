package com.google.android.gms.internal.amapi;

import e5.b;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class zzgs implements b {
    private final File zza;

    public zzgs(zzgv zzgvVar) {
        this.zza = new File(zzgvVar.zzb.getCacheDir(), "com.google.android.managementapi/customapp/apks");
    }

    @Override // e5.b
    public final File getCustomApksStorageDirectory() {
        return this.zza;
    }
}
