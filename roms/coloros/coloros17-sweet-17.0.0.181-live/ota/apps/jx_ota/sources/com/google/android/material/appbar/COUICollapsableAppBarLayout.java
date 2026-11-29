package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.f0;
import androidx.core.view.t0;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.j1;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParamsExtKt;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUICollapsableAppBarLayout extends COUIDividerAppBarLayout {
    private static boolean DEBUG = false;
    public static final int DEFAULT_SCROLL_FLAG = 19;
    public static final int MODE_COLLAPSABLE = 0;
    public static final int MODE_FIXED_COLLAPSED = 1;
    public static final int MODE_FIXED_EXPANDED = 2;
    private static final String MODE_STATE_KEY = "MODE_STATE_KEY";
    private static final String OFFSET_STATE_KEY = "OFFSET_STATE_KEY";
    private static final String SUPER_STATE_KEY = "SUPER_STATE_KEY";
    private static final String TAG = "COUICollAppBarLayout";
    private static final String TITLE_FRACTION_STATE_KEY = "TITLE_FRACTION_STATE_KEY";
    private static final String TOTAL_SCROLL_RANGE = "TOTAL_SCROLL_RANGE";
    private boolean mAutoExpand;
    private int mCollapsingToolbarHeight;
    private int mEndPaddingBottom;
    private final j1 mFixedModeDividerScrollListener;
    private RecyclerView mFixedModeScrollTarget;
    private int mMode;
    private boolean mNeedUpdateModeAfterOffsetChanged;
    private int mOffset;
    private int mStartPaddingBottom;
    private boolean mSubtitleHideEnable;
    private Integer mSubtitleOriginalLpWidth;
    private int mSubtitleViewHeight;
    private boolean mUpdateOffset;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    public static class ScrollBehavior extends COUIDividerAppBarLayout.DividerBehavior {
        private static final float SNAP_APP_BAR_OFFSET_SPAN_EPSILON = 1.0E-4f;
        private float mAttachBounce;
        private float mAttachResponse;
        private float mFollowBounce;
        private float mFollowHeaderBounce;
        private float mFollowHeaderResponse;
        private float mFollowListResponseDown;
        private float mFollowListResponseUp;
        private float mFollowResponse;
        private int mLastStartedType;
        private boolean mShouldSnapToBottom;
        private boolean mUseSpring = true;

        public ScrollBehavior() {
            COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.INSTANCE);
            this.mAttachResponse = cOUICollapsableAppBarLayoutParams.getAttachResponse();
            this.mAttachBounce = cOUICollapsableAppBarLayoutParams.getAttachBounce();
            this.mFollowResponse = cOUICollapsableAppBarLayoutParams.getFollowResponse();
            this.mFollowListResponseUp = cOUICollapsableAppBarLayoutParams.getFollowListResponseUp();
            this.mFollowListResponseDown = cOUICollapsableAppBarLayoutParams.getFollowListResponseDown();
            this.mFollowBounce = cOUICollapsableAppBarLayoutParams.getFollowBounce();
            this.mFollowHeaderResponse = cOUICollapsableAppBarLayoutParams.getFollowHeaderResponse();
            this.mFollowHeaderBounce = cOUICollapsableAppBarLayoutParams.getFollowHeaderBounce();
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public void animateOffsetWithDuration(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i9, int i10) {
            if (!this.mUseSpring) {
                super.animateOffsetWithDuration(coordinatorLayout, cOUIAppBarLayout, i9, i10);
                return;
            }
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            if (COUICollapsableAppBarLayout.DEBUG) {
                StringBuilder sbT = androidx.view.e.t("animateOffsetWithDuration offset: ", i9, " (spring; duration=", i10, " ignored) currentOffset=");
                sbT.append(topBottomOffsetForScrollingSibling);
                e2.a.a(COUICollapsableAppBarLayout.TAG, sbT.toString());
            }
            if (topBottomOffsetForScrollingSibling == i9) {
                return;
            }
            setHeaderTopBottomOffsetInternal(coordinatorLayout, cOUIAppBarLayout, i9, Integer.MIN_VALUE, CborTagType.MAX_VALUE, true, this.mAttachBounce, this.mAttachResponse, true, false);
        }

        public boolean contentInScreen(View view) {
            return (view.canScrollVertically(1) || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, com.google.android.material.appbar.COUIHeaderBehavior
        public int getTopBottomOffsetForScrollingSibling() {
            if (!this.mShouldSnapToBottom) {
                return super.getTopBottomOffsetForScrollingSibling();
            }
            this.mShouldSnapToBottom = false;
            return 0;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public boolean isUseSpring() {
            return this.mUseSpring;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, com.google.android.material.appbar.COUIHeaderBehavior
        public boolean canDragView(COUIAppBarLayout cOUIAppBarLayout) {
            if (!(cOUIAppBarLayout instanceof COUICollapsableAppBarLayout)) {
                return false;
            }
            COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) cOUIAppBarLayout;
            if (cOUICollapsableAppBarLayout.getMode() == 0 && !cOUICollapsableAppBarLayout.isCollapsed()) {
                return super.canDragView(cOUIAppBarLayout);
            }
            return false;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public boolean fling(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i9, int i10, float f3) {
            if (COUICollapsableAppBarLayout.DEBUG) {
                e2.a.a(COUICollapsableAppBarLayout.TAG, "COUIAppBarLayout.fling : ");
            }
            if (!this.mUseSpring) {
                return super.fling(coordinatorLayout, cOUIAppBarLayout, i9, i10, f3);
            }
            snapToChildIfNeeded(coordinatorLayout, cOUIAppBarLayout);
            return false;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9, int i10, int[] iArr, int i11) {
            if ((view instanceof COUIRecyclerView) && view.getScrollY() < 0) {
                i10 = 0;
            }
            super.onNestedPreScroll(coordinatorLayout, cOUIAppBarLayout, view, i9, i10, iArr, i11);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i9, i10, i11, ((cOUIAppBarLayout instanceof COUICollapsableAppBarLayout) && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mMode == 1) ? 0 : i12, i13, iArr);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i9, int i10) {
            this.mLastStartedType = i10;
            return super.onStartNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, view2, i9, i10);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9) {
            if (cOUIAppBarLayout.getChildCount() > 0) {
                if (cOUIAppBarLayout.getChildAt(0) instanceof COUICollapsingToolbarLayout) {
                    int scrollFlags = ((COUIAppBarLayout.LayoutParams) cOUIAppBarLayout.getChildAt(0).getLayoutParams()).getScrollFlags() & 17;
                    boolean z10 = scrollFlags == 17 && contentInScreen(view) && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mCollapsable;
                    this.mShouldSnapToBottom = z10;
                    this.mShouldSnapToBottom = z10 && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mAutoExpand;
                    if (COUICollapsableAppBarLayout.DEBUG) {
                        StringBuilder sb2 = new StringBuilder("((mLastStartedType == ViewCompat.TYPE_TOUCH) || (type == ViewCompat.TYPE_NON_TOUCH)) = ");
                        sb2.append(this.mLastStartedType == 0 || i9 == 1);
                        sb2.append("\n((snapFlag & LayoutParams.FLAG_SNAP) == LayoutParams.FLAG_SNAP) = ");
                        sb2.append(scrollFlags == 17);
                        sb2.append("\n(contentInScreen(target)) = ");
                        sb2.append(contentInScreen(view));
                        sb2.append("\n(((COUICollapsableAppBarLayout) abl).mCollapsable = ");
                        sb2.append(((COUICollapsableAppBarLayout) cOUIAppBarLayout).mCollapsable);
                        sb2.append("\nmShouldSnapToBottom = ");
                        sb2.append(this.mShouldSnapToBottom);
                        e2.a.a(COUICollapsableAppBarLayout.TAG, sb2.toString());
                    }
                }
            }
            super.onStopNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i9);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int scroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i9, int i10, int i11, int i12) {
            float f3;
            float f10;
            if (COUICollapsableAppBarLayout.DEBUG) {
                e2.a.a(COUICollapsableAppBarLayout.TAG, "COUICollapsableAppBarLayout.scroll dy : " + i9);
            }
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling() - i9;
            if (i12 == 1) {
                f10 = this.mFollowHeaderBounce;
                f3 = this.mFollowHeaderResponse;
            } else {
                float f11 = this.mFollowBounce;
                f3 = i9 > 0 ? this.mFollowListResponseUp : this.mFollowListResponseDown;
                f10 = f11;
            }
            return setHeaderTopBottomOffset(coordinatorLayout, cOUIAppBarLayout, topBottomOffsetForScrollingSibling, i10, i11, this.mUseSpring, f10, f3, false);
        }
    }

    static {
        DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
    }

    public COUICollapsableAppBarLayout(Context context) {
        this(context, null);
    }

    private void adjustPaddingBottom(int i9, boolean z10) {
        float totalScrollRange = getTotalScrollRange();
        if (z10 || !(totalScrollRange == 0.0f || this.mStartPaddingBottom == this.mEndPaddingBottom)) {
            float fAbs = Math.abs(i9) / totalScrollRange;
            int i10 = this.mStartPaddingBottom;
            translateDivider(-(i10 + ((int) ((this.mEndPaddingBottom - i10) * fAbs))));
        }
    }

    private void adjustSubtitleIfNeed(int i9) {
        View viewFindSubtitleContentView = findSubtitleContentView();
        int dimensionPixelOffset = 0;
        boolean z10 = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        boolean z11 = findCollapsingToolbarLayout() != null;
        int totalScrollRange = getTotalScrollRange();
        if (z11 && z10 && totalScrollRange != 0) {
            float fAbs = Math.abs(i9) / totalScrollRange;
            float f3 = this.mSubtitleHideEnable ? 1.0f - fAbs : 1.0f;
            ViewGroup.LayoutParams layoutParams = viewFindSubtitleContentView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
                    dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_compat);
                } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), b3.d.f(getContext()))) {
                    dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_medium);
                } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), b3.d.f(getContext()))) {
                    dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_expanded);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.getMarginStart() != dimensionPixelOffset) {
                    marginLayoutParams.setMarginStart(dimensionPixelOffset);
                    viewFindSubtitleContentView.setLayoutParams(layoutParams);
                }
            }
            if (DEBUG) {
                e2.a.a(TAG, "adjustSubtitleIfNeed fraction: " + fAbs + " alpha: " + f3);
            }
            if (!Float.isNaN(fAbs)) {
                viewFindSubtitleContentView.setTranslationY((1.0f - fAbs) * (this.mEndPaddingBottom - this.mStartPaddingBottom));
                viewFindSubtitleContentView.setAlpha(f3);
            }
            applySubtitleMaxWidthToMatchToolbarTitle();
        }
    }

    private void adjustSubtitleWithAlpha(int i9, int i10) {
        View viewFindSubtitleContentView = findSubtitleContentView();
        boolean z10 = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        if (findCollapsingToolbarLayout() == null || !z10 || i10 == 0) {
            return;
        }
        float fAbs = Math.abs(i9) / i10;
        float f3 = this.mSubtitleHideEnable ? 1.0f - fAbs : 1.0f;
        if (DEBUG) {
            e2.a.a(TAG, "adjustSubtitleWithAlpha fraction: " + fAbs + " alpha: " + f3);
        }
        if (Float.isNaN(fAbs)) {
            return;
        }
        viewFindSubtitleContentView.setTranslationY((1.0f - fAbs) * (this.mEndPaddingBottom - this.mStartPaddingBottom));
        viewFindSubtitleContentView.setAlpha(f3);
    }

    private void applySubtitleMaxWidthToMatchToolbarTitle() {
        View viewFindSubtitleContentView = findSubtitleContentView();
        if (viewFindSubtitleContentView == null) {
            restoreSubtitleLpWidth(null);
            return;
        }
        if (viewFindSubtitleContentView.getVisibility() == 8) {
            restoreSubtitleLpWidth(viewFindSubtitleContentView);
            return;
        }
        int[] iArr = new int[2];
        if (!resolveTitleBoundsInAppBar(iArr)) {
            restoreSubtitleLpWidth(viewFindSubtitleContentView);
            return;
        }
        int left = iArr[0];
        int right = iArr[1];
        WeakHashMap weakHashMap = t0.f1408a;
        if (f0.d(this) == 1) {
            right = viewFindSubtitleContentView.getRight();
        } else {
            left = viewFindSubtitleContentView.getLeft();
        }
        int iMax = Math.max(0, right - left);
        ViewGroup.LayoutParams layoutParams = viewFindSubtitleContentView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (iMax == 0) {
            restoreSubtitleLpWidth(viewFindSubtitleContentView);
            return;
        }
        if (this.mSubtitleOriginalLpWidth == null) {
            this.mSubtitleOriginalLpWidth = Integer.valueOf(layoutParams.width);
        }
        if (layoutParams.width != iMax) {
            layoutParams.width = iMax;
            viewFindSubtitleContentView.setLayoutParams(layoutParams);
        }
    }

    private int computeFixedModeListScrollOffset(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() == null || recyclerView.getChildCount() == 0) {
            return 0;
        }
        View childAt = recyclerView.getChildAt(0);
        int iJ = e1.J(childAt);
        int dividerScrollRange = getDividerScrollRange();
        return iJ > 0 ? dividerScrollRange : Math.min(Math.max(0, recyclerView.getPaddingTop() - childAt.getTop()), dividerScrollRange);
    }

    private View findCollapsingToolbarLayout() {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof COUICollapsingToolbarLayout) {
                return childAt;
            }
        }
        return null;
    }

    private float getExpansionFraction() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            return ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).mCollapsingTextHelper.getExpansionFraction();
        }
        return 0.0f;
    }

    private boolean getUpdateOffset() {
        return this.mUpdateOffset;
    }

    private void init(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUICollapsableAppBarLayout);
        this.mMode = typedArrayObtainStyledAttributes.getInt(R$styleable.COUICollapsableAppBarLayout_mode, 0);
        this.mSubtitleHideEnable = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICollapsableAppBarLayout_subtitleHideEnable, true);
        this.mStartPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICollapsableAppBarLayout_startPaddingBottom, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_start_padding_bottom));
        this.mEndPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICollapsableAppBarLayout_endPaddingBottom, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_end_padding_bottom));
        if (this.mMode == 0) {
            this.mCollapsable = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCollapsed() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            return ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).isCollapsed();
        }
        return false;
    }

    private boolean isExpanded() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            return ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).isExpanded();
        }
        return false;
    }

    private boolean resolveTitleBoundsInAppBar(int[] iArr) {
        if (iArr.length < 2) {
            return false;
        }
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (!(viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout)) {
            return false;
        }
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = (COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout;
        if (!cOUICollapsingToolbarLayout.isTitleEnabled()) {
            return false;
        }
        RectF rectF = cOUICollapsingToolbarLayout.getCollapsingTextHelper().currentBounds;
        if (rectF.right <= rectF.left) {
            return false;
        }
        int iRound = Math.round(rectF.left) + cOUICollapsingToolbarLayout.getLeft();
        int iRound2 = Math.round(rectF.right) + cOUICollapsingToolbarLayout.getLeft();
        if (iRound2 <= iRound) {
            return false;
        }
        iArr[0] = iRound;
        iArr[1] = iRound2;
        return true;
    }

    private void restoreSubtitleLpWidth(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (this.mSubtitleOriginalLpWidth != null && view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width != this.mSubtitleOriginalLpWidth.intValue()) {
            layoutParams.width = this.mSubtitleOriginalLpWidth.intValue();
            view.setLayoutParams(layoutParams);
        }
        this.mSubtitleOriginalLpWidth = null;
    }

    private void setScrollFlags(int i9) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            COUIAppBarLayout.LayoutParams layoutParams = (COUIAppBarLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.setScrollFlags(i9);
            childAt.setLayoutParams(layoutParams);
        }
    }

    private void setUpdateOffset(boolean z10) {
        this.mUpdateOffset = z10;
    }

    private void unbindFixedModeDividerScrollListener() {
        RecyclerView recyclerView = this.mFixedModeScrollTarget;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.mFixedModeDividerScrollListener);
            this.mFixedModeScrollTarget = null;
        }
    }

    private void updateIconViewLocationIfNeed(float f3) {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = (COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout;
            cOUICollapsingToolbarLayout.mCollapsingTextHelper.setExpansionFraction(f3);
            cOUICollapsingToolbarLayout.updateIconViewLocationIfNeed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean usesFixedModeListScrollDivider() {
        int i9 = this.mMode;
        return i9 == 1 || i9 == 2;
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public void bindRecyclerView(RecyclerView recyclerView) {
        unbindFixedModeDividerScrollListener();
        super.bindRecyclerView(recyclerView);
        if (recyclerView != null) {
            this.mFixedModeScrollTarget = recyclerView;
            recyclerView.addOnScrollListener(this.mFixedModeDividerScrollListener);
            onDividerChanged();
        }
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public int computeDividerTotalScrollDy() {
        if (!usesFixedModeListScrollDivider()) {
            return super.computeDividerTotalScrollDy();
        }
        RecyclerView recyclerView = this.mTargetView;
        if (recyclerView != null) {
            return Math.min(computeFixedModeListScrollOffset(recyclerView), getDividerScrollRange());
        }
        return 0;
    }

    public void enableAutoExpand(boolean z10) {
        this.mAutoExpand = z10;
    }

    public View findSubtitleContentView() {
        return findViewById(R$id.coui_appbar_subtitle_content);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, p.a
    public p.b getBehavior() {
        return new ScrollBehavior();
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public int getDividerScrollRange() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout != null) {
            int i9 = this.mMode;
            if (i9 == 0) {
                return getTotalScrollRange();
            }
            if (i9 == 1) {
                return viewFindCollapsingToolbarLayout.getMinimumHeight();
            }
            if (i9 == 2) {
                return viewFindCollapsingToolbarLayout.getMinimumHeight();
            }
        }
        return getMeasuredHeight();
    }

    public int getEndPaddingBottom() {
        return this.mEndPaddingBottom;
    }

    public int getMode() {
        return this.mMode;
    }

    public int getStartPaddingBottom() {
        return this.mStartPaddingBottom;
    }

    public boolean isSubtitleHideEnable() {
        return this.mSubtitleHideEnable;
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setMode(this.mMode);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        post(new d(this, 1));
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        unbindFixedModeDividerScrollListener();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (findSubtitleContentView() != null) {
            findSubtitleContentView().setTranslationY(-this.mStartPaddingBottom);
        }
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        applySubtitleMaxWidthToMatchToolbarTitle();
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        View viewFindSubtitleContentView = findSubtitleContentView();
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        boolean z10 = false;
        setUpdateOffset(this.mSubtitleHideEnable && isCollapsed());
        boolean z11 = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        if (viewFindCollapsingToolbarLayout != null) {
            ViewGroup.LayoutParams layoutParams = viewFindCollapsingToolbarLayout.getLayoutParams();
            if (this.mCollapsingToolbarHeight == 0) {
                this.mCollapsingToolbarHeight = layoutParams.height;
            }
            int i11 = this.mCollapsingToolbarHeight;
            if (i11 != 0) {
                if (z11) {
                    viewFindSubtitleContentView.measure(i9, i10);
                    ViewGroup.LayoutParams layoutParams2 = viewFindSubtitleContentView.getLayoutParams();
                    int i12 = this.mSubtitleViewHeight;
                    boolean z12 = (i12 == 0 || i12 == viewFindSubtitleContentView.getMeasuredHeight()) ? false : true;
                    if (this.mUpdateOffset || (z12 && isCollapsed())) {
                        z10 = true;
                    }
                    setUpdateOffset(z10);
                    if (layoutParams.height == this.mCollapsingToolbarHeight || z12) {
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            int measuredHeight = viewFindSubtitleContentView.getMeasuredHeight();
                            this.mSubtitleViewHeight = measuredHeight;
                            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -measuredHeight;
                            viewFindSubtitleContentView.setLayoutParams(layoutParams2);
                        }
                        layoutParams.height = this.mCollapsingToolbarHeight + this.mSubtitleViewHeight;
                        viewFindCollapsingToolbarLayout.setLayoutParams(layoutParams);
                    }
                } else {
                    layoutParams.height = i11;
                    viewFindCollapsingToolbarLayout.setLayoutParams(layoutParams);
                }
            }
        }
        super.onMeasure(i9, i10);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout
    public void onOffsetChanged(int i9) {
        super.onOffsetChanged(i9);
        if (i9 == this.mOffset) {
            return;
        }
        if (this.mMode == 0) {
            this.mScrollDyByOffset = Math.max(0, -i9);
        }
        this.mOffset = i9;
        onDividerChanged();
        adjustPaddingBottom(i9, false);
        adjustSubtitleWithAlpha(i9, getTotalScrollRange());
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            ((COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout).updateIconViewLocationIfNeed();
            viewFindCollapsingToolbarLayout.invalidate();
        }
        if (this.mNeedUpdateModeAfterOffsetChanged) {
            int i10 = this.mMode;
            if (i10 == 0) {
                this.mNeedUpdateModeAfterOffsetChanged = false;
            } else if (i10 == 1 && this.mOffset == (-getDividerScrollRange())) {
                updateIconViewLocationIfNeed(1.0f);
                this.mNeedUpdateModeAfterOffsetChanged = false;
            } else if (this.mMode == 2 && this.mOffset == 0) {
                setScrollFlags(0);
                updateIconViewLocationIfNeed(0.0f);
                this.mNeedUpdateModeAfterOffsetChanged = false;
            }
        }
        if (this.mTargetViewState == 2 && this.mOffset == (-getDividerScrollRange()) && !this.mTargetView.canScrollVertically(1) && !this.mTargetView.canScrollVertically(-1) && this.mMode == 0) {
            setExpanded(true);
        }
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.mOffset = bundle.getInt(OFFSET_STATE_KEY);
            this.mMode = bundle.getInt(MODE_STATE_KEY);
            updateIconViewLocationIfNeed(bundle.getFloat(TITLE_FRACTION_STATE_KEY, 0.0f));
            adjustSubtitleWithAlpha(this.mOffset, bundle.getInt(TOTAL_SCROLL_RANGE));
            parcelable = bundle.getParcelable(SUPER_STATE_KEY);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_STATE_KEY, super.onSaveInstanceState());
        bundle.putInt(OFFSET_STATE_KEY, this.mOffset);
        bundle.putInt(MODE_STATE_KEY, this.mMode);
        bundle.putFloat(TITLE_FRACTION_STATE_KEY, getExpansionFraction());
        bundle.putInt(TOTAL_SCROLL_RANGE, getTotalScrollRange());
        return bundle;
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public boolean refreshAppBar(View view) {
        boolean z10;
        boolean zRefreshAppBar = super.refreshAppBar(view);
        if (!view.canScrollVertically(1) && !view.canScrollVertically(-1) && this.mMode == 0 && isCollapsed() && this.mTargetViewState == 2) {
            setExpanded(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return zRefreshAppBar || z10;
    }

    @Deprecated
    public void refreshExpand(View view) {
        if (view.canScrollVertically(1) || view.canScrollVertically(-1) || this.mMode != 0 || !isCollapsed()) {
            return;
        }
        setExpanded(true);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public void reset() {
        super.reset();
        this.mCollapsable = true;
        setMode(0);
        setExpanded(true);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public void setDebug(boolean z10) {
        super.setDebug(z10);
        DEBUG = z10;
    }

    public void setEndPaddingBottom(int i9) {
        this.mEndPaddingBottom = i9;
        adjustPaddingBottom(this.mOffset, true);
    }

    public void setMode(int i9) {
        if (this.mMode == i9) {
            return;
        }
        if (i9 == 0) {
            this.mCollapsable = true;
            setScrollFlags(19);
            if (this.mMode == 1) {
                if (this.mScrollDyByScroll > 0) {
                    this.mScrollDyByOffset -= this.mOffset;
                    onDividerChanged();
                } else {
                    setExpanded(true);
                }
            }
            if (this.mMode == 2 && this.mScrollDyByScroll > 0) {
                this.mScrollDyByOffset -= this.mOffset;
                setExpanded(false);
            }
        } else if (i9 == 1) {
            this.mCollapsable = false;
            setExpanded(false);
            setScrollFlags(19);
            this.mScrollDyByOffset = 0;
            this.mScrollDyByOverScroll = 0;
            if (isCollapsed()) {
                updateIconViewLocationIfNeed(1.0f);
            } else {
                this.mNeedUpdateModeAfterOffsetChanged = true;
            }
            onDividerChanged();
        } else if (i9 == 2) {
            this.mCollapsable = false;
            setExpanded(true);
            this.mScrollDyByOffset = 0;
            this.mScrollDyByOverScroll = 0;
            if (isExpanded()) {
                setScrollFlags(0);
                updateIconViewLocationIfNeed(0.0f);
            } else {
                this.mNeedUpdateModeAfterOffsetChanged = true;
            }
            onDividerChanged();
        }
        this.mMode = i9;
    }

    public void setStartPaddingBottom(int i9) {
        this.mStartPaddingBottom = i9;
        adjustPaddingBottom(this.mOffset, true);
    }

    public void setSubtitleHideEnable(boolean z10) {
        if (this.mSubtitleHideEnable != z10) {
            this.mSubtitleHideEnable = z10;
            updateSubtitle();
        }
    }

    public void updateSubtitle() {
        adjustSubtitleIfNeed(this.mOffset);
    }

    public COUICollapsableAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 0;
        this.mCollapsingToolbarHeight = 0;
        this.mSubtitleViewHeight = 0;
        this.mAutoExpand = true;
        this.mUpdateOffset = false;
        this.mNeedUpdateModeAfterOffsetChanged = false;
        this.mFixedModeDividerScrollListener = new j1() { // from class: com.google.android.material.appbar.COUICollapsableAppBarLayout.1
            @Override // androidx.recyclerview.widget.j1
            public void onScrolled(RecyclerView recyclerView, int i9, int i10) {
                if (COUICollapsableAppBarLayout.this.usesFixedModeListScrollDivider()) {
                    COUICollapsableAppBarLayout.this.onDividerChanged();
                }
            }
        };
        init(attributeSet);
    }

    public COUICollapsableAppBarLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.mMode = 0;
        this.mCollapsingToolbarHeight = 0;
        this.mSubtitleViewHeight = 0;
        this.mAutoExpand = true;
        this.mUpdateOffset = false;
        this.mNeedUpdateModeAfterOffsetChanged = false;
        this.mFixedModeDividerScrollListener = new j1() { // from class: com.google.android.material.appbar.COUICollapsableAppBarLayout.1
            @Override // androidx.recyclerview.widget.j1
            public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
                if (COUICollapsableAppBarLayout.this.usesFixedModeListScrollDivider()) {
                    COUICollapsableAppBarLayout.this.onDividerChanged();
                }
            }
        };
        init(attributeSet);
    }
}
