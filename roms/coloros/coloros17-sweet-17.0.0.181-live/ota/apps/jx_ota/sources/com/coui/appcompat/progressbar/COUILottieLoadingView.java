package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$string;
import com.support.progressbar.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUILottieLoadingView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EffectiveAnimationView f4457a;

    public COUILottieLoadingView(Context context) {
        this(context, null);
    }

    public final void a() {
        EffectiveAnimationView effectiveAnimationView = this.f4457a;
        if (effectiveAnimationView != null && getVisibility() == 0 && getWindowVisibility() == 0) {
            effectiveAnimationView.e();
        }
    }

    public EffectiveAnimationView getLoadingView() {
        return this.f4457a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.f4457a;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.f7221j;
            if (iVar.i()) {
                effectiveAnimationView.f7225t = false;
                iVar.j();
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        if (getVisibility() == 0) {
            a();
            return;
        }
        EffectiveAnimationView effectiveAnimationView = this.f4457a;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.f7221j;
            if (iVar.i()) {
                effectiveAnimationView.f7225t = false;
                iVar.j();
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        if (i9 == 0) {
            a();
            return;
        }
        EffectiveAnimationView effectiveAnimationView = this.f4457a;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.f7221j;
            if (iVar.i()) {
                effectiveAnimationView.f7225t = false;
                iVar.j();
            }
        }
    }

    public COUILottieLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLottieLoadingViewStyle);
    }

    public COUILottieLoadingView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILottieLoadingView, i9, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILottieLoadingView_couiLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_lottie_loading_view_large_width));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILottieLoadingView_couiLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_lottie_loading_view_large_height));
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUILottieLoadingView_couiLottieLoadingJsonName);
        string = string == null ? getResources().getString(R$string.coui_lottie_loading_large_json) : string;
        typedArrayObtainStyledAttributes.recycle();
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(context);
        this.f4457a = effectiveAnimationView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize2);
        layoutParams.gravity = 17;
        effectiveAnimationView.setLayoutParams(layoutParams);
        effectiveAnimationView.setRepeatCount(-1);
        effectiveAnimationView.setAnimation(string);
        addView(effectiveAnimationView);
    }
}
