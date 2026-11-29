package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class s7 extends jf {
    public jf a;

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        jf jfVar = this.a;
        if (jfVar != null) {
            return jfVar.b(v8Var);
        }
        k3.k("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        jf jfVar = this.a;
        if (jfVar != null) {
            jfVar.c(w8Var, obj);
        } else {
            k3.k("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }
}
