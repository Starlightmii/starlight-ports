package com.oplus.systemui.plugins.shared.template.animator.transition;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.b) {
            case 0:
                c cVar = (c) this.c;
                ViewTreeObserver viewTreeObserver = cVar.a.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                View view = cVar.a;
                if (!view.isShown()) {
                    StringBuilder sb = new StringBuilder("handleLayoutChanged:layout.isShown false targetRect ");
                    Rect rect = cVar.e;
                    sb.append(rect);
                    o.t("Template", "LayoutTransitionHelper", sb.toString());
                    view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
                } else {
                    cVar.b.start();
                }
                break;
            default:
                u uVar = (u) this.c;
                uVar.j.getViewTreeObserver().removeOnPreDrawListener(this);
                ValueAnimator valueAnimator = uVar.k;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                break;
        }
        return true;
    }
}
