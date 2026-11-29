package com.google.android.gms.internal.amapi;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public enum zzaje {
    LISTENABLE_FUTURE,
    KOTLIN_SUSPEND;

    public final zzcdy zza() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return zzcdy.API_LAYER_PUBLIC_LISTENABLE_FUTURE;
        }
        if (iOrdinal == 1) {
            return zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND;
        }
        throw new NoWhenBranchMatchedException();
    }
}
