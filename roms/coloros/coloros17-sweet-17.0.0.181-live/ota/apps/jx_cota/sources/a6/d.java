package a6;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f107k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f109b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f112f;
    public final h j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f110c = new c();
    public final c d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f111e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f113g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f114h = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f115i = 0.0d;

    public d(h hVar) {
        if (hVar == null) {
            throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
        }
        this.j = hVar;
        StringBuilder sb = new StringBuilder("spring:");
        int i7 = f107k;
        f107k = i7 + 1;
        sb.append(i7);
        this.f109b = sb.toString();
        e eVar = e.f116c;
        if (eVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.f108a = eVar;
    }

    public final boolean a() {
        c cVar = this.f110c;
        if (Math.abs(cVar.f106b) <= 0.005d) {
            return Math.abs(this.f112f - cVar.f105a) <= 0.005d || this.f108a.f118b == 0.0d;
        }
        return false;
    }

    public final void b() {
        c cVar = this.f110c;
        double d = cVar.f105a;
        this.f112f = d;
        this.f111e.f105a = d;
        cVar.f106b = 0.0d;
    }

    public final void c(double d) {
        if (this.f112f == d && a()) {
            return;
        }
        this.f112f = d;
        this.j.a(this.f109b);
        Iterator it = this.f114h.iterator();
        while (it.hasNext()) {
            ((g) it.next()).onSpringEndStateChange(this);
        }
    }
}
