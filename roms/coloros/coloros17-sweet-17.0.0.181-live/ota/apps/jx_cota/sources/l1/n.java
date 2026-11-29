package l1;

import com.airbnb.lottie.x;
import g1.s;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.a f6933c;
    public final boolean d;

    public n(String str, int i7, k1.a aVar, boolean z10) {
        this.f6931a = str;
        this.f6932b = i7;
        this.f6933c = aVar;
        this.d = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new s(xVar, bVar, this);
    }

    public final String toString() {
        return "ShapePath{name=" + this.f6931a + ", index=" + this.f6932b + '}';
    }
}
