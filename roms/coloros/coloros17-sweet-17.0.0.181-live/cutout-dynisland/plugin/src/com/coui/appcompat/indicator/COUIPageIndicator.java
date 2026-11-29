package com.coui.appcompat.indicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.A4;
import com.oplus.systemui.plugins.r8.AbstractC0183fj;
import com.oplus.systemui.plugins.r8.AbstractC0211gj;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0586u4;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0698y4;
import com.oplus.systemui.plugins.r8.C4;
import com.oplus.systemui.plugins.r8.InterfaceC0726z4;
import java.util.Arrays;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class COUIPageIndicator extends View {
    public static final boolean p;
    public static final C0057b4 q;
    public static final ArgbEvaluator r;
    public final float[] b;
    public final C4 c;
    public int d;
    public int e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public long k;
    public final Paint l;
    public final Paint m;
    public int n;
    public String o;

    static {
        p = AbstractC0586u4.a || Log.isLoggable("COUIPageIndicator", 3);
        q = new C0057b4(0);
        r = new ArgbEvaluator();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIPageIndicator(Context context, AttributeSet attributeSet) {
        boolean z;
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(AbstractC0183fj.d);
            z = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            z = false;
        }
        int i = z ? R.style.Widget_COUI_COUIPageIndicator_Dark : R.style.Widget_COUI_COUIPageIndicator;
        super(context, attributeSet, R.attr.couiPageIndicatorStyle, i);
        this.b = new float[2];
        this.j = 0.005f;
        this.k = 0L;
        this.n = R.plurals.coui_page_indicator_description;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0211gj.a, R.attr.couiPageIndicatorStyle, i);
        this.d = typedArrayObtainStyledAttributes2.getColor(9, 0);
        this.e = typedArrayObtainStyledAttributes2.getColor(1, 0);
        this.f = typedArrayObtainStyledAttributes2.getDimension(4, 0.0f);
        this.g = typedArrayObtainStyledAttributes2.getDimension(5, 0.0f);
        this.h = typedArrayObtainStyledAttributes2.getDimension(6, 0.0f);
        this.i = typedArrayObtainStyledAttributes2.getDimension(7, 0.0f);
        typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        this.c = new C4(this, this);
        Paint paint = new Paint(1);
        this.l = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.m = paint2;
        paint2.setColor(this.d);
        setFocusable(false);
    }

    public final void a(float f, int i) {
        C4 c4 = this.c;
        c4.getClass();
        AbstractC0586u4.b("setCurrentPosition: position: " + i + " offset: " + f + " animate: false", p);
        c4.a(f, i);
        invalidate();
    }

    @Override // android.view.View
    public final boolean callOnClick() {
        invalidate();
        return super.callOnClick();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        String string = getResources().getString(R.string.indicator_content_description);
        if (!TextUtils.isEmpty(this.o)) {
            string = this.o;
        }
        sb.append(string);
        sb.append(", ");
        int i = this.c.x + 1;
        sb.append(getResources().getQuantityString(this.n, i, Integer.valueOf(i), Integer.valueOf(this.c.a.size()), Integer.valueOf(this.c.a.size())));
        sb.append(", ");
        sb.append(getResources().getString(R.string.indicator_content_end));
        return sb.toString();
    }

    public int getDotsCount() {
        return this.c.p;
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        C4 c4 = this.c;
        c4.getClass();
        canvas.save();
        Matrix matrix = c4.m;
        matrix.reset();
        COUIPageIndicator cOUIPageIndicator = c4.y;
        boolean zIsLayoutRtl = cOUIPageIndicator.isLayoutRtl();
        float[] fArr = c4.d;
        if (zIsLayoutRtl) {
            matrix.setTranslate(fArr[0] - c4.t, 0.0f);
            float f = fArr[0];
            matrix.postRotate(180.0f, ((fArr[1] - f) / 2.0f) + f, cOUIPageIndicator.f / 2.0f);
        } else {
            matrix.setTranslate((-fArr[0]) + c4.t, 0.0f);
        }
        canvas.setMatrix(matrix);
        matrix.invert(c4.n);
        String str = "draw rect bounds = " + Arrays.toString(fArr) + " horizontalOffset = " + c4.t;
        boolean z = p;
        AbstractC0586u4.b(str, z);
        LinkedList<A4> linkedList = c4.a;
        for (A4 a4 : linkedList) {
            int iIndexOf = linkedList.indexOf(a4);
            if (c4.r == 0.0f || (iIndexOf != (i = c4.q) && iIndexOf - 1 != i)) {
                float f2 = a4.d;
                float f3 = a4.c;
                if (f2 + f3 >= fArr[0] && f2 - f3 <= fArr[1]) {
                    StringBuilder sbL = AbstractC0517rj.l(iIndexOf, "drawDots: dot index = ", " dot radius = ");
                    sbL.append(a4.c);
                    sbL.append(" dot location = (");
                    sbL.append(a4.d);
                    sbL.append(", ");
                    sbL.append(a4.e);
                    sbL.append(") left = ");
                    sbL.append(fArr[0]);
                    sbL.append(" right = ");
                    sbL.append(fArr[1]);
                    AbstractC0586u4.b(sbL.toString(), z);
                    if (iIndexOf == c4.q) {
                        a4.a = cOUIPageIndicator.d;
                    } else {
                        a4.a = cOUIPageIndicator.e;
                    }
                    Paint paint = cOUIPageIndicator.l;
                    paint.setColor(a4.a);
                    float f4 = a4.d;
                    float f5 = a4.c;
                    float f6 = a4.e;
                    canvas.drawOval(f4 - f5, f6 - f5, f4 + f5, f6 + f5, paint);
                }
            }
        }
        float f7 = c4.r;
        if (f7 != 0.0f) {
            float f8 = f7 <= 0.05f ? f7 / 0.05f : f7 >= 0.95f ? (1.0f - f7) / 0.05f : 1.0f;
            if (f8 == 1.0f) {
                cOUIPageIndicator.m.setColor(cOUIPageIndicator.d);
                canvas.drawPath(c4.h, cOUIPageIndicator.m);
            } else {
                Path path = c4.i;
                ArgbEvaluator argbEvaluator = r;
                if (f7 <= 0.5f) {
                    cOUIPageIndicator.m.setColor(cOUIPageIndicator.d);
                    canvas.drawPath(path, cOUIPageIndicator.m);
                    cOUIPageIndicator.m.setColor(((Integer) argbEvaluator.evaluate(f8, Integer.valueOf(cOUIPageIndicator.e), Integer.valueOf(cOUIPageIndicator.d))).intValue());
                } else {
                    cOUIPageIndicator.m.setColor(((Integer) argbEvaluator.evaluate(f8, Integer.valueOf(cOUIPageIndicator.e), Integer.valueOf(cOUIPageIndicator.d))).intValue());
                    canvas.drawPath(path, cOUIPageIndicator.m);
                    cOUIPageIndicator.m.setColor(cOUIPageIndicator.d);
                }
                canvas.drawPath(c4.j, cOUIPageIndicator.m);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        C4 c4 = this.c;
        RectF rectF = c4.c;
        float fMin = Math.min(6, c4.p);
        float f = c4.y.f;
        rectF.set(0.0f, 0.0f, (c4.s + f) * fMin, f);
        setMeasuredDimension((int) Math.ceil(rectF.width()), (int) Math.ceil(rectF.height()));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C0698y4 c0698y4 = (C0698y4) parcelable;
        super.onRestoreInstanceState(c0698y4.getSuperState());
        setDotsCount(c0698y4.a);
        float f = c0698y4.b;
        int i = (int) f;
        a(f - i, i);
        if (p) {
            Log.d("COUIPageIndicator", "onRestoreInstanceState dotsCount = " + c0698y4.a + " currentPosition = " + c0698y4.b);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0698y4 c0698y4 = new C0698y4(super.onSaveInstanceState());
        c0698y4.a = 0;
        c0698y4.b = 0.0f;
        C4 c4 = this.c;
        c0698y4.a = c4.p;
        c0698y4.b = c4.q + c4.r;
        if (p) {
            Log.d("COUIPageIndicator", "onSaveInstanceState dotsCount = " + c0698y4.a + " currentPosition = " + c0698y4.b);
        }
        return c0698y4;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k = System.currentTimeMillis();
        } else if (actionMasked == 1 && System.currentTimeMillis() - this.k <= ViewConfiguration.getTapTimeout()) {
            float x = motionEvent.getX();
            float[] fArr = this.b;
            fArr[0] = x;
            fArr[1] = motionEvent.getY();
            callOnClick();
        }
        return true;
    }

    public void setCurrentPosition(int i) {
        a(0.0f, i);
    }

    @Deprecated
    public void setDotCornerRadius(int i) {
    }

    @Deprecated
    public void setDotSpacing(int i) {
    }

    @Deprecated
    public void setDotStrokeWidth(int i) {
    }

    public void setDotsCount(int i) {
        int dotsCount = i - getDotsCount();
        for (int i2 = 0; i2 < Math.abs(dotsCount); i2++) {
            boolean z = p;
            if (dotsCount > 0) {
                C4 c4 = this.c;
                int i3 = c4.p;
                A4 a4 = new A4();
                a4.c = 0.0f;
                a4.d = 0.0f;
                a4.e = 0.0f;
                a4.f = 0.0f;
                a4.g = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
                a4.b = i3;
                COUIPageIndicator cOUIPageIndicator = c4.y;
                a4.a = cOUIPageIndicator.e;
                float f = cOUIPageIndicator.f / 2.0f;
                a4.d = f;
                a4.b();
                a4.e = f;
                a4.b();
                LinkedList linkedList = c4.a;
                linkedList.add(a4);
                c4.p = linkedList.size();
                c4.b(false);
                c4.a(c4.r, c4.q);
                c4.o.requestLayout();
                AbstractC0586u4.b("addDot: current index = " + c4.q + " mCurrentOffset = " + c4.r, z);
                a4.a();
            } else {
                C4 c5 = this.c;
                LinkedList linkedList2 = c5.a;
                if (linkedList2.size() == 0) {
                    AbstractC0586u4.c("COUIPageIndicator", "The mDots has no data");
                } else {
                    linkedList2.removeLast();
                    int size = linkedList2.size();
                    c5.p = size;
                    int i4 = size - 1;
                    if (c5.q + c5.r > i4) {
                        c5.q = i4;
                        c5.r = 0.0f;
                    }
                    c5.b(true);
                    c5.a(c5.r, c5.q);
                    c5.o.requestLayout();
                    AbstractC0586u4.b("removeDot: current index = " + c5.q + " currentOffset = " + c5.r + " count = " + c5.p, z);
                }
            }
        }
    }

    public void setIndicatorDescriptionID(int i) {
        try {
            getResources().getQuantityString(this.n, 1, 1, 1, 1);
            this.n = i;
        } catch (Exception e) {
            AbstractC0586u4.c("COUIPageIndicator", "setIndicatorDescriptionID indicatorDescriptionID error :" + e.getMessage());
        }
    }

    public void setIsClickable(boolean z) {
    }

    public void setOnDotClickListener(InterfaceC0726z4 interfaceC0726z4) {
    }

    public void setPageIndicatorDotsColor(int i) {
        this.e = i;
        this.l.setColor(i);
        invalidate();
    }

    public void setStartContentDescription(String str) {
        this.o = str;
    }

    public void setTraceDotColor(int i) {
        this.d = i;
        this.m.setColor(i);
        invalidate();
    }
}
