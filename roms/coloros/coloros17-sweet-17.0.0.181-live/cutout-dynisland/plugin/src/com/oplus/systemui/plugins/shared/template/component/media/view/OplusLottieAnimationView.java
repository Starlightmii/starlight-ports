package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.r8.C0346lf;
import com.oplus.systemui.plugins.r8.Cf;
import com.oplus.systemui.plugins.r8.Df;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class OplusLottieAnimationView extends FrameLayout implements Df, Cf {
    public static final s Companion = new s();
    private static final String TAG = "OplusLottieAnimationView";
    private AnimatorListenerAdapter animatorListener;
    private String currentKey;
    private boolean isAnimating;
    private t lottieAnimatorListener;
    private com.airbnb.lottie.a lottieView;
    private Pair<com.oplus.systemui.plugins.shared.data.media.model.q, Boolean> pendingData;
    private boolean pendingPlayWhenLoaded;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OplusLottieAnimationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAnimation(com.oplus.systemui.plugins.shared.data.media.model.q qVar, boolean z) {
        this.pendingPlayWhenLoaded = false;
        com.airbnb.lottie.a aVar = this.lottieView;
        String str = qVar.b;
        String str2 = qVar.a;
        aVar.g(str, str2);
        this.currentKey = str2;
        if (z) {
            this.pendingPlayWhenLoaded = true;
            playAnimation();
        } else {
            if (qVar.c) {
                return;
            }
            this.lottieView.setProgress(1.0f);
        }
    }

    public static /* synthetic */ void setAnimationFromJson$default(OplusLottieAnimationView oplusLottieAnimationView, com.oplus.systemui.plugins.shared.data.media.model.q qVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        oplusLottieAnimationView.setAnimationFromJson(qVar, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setImageDrawable$lambda$0(OplusLottieAnimationView oplusLottieAnimationView) {
        oplusLottieAnimationView.lottieView.a();
    }

    public final AnimatorListenerAdapter getAnimatorListener() {
        return this.animatorListener;
    }

    public final String getCurrentKey() {
        return this.currentKey;
    }

    public final com.airbnb.lottie.a getLottieView() {
        return this.lottieView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lottieView.setFailureListener(this);
        this.lottieView.p.clear();
        com.airbnb.lottie.a aVar = this.lottieView;
        C0346lf composition = aVar.getComposition();
        if (composition != null) {
            onCompositionLoaded(composition);
        }
        aVar.p.add(this);
        com.airbnb.lottie.a aVar2 = this.lottieView;
        aVar2.i.c.addListener(this.lottieAnimatorListener);
    }

    @Override // com.oplus.systemui.plugins.r8.Df
    public void onCompositionLoaded(C0346lf composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        this.lottieView.setUseCompositionFrameRate(true);
        this.lottieView.setVisibility(0);
        if (this.pendingPlayWhenLoaded) {
            this.pendingPlayWhenLoaded = false;
            if (this.lottieView.i.i() || this.lottieView.getProgress() >= 1.0f) {
                return;
            }
            com.oplus.systemui.plugins.common.util.o.d("Template", TAG, "onCompositionLoaded: retry playAnimation, view=" + this + ", currentKey=" + this.currentKey + ", progress=" + this.lottieView.getProgress(), null, 8);
            playAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lottieView.setFailureListener(null);
        this.lottieView.p.clear();
        com.airbnb.lottie.a aVar = this.lottieView;
        aVar.i.c.removeListener(this.lottieAnimatorListener);
    }

    public final void pauseAnimation() {
        com.airbnb.lottie.a aVar = this.lottieView;
        aVar.m = false;
        aVar.i.j();
    }

    public final void playAnimation() {
        if (this.lottieView.isAttachedToWindow()) {
            this.lottieView.f();
        } else {
            this.pendingPlayWhenLoaded = false;
            this.lottieView.setProgress(1.0f);
        }
    }

    public final void setAnimationFromJson(com.oplus.systemui.plugins.shared.data.media.model.q lottieIcon, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(lottieIcon, "lottieIcon");
        if (z2 && this.lottieView.i.i()) {
            this.pendingData = new Pair<>(lottieIcon, Boolean.valueOf(z));
        } else {
            applyAnimation(lottieIcon, z);
        }
    }

    public final void setAnimatorListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.animatorListener = animatorListenerAdapter;
    }

    public final void setCurrentKey(String str) {
        this.currentKey = str;
    }

    public final void setImageDrawable(Drawable drawable) {
        this.lottieView.setImageDrawable(drawable);
        com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.plugins.seedling.data.interactor.a(9, this));
    }

    public final void setLottieView(com.airbnb.lottie.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.lottieView = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OplusLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.systemui.plugins.r8.Cf
    public void onResult(Throwable result) {
        Intrinsics.checkNotNullParameter(result, "result");
        com.oplus.systemui.plugins.common.util.o.j("Template", TAG, "failed to load lottie from json view:" + this.lottieView, 8);
        this.lottieView.setVisibility(4);
    }

    public /* synthetic */ OplusLottieAnimationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lottieView = new com.airbnb.lottie.a(context);
        this.lottieAnimatorListener = new t(this);
        addView(this.lottieView);
    }
}
