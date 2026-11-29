package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;
import androidx.recyclerview.widget.x0;
import com.oplus.cota.R;

/* JADX INFO: loaded from: classes.dex */
public class COUIFloatingScrollingViewBehavior extends COUIAppBarLayout.ScrollingViewBehavior {
    private static final boolean COUI_DEBUG;
    private static final String TAG = "COUIFloatingBehavior";
    private static final int TAG_HEADER_APPLIED = 2131361793;
    private int mLastHeaderHeight;
    private boolean mNeedTransparentBg;
    private boolean mPendingTransparentApply;

    /* JADX INFO: renamed from: com.google.android.material.appbar.COUIFloatingScrollingViewBehavior$1, reason: invalid class name */
    public class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ COUIAppBarLayout val$appBarLayout;
        final /* synthetic */ View val$child;

        public AnonymousClass1(COUIAppBarLayout cOUIAppBarLayout, View view) {
            this.val$appBarLayout = cOUIAppBarLayout;
            this.val$child = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGlobalLayout$0(COUIAppBarLayout cOUIAppBarLayout, View view) {
            if (cOUIAppBarLayout.getMeasuredHeight() > 0) {
                COUIFloatingScrollingViewBehavior.this.applyHeaderOffsetToScrollingView(view, cOUIAppBarLayout.getMeasuredHeight());
                cOUIAppBarLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            final COUIAppBarLayout cOUIAppBarLayout = this.val$appBarLayout;
            final View view = this.val$child;
            cOUIAppBarLayout.post(new Runnable() { // from class: com.google.android.material.appbar.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4210a.lambda$onGlobalLayout$0(cOUIAppBarLayout, view);
                }
            });
        }
    }

    public static class HeaderItemDecoration extends x0 {
        private final int mHeaderHeight;

        public HeaderItemDecoration(int i7) {
            this.mHeaderHeight = i7;
        }

        @Override // androidx.recyclerview.widget.x0
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, p1 p1Var) {
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.top = this.mHeaderHeight;
            }
        }
    }

    static {
        COUI_DEBUG = w4.a.f10032b || Log.isLoggable(TAG, 3);
    }

    public COUIFloatingScrollingViewBehavior() {
        this.mLastHeaderHeight = 0;
        this.mNeedTransparentBg = false;
        this.mPendingTransparentApply = false;
    }

    private void applyHeaderOffset(View view, COUIAppBarLayout cOUIAppBarLayout) {
        if (cOUIAppBarLayout.getMeasuredHeight() > 0) {
            applyHeaderOffsetToScrollingView(view, cOUIAppBarLayout.getMeasuredHeight());
        } else {
            cOUIAppBarLayout.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass1(cOUIAppBarLayout, view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyHeaderOffsetToScrollingView(View view, int i7) {
        View viewFindScrollingView = findScrollingView(view);
        if (viewFindScrollingView == null) {
            Log.w(TAG, "applyHeaderOffsetToScrollingView: do not find scrollingView");
            return;
        }
        Object tag = viewFindScrollingView.getTag(R.integer.abc_config_activityShortDur);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null && num.intValue() == i7) {
            if (COUI_DEBUG) {
                Log.d(TAG, "applyHeaderOffsetToScrollingView: HeaderHeight not changed!");
            }
        } else {
            if (viewFindScrollingView instanceof RecyclerView) {
                applyRecyclerViewHeaderOffset((RecyclerView) viewFindScrollingView, i7);
            } else {
                applyPaddingHeaderOffset(viewFindScrollingView, i7);
            }
            viewFindScrollingView.setTag(R.integer.abc_config_activityShortDur, Integer.valueOf(i7));
        }
    }

    private void applyPaddingHeaderOffset(View view, int i7) {
        Object tag = view.getTag(R.integer.abc_config_activityShortDur);
        int iIntValue = tag instanceof Integer ? ((Integer) tag).intValue() : 0;
        int paddingTop = view.getPaddingTop();
        int i10 = (paddingTop - iIntValue) + i7;
        if (COUI_DEBUG) {
            a0.c.y(a0.c.r("applyPaddingHeaderOffset: previousHeader=", iIntValue, paddingTop, ", currentPadding=", ", newPadding="), i10, TAG);
        }
        view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), view.getPaddingBottom());
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipToPadding(false);
        }
    }

    private void applyRecyclerViewHeaderOffset(RecyclerView recyclerView, int i7) {
        for (int itemDecorationCount = recyclerView.getItemDecorationCount() - 1; itemDecorationCount >= 0; itemDecorationCount--) {
            if (recyclerView.getItemDecorationAt(itemDecorationCount) instanceof HeaderItemDecoration) {
                recyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
        recyclerView.addItemDecoration(new HeaderItemDecoration(i7));
        recyclerView.setClipToPadding(false);
    }

    private View findScrollingView(View view) {
        if (isScrollableView(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View viewFindScrollingView = findScrollingView(viewGroup.getChildAt(i7));
            if (viewFindScrollingView != null) {
                return viewFindScrollingView;
            }
        }
        return null;
    }

    private boolean isScrollableView(View view) {
        return (view instanceof RecyclerView) || (view instanceof ScrollView) || (view instanceof ListView) || (view instanceof GridView) || view.canScrollVertically(1) || view.canScrollVertically(-1);
    }

    private void setAppBarLayoutTransparent(COUIAppBarLayout cOUIAppBarLayout) {
        cOUIAppBarLayout.setBackgroundColor(0);
        cOUIAppBarLayout.setTargetElevation(0.0f);
    }

    @Override // com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior, v.b
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
        if (view2 instanceof COUIAppBarLayout) {
            COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view2;
            int measuredHeight = cOUIAppBarLayout.getMeasuredHeight();
            if (this.mNeedTransparentBg && this.mPendingTransparentApply) {
                if (COUI_DEBUG) {
                    Log.d(TAG, "onDependentViewChanged: apply transparent AppBar bg (pending cleared)");
                }
                setAppBarLayoutTransparent(cOUIAppBarLayout);
                this.mPendingTransparentApply = false;
            }
            if (measuredHeight > 0 && measuredHeight != this.mLastHeaderHeight) {
                if (COUI_DEBUG) {
                    Log.d(TAG, "onDependentViewChanged: headerHeight change from " + this.mLastHeaderHeight + " -> " + measuredHeight);
                }
                this.mLastHeaderHeight = measuredHeight;
                applyHeaderOffset(view, cOUIAppBarLayout);
            }
        }
        return zOnDependentViewChanged;
    }

    public void setTransparentBg(boolean z10) {
        this.mNeedTransparentBg = z10;
        this.mPendingTransparentApply = z10;
    }

    @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
    public boolean shouldHeaderOverlapScrollingChild() {
        return true;
    }

    public COUIFloatingScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastHeaderHeight = 0;
        this.mNeedTransparentBg = false;
        this.mPendingTransparentApply = false;
    }
}
