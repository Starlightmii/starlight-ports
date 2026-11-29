package l1;

import com.airbnb.lottie.x;
import g1.q;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6914a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.b f6916c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k1.e f6917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6918f;

    public i(String str, k1.b bVar, k1.b bVar2, k1.d dVar, boolean z10) {
        this.f6915b = str;
        this.f6916c = bVar;
        this.f6917e = bVar2;
        this.f6918f = dVar;
        this.d = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        switch (this.f6914a) {
            case 0:
                return new g1.p(xVar, bVar, this);
            default:
                return new q(xVar, bVar, this);
        }
    }

    public String toString() {
        switch (this.f6914a) {
            case 0:
                return "RectangleShape{position=" + this.f6917e + ", size=" + ((k1.a) this.f6918f) + '}';
            default:
                return super.toString();
        }
    }

    public i(String str, k1.e eVar, k1.a aVar, k1.b bVar, boolean z10) {
        this.f6915b = str;
        this.f6917e = eVar;
        this.f6918f = aVar;
        this.f6916c = bVar;
        this.d = z10;
    }
}
