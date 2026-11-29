package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0807p implements com.oplus.systemui.plugins.seedling.common.transition.e {
    public static final Size i = new Size(55, 20);
    public static final float j = 15.0f;
    public final View a;
    public final View b;
    public final ViewGroup c;
    public final InterfaceC0206ge d;
    public final int[] e;
    public final Drawable f;
    public final View g;
    public final com.oplus.systemui.plugins.seedling.common.transition.t h;

    public C0807p(View ghostedView, View capsuleView) {
        Drawable background;
        Intrinsics.checkNotNullParameter(ghostedView, "ghostedView");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        this.a = ghostedView;
        this.b = capsuleView;
        Intrinsics.checkNotNull(capsuleView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.c = (ViewGroup) capsuleView;
        this.d = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(5, this));
        this.e = new int[2];
        View view = null;
        if (ghostedView.getBackground() == null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(ghostedView);
            while (true) {
                if (linkedList.isEmpty()) {
                    background = null;
                    break;
                }
                Object objRemoveFirst = linkedList.removeFirst();
                Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "removeFirst(...)");
                View view2 = (View) objRemoveFirst;
                if (view2.getBackground() != null) {
                    background = view2.getBackground();
                    break;
                } else if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        linkedList.add(viewGroup.getChildAt(i2));
                    }
                }
            }
        } else {
            background = ghostedView.getBackground();
        }
        this.f = background;
        View view3 = this.b;
        if (view3.getParent() instanceof ViewGroup) {
            ViewParent parent = this.b.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) parent;
            for (int childCount2 = viewGroup2.getChildCount() - 1; -1 < childCount2; childCount2--) {
                View childAt = viewGroup2.getChildAt(childCount2);
                if (!Intrinsics.areEqual(childAt, view3) && childAt.getVisibility() == 0) {
                    view = childAt;
                    break;
                }
            }
        }
        this.g = view;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fA = com.oplus.systemui.plugins.seedling.util.c.a(context, j);
        com.oplus.systemui.plugins.seedling.common.transition.t tVar = new com.oplus.systemui.plugins.seedling.common.transition.t(0, 0, 0, 0, fA, fA, 207);
        this.h = tVar;
        View view4 = this.a;
        int[] iArr = this.e;
        view4.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        Insets insets = (Insets) this.d.getValue();
        Context context2 = view4.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Size size = i;
        int iA = com.oplus.systemui.plugins.seedling.util.c.a(context2, size.getWidth());
        Context context3 = view4.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iA2 = com.oplus.systemui.plugins.seedling.util.c.a(context3, size.getHeight());
        float f = 2;
        int scaleX = i3 + ((int) ((view4.getScaleX() * view4.getWidth()) / f));
        int scaleY = i4 + ((int) ((view4.getScaleY() * view4.getHeight()) / f));
        int i5 = iA / 2;
        tVar.c = (scaleX - i5) + insets.left;
        tVar.d = (scaleX + i5) - insets.right;
        int i6 = iA2 / 2;
        tVar.a = (scaleY - i6) + insets.top;
        tVar.b = (scaleY + i6) - insets.bottom;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void a() {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleLaunchAnimatorController", "onLaunchAnimationCancelled, otherCapsuleView: " + this.g);
        if (com.oplus.systemui.plugins.seedling.statemachine.i.a.a.j == AnimatorSceneType.SINGLE_CAPSULE_TO_APP) {
            com.oplus.systemui.plugins.seedling.statemachine.i.d();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void b() {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleLaunchAnimatorController", "onLaunchAnimationEnd, otherCapsuleView: " + this.g);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void c() {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleLaunchAnimatorController", "onLaunchAnimationStart, otherCapsuleView: " + this.g);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final com.oplus.systemui.plugins.seedling.common.transition.t d() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final ViewGroup e() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void f(boolean z) {
        com.heytap.log.a.u("onIntentStarted, willAnimate: ", "Capsule", "CapsuleLaunchAnimatorController", z);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void g(com.oplus.systemui.plugins.seedling.common.transition.t state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final boolean h() {
        return true;
    }
}
