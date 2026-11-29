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
    public final EffectiveAnimationView f3636a;

    public COUILottieLoadingView(Context context) {
        this(context, null);
    }

    public final void a() {
        EffectiveAnimationView effectiveAnimationView = this.f3636a;
        if (effectiveAnimationView != null && getVisibility() == 0 && getWindowVisibility() == 0) {
            effectiveAnimationView.f5122p.add(com.oplus.anim.q.f5222f);
            effectiveAnimationView.j.m();
        }
    }

    public EffectiveAnimationView getLoadingView() {
        return this.f3636a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.f3636a;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.j;
            if (iVar.i()) {
                effectiveAnimationView.f5120n = false;
                iVar.j();
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (getVisibility() == 0) {
            a();
            return;
        }
        EffectiveAnimationView effectiveAnimationView = this.f3636a;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.j;
            if (iVar.i()) {
                effectiveAnimationView.f5120n = false;
                iVar.j();
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (i7 == 0) {
            a();
            return;
        }
        EffectiveAnimationView effectiveAnimationView = this.f3636a;
        if (effectiveAnimationView != null) {
            com.oplus.anim.i iVar = effectiveAnimationView.j;
            if (iVar.i()) {
                effectiveAnimationView.f5120n = false;
                iVar.j();
            }
        }
    }

    public COUILottieLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLottieLoadingViewStyle);
    }

    public COUILottieLoadingView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILottieLoadingView, i7, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILottieLoadingView_couiLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_lottie_loading_view_large_width));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILottieLoadingView_couiLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_lottie_loading_view_large_height));
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUILottieLoadingView_couiLottieLoadingJsonName);
        string = string == null ? getResources().getString(R$string.coui_lottie_loading_large_json) : string;
        typedArrayObtainStyledAttributes.recycle();
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(context);
        this.f3636a = effectiveAnimationView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize2);
        layoutParams.gravity = 17;
        effectiveAnimationView.setLayoutParams(layoutParams);
        effectiveAnimationView.setRepeatCount(-1);
        effectiveAnimationView.setAnimation(string);
        addView(effectiveAnimationView);
    }
}
