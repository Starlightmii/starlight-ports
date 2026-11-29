package com.coui.appcompat.tablayout;

import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.scrollview.COUIHorizontalScrollView;
import com.support.appcompat.R$attr;
import com.support.tablayout.R$color;
import com.support.tablayout.R$dimen;
import com.support.tablayout.R$style;
import com.support.tablayout.R$styleable;
import e1.a;
import h0.c;
import h0.d;
import i0.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.apache.commons.lang3.StringUtils;
import p5.f;
import p5.g;
import p5.h;
import p5.i;
import p5.j;
import x3.b;

/* JADX INFO: loaded from: classes.dex */
public class COUITabLayout extends COUIHorizontalScrollView {
    public static final d G0 = new d(16);
    public final boolean A0;
    public boolean B0;
    public final int C0;
    public final int D0;
    public int E0;
    public final ArrayList F0;
    public final int I;
    public final COUISlidingTabStrip J;
    public final ArrayList K;
    public final ArrayList L;
    public final c M;
    public int N;
    public int O;
    public f P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public ColorStateList U;
    public final Typeface V;
    public final Typeface W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f3987a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3988b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f3989c0;
    public final int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f3990e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f3991f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3992g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f3993h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3994i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f3995j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f3996k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f3997l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3998m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public h f3999n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public j f4000o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ValueAnimator f4001p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final ArgbEvaluator f4002q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public ViewPager f4003r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public i f4004s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public g f4005t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f4006u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f4007v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f4008w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4009x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f4010y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f4011z0;

