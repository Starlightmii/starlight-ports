package com.google.android.gms.internal.amapi;

import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzave {
    private final String zza;

    private zzave(String str) {
        this.zza = str;
    }

    public static zzave zza(String str) {
        return new zzave(str);
    }

    public final String toString() {
        return this.zza;
    }
}
