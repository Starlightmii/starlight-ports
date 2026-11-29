package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.g3;
import androidx.core.view.h0;
import androidx.core.view.t0;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f2305a = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g3 f2306b;
    public static final g3 c;
    public static final g3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g3 f2307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g3 f2308f;

    static {
        new b(PointF.class, "boundsOrigin").f2286b = new Rect();
        f2306b = new g3(PointF.class, "topLeft", 1);
        c = new g3(PointF.class, "bottomRight", 2);
        d = new g3(PointF.class, "bottomRight", 3);
        f2307e = new g3(PointF.class, "topLeft", 4);
        f2308f = new g3(PointF.class, "position", 5);
    }

    public static void f(w wVar) {
        View view = wVar.f2330b;
        WeakHashMap weakHashMap = t0.f1408a;
        if (!h0.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = wVar.f2329a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", wVar.f2330b.getParent());
    }

    @Override // androidx.transition.p
    public final void captureEndValues(w wVar) {
        f(wVar);
    }

    @Override // androidx.transition.p
    public final void captureStartValues(w wVar) {
        f(wVar);
    }

    @Override // androidx.transition.p
    public final Animator createAnimator(ViewGroup viewGroup, w wVar, w wVar2) {
        Animator animatorOfObject;
        if (wVar == null || wVar2 == null) {
            return null;
        }
        HashMap map = wVar.f2329a;
        HashMap map2 = wVar2.f2329a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i9 = rect.left;
        int i10 = rect2.left;
        int i11 = rect.top;
        int i12 = rect2.top;
        int i13 = rect.right;
        int i14 = rect2.right;
        int i15 = rect.bottom;
        int i16 = rect2.bottom;
        int i17 = i13 - i9;
        int i18 = i15 - i11;
        int i19 = i14 - i10;
        int i20 = i16 - i12;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        int i21 = 0;
        if ((i17 != 0 && i18 != 0) || (i19 != 0 && i20 != 0)) {
            i21 = (i9 == i10 && i11 == i12) ? 0 : 1;
            if (i13 != i14 || i15 != i16) {
                i21++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i21++;
        }
        if (i21 <= 0) {
            return null;
        }
        g3 g3Var = y.f2333a;
        View view = wVar2.f2330b;
        view.setLeftTopRightBottom(i9, i11, i13, i15);
        if (i21 != 2) {
            animatorOfObject = (i9 == i10 && i11 == i12) ? ObjectAnimator.ofObject(view, d, (TypeConverter) null, getPathMotion().a(i13, i15, i14, i16)) : ObjectAnimator.ofObject(view, f2307e, (TypeConverter) null, getPathMotion().a(i9, i11, i10, i12));
        } else if (i17 == i19 && i18 == i20) {
            animatorOfObject = ObjectAnimator.ofObject(view, f2308f, (TypeConverter) null, getPathMotion().a(i9, i11, i10, i12));
        } else {
            e eVar = new e();
            eVar.f2301e = view;
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(eVar, f2306b, (TypeConverter) null, getPathMotion().a(i9, i11, i10, i12));
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(eVar, c, (TypeConverter) null, getPathMotion().a(i13, i15, i14, i16));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new c(eVar));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            viewGroup4.suppressLayout(true);
            addListener(new d(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // androidx.transition.p
    public final String[] getTransitionProperties() {
        return f2305a;
    }
}
