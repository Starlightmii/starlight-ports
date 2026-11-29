package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class COUIFloatingScrollingViewBehavior extends COUIAppBarLayout.ScrollingViewBehavior {
    private static final boolean COUI_DEBUG;
    private static final String TAG = "COUIFloatingBehavior";
    private int mAppliedHeaderHeight;
    private View mBehaviorChild;
    private boolean mHeaderOffsetEnabled;
    private int mLastAppliedPaddingTop;
    private View.OnAttachStateChangeListener mPendingDetachCleanupListener;
    private boolean mPendingScrollRestore;
    private View.OnLayoutChangeListener mScrollingViewReadyListener;
    private int mTargetScrollOffset;
    private boolean mTransparentBgEnabled;
    private boolean mTransparentBgPending;

    static {
        COUI_DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
    }

    public COUIFloatingScrollingViewBehavior() {
        this.mAppliedHeaderHeight = 0;
        this.mTransparentBgEnabled = false;
        this.mTransparentBgPending = false;
        this.mLastAppliedPaddingTop = -1;
        this.mPendingScrollRestore = false;
        this.mTargetScrollOffset = 0;
        this.mHeaderOffsetEnabled = true;
    }

    private boolean applyHeaderOffsetToContent(View view, int i9) {
        View viewFindScrollingView = findScrollingView(view);
        if (viewFindScrollingView != null) {
            view = viewFindScrollingView;
        } else {
            if (!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() == 0) {
                if (!COUI_DEBUG) {
                    return false;
                }
                e2.a.a(TAG, "applyHeaderOffsetToContent: defer until scrolling view or children");
                return false;
            }
            if (COUI_DEBUG) {
                e2.a.a(TAG, "applyHeaderOffsetToContent: padding behavior child (non-scrollable subtree)");
            }
        }
        if (this.mLastAppliedPaddingTop >= 0 && view.getPaddingTop() == this.mLastAppliedPaddingTop && this.mAppliedHeaderHeight == i9) {
            if (COUI_DEBUG) {
                e2.a.a(TAG, "applyHeaderOffsetToContent: padding already correct, skip");
            }
            return true;
        }
        if (COUI_DEBUG) {
            e2.a.a(TAG, "applyHeaderOffsetToContent: headerHeight=" + i9);
        }
        applyPaddingHeaderOffset(view, i9);
        return true;
    }

    private void applyPaddingHeaderOffset(View view, int i9) {
        int i10;
        int paddingTop = view.getPaddingTop();
        int i11 = this.mLastAppliedPaddingTop;
        int i12 = (i11 < 0 || paddingTop != i11) ? paddingTop : i11 - this.mAppliedHeaderHeight;
        int i13 = i12 + i9;
        int i14 = i13 - paddingTop;
        boolean z10 = i11 >= 0 && (i10 = this.mAppliedHeaderHeight) > 0 && i9 != i10;
        boolean z11 = z10 && i14 != 0 && (view instanceof RecyclerView);
        if (z11) {
            this.mTargetScrollOffset = ((RecyclerView) view).computeVerticalScrollOffset();
        }
        if (COUI_DEBUG) {
            StringBuilder sbT = androidx.view.e.t("applyPaddingHeaderOffset: basePadding=", i12, ", headerHeight=", i9, ", currentPaddingTop=");
            androidx.view.e.A(sbT, paddingTop, ", paddingDelta=", i14, ", mTargetScrollOffset=");
            sbT.append(this.mTargetScrollOffset);
            sbT.append(", restoreScroll=");
            sbT.append(z11);
            sbT.append(", headerHeightChanged=");
            sbT.append(z10);
            sbT.append(", mLastAppliedPaddingTop=");
            sbT.append(this.mLastAppliedPaddingTop);
            sbT.append(", mAppliedHeaderHeight=");
            sbT.append(this.mAppliedHeaderHeight);
            sbT.append(", newPaddingTop=");
            sbT.append(i13);
            e2.a.a(TAG, sbT.toString());
        }
        view.setPadding(view.getPaddingLeft(), i13, view.getPaddingRight(), view.getPaddingBottom());
        this.mLastAppliedPaddingTop = i13;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipToPadding(false);
        }
        if (z11) {
            this.mPendingScrollRestore = true;
        }
    }

    private static COUIAppBarLayout findAppBarDependency(CoordinatorLayout coordinatorLayout, View view) {
        ArrayList arrayListO = coordinatorLayout.o(view);
        int size = arrayListO.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = (View) arrayListO.get(i9);
            if (view2 instanceof COUIAppBarLayout) {
                return (COUIAppBarLayout) view2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$restorePendingScrollOffset$1(int i9, RecyclerView recyclerView) {
        int iComputeVerticalScrollOffset = i9 - recyclerView.computeVerticalScrollOffset();
        if (COUI_DEBUG) {
            e2.a.a(TAG, "restorePendingScrollOffset: target=" + i9 + ", scrollBy dy=" + iComputeVerticalScrollOffset);
        }
        if (iComputeVerticalScrollOffset != 0) {
            recyclerView.scrollBy(0, iComputeVerticalScrollOffset);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$watchForScrollingView$0(CoordinatorLayout coordinatorLayout, View view, View view2, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int measuredHeight;
        if (COUI_DEBUG) {
            e2.a.a(TAG, "watchForScrollingView: child layout changed, retry offset");
        }
        COUIAppBarLayout cOUIAppBarLayoutFindAppBarDependency = findAppBarDependency(coordinatorLayout, view);
        if (cOUIAppBarLayoutFindAppBarDependency == null || (measuredHeight = cOUIAppBarLayoutFindAppBarDependency.getMeasuredHeight()) <= 0) {
            return;
        }
        syncHeaderOffsetWithAppBar(coordinatorLayout, view, measuredHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeScrollingViewReadyListener(View view) {
        View.OnLayoutChangeListener onLayoutChangeListener = this.mScrollingViewReadyListener;
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
            this.mScrollingViewReadyListener = null;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.mPendingDetachCleanupListener;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.mPendingDetachCleanupListener = null;
        }
        this.mBehaviorChild = null;
    }

    private void restorePendingScrollOffset(View view) {
        View viewFindScrollingView = findScrollingView(view);
        if (viewFindScrollingView instanceof RecyclerView) {
            this.mPendingScrollRestore = false;
            RecyclerView recyclerView = (RecyclerView) viewFindScrollingView;
            f fVar = new f(this.mTargetScrollOffset, recyclerView, 0);
            if (recyclerView.isComputingLayout()) {
                recyclerView.post(fVar);
            } else {
                fVar.run();
            }
        }
    }

    private void setAppBarLayoutTransparent(COUIAppBarLayout cOUIAppBarLayout) {
        cOUIAppBarLayout.setBackgroundColor(0);
        cOUIAppBarLayout.setTargetElevation(0.0f);
    }

    private void syncHeaderOffsetWithAppBar(CoordinatorLayout coordinatorLayout, View view, int i9) {
        if (i9 <= 0) {
            return;
        }
        if (!this.mHeaderOffsetEnabled) {
            this.mAppliedHeaderHeight = i9;
            removeScrollingViewReadyListener(view);
        } else if (!applyHeaderOffsetToContent(view, i9)) {
            watchForScrollingView(coordinatorLayout, view);
        } else {
            this.mAppliedHeaderHeight = i9;
            removeScrollingViewReadyListener(view);
        }
    }

    private void watchForScrollingView(final CoordinatorLayout coordinatorLayout, final View view) {
        this.mBehaviorChild = view;
        removeScrollingViewReadyListener(view);
        if (COUI_DEBUG) {
            e2.a.a(TAG, "watchForScrollingView: watching child layout changes for scrolling view");
        }
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.material.appbar.e
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                this.f5289a.lambda$watchForScrollingView$0(coordinatorLayout, view, view2, i9, i10, i11, i12, i13, i14, i15, i16);
            }
        };
        this.mScrollingViewReadyListener = onLayoutChangeListener;
        view.addOnLayoutChangeListener(onLayoutChangeListener);
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.google.android.material.appbar.COUIFloatingScrollingViewBehavior.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                COUIFloatingScrollingViewBehavior.this.removeScrollingViewReadyListener(view2);
            }
        };
        this.mPendingDetachCleanupListener = onAttachStateChangeListener;
        view.addOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    public View findScrollingView(View view) {
        if (isScrollableView(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View viewFindScrollingView = findScrollingView(viewGroup.getChildAt(i9));
            if (viewFindScrollingView != null) {
                return viewFindScrollingView;
            }
        }
        return null;
    }

    public boolean isScrollableView(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        if ((view instanceof RecyclerView) || (view instanceof NestedScrollView) || (view instanceof ScrollView) || (view instanceof HorizontalScrollView) || (view instanceof ListView) || (view instanceof GridView) || view.canScrollVertically(1)) {
            return true;
        }
        return view.canScrollVertically(-1);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, p.b
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
        if (view2 instanceof COUIAppBarLayout) {
            COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view2;
            int measuredHeight = cOUIAppBarLayout.getMeasuredHeight();
            if (this.mTransparentBgEnabled && this.mTransparentBgPending) {
                if (COUI_DEBUG) {
                    e2.a.a(TAG, "onDependentViewChanged: apply transparent AppBar bg (pending cleared)");
                }
                setAppBarLayoutTransparent(cOUIAppBarLayout);
                this.mTransparentBgPending = false;
            }
            if (measuredHeight > 0 && measuredHeight != this.mAppliedHeaderHeight) {
                if (COUI_DEBUG) {
                    e2.a.a(TAG, "onDependentViewChanged: headerHeight change " + this.mAppliedHeaderHeight + " -> " + measuredHeight);
                }
                syncHeaderOffsetWithAppBar(coordinatorLayout, view, measuredHeight);
            }
            if (COUI_DEBUG) {
                View viewFindScrollingView = findScrollingView(view);
                if (viewFindScrollingView instanceof RecyclerView) {
                    RecyclerView recyclerView = (RecyclerView) viewFindScrollingView;
                    StringBuilder sb2 = new StringBuilder("onDependentViewChanged: paddingTop=");
                    sb2.append(recyclerView.getPaddingTop());
                    sb2.append(" scrollOffset=");
                    sb2.append(recyclerView.computeVerticalScrollOffset());
                    sb2.append(" child[0].top=");
                    sb2.append(recyclerView.getChildCount() > 0 ? recyclerView.getChildAt(0).getTop() : -1);
                    sb2.append(" translationY=");
                    sb2.append(view.getTranslationY());
                    e2.a.a(TAG, sb2.toString());
                }
            }
        }
        return zOnDependentViewChanged;
    }

    @Override // p.b
    public void onDetachedFromLayoutParams() {
        View view = this.mBehaviorChild;
        if (view != null) {
            removeScrollingViewReadyListener(view);
        }
        this.mBehaviorChild = null;
        super.onDetachedFromLayoutParams();
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.COUIViewOffsetBehavior, p.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
        int measuredHeight;
        COUIAppBarLayout cOUIAppBarLayoutFindAppBarDependency = findAppBarDependency(coordinatorLayout, view);
        if (cOUIAppBarLayoutFindAppBarDependency != null && (measuredHeight = cOUIAppBarLayoutFindAppBarDependency.getMeasuredHeight()) > 0) {
            syncHeaderOffsetWithAppBar(coordinatorLayout, view, measuredHeight);
        }
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, view, i9);
        if (this.mPendingScrollRestore) {
            restorePendingScrollOffset(view);
        }
        return zOnLayoutChild;
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.COUIHeaderScrollingViewBehavior, p.b
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int i12) {
        COUIAppBarLayout cOUIAppBarLayoutFindAppBarDependency;
        int measuredHeight;
        if (this.mHeaderOffsetEnabled && (cOUIAppBarLayoutFindAppBarDependency = findAppBarDependency(coordinatorLayout, view)) != null && (measuredHeight = cOUIAppBarLayoutFindAppBarDependency.getMeasuredHeight()) > 0 && ((this.mLastAppliedPaddingTop < 0 || measuredHeight != this.mAppliedHeaderHeight) && applyHeaderOffsetToContent(view, measuredHeight))) {
            this.mAppliedHeaderHeight = measuredHeight;
        }
        return super.onMeasureChild(coordinatorLayout, view, i9, i10, i11, i12);
    }

    public void setHeaderOffsetEnabled(boolean z10) {
        this.mHeaderOffsetEnabled = z10;
    }

    public void setTransparentBg(boolean z10) {
        setTransparentBg(z10, null);
    }

    @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
    public boolean shouldHeaderOverlapScrollingChild() {
        return this.mHeaderOffsetEnabled;
    }

    public void setTransparentBg(boolean z10, COUIAppBarLayout cOUIAppBarLayout) {
        this.mTransparentBgEnabled = z10;
        this.mTransparentBgPending = z10;
        if (!z10 || cOUIAppBarLayout == null || cOUIAppBarLayout.getMeasuredHeight() <= 0) {
            return;
        }
        setAppBarLayoutTransparent(cOUIAppBarLayout);
        this.mTransparentBgPending = false;
    }

    public COUIFloatingScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAppliedHeaderHeight = 0;
        this.mTransparentBgEnabled = false;
        this.mTransparentBgPending = false;
        this.mLastAppliedPaddingTop = -1;
        this.mPendingScrollRestore = false;
        this.mTargetScrollOffset = 0;
        this.mHeaderOffsetEnabled = true;
    }
}
