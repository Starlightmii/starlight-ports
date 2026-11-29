package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class l6 extends jf {
    public jf a;
    public /* synthetic */ boolean b;
    public /* synthetic */ boolean c;
    public /* synthetic */ bc d;
    public /* synthetic */ pf e;
    public /* synthetic */ m6 f;

    @Override // defpackage.jf
    public final Object b(v8 v8Var) throws IOException {
        if (this.b) {
            v8Var.Y();
            return null;
        }
        jf jfVar = this.a;
        if (jfVar == null) {
            bc bcVar = this.d;
            kf kfVar = this.f;
            pf pfVar = this.e;
            List<kf> list = (List) bcVar.g;
            if (!list.contains(kfVar)) {
                kfVar = (g5) bcVar.f;
            }
            boolean z = false;
            for (kf kfVar2 : list) {
                if (z) {
                    jf jfVarA = kfVar2.a(bcVar, pfVar);
                    if (jfVarA != null) {
                        this.a = jfVarA;
                        jfVar = jfVarA;
                    }
                } else if (kfVar2 == kfVar) {
                    z = true;
                }
            }
            k3.x(pfVar, "GSON cannot serialize ");
            return null;
        }
        return jfVar.b(v8Var);
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        if (this.c) {
            w8Var.F();
            return;
        }
        jf jfVar = this.a;
        if (jfVar == null) {
            bc bcVar = this.d;
            kf kfVar = this.f;
            pf pfVar = this.e;
            List<kf> list = (List) bcVar.g;
            if (!list.contains(kfVar)) {
                kfVar = (g5) bcVar.f;
            }
            boolean z = false;
            for (kf kfVar2 : list) {
                if (z) {
                    jf jfVarA = kfVar2.a(bcVar, pfVar);
                    if (jfVarA != null) {
                        this.a = jfVarA;
                        jfVar = jfVarA;
                    }
                } else if (kfVar2 == kfVar) {
                    z = true;
                }
            }
            k3.x(pfVar, "GSON cannot serialize ");
            return;
        }
        jfVar.c(w8Var, obj);
    }
}
