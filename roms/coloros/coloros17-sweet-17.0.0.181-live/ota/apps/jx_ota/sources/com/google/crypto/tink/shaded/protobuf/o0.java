package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends q0 {
    public static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(Object obj, int i9, long j2) {
        List list;
        List listC;
        List list2 = (List) x1.d.l(obj, j2);
        if (list2.isEmpty()) {
            if (list2 instanceof n0) {
                listC = new m0(i9);
            } else {
                listC = ((list2 instanceof d1) && (list2 instanceof k0)) ? ((k0) list2).c(i9) : new ArrayList(i9);
            }
            x1.u(obj, j2, listC);
            return listC;
        }
        if (c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i9);
            arrayList.addAll(list2);
            x1.u(obj, j2, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof s1)) {
                if (!(list2 instanceof d1) || !(list2 instanceof k0)) {
                    return list2;
                }
                k0 k0Var = (k0) list2;
                if (((b) k0Var).f6808a) {
                    return list2;
                }
                k0 k0VarC = k0Var.c(list2.size() + i9);
                x1.u(obj, j2, k0VarC);
                return k0VarC;
            }
            m0 m0Var = new m0(list2.size() + i9);
            m0Var.addAll((s1) list2);
            x1.u(obj, j2, m0Var);
            list = m0Var;
        }
        return list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final void a(Object obj, long j2) {
        Object objUnmodifiableList;
        List list = (List) x1.d.l(obj, j2);
        if (list instanceof n0) {
            objUnmodifiableList = ((n0) list).e();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof d1) && (list instanceof k0)) {
                b bVar = (b) ((k0) list);
                if (bVar.f6808a) {
                    bVar.f6808a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        x1.u(obj, j2, objUnmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final void b(f0 f0Var, f0 f0Var2, long j2) {
        List list = (List) x1.d.l(f0Var2, j2);
        List listD = d(f0Var, list.size(), j2);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        x1.u(f0Var, j2, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final List c(Object obj, long j2) {
        return d(obj, 10, j2);
    }
}
