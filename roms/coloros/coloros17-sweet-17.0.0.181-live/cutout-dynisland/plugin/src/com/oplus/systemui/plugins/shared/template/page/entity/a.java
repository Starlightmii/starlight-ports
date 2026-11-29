package com.oplus.systemui.plugins.shared.template.page.entity;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import com.oplus.systemui.plugins.shared.template.section.entity.x;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements LayoutTransition.TransitionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        DirectionAwareSeekBar directionAwareSeekBar;
        switch (this.a) {
            case 0:
                c cVar = (c) this.b;
                cVar.e.g(Boolean.FALSE);
                if (!((Boolean) ((kotlinx.coroutines.flow.p) ((C0294jj) cVar.c().b).b).getValue()).booleanValue() || cVar.i()) {
                    com.oplus.systemui.plugins.common.util.o.t("Template", "BasePage", "view: " + view + ", transitionType:" + i);
                    if (view != null) {
                        view.requestLayout();
                    }
                }
                break;
            case 1:
                ((x) this.b).h.g(Boolean.FALSE);
                break;
            default:
                s1 s1Var = (s1) this.b;
                s1Var.z("transition_end");
                if (i == 4 && view == (directionAwareSeekBar = s1Var.G) && directionAwareSeekBar.getWidth() != directionAwareSeekBar.getMeasuredWidth()) {
                    directionAwareSeekBar.requestLayout();
                    if (directionAwareSeekBar.isLaidOut() && !directionAwareSeekBar.isLayoutRequested()) {
                        s1Var.z("width_fixed");
                    } else {
                        directionAwareSeekBar.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.g(5, s1Var));
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View child, int i) {
        Animator animatorN;
        switch (this.a) {
            case 0:
                ((c) this.b).e.g(Boolean.TRUE);
                break;
            case 1:
                x xVar = (x) this.b;
                xVar.h.g(Boolean.TRUE);
                if (child != null) {
                    if (i == 2) {
                        Intrinsics.checkNotNullParameter(child, "child");
                    } else if (i == 3 && (animatorN = xVar.n(child)) != null) {
                        xVar.f.setAnimator(3, animatorN);
                    }
                }
                break;
            default:
                ((s1) this.b).z("transition_start");
                break;
        }
    }
}
