package defpackage;

import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class kb extends jf {
    public static final s3 b;
    public bc a;

    static {
        s3 s3Var = new s3(2);
        VarHandle.storeStoreFence();
        b = s3Var;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        Object arrayList;
        Serializable arrayList2;
        int iS = v8Var.S();
        int iM = a9.m(iS);
        if (iM == 0) {
            v8Var.x();
            arrayList = new ArrayList();
        } else if (iM != 2) {
            arrayList = null;
        } else {
            v8Var.y();
            arrayList = new f9(true);
        }
        if (arrayList == null) {
            return d(v8Var, iS);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (v8Var.F()) {
                String strM = arrayList instanceof Map ? v8Var.M() : null;
                int iS2 = v8Var.S();
                int iM2 = a9.m(iS2);
                if (iM2 == 0) {
                    v8Var.x();
                    arrayList2 = new ArrayList();
                } else if (iM2 != 2) {
                    arrayList2 = null;
                } else {
                    v8Var.y();
                    arrayList2 = new f9(true);
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = d(v8Var, iS2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strM, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    v8Var.B();
                } else {
                    v8Var.C();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        if (obj == null) {
            w8Var.F();
            return;
        }
        jf jfVarE = this.a.e(new pf(obj.getClass()));
        if (!(jfVarE instanceof kb)) {
            jfVarE.c(w8Var, obj);
        } else {
            w8Var.z();
            w8Var.C();
        }
    }

    public final Serializable d(v8 v8Var, int i) {
        int iM = a9.m(i);
        if (iM == 5) {
            return v8Var.Q();
        }
        if (iM == 6) {
            return Double.valueOf(v8Var.J());
        }
        if (iM == 7) {
            return Boolean.valueOf(v8Var.I());
        }
        if (iM == 8) {
            v8Var.O();
            return null;
        }
        k3.k("Unexpected token: ".concat(a9.n(i)));
        return null;
    }
}
