package com.oplus.systemui.plugins.r8;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0536sa extends AbstractC0383mo {
    public static final String[] E = {"android:visibility:visibility", "android:visibility:parent"};
    public final int D;

    public C0536sa(int i) {
        this.D = i;
    }

    public static void J(C0578to c0578to) {
        int visibility = c0578to.b.getVisibility();
        HashMap map = c0578to.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = c0578to.b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    public static float L(C0578to c0578to, float f) {
        Float f2;
        return (c0578to == null || (f2 = (Float) c0578to.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static Dq M(C0578to c0578to, C0578to c0578to2) {
        Dq dq = new Dq();
        dq.a = false;
        dq.b = false;
        if (c0578to != null) {
            HashMap map = c0578to.a;
            if (map.containsKey("android:visibility:visibility")) {
                dq.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                dq.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                dq.c = -1;
                dq.e = null;
            }
        } else {
            dq.c = -1;
            dq.e = null;
        }
        if (c0578to2 != null) {
            HashMap map2 = c0578to2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                dq.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                dq.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                dq.d = -1;
                dq.f = null;
            }
        } else {
            dq.d = -1;
            dq.f = null;
        }
        if (c0578to != null && c0578to2 != null) {
            int i = dq.c;
            int i2 = dq.d;
            if (i != i2 || dq.e != dq.f) {
                if (i != i2) {
                    if (i == 0) {
                        dq.b = false;
                        dq.a = true;
                        return dq;
                    }
                    if (i2 == 0) {
                        dq.b = true;
                        dq.a = true;
                        return dq;
                    }
                } else {
                    if (dq.f == null) {
                        dq.b = false;
                        dq.a = true;
                        return dq;
                    }
                    if (dq.e == null) {
                        dq.b = true;
                        dq.a = true;
                        return dq;
                    }
                }
            }
        } else {
            if (c0578to == null && dq.d == 0) {
                dq.b = true;
                dq.a = true;
                return dq;
            }
            if (c0578to2 == null && dq.c == 0) {
                dq.b = false;
                dq.a = true;
            }
        }
        return dq;
    }

    public final ObjectAnimator K(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        W5 w5 = AbstractC0636vq.a;
        view.setTransitionAlpha(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, AbstractC0636vq.a, f2);
        C0508ra c0508ra = new C0508ra(view);
        objectAnimatorOfFloat.addListener(c0508ra);
        p().a(c0508ra);
        return objectAnimatorOfFloat;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void c(C0578to c0578to) {
        J(c0578to);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final void f(C0578to c0578to) {
        J(c0578to);
        View view = c0578to.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            if (view.getVisibility() == 0) {
                W5 w5 = AbstractC0636vq.a;
                fValueOf = Float.valueOf(view.getTransitionAlpha());
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
        }
        c0578to.a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x01af  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ef  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (M(o(r3, false), s(r3, false)).a != false) goto L9;
     */
    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator j(android.view.ViewGroup r24, com.oplus.systemui.plugins.r8.C0578to r25, com.oplus.systemui.plugins.r8.C0578to r26) {
        /*
            Method dump skipped, instruction units count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.C0536sa.j(android.view.ViewGroup, com.oplus.systemui.plugins.r8.to, com.oplus.systemui.plugins.r8.to):android.animation.Animator");
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final String[] r() {
        return E;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0383mo
    public final boolean t(C0578to c0578to, C0578to c0578to2) {
        if (c0578to == null && c0578to2 == null) {
            return false;
        }
        if (c0578to != null && c0578to2 != null && c0578to2.a.containsKey("android:visibility:visibility") != c0578to.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        Dq dqM = M(c0578to, c0578to2);
        if (dqM.a) {
            return dqM.c == 0 || dqM.d == 0;
        }
        return false;
    }
}
