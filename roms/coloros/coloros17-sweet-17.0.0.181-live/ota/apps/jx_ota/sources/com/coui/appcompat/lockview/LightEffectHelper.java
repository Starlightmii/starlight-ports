package com.coui.appcompat.lockview;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.view.View;
import androidx.dynamicanimation.animation.h;
import g1.g;
import g1.i;
import g1.j;

/* JADX INFO: loaded from: classes.dex */
class LightEffectHelper {
    private static final float APPEAR_SPRING_RESPONSE = 0.3f;
    private static final float DEFAULT_ALPHA_VALUE = 255.0f;
    private static final float DEFAULT_DELAY_PERCENT = 0.6f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final float DISAPPEAR_SPRING_RESPONSE = 0.6f;
    private LightEffectHelperCallback mCallback;
    private float mInnerLightAlpha;
    private i mInnerLightAnimator;
    private float mInnerLightRadius;
    private RadialGradient mInnerLightShader;
    private float mOuterLightAlpha;
    private i mOuterLightAnimator;
    private float mOuterLightRadiusEnd;
    private float mOuterLightRadiusStart;
    private RadialGradient mOuterLightShader;
    private final Matrix mRadialMatrix;
    private final View mTargetView;

    public interface LightEffectHelperCallback {
        default void onInnerLightUpdate(float f3) {
        }
    }

    public LightEffectHelper(View view) {
        this(view, 0.0f, 0.0f, null, null);
    }

    private void ensureLightEffectAnimator() {
        if (this.mInnerLightAnimator == null) {
            j jVar = new j();
            jVar.a(0.0f);
            jVar.b(0.3f);
            i iVar = new i(new h(this.mInnerLightAlpha));
            this.mInnerLightAnimator = iVar;
            iVar.x = jVar;
            final int i9 = 0;
            iVar.b(new g(this) { // from class: com.coui.appcompat.lockview.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ LightEffectHelper f3826b;

                {
                    this.f3826b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar, float f3, float f10) {
                    int i10 = i9;
                    LightEffectHelper lightEffectHelper = this.f3826b;
                    switch (i10) {
                        case 0:
                            lightEffectHelper.lambda$ensureLightEffectAnimator$0(hVar, f3, f10);
                            break;
                        default:
                            lightEffectHelper.lambda$ensureLightEffectAnimator$1(hVar, f3, f10);
                            break;
                    }
                }
            });
        }
        if (this.mOuterLightAnimator == null) {
            j jVar2 = new j();
            jVar2.a(0.0f);
            jVar2.b(0.3f);
            i iVar2 = new i(new h(this.mOuterLightAlpha));
            this.mOuterLightAnimator = iVar2;
            iVar2.x = jVar2;
            final int i10 = 1;
            iVar2.b(new g(this) { // from class: com.coui.appcompat.lockview.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ LightEffectHelper f3826b;

                {
                    this.f3826b = this;
                }

                @Override // g1.g
                public final void a(g1.h hVar, float f3, float f10) {
                    int i11 = i10;
                    LightEffectHelper lightEffectHelper = this.f3826b;
                    switch (i11) {
                        case 0:
                            lightEffectHelper.lambda$ensureLightEffectAnimator$0(hVar, f3, f10);
                            break;
                        default:
                            lightEffectHelper.lambda$ensureLightEffectAnimator$1(hVar, f3, f10);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureLightEffectAnimator$0(g1.h hVar, float f3, float f10) {
        this.mInnerLightAlpha = f3;
        LightEffectHelperCallback lightEffectHelperCallback = this.mCallback;
        if (lightEffectHelperCallback != null) {
            lightEffectHelperCallback.onInnerLightUpdate(f3);
        }
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureLightEffectAnimator$1(g1.h hVar, float f3, float f10) {
        this.mOuterLightAlpha = f3;
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void drawLightEffect(Canvas canvas, float f3, Path path, Paint paint, float f10, float f11) {
        if (paint == null || this.mInnerLightShader == null || this.mOuterLightShader == null) {
            return;
        }
        float f12 = this.mOuterLightRadiusEnd;
        float f13 = this.mOuterLightRadiusStart;
        float f14 = (((this.mOuterLightAlpha / 255.0f) * (f12 - f13)) + f13) / f12;
        this.mRadialMatrix.reset();
        this.mRadialMatrix.setScale(f14, f14, f10, f11);
        this.mOuterLightShader.setLocalMatrix(this.mRadialMatrix);
        paint.setShader(this.mOuterLightShader);
        paint.setAlpha((int) this.mOuterLightAlpha);
        paint.setBlendMode(BlendMode.LIGHTEN);
        canvas.drawPath(path, paint);
        this.mRadialMatrix.reset();
        this.mRadialMatrix.setScale(f3, f3, f10, f11);
        this.mInnerLightShader.setLocalMatrix(this.mRadialMatrix);
        paint.setShader(this.mInnerLightShader);
        paint.setAlpha((int) this.mInnerLightAlpha);
        canvas.drawCircle(f10, f11, this.mInnerLightRadius * f3, paint);
    }

    public void executeLightEffectAnimator(boolean z10) {
        ensureLightEffectAnimator();
        this.mInnerLightAnimator.k(z10 ? 255.0f : 0.0f);
        this.mOuterLightAnimator.x.b(z10 ? 0.3f : 0.6f);
        this.mOuterLightAnimator.k(z10 ? 255.0f : 0.0f);
    }

    public void setCallback(LightEffectHelperCallback lightEffectHelperCallback) {
        this.mCallback = lightEffectHelperCallback;
    }

    public void updateLightShaderConfig(float f3, float f10, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.mInnerLightRadius = f3;
        this.mOuterLightRadiusStart = 0.6f * f10;
        this.mOuterLightRadiusEnd = f10;
        this.mInnerLightShader = radialGradient;
        this.mOuterLightShader = radialGradient2;
    }

    public LightEffectHelper(View view, float f3, float f10, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.mTargetView = view;
        this.mRadialMatrix = new Matrix();
        this.mInnerLightRadius = f3;
        this.mOuterLightRadiusStart = 0.6f * f10;
        this.mOuterLightRadiusEnd = f10;
        this.mInnerLightShader = radialGradient;
        this.mOuterLightShader = radialGradient2;
    }
}
