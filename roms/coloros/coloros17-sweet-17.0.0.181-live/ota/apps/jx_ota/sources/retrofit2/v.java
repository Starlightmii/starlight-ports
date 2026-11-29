package retrofit2;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12909b;
    public final Method c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f12910e;

    public /* synthetic */ v(Method method, int i9, j jVar, int i10) {
        this.f12909b = i10;
        this.c = method;
        this.d = i9;
        this.f12910e = jVar;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        switch (this.f12909b) {
            case 0:
                int i9 = this.d;
                Method method = this.c;
                if (obj == null) {
                    throw o.k(method, i9, "Body parameter value must not be null.", new Object[0]);
                }
                try {
                    h0Var.f12840k = (okhttp3.i0) this.f12910e.convert(obj);
                    return;
                } catch (IOException e3) {
                    throw o.l(method, e3, i9, "Unable to convert " + obj + " to RequestBody", new Object[0]);
                }
            default:
                Map map = (Map) obj;
                int i10 = this.d;
                Method method2 = this.c;
                if (map == null) {
                    throw o.k(method2, i10, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw o.k(method2, i10, "Header map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw o.k(method2, i10, dc.a.u("Header map contained null value for key '", str, "'."), new Object[0]);
                    }
                    h0Var.b(str, (String) this.f12910e.convert(value));
                }
                return;
        }
    }
}
