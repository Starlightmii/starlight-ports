package s1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f8788b = new f0(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f8789c = new f0(true);
    public static final f0 d = new f0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8790a;

    public f0(boolean z10) {
        this.f8790a = z10;
    }

    @Override // s1.b0
    public final Object a(g0 g0Var, Object obj, Object obj2) {
        if (this.f8790a) {
            ArrayList arrayList = new ArrayList();
            g0Var.d(obj2, arrayList);
            return arrayList;
        }
        g0Var.getClass();
        if (obj2 == null) {
            return null;
        }
        x1.y yVarG = g0Var.g(obj2.getClass());
        if (yVarG != null) {
            try {
                return yVarG.j(obj2);
            } catch (Exception e10) {
                throw new h0("jsonpath error, path " + g0Var.f8793a, e10);
            }
        }
        if (obj2 instanceof Map) {
            return ((Map) obj2).values();
        }
        if (obj2 instanceof Collection) {
            return (Collection) obj2;
        }
        throw new UnsupportedOperationException();
    }
}
