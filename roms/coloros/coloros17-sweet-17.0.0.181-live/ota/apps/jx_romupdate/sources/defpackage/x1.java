package defpackage;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {
    public static final r3 a;
    public static final Object b;

    static {
        r3 r3Var = new r3();
        r3Var.a = r3.e;
        r3Var.b = r3.f;
        r3Var.c = 0;
        a = r3Var;
        b = new Object();
    }

    public static void e(h2 h2Var) {
        synchronized (b) {
            try {
                Iterator it = a.iterator();
                while (true) {
                    t9 t9Var = (t9) it;
                    if (t9Var.hasNext()) {
                        x1 x1Var = (x1) ((WeakReference) t9Var.next()).get();
                        if (x1Var == h2Var || x1Var == null) {
                            t9Var.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void d();

    public abstract boolean f(int i);

    public abstract void g(int i);

    public abstract void h(CharSequence charSequence);
}
