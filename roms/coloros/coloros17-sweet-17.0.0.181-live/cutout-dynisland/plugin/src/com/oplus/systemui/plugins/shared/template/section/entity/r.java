package com.oplus.systemui.plugins.shared.template.section.entity;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.C0107cq;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements com.oplus.systemui.plugins.shared.template.animator.transition.a {
    public final /* synthetic */ s b;

    public r(s sVar) {
        this.b = sVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.transition.a
    public final void b() {
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.transition.a
    public final void c(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iWidth = rect.width();
        C0107cq c0107cq = new C0107cq(this.b.q);
        while (c0107cq.hasNext()) {
            View view = (View) c0107cq.next();
            if (view.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int marginStart = iWidth - (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
                view.setLeftTopRightBottom(marginStart - view.getWidth(), view.getTop(), marginStart, view.getBottom());
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                iWidth = marginStart - (view.getWidth() + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0));
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.transition.a
    public final void f() {
    }
}
