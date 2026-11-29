package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j1;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$layout;
import com.support.toolbar.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIDividerAppBarLayout extends COUIAppBarLayout {
    private static boolean DEBUG = false;
    private static final String DIVIDER_FRACTION_STATE_KEY = "DIVIDER_FRACTION_STATE_KEY";
    private static final float MAX_FRACTION = 1.0f;
    private static final String OFFSET_DY_SCROLL_STATE_KEY = "OFFSET_DY_SCROLL_STATE_KEY";
    private static final String OVERSCROLL_DY_SCROLL_STATE_KEY = "OVERSCROLL_DY_SCROLL_STATE_KEY";
    private static final String SCROLL_DY_SCROLL_STATE_KEY = "SCROLL_DY_SCROLL_STATE_KEY";
    private static final String SUPER_STATE_KEY = "SUPER_STATE_KEY";
    private static final String TAG = "COUIDividerAppBarLayout";
    private boolean mBlurDividerSuppressed;
    protected boolean mCollapsable;
    private float mDividerEndAlpha;
    private int mDividerEndMarginHorizontal;
    private float mDividerFraction;
    private float mDividerStartAlpha;
    private int mDividerStartMarginHorizontal;
    private View mDividerView;
    private boolean mHasDivider;
    private OnDividerProgressChangedListener mOnDividerProgressChangedListener;
    private View.OnLayoutChangeListener mOnLayoutChangeListener;
    private j1 mOnScrollListener;
    protected int mScrollDyByOffset;
    protected int mScrollDyByOverScroll;
    protected int mScrollDyByScroll;
    protected RecyclerView mTargetView;
    protected int mTargetViewState;

    public static class DividerAppBarOnScrollChangedListener implements ViewTreeObserver.OnScrollChangedListener {
        private COUIAppBarLayout mAbl;
        private View mTarget;

        private DividerAppBarOnScrollChangedListener() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            View view = this.mTarget;
            if (view instanceof COUIRecyclerView) {
                int scrollY = view.getScrollY();
                ((COUIDividerAppBarLayout) this.mAbl).mScrollDyByOverScroll = Math.max(0, scrollY);
                ((COUIDividerAppBarLayout) this.mAbl).onDividerChanged();
                if (((COUIDividerAppBarLayout) this.mAbl).mScrollDyByOverScroll == 0) {
                    this.mTarget.getViewTreeObserver().removeOnScrollChangedListener(this);
                }
            }
        }

        public void setAbl(COUIAppBarLayout cOUIAppBarLayout) {
            this.mAbl = cOUIAppBarLayout;
        }

        public void setTarget(View view) {
            this.mTarget = view;
        }
    }

    public static class DividerBehavior extends COUIAppBarLayout.Behavior {
        private DividerAppBarOnScrollChangedListener mScrollChangedListener;
        private boolean mStopAfterFling = false;

        public boolean canScrollUp(View view) {
            return view.canScrollVertically(1);
        }

        @Override // p.b
        public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, float f3, float f10) {
            this.mStopAfterFling = true;
            return super.onNestedPreFling(coordinatorLayout, (View) cOUIAppBarLayout, view, f3, f10);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
            if ((cOUIAppBarLayout instanceof COUIDividerAppBarLayout) && (view instanceof COUIRecyclerView)) {
                COUIDividerAppBarLayout cOUIDividerAppBarLayout = (COUIDividerAppBarLayout) cOUIAppBarLayout;
                int i14 = cOUIDividerAppBarLayout.mScrollDyByOverScroll;
                int iMax = Math.max(0, view.getScrollY());
                cOUIDividerAppBarLayout.mScrollDyByOverScroll = iMax;
                if (i14 != iMax) {
                    cOUIDividerAppBarLayout.onDividerChanged();
                }
            }
            super.onNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i9, i10, i11, i12, i13, iArr);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i9, int i10) {
            return super.onStartNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, view2, i9, i10) || ((cOUIAppBarLayout instanceof COUIDividerAppBarLayout) && ((COUIDividerAppBarLayout) cOUIAppBarLayout).isDividerAnimEnable());
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9) {
            if (view instanceof COUIRecyclerView) {
                if (this.mScrollChangedListener == null) {
                    this.mScrollChangedListener = new DividerAppBarOnScrollChangedListener();
                }
                this.mScrollChangedListener.setTarget(view);
                this.mScrollChangedListener.setAbl(cOUIAppBarLayout);
                view.getViewTreeObserver().addOnScrollChangedListener(this.mScrollChangedListener);
            }
            if (!this.mStopAfterFling) {
                super.onStopNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i9);
            }
            this.mStopAfterFling = false;
        }
    }

    public interface OnDividerProgressChangedListener {
        void onDividerProgressChanged(float f3);
    }

    public COUIDividerAppBarLayout(Context context) {
        this(context, null);
    }

    private void bindListener() {
        RecyclerView recyclerView = this.mTargetView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(this.mOnScrollListener);
            this.mTargetView.addOnLayoutChangeListener(this.mOnLayoutChangeListener);
        } else if (DEBUG) {
            e2.a.a(TAG, "Can not find RecyclerView");
        }
    }

    private void findRecyclerView() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
            if (viewGroup.getChildAt(i9) instanceof RecyclerView) {
                this.mTargetView = (RecyclerView) viewGroup.getChildAt(i9);
                return;
            }
        }
    }

    private void init(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIDividerAppBarLayout);
        this.mHasDivider = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIDividerAppBarLayout_hasDivider, true);
        this.mDividerStartAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIDividerAppBarLayout_dividerStartAlpha, 0.0f);
        this.mDividerEndAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIDividerAppBarLayout_dividerEndAlpha, this.mHasDivider ? 1.0f : 0.0f);
        this.mDividerStartMarginHorizontal = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIDividerAppBarLayout_dividerStartMarginHorizontal, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_divider_expanded_margin_horizontal));
        this.mDividerEndMarginHorizontal = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIDividerAppBarLayout_dividerEndMarginHorizontal, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_divider_collapsed_margin_horizontal));
        typedArrayObtainStyledAttributes.recycle();
        this.mDividerEndAlpha = Math.max(0.0f, Math.min(this.mDividerEndAlpha, MAX_FRACTION));
        this.mDividerStartAlpha = Math.max(0.0f, Math.min(this.mDividerStartAlpha, MAX_FRACTION));
        setChildrenDrawingOrderEnabled(true);
        this.mOnScrollListener = new j1() { // from class: com.google.android.material.appbar.COUIDividerAppBarLayout.1
            @Override // androidx.recyclerview.widget.j1
            public void onScrollStateChanged(RecyclerView recyclerView, int i9) {
                super.onScrollStateChanged(recyclerView, i9);
                COUIDividerAppBarLayout.this.mTargetViewState = i9;
            }

            @Override // androidx.recyclerview.widget.j1
            public void onScrolled(RecyclerView recyclerView, int i9, int i10) {
                COUIDividerAppBarLayout.this.mScrollDyByScroll = recyclerView.computeVerticalScrollOffset();
                COUIDividerAppBarLayout.this.onDividerChanged();
            }
        };
        this.mOnLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.material.appbar.COUIDividerAppBarLayout.2
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                COUIDividerAppBarLayout.this.refreshAppBar(view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDividerAnimEnable() {
        return this.mDividerView != null && isDividerShown() && ((this.mDividerStartAlpha > this.mDividerEndAlpha ? 1 : (this.mDividerStartAlpha == this.mDividerEndAlpha ? 0 : -1)) != 0 || this.mDividerStartMarginHorizontal != this.mDividerEndMarginHorizontal);
    }

    private boolean isDividerShown() {
        return this.mHasDivider && !this.mBlurDividerSuppressed;
    }

    private void setDividerHorizontalMargin(int i9) {
        View view = this.mDividerView;
        if (view == null || !view.isAttachedToWindow() || this.mDividerView.getMeasuredWidth() <= 0) {
            return;
        }
        View view2 = this.mDividerView;
        view2.setPivotX(view2.getMeasuredWidth() / 2.0f);
        this.mDividerView.setScaleX((getMeasuredWidth() - (i9 * 2)) / this.mDividerView.getMeasuredWidth());
    }

    private void updateDividerVisibility() {
        if (this.mDividerView != null) {
            this.mDividerView.setVisibility(isDividerShown() ? 0 : 8);
        }
    }

    public void bindRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mTargetView;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.mOnScrollListener);
            this.mTargetView.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
        this.mTargetView = recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(this.mOnScrollListener);
            this.mTargetView.addOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
    }

    public int computeDividerTotalScrollDy() {
        return Math.max(0, this.mScrollDyByScroll) + this.mScrollDyByOffset + this.mScrollDyByOverScroll;
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, p.a
    public p.b getBehavior() {
        return new DividerBehavior();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i9, int i10) {
        int iIndexOfChild;
        View view = this.mDividerView;
        if (view != null && (iIndexOfChild = indexOfChild(view)) >= 0) {
            if (i10 == 0) {
                return iIndexOfChild;
            }
            return i10 <= iIndexOfChild ? i10 - 1 : i10;
        }
        return super.getChildDrawingOrder(i9, i10);
    }

    public float getDividerEndAlpha() {
        return this.mDividerEndAlpha;
    }

    public int getDividerEndMarginHorizontal() {
        return this.mDividerEndMarginHorizontal;
    }

    public int getDividerScrollRange() {
        return getMeasuredHeight();
    }

    public float getDividerStartAlpha() {
        return this.mDividerStartAlpha;
    }

    public int getDividerStartMarginHorizontal() {
        return this.mDividerStartMarginHorizontal;
    }

    public boolean hasDivider() {
        return this.mHasDivider;
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mDividerView == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.coui_appbar_divider_layout, (ViewGroup) this, false);
            this.mDividerView = viewInflate;
            addView(viewInflate, getChildCount());
            this.mDividerView.setAlpha(this.mDividerStartAlpha);
        }
        this.mDividerView.setBackgroundColor(a8.e.v(R$attr.couiColorDivider, getContext()));
        refreshDivider();
        updateDividerVisibility();
        this.mDividerView.setForceDarkAllowed(false);
        findRecyclerView();
        bindListener();
        setTouchscreenBlocksFocus(false);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RecyclerView recyclerView = this.mTargetView;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.mOnScrollListener);
            this.mTargetView.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        } else if (DEBUG) {
            e2.a.a(TAG, "Can not find RecyclerView");
        }
    }

    public void onDividerChanged() {
        if (DEBUG) {
            e2.a.a(TAG, "onDividerChanged: mScrollDyByScroll = " + this.mScrollDyByScroll + " mScrollDyByOffset = " + this.mScrollDyByOffset + " mScrollDyByOverScroll = " + this.mScrollDyByOverScroll);
        }
        int iComputeDividerTotalScrollDy = computeDividerTotalScrollDy();
        if (iComputeDividerTotalScrollDy < 0 || !isDividerAnimEnable()) {
            return;
        }
        float f3 = this.mDividerFraction;
        float dividerScrollRange = getDividerScrollRange();
        if (dividerScrollRange == 0.0f) {
            this.mDividerFraction = dividerScrollRange;
        } else {
            this.mDividerFraction = Math.min(iComputeDividerTotalScrollDy / dividerScrollRange, MAX_FRACTION);
        }
        float f10 = this.mDividerStartAlpha;
        float f11 = this.mDividerEndAlpha - f10;
        float f12 = this.mDividerFraction;
        float f13 = (f11 * f12) + f10;
        int i9 = this.mDividerStartMarginHorizontal;
        int i10 = i9 + ((int) ((this.mDividerEndMarginHorizontal - i9) * f12));
        View view = this.mDividerView;
        if (view != null) {
            view.setAlpha(f13);
            setDividerHorizontalMargin(i10);
        }
        OnDividerProgressChangedListener onDividerProgressChangedListener = this.mOnDividerProgressChangedListener;
        if (onDividerProgressChangedListener != null) {
            float f14 = this.mDividerFraction;
            if (f3 != f14) {
                onDividerProgressChangedListener.onDividerProgressChanged(f14);
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.mScrollDyByOffset = bundle.getInt(OFFSET_DY_SCROLL_STATE_KEY);
            this.mScrollDyByScroll = bundle.getInt(SCROLL_DY_SCROLL_STATE_KEY);
            this.mScrollDyByOverScroll = bundle.getInt(OVERSCROLL_DY_SCROLL_STATE_KEY);
            this.mDividerFraction = bundle.getFloat(DIVIDER_FRACTION_STATE_KEY);
            parcelable = bundle.getParcelable(SUPER_STATE_KEY);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_STATE_KEY, super.onSaveInstanceState());
        bundle.putInt(OFFSET_DY_SCROLL_STATE_KEY, this.mScrollDyByOffset);
        bundle.putInt(SCROLL_DY_SCROLL_STATE_KEY, this.mScrollDyByScroll);
        bundle.putInt(OVERSCROLL_DY_SCROLL_STATE_KEY, this.mScrollDyByOverScroll);
        bundle.putFloat(DIVIDER_FRACTION_STATE_KEY, this.mDividerFraction);
        return bundle;
    }

    public boolean refreshAppBar(View view) {
        int scrollY;
        if (view instanceof COUIRecyclerView) {
            scrollY = ((COUIRecyclerView) view).computeVerticalScrollOffset();
        } else {
            if (!(view instanceof COUINestedScrollView)) {
                return false;
            }
            scrollY = view.getScrollY();
        }
        if (scrollY == this.mScrollDyByScroll) {
            return false;
        }
        this.mScrollDyByScroll = scrollY;
        return true;
    }

    public void refreshDivider() {
        float f3 = this.mDividerStartAlpha;
        float f10 = this.mDividerEndAlpha - f3;
        float f11 = this.mDividerFraction;
        float f12 = (f10 * f11) + f3;
        int i9 = this.mDividerStartMarginHorizontal;
        int i10 = i9 + ((int) ((this.mDividerEndMarginHorizontal - i9) * f11));
        View view = this.mDividerView;
        if (view != null) {
            view.setBackgroundColor(a8.e.v(R$attr.couiColorDivider, getContext()));
            this.mDividerView.setAlpha(f12);
        }
        onDividerChanged();
        setDividerHorizontalMargin(i10);
        OnDividerProgressChangedListener onDividerProgressChangedListener = this.mOnDividerProgressChangedListener;
        if (onDividerProgressChangedListener != null) {
            onDividerProgressChangedListener.onDividerProgressChanged(this.mDividerFraction);
        }
    }

    public void reset() {
        this.mScrollDyByScroll = 0;
        this.mScrollDyByOffset = 0;
        this.mScrollDyByOverScroll = 0;
    }

    public void setBlurDividerSuppressed(boolean z10) {
        if (this.mBlurDividerSuppressed == z10) {
            return;
        }
        this.mBlurDividerSuppressed = z10;
        updateDividerVisibility();
    }

    public void setDebug(boolean z10) {
        DEBUG = z10;
    }

    public void setDividerEndAlpha(float f3) {
        this.mDividerEndAlpha = f3;
    }

    public void setDividerEndMarginHorizontal(int i9) {
        this.mDividerEndMarginHorizontal = i9;
    }

    public void setDividerStartAlpha(float f3) {
        this.mDividerStartAlpha = f3;
    }

    public void setDividerStartMarginHorizontal(int i9) {
        this.mDividerStartMarginHorizontal = i9;
    }

    public void setHasDivider(boolean z10) {
        this.mHasDivider = z10;
        updateDividerVisibility();
    }

    public void setOnDividerProgressChangedListener(OnDividerProgressChangedListener onDividerProgressChangedListener) {
        this.mOnDividerProgressChangedListener = onDividerProgressChangedListener;
    }

    public void translateDivider(int i9) {
        View view = this.mDividerView;
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        this.mDividerView.setTranslationY(i9);
    }

    public COUIDividerAppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIDividerAppBarLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.mCollapsable = false;
        this.mTargetViewState = 0;
        this.mTargetView = null;
        this.mDividerFraction = 0.0f;
        this.mBlurDividerSuppressed = false;
        this.mOnDividerProgressChangedListener = null;
        this.mOnScrollListener = null;
        this.mOnLayoutChangeListener = null;
        init(attributeSet);
    }
}
