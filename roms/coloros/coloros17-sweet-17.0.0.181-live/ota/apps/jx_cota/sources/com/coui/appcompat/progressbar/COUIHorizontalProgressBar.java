package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIHorizontalProgressBar extends ProgressBar {
    public static final int j = Color.argb(12, 0, 0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f3561k = Color.parseColor("#FF2AD181");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f3562l = {R$attr.couiSeekBarProgressColorDisabled};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f3563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f3564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f3565c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f3566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f3568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f3569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3570i;

    public COUIHorizontalProgressBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Path path = this.f3569h;
        path.reset();
        Path path2 = this.f3568g;
        path2.reset();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        Paint paint = this.f3563a;
        ColorStateList colorStateList = this.f3564b;
        int colorForState = j;
        if (colorStateList != null) {
            colorForState = colorStateList.getColorForState(getDrawableState(), colorForState);
        }
        paint.setColor(colorForState);
        RectF rectF = this.d;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        float f2 = this.f3567f;
        Path.Direction direction = Path.Direction.CCW;
        path2.addRoundRect(rectF, f2, f2, direction);
        canvas.clipPath(path2);
        float f10 = this.f3567f;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        float progress = getProgress() / getMax();
        int layoutDirection = getLayoutDirection();
        RectF rectF2 = this.f3566e;
        if (layoutDirection == 1) {
            int iRound = Math.round((getWidth() - getPaddingRight()) - (progress * width));
            rectF2.set(iRound, getPaddingTop(), iRound + width, getHeight() - getPaddingBottom());
        } else {
            int iRound2 = Math.round(getPaddingLeft() - ((1.0f - progress) * width));
            rectF2.set(iRound2, getPaddingTop(), iRound2 + width, getHeight() - getPaddingBottom());
        }
        ColorStateList colorStateList2 = this.f3565c;
        int colorForState2 = f3561k;
        if (colorStateList2 != null) {
            colorForState2 = colorStateList2.getColorForState(getDrawableState(), colorForState2);
        }
        paint.setColor(colorForState2);
        path.addRoundRect(rectF2, this.f3567f, 0.0f, direction);
        path.op(path2, Path.Op.INTERSECT);
        canvas.drawPath(path, paint);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        int paddingTop = (i10 - getPaddingTop()) - getPaddingBottom();
        if (this.f3570i) {
            this.f3567f = paddingRight >= paddingTop ? paddingTop / 2 : paddingRight / 2;
        } else {
            this.f3567f = 0;
        }
    }

    public void setBackgroundColor(ColorStateList colorStateList) {
        this.f3564b = colorStateList;
    }

    public void setProgressColor(ColorStateList colorStateList) {
        this.f3565c = colorStateList;
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiHorizontalProgressBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$style.COUIProgressHorizontal;
        super(context, attributeSet, i7, i10);
        Paint paint = new Paint();
        this.f3563a = paint;
        this.d = new RectF();
        this.f3566e = new RectF();
        this.f3567f = Integer.MAX_VALUE;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(f3562l);
        typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalProgressBar, i7, i10);
        this.f3564b = typedArrayObtainStyledAttributes2.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarBackgroundColor);
        this.f3565c = typedArrayObtainStyledAttributes2.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarProgressColor);
        this.f3570i = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressNeedRadius, true);
        typedArrayObtainStyledAttributes2.recycle();
        paint.setDither(true);
        paint.setAntiAlias(true);
        setLayerType(1, paint);
        this.f3568g = new Path();
        this.f3569h = new Path();
    }
}
