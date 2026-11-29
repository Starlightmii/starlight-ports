package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.WeakHashMap;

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

        public FlingRunnable(CoordinatorLayout coordinatorLayout, V v5) {
            this.parent = coordinatorLayout;
            this.layout = v5;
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
            V v5 = this.layout;
            WeakHashMap weakHashMap = t0.f1408a;
            e0.m(v5, this);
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

    public boolean canDragView(V v5) {
        return false;
    }

    public boolean fling(CoordinatorLayout coordinatorLayout, V v5, int i9, int i10, float f3) {
        Runnable runnable = this.flingRunnable;
        if (runnable != null) {
            v5.removeCallbacks(runnable);
            this.flingRunnable = null;
        }
        if (this.scroller == null) {
            this.scroller = new OverScroller(v5.getContext());
        }
        this.scroller.fling(0, getTopAndBottomOffset(), 0, Math.round(f3), 0, 0, i9, i10);
        if (!this.scroller.computeScrollOffset()) {
            onFlingFinished(coordinatorLayout, v5);
            return false;
        }
        FlingRunnable flingRunnable = new FlingRunnable(coordinatorLayout, v5);
        this.flingRunnable = flingRunnable;
        WeakHashMap weakHashMap = t0.f1408a;
        e0.m(v5, flingRunnable);
        return true;
    }

    public int getMaxDragOffset(V v5) {
        return -v5.getHeight();
    }

    public int getScrollRangeForDragFling(V v5) {
        return v5.getHeight();
    }

    public int getTopBottomOffsetForScrollingSibling() {
        return getTopAndBottomOffset();
    }

    public int layoutRequestHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v5, int i9) {
        return setHeaderTopBottomOffset(coordinatorLayout, v5, i9, Integer.MIN_VALUE, CborTagType.MAX_VALUE);
    }

    public void onFlingFinished(CoordinatorLayout coordinatorLayout, V v5) {
    }

    @Override // p.b
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.isBeingDragged) {
            int i9 = this.activePointerId;
            if (i9 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i9)) == -1) {
                return false;
            }
            int y6 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y6 - this.lastMotionY) > this.touchSlop) {
                this.lastMotionY = y6;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.activePointerId = -1;
            int x = (int) motionEvent.getX();
            int y9 = (int) motionEvent.getY();
            boolean z10 = canDragView(v5) && coordinatorLayout.u(v5, x, y9);
            this.isBeingDragged = z10;
            if (z10) {
                this.lastMotionY = y9;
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

    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // p.b
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.velocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.velocityTracker.computeCurrentVelocity(1000);
                fling(coordinatorLayout, v5, -getScrollRangeForDragFling(v5), 0, this.velocityTracker.getYVelocity(this.activePointerId));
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
                return true;
            }
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i9 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.activePointerId = motionEvent.getPointerId(i9);
                    this.lastMotionY = (int) (motionEvent.getY(i9) + 0.5f);
                }
            }
        } else if (this.isBeingDragged) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.activePointerId);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y6 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.lastMotionY - y6;
            this.lastMotionY = y6;
            scroll(coordinatorLayout, v5, i10, getMaxDragOffset(v5), 0, 1);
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
            return true;
        }
    }

    public int scroll(CoordinatorLayout coordinatorLayout, V v5, int i9, int i10, int i11, int i12) {
        return setHeaderTopBottomOffset(coordinatorLayout, v5, getTopBottomOffsetForScrollingSibling() - i9, i10, i11);
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v5, int i9) {
        return setHeaderTopBottomOffset(coordinatorLayout, v5, i9, Integer.MIN_VALUE, CborTagType.MAX_VALUE);
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v5, int i9, int i10, int i11) {
        int i12;
        int topAndBottomOffset = getTopAndBottomOffset();
        if (i10 == 0 || topAndBottomOffset < i10 || topAndBottomOffset > i11 || topAndBottomOffset == (i12 = o9.e.i(i9, i10, i11))) {
            return 0;
        }
        setTopAndBottomOffset(i12);
        return topAndBottomOffset - i12;
    }

    public COUIHeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.activePointerId = -1;
        this.touchSlop = -1;
    }
}
