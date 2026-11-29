package com.coui.appcompat.tablayout;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.support.tablayout.R$dimen;
import i0.o0;
import java.util.WeakHashMap;
import p5.a;
import p5.c;
import p5.d;
import p5.e;
import v5.f;
import x3.b;

/* JADX INFO: loaded from: classes.dex */
public class COUISlidingTabStrip extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3964c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f3967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f3968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f3969i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f3977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3978s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3981v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3982w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final COUITabLayout f3983x;

    public COUISlidingTabStrip(Context context, COUITabLayout cOUITabLayout) {
        super(context);
        this.j = -1;
        this.f3974o = -1;
        this.f3975p = -1;
        this.f3976q = 0;
        this.f3982w = -1;
        this.f3983x = cOUITabLayout;
        setWillNotDraw(false);
        this.f3967g = new Paint();
        this.f3968h = new Paint();
        this.f3969i = new Paint();
        setGravity(17);
        this.f3962a = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_large_horizontal_margin);
        this.f3963b = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_medium_horizontal_margin);
        this.f3964c = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_small_horizontal_margin);
        this.d = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_small_tab_spacing);
        this.f3965e = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_medium_tab_spacing);
        this.f3966f = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_content_min_width);
    }

    public static void g(View view, int i7, int i10, int i11) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i11 + i10 + i7;
        view.setPaddingRelative(i7, view.getPaddingTop(), i10, view.getPaddingBottom());
        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
    }

    public final void a(int i7, int i10) {
        boolean z10;
        COUITabLayout cOUITabLayout;
        int i11;
        int i12;
        int currentTextColor;
        ValueAnimator valueAnimator = this.f3977r;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z10 = false;
        } else if (i7 != this.f3976q) {
            this.f3977r.end();
            z10 = false;
        } else {
            this.f3977r.cancel();
            z10 = true;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z11 = getLayoutDirection() == 1;
        View childAt = getChildAt(i7);
        if (childAt == null) {
            h();
            return;
        }
        COUITabView cOUITabView = (COUITabView) childAt;
        COUITabLayout cOUITabLayout2 = this.f3983x;
        COUITabView cOUITabView2 = (COUITabView) getChildAt(cOUITabLayout2.getSelectedTabPosition());
        if (cOUITabView.getTextView() == null || cOUITabView.f4016f != null) {
            cOUITabLayout = cOUITabLayout2;
            int iB = b(cOUITabView.f4016f.getLeft() + cOUITabView.getLeft());
            int iC = c(cOUITabView.f4016f.getRight() + cOUITabView.getLeft());
            if (Math.abs(i7 - this.j) <= 1) {
                i11 = this.f3974o;
                i12 = this.f3975p;
            } else {
                int iRound = Math.round(getResources().getDisplayMetrics().density * 24);
                i11 = (i7 >= this.j ? !z11 : z11) ? iB - iRound : iRound + iC;
                i12 = i11;
            }
            if (i11 != iB || i12 != iC) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f3977r = valueAnimator2;
                valueAnimator2.setInterpolator(a.f8185a);
                valueAnimator2.setDuration(i10);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new d(this, i11, iB, i12, iC));
                valueAnimator2.addListener(new e(this, i7, cOUITabView, cOUITabView2));
                valueAnimator2.start();
            }
        } else {
            TextView textView = cOUITabView.getTextView();
            int i13 = this.f3974o;
            int i14 = this.f3975p;
            int indicatorPadding = cOUITabLayout2.getIndicatorPadding();
            int iB2 = b((textView.getLeft() + cOUITabView.getLeft()) - indicatorPadding);
            int iC2 = c(textView.getRight() + cOUITabView.getLeft() + indicatorPadding);
            int i15 = (iC2 - iB2) - (i14 - i13);
            int i16 = iB2 - i13;
            int iMin = Math.min(300, (Math.abs(i7 - this.j) * 50) + 150);
            int i17 = this.f3982w;
            if (i17 != -1) {
                iMin = i17;
            }
            ValueAnimator valueAnimator3 = new ValueAnimator();
            this.f3977r = valueAnimator3;
            valueAnimator3.setDuration(iMin);
            valueAnimator3.setInterpolator(new b(0));
            valueAnimator3.setIntValues(0, 1);
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            if (z10) {
                currentTextColor = textView.getCurrentTextColor();
                cOUITabLayout = cOUITabLayout2;
            } else {
                cOUITabLayout = cOUITabLayout2;
                currentTextColor = cOUITabLayout.N;
            }
            valueAnimator3.addUpdateListener(new p5.b(this, textView, argbEvaluator, currentTextColor, cOUITabView2, z10 ? cOUITabView2.getTextView().getCurrentTextColor() : cOUITabLayout.O, i14, i13, i15, i16, iC2, iB2));
            valueAnimator3.addListener(new c(this, i7, 0));
            valueAnimator3.start();
        }
        this.f3976q = cOUITabLayout.getSelectedTabPosition();
    }

    public final int b(int i7) {
        COUITabLayout cOUITabLayout = this.f3983x;
        int width = ((cOUITabLayout.getWidth() - cOUITabLayout.getPaddingLeft()) - cOUITabLayout.getPaddingRight()) - getWidth();
        WeakHashMap weakHashMap = o0.f6329a;
        return (getLayoutDirection() != 1 || width <= 0) ? i7 : i7 + width;
    }

    public final int c(int i7) {
        COUITabLayout cOUITabLayout = this.f3983x;
        int width = ((cOUITabLayout.getWidth() - cOUITabLayout.getPaddingLeft()) - cOUITabLayout.getPaddingRight()) - getWidth();
        WeakHashMap weakHashMap = o0.f6329a;
        return (getLayoutDirection() != 1 || width <= 0) ? i7 : i7 + width;
    }

    public final void d(COUITabView cOUITabView, int i7, int i10) {
        if (cOUITabView.getTextView() != null) {
            cOUITabView.getTextView().getLayoutParams().width = -2;
        }
        if (cOUITabView.getTextView() == null || cOUITabView.getHintRedDot() == null || cOUITabView.getHintRedDot().getVisibility() == 8) {
            cOUITabView.measure(i7, i10);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUITabView.getHintRedDot().getLayoutParams();
        layoutParams.gravity = 48;
        if (cOUITabView.getHintRedDot().getPointMode() == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            cOUITabView.measure(i7, i10);
            return;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = getLayoutDirection() == 1;
        COUITabLayout cOUITabLayout = this.f3983x;
        if (z10) {
            layoutParams.rightMargin = cOUITabLayout.d0;
        } else {
            layoutParams.leftMargin = cOUITabLayout.d0;
        }
        if (cOUITabView.getHintRedDot().getPointMode() == 2) {
            layoutParams.topMargin = cOUITabLayout.f3991f0;
        } else {
            layoutParams.topMargin = cOUITabLayout.f3990e0;
        }
        cOUITabView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i10);
        if (cOUITabView.getMeasuredWidth() > cOUITabLayout.f3987a0) {
            cOUITabView.getTextView().getLayoutParams().width = layoutParams.getMarginEnd() + ((cOUITabLayout.f3987a0 - cOUITabView.getHintRedDot().getMeasuredWidth()) - layoutParams.getMarginStart());
            cOUITabView.measure(i7, i10);
        }
    }

    public final void e(int i7, int i10) {
        int i11 = (i7 + i10) / 2;
        int iMax = Math.max(i10 - i7, Math.round(getResources().getDisplayMetrics().density * 32)) / 2;
        int i12 = i11 - iMax;
        int i13 = i11 + iMax;
        if (i12 == this.f3974o && i13 == this.f3975p) {
            return;
        }
        this.f3974o = i12;
        this.f3975p = i13;
        WeakHashMap weakHashMap = o0.f6329a;
        this.f3983x.postInvalidateOnAnimation();
    }

    public final void f(int i7, int i10) {
        if (getParent() == null || !(getParent() instanceof COUITabLayout)) {
            return;
        }
        COUITabLayout cOUITabLayout = (COUITabLayout) getParent();
        cOUITabLayout.getClass();
        WeakHashMap weakHashMap = o0.f6329a;
        cOUITabLayout.setPaddingRelative(i7, 0, i10, 0);
    }

    public Paint getBottomDividerPaint() {
        return this.f3968h;
    }

    public int getIndicatorAnimTime() {
        return this.f3982w;
    }

    public int getIndicatorBackgroundHeight() {
        return this.f3978s;
    }

    public int getIndicatorBackgroundPaddingLeft() {
        return this.f3979t;
    }

    public int getIndicatorBackgroundPaddingRight() {
        return this.f3980u;
    }

    public Paint getIndicatorBackgroundPaint() {
        return this.f3969i;
    }

    public int getIndicatorLeft() {
        return this.f3974o;
    }

    public float getIndicatorPosition() {
        return this.j + this.f3970k;
    }

    public int getIndicatorRight() {
        return this.f3975p;
    }

    public float getIndicatorWidthRatio() {
        return this.f3981v;
    }

    public Paint getSelectedIndicatorPaint() {
        return this.f3967g;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01d1  */
    public final void h() {
        int right;
        int left;
        int right2;
        int i7;
        int i10;
        int left2;
        int right3;
        int i11;
        int i12;
        View childAt = getChildAt(this.j);
        COUITabView cOUITabView = (COUITabView) getChildAt(this.j);
        boolean z10 = false;
        boolean z11 = (cOUITabView == null || cOUITabView.getTextView() == null || cOUITabView.f4016f != null) ? false : true;
        if (cOUITabView != null && cOUITabView.f4016f != null) {
            z10 = true;
        }
        int left3 = -1;
        COUITabLayout cOUITabLayout = this.f3983x;
        if (z11) {
            TextView textView = cOUITabView.getTextView();
            if (textView.getWidth() > 0) {
                int left4 = (textView.getLeft() + cOUITabView.getLeft()) - cOUITabLayout.getIndicatorPadding();
                int indicatorPadding = cOUITabLayout.getIndicatorPadding() + textView.getRight() + cOUITabView.getLeft();
                if (this.f3970k > 0.0f && this.j < getChildCount() - 1) {
                    COUITabView cOUITabView2 = (COUITabView) getChildAt(this.j + 1);
                    View textView2 = cOUITabView2.f4016f;
                    if (textView2 == null) {
                        textView2 = cOUITabView2.getTextView();
                    }
                    if (textView2 != null) {
                        left2 = (textView2.getLeft() + cOUITabView2.getLeft()) - cOUITabLayout.getIndicatorPadding();
                        right3 = cOUITabLayout.getIndicatorPadding() + textView2.getRight() + cOUITabView2.getLeft();
                    } else {
                        left2 = cOUITabView2.getLeft();
                        right3 = cOUITabView2.getRight();
                    }
                    int i13 = right3 - left2;
                    int i14 = indicatorPadding - left4;
                    int i15 = i13 - i14;
                    int i16 = left2 - left4;
                    if (this.f3971l == 0.0f) {
                        this.f3971l = this.f3970k;
                    }
                    float f2 = this.f3970k;
                    if (f2 - this.f3971l > 0.0f) {
                        i11 = (int) ((i15 * f2) + i14);
                        i12 = (int) ((i16 * f2) + left4);
                    } else {
                        i11 = (int) (i13 - ((1.0f - f2) * i15));
                        i12 = (int) (left2 - ((1.0f - f2) * i16));
                    }
                    left4 = i12;
                    indicatorPadding = left4 + i11;
                    this.f3971l = f2;
                }
                left3 = b(left4);
                right = c(indicatorPadding);
            } else {
                right = -1;
            }
        } else if (z10) {
            View view = cOUITabView.f4016f;
            if (view.getWidth() > 0) {
                int left5 = (view.getLeft() + cOUITabView.getLeft()) - cOUITabLayout.getIndicatorPadding();
                int indicatorPadding2 = cOUITabLayout.getIndicatorPadding() + view.getRight() + cOUITabView.getLeft();
                if (this.f3970k > 0.0f && this.j < getChildCount() - 1) {
                    COUITabView cOUITabView3 = (COUITabView) getChildAt(this.j + 1);
                    View textView3 = cOUITabView3.f4016f;
                    if (textView3 == null) {
                        textView3 = cOUITabView3.getTextView();
                    }
                    if (textView3 != null) {
                        left = (textView3.getLeft() + cOUITabView3.getLeft()) - cOUITabLayout.getIndicatorPadding();
                        right2 = cOUITabLayout.getIndicatorPadding() + textView3.getRight() + cOUITabView3.getLeft();
                    } else {
                        left = cOUITabView3.getLeft();
                        right2 = cOUITabView3.getRight();
                    }
                    int i17 = right2 - left;
                    int i18 = indicatorPadding2 - left5;
                    int i19 = i17 - i18;
                    int i20 = left - left5;
                    if (this.f3971l == 0.0f) {
                        this.f3971l = this.f3970k;
                    }
                    float f10 = this.f3970k;
                    if (f10 - this.f3971l > 0.0f) {
                        i7 = (int) ((i19 * f10) + i18);
                        i10 = (int) ((i20 * f10) + left5);
                    } else {
                        i7 = (int) (i17 - ((1.0f - f10) * i19));
                        i10 = (int) (left - ((1.0f - f10) * i20));
                    }
                    left5 = i10;
                    indicatorPadding2 = left5 + i7;
                    this.f3971l = f10;
                }
                left3 = b(left5);
                right = c(indicatorPadding2);
            } else {
                right = -1;
            }
        } else if (childAt == null || childAt.getWidth() <= 0) {
            right = -1;
        } else {
            left3 = childAt.getLeft();
            right = childAt.getRight();
            if (this.f3970k > 0.0f && this.j < getChildCount() - 1) {
                View childAt2 = getChildAt(this.j + 1);
                float left6 = this.f3970k * childAt2.getLeft();
                float f11 = this.f3970k;
                left3 = (int) (((1.0f - f11) * left3) + left6);
                right = (int) (((1.0f - this.f3970k) * right) + (f11 * childAt2.getRight()));
            }
        }
        e(left3, right);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        COUITabLayout cOUITabLayout = this.f3983x;
        if (cOUITabLayout.B0) {
            h();
        }
        if (cOUITabLayout.f3988b0) {
            return;
        }
        ValueAnimator valueAnimator = this.f3977r;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f3977r.cancel();
            a(this.j, Math.round((1.0f - this.f3977r.getAnimatedFraction()) * this.f3977r.getDuration()));
        }
        cOUITabLayout.f3988b0 = true;
        cOUITabLayout.o(this.j, 0.0f, true, true);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int iMax;
        int i11;
        if (View.MeasureSpec.getMode(i7) == 0) {
            return;
        }
        int size = View.MeasureSpec.getSize(i7);
        int childCount = getChildCount();
        if (childCount == 0) {
            super.onMeasure(i7, i10);
            return;
        }
        COUITabLayout cOUITabLayout = this.f3983x;
        int tabMinMargin = cOUITabLayout.getTabMinMargin();
        if (tabMinMargin == -1) {
            int measuredWidth = ((COUITabLayout) getParent()).getMeasuredWidth();
            tabMinMargin = COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, f.h(getContext())) ? this.f3962a : COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, f.h(getContext())) ? this.f3963b : this.f3964c;
        }
        int tabMinDivider = cOUITabLayout.getTabMinDivider();
        if (tabMinDivider == -1) {
            int measuredWidth2 = ((COUITabLayout) getParent()).getMeasuredWidth();
            int measuredHeight = ((COUITabLayout) getParent()).getMeasuredHeight();
            tabMinDivider = (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth2, measuredHeight) || COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth2, measuredHeight)) ? this.f3965e : this.d;
        }
        if (cOUITabLayout.getTabMode() == 1) {
            this.f3981v = cOUITabLayout.getDefaultIndicatoRatio();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cOUITabLayout.f3987a0, Integer.MIN_VALUE);
            int measuredWidth3 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                COUITabView cOUITabView = (COUITabView) getChildAt(i12);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUITabView.getLayoutParams();
                int paddingTop = cOUITabView.getPaddingTop();
                int paddingBottom = cOUITabView.getPaddingBottom();
                WeakHashMap weakHashMap = o0.f6329a;
                cOUITabView.setPaddingRelative(0, paddingTop, 0, paddingBottom);
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(0);
                d(cOUITabView, iMakeMeasureSpec, i10);
                measuredWidth3 += cOUITabView.getMeasuredWidth();
            }
            int iH = a0.c.h(childCount, 1, tabMinDivider, (tabMinMargin * 2) + measuredWidth3);
            int i13 = this.f3966f;
            if (iH <= i13) {
                int childCount2 = getChildCount();
                if (size >= i13) {
                    iMax = Math.max((i13 - measuredWidth3) / (childCount2 + 1), tabMinDivider);
                    i11 = ((size - i13) + iMax) / 2;
                } else {
                    iMax = Math.max((size - measuredWidth3) / (childCount2 + 1), tabMinDivider);
                    i11 = iMax / 2;
                }
                int i14 = iMax / 2;
                f(i11, i11);
                for (int i15 = 0; i15 < childCount2; i15++) {
                    View childAt = getChildAt(i15);
                    g(childAt, i14, i14, childAt.getMeasuredWidth());
                }
            } else if (iH <= size) {
                int childCount3 = getChildCount();
                int i16 = ((size - measuredWidth3) - (tabMinDivider * childCount3)) / 2;
                int i17 = tabMinDivider / 2;
                f(i16, i16);
                for (int i18 = 0; i18 < childCount3; i18++) {
                    View childAt2 = getChildAt(i18);
                    g(childAt2, i17, i17, childAt2.getMeasuredWidth());
                }
            } else {
                int i19 = tabMinDivider / 2;
                int i20 = tabMinMargin - i19;
                f(i20, i20);
                for (int i21 = 0; i21 < childCount; i21++) {
                    View childAt3 = getChildAt(i21);
                    g(childAt3, i19, i19, childAt3.getMeasuredWidth());
                }
            }
        } else {
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cOUITabLayout.f3987a0, Integer.MIN_VALUE);
            int i22 = tabMinDivider / 2;
            int i23 = tabMinMargin - i22;
            f(i23, i23);
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt4 = getChildAt(i24);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt4.getLayoutParams();
                int paddingTop2 = childAt4.getPaddingTop();
                int paddingBottom2 = childAt4.getPaddingBottom();
                WeakHashMap weakHashMap2 = o0.f6329a;
                childAt4.setPaddingRelative(0, paddingTop2, 0, paddingBottom2);
                layoutParams2.setMarginStart(0);
                layoutParams2.setMarginEnd(0);
                d((COUITabView) childAt4, iMakeMeasureSpec2, i10);
                g(childAt4, i22, i22, childAt4.getMeasuredWidth());
            }
        }
        int measuredWidth4 = 0;
        for (int i25 = 0; i25 < childCount; i25++) {
            measuredWidth4 += getChildAt(i25).getMeasuredWidth();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, 1073741824), i10);
    }

    public void setBottomDividerColor(int i7) {
        this.f3968h.setColor(i7);
        WeakHashMap weakHashMap = o0.f6329a;
        this.f3983x.postInvalidateOnAnimation();
    }

    public void setIndicatorAnimTime(int i7) {
        this.f3982w = i7;
    }

    public void setIndicatorBackgroundHeight(int i7) {
        this.f3978s = i7;
    }

    public void setIndicatorBackgroundPaddingLeft(int i7) {
        this.f3979t = i7;
    }

    public void setIndicatorBackgroundPaddingRight(int i7) {
        this.f3980u = i7;
    }

    public void setIndicatorLeft(int i7) {
        this.f3974o = i7;
    }

    public void setIndicatorRight(int i7) {
        this.f3975p = i7;
    }

    public void setIndicatorWidthRatio(float f2) {
        this.f3981v = f2;
    }

    public void setSelectedIndicatorColor(int i7) {
        this.f3967g.setColor(i7);
        WeakHashMap weakHashMap = o0.f6329a;
        this.f3983x.postInvalidateOnAnimation();
    }

    public void setSelectedIndicatorHeight(int i7) {
        if (this.f3973n != i7) {
            this.f3973n = i7;
            WeakHashMap weakHashMap = o0.f6329a;
            this.f3983x.postInvalidateOnAnimation();
        }
    }
}
