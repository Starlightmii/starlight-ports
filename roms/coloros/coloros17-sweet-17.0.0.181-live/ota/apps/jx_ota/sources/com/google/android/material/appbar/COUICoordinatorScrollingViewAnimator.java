package com.google.android.material.appbar;

import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class COUICoordinatorScrollingViewAnimator {
    private static final boolean DEBUG;
    private static final int DEFAULT_BASE_OFFSET = 0;
    private static final String TAG = "COUICoordinatorAnim";
    private int mBaseOffset;
    private final View mChild;
    private final COUIViewOffsetHelper mChildHelper;
    private final View mDependency;
    private final COUIViewOffsetHelper mDependencyHelper;
    private final COUIViewOffsetHelper.OnOffsetChangedListener mDependencyOffsetListener = new COUIViewOffsetHelper.OnOffsetChangedListener() { // from class: com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.1
        @Override // com.google.android.material.appbar.COUIViewOffsetHelper.OnOffsetChangedListener
        public void onOffsetAnimating(COUIViewOffsetHelper cOUIViewOffsetHelper, int i9, float f3, float f10) {
            COUICoordinatorScrollingViewAnimator.this.animateChildOffset(f3, f10);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetHelper.OnOffsetChangedListener
        public void onOffsetChanged(COUIViewOffsetHelper cOUIViewOffsetHelper, int i9, boolean z10) {
            if (!z10 && COUICoordinatorScrollingViewAnimator.this.mChildHelper.isAnimatingOffset()) {
                COUICoordinatorScrollingViewAnimator.this.mChildHelper.cancelAnimateOffset();
            }
            COUICoordinatorScrollingViewAnimator.this.applyChildOffsetUnchecked();
        }
    };
    private boolean mInitialized;
    private final OffsetParamsProvider mProvider;

    public interface OffsetParamsProvider {
        int getOffsetDelta();

        int getOverlapPixels();

        int getVerticalLayoutGap();
    }

    static {
        DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
    }

    public COUICoordinatorScrollingViewAnimator(View view, View view2, COUIViewOffsetHelper cOUIViewOffsetHelper, COUIViewOffsetHelper cOUIViewOffsetHelper2, OffsetParamsProvider offsetParamsProvider) {
        this.mDependency = view;
        this.mChild = view2;
        this.mDependencyHelper = cOUIViewOffsetHelper;
        this.mChildHelper = cOUIViewOffsetHelper2;
        this.mProvider = offsetParamsProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyChildOffsetUnchecked() {
        int iComputeChildTarget = computeChildTarget();
        this.mChildHelper.setTopAndBottomOffset(iComputeChildTarget);
        if (DEBUG) {
            StringBuilder sbR = androidx.view.e.r(iComputeChildTarget, "applyChildOffsetUnchecked target=", ", child.getTop()=");
            sbR.append(this.mChild.getTop());
            sbR.append(", child.getBottom()=");
            sbR.append(this.mChild.getBottom());
            e2.a.a(TAG, sbR.toString());
        }
    }

    private int computeChildTarget() {
        if (DEBUG) {
            e2.a.a(TAG, "computeChildTarget mBaseOffset=" + this.mBaseOffset + ", dependencyOffsetTop=" + this.mDependencyHelper.getTopAndBottomOffset() + ", getOffsetDelta=" + this.mProvider.getOffsetDelta() + ", getVerticalLayoutGap=" + this.mProvider.getVerticalLayoutGap() + ", getOverlapPixels=" + this.mProvider.getOverlapPixels());
        }
        return (((this.mBaseOffset + this.mDependencyHelper.getTopAndBottomOffset()) + this.mProvider.getOffsetDelta()) + this.mProvider.getVerticalLayoutGap()) - this.mProvider.getOverlapPixels();
    }

    public void animateChildOffset(float f3, float f10) {
        if (this.mInitialized) {
            int iComputeChildTarget = computeChildTarget();
            this.mChildHelper.animateTopAndBottomOffset(iComputeChildTarget, f3, f10, false);
            if (DEBUG) {
                e2.a.a(TAG, "animateChildOffset target=" + iComputeChildTarget + ", bounce=" + f3 + ", response=" + f10 + ", child.getTop()=" + this.mChild.getTop());
            }
        }
    }

    public void applyChildOffset() {
        if (this.mInitialized && !this.mChildHelper.isAnimatingOffset()) {
            int iComputeChildTarget = computeChildTarget();
            this.mChildHelper.setOffsetTopValue(iComputeChildTarget);
            this.mChildHelper.applyOffsets();
            if (DEBUG) {
                StringBuilder sbR = androidx.view.e.r(iComputeChildTarget, "applyChildOffset target=", ", child.getTop()=");
                sbR.append(this.mChild.getTop());
                sbR.append(", child.getBottom()=");
                sbR.append(this.mChild.getBottom());
                e2.a.a(TAG, sbR.toString());
            }
        }
    }

    public void initialize() {
        if (this.mInitialized) {
            return;
        }
        this.mBaseOffset = 0;
        if (DEBUG) {
            e2.a.a(TAG, "initialize baseOffset=" + this.mBaseOffset + ", dependency.getBottom()=" + this.mDependency.getBottom() + ", dependencyOffsetTop=" + this.mDependencyHelper.getTopAndBottomOffset() + ", childLayoutTop=" + this.mChildHelper.getLayoutTop());
        }
        updateChildLayoutTop(this.mDependency);
        this.mDependencyHelper.addOnOffsetChangedListener(this.mDependencyOffsetListener);
        this.mInitialized = true;
        applyChildOffset();
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public void release() {
        if (this.mInitialized) {
            this.mDependencyHelper.removeOnOffsetChangedListener(this.mDependencyOffsetListener);
            this.mChildHelper.cancelAnimateOffset();
            this.mInitialized = false;
        }
    }

    public void updateChildLayoutTop(View view) {
        this.mChildHelper.onUpdateViewLayout(view, this.mDependencyHelper.getLayoutTop());
    }
}
