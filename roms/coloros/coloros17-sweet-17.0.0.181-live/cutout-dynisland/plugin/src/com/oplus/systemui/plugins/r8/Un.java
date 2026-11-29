package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator$DeformAnchor;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Un extends Vn {
    public static final boolean g = Log.isLoggable("OlivelinkDefaultParam", 3);
    public final Context d;
    public S6 e;
    public Yn f;

    public Un(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.b = COUITouchMotionAnimator$DeformAnchor.b;
        this.d = mContext;
    }

    public final void b(C0108d c0108d, int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int i5;
        P3 p3 = S6.l;
        S6 s6 = T6.a;
        Intrinsics.checkNotNullParameter(p3, "<this>");
        S6 s7 = T6.a;
        C0730z8 c0730z8 = Yn.m;
        Yn yn = Zn.a;
        Intrinsics.checkNotNullParameter(c0730z8, "<this>");
        Yn yn2 = Zn.a;
        C0730z8 c0730z9 = Bi.h;
        Bi bi = Ci.a;
        Intrinsics.checkNotNullParameter(c0730z9, "<this>");
        if (c0108d != null) {
            float f = s7.a;
            DragDirection iolDragDirection = s7.b;
            float f2 = s7.c;
            float f3 = s7.d;
            float f4 = s7.e;
            int i6 = s7.f;
            int i7 = s7.g;
            float f5 = s7.h;
            float f6 = s7.i;
            float f7 = s7.j;
            float f8 = s7.k;
            z = true;
            Intrinsics.checkNotNullParameter(iolDragDirection, "iolDragDirection");
            this.e = new S6(f, iolDragDirection, f2, f3, f4, i6, i7, f5, f6, f7, f8);
            float f9 = yn2.a;
            float f10 = yn2.b;
            float f11 = yn2.c;
            float f12 = yn2.d;
            C0493qm iolDragSpring = yn2.e;
            C0493qm iolHandUpSpring = yn2.f;
            C0493qm iolHandUpSpringLargeArea = yn2.g;
            float f13 = yn2.h;
            int i8 = yn2.i;
            int i9 = yn2.j;
            C0195g3 iolHandUpAreaBezier = yn2.k;
            boolean z2 = yn2.l;
            Intrinsics.checkNotNullParameter(iolDragSpring, "iolDragSpring");
            Intrinsics.checkNotNullParameter(iolHandUpSpring, "iolHandUpSpring");
            Intrinsics.checkNotNullParameter(iolHandUpSpringLargeArea, "iolHandUpSpringLargeArea");
            Intrinsics.checkNotNullParameter(iolHandUpAreaBezier, "iolHandUpAreaBezier");
            this.f = new Yn(f9, f10, f11, f12, iolDragSpring, iolHandUpSpring, iolHandUpSpringLargeArea, f13, i8, i9, iolHandUpAreaBezier, z2);
        } else {
            z = true;
            this.e = null;
            this.f = null;
        }
        COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = COUITouchMotionAnimator$DeformAnchor.b;
        Context ctx = this.d;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (c0108d != null) {
            Yn ynD = d();
            S6 s6C = c();
            int i10 = c0108d.b;
            if ((i10 & 1) != 0) {
                s6C.a = 0.0f;
            } else {
                if ((i10 & 2) != 0) {
                    s6C.a = 0.0f;
                }
                if ((i10 & 4) != 0) {
                    s6C.a = 0.0f;
                }
            }
            if ((i10 & 8) != 0) {
                s6C.c = 0.0f;
            }
            if ((i10 & 16) != 0) {
                s6C.d = 0.0f;
            }
            if ((65536 & i10) != 0) {
                this.b = cOUITouchMotionAnimator$DeformAnchor;
                this.c = z;
            }
            if ((i10 & 32) != 0) {
                Intrinsics.checkNotNullExpressionValue(null, "getDragDirection(...)");
                s6C.getClass();
                Intrinsics.checkNotNullParameter(null, "value");
                s6C.b = null;
            }
            int i11 = c0108d.b;
            if ((i11 & 16384) != 0 || (i4 = i11 & 4096) != 0 || (i5 = i11 & 128) != 0 || i4 != 0 || i5 != 0 || i5 != 0 || i4 != 0) {
                ynD.c = Hc.w(ctx);
            }
            int i12 = c0108d.b;
            int i13 = i12 & 2048;
            if (i13 != 0 || (i3 = i12 & 512) != 0 || i3 != 0 || i13 != 0) {
                ynD.a = Hc.w(ctx);
            }
            int i14 = c0108d.b;
            if ((i14 & 8192) != 0) {
                ynD.b = 0.0f;
            }
            if ((32768 & i14) != 0) {
                ynD.d = 0.0f;
            }
            if ((i14 & 1024) != 0) {
                Rect rect = new Rect((Rect) c0108d.c);
                Intrinsics.checkNotNullExpressionValue(rect, "getDragEffectBounds(...)");
                this.a = rect.isEmpty() ? null : rect;
            }
        }
        if (g) {
            Log.d("OlivelinkDefaultParam", "configureParams tier = " + d().getClass().getSimpleName() + " w = " + i + " h = " + i2 + ", mCommonOverride = " + this.e + ", mTierOverride = " + this.f);
        }
    }

    public final S6 c() {
        S6 s6 = this.e;
        if (s6 != null) {
            return s6;
        }
        P3 p3 = S6.l;
        S6 s7 = T6.a;
        Intrinsics.checkNotNullParameter(p3, "<this>");
        return T6.a;
    }

    public final Yn d() {
        Yn yn = this.f;
        if (yn != null) {
            return yn;
        }
        C0730z8 c0730z8 = Yn.m;
        Yn yn2 = Zn.a;
        Intrinsics.checkNotNullParameter(c0730z8, "<this>");
        return Zn.a;
    }
}
