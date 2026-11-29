package defpackage;

import android.graphics.Typeface;
import android.view.View;
import androidx.appcompat.widget.b;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public /* synthetic */ Object c;

    @Override // java.lang.Runnable
    public final void run() {
        z9 z9Var;
        switch (this.a) {
            case 0:
                w0 w0Var = (w0) this.b;
                b bVar = (b) this.c;
                ba baVar = bVar.c;
                if (baVar != null && (z9Var = baVar.e) != null) {
                    z9Var.c(baVar);
                }
                View view = (View) bVar.h;
                if (view != null && view.getWindowToken() != null) {
                    if (w0Var.b()) {
                        bVar.q = w0Var;
                    } else if (w0Var.e != null) {
                        w0Var.d(0, 0, false, false);
                        bVar.q = w0Var;
                    }
                }
                bVar.s = null;
                break;
            case 1:
                ((uc) this.c).c((Typeface) this.b);
                break;
            default:
                ((od) this.c).c.a(this.b);
                break;
        }
    }
}
