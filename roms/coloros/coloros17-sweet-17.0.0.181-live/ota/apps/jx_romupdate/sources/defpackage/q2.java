package defpackage;

import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class q2 extends q7 {
    public final /* synthetic */ v2 j;
    public final /* synthetic */ AppCompatSpinner k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, v2 v2Var) {
        super(appCompatSpinner2);
        this.k = appCompatSpinner;
        this.j = v2Var;
    }

    @Override // defpackage.q7
    public final xd b() {
        return this.j;
    }

    @Override // defpackage.q7
    public final boolean c() {
        AppCompatSpinner appCompatSpinner = this.k;
        w2 w2Var = appCompatSpinner.f;
        if (w2Var.b()) {
            return true;
        }
        w2Var.l(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
