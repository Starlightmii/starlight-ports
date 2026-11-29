package l3;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import k2.h;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f11331k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f11332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11333b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11335f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g1.b f11339j;
    public final h c = new h();
    public final h d = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f11334e = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11336g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f11337h = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f11338i = 0.0d;

    public b(g1.b bVar) {
        this.f11339j = bVar;
        StringBuilder sb2 = new StringBuilder("spring:");
        int i9 = f11331k;
        f11331k = i9 + 1;
        sb2.append(i9);
        this.f11333b = sb2.toString();
        c cVar = c.c;
        if (cVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.f11332a = cVar;
    }

    public final boolean a() {
        h hVar = this.c;
        return Math.abs(hVar.f10656b) <= 0.005d && (Math.abs(this.f11335f - hVar.f10655a) <= 0.005d || this.f11332a.f11341b == 0.0d);
    }

    public final void b(double d) {
        if (this.f11335f == d && a()) {
            return;
        }
        this.f11335f = d;
        this.f11339j.a(this.f11333b);
        Iterator it = this.f11337h.iterator();
        while (it.hasNext()) {
            ((m3.a) it.next()).getClass();
        }
    }
}
