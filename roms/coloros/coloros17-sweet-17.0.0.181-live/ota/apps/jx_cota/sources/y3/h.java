package y3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import android.view.View;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g {
    public boolean A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i f10778y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f10779z;

    public h(q0.h hVar) {
        super(hVar);
        this.f10778y = null;
        this.f10779z = Float.MAX_VALUE;
        this.A = false;
    }

    public final void k(float f2) {
        if (this.f10770h) {
            this.f10779z = f2;
            return;
        }
        if (this.f10778y == null) {
            this.f10778y = new i(f2);
        }
        this.f10778y.f10787i = f2;
        p();
    }

    public final boolean l() {
        return this.f10778y.f10781b > 0.0d;
    }

    public final void m() {
        c();
        this.f10779z = Float.MAX_VALUE;
        this.f10766c = 0.0f;
        this.A = false;
    }

    public final void n() {
        if (!l()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        c();
        float f2 = this.f10779z;
        if (f2 != Float.MAX_VALUE) {
            this.f10778y.f10787i = f2;
            this.f10779z = Float.MAX_VALUE;
        }
        this.d = (float) this.f10778y.f10787i;
        this.f10766c = 0.0f;
        this.A = false;
    }

    public final void o() {
        if (!l()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f10770h) {
            this.A = true;
        }
    }

    public final void p() {
        i iVar = this.f10778y;
        if (iVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) iVar.f10787i;
        if (d > this.f10771i) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d < this.j) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f10773l * 0.75f);
        iVar.d = dAbs;
        iVar.f10783e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f10770h;
        if (z10 || z10) {
            return;
        }
        this.f10770h = true;
        if (!this.f10767e) {
            this.d = this.f10769g.d(this.f10768f);
        }
        float f2 = this.d;
        if (f2 > this.f10771i || f2 < this.j) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = a.f10745f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        ArrayList arrayList = aVar.f10747b;
        if (arrayList.size() == 0) {
            if (aVar.d == null) {
                aVar.d = new t8.a(aVar.f10748c, (byte) 0);
            }
            t8.a aVar2 = aVar.d;
            ((Choreographer) aVar2.f9425c).postFrameCallback((a6.a) aVar2.d);
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        int iHashCode = hashCode();
        boolean z11 = this.f10764a.f10416a;
        if (z11) {
            try {
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
            if (z11) {
                try {
                    long j = Trace.TRACE_TAG_VIEW;
                    Trace.traceBegin(j, "AnimatorStart " + Debug.getCallers(10));
                    Trace.traceEnd(j);
                } catch (Error | Exception unused2) {
                }
            }
        }
        this.f10776o = 0L;
        this.f10777p = false;
    }

    public h(Object obj, androidx.appcompat.app.b bVar) {
        super(obj, bVar);
        this.f10778y = null;
        this.f10779z = Float.MAX_VALUE;
        this.A = false;
    }

    public h(View view, q0.f fVar, float f2) {
        super(view, fVar);
        this.f10778y = null;
        this.f10779z = Float.MAX_VALUE;
        this.A = false;
        this.f10778y = new i(f2);
    }
}
