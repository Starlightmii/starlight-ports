package retrofit2;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12917b;
    public final Method c;
    public final int d;

    public /* synthetic */ z(Method method, int i9, int i10) {
        this.f12917b = i10;
        this.c = method;
        this.d = i9;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        switch (this.f12917b) {
            case 0:
                okhttp3.v vVar = (okhttp3.v) obj;
                if (vVar == null) {
                    int i9 = this.d;
                    throw o.k(this.c, i9, "Headers parameter must not be null.", new Object[0]);
                }
                sc.c cVar = h0Var.f12835f;
                cVar.getClass();
                int size = vVar.size();
                for (int i10 = 0; i10 < size; i10++) {
                    cVar.c(vVar.b(i10), vVar.j(i10));
                }
                return;
            default:
                if (obj != null) {
                    h0Var.c = obj.toString();
                    return;
                } else {
                    int i11 = this.d;
                    throw o.k(this.c, i11, "@Url parameter is null.", new Object[0]);
                }
        }
    }
}
