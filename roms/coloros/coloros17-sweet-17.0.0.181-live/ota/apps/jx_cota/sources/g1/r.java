package g1;

import com.airbnb.lottie.x;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r implements h1.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f5966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h1.d f5967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l1.k f5968c;

    public r(x xVar, m1.b bVar, l1.j jVar) {
        this.f5966a = xVar;
        jVar.getClass();
        h1.d dVarA = jVar.f6919a.a();
        this.f5967b = dVarA;
        bVar.d(dVarA);
        dVarA.a(this);
    }

    public static int d(int i7, int i10) {
        int i11 = i7 / i10;
        if ((i7 ^ i10) < 0 && i11 * i10 != i7) {
            i11--;
        }
        return i7 - (i11 * i10);
    }

    @Override // h1.a
    public final void b() {
        this.f5966a.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
    }
}
