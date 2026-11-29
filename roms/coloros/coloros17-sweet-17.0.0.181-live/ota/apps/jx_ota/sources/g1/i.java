package g1;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import android.view.View;
import com.google.common.reflect.w;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {
    public j x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f9051y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f9052z;

    public i(androidx.dynamicanimation.animation.h hVar) {
        super(hVar);
        this.x = null;
        this.f9051y = Float.MAX_VALUE;
        this.f9052z = false;
    }

    public final void k(float f3) {
        if (this.f9042i) {
            this.f9051y = f3;
            return;
        }
        if (this.x == null) {
            this.x = new j(f3);
        }
        this.x.f9059i = f3;
        p();
    }

    public final boolean l() {
        return this.x.f9054b > 0.0d;
    }

    public final void m() {
        c();
        this.f9051y = Float.MAX_VALUE;
        this.c = 0.0f;
        this.f9052z = false;
    }

    public final void n() {
        if (!l()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        c();
        float f3 = this.f9051y;
        if (f3 != Float.MAX_VALUE) {
            this.x.f9059i = f3;
            this.f9051y = Float.MAX_VALUE;
        }
        this.d = (float) this.x.f9059i;
        this.c = 0.0f;
        this.f9052z = false;
    }

    public final void o() {
        if (!l()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!this.f9041h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f9042i) {
            this.f9052z = true;
        }
    }

    public final void p() {
        j jVar = this.x;
        if (jVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) jVar.f9059i;
        if (d > this.f9043j) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d < this.f9044k) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f9046m * 0.75f);
        jVar.d = dAbs;
        jVar.f9055e = dAbs * 62.5d;
        if (!this.f9041h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f9042i;
        if (z10 || z10) {
            return;
        }
        this.f9042i = true;
        if (!this.f9038e) {
            this.d = this.f9040g.getValue(this.f9039f);
        }
        float f3 = this.d;
        if (f3 > this.f9043j || f3 < this.f9044k) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = a.f9019f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        ArrayList arrayList = aVar.f9021b;
        if (arrayList.size() == 0) {
            if (aVar.d == null) {
                aVar.d = new w(aVar.c);
            }
            w wVar = aVar.d;
            ((Choreographer) wVar.c).postFrameCallback((androidx.dynamicanimation.animation.a) wVar.d);
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        int iHashCode = hashCode();
        this.f9036a.getClass();
        boolean z11 = com.coui.appcompat.animation.a.f3259a;
        if (z11) {
            try {
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
            if (z11) {
                try {
                    long j2 = Trace.TRACE_TAG_VIEW;
                    Trace.traceBegin(j2, "AnimatorStart " + Debug.getCallers(10));
                    Trace.traceEnd(j2);
                } catch (Error | Exception unused2) {
                }
            }
        }
        this.f9049p = 0L;
        this.f9050q = false;
    }

    public i(Object obj, androidx.dynamicanimation.animation.g gVar) {
        super(obj, gVar);
        this.x = null;
        this.f9051y = Float.MAX_VALUE;
        this.f9052z = false;
    }

    public i(View view, androidx.dynamicanimation.animation.e eVar) {
        super(view, eVar);
        this.x = null;
        this.f9051y = Float.MAX_VALUE;
        this.f9052z = false;
        this.x = new j(1.0f);
    }
}
