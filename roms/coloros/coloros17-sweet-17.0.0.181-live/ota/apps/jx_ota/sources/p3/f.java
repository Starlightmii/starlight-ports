package p3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements m7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f12522a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m7.b f12523b = m7.b.a("requestTimeMs");
    public static final m7.b c = m7.b.a("requestUptimeMs");
    public static final m7.b d = m7.b.a("clientInfo");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m7.b f12524e = m7.b.a("logSource");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m7.b f12525f = m7.b.a("logSourceName");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m7.b f12526g = m7.b.a("logEvent");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m7.b f12527h = m7.b.a("qosTier");

    @Override // m7.a
    public final void a(Object obj, n7.e eVar) throws IOException {
        m mVar = (m) ((s) obj);
        eVar.c(f12523b, mVar.f12553a);
        eVar.c(c, mVar.f12554b);
        eVar.d(d, mVar.c);
        eVar.d(f12524e, mVar.d);
        eVar.d(f12525f, mVar.f12555e);
        eVar.d(f12526g, mVar.f12556f);
        eVar.d(f12527h, mVar.f12557g);
    }
}