    public COUITabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            f fVar = (f) arrayList.get(i7);
            if (fVar != null && fVar.f8208c != null && !TextUtils.isEmpty(fVar.d)) {
                return 72;
            }
        }
        return 48;
    }

    private float getScrollPosition() {
        return this.J.getIndicatorPosition();
    }

    private int getTabMinWidth() {
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.J.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i7) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        int childCount = cOUISlidingTabStrip.getChildCount();
        if (i7 < childCount) {
            int i10 = 0;
            while (i10 < childCount) {
                cOUISlidingTabStrip.getChildAt(i10).setSelected(i10 == i7);
                i10++;
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        i(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip != null) {
            if (cOUISlidingTabStrip.getIndicatorBackgroundPaint() != null) {
                canvas.drawRect(getScrollX() + cOUISlidingTabStrip.getIndicatorBackgroundPaddingLeft(), getHeight() - cOUISlidingTabStrip.getIndicatorBackgroundHeight(), (getScrollX() + getWidth()) - cOUISlidingTabStrip.getIndicatorBackgroundPaddingRight(), getHeight(), cOUISlidingTabStrip.getIndicatorBackgroundPaint());
            }
            if (cOUISlidingTabStrip.getSelectedIndicatorPaint() != null) {
                canvas.drawText(StringUtils.SPACE, 0.0f, 0.0f, cOUISlidingTabStrip.getSelectedIndicatorPaint());
                if (cOUISlidingTabStrip.getIndicatorRight() > cOUISlidingTabStrip.getIndicatorLeft()) {
                    int indicatorLeft = cOUISlidingTabStrip.getIndicatorLeft() + getPaddingLeft();
                    int indicatorRight = cOUISlidingTabStrip.getIndicatorRight() + getPaddingLeft();
                    int paddingLeft = (getPaddingLeft() + getScrollX()) - this.f4010y0;
                    int width = ((getWidth() + getScrollX()) - getPaddingRight()) + this.f4010y0;
                    if (indicatorRight > paddingLeft && indicatorLeft < width) {
                        if (indicatorLeft < paddingLeft) {
                            indicatorLeft = paddingLeft;
                        }
                        if (indicatorRight > width) {
                            indicatorRight = width;
                        }
                        canvas.drawRect(indicatorLeft, getHeight() - cOUISlidingTabStrip.f3973n, indicatorRight, getHeight(), cOUISlidingTabStrip.getSelectedIndicatorPaint());
                    }
                }
                if (this.A0) {
                    canvas.drawRect(getLeft(), getHeight() - 1, getWidth() + getScrollX() + this.f4010y0, getHeight(), cOUISlidingTabStrip.getBottomDividerPaint());
                }
            }
        }
        getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_button_width);
        ArrayList arrayList = this.F0;
        if (arrayList.size() == 1) {
            throw a0.c.i(arrayList, 0);
        }
        if (arrayList.size() < 2 || arrayList.size() <= 0) {
            return;
        }
        if (this.C0 == -1) {
            getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_multi_button_default_horizontal_margin);
        }
        WeakHashMap weakHashMap = o0.f6329a;
        if (getLayoutDirection() == 1) {
            getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_multi_button_default_padding);
            getScrollX();
        } else {
            getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_multi_button_default_padding);
            getWidth();
            getScrollX();
        }
        throw a0.c.i(arrayList, 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public float getDefaultIndicatoRatio() {
        return this.f4011z0;
    }

    public int getIndicatorBackgroundHeight() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundHeight();
    }

    public int getIndicatorBackgroundPaddingLeft() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaddingLeft();
    }

    public int getIndicatorBackgroundPaddingRight() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaddingRight();
    }

    public int getIndicatorBackgroundPaintColor() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaint().getColor();
    }

    public int getIndicatorPadding() {
        return this.f4010y0;
    }

    public float getIndicatorWidthRatio() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return -1.0f;
        }
        return cOUISlidingTabStrip.getIndicatorWidthRatio();
    }

    public int getRequestedTabMaxWidth() {
        return this.f3987a0;
    }

    public int getRequestedTabMinWidth() {
        return this.f3993h0;
    }

    public int getSelectedIndicatorColor() {
        return this.f4007v0;
    }

    public int getSelectedTabPosition() {
        f fVar = this.P;
        if (fVar != null) {
            return fVar.f8210f;
        }
        return -1;
    }

    public int getTabCount() {
        return this.K.size();
    }

    public int getTabGravity() {
        return this.f3997l0;
    }

    public int getTabMinDivider() {
        return this.f4008w0;
    }

    public int getTabMinMargin() {
        return this.f4009x0;
    }

    public int getTabMode() {
        return this.f3998m0;
    }

    public int getTabPaddingBottom() {
        return this.T;
    }

    public int getTabPaddingEnd() {
        return this.S;
    }

    public int getTabPaddingStart() {
        return this.Q;
    }

    public int getTabPaddingTop() {
        return this.R;
    }

    public COUISlidingTabStrip getTabStrip() {
        return this.J;
    }

    public ColorStateList getTabTextColors() {
        return this.U;
    }

    public float getTabTextSize() {
        return this.f3996k0;
    }

    public final void i(View view) {
        if (!(view instanceof COUITabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        COUITabItem cOUITabItem = (COUITabItem) view;
        f fVar = (f) G0.a();
        if (fVar == null) {
            fVar = new f();
            fVar.f8210f = -1;
        }
        fVar.f8206a = this;
        c cVar = this.M;
        COUITabView cOUITabView = cVar != null ? (COUITabView) cVar.a() : null;
        if (cOUITabView == null) {
            cOUITabView = new COUITabView(getContext(), this);
        }
        cOUITabView.setTab(fVar);
        cOUITabView.setFocusable(true);
        cOUITabView.setMinimumWidth(getTabMinWidth());
        cOUITabView.setEnabled(isEnabled());
        fVar.f8207b = cOUITabView;
        CharSequence charSequence = cOUITabItem.f3984a;
        if (charSequence != null) {
            fVar.d = charSequence;
            cOUITabView.a();
        }
        Drawable drawable = cOUITabItem.f3985b;
        if (drawable != null) {
            fVar.f8208c = drawable;
            COUITabView cOUITabView2 = fVar.f8207b;
            if (cOUITabView2 != null) {
                cOUITabView2.a();
            }
        }
        int i7 = cOUITabItem.f3986c;
        if (i7 != 0) {
            COUITabLayout cOUITabLayout = fVar.f8206a;
            if (cOUITabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
            }
            fVar.f8211g = LayoutInflater.from(cOUITabLayout.getContext()).inflate(i7, (ViewGroup) fVar.f8206a, false);
        }
        if (!TextUtils.isEmpty(cOUITabItem.getContentDescription())) {
            fVar.f8209e = cOUITabItem.getContentDescription();
            COUITabView cOUITabView3 = fVar.f8207b;
            if (cOUITabView3 != null) {
                cOUITabView3.a();
            }
        }
        ArrayList arrayList = this.K;
        boolean zIsEmpty = arrayList.isEmpty();
        int size = arrayList.size();
        if (fVar.f8206a != this) {
            throw new IllegalArgumentException("COUITab belongs to a different TabLayout.");
        }
        fVar.f8210f = size;
        arrayList.add(size, fVar);
        int size2 = arrayList.size();
        for (int i10 = size + 1; i10 < size2; i10++) {
            ((f) arrayList.get(i10)).f8210f = i10;
        }
        this.J.addView(fVar.f8207b, fVar.f8210f, new LinearLayout.LayoutParams(1, -1));
        if (zIsEmpty) {
            COUITabLayout cOUITabLayout2 = fVar.f8206a;
            if (cOUITabLayout2 == null) {
                throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
            }
            cOUITabLayout2.n(fVar, true);
        }
    }

    public final void j() {
        int i7 = 0;
        while (true) {
            COUISlidingTabStrip cOUISlidingTabStrip = this.J;
            if (i7 >= cOUISlidingTabStrip.getChildCount()) {
                return;
            }
            COUITabView cOUITabView = (COUITabView) cOUISlidingTabStrip.getChildAt(i7);
            cOUITabView.setMinimumWidth(getTabMinWidth());
            if (cOUITabView.getTextView() != null) {
                TextView textView = cOUITabView.getTextView();
                int i10 = this.Q;
                int i11 = this.R;
                int i12 = this.S;
                int i13 = this.T;
                WeakHashMap weakHashMap = o0.f6329a;
                textView.setPaddingRelative(i10, i11, i12, i13);
            }
            cOUITabView.requestLayout();
            i7++;
        }
    }

    public final int k(float f2, int i7) {
        int width;
        int right;
        int width2 = 0;
        if (getWidth() == 0) {
            return 0;
        }
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        View childAt = cOUISlidingTabStrip.getChildAt(i7);
        int i10 = i7 + 1;
        View childAt2 = i10 < cOUISlidingTabStrip.getChildCount() ? cOUISlidingTabStrip.getChildAt(i10) : null;
        if (childAt != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            width = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        } else {
            width = 0;
        }
        if (childAt2 != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
            width2 = childAt2.getWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin;
        }
        int width3 = (width / 2) - (getWidth() / 2);
        if (childAt != null) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            WeakHashMap weakHashMap = o0.f6329a;
            if (getLayoutDirection() == 0) {
                right = (getPaddingRight() / 2) + (getPaddingLeft() / 2) + (childAt.getLeft() - layoutParams3.leftMargin);
            } else {
                right = ((childAt.getRight() + layoutParams3.rightMargin) - (getPaddingLeft() / 2)) - (getPaddingRight() / 2);
            }
            width3 += right;
        }
        int i11 = (int) ((width + width2) * 0.5f * f2);
        WeakHashMap weakHashMap2 = o0.f6329a;
        return getLayoutDirection() == 0 ? width3 + i11 : width3 - i11;
    }

    public final void l() {
        if (this.f4001p0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f4001p0 = valueAnimator;
            valueAnimator.setInterpolator(new b(0));
            this.f4001p0.setDuration(300L);
            this.f4001p0.addUpdateListener(new c7.c(6, this));
        }
    }

    public final void m() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        int childCount = cOUISlidingTabStrip.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            COUITabView cOUITabView = (COUITabView) cOUISlidingTabStrip.getChildAt(childCount);
            cOUISlidingTabStrip.removeViewAt(childCount);
            if (cOUITabView != null) {
                cOUITabView.setTab(null);
                cOUITabView.setSelected(false);
                this.M.c(cOUITabView);
            }
            requestLayout();
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            it.remove();
            fVar.f8206a = null;
            fVar.f8207b = null;
            fVar.f8208c = null;
            fVar.d = null;
            fVar.f8209e = null;
            fVar.f8210f = -1;
            fVar.f8211g = null;
            G0.c(fVar);
        }
        this.P = null;
        this.f3988b0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0079 A[EDGE_INSN: B:34:0x0079->B:35:0x007c BREAK  A[LOOP:1: B:25:0x0049->B:29:0x0056]] */
    public final void n(f fVar, boolean z10) {
        f fVar2 = this.P;
        ArrayList arrayList = this.L;
        if (fVar2 == fVar) {
            if (fVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((h) arrayList.get(size)).getClass();
                }
                return;
            }
            return;
        }
        int i7 = fVar != null ? fVar.f8210f : -1;
        if (z10) {
            if ((fVar2 == null || fVar2.f8210f == -1) && i7 != -1) {
                o(i7, 0.0f, true, true);
            } else if (i7 != -1) {
                if (getWindowToken() == null) {
                    o(i7, 0.0f, true, true);
                    break;
                }
                WeakHashMap weakHashMap = o0.f6329a;
                if (!isLaidOut()) {
                    o(i7, 0.0f, true, true);
                    break;
                }
                COUISlidingTabStrip cOUISlidingTabStrip = this.J;
                int childCount = cOUISlidingTabStrip.getChildCount();
                int i10 = 0;
                while (true) {
                    if (i10 >= childCount) {
                        int scrollX = getScrollX();
                        int iK = k(0.0f, i7);
                        if (scrollX != iK) {
                            l();
                            this.f4001p0.setIntValues(scrollX, iK);
                            this.f4001p0.start();
                        }
                        cOUISlidingTabStrip.a(i7, 300);
                        break;
                    }
                    if (cOUISlidingTabStrip.getChildAt(i10).getWidth() <= 0) {
                        o(i7, 0.0f, true, true);
                        break;
                    }
                    i10++;
                }
            }
            if (i7 != -1) {
                setSelectedTabView(i7);
            }
            this.f3994i0 = i7;
        } else if (isEnabled() && this.f3992g0) {
            performHapticFeedback(302);
        }
        if (fVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((h) arrayList.get(size2)).getClass();
            }
        }
        this.P = fVar;
        if (fVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                j jVar = (j) ((h) arrayList.get(size3));
                jVar.getClass();
                jVar.f8217a.setCurrentItem(fVar.f8210f);
            }
        }
    }

    public final void o(int i7, float f2, boolean z10, boolean z11) {
        COUITabView cOUITabView;
        float f10;
        int iRound = Math.round(i7 + f2);
        if (iRound < 0) {
            return;
        }
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (iRound >= cOUISlidingTabStrip.getChildCount()) {
            return;
        }
        if (z11) {
            ValueAnimator valueAnimator = cOUISlidingTabStrip.f3977r;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                cOUISlidingTabStrip.f3977r.cancel();
            }
            cOUISlidingTabStrip.j = i7;
            cOUISlidingTabStrip.f3970k = f2;
            cOUISlidingTabStrip.h();
        } else if (cOUISlidingTabStrip.j != getSelectedTabPosition()) {
            cOUISlidingTabStrip.j = getSelectedTabPosition();
            cOUISlidingTabStrip.h();
        }
        ValueAnimator valueAnimator2 = this.f4001p0;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f4001p0.cancel();
        }
        scrollTo(k(f2, i7), 0);
        if (!z10) {
            return;
        }
        if (Math.abs(f2 - this.f3995j0) > 0.5f || f2 == 0.0f) {
            this.f3994i0 = iRound;
        }
        this.f3995j0 = f2;
        if (iRound != this.f3994i0 && isEnabled()) {
            COUITabView cOUITabView2 = (COUITabView) cOUISlidingTabStrip.getChildAt(iRound);
            if (f2 >= 0.5f) {
                cOUITabView = (COUITabView) cOUISlidingTabStrip.getChildAt(iRound - 1);
                f10 = f2 - 0.5f;
            } else {
                cOUITabView = (COUITabView) cOUISlidingTabStrip.getChildAt(iRound + 1);
                f10 = 0.5f - f2;
            }
            float f11 = f10 / 0.5f;
            TextView textView = cOUITabView.getTextView();
            ArgbEvaluator argbEvaluator = this.f4002q0;
            if (textView != null) {
                cOUITabView.getTextView().setTextColor(((Integer) argbEvaluator.evaluate(f11, Integer.valueOf(this.O), Integer.valueOf(this.N))).intValue());
            }
            if (cOUITabView2.getTextView() != null) {
                cOUITabView2.getTextView().setTextColor(((Integer) argbEvaluator.evaluate(f11, Integer.valueOf(this.N), Integer.valueOf(this.O))).intValue());
            }
        }
        if (f2 != 0.0f || iRound >= getTabCount()) {
            return;
        }
        int i10 = 0;
        while (true) {
            boolean z12 = true;
            if (i10 >= getTabCount()) {
                this.f3989c0 = true;
                return;
            }
            View childAt = cOUISlidingTabStrip.getChildAt(i10);
            COUITabView cOUITabView3 = (COUITabView) childAt;
            if (cOUITabView3.getTextView() != null) {
                cOUITabView3.getTextView().setTextColor(this.U);
            }
            if (i10 != iRound) {
                z12 = false;
            }
            childAt.setSelected(z12);
            i10++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4003r0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                p((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3988b0 = false;
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f4006u0) {
            setupWithViewPager(null);
            this.f4006u0 = false;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r7.c.e(1, getTabCount(), 0).f8511a);
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.F0;
            if (arrayList.size() > 0) {
                throw a0.c.i(arrayList, 0);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int i13;
        super.onLayout(z10, i7, i10, i11, i12);
        if (!this.f3989c0 || (i13 = this.f3994i0) < 0 || i13 >= this.J.getChildCount()) {
            return;
        }
        this.f3989c0 = false;
        scrollTo(k(0.0f, this.f3994i0), 0);
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int paddingBottom = getPaddingBottom() + getPaddingTop() + Math.round(getResources().getDisplayMetrics().density * getDefaultHeight());
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(paddingBottom, View.MeasureSpec.getSize(i10)), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i7);
        if (this.E0 == -1) {
            this.f3987a0 = (int) (size * 0.7f);
        }
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            setMeasuredDimension(0, 0);
            return;
        }
        int i11 = this.f3998m0;
        if (i11 == 0) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i10);
        } else if (i11 == 1) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i10);
        }
        setMeasuredDimension(size, getChildAt(0).getMeasuredHeight());
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ArrayList arrayList = this.F0;
            if (arrayList.size() > 0) {
                throw a0.c.i(arrayList, 0);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(ViewPager viewPager, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f4003r0;
        if (viewPager2 != null) {
            i iVar = this.f4004s0;
            if (iVar != null && (arrayList2 = viewPager2.D) != null) {
                arrayList2.remove(iVar);
            }
            g gVar = this.f4005t0;
            if (gVar != null && (arrayList = this.f4003r0.G) != null) {
                arrayList.remove(gVar);
            }
        }
        j jVar = this.f4000o0;
        ArrayList arrayList3 = this.L;
        if (jVar != null) {
            arrayList3.remove(jVar);
            this.f4000o0 = null;
        }
        if (viewPager != null) {
            this.f4003r0 = viewPager;
            if (this.f4004s0 == null) {
                this.f4004s0 = new i(this);
            }
            i iVar2 = this.f4004s0;
            iVar2.f8216c = 0;
            iVar2.d = 0;
            if (viewPager.D == null) {
                viewPager.D = new ArrayList();
            }
            viewPager.D.add(iVar2);
            j jVar2 = new j(viewPager);
            this.f4000o0 = jVar2;
            if (!arrayList3.contains(jVar2)) {
                arrayList3.add(jVar2);
            }
            viewPager.getAdapter();
            if (this.f4005t0 == null) {
                this.f4005t0 = new g(this, 0);
            }
            g gVar2 = this.f4005t0;
            gVar2.getClass();
            viewPager.a(gVar2);
            o(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.f4003r0 = null;
            m();
        }
        this.f4006u0 = z10;
    }

    public final void q() {
        this.N = this.U.getDefaultColor();
        int colorForState = this.U.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_selected}, x1.j.e(getContext(), R$attr.couiColorPrimaryText, 0));
        this.O = colorForState;
        Math.abs(Color.red(colorForState) - Color.red(this.N));
        Math.abs(Color.green(this.O) - Color.green(this.N));
        Math.abs(Color.blue(this.O) - Color.blue(this.N));
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView
    public void setEnableVibrator(boolean z10) {
        this.f3992g0 = z10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        COUITabView cOUITabView;
        super.setEnabled(z10);
        this.J.setSelectedIndicatorColor(z10 ? this.f4007v0 : this.D0);
        int i7 = 0;
        while (i7 < getTabCount()) {
            f fVar = (i7 < 0 || i7 >= getTabCount()) ? null : (f) this.K.get(i7);
            if (fVar != null && (cOUITabView = fVar.f8207b) != null) {
                cOUITabView.setEnabled(z10);
            }
            i7++;
        }
    }

    public void setIndicatorAnimTime(int i7) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip != null) {
            cOUISlidingTabStrip.setIndicatorAnimTime(i7);
        }
    }

    public void setIndicatorBackgroundColor(int i7) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.getIndicatorBackgroundPaint().setColor(i7);
    }

    public void setIndicatorBackgroundHeight(int i7) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundHeight(i7);
    }

    public void setIndicatorBackgroundPaddingLeft(int i7) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundPaddingLeft(i7);
    }

    public void setIndicatorBackgroundPaddingRight(int i7) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundPaddingRight(i7);
    }

    public void setIndicatorPadding(int i7) {
        this.f4010y0 = i7;
        requestLayout();
    }

    public void setIndicatorWidthRatio(float f2) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.J;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        this.f4011z0 = f2;
        cOUISlidingTabStrip.setIndicatorWidthRatio(f2);
    }

    @Deprecated
    public void setOnTabSelectedListener(h hVar) {
        h hVar2 = this.f3999n0;
        ArrayList arrayList = this.L;
        if (hVar2 != null) {
            arrayList.remove(hVar2);
        }
        this.f3999n0 = hVar;
        if (hVar == null || arrayList.contains(hVar)) {
            return;
        }
        arrayList.add(hVar);
    }

    public void setRequestedTabMaxWidth(int i7) {
        this.f3987a0 = i7;
        this.E0 = i7;
    }

    public void setRequestedTabMinWidth(int i7) {
        this.f3993h0 = i7;
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        l();
        this.f4001p0.addListener(animatorListener);
    }

    public void setSelectedTabIndicatorColor(int i7) {
        this.J.setSelectedIndicatorColor(i7);
        this.f4007v0 = i7;
    }

    public void setSelectedTabIndicatorHeight(int i7) {
        this.J.setSelectedIndicatorHeight(i7);
    }

    public void setTabGravity(int i7) {
    }

    public void setTabMinDivider(int i7) {
        this.f4008w0 = i7;
        requestLayout();
    }

    public void setTabMinMargin(int i7) {
        this.f4009x0 = i7;
        WeakHashMap weakHashMap = o0.f6329a;
        setPaddingRelative(i7, 0, i7, 0);
        requestLayout();
    }

    public void setTabMode(int i7) {
        if (i7 != this.f3998m0) {
            this.f3998m0 = i7;
            j();
        }
    }

    public void setTabPaddingBottom(int i7) {
        this.T = i7;
        requestLayout();
    }

    public void setTabPaddingEnd(int i7) {
        this.S = i7;
        requestLayout();
    }

    public void setTabPaddingStart(int i7) {
        this.Q = i7;
        requestLayout();
    }

    public void setTabPaddingTop(int i7) {
        this.R = i7;
        requestLayout();
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            q();
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                COUITabView cOUITabView = ((f) arrayList.get(i7)).f8207b;
                if (cOUITabView != null) {
                    cOUITabView.a();
                }
            }
        }
    }

    public void setTabTextSize(float f2) {
        if (this.J != null) {
            this.f3996k0 = f2;
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(a aVar) {
        m();
    }

    public void setUpdateindicatorposition(boolean z10) {
        this.B0 = z10;
    }

    public void setupWithViewPager(ViewPager viewPager) {
        p(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public COUITabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.tablayout.R$attr.couiTabLayoutStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i7) {
        i(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUITabLayout(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$style.COUITabLayoutBaseStyle;
        super(context, attributeSet, i7, i10);
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new c(12);
        this.f3987a0 = -1;
        this.f3994i0 = 0;
        this.f3995j0 = 0.0f;
        this.f4002q0 = new ArgbEvaluator();
        this.B0 = false;
        this.F0 = new ArrayList();
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.V = Typeface.create("sans-serif-medium", 0);
        this.W = Typeface.create("sans-serif", 0);
        setHorizontalScrollBarEnabled(false);
        COUISlidingTabStrip cOUISlidingTabStrip = new COUISlidingTabStrip(context, this);
        this.J = cOUISlidingTabStrip;
        super.addView(cOUISlidingTabStrip, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITabLayout, i7, i10);
        cOUISlidingTabStrip.setSelectedIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorHeight, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabIndicatorColor, 0);
        this.f4007v0 = color;
        cOUISlidingTabStrip.setSelectedIndicatorColor(color);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabBottomDividerColor, 0);
        this.A0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITabLayout_couiTabBottomDividerEnabled, false);
        cOUISlidingTabStrip.setBottomDividerColor(color2);
        setIndicatorBackgroundHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorBackgroundHeight, 0));
        setIndicatorBackgroundColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabIndicatorBackgroundColor, 0));
        setIndicatorBackgroundPaddingLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorBackgroundPaddingLeft, 0));
        setIndicatorBackgroundPaddingRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabIndicatorBackgroundPaddingRight, 0));
        setIndicatorWidthRatio(typedArrayObtainStyledAttributes.getFloat(R$styleable.COUITabLayout_couiTabIndicatorWidthRatio, 0.0f));
        getResources().getDimensionPixelOffset(R$dimen.coui_tablayout_default_resize_height);
        getResources().getDimensionPixelOffset(R$dimen.tablayout_long_text_view_height);
        this.f4008w0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUITabLayout_couiTabMinDivider, -1);
        this.f4009x0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUITabLayout_couiTabMinMargin, -1);
        this.f4010y0 = getResources().getDimensionPixelOffset(R$dimen.coui_tablayout_indicator_padding);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPadding, -1);
        this.Q = dimensionPixelSize;
        this.R = dimensionPixelSize;
        this.S = dimensionPixelSize;
        this.T = dimensionPixelSize;
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingStart, dimensionPixelSize);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingTop, this.R);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingEnd, this.S);
        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabPaddingBottom, this.T);
        this.Q = Math.max(0, this.Q);
        this.R = Math.max(0, this.R);
        this.S = Math.max(0, this.S);
        this.T = Math.max(0, this.T);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUITabLayout_couiTabTextAppearance, R$style.TextAppearance_Design_COUITab), androidx.appcompat.R$styleable.TextAppearance);
        try {
            this.f3996k0 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R$styleable.TextAppearance_android_textSize, 0);
            this.U = typedArrayObtainStyledAttributes2.getColorStateList(androidx.appcompat.R$styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            int i11 = R$styleable.COUITabLayout_couiTabTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                this.U = typedArrayObtainStyledAttributes.getColorStateList(i11);
            }
            int iE = x1.j.e(getContext(), R$attr.couiColorDisabledNeutral, 0);
            int i12 = R$styleable.COUITabLayout_couiTabSelectedTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                this.U = new ColorStateList(new int[][]{new int[]{R.attr.state_selected, R.attr.state_enabled}, new int[]{-16842913, -16842910}, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayObtainStyledAttributes.getColor(i12, 0), iE, this.U.getDefaultColor()});
            }
            this.f3993h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITabLayout_couiTabMinWidth, -1);
            this.I = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUITabLayout_couiTabBackground, 0);
            this.f3998m0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUITabLayout_couiTabMode, 1);
            this.f3997l0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUITabLayout_couiTabGravity, 0);
            this.f3992g0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUITabLayout_couiTabEnableVibrator, true);
            this.D0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITabLayout_couiTabIndicatorDisableColor, getResources().getColor(R$color.couiTabIndicatorDisableColor));
            int i13 = R$styleable.COUITabLayout_couiTabTextSize;
            if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                this.f3996k0 = typedArrayObtainStyledAttributes.getDimension(i13, 0.0f);
            }
            this.E0 = this.f3987a0;
            this.C0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUITabLayout_couiTabButtonMarginEnd, -1);
            typedArrayObtainStyledAttributes.recycle();
            this.d0 = context.getResources().getDimensionPixelSize(com.support.reddot.R$dimen.coui_dot_horizontal_offset);
            this.f3990e0 = context.getResources().getDimensionPixelSize(com.support.reddot.R$dimen.coui_dot_vertical_offset_only_red);
            this.f3991f0 = context.getResources().getDimensionPixelSize(com.support.reddot.R$dimen.coui_dot_vertical_offset_number_red);
            j();
            q();
            setOverScrollMode(1);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        i(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        i(view);
    }
}
