package l1;

import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1.e f6877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.a f6878c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6879e;

    public a(String str, k1.e eVar, k1.a aVar, boolean z10, boolean z11) {
        this.f6876a = str;
        this.f6877b = eVar;
        this.f6878c = aVar;
        this.d = z10;
        this.f6879e = z11;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new g1.g(xVar, bVar, this);
    }
}
