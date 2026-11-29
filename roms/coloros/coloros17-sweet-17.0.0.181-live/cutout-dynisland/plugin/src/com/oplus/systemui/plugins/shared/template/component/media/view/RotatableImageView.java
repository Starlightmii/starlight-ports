package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.E5;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Q4;
import com.oplus.systemui.plugins.shared.template.section.media.m1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class RotatableImageView extends E5 {
    public static final /* synthetic */ int v = 0;
    public String i;
    public final float j;
    public AnimatorSet k;
    public Bitmap l;
    public boolean m;
    public Boolean n;
    public C0086c5 o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public w t;
    public y u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotatableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = (float) Math.toRadians(0.0d);
        this.m = true;
        this.s = true;
    }

    private final boolean getCanStartAnimation() {
        w wVar;
        if (!this.m || (wVar = this.t) == null) {
            return false;
        }
        s1 s1Var = ((m1) wVar).a;
        return s1Var.v0 && s1Var.w0 && isAttachedToWindow() && isShown();
    }

    public final void f() {
        C0086c5 c0086c5 = this.o;
        if (c0086c5 != null && c0086c5.i) {
            c0086c5.c();
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        animatorSet.cancel();
    }

    public final void g() {
        String str;
        C0086c5 c0086c5;
        boolean canStartAnimation = getCanStartAnimation();
        com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", AbstractC0517rj.j("doEffect, canStartAnimation: ", getCanStartAnimation()), null, 8);
        if (this.s || !canStartAnimation || Intrinsics.areEqual(this.n, Boolean.TRUE) || (str = this.i) == null || str.length() == 0) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", "ignore doEffect, canStartAnimation:" + getCanStartAnimation() + ", needShake:" + this.n + ", rotationDirection:" + this.i, null, 8);
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", "doRotationAnimation", null, 8);
        String str2 = this.i;
        if (str2 == null || str2.length() == 0) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", "rotation not need", null, 8);
            return;
        }
        f();
        if (Intrinsics.areEqual(this.i, "rotate-l")) {
            C0253i5 c0253i5 = new C0253i5(3140.0f);
            c0253i5.a(0.5f);
            c0253i5.b(0.65f);
            c0086c5 = new C0086c5(new Pa(0.0f));
            c0086c5.z = c0253i5;
        } else {
            C0253i5 c0253i6 = new C0253i5(-3140.0f);
            c0253i6.a(0.5f);
            c0253i6.b(0.65f);
            c0086c5 = new C0086c5(new Pa(0.0f));
            c0086c5.z = c0253i6;
        }
        c0086c5.b(new Q4(9, this));
        this.o = c0086c5;
        c0086c5.p();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        Bitmap bitmap = this.l;
        if (bitmap != null) {
            a(bitmap, bitmap);
        }
        super.onDetachedFromWindow();
        if (this.n != null) {
            this.n = Boolean.TRUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zPerformClick;
        y yVar = this.u;
        if (yVar == null) {
            z = false;
        } else {
            if (motionEvent == null) {
                zPerformClick = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                com.oplus.systemui.plugins.seedling.data.interactor.a aVar = yVar.h;
                View view = yVar.a;
                if (actionMasked != 0) {
                    int i = yVar.e;
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            if (yVar.d && !yVar.g) {
                                float fAbs = Math.abs(motionEvent.getRawX() - yVar.b);
                                float fAbs2 = Math.abs(motionEvent.getRawY() - yVar.c);
                                float f = i;
                                if (fAbs > f || fAbs2 > f) {
                                    yVar.d = false;
                                    view.removeCallbacks(aVar);
                                }
                            }
                            if (yVar.g || yVar.d) {
                            }
                        } else if (actionMasked == 3) {
                            view.removeCallbacks(aVar);
                            yVar.d = false;
                            yVar.g = false;
                        }
                        zPerformClick = false;
                    } else {
                        view.removeCallbacks(aVar);
                        if (!yVar.d || yVar.g) {
                            boolean z2 = yVar.g;
                            yVar.d = false;
                            yVar.g = false;
                            zPerformClick = z2;
                        } else {
                            float fAbs3 = Math.abs(motionEvent.getRawX() - yVar.b);
                            float fAbs4 = Math.abs(motionEvent.getRawY() - yVar.c);
                            float f2 = i;
                            if (fAbs3 >= f2 || fAbs4 >= f2) {
                                boolean z3 = yVar.g;
                                yVar.d = false;
                                yVar.g = false;
                                zPerformClick = z3;
                            } else {
                                zPerformClick = view.performClick();
                            }
                        }
                    }
                } else {
                    yVar.b = motionEvent.getRawX();
                    yVar.c = motionEvent.getRawY();
                    yVar.d = true;
                    yVar.g = false;
                    view.postDelayed(aVar, yVar.f);
                }
                zPerformClick = true;
            }
            if (zPerformClick) {
                z = true;
            } else {
                z = false;
            }
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public final void setEffectBitmap(Bitmap tBitmap) {
        Intrinsics.checkNotNullParameter(tBitmap, "tBitmap");
        if (!this.r) {
            this.r = true;
            if (this.p > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.width = this.p;
                layoutParams.height = this.q;
                setLayoutParams(layoutParams);
                d(this.p / this.q, 1.0f);
            } else {
                int width = tBitmap.getWidth();
                int height = tBitmap.getHeight();
                if (width <= height) {
                    this.p = this.q;
                    d(1.0f, 1.0f);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", AbstractC0517rj.g(this.p, this.q, "resize, width:", ",height:"), null, 8);
                } else {
                    int i = (int) ((width / height) * this.q);
                    this.p = i;
                    if (i > 0) {
                        this.p = 0;
                    }
                    ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                    layoutParams2.width = this.p;
                    layoutParams2.height = this.q;
                    setLayoutParams(layoutParams2);
                    int i2 = this.q;
                    int i3 = this.p;
                    float f = i2 / i3;
                    StringBuilder sbN = com.heytap.log.a.n("resize, width:", i3, i2, ",height:", ",heightScale:");
                    sbN.append(f);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", sbN.toString(), null, 8);
                    d(1.0f, f);
                }
            }
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", AbstractC0517rj.k(com.heytap.log.a.n("setEffectBitmap bitmap width:", tBitmap.getWidth(), tBitmap.getHeight(), ",height:", "; view width:"), this.p, this.q, ",height:"), null, 8);
        Bitmap bitmap = this.l;
        if (bitmap == null) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", "setEffectBitmap first", null, 8);
            this.s = true;
            a(tBitmap, tBitmap);
            postInvalidate();
            this.l = tBitmap;
            return;
        }
        this.s = false;
        boolean canStartAnimation = getCanStartAnimation();
        com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", AbstractC0517rj.j("canStartAnimation: ", getCanStartAnimation()), null, 8);
        String str = this.i;
        if (str != null && str.length() != 0 && canStartAnimation) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", "setEffectBitmap rotation", null, 8);
            this.l = tBitmap;
            a(bitmap, tBitmap);
        } else {
            com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", AbstractC0517rj.j("setEffectBitmap not rotation or not animation; canStartAnimation:", getCanStartAnimation()), null, 8);
            a(tBitmap, tBitmap);
            postInvalidate();
            this.l = tBitmap;
        }
    }

    public final void setRotationDirection(String str) {
        this.i = str;
        if (str == null) {
            e(0.0f);
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "RotatableImageView", com.heytap.log.a.B("setRotationDirection direction is:", str), null, 8);
    }

    public final void setStateListener(w wVar) {
        this.t = wVar;
    }

    public final void setSupportPreAnimation(boolean z) {
    }

    public final void setTouchClickHelper(y yVar) {
        this.u = yVar;
    }
}
