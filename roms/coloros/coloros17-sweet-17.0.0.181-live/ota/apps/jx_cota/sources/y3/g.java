package y3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f10756q = new d(1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f10757r = new d(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f10758s = new d(3);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f10759t = new d(4);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f10760u = new d(5);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f10761v = new d(6);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f10762w = new d(7);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f10763x = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x3.a f10764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10766c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.appcompat.app.b f10769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10771i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f10774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f10775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10777p;

    public g(q0.h hVar) {
        this.f10764a = new x3.a();
        this.f10765b = new ArrayList();
        this.f10766c = 0.0f;
        this.d = Float.MAX_VALUE;
        this.f10767e = false;
        this.f10770h = false;
        this.f10771i = Float.MAX_VALUE;
        this.j = -3.4028235E38f;
        this.f10772k = 0L;
        this.f10774m = new ArrayList();
        this.f10775n = new ArrayList();
        this.f10776o = 0L;
        this.f10777p = false;
        this.f10768f = null;
        this.f10769g = new q0.c(hVar, 1);
        this.f10773l = 1.0f;
    }

    public static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void a(e eVar) {
        ArrayList arrayList = this.f10774m;
        if (arrayList.contains(eVar)) {
            return;
        }
        arrayList.add(eVar);
    }

    public final void b(f fVar) {
        if (this.f10770h) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = this.f10775n;
        if (arrayList.contains(fVar)) {
            return;
        }
        arrayList.add(fVar);
    }

    public final void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f10770h) {
            d(true);
        }
    }

    public final void d(boolean z10) {
        int i7 = 0;
        this.f10770h = false;
        ThreadLocal threadLocal = a.f10745f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        aVar.f10746a.remove(this);
        ArrayList arrayList = aVar.f10747b;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
            aVar.f10749e = true;
        }
        int iHashCode = hashCode();
        if (this.f10764a.f10416a) {
            try {
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
        }
        this.f10772k = 0L;
        this.f10767e = false;
        e();
        while (true) {
            ArrayList arrayList2 = this.f10774m;
            if (i7 >= arrayList2.size()) {
                g(arrayList2);
                return;
            } else {
                if (arrayList2.get(i7) != null) {
                    ((e) arrayList2.get(i7)).onAnimationEnd(this, z10, this.d, this.f10766c);
                }
                i7++;
            }
        }
    }

    public final void e() {
        if (this.f10777p) {
            return;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f10765b;
            if (i7 >= arrayList.size()) {
                g(arrayList);
                this.f10777p = true;
                return;
            } else {
                if (arrayList.get(i7) != null) {
                    throw a0.c.i(arrayList, i7);
                }
                i7++;
            }
        }
    }

    public final void f(e eVar) {
        ArrayList arrayList = this.f10774m;
        int iIndexOf = arrayList.indexOf(eVar);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public final void h(float f2) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f10773l = f2;
    }

    public final void i(float f2) {
        this.f10769g.n(this.f10768f, f2);
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f10775n;
            if (i7 >= arrayList.size()) {
                g(arrayList);
                return;
            } else {
                if (arrayList.get(i7) != null) {
                    ((f) arrayList.get(i7)).onAnimationUpdate(this, this.d, this.f10766c);
                }
                i7++;
            }
        }
    }

    public final void j(float f2) {
        this.d = f2;
        this.f10767e = true;
    }

    public g(Object obj, androidx.appcompat.app.b bVar) {
        this.f10764a = new x3.a();
        this.f10765b = new ArrayList();
        this.f10766c = 0.0f;
        this.d = Float.MAX_VALUE;
        this.f10767e = false;
        this.f10770h = false;
        this.f10771i = Float.MAX_VALUE;
        this.j = -3.4028235E38f;
        this.f10772k = 0L;
        this.f10774m = new ArrayList();
        this.f10775n = new ArrayList();
        this.f10776o = 0L;
        this.f10777p = false;
        this.f10768f = obj;
        this.f10769g = bVar;
        if (bVar != f10760u && bVar != f10761v && bVar != f10762w) {
            if (bVar == f10763x) {
                this.f10773l = 0.00390625f;
                return;
            } else if (bVar != f10758s && bVar != f10759t) {
                this.f10773l = 1.0f;
                return;
            } else {
                this.f10773l = 0.00390625f;
                return;
            }
        }
        this.f10773l = 0.1f;
    }
}
