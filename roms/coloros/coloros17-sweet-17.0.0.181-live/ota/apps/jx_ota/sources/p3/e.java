package p3;

import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements m7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f12516a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m7.b f12517b = m7.b.a(DcsCompatEventConverter.EVT_EVENT_TIME_MS);
    public static final m7.b c = m7.b.a("eventCode");
    public static final m7.b d = m7.b.a("eventUptimeMs");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m7.b f12518e = m7.b.a("sourceExtension");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m7.b f12519f = m7.b.a("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m7.b f12520g = m7.b.a("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m7.b f12521h = m7.b.a("networkConnectionInfo");

    @Override // m7.a
    public final void a(Object obj, n7.e eVar) throws IOException {
        l lVar = (l) ((r) obj);
        eVar.c(f12517b, lVar.f12548a);
        eVar.d(c, lVar.f12549b);
        eVar.c(d, lVar.c);
        eVar.d(f12518e, lVar.d);
        eVar.d(f12519f, lVar.f12550e);
        eVar.c(f12520g, lVar.f12551f);
        eVar.d(f12521h, lVar.f12552g);
    }
}
