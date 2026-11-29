package com.coui.appcompat.button;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.R$attr;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;
import com.support.button.R$string;
import h4.f;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadingButton extends COUIButton {
    public int U;
    public String V;
    public String W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final String f3052a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Rect f3053b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float f3054c0;
    public final float d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f3055e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3056f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f3057g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f3058h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3059i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public AnimatorSet f3060j0;

    public COUILoadingButton(Context context) {
        this(context, null);
    }

    public static ValueAnimator m(float f2, float f10, long j, long j3, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f10);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(j3);
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        return valueAnimatorOfFloat;
    }

    public int getButtonState() {
        return this.U;
    }

    public String getLoadingText() {
        return this.W;
    }

    public boolean getShowLoadingText() {
        return this.f3056f0;
    }

    public final void k(Canvas canvas, float f2, float f10, float f11, float f12, TextPaint textPaint, int i7) {
        textPaint.setAlpha(i7);
        int iSave = canvas.save();
        canvas.clipRect(f2, 0.0f, f10, getHeight());
        canvas.drawText(this.f3052a0, f11, f12, textPaint);
        canvas.restoreToCount(iSave);
    }

    public final void l(Canvas canvas, TextPaint textPaint) {
        int i7;
        int i10;
        int i11 = this.f3058h0;
        if (getLayoutDirection() == 1) {
            i7 = this.f3059i0;
            i10 = this.f3057g0;
        } else {
            i7 = this.f3057g0;
            i10 = this.f3059i0;
        }
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float measuredWidth = (getMeasuredWidth() - this.f3055e0) / 2.0f;
        float f2 = this.f3054c0;
        float f10 = measuredWidth + f2;
        textPaint.setAlpha(i7);
        canvas.drawCircle(f10, measuredHeight, f2, textPaint);
        float f11 = 2.0f * f2;
        float f12 = this.d0;
        float f13 = f10 + f11 + f12;
        textPaint.setAlpha(i11);
        canvas.drawCircle(f13, measuredHeight, f2, textPaint);
        textPaint.setAlpha(i10);
        canvas.drawCircle(f11 + f13 + f12, measuredHeight, f2, textPaint);
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        AnimatorSet animatorSet;
        super.onAttachedToWindow();
        if (this.U != 1 || (animatorSet = this.f3060j0) == null || animatorSet.isRunning()) {
            return;
        }
        this.f3060j0.start();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.U == 1) {
            this.f3060j0.cancel();
        }
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth;
        float measuredWidth2;
        int i7;
        int i10;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        if (this.U != 1 || getPaint() == null) {
            return;
        }
        TextPaint paint = getPaint();
        int alpha = paint.getAlpha();
        int iSave = canvas2.save();
        canvas2.translate(getScrollX(), getScrollY());
        if (this.f3056f0) {
            float fMeasureText = paint.measureText(this.W);
            String str = this.f3052a0;
            float fMeasureText2 = paint.measureText(str);
            if (fMeasureText + fMeasureText2 > (getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) {
                l(canvas2, paint);
            } else {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float measuredHeight = (((getMeasuredHeight() + (fontMetrics.bottom - fontMetrics.top)) / 2.0f) - fontMetrics.bottom) - ((getPaddingBottom() - getPaddingTop()) / 2);
                int i11 = this.f3058h0;
                if (getLayoutDirection() == 1) {
                    measuredWidth = (((getMeasuredWidth() - fMeasureText) - fMeasureText2) / 2.0f) + fMeasureText2;
                    measuredWidth2 = ((getMeasuredWidth() - fMeasureText) - fMeasureText2) / 2.0f;
                    i7 = this.f3059i0;
                    i10 = this.f3057g0;
                } else {
                    measuredWidth = ((getMeasuredWidth() - fMeasureText) - fMeasureText2) / 2.0f;
                    measuredWidth2 = measuredWidth + fMeasureText;
                    i7 = this.f3057g0;
                    i10 = this.f3059i0;
                }
                float f2 = measuredWidth2;
                int i12 = i10;
                canvas2.drawText(this.W, measuredWidth - ((getPaddingEnd() - getPaddingStart()) / 2), measuredHeight, paint);
                Rect rect = this.f3053b0;
                paint.getTextBounds(str, 0, 1, rect);
                k(canvas2, f2, rect.right + f2, f2, measuredHeight, paint, i7);
                float f10 = rect.right + f2;
                paint.getTextBounds(str, 0, 2, rect);
                canvas2 = canvas;
                k(canvas2, f10, rect.right + f2, f2, measuredHeight, paint, i11);
                k(canvas2, rect.right + f2, f2 + fMeasureText2, f2, measuredHeight, paint, i12);
            }
        } else {
            l(canvas2, paint);
        }
        paint.setAlpha(alpha);
        canvas2.restoreToCount(iSave);
    }

    public void setLoadingText(String str) {
        if (str == null || !this.f3056f0) {
            return;
        }
        this.W = str;
    }

    public void setOnLoadingStateChangeListener(f fVar) {
    }

    public void setOriginalText(String str) {
        this.V = str;
    }

    public void setShowLoadingText(boolean z10) {
        this.f3056f0 = z10;
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.buttonStyle);
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.U = 0;
        this.W = "";
        this.f3053b0 = new Rect();
        this.f3057g0 = 51;
        this.f3058h0 = 51;
        this.f3059i0 = 51;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_isShowLoadingText, false);
        this.f3056f0 = z10;
        if (z10) {
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIButton_loadingText);
            this.W = string;
            if (string == null) {
                this.W = "";
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.V = getText().toString();
        this.f3052a0 = context.getString(R$string.loading_button_dots);
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_radius);
        this.f3054c0 = dimensionPixelOffset;
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_spacing);
        this.d0 = dimensionPixelOffset2;
        this.f3055e0 = (dimensionPixelOffset2 * 2.0f) + (dimensionPixelOffset * 6.0f);
    }
}
