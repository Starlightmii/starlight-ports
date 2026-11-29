package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.f3;
import i0.o0;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f2167a = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f3 f2168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f3 f2169c;
    public static final f3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f3 f2170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f3 f2171f;

    static {
        new b(PointF.class, "boundsOrigin").f2151b = new Rect();
        f2168b = new f3(PointF.class, "topLeft", 1);
        f2169c = new f3(PointF.class, "bottomRight", 2);
        d = new f3(PointF.class, "bottomRight", 3);
        f2170e = new f3(PointF.class, "topLeft", 4);
        f2171f = new f3(PointF.class, "position", 5);
    }

    public static void e(b0 b0Var) {
        View view = b0Var.f2153b;
        WeakHashMap weakHashMap = o0.f6329a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = b0Var.f2152a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", b0Var.f2153b.getParent());
    }

    @Override // androidx.transition.u
    public final void captureEndValues(b0 b0Var) {
        e(b0Var);
    }

    @Override // androidx.transition.u
    public final void captureStartValues(b0 b0Var) {
        e(b0Var);
    }

    @Override // androidx.transition.u
    public final Animator createAnimator(ViewGroup viewGroup, b0 b0Var, b0 b0Var2) {
        Animator animatorOfObject;
        if (b0Var == null || b0Var2 == null) {
            return null;
        }
        HashMap map = b0Var.f2152a;
        HashMap map2 = b0Var2.f2152a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i7 = rect.left;
        int i10 = rect2.left;
        int i11 = rect.top;
        int i12 = rect2.top;
        int i13 = rect.right;
        int i14 = rect2.right;
        int i15 = rect.bottom;
        int i16 = rect2.bottom;
        int i17 = i13 - i7;
        int i18 = i15 - i11;
        int i19 = i14 - i10;
        int i20 = i16 - i12;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        int i21 = 0;
        if ((i17 != 0 && i18 != 0) || (i19 != 0 && i20 != 0)) {
            i21 = (i7 == i10 && i11 == i12) ? 0 : 1;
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
        f3 f3Var = d0.f2160a;
        View view = b0Var2.f2153b;
        view.setLeftTopRightBottom(i7, i11, i13, i15);
        if (i21 != 2) {
            animatorOfObject = (i7 == i10 && i11 == i12) ? ObjectAnimator.ofObject(view, d, (TypeConverter) null, getPathMotion().a(i13, i15, i14, i16)) : ObjectAnimator.ofObject(view, f2170e, (TypeConverter) null, getPathMotion().a(i7, i11, i10, i12));
        } else if (i17 == i19 && i18 == i20) {
            animatorOfObject = ObjectAnimator.ofObject(view, f2171f, (TypeConverter) null, getPathMotion().a(i7, i11, i10, i12));
        } else {
            e eVar = new e();
            eVar.f2164e = view;
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(eVar, f2168b, (TypeConverter) null, getPathMotion().a(i7, i11, i10, i12));
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(eVar, f2169c, (TypeConverter) null, getPathMotion().a(i13, i15, i14, i16));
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

    @Override // androidx.transition.u
    public final String[] getTransitionProperties() {
        return f2167a;
    }
}
