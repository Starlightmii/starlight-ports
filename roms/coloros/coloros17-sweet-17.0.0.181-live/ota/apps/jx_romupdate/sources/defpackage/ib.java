package defpackage;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ib extends jf {
    public static final hb a;

    static {
        ib ibVar = new ib();
        VarHandle.storeStoreFence();
        hb hbVar = new hb(0);
        hbVar.b = ibVar;
        VarHandle.storeStoreFence();
        a = hbVar;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        int iS = v8Var.S();
        int iM = a9.m(iS);
        if (iM == 5 || iM == 6) {
            return new y8(v8Var.Q());
        }
        if (iM == 8) {
            v8Var.O();
            return null;
        }
        k3.p("Expecting number, got: ", a9.n(iS), "; at path ", v8Var.E(false));
        return null;
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        w8Var.K((Number) obj);
    }
}
