package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbbv {
    private final String zza;
    private final List zzb = new ArrayList();

    public /* synthetic */ zzbbv(String str, zzbbw zzbbwVar) {
        y.l(str, "name");
        this.zza = str;
    }

    public static /* bridge */ /* synthetic */ zzbbv zza(zzbbv zzbbvVar, Collection collection) {
        zzbbvVar.zzb.addAll(collection);
        return zzbbvVar;
    }

    public final zzbbv zzb(zzazz zzazzVar) {
        y.l(zzazzVar, Constants.MessagerConstants.METHOD_KEY);
        this.zzb.add(zzazzVar);
        return this;
    }

    public final zzbbx zzc() {
        return new zzbbx(this);
    }
}
