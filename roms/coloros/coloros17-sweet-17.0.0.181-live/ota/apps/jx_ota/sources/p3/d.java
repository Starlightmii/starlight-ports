package p3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements m7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12514a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m7.b f12515b = m7.b.a("clientType");
    public static final m7.b c = m7.b.a("androidClientInfo");

    @Override // m7.a
    public final void a(Object obj, n7.e eVar) throws IOException {
        j jVar = (j) ((q) obj);
        eVar.d(f12515b, jVar.f12541a);
        eVar.d(c, jVar.f12542b);
    }
}
