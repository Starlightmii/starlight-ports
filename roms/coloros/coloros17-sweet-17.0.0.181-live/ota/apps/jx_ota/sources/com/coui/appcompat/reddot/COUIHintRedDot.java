package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.coui.appcompat.animation.b;
import com.support.reddot.R$attr;
import com.support.reddot.R$drawable;
import com.support.reddot.R$plurals;
import com.support.reddot.R$string;
import com.support.reddot.R$style;
import com.support.reddot.R$styleable;
import g2.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIHintRedDot extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4503b;
    public int c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f4505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f4506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f4509j;

    static {
        new b(2);
    }

    public COUIHintRedDot(Context context) {
        this(context, null);
    }

    public boolean getIsLaidOut() {
        return this.f4502a;
    }

    public int getPointMode() {
        return this.f4503b;
    }

    public int getPointNumber() {
        return this.c;
    }

    public String getPointText() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4502a = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.f4506g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getWidth();
        rectF.bottom = getHeight();
        int i9 = this.c;
        a aVar = this.f4505f;
        if (i9 == 0 || i9 < 1000) {
            aVar.b(canvas, this.f4503b, this.d, rectF);
        } else {
            aVar.b(canvas, this.f4503b, this.f4504e, rectF);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        this.f4502a = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[LOOP:0: B:27:0x0070->B:56:?, LOOP_END, SYNTHETIC] */
    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int iMax;
        float fMeasureText;
        int length;
        int i11 = this.f4503b;
        String str = this.d;
        a aVar = this.f4505f;
        int i12 = 0;
        if (i11 != 1) {
            TextPaint textPaint = aVar.f9075n;
            if (i11 == 2) {
                if (TextUtils.isEmpty(str)) {
                    iMax = aVar.d;
                } else if (TextUtils.isEmpty(str)) {
                    fMeasureText = (int) textPaint.measureText(str);
                    if (fMeasureText < textPaint.measureText(String.valueOf(10))) {
                        iMax = Math.max(aVar.d, aVar.f9069h);
                    } else {
                        iMax = (fMeasureText < textPaint.measureText(String.valueOf(100)) && fMeasureText < textPaint.measureText(String.valueOf(1000))) ? Math.max(aVar.f9067f, aVar.f9069h) : Math.max(aVar.f9066e, aVar.f9069h);
                    }
                } else {
                    length = str.length();
                    while (true) {
                        length--;
                        if (length >= 0) {
                            iMax = aVar.d(Integer.parseInt(str));
                        } else if (!Character.isDigit(str.charAt(length))) {
                            fMeasureText = (int) textPaint.measureText(str);
                            if (fMeasureText < textPaint.measureText(String.valueOf(10))) {
                                iMax = Math.max(aVar.d, aVar.f9069h);
                            } else if (fMeasureText < textPaint.measureText(String.valueOf(100))) {
                                iMax = Math.max(aVar.f9066e, aVar.f9069h);
                            }
                        }
                    }
                }
            } else if (i11 == 3) {
                float fMeasureText2 = (int) textPaint.measureText(str);
                if (fMeasureText2 < textPaint.measureText(String.valueOf(10))) {
                    iMax = aVar.f9068g;
                } else {
                    iMax = (fMeasureText2 >= textPaint.measureText(String.valueOf(100)) && fMeasureText2 < textPaint.measureText(String.valueOf(1000))) ? aVar.f9067f : aVar.f9066e;
                }
            } else if (i11 == 4) {
                iMax = aVar.f9071j;
            } else if (i11 != 5) {
                iMax = 0;
            } else if (TextUtils.isEmpty(str)) {
                iMax = aVar.d;
            } else if (TextUtils.isEmpty(str)) {
                fMeasureText = (int) textPaint.measureText(str);
                if (fMeasureText < textPaint.measureText(String.valueOf(10))) {
                    iMax = Math.max(aVar.d, aVar.f9069h);
                } else if (fMeasureText < textPaint.measureText(String.valueOf(100))) {
                    iMax = Math.max(aVar.f9066e, aVar.f9069h);
                }
            } else {
                length = str.length();
                while (true) {
                    length--;
                    if (length >= 0) {
                        iMax = aVar.d(Integer.parseInt(str));
                    } else if (!Character.isDigit(str.charAt(length))) {
                        fMeasureText = (int) textPaint.measureText(str);
                        if (fMeasureText < textPaint.measureText(String.valueOf(10))) {
                            iMax = Math.max(aVar.d, aVar.f9069h);
                        } else if (fMeasureText < textPaint.measureText(String.valueOf(100))) {
                            iMax = Math.max(aVar.f9066e, aVar.f9069h);
                        }
                    }
                }
            }
        } else {
            iMax = aVar.f9071j;
        }
        int i13 = this.f4503b;
        aVar.getClass();
        if (i13 == 1) {
            i12 = aVar.f9071j;
        } else if (i13 == 2 || i13 == 3) {
            i12 = aVar.f9069h;
        } else if (i13 == 4) {
            i12 = aVar.f9071j;
        } else if (i13 == 5) {
            i12 = aVar.f9069h;
        }
        setMeasuredDimension(iMax, i12);
    }

    public void setBgColor(int i9) {
        a aVar = this.f4505f;
        aVar.f9064a = i9;
        aVar.f9076o.setColor(i9);
    }

    public void setCornerRadius(int i9) {
        this.f4505f.f9070i = i9;
    }

    public void setDotDiameter(int i9) {
        this.f4505f.f9071j = i9;
    }

    public void setEllipsisDiameter(int i9) {
        this.f4505f.f9072k = i9;
    }

    public void setLargeWidth(int i9) {
        this.f4505f.f9067f = i9;
    }

    public void setMediumWidth(int i9) {
        this.f4505f.f9066e = i9;
    }

    public void setPointMode(int i9) {
        if (this.f4503b != i9) {
            this.f4503b = i9;
            if (i9 == 4) {
                setBackground(this.f4509j);
            }
            requestLayout();
            int i10 = this.f4503b;
            if (i10 == 1 || i10 == 4) {
                setContentDescription(this.f4507h);
            } else if (i10 == 0) {
                setContentDescription("");
            }
        }
    }

    public void setPointNumber(int i9) {
        this.c = i9;
        if (i9 != 0) {
            setPointText(String.valueOf(i9));
        } else {
            setPointText("");
        }
        if (i9 > 0) {
            StringBuilder sb2 = new StringBuilder(",");
            Resources resources = getResources();
            int i10 = this.c;
            sb2.append(resources.getQuantityString(this.f4508i, i10, Integer.valueOf(i10)));
            setContentDescription(sb2.toString());
        }
    }

    public void setPointText(String str) {
        this.d = str;
        requestLayout();
    }

    public void setSmallWidth(int i9) {
        this.f4505f.d = i9;
    }

    public void setTextColor(int i9) {
        a aVar = this.f4505f;
        aVar.f9065b = i9;
        aVar.f9075n.setColor(i9);
    }

    public void setTextSize(int i9) {
        this.f4505f.c = i9;
    }

    public void setViewHeight(int i9) {
        a aVar = this.f4505f;
        aVar.f9069h = i9;
        aVar.f9070i = i9 / 2;
    }

    public COUIHintRedDot(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiHintRedDotStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIHintRedDot(Context context, AttributeSet attributeSet, int i9) {
        int i10 = R$style.Widget_COUI_COUIHintRedDot;
        super(context, attributeSet, i9, i10);
        this.f4503b = 0;
        this.c = 0;
        this.d = "";
        int[] iArr = R$styleable.COUIHintRedDot;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, i10);
        this.f4503b = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIHintRedDot_couiHintRedPointMode, 0);
        setPointNumber(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIHintRedDot_couiHintRedPointNum, 0));
        this.d = typedArrayObtainStyledAttributes.getString(R$styleable.COUIHintRedDot_couiHintRedPointText);
        typedArrayObtainStyledAttributes.recycle();
        this.f4505f = new a(context, attributeSet, iArr, i9, i10);
        this.f4506g = new RectF();
        this.f4507h = getResources().getString(R$string.red_dot_description);
        this.f4508i = R$plurals.red_dot_with_number_description;
        Drawable drawable = context.getResources().getDrawable(R$drawable.red_dot_stroke_circle);
        this.f4509j = drawable;
        if (this.f4503b == 4) {
            setBackground(drawable);
        }
        this.f4504e = context.getString(R$string.red_dot_more);
    }
}
