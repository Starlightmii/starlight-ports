package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class v5 {
    public static final Object b = new Object();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static v5 d;
    public u1 a;

    public static v5 a() {
        synchronized (b) {
            try {
                if (d == null) {
                    d = new v5();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public static void b(sd sdVar) {
        u1 u1Var = a().a;
        u1Var.getClass();
        if (sdVar.f) {
            return;
        }
        sdVar.d.removeCallbacks(sdVar.e);
        sdVar.a();
        ub ubVar = (ub) u1Var.b;
        synchronized (ubVar.c) {
            int i = 0;
            while (true) {
                int i2 = ubVar.b;
                Object[] objArr = ubVar.a;
                if (i < i2) {
                    if (objArr[i] == sdVar) {
                        throw new IllegalStateException("Already in the pool!");
                    }
                    i++;
                } else if (i2 < objArr.length) {
                    objArr[i2] = sdVar;
                    ubVar.b = i2 + 1;
                }
            }
        }
    }
}
