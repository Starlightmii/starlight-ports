package com.google.android.gms.internal.amapi;

import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzbah {
    private final String zza;

    private zzbah(String str) {
        this.zza = str;
    }

    public static zzbah zza(String str) {
        return new zzbah(str);
    }

    public final String toString() {
        return this.zza;
    }
}
