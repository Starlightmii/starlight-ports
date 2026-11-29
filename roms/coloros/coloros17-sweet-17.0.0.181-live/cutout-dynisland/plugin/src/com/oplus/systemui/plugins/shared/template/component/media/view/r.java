package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0789x;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final String a;
    public final LiveAlertTextView b;
    public final LiveAlertTextView c;
    public ValueAnimator d;
    public String e;
    public LiveAlertTextView f;
    public boolean g;

    public r(String tag, LiveAlertTextView aTextView, LiveAlertTextView bTextView) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(aTextView, "aTextView");
        Intrinsics.checkNotNullParameter(bTextView, "bTextView");
        this.a = tag;
        this.b = aTextView;
        this.c = bTextView;
    }

    public static void e(LiveAlertTextView liveAlertTextView, boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaTextSwitcher", AbstractC0517rj.j("updateLayoutParams ", z), null, 8);
        ViewGroup.LayoutParams layoutParams = liveAlertTextView.getLayoutParams();
        if (layoutParams != null) {
            int i = z ? -2 : -1;
            if (layoutParams.width != i) {
                layoutParams.width = i;
                liveAlertTextView.setLayoutParams(layoutParams);
            }
        }
    }

    public final void a() {
        int i = 8;
        if (this.g) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaTextSwitcher", com.heytap.log.a.j(new StringBuilder(), this.a, " cannot marqueeStart, block!!"), null, 8);
            return;
        }
        LiveAlertTextView liveAlertTextView = this.f;
        if (liveAlertTextView != null) {
            com.oplus.systemui.plugins.seedling.data.interactor.a runnable = new com.oplus.systemui.plugins.seedling.data.interactor.a(i, liveAlertTextView);
            Handler handler = com.oplus.systemui.plugins.common.util.n.a;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            com.oplus.systemui.plugins.common.util.n.a.postDelayed(runnable, 0L);
        }
    }

    public final void b(boolean z) {
        if (this.g != z) {
            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaTextSwitcher", this.a + " setBlock " + z, null, 8);
            this.g = z;
            if (!z) {
                a();
                return;
            }
            LiveAlertTextView liveAlertTextView = this.b;
            if (liveAlertTextView.isSelected()) {
                liveAlertTextView.setSelected(false);
            }
            LiveAlertTextView liveAlertTextView2 = this.c;
            if (liveAlertTextView2.isSelected()) {
                liveAlertTextView2.setSelected(false);
            }
        }
    }

    public final void c(String str, boolean z) {
        int i = 1;
        int i2 = 2;
        LiveAlertTextView liveAlertTextView = this.b;
        int visibility = liveAlertTextView.getVisibility();
        LiveAlertTextView liveAlertTextView2 = this.c;
        Pair pair = visibility == 0 ? new Pair(liveAlertTextView, liveAlertTextView2) : new Pair(liveAlertTextView2, liveAlertTextView);
        LiveAlertTextView liveAlertTextView3 = (LiveAlertTextView) pair.a();
        LiveAlertTextView liveAlertTextView4 = (LiveAlertTextView) pair.b();
        if (z) {
            this.e = null;
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            ValueAnimator valueAnimator3 = this.d;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            this.d = null;
            liveAlertTextView3.setText(str);
            liveAlertTextView3.setAlpha(1.0f);
            liveAlertTextView3.setVisibility(0);
            liveAlertTextView4.setAlpha(0.0f);
            liveAlertTextView4.setVisibility(4);
            this.f = liveAlertTextView3;
            return;
        }
        ValueAnimator valueAnimator4 = this.d;
        if (valueAnimator4 != null && valueAnimator4.isRunning()) {
            LiveAlertTextView liveAlertTextView5 = this.f;
            if (Intrinsics.areEqual(liveAlertTextView5 != null ? liveAlertTextView5.getText() : null, str)) {
                str = null;
            }
            this.e = str;
            return;
        }
        LiveAlertTextView liveAlertTextView6 = this.f;
        if (liveAlertTextView6 != null && liveAlertTextView6.getVisibility() == 0) {
            LiveAlertTextView liveAlertTextView7 = this.f;
            if (Intrinsics.areEqual(liveAlertTextView7 != null ? liveAlertTextView7.getText() : null, str)) {
                return;
            }
        }
        Object parent = liveAlertTextView3.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null || !view.isShown() || this.g) {
            this.f = liveAlertTextView3;
            liveAlertTextView3.setText(str);
            a();
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaTextSwitcher", com.heytap.log.a.k(new StringBuilder(), this.a, " updateTextAndStartAnimation text=", str), null, 8);
        if (liveAlertTextView.isSelected()) {
            liveAlertTextView.setSelected(false);
        }
        if (liveAlertTextView2.isSelected()) {
            liveAlertTextView2.setSelected(false);
        }
        liveAlertTextView4.setText(str);
        this.f = liveAlertTextView4;
        com.oplus.systemui.plugins.shared.data.media.model.w wVar = new com.oplus.systemui.plugins.shared.data.media.model.w(i2, this);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new C0057b4(2));
        valueAnimatorOfFloat.addListener(new C0789x(liveAlertTextView3, liveAlertTextView4, this, wVar, 1));
        valueAnimatorOfFloat.addUpdateListener(new com.oplus.systemui.plugins.seedling.util.k(i, liveAlertTextView3, liveAlertTextView4));
        this.d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void d(boolean z) {
        e(this.b, z);
        e(this.c, z);
    }
}
