package okhttp3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f12102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12103b;
    public final v c;
    public final i0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f12104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f12105f;

    public f0(x url, String method, v vVar, i0 i0Var, Map map) {
        kotlin.jvm.internal.j.g(url, "url");
        kotlin.jvm.internal.j.g(method, "method");
        this.f12102a = url;
        this.f12103b = method;
        this.c = vVar;
        this.d = i0Var;
        this.f12104e = map;
    }

    public final String a(String name) {
        kotlin.jvm.internal.j.g(name, "name");
        return this.c.a(name);
    }

    public final boolean b() {
        return this.f12102a.f12259j;
    }

    public final com.oplus.ota.enterprise.download.b c() {
        com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b(false);
        bVar.f8020f = new LinkedHashMap();
        bVar.f8018b = this.f12102a;
        bVar.c = this.f12103b;
        bVar.f8019e = this.d;
        Map map = this.f12104e;
        bVar.f8020f = map.isEmpty() ? new LinkedHashMap() : kotlin.collections.x.v0(map);
        bVar.d = this.c.i();
        return bVar;
    }

    public final x d() {
        return this.f12102a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f12103b);
        sb2.append(", url=");
        sb2.append(this.f12102a);
        v vVar = this.c;
        if (vVar.size() != 0) {
            sb2.append(", headers=[");
            int i9 = 0;
            for (Object obj : vVar) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    kotlin.collections.o.t0();
                    throw null;
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                if (i9 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i9 = i10;
            }
            sb2.append(']');
        }
        Map map = this.f12104e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
