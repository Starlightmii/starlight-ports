package com.oplus.systemui.plugins.r8;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0029a4 {
    public static final W3 r = new W3("translationX", 1);
    public static final W3 s = new W3("translationY", 2);
    public static final W3 t = new W3("scaleX", 3);
    public static final W3 u = new W3("scaleY", 4);
    public static final W3 v = new W3("rotation", 5);
    public static final W3 w = new W3("rotationX", 6);
    public static final W3 x = new W3("rotationY", 7);
    public static final W3 y = new W3("alpha", 0);
    public final K3 a;
    public final ArrayList b;
    public float c;
    public float d;
    public boolean e;
    public final Object f;
    public final Na g;
    public final boolean h;
    public boolean i;
    public final float j;
    public final float k;
    public long l;
    public float m;
    public final ArrayList n;
    public final ArrayList o;
    public long p;
    public boolean q;

    public AbstractC0029a4(Pa pa) {
        this.a = new K3();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = Float.MAX_VALUE;
        this.e = false;
        this.h = false;
        this.i = false;
        this.j = Float.MAX_VALUE;
        this.k = -3.4028235E38f;
        this.l = 0L;
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = 0L;
        this.q = false;
        this.f = null;
        this.g = new X3(pa);
        this.m = 1.0f;
    }

    public static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void a(Y3 y3) {
        ArrayList arrayList = this.n;
        if (arrayList.contains(y3)) {
            return;
        }
        arrayList.add(y3);
    }

    public final void b(Z3 z3) {
        if (this.i) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = this.o;
        if (arrayList.contains(z3)) {
            return;
        }
        arrayList.add(z3);
    }

    public final void c() {
        if (!this.h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.i) {
            d(true);
        }
    }

    public final void d(boolean z) {
        int i = 0;
        this.i = false;
        ThreadLocal threadLocal = J3.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new J3());
        }
        J3 j3 = (J3) threadLocal.get();
        j3.a.remove(this);
        ArrayList arrayList = j3.b;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
            j3.e = true;
        }
        int iHashCode = hashCode();
        this.a.getClass();
        if (K3.a) {
            try {
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
        }
        this.l = 0L;
        this.e = false;
        e();
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i >= arrayList2.size()) {
                g(arrayList2);
                return;
            } else {
                if (arrayList2.get(i) != null) {
                    ((Y3) arrayList2.get(i)).a(this, z, this.d, this.c);
                }
                i++;
            }
        }
    }

    public final void e() {
        if (this.q) {
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                g(arrayList);
                this.q = true;
                return;
            } else {
                if (arrayList.get(i) != null) {
                    arrayList.get(i).getClass();
                    throw new ClassCastException();
                }
                i++;
            }
        }
    }

    public final void f(Y3 y3) {
        ArrayList arrayList = this.n;
        int iIndexOf = arrayList.indexOf(y3);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public final void h(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.m = f;
    }

    public final void i(float f) {
        this.g.setValue(this.f, f);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.o;
            if (i >= arrayList.size()) {
                g(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((Z3) arrayList.get(i)).a(this.d);
                }
                i++;
            }
        }
    }

    public final void j(float f) {
        this.d = f;
        this.e = true;
    }

    public AbstractC0029a4(Object obj, Na na) {
        this.a = new K3();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = Float.MAX_VALUE;
        this.e = false;
        this.h = false;
        this.i = false;
        this.j = Float.MAX_VALUE;
        this.k = -3.4028235E38f;
        this.l = 0L;
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = 0L;
        this.q = false;
        this.f = obj;
        this.g = na;
        if (na != v && na != w && na != x) {
            if (na == y) {
                this.m = 0.00390625f;
                return;
            } else if (na != t && na != u) {
                this.m = 1.0f;
                return;
            } else {
                this.m = 0.00390625f;
                return;
            }
        }
        this.m = 0.1f;
    }
}
