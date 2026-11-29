package retrofit2;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12913b;
    public final Method c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f12914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12915f;

    public /* synthetic */ x(Method method, int i9, j jVar, boolean z10, int i10) {
        this.f12913b = i10;
        this.c = method;
        this.d = i9;
        this.f12914e = jVar;
        this.f12915f = z10;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        switch (this.f12913b) {
            case 0:
                Map map = (Map) obj;
                int i9 = this.d;
                Method method = this.c;
                if (map == null) {
                    throw o.k(method, i9, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw o.k(method, i9, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw o.k(method, i9, dc.a.u("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    j jVar = this.f12914e;
                    String str2 = (String) jVar.convert(value);
                    if (str2 == null) {
                        throw o.k(method, i9, "Field map value '" + value + "' converted to null by " + jVar.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    h0Var.a(str, str2, this.f12915f);
                }
                return;
            default:
                Map map2 = (Map) obj;
                int i10 = this.d;
                Method method2 = this.c;
                if (map2 == null) {
                    throw o.k(method2, i10, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    if (str3 == null) {
                        throw o.k(method2, i10, "Query map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw o.k(method2, i10, dc.a.u("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    j jVar2 = this.f12914e;
                    String str4 = (String) jVar2.convert(value2);
                    if (str4 == null) {
                        throw o.k(method2, i10, "Query map value '" + value2 + "' converted to null by " + jVar2.getClass().getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    h0Var.d(str3, str4, this.f12915f);
                }
                return;
        }
    }
}
