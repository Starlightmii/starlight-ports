package g1;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f9030r = new e("scaleX", 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e f9031s = new e("scaleY", 2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e f9032t = new e("rotation", 3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f9033u = new e("rotationX", 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f9034v = new e("rotationY", 5);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e f9035w = new e("alpha", 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.coui.appcompat.animation.a f9036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9037b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.g f9040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f9047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f9048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9050q;

    public h(androidx.dynamicanimation.animation.h hVar) {
        this.f9036a = new com.coui.appcompat.animation.a();
        this.f9037b = new ArrayList();
        this.c = 0.0f;
        this.d = Float.MAX_VALUE;
        this.f9038e = false;
        this.f9041h = false;
        this.f9042i = false;
        this.f9043j = Float.MAX_VALUE;
        this.f9044k = -3.4028235E38f;
        this.f9045l = 0L;
        this.f9047n = new ArrayList();
        this.f9048o = new ArrayList();
        this.f9049p = 0L;
        this.f9050q = false;
        this.f9039f = null;
        this.f9040g = new androidx.dynamicanimation.animation.f(hVar);
        this.f9046m = 1.0f;
    }

    public static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void a(f fVar) {
        ArrayList arrayList = this.f9047n;
        if (arrayList.contains(fVar)) {
            return;
        }
        arrayList.add(fVar);
    }

    public final void b(g gVar) {
        if (this.f9042i) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = this.f9048o;
        if (arrayList.contains(gVar)) {
            return;
        }
        arrayList.add(gVar);
    }

    public final void c() {
        if (!this.f9041h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f9042i) {
            d(true);
        }
    }

    public final void d(boolean z10) {
        int i9 = 0;
        this.f9042i = false;
        ThreadLocal threadLocal = a.f9019f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        aVar.f9020a.remove(this);
        ArrayList arrayList = aVar.f9021b;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
            aVar.f9022e = true;
        }
        int iHashCode = hashCode();
        this.f9036a.getClass();
        if (com.coui.appcompat.animation.a.f3259a) {
            try {
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
        }
        this.f9045l = 0L;
        this.f9038e = false;
        e();
        while (true) {
            ArrayList arrayList2 = this.f9047n;
            if (i9 >= arrayList2.size()) {
                g(arrayList2);
                return;
            } else {
                if (arrayList2.get(i9) != null) {
                    ((f) arrayList2.get(i9)).e(this, z10, this.d, this.c);
                }
                i9++;
            }
        }
    }

    public final void e() {
        if (this.f9050q) {
            return;
        }
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f9037b;
            if (i9 >= arrayList.size()) {
                g(arrayList);
                this.f9050q = true;
                return;
            } else {
                if (arrayList.get(i9) != null) {
                    arrayList.get(i9).getClass();
                    throw new ClassCastException();
                }
                i9++;
            }
        }
    }

    public final void f(f fVar) {
        ArrayList arrayList = this.f9047n;
        int iIndexOf = arrayList.indexOf(fVar);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public final void h(float f3) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f9046m = f3;
    }

    public final void i(float f3) {
        this.f9040g.setValue(this.f9039f, f3);
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f9048o;
            if (i9 >= arrayList.size()) {
                g(arrayList);
                return;
            } else {
                if (arrayList.get(i9) != null) {
                    ((g) arrayList.get(i9)).a(this, this.d, this.c);
                }
                i9++;
            }
        }
    }

    public final void j(float f3) {
        this.d = f3;
        this.f9038e = true;
    }

    public h(Object obj, androidx.dynamicanimation.animation.g gVar) {
        this.f9036a = new com.coui.appcompat.animation.a();
        this.f9037b = new ArrayList();
        this.c = 0.0f;
        this.d = Float.MAX_VALUE;
        this.f9038e = false;
        this.f9041h = false;
        this.f9042i = false;
        this.f9043j = Float.MAX_VALUE;
        this.f9044k = -3.4028235E38f;
        this.f9045l = 0L;
        this.f9047n = new ArrayList();
        this.f9048o = new ArrayList();
        this.f9049p = 0L;
        this.f9050q = false;
        this.f9039f = obj;
        this.f9040g = gVar;
        if (gVar != f9032t && gVar != f9033u && gVar != f9034v) {
            if (gVar == f9035w) {
                this.f9046m = 0.00390625f;
                return;
            } else if (gVar != f9030r && gVar != f9031s) {
                this.f9046m = 1.0f;
                return;
            } else {
                this.f9046m = 0.00390625f;
                return;
            }
        }
        this.f9046m = 0.1f;
    }
}
