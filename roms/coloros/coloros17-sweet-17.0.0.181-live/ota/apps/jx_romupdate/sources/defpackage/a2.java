package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends yb {
    public final /* synthetic */ int d;
    public /* synthetic */ Object e;

    public /* synthetic */ a2(int i) {
        this.d = i;
    }

    @Override // defpackage.vg
    public final void a() {
        switch (this.d) {
            case 0:
                h2 h2Var = ((y1) this.e).b;
                h2Var.n.setAlpha(1.0f);
                h2Var.q.d(null);
                h2Var.q = null;
                break;
            case 1:
                h2 h2Var2 = (h2) this.e;
                h2Var2.n.setAlpha(1.0f);
                h2Var2.q.d(null);
                h2Var2.q = null;
                break;
            default:
                h2 h2Var3 = (h2) ((n2) this.e).b;
                h2Var3.n.setVisibility(8);
                PopupWindow popupWindow = h2Var3.o;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (h2Var3.n.getParent() instanceof View) {
                    View view = (View) h2Var3.n.getParent();
                    WeakHashMap weakHashMap = ng.a;
                    view.requestApplyInsets();
                }
                h2Var3.n.removeAllViews();
                h2Var3.q.d(null);
                h2Var3.q = null;
                ViewGroup viewGroup = h2Var3.t;
                WeakHashMap weakHashMap2 = ng.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // defpackage.yb, defpackage.vg
    public void c() {
        switch (this.d) {
            case 0:
                ((y1) this.e).b.n.setVisibility(0);
                break;
            case 1:
                h2 h2Var = (h2) this.e;
                h2Var.n.setVisibility(0);
                h2Var.n.sendAccessibilityEvent(32);
                if (h2Var.n.getParent() instanceof View) {
                    View view = (View) h2Var.n.getParent();
                    WeakHashMap weakHashMap = ng.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }
}
