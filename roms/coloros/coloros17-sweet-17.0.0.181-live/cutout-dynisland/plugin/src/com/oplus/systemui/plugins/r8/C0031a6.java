package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0031a6 extends AbstractC0383mo {
    public static final String[] D = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final W5 E = new W5(PointF.class, "topLeft", 0);
    public static final W5 F = new W5(PointF.class, "bottomRight", 1);
    public static final W5 G = new W5(PointF.class, "bottomRight", 2);
    public static final W5 H = new W5(PointF.class, "topLeft", 3);
    public static final W5 I = new W5(PointF.class, "position", 4);

    public static void J(C0578to c0578to) {
        View view = c0578to.b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = c0578to.a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", c0578to.b.getParent());
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void c(C0578to c0578to) {
        J(c0578to);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void f(C0578to c0578to) {
        J(c0578to);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final Animator j(ViewGroup viewGroup, C0578to c0578to, C0578to c0578to2) {
        int i;
        C0031a6 c0031a6;
        Animator animatorA;
        if (c0578to == null || c0578to2 == null) {
            return null;
        }
        HashMap map = c0578to.a;
        HashMap map2 = c0578to2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        if (i <= 0) {
            return null;
        }
        W5 w5 = AbstractC0636vq.a;
        View view = c0578to2.b;
        view.setLeftTopRightBottom(i2, i4, i6, i8);
        if (i != 2) {
            c0031a6 = this;
            if (i2 == i3 && i4 == i5) {
                c0031a6.y.getClass();
                animatorA = AbstractC0320kh.a(view, G, C0730z8.m(i6, i8, i7, i9));
            } else {
                c0031a6.y.getClass();
                animatorA = AbstractC0320kh.a(view, H, C0730z8.m(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            c0031a6 = this;
            c0031a6.y.getClass();
            animatorA = AbstractC0320kh.a(view, I, C0730z8.m(i2, i4, i3, i5));
        } else {
            c0031a6 = this;
            Z5 z5 = new Z5(view);
            c0031a6.y.getClass();
            ObjectAnimator objectAnimatorA = AbstractC0320kh.a(z5, E, C0730z8.m(i2, i4, i3, i5));
            c0031a6.y.getClass();
            ObjectAnimator objectAnimatorA2 = AbstractC0320kh.a(z5, F, C0730z8.m(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
            animatorSet.addListener(new X5(z5));
            animatorA = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            AbstractC0134dq.b(viewGroup4, true);
            c0031a6.p().a(new Y5(viewGroup4));
        }
        return animatorA;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final String[] r() {
        return D;
    }
}
