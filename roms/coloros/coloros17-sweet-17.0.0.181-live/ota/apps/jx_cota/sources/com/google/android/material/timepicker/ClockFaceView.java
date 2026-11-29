package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import i0.o0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends f implements d {
    public final ClockHandView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f4900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f4901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f4902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4903i;
    public final float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String[] f4908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ColorStateList f4910q;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClockFaceView(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.materialClockStyle;
        super(context, attributeSet, i7);
        this.f4899e = new Rect();
        this.f4900f = new RectF();
        SparseArray sparseArray = new SparseArray();
        this.f4901g = sparseArray;
        this.j = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockFaceView, i7, R$style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListE = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockNumberTextColor);
        this.f4910q = colorStateListE;
        LayoutInflater.from(context).inflate(R$layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R$id.material_clock_hand);
        this.d = clockHandView;
        this.f4904k = resources.getDimensionPixelSize(R$dimen.material_clock_hand_padding);
        int colorForState = colorStateListE.getColorForState(new int[]{R.attr.state_selected}, colorStateListE.getDefaultColor());
        this.f4903i = new int[]{colorForState, colorForState, colorStateListE.getDefaultColor()};
        clockHandView.f4911a.add(this);
        int defaultColor = x1.d.q(context, R$color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListE2 = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListE2 != null ? colorStateListE2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f4902h = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f4908o = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i10 = 0; i10 < Math.max(this.f4908o.length, size); i10++) {
            TextView textView = (TextView) sparseArray.get(i10);
            if (i10 >= this.f4908o.length) {
                removeView(textView);
                sparseArray.remove(i10);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R$layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i10, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f4908o[i10]);
                textView.setTag(R$id.material_value_index, Integer.valueOf(i10));
                o0.j(textView, this.f4902h);
                textView.setTextColor(this.f4910q);
            }
        }
        this.f4905l = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_height);
        this.f4906m = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_width);
        this.f4907n = resources.getDimensionPixelSize(R$dimen.material_clock_size);
    }

    public final void h() {
        RadialGradient radialGradient;
        RectF rectF = this.d.f4914e;
        int i7 = 0;
        while (true) {
            SparseArray sparseArray = this.f4901g;
            if (i7 >= sparseArray.size()) {
                return;
            }
            TextView textView = (TextView) sparseArray.get(i7);
            if (textView != null) {
                Rect rect = this.f4899e;
                textView.getDrawingRect(rect);
                offsetDescendantRectToMyCoords(textView, rect);
                textView.setSelected(rectF.contains(rect.centerX(), rect.centerY()));
                RectF rectF2 = this.f4900f;
                rectF2.set(rect);
                rectF2.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                if (RectF.intersects(rectF, rectF2)) {
                    radialGradient = new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.f4903i, this.j, Shader.TileMode.CLAMP);
                } else {
                    radialGradient = null;
                }
                textView.getPaint().setShader(radialGradient);
                textView.invalidate();
            }
            i7++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r7.c.e(1, this.f4908o.length, 1).f8511a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f4907n / Math.max(Math.max(this.f4905l / displayMetrics.heightPixels, this.f4906m / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
