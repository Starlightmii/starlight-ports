package p3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements m7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f12528a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m7.b f12529b = m7.b.a("networkType");
    public static final m7.b c = m7.b.a("mobileSubtype");

    @Override // m7.a
    public final void a(Object obj, n7.e eVar) throws IOException {
        o oVar = (o) ((t) obj);
        eVar.d(f12529b, oVar.f12559a);
        eVar.d(c, oVar.f12560b);
    }
}
