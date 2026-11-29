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
import com.support.reddot.R$attr;
import com.support.reddot.R$drawable;
import com.support.reddot.R$plurals;
import com.support.reddot.R$string;
import com.support.reddot.R$style;
import com.support.reddot.R$styleable;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import x3.b;
import z4.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIHintRedDot extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3687c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f3689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3692i;
    public final Drawable j;

    static {
        new b(2);
    }

    public COUIHintRedDot(Context context) {
        this(context, null);
    }

    public boolean getIsLaidOut() {
        return this.f3685a;
    }

    public int getPointMode() {
        return this.f3686b;
    }

    public int getPointNumber() {
        return this.f3687c;
    }

    public String getPointText() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3685a = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.f3690g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getWidth();
        rectF.bottom = getHeight();
        int i7 = this.f3687c;
        a aVar = this.f3689f;
        if (i7 == 0 || i7 < 1000) {
            aVar.b(canvas, this.f3686b, this.d, rectF);
        } else {
            aVar.b(canvas, this.f3686b, this.f3688e, rectF);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        this.f3685a = true;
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
    public final void onMeasure(int i7, int i10) {
        int iMax;
        float fMeasureText;
        int length;
        int i11 = this.f3686b;
        String str = this.d;
        a aVar = this.f3689f;
        int i12 = 0;
        if (i11 != 1) {
            TextPaint textPaint = aVar.f11066n;
            if (i11 == 2) {
                if (TextUtils.isEmpty(str)) {
                    iMax = aVar.d;
                } else if (TextUtils.isEmpty(str)) {
                    fMeasureText = (int) textPaint.measureText(str);
                    if (fMeasureText < textPaint.measureText(String.valueOf(10))) {
                        iMax = Math.max(aVar.d, aVar.f11061h);
                    } else {
                        iMax = (fMeasureText < textPaint.measureText(String.valueOf(100)) && fMeasureText < textPaint.measureText(String.valueOf(TarArchiveEntry.MILLIS_PER_SECOND))) ? Math.max(aVar.f11059f, aVar.f11061h) : Math.max(aVar.f11058e, aVar.f11061h);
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
                                iMax = Math.max(aVar.d, aVar.f11061h);
                            } else if (fMeasureText < textPaint.measureText(String.valueOf(100))) {
                                iMax = Math.max(aVar.f11058e, aVar.f11061h);
                            }
                        }
                    }
                }
            } else if (i11 == 3) {
                float fMeasureText2 = (int) textPaint.measureText(str);
                if (fMeasureText2 < textPaint.measureText(String.valueOf(10))) {
                    iMax = aVar.f11060g;
                } else {
                    iMax = (fMeasureText2 >= textPaint.measureText(String.valueOf(100)) && fMeasureText2 < textPaint.measureText(String.valueOf(TarArchiveEntry.MILLIS_PER_SECOND))) ? aVar.f11059f : aVar.f11058e;
                }
            } else if (i11 == 4) {
                iMax = aVar.j;
            } else if (i11 != 5) {
                iMax = 0;
            } else if (TextUtils.isEmpty(str)) {
                iMax = aVar.d;
            } else if (TextUtils.isEmpty(str)) {
                fMeasureText = (int) textPaint.measureText(str);
                if (fMeasureText < textPaint.measureText(String.valueOf(10))) {
                    iMax = Math.max(aVar.d, aVar.f11061h);
                } else if (fMeasureText < textPaint.measureText(String.valueOf(100))) {
                    iMax = Math.max(aVar.f11058e, aVar.f11061h);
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
                            iMax = Math.max(aVar.d, aVar.f11061h);
                        } else if (fMeasureText < textPaint.measureText(String.valueOf(100))) {
                            iMax = Math.max(aVar.f11058e, aVar.f11061h);
                        }
                    }
                }
            }
        } else {
            iMax = aVar.j;
        }
        int i13 = this.f3686b;
        aVar.getClass();
        if (i13 == 1) {
            i12 = aVar.j;
        } else if (i13 == 2 || i13 == 3) {
            i12 = aVar.f11061h;
        } else if (i13 == 4) {
            i12 = aVar.j;
        } else if (i13 == 5) {
            i12 = aVar.f11061h;
        }
        setMeasuredDimension(iMax, i12);
    }

    public void setBgColor(int i7) {
        a aVar = this.f3689f;
        aVar.f11055a = i7;
        aVar.f11067o.setColor(i7);
    }

    public void setCornerRadius(int i7) {
        this.f3689f.f11062i = i7;
    }

    public void setDotDiameter(int i7) {
        this.f3689f.j = i7;
    }

    public void setEllipsisDiameter(int i7) {
        this.f3689f.f11063k = i7;
    }

    public void setLargeWidth(int i7) {
        this.f3689f.f11059f = i7;
    }

    public void setMediumWidth(int i7) {
        this.f3689f.f11058e = i7;
    }

    public void setPointMode(int i7) {
        if (this.f3686b != i7) {
            this.f3686b = i7;
            if (i7 == 4) {
                setBackground(this.j);
            }
            requestLayout();
            int i10 = this.f3686b;
            if (i10 == 1 || i10 == 4) {
                setContentDescription(this.f3691h);
            } else if (i10 == 0) {
                setContentDescription("");
            }
        }
    }

    public void setPointNumber(int i7) {
        this.f3687c = i7;
        if (i7 != 0) {
            setPointText(String.valueOf(i7));
        } else {
            setPointText("");
        }
        if (i7 > 0) {
            StringBuilder sb = new StringBuilder(",");
            Resources resources = getResources();
            int i10 = this.f3687c;
            sb.append(resources.getQuantityString(this.f3692i, i10, Integer.valueOf(i10)));
            setContentDescription(sb.toString());
        }
    }

    public void setPointText(String str) {
        this.d = str;
        requestLayout();
    }

    public void setSmallWidth(int i7) {
        this.f3689f.d = i7;
    }

    public void setTextColor(int i7) {
        a aVar = this.f3689f;
        aVar.f11056b = i7;
        aVar.f11066n.setColor(i7);
    }

    public void setTextSize(int i7) {
        this.f3689f.f11057c = i7;
    }

    public void setViewHeight(int i7) {
        a aVar = this.f3689f;
        aVar.f11061h = i7;
        aVar.f11062i = i7 / 2;
    }

    public COUIHintRedDot(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiHintRedDotStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIHintRedDot(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$style.Widget_COUI_COUIHintRedDot;
        super(context, attributeSet, i7, i10);
        this.f3686b = 0;
        this.f3687c = 0;
        this.d = "";
        int[] iArr = R$styleable.COUIHintRedDot;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, i10);
        this.f3686b = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIHintRedDot_couiHintRedPointMode, 0);
        setPointNumber(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIHintRedDot_couiHintRedPointNum, 0));
        this.d = typedArrayObtainStyledAttributes.getString(R$styleable.COUIHintRedDot_couiHintRedPointText);
        typedArrayObtainStyledAttributes.recycle();
        this.f3689f = new a(context, attributeSet, iArr, i7, i10);
        this.f3690g = new RectF();
        this.f3691h = getResources().getString(R$string.red_dot_description);
        this.f3692i = R$plurals.red_dot_with_number_description;
        Drawable drawable = context.getResources().getDrawable(R$drawable.red_dot_stroke_circle);
        this.j = drawable;
        if (this.f3686b == 4) {
            setBackground(drawable);
        }
        this.f3688e = context.getString(R$string.red_dot_more);
    }
}
