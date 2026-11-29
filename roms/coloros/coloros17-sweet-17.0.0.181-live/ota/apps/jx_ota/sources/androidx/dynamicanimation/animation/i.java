package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f1520n = new c("scaleX", 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f1521o = new c("scaleY", 2);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f1522p = new c("rotation", 3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f1523q = new c("rotationX", 4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c f1524r = new c("rotationY", 5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final c f1525s = new c("alpha", 0);
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f1528e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1531h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f1534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1536m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1526a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1527b = Float.MAX_VALUE;
    public boolean c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1529f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1530g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1532i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1533j = new ArrayList();

    public i(Object obj, g gVar) {
        this.d = obj;
        this.f1528e = gVar;
        if (gVar == f1522p || gVar == f1523q || gVar == f1524r) {
            this.f1531h = 0.1f;
        } else if (gVar == f1525s || gVar == f1520n || gVar == f1521o) {
            this.f1531h = 0.00390625f;
        } else {
            this.f1531h = 1.0f;
        }
        this.f1534k = null;
        this.f1535l = Float.MAX_VALUE;
        this.f1536m = false;
    }

    public final void a(float f3) {
        if (this.f1529f) {
            this.f1535l = f3;
            return;
        }
        if (this.f1534k == null) {
            this.f1534k = new j(f3);
        }
        j jVar = this.f1534k;
        double d = f3;
        jVar.f1543i = d;
        double d10 = (float) d;
        if (d10 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d10 < -3.4028235E38f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f1531h * 0.75f);
        jVar.d = dAbs;
        jVar.f1539e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f1529f;
        if (z10 || z10) {
            return;
        }
        this.f1529f = true;
        if (!this.c) {
            this.f1527b = this.f1528e.getValue(this.d);
        }
        float f10 = this.f1527b;
        if (f10 > Float.MAX_VALUE || f10 < -3.4028235E38f) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = b.f1510f;
        if (threadLocal.get() == null) {
            threadLocal.set(new b());
        }
        b bVar = (b) threadLocal.get();
        ArrayList arrayList = bVar.f1512b;
        if (arrayList.size() == 0) {
            if (bVar.d == null) {
                bVar.d = new ta.d(bVar.c);
            }
            ta.d dVar = bVar.d;
            ((Choreographer) dVar.c).postFrameCallback((a) dVar.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void b(float f3) {
        ArrayList arrayList;
        this.f1528e.setValue(this.d, f3);
        int i9 = 0;
        while (true) {
            arrayList = this.f1533j;
            if (i9 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i9) != null) {
                ((com.coui.appcompat.progressbar.d) arrayList.get(i9)).f4460a.invalidateSelf();
            }
            i9++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void c() {
        if (this.f1534k.f1538b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f1529f) {
            this.f1536m = true;
        }
    }
}
