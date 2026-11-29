package retrofit2;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12816b = 0;
    public final Method c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f12817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12818f;

    public a0(Method method, int i9, okhttp3.v vVar, j jVar) {
        this.c = method;
        this.d = i9;
        this.f12818f = vVar;
        this.f12817e = jVar;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        switch (this.f12816b) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    h0Var.c((okhttp3.v) this.f12818f, (okhttp3.i0) this.f12817e.convert(obj));
                    return;
                } catch (IOException e3) {
                    throw o.k(this.c, this.d, "Unable to convert " + obj + " to RequestBody", e3);
                }
            default:
                Map map = (Map) obj;
                int i9 = this.d;
                Method method = this.c;
                if (map == null) {
                    throw o.k(method, i9, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw o.k(method, i9, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw o.k(method, i9, dc.a.u("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    h0Var.c(okhttp3.t.e("Content-Disposition", dc.a.u("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) this.f12818f), (okhttp3.i0) this.f12817e.convert(value));
                }
                return;
        }
    }

    public a0(Method method, int i9, j jVar, String str) {
        this.c = method;
        this.d = i9;
        this.f12817e = jVar;
        this.f12818f = str;
    }
}
