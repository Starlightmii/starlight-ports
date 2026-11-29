package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import i0.o0;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
abstract class COUIHeaderBehavior<V extends View> extends COUIViewOffsetBehavior<V> {
    private static final int INVALID_POINTER = -1;
    private int activePointerId;
    private Runnable flingRunnable;
    private boolean isBeingDragged;
    private int lastMotionY;
    OverScroller scroller;
    private int touchSlop;
    private VelocityTracker velocityTracker;

    public class FlingRunnable implements Runnable {
        private final V layout;
        private final CoordinatorLayout parent;

        public FlingRunnable(CoordinatorLayout coordinatorLayout, V v10) {
            this.parent = coordinatorLayout;
            this.layout = v10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.layout == null || (overScroller = COUIHeaderBehavior.this.scroller) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                COUIHeaderBehavior.this.onFlingFinished(this.parent, this.layout);
                return;
            }
            COUIHeaderBehavior cOUIHeaderBehavior = COUIHeaderBehavior.this;
            cOUIHeaderBehavior.setHeaderTopBottomOffset(this.parent, this.layout, cOUIHeaderBehavior.scroller.getCurrY());
            V v10 = this.layout;
            WeakHashMap weakHashMap = o0.f6329a;
            v10.postOnAnimation(this);
        }
    }

    public COUIHeaderBehavior() {
        this.activePointerId = -1;
        this.touchSlop = -1;
    }

    private void ensureVelocityTracker() {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
    }

    public boolean canDragView(V v10) {
        return false;
    }

    public boolean fling(CoordinatorLayout coordinatorLayout, V v10, int i7, int i10, float f2) {
        Runnable runnable = this.flingRunnable;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.flingRunnable = null;
        }
        if (this.scroller == null) {
            this.scroller = new OverScroller(v10.getContext());
        }
        this.scroller.fling(0, getTopAndBottomOffset(), 0, Math.round(f2), 0, 0, i7, i10);
        if (!this.scroller.computeScrollOffset()) {
            onFlingFinished(coordinatorLayout, v10);
            return false;
        }
        FlingRunnable flingRunnable = new FlingRunnable(coordinatorLayout, v10);
        this.flingRunnable = flingRunnable;
        WeakHashMap weakHashMap = o0.f6329a;
        v10.postOnAnimation(flingRunnable);
        return true;
    }

    public int getMaxDragOffset(V v10) {
        return -v10.getHeight();
    }

    public int getScrollRangeForDragFling(V v10) {
        return v10.getHeight();
    }

    public int getTopBottomOffsetForScrollingSibling() {
        return getTopAndBottomOffset();
    }

    public void onFlingFinished(CoordinatorLayout coordinatorLayout, V v10) {
    }

    @Override // v.b
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.isBeingDragged) {
            int i7 = this.activePointerId;
            if (i7 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i7)) == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y5 - this.lastMotionY) > this.touchSlop) {
                this.lastMotionY = y5;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.activePointerId = -1;
            int x5 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            boolean z10 = canDragView(v10) && coordinatorLayout.u(v10, x5, y6);
            this.isBeingDragged = z10;
            if (z10) {
                this.lastMotionY = y6;
                this.activePointerId = motionEvent.getPointerId(0);
                ensureVelocityTracker();
                OverScroller overScroller = this.scroller;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.scroller.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[ADDED_TO_REGION] */
    @Override // v.b
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.velocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                fling(coordinatorLayout, v10, -getScrollRangeForDragFling(v10), 0, this.velocityTracker.getYVelocity(this.activePointerId));
                z10 = true;
            }
            this.isBeingDragged = false;
            this.activePointerId = -1;
            velocityTracker = this.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.velocityTracker = null;
            }
            velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.isBeingDragged) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.activePointerId);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            int i7 = this.lastMotionY - y5;
            this.lastMotionY = y5;
            scroll(coordinatorLayout, v10, i7, getMaxDragOffset(v10), 0, 1);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i10 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.activePointerId = motionEvent.getPointerId(i10);
                this.lastMotionY = (int) (motionEvent.getY(i10) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.isBeingDragged || z10;
        z10 = false;
        this.isBeingDragged = false;
        this.activePointerId = -1;
        velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
        velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.isBeingDragged) {
        }
    }

    public int scroll(CoordinatorLayout coordinatorLayout, V v10, int i7, int i10, int i11, int i12) {
        return setHeaderTopBottomOffset(coordinatorLayout, v10, getTopBottomOffsetForScrollingSibling() - i7, i10, i11);
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v10, int i7) {
        return setHeaderTopBottomOffset(coordinatorLayout, v10, i7, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v10, int i7, int i10, int i11) {
        int iF;
        int topAndBottomOffset = getTopAndBottomOffset();
        if (i10 == 0 || topAndBottomOffset < i10 || topAndBottomOffset > i11 || topAndBottomOffset == (iF = t2.d.f(i7, i10, i11))) {
            return 0;
        }
        setTopAndBottomOffset(iF);
        return topAndBottomOffset - iF;
    }

    public COUIHeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.activePointerId = -1;
        this.touchSlop = -1;
    }
}
