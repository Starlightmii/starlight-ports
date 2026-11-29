package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzavk {
    private final String zza;
    private final Object zzb;

    private zzavk(String str, Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    public static zzavk zza(String str) {
        y.l(str, "debugString");
        return new zzavk(str, null);
    }

    public static zzavk zzb(String str, Object obj) {
        y.l(str, "debugString");
        return new zzavk(str, obj);
    }

    public final String toString() {
        return this.zza;
    }
}
