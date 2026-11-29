package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ea extends c1 implements ActionProvider.VisibilityListener {
    public ActionProvider a;
    public g0 b;

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        g0 g0Var = this.b;
        if (g0Var != null) {
            ba baVar = ((da) g0Var.b).n;
            baVar.h = true;
            baVar.p(true);
        }
    }
}
