package com.oplus.systemui.plugins.r8;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Jq extends Hc {
    public final /* synthetic */ int k;
    public final /* synthetic */ Lq l;

    public /* synthetic */ Jq(Lq lq, int i) {
        this.k = i;
        this.l = lq;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public final void a() {
        View view;
        Lq lq = this.l;
        switch (this.k) {
            case 0:
                if (lq.o1 && (view = lq.g1) != null) {
                    view.setTranslationY(0.0f);
                    lq.d1.setTranslationY(0.0f);
                }
                lq.d1.setVisibility(8);
                lq.d1.setTransitioning(false);
                lq.s1 = null;
                C0667x1 c0667x1 = lq.k1;
                if (c0667x1 != null) {
                    c0667x1.u(lq.j1);
                    lq.j1 = null;
                    lq.k1 = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = lq.c1;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = Yp.a;
                    Op.c(actionBarOverlayLayout);
                }
                break;
            default:
                lq.s1 = null;
                lq.d1.requestLayout();
                break;
        }
    }
}
