package com.google.android.gms.internal.amapi;

import dc.a;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbli {
    private final ArrayList zza = new ArrayList();

    public final String toString() {
        return this.zza.toString();
    }

    public final zzbli zza(@Nullable Object obj) {
        this.zza.add(String.valueOf(obj));
        return this;
    }

    public final zzbli zzb(String str, @Nullable Object obj) {
        this.zza.add(a.e(str, "=", String.valueOf(obj)));
        return this;
    }
}
