package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.wrapper.graphics.HardwareRenderer;
import com.oplus.wrapper.view.ViewRootImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ b(ViewGroup viewGroup, int i) {
        this.b = i;
        this.c = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.c;
        switch (this.b) {
            case 0:
                int i = CardContainer.x;
                CardContainer cardContainer = (CardContainer) viewGroup;
                int childCount = cardContainer.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cardContainer.getChildAt(i2);
                    if ((childAt instanceof CardView) && ((CardView) childAt).e != null) {
                        int childCount2 = cardContainer.getChildCount();
                        float actualHeight = 0.0f;
                        for (int i3 = 0; i3 < childCount2; i3++) {
                            View childAt2 = cardContainer.getChildAt(i3);
                            childAt2.setTranslationY(actualHeight);
                            if (childAt2 instanceof CardView) {
                                CardView cardView = (CardView) childAt2;
                                actualHeight += cardView.getActualHeight() - cardView.getHeight();
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                C0057b4 c0057b4 = CardView.l;
                final CardView cardView2 = (CardView) viewGroup;
                ViewRootImpl viewRootImpl = new com.oplus.wrapper.view.View(cardView2).getViewRootImpl();
                if (viewRootImpl != null) {
                    viewRootImpl.registerRtFrameCallback(new HardwareRenderer.FrameDrawingCallback() { // from class: com.oplus.systemui.plugins.seedling.card.ui.view.f
                        public final void onFrameDraw(long j) {
                            C0057b4 c0057b5 = CardView.l;
                            CardView cardView3 = cardView2;
                            cardView3.post(new x(22, cardView3));
                        }
                    });
                }
                break;
        }
        return true;
    }
}
