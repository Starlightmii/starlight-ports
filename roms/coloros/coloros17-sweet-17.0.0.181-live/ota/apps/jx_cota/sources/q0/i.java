package q0;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j f8380r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f8381s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8382t;

    public i(Drawable drawable, androidx.appcompat.app.b bVar) {
        super(drawable, bVar);
        this.f8380r = null;
        this.f8381s = Float.MAX_VALUE;
        this.f8382t = false;
    }

    public final void c() {
        if (this.f8380r.f8384b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f8374f) {
            this.f8382t = true;
        }
    }

    public final void d() {
        j jVar = this.f8380r;
        if (jVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) jVar.f8390i;
        if (d > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        float f2 = this.f8375g;
        if (d < f2) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f8377i * 0.75f);
        jVar.d = dAbs;
        jVar.f8386e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f8374f;
        if (z10 || z10) {
            return;
        }
        this.f8374f = true;
        if (!this.f8372c) {
            this.f8371b = this.f8373e.d(this.d);
        }
        float f10 = this.f8371b;
        if (f10 > Float.MAX_VALUE || f10 < f2) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = a.f8358f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        ArrayList arrayList = aVar.f8360b;
        if (arrayList.size() == 0) {
            if (aVar.d == null) {
                aVar.d = new t8.a(aVar.f8361c);
            }
            t8.a aVar2 = aVar.d;
            ((Choreographer) aVar2.f9425c).postFrameCallback((a6.a) aVar2.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }
}
