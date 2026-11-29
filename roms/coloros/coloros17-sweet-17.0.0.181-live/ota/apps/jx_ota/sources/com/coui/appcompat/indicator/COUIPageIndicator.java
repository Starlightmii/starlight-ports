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
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.support.indicator.R$attr;
import com.support.indicator.R$plurals;
import com.support.indicator.R$string;
import com.support.indicator.R$style;
import com.support.indicator.R$styleable;
import java.util.Arrays;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class COUIPageIndicator extends View {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f3641w;
    public static final com.coui.appcompat.animation.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ArgbEvaluator f3642y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f3644b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f3649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3650j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3651p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f3652r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f3653s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3654t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f3655u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f3656v;

    public static class IndicatorSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<IndicatorSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3658b;

        public final String toString() {
            return "IndicatorSavedState{" + Integer.toHexString(System.identityHashCode(this)) + "mDotsCount = " + this.f3657a + " mCurrentPosition = " + this.f3658b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f3657a);
            parcel.writeFloat(this.f3658b);
        }
    }

    static {
        f3641w = e2.a.f8630b || Log.isLoggable("COUIPageIndicator", 3);
        x = new com.coui.appcompat.animation.b(0);
        f3642y = new ArgbEvaluator();
    }

    public COUIPageIndicator(Context context) {
        this(context, null);
    }

    public final void a(float f3, int i9) {
        d dVar = this.f3644b;
        dVar.getClass();
        e2.a.b("COUIPageIndicator", "setCurrentPosition: position: " + i9 + " offset: " + f3 + " animate: false", f3641w);
        dVar.a(f3, i9);
        invalidate();
    }

    @Override // android.view.View
    public final boolean callOnClick() {
        b bVar;
        if (this.f3650j && (bVar = this.f3655u) != null) {
            d dVar = this.f3644b;
            float[] fArr = this.f3643a;
            float[] fArr2 = {fArr[0], fArr[1]};
            dVar.f3692n.mapPoints(fArr2);
            LinkedList<c> linkedList = dVar.f3681a;
            float f3 = -1.0f;
            int iIndexOf = -1;
            for (c cVar : linkedList) {
                if (cVar.f3680g.contains(fArr2[0], fArr2[1])) {
                    iIndexOf = linkedList.indexOf(cVar);
                    break;
                }
                boolean zIsLayoutRtl = dVar.f3702y.isLayoutRtl();
                RectF rectF = cVar.f3680g;
                float fAbs = zIsLayoutRtl ? Math.abs(fArr2[0] - (rectF.centerX() - (rectF.width() / 2.0f))) : Math.abs(fArr2[0] - rectF.centerX());
                if (iIndexOf == -1 || fAbs < f3) {
                    iIndexOf = linkedList.indexOf(cVar);
                    f3 = fAbs;
                }
            }
            ((COUIViewPager2) ((androidx.window.area.c) bVar).f2436b).setCurrentItem(iIndexOf);
        }
        invalidate();
        return super.callOnClick();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        StringBuilder sb2 = new StringBuilder();
        String string = getResources().getString(R$string.indicator_content_description);
        if (!TextUtils.isEmpty(this.f3656v)) {
            string = this.f3656v;
        }
        sb2.append(string);
        sb2.append(", ");
        int i9 = this.f3644b.x + 1;
        sb2.append(getResources().getQuantityString(this.f3654t, i9, Integer.valueOf(i9), Integer.valueOf(this.f3644b.f3681a.size()), Integer.valueOf(this.f3644b.f3681a.size())));
        sb2.append(", ");
        sb2.append(getResources().getString(R$string.indicator_content_end));
        return sb2.toString();
    }

    public int getDotsCount() {
        return this.f3644b.f3694p;
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i9;
        super.onDraw(canvas);
        d dVar = this.f3644b;
        dVar.getClass();
        canvas.save();
        Matrix matrix = dVar.f3691m;
        matrix.reset();
        COUIPageIndicator cOUIPageIndicator = dVar.f3702y;
        boolean zIsLayoutRtl = cOUIPageIndicator.isLayoutRtl();
        float[] fArr = dVar.d;
        if (zIsLayoutRtl) {
            matrix.setTranslate(fArr[0] - dVar.f3698t, 0.0f);
            float f3 = fArr[0];
            matrix.postRotate(180.0f, ((fArr[1] - f3) / 2.0f) + f3, cOUIPageIndicator.f3645e / 2.0f);
        } else {
            matrix.setTranslate((-fArr[0]) + dVar.f3698t, 0.0f);
        }
        canvas.setMatrix(matrix);
        matrix.invert(dVar.f3692n);
        String str = "draw rect bounds = " + Arrays.toString(fArr) + " horizontalOffset = " + dVar.f3698t;
        boolean z10 = f3641w;
        e2.a.b("COUIPageIndicator", str, z10);
        LinkedList<c> linkedList = dVar.f3681a;
        for (c cVar : linkedList) {
            int iIndexOf = linkedList.indexOf(cVar);
            if (dVar.f3696r == 0.0f || (iIndexOf != (i9 = dVar.f3695q) && iIndexOf - 1 != i9)) {
                float f10 = cVar.d;
                float f11 = cVar.c;
                if (f10 + f11 >= fArr[0] && f10 - f11 <= fArr[1]) {
                    StringBuilder sbR = androidx.view.e.r(iIndexOf, "drawDots: dot index = ", " dot radius = ");
                    sbR.append(cVar.c);
                    sbR.append(" dot location = (");
                    sbR.append(cVar.d);
                    sbR.append(", ");
                    sbR.append(cVar.f3678e);
                    sbR.append(") left = ");
                    sbR.append(fArr[0]);
                    sbR.append(" right = ");
                    sbR.append(fArr[1]);
                    e2.a.b("COUIPageIndicator", sbR.toString(), z10);
                    if (iIndexOf == dVar.f3695q) {
                        cVar.f3676a = cOUIPageIndicator.c;
                    } else {
                        cVar.f3676a = cOUIPageIndicator.d;
                    }
                    Paint paint = cOUIPageIndicator.f3652r;
                    paint.setColor(cVar.f3676a);
                    float f12 = cVar.d;
                    float f13 = cVar.c;
                    float f14 = cVar.f3678e;
                    canvas.drawOval(f12 - f13, f14 - f13, f12 + f13, f14 + f13, paint);
                }
            }
        }
        float f15 = dVar.f3696r;
        if (f15 != 0.0f) {
            float f16 = f15 <= 0.05f ? f15 / 0.05f : f15 >= 0.95f ? (1.0f - f15) / 0.05f : 1.0f;
            if (f16 == 1.0f) {
                cOUIPageIndicator.f3653s.setColor(cOUIPageIndicator.c);
                canvas.drawPath(dVar.f3686h, cOUIPageIndicator.f3653s);
            } else {
                Path path = dVar.f3687i;
                ArgbEvaluator argbEvaluator = f3642y;
                if (f15 <= 0.5f) {
                    cOUIPageIndicator.f3653s.setColor(cOUIPageIndicator.c);
                    canvas.drawPath(path, cOUIPageIndicator.f3653s);
                    cOUIPageIndicator.f3653s.setColor(((Integer) argbEvaluator.evaluate(f16, Integer.valueOf(cOUIPageIndicator.d), Integer.valueOf(cOUIPageIndicator.c))).intValue());
                } else {
                    cOUIPageIndicator.f3653s.setColor(((Integer) argbEvaluator.evaluate(f16, Integer.valueOf(cOUIPageIndicator.d), Integer.valueOf(cOUIPageIndicator.c))).intValue());
                    canvas.drawPath(path, cOUIPageIndicator.f3653s);
                    cOUIPageIndicator.f3653s.setColor(cOUIPageIndicator.c);
                }
                canvas.drawPath(dVar.f3688j, cOUIPageIndicator.f3653s);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        d dVar = this.f3644b;
        RectF rectF = dVar.c;
        float fMin = Math.min(6, dVar.f3694p);
        float f3 = dVar.f3702y.f3645e;
        rectF.set(0.0f, 0.0f, (dVar.f3697s + f3) * fMin, f3);
        setMeasuredDimension((int) Math.ceil(rectF.width()), (int) Math.ceil(rectF.height()));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        IndicatorSavedState indicatorSavedState = (IndicatorSavedState) parcelable;
        super.onRestoreInstanceState(indicatorSavedState.getSuperState());
        setDotsCount(indicatorSavedState.f3657a);
        float f3 = indicatorSavedState.f3658b;
        int i9 = (int) f3;
        a(f3 - i9, i9);
        if (f3641w) {
            Log.d("COUIPageIndicator", "onRestoreInstanceState dotsCount = " + indicatorSavedState.f3657a + " currentPosition = " + indicatorSavedState.f3658b);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        IndicatorSavedState indicatorSavedState = new IndicatorSavedState(super.onSaveInstanceState());
        indicatorSavedState.f3657a = 0;
        indicatorSavedState.f3658b = 0.0f;
        d dVar = this.f3644b;
        indicatorSavedState.f3657a = dVar.f3694p;
        indicatorSavedState.f3658b = dVar.f3695q + dVar.f3696r;
        if (f3641w) {
            Log.d("COUIPageIndicator", "onSaveInstanceState dotsCount = " + indicatorSavedState.f3657a + " currentPosition = " + indicatorSavedState.f3658b);
        }
        return indicatorSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3651p = System.currentTimeMillis();
        } else if (actionMasked == 1 && System.currentTimeMillis() - this.f3651p <= ViewConfiguration.getTapTimeout()) {
            float x2 = motionEvent.getX();
            float[] fArr = this.f3643a;
            fArr[0] = x2;
            fArr[1] = motionEvent.getY();
            callOnClick();
        }
        return true;
    }

    public void setCurrentPosition(int i9) {
        a(0.0f, i9);
    }

    @Deprecated
    public void setDotCornerRadius(int i9) {
    }

    @Deprecated
    public void setDotSpacing(int i9) {
    }

    @Deprecated
    public void setDotStrokeWidth(int i9) {
    }

    public void setDotsCount(int i9) {
        int dotsCount = i9 - getDotsCount();
        for (int i10 = 0; i10 < Math.abs(dotsCount); i10++) {
            boolean z10 = f3641w;
            if (dotsCount > 0) {
                d dVar = this.f3644b;
                int i11 = dVar.f3694p;
                c cVar = new c();
                cVar.c = 0.0f;
                cVar.d = 0.0f;
                cVar.f3678e = 0.0f;
                cVar.f3679f = 0.0f;
                cVar.f3680g = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
                cVar.f3677b = i11;
                COUIPageIndicator cOUIPageIndicator = dVar.f3702y;
                cVar.f3676a = cOUIPageIndicator.d;
                float f3 = cOUIPageIndicator.f3645e / 2.0f;
                cVar.d = f3;
                cVar.b();
                cVar.f3678e = f3;
                cVar.b();
                LinkedList linkedList = dVar.f3681a;
                linkedList.add(cVar);
                dVar.f3694p = linkedList.size();
                dVar.b(false);
                dVar.a(dVar.f3696r, dVar.f3695q);
                dVar.f3693o.requestLayout();
                e2.a.b("COUIPageIndicator", "addDot: current index = " + dVar.f3695q + " mCurrentOffset = " + dVar.f3696r, z10);
                cVar.a();
            } else {
                d dVar2 = this.f3644b;
                LinkedList linkedList2 = dVar2.f3681a;
                if (linkedList2.size() == 0) {
                    e2.a.c("COUIPageIndicator", "The mDots has no data");
                } else {
                    linkedList2.removeLast();
                    int size = linkedList2.size();
                    dVar2.f3694p = size;
                    int i12 = size - 1;
                    if (dVar2.f3695q + dVar2.f3696r > i12) {
                        dVar2.f3695q = i12;
                        dVar2.f3696r = 0.0f;
                    }
                    dVar2.b(true);
                    dVar2.a(dVar2.f3696r, dVar2.f3695q);
                    dVar2.f3693o.requestLayout();
                    e2.a.b("COUIPageIndicator", "removeDot: current index = " + dVar2.f3695q + " currentOffset = " + dVar2.f3696r + " count = " + dVar2.f3694p, z10);
                }
            }
        }
    }

    public void setIndicatorDescriptionID(int i9) {
        try {
            getResources().getQuantityString(this.f3654t, 1, 1, 1, 1);
            this.f3654t = i9;
        } catch (Exception e3) {
            e2.a.c("COUIPageIndicator", "setIndicatorDescriptionID indicatorDescriptionID error :" + e3.getMessage());
        }
    }

    public void setIsClickable(boolean z10) {
        this.f3650j = z10;
    }

    public void setOnDotClickListener(b bVar) {
        this.f3655u = bVar;
    }

    public void setPageIndicatorDotsColor(int i9) {
        this.d = i9;
        this.f3652r.setColor(i9);
        invalidate();
    }

    public void setStartContentDescription(String str) {
        this.f3656v = str;
    }

    public void setTraceDotColor(int i9) {
        this.c = i9;
        this.f3653s.setColor(i9);
        invalidate();
    }

    public COUIPageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiPageIndicatorStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIPageIndicator(Context context, AttributeSet attributeSet, int i9) {
        int i10 = a8.e.E(context) ? R$style.Widget_COUI_COUIPageIndicator_Dark : R$style.Widget_COUI_COUIPageIndicator;
        super(context, attributeSet, i9, i10);
        this.f3643a = new float[2];
        this.f3649i = 0.005f;
        this.f3651p = 0L;
        this.f3654t = R$plurals.coui_page_indicator_description;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPageIndicator, i9, i10);
        this.c = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIPageIndicator_traceDotColor, 0);
        this.d = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIPageIndicator_dotColor, 0);
        this.f3645e = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSize, 0.0f);
        this.f3646f = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSizeMedium, 0.0f);
        this.f3647g = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSizeSmall, 0.0f);
        this.f3648h = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSpacing, 0.0f);
        this.f3650j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPageIndicator_dotClickable, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f3644b = new d(this, this);
        Paint paint = new Paint(1);
        this.f3652r = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f3653s = paint2;
        paint2.setColor(this.c);
        setFocusable(false);
    }
}
