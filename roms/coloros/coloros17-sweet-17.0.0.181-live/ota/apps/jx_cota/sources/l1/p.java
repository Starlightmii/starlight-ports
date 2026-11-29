package l1;

import com.airbnb.lottie.x;
import g1.u;

/* JADX INFO: loaded from: classes.dex */
public final class p implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1.b f6943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.b f6944c;
    public final k1.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6945e;

    public p(String str, int i7, k1.b bVar, k1.b bVar2, k1.b bVar3, boolean z10) {
        this.f6942a = i7;
        this.f6943b = bVar;
        this.f6944c = bVar2;
        this.d = bVar3;
        this.f6945e = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new u(bVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.f6943b + ", end: " + this.f6944c + ", offset: " + this.d + "}";
    }
}
