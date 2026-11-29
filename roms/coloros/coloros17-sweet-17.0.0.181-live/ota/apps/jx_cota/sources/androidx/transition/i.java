package androidx.transition;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.f3;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2185b = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2186a;

    public i(int i7) {
        this();
        this.f2186a = i7;
    }

    public static void e(b0 b0Var) {
        int visibility = b0Var.f2153b.getVisibility();
        HashMap map = b0Var.f2152a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = b0Var.f2153b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static i0 g(b0 b0Var, b0 b0Var2) {
        i0 i0Var = new i0();
        i0Var.f2187a = false;
        i0Var.f2188b = false;
        if (b0Var != null) {
            HashMap map = b0Var.f2152a;
            if (map.containsKey("android:visibility:visibility")) {
                i0Var.f2189c = ((Integer) map.get("android:visibility:visibility")).intValue();
                i0Var.f2190e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                i0Var.f2189c = -1;
                i0Var.f2190e = null;
            }
        } else {
            i0Var.f2189c = -1;
            i0Var.f2190e = null;
        }
        if (b0Var2 != null) {
            HashMap map2 = b0Var2.f2152a;
            if (map2.containsKey("android:visibility:visibility")) {
                i0Var.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                i0Var.f2191f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                i0Var.d = -1;
                i0Var.f2191f = null;
            }
        } else {
            i0Var.d = -1;
            i0Var.f2191f = null;
        }
        if (b0Var != null && b0Var2 != null) {
            int i7 = i0Var.f2189c;
            int i10 = i0Var.d;
            if (i7 != i10 || i0Var.f2190e != i0Var.f2191f) {
                if (i7 != i10) {
                    if (i7 == 0) {
                        i0Var.f2188b = false;
                        i0Var.f2187a = true;
                        return i0Var;
                    }
                    if (i10 == 0) {
                        i0Var.f2188b = true;
                        i0Var.f2187a = true;
                        return i0Var;
                    }
                } else {
                    if (i0Var.f2191f == null) {
                        i0Var.f2188b = false;
                        i0Var.f2187a = true;
                        return i0Var;
                    }
                    if (i0Var.f2190e == null) {
                        i0Var.f2188b = true;
                        i0Var.f2187a = true;
                        return i0Var;
                    }
                }
            }
        } else {
            if (b0Var == null && i0Var.d == 0) {
                i0Var.f2188b = true;
                i0Var.f2187a = true;
                return i0Var;
            }
            if (b0Var2 == null && i0Var.f2189c == 0) {
                i0Var.f2188b = false;
                i0Var.f2187a = true;
            }
        }
        return i0Var;
    }

    @Override // androidx.transition.u
    public final void captureEndValues(b0 b0Var) {
        e(b0Var);
    }

    @Override // androidx.transition.u
    public final void captureStartValues(b0 b0Var) {
        e(b0Var);
        HashMap map = b0Var.f2152a;
        f3 f3Var = d0.f2160a;
        map.put("android:fade:transitionAlpha", Float.valueOf(b0Var.f2153b.getTransitionAlpha()));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:72:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01da  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0205  */
    /* JADX WARN: Code duplicated, block: B:83:0x0219  */
    /* JADX WARN: Code duplicated, block: B:90:0x022a  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (g(getMatchedTransitionValues(r3, false), getTransitionValues(r3, false)).f2187a != false) goto L9;
     */
    @Override // androidx.transition.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator createAnimator(android.view.ViewGroup r25, androidx.transition.b0 r26, androidx.transition.b0 r27) {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.i.createAnimator(android.view.ViewGroup, androidx.transition.b0, androidx.transition.b0):android.animation.Animator");
    }

    public final ObjectAnimator f(View view, float f2, float f10) {
        int i7 = 0;
        if (f2 == f10) {
            return null;
        }
        f3 f3Var = d0.f2160a;
        view.setTransitionAlpha(f2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, d0.f2160a, f10);
        objectAnimatorOfFloat.addListener(new h(view));
        addListener(new g(i7, view));
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.u
    public final String[] getTransitionProperties() {
        return f2185b;
    }

    @Override // androidx.transition.u
    public final boolean isTransitionRequired(b0 b0Var, b0 b0Var2) {
        if (b0Var == null && b0Var2 == null) {
            return false;
        }
        if (b0Var != null && b0Var2 != null && b0Var2.f2152a.containsKey("android:visibility:visibility") != b0Var.f2152a.containsKey("android:visibility:visibility")) {
            return false;
        }
        i0 i0VarG = g(b0Var, b0Var2);
        if (i0VarG.f2187a) {
            return i0VarG.f2189c == 0 || i0VarG.d == 0;
        }
        return false;
    }

    public i() {
        this.f2186a = 3;
    }
}
