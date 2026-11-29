package defpackage;

import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class m6 implements kf, Cloneable {
    public static final m6 c;
    public List a;
    public List b;

    static {
        m6 m6Var = new m6();
        List list = Collections.EMPTY_LIST;
        m6Var.a = list;
        m6Var.b = list;
        c = m6Var;
    }

    public static boolean c(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    @Override // defpackage.kf
    public final jf a(bc bcVar, pf pfVar) {
        boolean z;
        boolean zC = c(pfVar.a);
        boolean z2 = false;
        if (zC) {
            z = true;
        } else {
            b(true);
            z = false;
        }
        if (zC) {
            z2 = true;
        } else {
            b(false);
        }
        if (!z && !z2) {
            return null;
        }
        l6 l6Var = new l6();
        l6Var.f = this;
        l6Var.b = z2;
        l6Var.c = z;
        l6Var.d = bcVar;
        l6Var.e = pfVar;
        VarHandle.storeStoreFence();
        return l6Var;
    }

    public final void b(boolean z) {
        Iterator it = (z ? this.a : this.b).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final Object clone() {
        try {
            return (m6) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
