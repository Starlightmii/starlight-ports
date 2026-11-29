package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0589u7;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public final Context a;
    public final OplusLottieAnimationView b;
    public final String c;
    public boolean d;
    public View e;
    public String f;
    public int g;
    public final InterfaceC0206ge h;

    public u(Context context, OplusLottieAnimationView parentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = context;
        this.b = parentView;
        this.c = "OverLayHelper";
        this.f = "circle";
        this.g = -1;
        this.h = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(3, this));
        this.c = com.heytap.log.a.B("OverLayHelper.", Reflection.getOrCreateKotlinClass(parentView.getClass()).getSimpleName());
    }

    public final void a(boolean z) {
        if (this.d) {
            OplusLottieAnimationView oplusLottieAnimationView = this.b;
            View viewFindViewWithTag = oplusLottieAnimationView.findViewWithTag("overlay");
            com.oplus.systemui.plugins.common.util.o.d("Base", this.c, "addOverlayViewToTop=" + viewFindViewWithTag, null, 8);
            if (viewFindViewWithTag == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                View view = this.e;
                Context context = this.a;
                if (view == null) {
                    this.e = new View(context);
                } else {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(this.e);
                    }
                }
                View view2 = this.e;
                if (view2 != null) {
                    view2.setTag("overlay");
                }
                gradientDrawable.setColor(Color.parseColor("#80000000"));
                if (TextUtils.equals(this.f, "circle")) {
                    gradientDrawable.setShape(1);
                } else {
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(com.oplus.systemui.plugins.common.util.o.f(context, 27.0f));
                }
                View view3 = this.e;
                if (view3 != null) {
                    view3.setBackground(gradientDrawable);
                }
                View view4 = this.e;
                if (view4 != null) {
                    view4.setAlpha(0.0f);
                }
                C0589u7 c0589u7 = new C0589u7(-1, -1);
                c0589u7.q = 0;
                c0589u7.s = 0;
                c0589u7.h = 0;
                c0589u7.k = 0;
                oplusLottieAnimationView.addView(this.e, 0, c0589u7);
            }
            View view5 = this.e;
            if (view5 != null) {
                view5.bringToFront();
            }
        }
        e(1, z);
    }

    public final synchronized void b(boolean z) {
        try {
            com.oplus.systemui.plugins.common.util.o.d("Base", this.c, "handOverlay, initial=" + z + ", overlayType=" + this.f, null, 8);
            if (this.d) {
                if (Intrinsics.areEqual(this.f, "music")) {
                    this.b.setAlpha(0.2f);
                } else {
                    a(z);
                }
            } else if (Intrinsics.areEqual(this.f, "music")) {
                this.b.setAlpha(1.0f);
            } else {
                View viewFindViewWithTag = this.b.findViewWithTag("overlay");
                com.oplus.systemui.plugins.common.util.o.d("Base", this.c, "removeOverlayView=" + viewFindViewWithTag, null, 8);
                if (viewFindViewWithTag != null) {
                    e(0, z);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(int i) {
        if (1 == i) {
            View view = this.e;
            if (view != null) {
                view.setAlpha(0.2f);
            }
            View view2 = this.e;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else if (i == 0) {
            View view3 = this.e;
            if (view3 != null) {
                view3.setAlpha(0.0f);
            }
            View view4 = this.e;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        this.g = -1;
    }

    public final void d(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", this.c, AbstractC0517rj.j("setAodModeStyle, isAlwaysOnDisplayMode=", z), null, 8);
        this.d = z;
        b(false);
    }

    public final void e(int i, boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", this.c, AbstractC0517rj.h(i, "startOverlayAnimation="), null, 8);
        if (z && this.d) {
            c(i);
            return;
        }
        if (this.g == i) {
            return;
        }
        InterfaceC0206ge interfaceC0206ge = this.h;
        if (((ValueAnimator) interfaceC0206ge.getValue()).isRunning()) {
            ((ValueAnimator) interfaceC0206ge.getValue()).cancel();
        }
        this.g = i;
        ((ValueAnimator) interfaceC0206ge.getValue()).start();
    }
}
