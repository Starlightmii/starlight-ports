package com.oplus.systemui.plugins.shared.template.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0388n1;
import com.oplus.systemui.plugins.shared.data.media.model.w;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.N;
import com.oplus.systemui.plugins.shared.template.component.module.s;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomProgressBarView extends LinearLayout {
    public static final /* synthetic */ int m = 0;
    public final ProgressBarSubView b;
    public final CustomLottieView c;
    public final ConstraintLayout d;
    public final C0388n1 e;
    public int f;
    public int g;
    public float h;
    public ValueAnimator i;
    public int j;
    public l k;
    public String l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomProgressBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static s b(s sVar, int i) {
        return new s(sVar.a, i, sVar.c, sVar.d, sVar.e, sVar.f, sVar.g, sVar.h, sVar.i, sVar.j, sVar.k, sVar.l, sVar.m, sVar.n, sVar.o, sVar.p, sVar.q);
    }

    public static String c(s sVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(sVar.k);
        sb.append('|');
        sb.append(sVar.l);
        sb.append('|');
        Iterator it = sVar.g.iterator();
        while (it.hasNext()) {
            sb.append(((N) it.next()).a);
            sb.append(',');
        }
        sb.append('|');
        Iterator it2 = sVar.h.iterator();
        while (it2.hasNext()) {
            sb.append(((M) it2.next()).a);
            sb.append(',');
        }
        return sb.toString();
    }

    public final void a() {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ProgressBarSubView progressBarSubView = this.b;
        ProgressBarSubView progressBarSubView2 = null;
        if (progressBarSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView = null;
        }
        progressBarSubView.setProgressValueAnimating(false);
        ProgressBarSubView progressBarSubView3 = this.b;
        if (progressBarSubView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            progressBarSubView2 = progressBarSubView3;
        }
        progressBarSubView2.b();
    }

    public final void d(s model, boolean z) {
        ProgressBarSubView progressBarSubView;
        Intrinsics.checkNotNullParameter(model, "progressData");
        ProgressBarSubView progressBarSubView2 = this.b;
        if (progressBarSubView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView2 = null;
        }
        int i = this.f;
        Intrinsics.checkNotNullParameter(model, "model");
        progressBarSubView2.setProgressBarViewData(new o(model.a, model.b, model.c, i, model.e, model.f, model.g, model.h, model.j, model.k, model.m, model.n, model.l, model.p, model.q));
        if (z) {
            ProgressBarSubView progressBarSubView3 = this.b;
            if (progressBarSubView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                progressBarSubView = null;
            } else {
                progressBarSubView = progressBarSubView3;
            }
            int i2 = model.b;
            progressBarSubView.e(i2, i2);
        }
        this.l = c(model);
    }

    public final int getCurrentProgress() {
        return this.g;
    }

    public final float getProgressBarFraction() {
        return this.h;
    }

    public final CustomLottieView getTrackerIconView() {
        CustomLottieView customLottieView = this.c;
        if (customLottieView != null) {
            return customLottieView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0388n1 c0388n1 = this.e;
        if (c0388n1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracker");
            c0388n1 = null;
        }
        ((ProgressBarSubView) c0388n1.c).removeCallbacks((com.oplus.systemui.plugins.seedling.data.interactor.a) c0388n1.f);
        super.onDetachedFromWindow();
    }

    public final void setCanStartAnimation(boolean z) {
        ProgressBarSubView progressBarSubView = this.b;
        if (progressBarSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView = null;
        }
        progressBarSubView.G = z;
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = progressBarSubView.c();
        if (cVarC != null) {
            cVarC.e = z;
        }
    }

    public final void setCurProgress(int i) {
        this.g = i;
    }

    public final void setIndeterminateColor(int i) {
    }

    public final void setOnBottomLabelVisibilityChangedListener(Function0<Unit> function0) {
        ProgressBarSubView progressBarSubView = this.b;
        if (progressBarSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView = null;
        }
        progressBarSubView.setOnBottomLabelVisibilityChangedListener(function0);
    }

    public final void setOnProgressListener(l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    public final void setProgressHorizontalInset(int i) throws Throwable {
        ProgressBarSubView progressBarSubView = this.b;
        if (progressBarSubView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView = null;
        }
        progressBarSubView.setProgressHorizontalInset(i);
    }

    public final void setProgressMax(int i) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomProgressBarView(Context context, AttributeSet attributeSet, int i) {
        ProgressBarSubView progressBarSubView = null;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(R.layout.normal_progress_view, (ViewGroup) this, true);
        this.d = (ConstraintLayout) findViewById(R.id.root_progress_layout);
        this.b = (ProgressBarSubView) findViewById(R.id.progressBarSub);
        this.c = (CustomLottieView) findViewById(R.id.tracker_icon_sub);
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootProgressLayout");
            constraintLayout = null;
        }
        ProgressBarSubView progressBarSubView2 = this.b;
        if (progressBarSubView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView2 = null;
        }
        CustomLottieView customLottieView = this.c;
        if (customLottieView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
            customLottieView = null;
        }
        this.e = new C0388n1(this, constraintLayout, progressBarSubView2, customLottieView);
        setOrientation(1);
        ProgressBarSubView progressBarSubView3 = this.b;
        if (progressBarSubView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBarSubView3 = null;
        }
        progressBarSubView3.setOnProgressListener(new com.oplus.systemui.plugins.baseservice.common.d(21, this));
        ProgressBarSubView progressBarSubView4 = this.b;
        if (progressBarSubView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            progressBarSubView = progressBarSubView4;
        }
        progressBarSubView.setOnProgressBandLayoutChangedListener(new w(8, this));
    }
}
