package com.coui.appcompat.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.appcompat.app.l0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j1;
import com.google.android.material.appbar.COUIAppBarLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppBarBlurOverlayBehavior extends p.b {
    private static final float ALPHA_SCROLL_THRESHOLD_DP = 30.0f;
    private static final float ALPHA_UNSET = -1.0f;
    private int mAccumulatedContentScrollPx;
    private float mAlphaScrollThresholdPx;
    private COUIAppBarLayout mAppBarLayout;
    private int mAppBarVerticalOffset;
    private View.OnScrollChangeListener mContentScrollChangeListener;
    private CoordinatorLayout mCoordinatorLayout;
    private boolean mOffsetListenerAdded;
    private AppBarBlurOverlayView mOverlayView;
    private ViewTreeObserver.OnGlobalLayoutListener mPendingScrollTargetListener;
    private boolean mScrollListenerAttached;
    private View mScrollTarget;
    private int mContentScrollBaselinePx = -1;
    private float mLastAppliedAlpha = ALPHA_UNSET;
    private final COUIAppBarLayout.OnOffsetChangedListener mOffsetChangedListener = new COUIAppBarLayout.OnOffsetChangedListener() { // from class: com.coui.appcompat.toolbar.a
        @Override // com.google.android.material.appbar.COUIAppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i9) {
            this.f4783a.lambda$new$0(cOUIAppBarLayout, i9);
        }
    };
    private final j1 mRecyclerScrollListener = new j1() { // from class: com.coui.appcompat.toolbar.AppBarBlurOverlayBehavior.1
        @Override // androidx.recyclerview.widget.j1
        public void onScrolled(RecyclerView recyclerView, int i9, int i10) {
            AppBarBlurOverlayBehavior.this.applyRecyclerViewScrollDelta(recyclerView, i10);
        }
    };

    public AppBarBlurOverlayBehavior(Context context) {
        initThresholdPx(context);
    }

    private void applyContentScrollPx(int i9) {
        COUIAppBarLayout cOUIAppBarLayout;
        if (this.mAccumulatedContentScrollPx == i9) {
            return;
        }
        this.mAccumulatedContentScrollPx = i9;
        AppBarBlurOverlayView appBarBlurOverlayView = this.mOverlayView;
        if (appBarBlurOverlayView == null || (cOUIAppBarLayout = this.mAppBarLayout) == null) {
            return;
        }
        updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
    }

    private void applyOverlayBlurVisibility(AppBarBlurOverlayView appBarBlurOverlayView, float f3) {
        this.mLastAppliedAlpha = f3;
        appBarBlurOverlayView.setAlpha(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyRecyclerViewScrollDelta(RecyclerView recyclerView, int i9) {
        if (recyclerView.getScrollY() != 0) {
            refreshOverlayAlphaFromScroll();
            return;
        }
        if (i9 == 0) {
            refreshOverlayAlphaFromScroll();
        } else if (i9 >= 0 || this.mAccumulatedContentScrollPx != 0) {
            applyContentScrollPx(Math.max(0, this.mAccumulatedContentScrollPx + i9));
        }
    }

    private void attachContentScrollChangeListener(View view) {
        if (this.mContentScrollChangeListener == null) {
            this.mContentScrollChangeListener = new View.OnScrollChangeListener() { // from class: com.coui.appcompat.toolbar.c
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view2, int i9, int i10, int i11, int i12) {
                    this.f4786a.lambda$attachContentScrollChangeListener$3(view2, i9, i10, i11, i12);
                }
            };
        }
        view.setOnScrollChangeListener(this.mContentScrollChangeListener);
    }

    private void attachContentScrollTracking(View view) {
        View viewResolveScrollableTarget = resolveScrollableTarget(view);
        if (isScrollableView(viewResolveScrollableTarget)) {
            if (this.mScrollTarget == viewResolveScrollableTarget && this.mScrollListenerAttached) {
                return;
            }
            detachContentScrollTracking();
            this.mScrollTarget = viewResolveScrollableTarget;
            if (viewResolveScrollableTarget instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) viewResolveScrollableTarget;
                recyclerView.addOnScrollListener(this.mRecyclerScrollListener);
                attachContentScrollChangeListener(recyclerView);
                applyRecyclerViewScrollDelta(recyclerView, 0);
            } else {
                attachContentScrollChangeListener(viewResolveScrollableTarget);
                syncContentScrollFromTarget(viewResolveScrollableTarget);
            }
            this.mScrollListenerAttached = true;
        }
    }

    private void bindAppBar(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, COUIAppBarLayout cOUIAppBarLayout) {
        this.mOverlayView = appBarBlurOverlayView;
        this.mCoordinatorLayout = coordinatorLayout;
        if (this.mAppBarLayout == cOUIAppBarLayout && this.mOffsetListenerAdded) {
            return;
        }
        removeOffsetListener();
        this.mAppBarLayout = cOUIAppBarLayout;
        this.mAppBarVerticalOffset = 0;
        cOUIAppBarLayout.addOnOffsetChangedListener(this.mOffsetChangedListener);
        this.mOffsetListenerAdded = true;
    }

    private int computeContentScrollOffsetPx(View view) {
        if (view instanceof NestedScrollView) {
            return ((NestedScrollView) view).computeVerticalScrollOffset();
        }
        if (view instanceof ScrollView) {
            return ((ScrollView) view).getScrollY();
        }
        return 0;
    }

    private float computeOverlayAlpha(AppBarBlurOverlayView appBarBlurOverlayView, COUIAppBarLayout cOUIAppBarLayout) {
        int iResolveScrollDistancePx;
        if (!appBarBlurOverlayView.isScrollDrivenAlphaEnabled()) {
            return appBarBlurOverlayView.getAlpha();
        }
        if (isVerticallyScrollable(cOUIAppBarLayout) && (iResolveScrollDistancePx = resolveScrollDistancePx(cOUIAppBarLayout)) > 0) {
            return Math.min(1.0f, iResolveScrollDistancePx / this.mAlphaScrollThresholdPx);
        }
        return 0.0f;
    }

    private void detachContentScrollTracking() {
        View view;
        if (this.mScrollListenerAttached && (view = this.mScrollTarget) != null) {
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).removeOnScrollListener(this.mRecyclerScrollListener);
            }
            this.mScrollTarget.setOnScrollChangeListener(null);
        }
        this.mScrollListenerAttached = false;
        this.mScrollTarget = null;
        this.mAccumulatedContentScrollPx = 0;
        this.mContentScrollBaselinePx = -1;
    }

    private void discoverScrollTarget(CoordinatorLayout coordinatorLayout) {
        View viewFindScrollingDescendant;
        View view = this.mScrollTarget;
        if (view != null && !isScrollTargetUsable(view)) {
            detachContentScrollTracking();
        }
        int childCount = coordinatorLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = coordinatorLayout.getChildAt(i9);
            if (!(childAt instanceof COUIAppBarLayout) && !(childAt instanceof AppBarBlurOverlayView) && isScrollTargetUsable(childAt) && (viewFindScrollingDescendant = findScrollingDescendant(childAt)) != null) {
                attachContentScrollTracking(viewFindScrollingDescendant);
                return;
            }
        }
    }

    private boolean ensureInitialized(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        this.mCoordinatorLayout = coordinatorLayout;
        this.mOverlayView = appBarBlurOverlayView;
        COUIAppBarLayout cOUIAppBarLayoutFindAppBar = findAppBar(coordinatorLayout, appBarBlurOverlayView);
        if (cOUIAppBarLayoutFindAppBar == null) {
            scheduleDiscoverAppBar(coordinatorLayout, appBarBlurOverlayView);
            return false;
        }
        bindAppBar(coordinatorLayout, appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        boolean zUpdateOverlayAlpha = updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar) | updateOverlayBounds(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        View view = this.mScrollTarget;
        if (view == null || !isScrollTargetUsable(view)) {
            scheduleDiscoverScrollTarget(coordinatorLayout, appBarBlurOverlayView);
        }
        return zUpdateOverlayAlpha;
    }

    private COUIAppBarLayout findAppBar(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        ArrayList arrayListO = coordinatorLayout.o(appBarBlurOverlayView);
        int size = arrayListO.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) arrayListO.get(i9);
            if (view instanceof COUIAppBarLayout) {
                return (COUIAppBarLayout) view;
            }
        }
        return findAppBarDescendant(coordinatorLayout);
    }

    private COUIAppBarLayout findAppBarDescendant(View view) {
        if (view instanceof COUIAppBarLayout) {
            return (COUIAppBarLayout) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            COUIAppBarLayout cOUIAppBarLayoutFindAppBarDescendant = findAppBarDescendant(viewGroup.getChildAt(i9));
            if (cOUIAppBarLayoutFindAppBarDescendant != null) {
                return cOUIAppBarLayoutFindAppBarDescendant;
            }
        }
        return null;
    }

    private View findScrollingDescendant(View view) {
        if (!isScrollTargetUsable(view)) {
            return null;
        }
        if (isScrollableView(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View viewFindScrollingDescendant = findScrollingDescendant(viewGroup.getChildAt(i9));
                if (viewFindScrollingDescendant != null) {
                    return viewFindScrollingDescendant;
                }
            }
        }
        return null;
    }

    private int getEffectiveRecyclerScrollPx(RecyclerView recyclerView) {
        int scrollY = recyclerView.getScrollY();
        return scrollY != 0 ? Math.max(0, this.mAccumulatedContentScrollPx + scrollY) : this.mAccumulatedContentScrollPx;
    }

    private void initThresholdPx(Context context) {
        this.mAlphaScrollThresholdPx = TypedValue.applyDimension(1, ALPHA_SCROLL_THRESHOLD_DP, context.getResources().getDisplayMetrics());
    }

    private boolean isContentScrollInteractionCapable(View view) {
        if (view.canScrollVertically(1) || view.canScrollVertically(-1)) {
            return true;
        }
        if (view instanceof RecyclerView) {
            return isRecyclerOverscrollCapable((RecyclerView) view);
        }
        return false;
    }

    private static boolean isRecyclerOverscrollCapable(RecyclerView recyclerView) {
        return recyclerView.getOverScrollMode() != 2;
    }

    private boolean isScrollTargetUsable(View view) {
        return view.getVisibility() == 0 && view.isAttachedToWindow();
    }

    private boolean isScrollableView(View view) {
        return (view instanceof RecyclerView) || (view instanceof NestedScrollView) || (view instanceof ScrollView);
    }

    private boolean isVerticallyScrollable(COUIAppBarLayout cOUIAppBarLayout) {
        if (cOUIAppBarLayout.getTotalScrollRange() > 0) {
            return true;
        }
        View view = this.mScrollTarget;
        if (view != null) {
            return isContentScrollInteractionCapable(view);
        }
        CoordinatorLayout coordinatorLayout = this.mCoordinatorLayout;
        if (coordinatorLayout == null) {
            return false;
        }
        discoverScrollTarget(coordinatorLayout);
        View view2 = this.mScrollTarget;
        if (view2 != null) {
            return isContentScrollInteractionCapable(view2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attachContentScrollChangeListener$3(View view, int i9, int i10, int i11, int i12) {
        if (i10 == i12) {
            return;
        }
        if (view instanceof RecyclerView) {
            applyRecyclerViewScrollDelta((RecyclerView) view, 0);
        } else if (isScrollableView(view)) {
            syncContentScrollFromTarget(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(COUIAppBarLayout cOUIAppBarLayout, int i9) {
        this.mAppBarVerticalOffset = i9;
        AppBarBlurOverlayView appBarBlurOverlayView = this.mOverlayView;
        if (appBarBlurOverlayView != null) {
            updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleDiscoverAppBar$1(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        COUIAppBarLayout cOUIAppBarLayoutFindAppBar = findAppBar(coordinatorLayout, appBarBlurOverlayView);
        if (cOUIAppBarLayoutFindAppBar == null) {
            return;
        }
        removePendingScrollTargetListener();
        bindAppBar(coordinatorLayout, appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        updateOverlayBounds(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayoutFindAppBar);
        scheduleDiscoverScrollTarget(coordinatorLayout, appBarBlurOverlayView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleDiscoverScrollTarget$2(CoordinatorLayout coordinatorLayout) {
        discoverScrollTarget(coordinatorLayout);
        View view = this.mScrollTarget;
        if (view != null) {
            syncContentScrollFromTarget(view);
        }
    }

    private void refreshOverlayAlphaFromScroll() {
        COUIAppBarLayout cOUIAppBarLayout;
        AppBarBlurOverlayView appBarBlurOverlayView = this.mOverlayView;
        if (appBarBlurOverlayView == null || (cOUIAppBarLayout = this.mAppBarLayout) == null) {
            return;
        }
        updateOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
    }

    private void removeOffsetListener() {
        COUIAppBarLayout cOUIAppBarLayout = this.mAppBarLayout;
        if (cOUIAppBarLayout != null && this.mOffsetListenerAdded) {
            cOUIAppBarLayout.removeOnOffsetChangedListener(this.mOffsetChangedListener);
        }
        this.mOffsetListenerAdded = false;
        this.mAppBarVerticalOffset = 0;
    }

    private void removePendingScrollTargetListener() {
        AppBarBlurOverlayView appBarBlurOverlayView;
        if (this.mPendingScrollTargetListener == null || (appBarBlurOverlayView = this.mOverlayView) == null) {
            this.mPendingScrollTargetListener = null;
            return;
        }
        ViewTreeObserver viewTreeObserver = appBarBlurOverlayView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.mPendingScrollTargetListener);
        }
        this.mPendingScrollTargetListener = null;
    }

    private int resolveContentScrollDistancePx() {
        View view = this.mScrollTarget;
        if (view instanceof RecyclerView) {
            return getEffectiveRecyclerScrollPx((RecyclerView) view);
        }
        return (view == null || (view instanceof RecyclerView)) ? this.mAccumulatedContentScrollPx : resolveNonRecyclerContentScrollPx(view);
    }

    private int resolveNonRecyclerContentScrollPx(View view) {
        int iComputeContentScrollOffsetPx = computeContentScrollOffsetPx(view);
        int i9 = this.mContentScrollBaselinePx;
        return i9 >= 0 ? Math.max(0, iComputeContentScrollOffsetPx - i9) : iComputeContentScrollOffsetPx;
    }

    private int resolveScrollDistancePx(COUIAppBarLayout cOUIAppBarLayout) {
        if (cOUIAppBarLayout.getTotalScrollRange() > 0) {
            int iAbs = Math.abs(this.mAppBarVerticalOffset);
            return iAbs > 0 ? iAbs : resolveContentScrollDistancePx();
        }
        if (this.mScrollTarget != null) {
            return resolveContentScrollDistancePx();
        }
        return 0;
    }

    private View resolveScrollableTarget(View view) {
        View viewFindScrollingDescendant;
        return (isScrollableView(view) || (viewFindScrollingDescendant = findScrollingDescendant(view)) == null) ? view : viewFindScrollingDescendant;
    }

    private void scheduleDiscoverAppBar(final CoordinatorLayout coordinatorLayout, final AppBarBlurOverlayView appBarBlurOverlayView) {
        removePendingScrollTargetListener();
        this.mPendingScrollTargetListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.coui.appcompat.toolbar.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f4784a.lambda$scheduleDiscoverAppBar$1(coordinatorLayout, appBarBlurOverlayView);
            }
        };
        appBarBlurOverlayView.getViewTreeObserver().addOnGlobalLayoutListener(this.mPendingScrollTargetListener);
    }

    private void scheduleDiscoverScrollTarget(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView) {
        COUIAppBarLayout cOUIAppBarLayout = this.mAppBarLayout;
        if (cOUIAppBarLayout == null || cOUIAppBarLayout.getTotalScrollRange() <= 0 || Math.abs(this.mAppBarVerticalOffset) <= 0) {
            discoverScrollTarget(coordinatorLayout);
            View view = this.mScrollTarget;
            if (view != null) {
                syncContentScrollFromTarget(view);
            } else {
                appBarBlurOverlayView.post(new l0(9, this, coordinatorLayout));
            }
        }
    }

    private void syncContentScrollFromTarget(View view) {
        if (isScrollableView(view)) {
            if (view instanceof RecyclerView) {
                applyRecyclerViewScrollDelta((RecyclerView) view, 0);
                return;
            }
            int iComputeContentScrollOffsetPx = computeContentScrollOffsetPx(view);
            if (!view.canScrollVertically(-1)) {
                this.mContentScrollBaselinePx = iComputeContentScrollOffsetPx;
            }
            int i9 = this.mContentScrollBaselinePx;
            if (i9 >= 0) {
                iComputeContentScrollOffsetPx = Math.max(0, iComputeContentScrollOffsetPx - i9);
            }
            applyContentScrollPx(iComputeContentScrollOffsetPx);
        }
    }

    private boolean updateOverlayAlpha(AppBarBlurOverlayView appBarBlurOverlayView, COUIAppBarLayout cOUIAppBarLayout) {
        float fComputeOverlayAlpha = computeOverlayAlpha(appBarBlurOverlayView, cOUIAppBarLayout);
        if (this.mLastAppliedAlpha == fComputeOverlayAlpha) {
            return false;
        }
        applyOverlayBlurVisibility(appBarBlurOverlayView, fComputeOverlayAlpha);
        return true;
    }

    private boolean updateOverlayBounds(AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        int top = view.getTop();
        int extraHeightPx = appBarBlurOverlayView.getExtraHeightPx() + view.getBottom();
        if (appBarBlurOverlayView.getLeft() == view.getLeft() && appBarBlurOverlayView.getRight() == view.getRight() && appBarBlurOverlayView.getTop() == top && appBarBlurOverlayView.getBottom() == extraHeightPx) {
            return false;
        }
        appBarBlurOverlayView.layout(view.getLeft(), top, view.getRight(), extraHeightPx);
        return true;
    }

    @Override // p.b
    public void onDetachedFromLayoutParams() {
        removeOffsetListener();
        detachContentScrollTracking();
        removePendingScrollTargetListener();
        this.mOverlayView = null;
        this.mAppBarLayout = null;
        this.mCoordinatorLayout = null;
        this.mLastAppliedAlpha = ALPHA_UNSET;
        super.onDetachedFromLayoutParams();
    }

    @Override // p.b
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        return view instanceof COUIAppBarLayout;
    }

    @Override // p.b
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        if (view instanceof COUIAppBarLayout) {
            return ensureInitialized(coordinatorLayout, appBarBlurOverlayView);
        }
        return false;
    }

    @Override // p.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, int i9) {
        ensureInitialized(coordinatorLayout, appBarBlurOverlayView);
        return this.mAppBarLayout != null;
    }

    @Override // p.b
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view, View view2, int i9, int i10) {
        if ((i9 & 2) == 0) {
            return false;
        }
        this.mOverlayView = appBarBlurOverlayView;
        this.mCoordinatorLayout = coordinatorLayout;
        return false;
    }

    public AppBarBlurOverlayBehavior(Context context, AttributeSet attributeSet) {
        initThresholdPx(context);
    }
}
