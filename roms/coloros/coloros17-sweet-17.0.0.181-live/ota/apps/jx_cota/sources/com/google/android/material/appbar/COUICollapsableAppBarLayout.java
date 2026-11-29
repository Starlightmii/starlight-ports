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
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParamsExtKt;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$styleable;
import i0.o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import y3.g;
import y3.h;
import y3.i;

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
    private static final String TAG = "COUICollapsableAppBarLayout";
    private static final String TITLE_FRACTION_STATE_KEY = "TITLE_FRACTION_STATE_KEY";
    private boolean mAutoExpand;
    private int mCollapsingToolbarHeight;
    private int mEndPaddingBottom;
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
        private float mMarkFinalPosition;
        private h mScrollSpringAnimation;
        private q0.h mScrollValueHolder;
        private boolean mShouldSnapToBottom;
        private boolean mSnapListScrollCompensationActive;
        private int mSnapListScrollCompensationEndAppBar;
        private int mSnapListScrollCompensationEndList;
        private int mSnapListScrollCompensationStartAppBar;
        private int mSnapListScrollCompensationStartList;
        private WeakReference<View> mSnapListScrollCompensationTarget;
        private boolean mUseSpring = true;

        public ScrollBehavior() {
            COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.Companion);
            this.mAttachResponse = cOUICollapsableAppBarLayoutParams.getAttachResponse();
            this.mAttachBounce = cOUICollapsableAppBarLayoutParams.getAttachBounce();
            this.mFollowResponse = cOUICollapsableAppBarLayoutParams.getFollowResponse();
            this.mFollowListResponseUp = cOUICollapsableAppBarLayoutParams.getFollowListResponseUp();
            this.mFollowListResponseDown = cOUICollapsableAppBarLayoutParams.getFollowListResponseDown();
            this.mFollowBounce = cOUICollapsableAppBarLayoutParams.getFollowBounce();
            this.mFollowHeaderResponse = cOUICollapsableAppBarLayoutParams.getFollowHeaderResponse();
            this.mFollowHeaderBounce = cOUICollapsableAppBarLayoutParams.getFollowHeaderBounce();
        }

        private void initFollowSpringAnimation(final CoordinatorLayout coordinatorLayout, final COUIAppBarLayout cOUIAppBarLayout) {
            if (this.mUseSpring) {
                if (this.mScrollValueHolder == null) {
                    this.mScrollValueHolder = new q0.h();
                }
                int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
                if (this.mScrollSpringAnimation == null) {
                    this.mScrollSpringAnimation = new h(this.mScrollValueHolder);
                    i iVar = new i();
                    iVar.b(this.mFollowResponse);
                    iVar.a(this.mFollowBounce);
                    h hVar = this.mScrollSpringAnimation;
                    hVar.f10778y = iVar;
                    float f2 = topBottomOffsetForScrollingSibling;
                    hVar.j(f2);
                    this.mMarkFinalPosition = f2;
                    this.mScrollSpringAnimation.b(new y3.f() { // from class: com.google.android.material.appbar.a
                        @Override // y3.f
                        public final void onAnimationUpdate(g gVar, float f10, float f11) {
                            this.f4200a.lambda$initFollowSpringAnimation$0(coordinatorLayout, cOUIAppBarLayout, gVar, f10, f11);
                        }
                    });
                    this.mScrollSpringAnimation.a(new b(0, this));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initFollowSpringAnimation$0(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, g gVar, float f2, float f10) {
            setHeaderTopBottomOffset(coordinatorLayout, cOUIAppBarLayout, (int) f2);
            if (this.mSnapListScrollCompensationActive) {
                snapListScrollCompensation(f2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initFollowSpringAnimation$1(g gVar, boolean z10, float f2, float f10) {
            this.mSnapListScrollCompensationActive = false;
            this.mSnapListScrollCompensationTarget = null;
            this.mMarkFinalPosition = f2;
        }

        private void snapListScrollCompensation(float f2) {
            WeakReference<View> weakReference = this.mSnapListScrollCompensationTarget;
            View view = weakReference != null ? weakReference.get() : null;
            if (view != null) {
                float f10 = this.mSnapListScrollCompensationStartAppBar;
                float f11 = this.mSnapListScrollCompensationEndAppBar;
                float f12 = this.mSnapListScrollCompensationEndList;
                float f13 = this.mSnapListScrollCompensationStartList;
                float f14 = f11 - f10;
                float f15 = 1.0f;
                if (Math.abs(f14) >= SNAP_APP_BAR_OFFSET_SPAN_EPSILON) {
                    float f16 = (f2 - f10) / f14;
                    if (f16 < 0.0f) {
                        f15 = 0.0f;
                    } else if (f16 <= 1.0f) {
                        f15 = f16;
                    }
                }
                int iRound = Math.round(okio.a.c(f12, f13, f15, f13) - (view instanceof RecyclerView ? ((RecyclerView) view).computeVerticalScrollOffset() : view.getScrollY()));
                if (iRound < 0) {
                    view.scrollBy(0, iRound);
                }
            }
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public void animateOffsetTo(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i7, float f2) {
            if (!this.mUseSpring) {
                super.animateOffsetTo(coordinatorLayout, cOUIAppBarLayout, i7, f2);
                return;
            }
            h hVar = this.mScrollSpringAnimation;
            if (hVar != null) {
                i iVar = hVar.f10778y;
                iVar.a(this.mAttachBounce);
                iVar.b(this.mAttachResponse);
                hVar.f10778y = iVar;
                float f10 = i7;
                this.mMarkFinalPosition = f10;
                this.mScrollSpringAnimation.k(f10);
            }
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
        public void prepareSnapListScrollCompensation(View view, int i7, int i10, int i11, int i12) {
            this.mSnapListScrollCompensationTarget = new WeakReference<>(view);
            this.mSnapListScrollCompensationStartAppBar = i7;
            this.mSnapListScrollCompensationEndAppBar = i10;
            this.mSnapListScrollCompensationStartList = i11;
            this.mSnapListScrollCompensationEndList = i12;
            this.mSnapListScrollCompensationActive = true;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public void snapListScrollCompensationActive(boolean z10) {
            super.snapListScrollCompensationActive(z10);
            this.mSnapListScrollCompensationActive = z10;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, com.google.android.material.appbar.COUIHeaderBehavior
        public boolean canDragView(COUIAppBarLayout cOUIAppBarLayout) {
            return super.canDragView(cOUIAppBarLayout) && (!(cOUIAppBarLayout instanceof COUICollapsableAppBarLayout) || ((COUICollapsableAppBarLayout) cOUIAppBarLayout).getMode() == 0);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public boolean fling(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i7, int i10, float f2) {
            if (!this.mUseSpring) {
                return super.fling(coordinatorLayout, cOUIAppBarLayout, i7, i10, f2);
            }
            snapToChildIfNeeded(coordinatorLayout, cOUIAppBarLayout);
            return false;
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, com.google.android.material.appbar.COUIViewOffsetBehavior, v.b
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i7) {
            if (this.mUseSpring) {
                initFollowSpringAnimation(coordinatorLayout, cOUIAppBarLayout);
            }
            if (cOUIAppBarLayout instanceof COUICollapsableAppBarLayout) {
                COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) cOUIAppBarLayout;
                if (cOUICollapsableAppBarLayout.getUpdateOffset()) {
                    setHeaderTopBottomOffset(coordinatorLayout, cOUIAppBarLayout, -cOUIAppBarLayout.getTotalScrollRange());
                    cOUICollapsableAppBarLayout.setUpdateOffset(false);
                }
            }
            return super.onLayoutChild(coordinatorLayout, cOUIAppBarLayout, i7);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, v.b
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i7, int i10, int[] iArr, int i11) {
            if ((view instanceof COUIRecyclerView) && view.getScrollY() < 0) {
                i10 = 0;
            }
            super.onNestedPreScroll(coordinatorLayout, cOUIAppBarLayout, view, i7, i10, iArr, i11);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, v.b
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i7, i10, i11, ((cOUIAppBarLayout instanceof COUICollapsableAppBarLayout) && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mMode == 1) ? 0 : i12, i13, iArr);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, v.b
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i7, int i10) {
            this.mLastStartedType = i10;
            return super.onStartNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, view2, i7, i10);
        }

        @Override // com.google.android.material.appbar.COUIDividerAppBarLayout.DividerBehavior, com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, v.b
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i7) {
            if (cOUIAppBarLayout.getChildCount() > 0) {
                if (cOUIAppBarLayout.getChildAt(0) instanceof COUICollapsingToolbarLayout) {
                    int scrollFlags = ((COUIAppBarLayout.LayoutParams) cOUIAppBarLayout.getChildAt(0).getLayoutParams()).getScrollFlags() & 17;
                    boolean z10 = scrollFlags == 17 && contentInScreen(view) && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mCollapsable;
                    this.mShouldSnapToBottom = z10;
                    this.mShouldSnapToBottom = z10 && ((COUICollapsableAppBarLayout) cOUIAppBarLayout).mAutoExpand;
                    if (COUICollapsableAppBarLayout.DEBUG) {
                        StringBuilder sb = new StringBuilder("((mLastStartedType == ViewCompat.TYPE_TOUCH) || (type == ViewCompat.TYPE_NON_TOUCH)) = ");
                        sb.append(this.mLastStartedType == 0 || i7 == 1);
                        sb.append("\n((snapFlag & LayoutParams.FLAG_SNAP) == LayoutParams.FLAG_SNAP) = ");
                        sb.append(scrollFlags == 17);
                        sb.append("\n(contentInScreen(target)) = ");
                        sb.append(contentInScreen(view));
                        sb.append("\n(((COUICollapsableAppBarLayout) abl).mCollapsable = ");
                        sb.append(((COUICollapsableAppBarLayout) cOUIAppBarLayout).mCollapsable);
                        Log.d(COUICollapsableAppBarLayout.TAG, sb.toString());
                    }
                }
            }
            super.onStopNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i7);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int scroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i7, int i10, int i11, int i12) {
            h hVar;
            if (Math.abs(i7) <= 1) {
                return 0;
            }
            if (!this.mUseSpring || (hVar = this.mScrollSpringAnimation) == null) {
                return super.scroll(coordinatorLayout, cOUIAppBarLayout, i7, i10, i11, i12);
            }
            if (!hVar.f10770h) {
                q0.h hVar2 = this.mScrollValueHolder;
                this.mMarkFinalPosition = hVar2 != null ? hVar2.f8379a : getTopBottomOffsetForScrollingSibling();
            }
            float f2 = this.mMarkFinalPosition;
            float fMax = Math.max(i10, Math.min(i11, f2 - i7));
            this.mMarkFinalPosition = fMax;
            float f10 = this.mFollowBounce;
            float f11 = i7 > 0 ? this.mFollowListResponseUp : this.mFollowListResponseDown;
            if (i12 == 1) {
                f10 = this.mFollowHeaderBounce;
                f11 = this.mFollowHeaderResponse;
            }
            h hVar3 = this.mScrollSpringAnimation;
            i iVar = hVar3.f10778y;
            iVar.a(f10);
            iVar.b(f11);
            hVar3.f10778y = iVar;
            this.mScrollSpringAnimation.k(fMax);
            return Math.round(f2 - fMax);
        }
    }

    public COUICollapsableAppBarLayout(Context context) {
        this(context, null);
    }

    private void adjustPaddingBottom(int i7, boolean z10) {
        float totalScrollRange = getTotalScrollRange();
        if (z10 || !(totalScrollRange == 0.0f || this.mStartPaddingBottom == this.mEndPaddingBottom)) {
            float fAbs = Math.abs(i7) / totalScrollRange;
            int i10 = this.mStartPaddingBottom;
            translateDivider(-(i10 + ((int) ((this.mEndPaddingBottom - i10) * fAbs))));
        }
    }

    private void adjustSubtitleIfNeed(int i7) {
        View viewFindSubtitleContentView = findSubtitleContentView();
        int dimensionPixelOffset = 0;
        boolean z10 = viewFindSubtitleContentView != null && viewFindSubtitleContentView.getVisibility() == 0;
        if (findCollapsingToolbarLayout() == null || !z10) {
            return;
        }
        float fAbs = Math.abs(i7) / getTotalScrollRange();
        float f2 = this.mSubtitleHideEnable ? 1.0f - fAbs : 1.0f;
        ViewGroup.LayoutParams layoutParams = viewFindSubtitleContentView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
                dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_compat);
            } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), v5.f.h(getContext()))) {
                dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_medium);
            } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), v5.f.h(getContext()))) {
                dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.toolbar_normal_padding_left_expanded);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.getMarginStart() != dimensionPixelOffset) {
                marginLayoutParams.setMarginStart(dimensionPixelOffset);
                viewFindSubtitleContentView.setLayoutParams(layoutParams);
            }
        }
        if (!Float.isNaN(fAbs)) {
            viewFindSubtitleContentView.setTranslationY((1.0f - fAbs) * (this.mEndPaddingBottom - this.mStartPaddingBottom));
            viewFindSubtitleContentView.setAlpha(f2);
        }
        applySubtitleMaxWidthToMatchToolbarTitle();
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
        WeakHashMap weakHashMap = o0.f6329a;
        if (getLayoutDirection() == 1) {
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

    private View findCollapsingToolbarLayout() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getUpdateOffset() {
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

    private boolean isCollapsed() {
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

    private void setScrollFlags(int i7) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            COUIAppBarLayout.LayoutParams layoutParams = (COUIAppBarLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.setScrollFlags(i7);
            childAt.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateOffset(boolean z10) {
        this.mUpdateOffset = z10;
    }

    private void updateIconViewLocationIfNeed(float f2) {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout instanceof COUICollapsingToolbarLayout) {
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = (COUICollapsingToolbarLayout) viewFindCollapsingToolbarLayout;
            cOUICollapsingToolbarLayout.mCollapsingTextHelper.setExpansionFraction(f2);
            cOUICollapsingToolbarLayout.updateIconViewLocationIfNeed();
        }
    }

    public void enableAutoExpand(boolean z10) {
        this.mAutoExpand = z10;
    }

    public View findSubtitleContentView() {
        return findViewById(R$id.coui_appbar_subtitle_content);
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout, com.google.android.material.appbar.COUIAppBarLayout, v.a
    public v.b getBehavior() {
        return new ScrollBehavior();
    }

    @Override // com.google.android.material.appbar.COUIDividerAppBarLayout
    public int getDividerScrollRange() {
        View viewFindCollapsingToolbarLayout = findCollapsingToolbarLayout();
        if (viewFindCollapsingToolbarLayout != null) {
            int i7 = this.mMode;
            if (i7 == 0) {
                return getTotalScrollRange();
            }
            if (i7 == 1) {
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
        post(new e(1, this));
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (findSubtitleContentView() != null) {
            findSubtitleContentView().setTranslationY(-this.mStartPaddingBottom);
        }
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        applySubtitleMaxWidthToMatchToolbarTitle();
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i7, int i10) {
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
                    viewFindSubtitleContentView.measure(i7, i10);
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
        super.onMeasure(i7, i10);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout
    public void onOffsetChanged(int i7) {
        super.onOffsetChanged(i7);
        if (i7 == this.mOffset) {
            return;
        }
        if (this.mMode == 0) {
            this.mScrollDyByOffset = Math.max(0, -i7);
        }
        this.mOffset = i7;
        onDividerChanged();
        adjustPaddingBottom(i7, false);
        adjustSubtitleIfNeed(i7);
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

    public void setEndPaddingBottom(int i7) {
        this.mEndPaddingBottom = i7;
        adjustPaddingBottom(this.mOffset, true);
    }

    public void setMode(int i7) {
        if (this.mMode == i7) {
            return;
        }
        if (i7 == 0) {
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
        } else if (i7 == 1) {
            this.mCollapsable = false;
            setExpanded(false);
            setScrollFlags(19);
            this.mScrollDyByOffset = 0;
            if (isCollapsed()) {
                updateIconViewLocationIfNeed(1.0f);
            } else {
                this.mNeedUpdateModeAfterOffsetChanged = true;
            }
            onDividerChanged();
        } else if (i7 == 2) {
            this.mCollapsable = false;
            setExpanded(true);
            this.mScrollDyByOffset = 0;
            if (isExpanded()) {
                setScrollFlags(0);
                updateIconViewLocationIfNeed(0.0f);
            } else {
                this.mNeedUpdateModeAfterOffsetChanged = true;
            }
            onDividerChanged();
        }
        this.mMode = i7;
    }

    public void setStartPaddingBottom(int i7) {
        this.mStartPaddingBottom = i7;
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
        init(attributeSet);
    }

    public COUICollapsableAppBarLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mMode = 0;
        this.mCollapsingToolbarHeight = 0;
        this.mSubtitleViewHeight = 0;
        this.mAutoExpand = true;
        this.mUpdateOffset = false;
        this.mNeedUpdateModeAfterOffsetChanged = false;
        init(attributeSet);
    }
}
