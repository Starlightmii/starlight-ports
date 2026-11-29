package b2;

import java.security.AccessController;
import java.security.ProtectionDomain;
import java.util.HashMap;
import s1.g0;
import s1.h0;
import s1.i0;
import s1.j0;
import s1.l0;
import s1.n0;
import w1.r;
import x1.a0;
import x1.b0;
import x1.e0;
import x1.f0;
import x1.k0;
import x1.m0;
import x1.o0;
import x1.p0;
import x1.x;
import x1.y;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ClassLoader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f2439b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProtectionDomain f2438a = (ProtectionDomain) AccessController.doPrivileged(new a(0));

    static {
        Class[] clsArr = {s1.a.class, s1.e.class, s1.b.class, g0.class, s1.c.class, s1.d.class, h0.class, i0.class, j0.class, l0.class, n0.class, d.class, q.class, g.class, h.class, k.class, i.class, f0.class, y.class, m0.class, x1.j0.class, x.class, x1.n0.class, x1.l0.class, b0.class, a0.class, x1.p.class, x1.d.class, x1.j.class, e0.class, x1.g0.class, x1.h0.class, p0.class, o0.class, x1.o.class, x1.i0.class, k0.class, w1.m.class, v1.l.class, v1.b.class, v1.d.class, v1.e.class, v1.i.class, v1.h.class, v1.m.class, v1.c.class, v1.g.class, v1.f.class, w1.d.class, r.class, w1.j.class, w1.i.class, w1.k.class, x1.i.class, w1.l.class, w1.f.class};
        for (int i7 = 0; i7 < 56; i7++) {
            Class cls = clsArr[i7];
            f2439b.put(cls.getName(), cls);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(s1.a.class.getName());
            } catch (ClassNotFoundException unused) {
                contextClassLoader = s1.a.class.getClassLoader();
            }
        } else {
            contextClassLoader = s1.a.class.getClassLoader();
        }
        super(contextClassLoader);
    }

    public final Class a(String str, int i7, byte[] bArr) {
        return defineClass(str, bArr, 0, i7, f2438a);
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z10) {
        Class cls = (Class) f2439b.get(str);
        return cls != null ? cls : super.loadClass(str, z10);
    }
}
