package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.common.model.Role$RoleType;
import g5.a;
import g5.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.p;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzxn {
    public static final boolean zza(List roles) {
        j.g(roles, "roles");
        List list = roles;
        ArrayList arrayList = new ArrayList(p.u0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((g) ((a) it.next())).f9151a);
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (zzxz.zzc.contains((Role$RoleType) it2.next())) {
                return true;
            }
        }
        return false;
    }
}
