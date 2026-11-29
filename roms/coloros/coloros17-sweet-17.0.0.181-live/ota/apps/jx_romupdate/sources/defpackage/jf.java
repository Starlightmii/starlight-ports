package defpackage;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jf {
    public final be a() {
        be beVar = new be(3);
        beVar.b = this;
        VarHandle.storeStoreFence();
        return beVar;
    }

    public abstract Object b(v8 v8Var);

    public abstract void c(w8 w8Var, Object obj);
}
