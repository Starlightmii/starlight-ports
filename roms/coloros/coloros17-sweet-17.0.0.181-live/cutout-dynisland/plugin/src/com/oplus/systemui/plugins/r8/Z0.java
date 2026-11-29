package com.oplus.systemui.plugins.r8;

import java.lang.ref.WeakReference;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Z0 {
    public static final int b;
    public static final B2 c;
    public static final Object d;

    static {
        new ArrayDeque();
        b = -100;
        c = new B2(0);
        d = new Object();
    }

    public static void b(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1) {
        synchronized (d) {
            try {
                B2 b2 = c;
                b2.getClass();
                C0556t2 c0556t2 = new C0556t2(b2);
                while (c0556t2.hasNext()) {
                    Z0 z0 = (Z0) ((WeakReference) c0556t2.next()).get();
                    if (z0 == layoutInflaterFactory2C0332l1 || z0 == null) {
                        c0556t2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
