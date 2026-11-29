package q0;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f8364l = new b(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f8365m = new b(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f8366n = new b(3);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8367o = new b(4);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f8368p = new b(5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f8369q = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8372c;
    public final Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.b f8373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8377i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8378k;

    public g(h hVar) {
        this.f8370a = 0.0f;
        this.f8371b = Float.MAX_VALUE;
        this.f8372c = false;
        this.f8374f = false;
        this.f8375g = -3.4028235E38f;
        this.f8376h = 0L;
        this.j = new ArrayList();
        this.f8378k = new ArrayList();
        this.d = null;
        this.f8373e = new c(hVar, 0);
        this.f8377i = 1.0f;
    }

    public final void a(boolean z10) {
        ArrayList arrayList;
        int i7 = 0;
        this.f8374f = false;
        ThreadLocal threadLocal = a.f8358f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        aVar.f8359a.remove(this);
        ArrayList arrayList2 = aVar.f8360b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            aVar.f8362e = true;
        }
        this.f8376h = 0L;
        this.f8372c = false;
        while (true) {
            arrayList = this.j;
            if (i7 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i7) != null) {
                ((d) arrayList.get(i7)).onAnimationEnd(this, z10, this.f8371b, this.f8370a);
            }
            i7++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void b(float f2) {
        ArrayList arrayList;
        this.f8373e.n(this.d, f2);
        int i7 = 0;
        while (true) {
            arrayList = this.f8378k;
            if (i7 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i7) != null) {
                ((e) arrayList.get(i7)).onAnimationUpdate(this, this.f8371b, this.f8370a);
            }
            i7++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public g(Drawable drawable, androidx.appcompat.app.b bVar) {
        this.f8370a = 0.0f;
        this.f8371b = Float.MAX_VALUE;
        this.f8372c = false;
        this.f8374f = false;
        this.f8375g = -3.4028235E38f;
        this.f8376h = 0L;
        this.j = new ArrayList();
        this.f8378k = new ArrayList();
        this.d = drawable;
        this.f8373e = bVar;
        if (bVar != f8366n && bVar != f8367o && bVar != f8368p) {
            if (bVar == f8369q) {
                this.f8377i = 0.00390625f;
                return;
            } else if (bVar != f8364l && bVar != f8365m) {
                this.f8377i = 1.0f;
                return;
            } else {
                this.f8377i = 0.00390625f;
                return;
            }
        }
        this.f8377i = 0.1f;
    }
}
