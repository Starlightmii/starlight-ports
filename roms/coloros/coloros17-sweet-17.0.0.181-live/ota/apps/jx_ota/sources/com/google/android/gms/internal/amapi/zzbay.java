package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class zzbay implements zzbaa {
    protected final int zza;
    protected final String zzb;
    protected final List zzc;
    protected final List zzd;

    public zzbay(int i9, String str, String str2, String str3, List list, List list2, boolean z10) {
        this.zza = i9;
        this.zzb = str;
        this.zzc = ImmutableList.copyOf((Collection) list);
        this.zzd = ImmutableList.copyOf((Collection) list2);
    }

    public final String toString() {
        return e.p(e.u(getClass().getName(), "("), this.zzb, ")");
    }

    public final int zza() {
        return this.zza;
    }
}
