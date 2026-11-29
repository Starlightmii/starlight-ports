package defpackage;

import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ h2 b;

    public /* synthetic */ y1(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = 0;
        switch (this.a) {
            case 0:
                h2 h2Var = this.b;
                if ((h2Var.S & 1) != 0) {
                    h2Var.o(0);
                }
                if ((h2Var.S & 4096) != 0) {
                    h2Var.o(108);
                }
                h2Var.R = false;
                h2Var.S = 0;
                break;
            default:
                h2 h2Var2 = this.b;
                h2Var2.o.showAtLocation(h2Var2.n, 55, 0, 0);
                tg tgVar = h2Var2.q;
                if (tgVar != null) {
                    tgVar.b();
                }
                if (h2Var2.s && (viewGroup = h2Var2.t) != null) {
                    WeakHashMap weakHashMap = ng.a;
                    if (viewGroup.isLaidOut()) {
                        h2Var2.n.setAlpha(0.0f);
                        tg tgVarA = ng.a(h2Var2.n);
                        tgVarA.a(1.0f);
                        h2Var2.q = tgVarA;
                        a2 a2Var = new a2(i);
                        a2Var.e = this;
                        VarHandle.storeStoreFence();
                        tgVarA.d(a2Var);
                    }
                }
                h2Var2.n.setAlpha(1.0f);
                h2Var2.n.setVisibility(0);
                break;
        }
    }
}
