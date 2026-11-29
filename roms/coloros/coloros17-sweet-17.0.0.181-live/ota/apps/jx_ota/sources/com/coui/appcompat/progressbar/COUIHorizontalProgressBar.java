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
import com.allawn.cryptography.util.cbor.CborTagType;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIHorizontalProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f4396j = Color.argb(12, 0, 0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f4397p = Color.parseColor("#FF2AD181");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f4398r = {R$attr.couiSeekBarProgressColorDisabled};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f4400b;
    public ColorStateList c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f4401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f4403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f4404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4405i;

    public COUIHorizontalProgressBar(Context context) {
        this(context, null);
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Path path = this.f4404h;
        path.reset();
        Path path2 = this.f4403g;
        path2.reset();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        Paint paint = this.f4399a;
        ColorStateList colorStateList = this.f4400b;
        int colorForState = f4396j;
        if (colorStateList != null) {
            colorForState = colorStateList.getColorForState(getDrawableState(), colorForState);
        }
        paint.setColor(colorForState);
        RectF rectF = this.d;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        float f3 = this.f4402f;
        Path.Direction direction = Path.Direction.CCW;
        path2.addRoundRect(rectF, f3, f3, direction);
        canvas.clipPath(path2);
        float f10 = this.f4402f;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        float progress = getProgress() / getMax();
        boolean zIsLayoutRtl = isLayoutRtl();
        RectF rectF2 = this.f4401e;
        if (zIsLayoutRtl) {
            int iRound = Math.round((getWidth() - getPaddingRight()) - (progress * width));
            rectF2.set(iRound, getPaddingTop(), iRound + width, getHeight() - getPaddingBottom());
        } else {
            int iRound2 = Math.round(getPaddingLeft() - ((1.0f - progress) * width));
            rectF2.set(iRound2, getPaddingTop(), iRound2 + width, getHeight() - getPaddingBottom());
        }
        ColorStateList colorStateList2 = this.c;
        int colorForState2 = f4397p;
        if (colorStateList2 != null) {
            colorForState2 = colorStateList2.getColorForState(getDrawableState(), colorForState2);
        }
        paint.setColor(colorForState2);
        path.addRoundRect(rectF2, this.f4402f, 0.0f, direction);
        path.op(path2, Path.Op.INTERSECT);
        canvas.drawPath(path, paint);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        int paddingRight = (i9 - getPaddingRight()) - getPaddingLeft();
        int paddingTop = (i10 - getPaddingTop()) - getPaddingBottom();
        if (this.f4405i) {
            this.f4402f = paddingRight >= paddingTop ? paddingTop / 2 : paddingRight / 2;
        } else {
            this.f4402f = 0;
        }
    }

    public void setBackgroundColor(ColorStateList colorStateList) {
        this.f4400b = colorStateList;
    }

    public void setProgressColor(ColorStateList colorStateList) {
        this.c = colorStateList;
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiHorizontalProgressBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet, int i9) {
        int i10 = R$style.COUIProgressHorizontal;
        super(context, attributeSet, i9, i10);
        Paint paint = new Paint();
        this.f4399a = paint;
        this.d = new RectF();
        this.f4401e = new RectF();
        this.f4402f = CborTagType.MAX_VALUE;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(f4398r);
        typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalProgressBar, i9, i10);
        this.f4400b = typedArrayObtainStyledAttributes2.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarBackgroundColor);
        this.c = typedArrayObtainStyledAttributes2.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarProgressColor);
        this.f4405i = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressNeedRadius, true);
        typedArrayObtainStyledAttributes2.recycle();
        paint.setDither(true);
        paint.setAntiAlias(true);
        setLayerType(1, paint);
        this.f4403g = new Path();
        this.f4404h = new Path();
    }
}
