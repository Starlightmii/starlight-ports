package com.oplus.systemui.plugins.r8;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0086c5 extends AbstractC0029a4 {
    public float A;
    public boolean B;
    public C0253i5 z;

    public C0086c5(Pa pa) {
        super(pa);
        this.z = null;
        this.A = Float.MAX_VALUE;
        this.B = false;
    }

    public final void k(float f) {
        if (this.i) {
            this.A = f;
            return;
        }
        if (this.z == null) {
            this.z = new C0253i5(f);
        }
        this.z.i = f;
        p();
    }

    public final boolean l() {
        return this.z.b > 0.0d;
    }

    public final void m() {
        c();
        this.A = Float.MAX_VALUE;
        this.c = 0.0f;
        this.B = false;
    }

    public final void n() {
        if (!l()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        c();
        float f = this.A;
        if (f != Float.MAX_VALUE) {
            this.z.i = f;
            this.A = Float.MAX_VALUE;
        }
        this.d = (float) this.z.i;
        this.c = 0.0f;
        this.B = false;
    }

    public final void o() {
        if (!l()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!this.h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.i) {
            this.B = true;
        }
    }

    public final void p() {
        C0253i5 c0253i5 = this.z;
        if (c0253i5 == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) c0253i5.i;
        float f = this.j;
        if (d > f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        float f2 = this.k;
        if (d < f2) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.m * 0.75f);
        c0253i5.d = dAbs;
        c0253i5.e = dAbs * 62.5d;
        if (!this.h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.i;
        if (z || z) {
            return;
        }
        this.i = true;
        if (!this.e) {
            this.d = this.g.getValue(this.f);
        }
        float f3 = this.d;
        if (f3 > f || f3 < f2) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = J3.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new J3());
        }
        J3 j3 = (J3) threadLocal.get();
        ArrayList arrayList = j3.b;
        if (arrayList.size() == 0) {
            if (j3.d == null) {
                j3.d = new C0222h2(j3.c);
            }
            C0222h2 c0222h2 = j3.d;
            ((Choreographer) c0222h2.c).postFrameCallback((A0) c0222h2.a);
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        int iHashCode = hashCode();
        this.a.getClass();
        boolean z2 = K3.a;
        if (z2) {
            try {
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
            if (z2) {
                try {
                    long j = Trace.TRACE_TAG_VIEW;
                    Trace.traceBegin(j, "AnimatorStart " + Debug.getCallers(10));
                    Trace.traceEnd(j);
                } catch (Error | Exception unused2) {
                }
            }
        }
        this.p = 0L;
        this.q = false;
    }

    public C0086c5(Object obj, Na na) {
        super(obj, na);
        this.z = null;
        this.A = Float.MAX_VALUE;
        this.B = false;
    }
}
