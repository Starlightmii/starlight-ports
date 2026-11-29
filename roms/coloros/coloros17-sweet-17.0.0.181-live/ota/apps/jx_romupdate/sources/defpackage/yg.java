package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class yg extends yb {
    public final /* synthetic */ int d;
    public final /* synthetic */ ah e;

    public /* synthetic */ yg(ah ahVar, int i) {
        this.d = i;
        this.e = ahVar;
    }

    @Override // defpackage.vg
    public final void a() {
        View view;
        int i = this.d;
        ah ahVar = this.e;
        switch (i) {
            case 0:
                if (ahVar.o && (view = ahVar.g) != null) {
                    view.setTranslationY(0.0f);
                    ahVar.d.setTranslationY(0.0f);
                }
                ahVar.d.setVisibility(8);
                ActionBarContainer actionBarContainer = ahVar.d;
                actionBarContainer.a = false;
                actionBarContainer.setDescendantFocusability(262144);
                ahVar.s = null;
                n2 n2Var = ahVar.k;
                if (n2Var != null) {
                    n2Var.c(ahVar.j);
                    ahVar.j = null;
                    ahVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = ahVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = ng.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                ahVar.s = null;
                ahVar.d.requestLayout();
                break;
        }
    }
}
