package com.google.android.gms.internal.amapi;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzamt extends zzalq {
    private final String zza;

    public zzamt(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public void zzb(RuntimeException runtimeException, zzalo zzaloVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}
