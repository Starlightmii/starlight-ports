package com.oplus.systemui.plugins.shared.template.section.media;

import android.animation.LayoutTransition;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ Q0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                OplusLottieAnimationView oplusLottieAnimationView = (OplusLottieAnimationView) this.b;
                Object parent = oplusLottieAnimationView.getParent();
                View view2 = parent instanceof View ? (View) parent : null;
                int dimension = (int) ((T0) this.c).a.getResources().getDimension(R.dimen.media_card_top_right_icon_touch_expand_size);
                Rect rect = new Rect();
                rect.left = oplusLottieAnimationView.getLeft() - dimension;
                rect.right = oplusLottieAnimationView.getRight() + dimension;
                rect.top = oplusLottieAnimationView.getTop() - dimension;
                rect.bottom = oplusLottieAnimationView.getBottom() + dimension;
                if (view2 != null) {
                    view2.setTouchDelegate(new TouchDelegate(rect, oplusLottieAnimationView));
                }
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                View view3 = (View) this.c;
                view3.setTouchDelegate(new TouchDelegate(new Rect(0, 0, view3.getWidth(), view3.getHeight()), (OplusLottieAnimationView) this.b));
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                s1 s1Var = (s1) this.b;
                if (s1Var.F.getLayoutTransition() == null) {
                    s1Var.z("after_layout");
                    s1Var.F.setLayoutTransition((LayoutTransition) this.c);
                }
                break;
        }
    }

    public Q0(View view, OplusLottieAnimationView oplusLottieAnimationView) {
        this.a = 1;
        this.c = view;
        this.b = oplusLottieAnimationView;
    }
}
