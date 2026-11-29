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
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends f implements d {
    public final ClockHandView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f5883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f5884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f5885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f5886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f5887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f5888j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5889p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5890r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f5891s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f5892t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String[] f5893u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f5894v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ColorStateList f5895w;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClockFaceView(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.materialClockStyle;
        super(context, attributeSet, i9);
        this.f5883e = new Rect();
        this.f5884f = new RectF();
        SparseArray sparseArray = new SparseArray();
        this.f5885g = sparseArray;
        this.f5888j = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockFaceView, i9, R$style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListP = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockNumberTextColor);
        this.f5895w = colorStateListP;
        LayoutInflater.from(context).inflate(R$layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R$id.material_clock_hand);
        this.d = clockHandView;
        this.f5889p = resources.getDimensionPixelSize(R$dimen.material_clock_hand_padding);
        int colorForState = colorStateListP.getColorForState(new int[]{R.attr.state_selected}, colorStateListP.getDefaultColor());
        this.f5887i = new int[]{colorForState, colorForState, colorStateListP.getDefaultColor()};
        clockHandView.f5896a.add(this);
        int defaultColor = r.g.c(R$color.material_timepicker_clockface, context).getDefaultColor();
        ColorStateList colorStateListP2 = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListP2 != null ? colorStateListP2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f5886h = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f5893u = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i10 = 0; i10 < Math.max(this.f5893u.length, size); i10++) {
            TextView textView = (TextView) sparseArray.get(i10);
            if (i10 >= this.f5893u.length) {
                removeView(textView);
                sparseArray.remove(i10);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R$layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i10, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f5893u[i10]);
                textView.setTag(R$id.material_value_index, Integer.valueOf(i10));
                t0.j(textView, this.f5886h);
                textView.setTextColor(this.f5895w);
            }
        }
        this.f5890r = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_height);
        this.f5891s = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_width);
        this.f5892t = resources.getDimensionPixelSize(R$dimen.material_clock_size);
    }

    public final void f() {
        RadialGradient radialGradient;
        RectF rectF = this.d.f5898e;
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f5885g;
            if (i9 >= sparseArray.size()) {
                return;
            }
            TextView textView = (TextView) sparseArray.get(i9);
            if (textView != null) {
                Rect rect = this.f5883e;
                textView.getDrawingRect(rect);
                offsetDescendantRectToMyCoords(textView, rect);
                textView.setSelected(rectF.contains(rect.centerX(), rect.centerY()));
                RectF rectF2 = this.f5884f;
                rectF2.set(rect);
                rectF2.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                if (RectF.intersects(rectF, rectF2)) {
                    radialGradient = new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.f5887i, this.f5888j, Shader.TileMode.CLAMP);
                } else {
                    radialGradient = null;
                }
                textView.getPaint().setShader(radialGradient);
                textView.invalidate();
            }
            i9++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a0.d.o(1, this.f5893u.length, 1).f31a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        f();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f5892t / Math.max(Math.max(this.f5890r / displayMetrics.heightPixels, this.f5891s / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
