package com.oplus.systemui.plugins.r8;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0313ka implements Ao, Cloneable {
    public static final C0313ka d;
    public List b;
    public List c;

    static {
        C0313ka c0313ka = new C0313ka();
        List list = Collections.EMPTY_LIST;
        c0313ka.b = list;
        c0313ka.c = list;
        d = c0313ka;
    }

    public static boolean c(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        boolean z;
        boolean z2;
        boolean zC = c(go.a);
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
            z2 = false;
        }
        if (z || z2) {
            return new C0285ja(this, z2, z, tb, go);
        }
        return null;
    }

    public final void b(boolean z) {
        Iterator it = (z ? this.b : this.c).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final Object clone() {
        try {
            return (C0313ka) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
