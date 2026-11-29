package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbbx {
    private final String zza;
    private final Collection zzb;

    public static zzbbv zza(String str) {
        return new zzbbv(str, null);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "name");
        dVarE.b(null, "schemaDescriptor");
        dVarE.b(this.zzb, "methods");
        dVarE.f3967b = true;
        return dVarE.toString();
    }

    public final String zzb() {
        return this.zza;
    }

    public final Collection zzc() {
        return this.zzb;
    }

    private zzbbx(zzbbv zzbbvVar) {
        String str = zzbbvVar.zza;
        this.zza = str;
        List<zzazz> list = zzbbvVar.zzb;
        HashSet hashSet = new HashSet(list.size());
        for (zzazz zzazzVar : list) {
            y.l(zzazzVar, Constants.MessagerConstants.METHOD_KEY);
            String strZzi = zzazzVar.zzi();
            y.j(str.equals(strZzi), "service names %s != %s", strZzi, str);
            y.i(hashSet.add(zzazzVar.zzh()), "duplicate name %s", zzazzVar.zzh());
        }
        this.zzb = Collections.unmodifiableList(new ArrayList(zzbbvVar.zzb));
    }

    public zzbbx(String str, Collection collection) {
        zzbbv zzbbvVar = new zzbbv(str, null);
        y.l(collection, "methods");
        zzbbv.zza(zzbbvVar, collection);
        this(zzbbvVar);
    }
}
