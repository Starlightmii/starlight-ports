package ra;

import ja.p;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8721a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.j f8722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8723c;

    /* JADX WARN: Multi-variable type inference failed */
    public l(d dVar, ja.l lVar) {
        ka.i.e(dVar, "sequence");
        this.f8723c = dVar;
        this.f8722b = (ka.j) lVar;
    }

    @Override // ra.d
    public final Iterator iterator() {
        switch (this.f8721a) {
            case 0:
                return new k(this);
            default:
                return new sa.b(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(String str, p pVar) {
        ka.i.e(str, "input");
        this.f8723c = str;
        this.f8722b = (ka.j) pVar;
    }
}
