package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.h;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ r0(int i) {
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((b1) this.b).a();
                break;
            case 1:
                q1 q1Var = (q1) this.b;
                q1Var.s.obtainMessage(1, q1Var.b).sendToTarget();
                break;
            default:
                h hVar = ((Toolbar) this.b).J;
                da daVar = hVar == null ? null : hVar.b;
                if (daVar != null) {
                    daVar.collapseActionView();
                }
                break;
        }
    }
}
