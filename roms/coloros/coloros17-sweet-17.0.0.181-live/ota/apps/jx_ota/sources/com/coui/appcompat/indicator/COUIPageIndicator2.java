package com.coui.appcompat.indicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.support.indicator.R$attr;
import com.support.indicator.R$plurals;
import com.support.indicator.R$string;
import com.support.indicator.R$style;
import com.support.indicator.R$styleable;
import java.util.Arrays;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class COUIPageIndicator2 extends View {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f3659u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.coui.appcompat.animation.b f3660v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ArgbEvaluator f3661w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f3663b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f3668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3669j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f3670p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f3671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f3673t;

    public static class IndicatorSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<IndicatorSavedState> CREATOR = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3675b;

        public final String toString() {
            return "IndicatorSavedState{" + Integer.toHexString(System.identityHashCode(this)) + "mDotsCount = " + this.f3674a + " mCurrentPosition = " + this.f3675b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f3674a);
            parcel.writeFloat(this.f3675b);
        }
    }

    static {
        f3659u = e2.a.f8630b || Log.isLoggable("COUIPageIndicator2", 3);
        f3660v = new com.coui.appcompat.animation.b(0);
        f3661w = new ArgbEvaluator();
    }

    public COUIPageIndicator2(Context context) {
        this(context, null);
    }

    public final void a(float f3, int i9) {
        h hVar = this.f3663b;
        hVar.getClass();
        e2.a.b("COUIPageIndicator2", "setCurrentPosition: position: " + i9 + " offset: " + f3 + " animate: false", f3659u);
        hVar.a(f3, i9);
        invalidate();
    }

    @Override // android.view.View
    public final boolean callOnClick() {
        invalidate();
        return super.callOnClick();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        StringBuilder sb2 = new StringBuilder();
        String string = getResources().getString(R$string.indicator_content_description);
        if (!TextUtils.isEmpty(this.f3673t)) {
            string = this.f3673t;
        }
        sb2.append(string);
        sb2.append(", ");
        this.f3663b.getClass();
        sb2.append(getResources().getQuantityString(this.f3672s, 1, 1, Integer.valueOf(this.f3663b.f3708a.size()), Integer.valueOf(this.f3663b.f3708a.size())));
        sb2.append(", ");
        sb2.append(getResources().getString(R$string.indicator_content_end));
        return sb2.toString();
    }

    public int getDotsCount() {
        return this.f3663b.f3721p;
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i9;
        super.onDraw(canvas);
        h hVar = this.f3663b;
        hVar.getClass();
        canvas.save();
        Matrix matrix = hVar.f3718m;
        matrix.reset();
        COUIPageIndicator2 cOUIPageIndicator2 = hVar.x;
        boolean zIsLayoutRtl = cOUIPageIndicator2.isLayoutRtl();
        float[] fArr = hVar.d;
        if (zIsLayoutRtl) {
            matrix.setTranslate(fArr[0] - hVar.f3725t, 0.0f);
            float f3 = fArr[0];
            matrix.postRotate(180.0f, ((fArr[1] - f3) / 2.0f) + f3, cOUIPageIndicator2.f3664e / 2.0f);
        } else {
            matrix.setTranslate((-fArr[0]) + hVar.f3725t, 0.0f);
        }
        canvas.setMatrix(matrix);
        matrix.invert(hVar.f3719n);
        String str = "draw rect bounds = " + Arrays.toString(fArr) + " horizontalOffset = " + hVar.f3725t;
        boolean z10 = f3659u;
        e2.a.b("COUIPageIndicator2", str, z10);
        LinkedList<g> linkedList = hVar.f3708a;
        for (g gVar : linkedList) {
            int iIndexOf = linkedList.indexOf(gVar);
            if (hVar.f3723r == 0.0f || (iIndexOf != (i9 = hVar.f3722q) && iIndexOf - 1 != i9)) {
                float f10 = gVar.d;
                float f11 = gVar.c;
                if (f10 + f11 >= fArr[0] && f10 - f11 <= fArr[1]) {
                    StringBuilder sbR = androidx.view.e.r(iIndexOf, "drawDots: dot index = ", " dot radius = ");
                    sbR.append(gVar.c);
                    sbR.append(" dot location = (");
                    sbR.append(gVar.d);
                    sbR.append(", ");
                    sbR.append(gVar.f3705e);
                    sbR.append(") left = ");
                    sbR.append(fArr[0]);
                    sbR.append(" right = ");
                    sbR.append(fArr[1]);
                    e2.a.b("COUIPageIndicator2", sbR.toString(), z10);
                    if (iIndexOf == hVar.f3722q) {
                        gVar.f3703a = cOUIPageIndicator2.c;
                    } else {
                        gVar.f3703a = cOUIPageIndicator2.d;
                    }
                    Paint paint = cOUIPageIndicator2.f3670p;
                    paint.setColor(gVar.f3703a);
                    float f12 = gVar.d;
                    float f13 = gVar.c;
                    float f14 = gVar.f3705e;
                    canvas.drawOval(f12 - f13, f14 - f13, f12 + f13, f14 + f13, paint);
                }
            }
        }
        float f15 = hVar.f3723r;
        if (f15 != 0.0f) {
            float f16 = f15 <= 0.05f ? f15 / 0.05f : f15 >= 0.95f ? (1.0f - f15) / 0.05f : 1.0f;
            if (f16 == 1.0f) {
                cOUIPageIndicator2.f3671r.setColor(cOUIPageIndicator2.c);
                canvas.drawPath(hVar.f3713h, cOUIPageIndicator2.f3671r);
            } else {
                Path path = hVar.f3714i;
                ArgbEvaluator argbEvaluator = f3661w;
                if (f15 <= 0.5f) {
                    cOUIPageIndicator2.f3671r.setColor(cOUIPageIndicator2.c);
                    canvas.drawPath(path, cOUIPageIndicator2.f3671r);
                    cOUIPageIndicator2.f3671r.setColor(((Integer) argbEvaluator.evaluate(f16, Integer.valueOf(cOUIPageIndicator2.d), Integer.valueOf(cOUIPageIndicator2.c))).intValue());
                } else {
                    cOUIPageIndicator2.f3671r.setColor(((Integer) argbEvaluator.evaluate(f16, Integer.valueOf(cOUIPageIndicator2.d), Integer.valueOf(cOUIPageIndicator2.c))).intValue());
                    canvas.drawPath(path, cOUIPageIndicator2.f3671r);
                    cOUIPageIndicator2.f3671r.setColor(cOUIPageIndicator2.c);
                }
                canvas.drawPath(hVar.f3715j, cOUIPageIndicator2.f3671r);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        h hVar = this.f3663b;
        RectF rectF = hVar.c;
        float fMin = Math.min(6, hVar.f3721p);
        float f3 = hVar.x.f3664e;
        rectF.set(0.0f, 0.0f, (hVar.f3724s + f3) * fMin, f3);
        setMeasuredDimension((int) Math.ceil(rectF.width()), (int) Math.ceil(rectF.height()));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        IndicatorSavedState indicatorSavedState = (IndicatorSavedState) parcelable;
        super.onRestoreInstanceState(indicatorSavedState.getSuperState());
        setDotsCount(indicatorSavedState.f3674a);
        float f3 = indicatorSavedState.f3675b;
        int i9 = (int) f3;
        a(f3 - i9, i9);
        if (f3659u) {
            Log.d("COUIPageIndicator2", "onRestoreInstanceState dotsCount = " + indicatorSavedState.f3674a + " currentPosition = " + indicatorSavedState.f3675b);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        IndicatorSavedState indicatorSavedState = new IndicatorSavedState(super.onSaveInstanceState());
        indicatorSavedState.f3674a = 0;
        indicatorSavedState.f3675b = 0.0f;
        h hVar = this.f3663b;
        indicatorSavedState.f3674a = hVar.f3721p;
        indicatorSavedState.f3675b = hVar.f3722q + hVar.f3723r;
        if (f3659u) {
            Log.d("COUIPageIndicator2", "onSaveInstanceState dotsCount = " + indicatorSavedState.f3674a + " currentPosition = " + indicatorSavedState.f3675b);
        }
        return indicatorSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3669j = System.currentTimeMillis();
        } else if (actionMasked == 1 && System.currentTimeMillis() - this.f3669j <= ViewConfiguration.getTapTimeout()) {
            float x = motionEvent.getX();
            float[] fArr = this.f3662a;
            fArr[0] = x;
            fArr[1] = motionEvent.getY();
            callOnClick();
        }
        return true;
    }

    public void setCurrentPosition(int i9) {
        a(0.0f, i9);
    }

    public void setDotsCount(int i9) {
        int dotsCount = i9 - getDotsCount();
        for (int i10 = 0; i10 < Math.abs(dotsCount); i10++) {
            boolean z10 = f3659u;
            if (dotsCount > 0) {
                h hVar = this.f3663b;
                int i11 = hVar.f3721p;
                g gVar = new g();
                gVar.c = 0.0f;
                gVar.d = 0.0f;
                gVar.f3705e = 0.0f;
                gVar.f3706f = 0.0f;
                gVar.f3707g = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
                gVar.f3704b = i11;
                COUIPageIndicator2 cOUIPageIndicator2 = hVar.x;
                gVar.f3703a = cOUIPageIndicator2.d;
                float f3 = cOUIPageIndicator2.f3664e / 2.0f;
                gVar.d = f3;
                gVar.b();
                gVar.f3705e = f3;
                gVar.b();
                LinkedList linkedList = hVar.f3708a;
                linkedList.add(gVar);
                hVar.f3721p = linkedList.size();
                hVar.b(false);
                hVar.a(hVar.f3723r, hVar.f3722q);
                hVar.f3720o.requestLayout();
                e2.a.b("COUIPageIndicator2", "addDot: current index = " + hVar.f3722q + " mCurrentOffset = " + hVar.f3723r, z10);
                gVar.a();
            } else {
                h hVar2 = this.f3663b;
                LinkedList linkedList2 = hVar2.f3708a;
                if (linkedList2.size() == 0) {
                    e2.a.c("COUIPageIndicator2", "The mDots has no data");
                } else {
                    linkedList2.removeLast();
                    int size = linkedList2.size();
                    hVar2.f3721p = size;
                    int i12 = size - 1;
                    if (hVar2.f3722q + hVar2.f3723r > i12) {
                        hVar2.f3722q = i12;
                        hVar2.f3723r = 0.0f;
                    }
                    hVar2.b(true);
                    hVar2.a(hVar2.f3723r, hVar2.f3722q);
                    hVar2.f3720o.requestLayout();
                    e2.a.b("COUIPageIndicator2", "removeDot: current index = " + hVar2.f3722q + " currentOffset = " + hVar2.f3723r + " count = " + hVar2.f3721p, z10);
                }
            }
        }
    }

    public void setIndicatorDescriptionID(int i9) {
        try {
            getResources().getQuantityString(this.f3672s, 1, 1, 1, 1);
            this.f3672s = i9;
        } catch (Exception e3) {
            e2.a.c("COUIPageIndicator2", "setIndicatorDescriptionID indicatorDescriptionID error :" + e3.getMessage());
        }
    }

    public void setIsClickable(boolean z10) {
    }

    public void setOnDotClickListener(f fVar) {
    }

    public void setPageIndicatorDotsColor(int i9) {
        this.d = i9;
        this.f3670p.setColor(i9);
        invalidate();
    }

    public void setStartContentDescription(String str) {
        this.f3673t = str;
    }

    public void setTraceDotColor(int i9) {
        this.c = i9;
        this.f3671r.setColor(i9);
        invalidate();
    }

    public COUIPageIndicator2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiPageIndicatorStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIPageIndicator2(Context context, AttributeSet attributeSet, int i9) {
        int i10 = a8.e.E(context) ? R$style.Widget_COUI_COUIPageIndicator_Dark : R$style.Widget_COUI_COUIPageIndicator;
        super(context, attributeSet, i9, i10);
        this.f3662a = new float[2];
        this.f3668i = 0.005f;
        this.f3669j = 0L;
        this.f3672s = R$plurals.coui_page_indicator_description;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPageIndicator2, i9, i10);
        this.c = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIPageIndicator2_traceDotColor, 0);
        this.d = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIPageIndicator2_dotColor, 0);
        this.f3664e = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator2_dotSize, 0.0f);
        this.f3665f = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator2_dotSizeMedium, 0.0f);
        this.f3666g = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator2_dotSizeSmall, 0.0f);
        this.f3667h = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator2_dotSpacing, 0.0f);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPageIndicator2_dotClickable, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f3663b = new h(this, this);
        Paint paint = new Paint(1);
        this.f3670p = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f3671r = paint2;
        paint2.setColor(this.c);
        setFocusable(false);
    }
}
