package androidx.transition;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.g3;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2313b = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2314a;

    public i(int i9) {
        this();
        this.f2314a = i9;
    }

    public static void f(w wVar) {
        int visibility = wVar.f2330b.getVisibility();
        HashMap map = wVar.f2329a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = wVar.f2330b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static d0 h(w wVar, w wVar2) {
        d0 d0Var = new d0();
        d0Var.f2295a = false;
        d0Var.f2296b = false;
        if (wVar != null) {
            HashMap map = wVar.f2329a;
            if (map.containsKey("android:visibility:visibility")) {
                d0Var.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                d0Var.f2297e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                d0Var.c = -1;
                d0Var.f2297e = null;
            }
        } else {
            d0Var.c = -1;
            d0Var.f2297e = null;
        }
        if (wVar2 != null) {
            HashMap map2 = wVar2.f2329a;
            if (map2.containsKey("android:visibility:visibility")) {
                d0Var.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                d0Var.f2298f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                d0Var.d = -1;
                d0Var.f2298f = null;
            }
        } else {
            d0Var.d = -1;
            d0Var.f2298f = null;
        }
        if (wVar != null && wVar2 != null) {
            int i9 = d0Var.c;
            int i10 = d0Var.d;
            if (i9 == i10 && d0Var.f2297e == d0Var.f2298f) {
                return d0Var;
            }
            if (i9 != i10) {
                if (i9 == 0) {
                    d0Var.f2296b = false;
                    d0Var.f2295a = true;
                } else if (i10 == 0) {
                    d0Var.f2296b = true;
                    d0Var.f2295a = true;
                }
            } else if (d0Var.f2298f == null) {
                d0Var.f2296b = false;
                d0Var.f2295a = true;
            } else if (d0Var.f2297e == null) {
                d0Var.f2296b = true;
                d0Var.f2295a = true;
            }
        } else if (wVar == null && d0Var.d == 0) {
            d0Var.f2296b = true;
            d0Var.f2295a = true;
        } else if (wVar2 == null && d0Var.c == 0) {
            d0Var.f2296b = false;
            d0Var.f2295a = true;
        }
        return d0Var;
    }

    @Override // androidx.transition.p
    public final void captureEndValues(w wVar) {
        f(wVar);
    }

    @Override // androidx.transition.p
    public final void captureStartValues(w wVar) {
        f(wVar);
        HashMap map = wVar.f2329a;
        g3 g3Var = y.f2333a;
        map.put("android:fade:transitionAlpha", Float.valueOf(wVar.f2330b.getTransitionAlpha()));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:66:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:72:0x0185 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x0206  */
    /* JADX WARN: Code duplicated, block: B:89:0x021e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0223  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (h(r0.getMatchedTransitionValues(r3, false), r0.getTransitionValues(r3, false)).f2295a != false) goto L20;
     */
    @Override // androidx.transition.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator createAnimator(android.view.ViewGroup r22, androidx.transition.w r23, androidx.transition.w r24) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.i.createAnimator(android.view.ViewGroup, androidx.transition.w, androidx.transition.w):android.animation.Animator");
    }

    public final ObjectAnimator g(View view, float f3, float f10) {
        int i9 = 0;
        if (f3 == f10) {
            return null;
        }
        g3 g3Var = y.f2333a;
        view.setTransitionAlpha(f3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, y.f2333a, f10);
        objectAnimatorOfFloat.addListener(new h(view));
        addListener(new g(view, i9));
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.p
    public final String[] getTransitionProperties() {
        return f2313b;
    }

    @Override // androidx.transition.p
    public final boolean isTransitionRequired(w wVar, w wVar2) {
        if (wVar == null && wVar2 == null) {
            return false;
        }
        if (wVar != null && wVar2 != null && wVar2.f2329a.containsKey("android:visibility:visibility") != wVar.f2329a.containsKey("android:visibility:visibility")) {
            return false;
        }
        d0 d0VarH = h(wVar, wVar2);
        if (d0VarH.f2295a) {
            return d0VarH.c == 0 || d0VarH.d == 0;
        }
        return false;
    }

    public i() {
        this.f2314a = 3;
    }
}
