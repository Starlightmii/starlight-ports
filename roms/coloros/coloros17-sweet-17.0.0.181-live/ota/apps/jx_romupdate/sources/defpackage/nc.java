package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc extends jf {
    public final LinkedHashMap a;

    public nc(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) throws IOException {
        if (v8Var.S() == 9) {
            v8Var.O();
            return null;
        }
        Object objD = d();
        try {
            v8Var.y();
            while (v8Var.F()) {
                mc mcVar = (mc) this.a.get(v8Var.M());
                if (mcVar == null || !mcVar.e) {
                    v8Var.Y();
                } else {
                    f(objD, v8Var, mcVar);
                }
            }
            v8Var.C();
            return e(objD);
        } catch (IllegalAccessException e) {
            g8 g8Var = lc.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e2) {
            throw new q8(e2);
        }
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        if (obj == null) {
            w8Var.F();
            return;
        }
        w8Var.z();
        try {
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((mc) it.next()).a(w8Var, obj);
            }
            w8Var.C();
        } catch (IllegalAccessException e) {
            g8 g8Var = lc.a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    public abstract Object d();

    public abstract Object e(Object obj);

    public abstract void f(Object obj, v8 v8Var, mc mcVar);
}
