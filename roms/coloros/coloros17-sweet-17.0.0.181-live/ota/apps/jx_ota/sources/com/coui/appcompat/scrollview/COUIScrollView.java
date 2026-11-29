package com.coui.appcompat.scrollview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.support.scrollview.R$styleable;
import java.util.ArrayList;
import k2.k;

/* JADX INFO: loaded from: classes.dex */
public class COUIScrollView extends ScrollView {
    public final int[] A;
    public final int[] B;
    public int C;
    public boolean D;
    public boolean E;
    public COUISavedState F;
    public long G;
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public float N;
    public boolean O;
    public boolean P;
    public int Q;
    public float R;
    public float S;
    public float T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4556a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Boolean f4557a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4558b;
    public final Rect c;
    public k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f4559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f4562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VelocityTracker f4564j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4565p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4566r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4571w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4572y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4573z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4574a;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return dc.a.h(sb2, this.f4574a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f4574a);
        }
    }

    public COUIScrollView(Context context) {
        super(context);
        this.f4556a = 0;
        this.c = new Rect();
        this.d = null;
        this.f4559e = null;
        this.f4561g = true;
        this.f4562h = null;
        this.f4563i = false;
        this.f4566r = true;
        this.f4573z = -1;
        this.A = new int[2];
        this.B = new int[2];
        this.D = false;
        this.E = false;
        this.L = true;
        this.M = true;
        new Paint();
        this.O = false;
        this.P = false;
        this.Q = 2500;
        this.R = 20.0f;
        this.S = 1500.0f;
        this.U = true;
        this.V = true;
        this.W = true;
        this.f4557a0 = null;
        c(context);
    }

    public static boolean e(View view, COUIScrollView cOUIScrollView) {
        if (view == cOUIScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && e((View) parent, cOUIScrollView);
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
        }
        return 0;
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.d == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.d.f();
    }

    public final void a(int i9) {
        if (i9 != 0) {
            if (this.f4566r) {
                i(i9);
            } else {
                scrollBy(0, i9);
            }
        }
    }

    @Override // android.widget.ScrollView
    public final boolean arrowScroll(int i9) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i9);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !f(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i9 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i9 == 130 && getChildCount() > 0) {
                int bottom = getChildAt(0).getBottom() - ((getHeight() + getScrollY()) - getPaddingBottom());
                if (bottom < maxScrollAmount) {
                    maxScrollAmount = bottom;
                }
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i9 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            a(maxScrollAmount);
        } else {
            Rect rect = this.c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            a(computeScrollDeltaToGetChildRectOnScreen(rect));
            viewFindNextFocus.requestFocus(i9);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || f(viewFindFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public final void b(int i9) {
        boolean z10 = (getScrollY() > 0 || i9 > 0) && (getScrollY() < getScrollRange() || i9 < 0);
        float f3 = i9;
        if (dispatchNestedPreFling(0.0f, f3)) {
            return;
        }
        dispatchNestedFling(0.0f, f3, z10);
        if (z10) {
            fling(i9);
        }
    }

    public final void c(Context context) {
        if (this.d == null) {
            k kVar = new k(context);
            this.f4559e = kVar;
            kVar.m(2.15f);
            k kVar2 = this.f4559e;
            kVar2.f10685a.f10672p = true;
            kVar2.f10686b.f10672p = true;
            this.d = kVar2;
            setEnableFlingSpeedIncrease(true);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4567s = viewConfiguration.getScaledTouchSlop();
        this.f4568t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4569u = viewConfiguration.getScaledMaximumFlingVelocity();
        int i9 = displayMetrics.heightPixels;
        this.f4572y = i9;
        this.f4570v = i9;
        this.f4571w = i9;
        this.x = viewConfiguration.getScaledVerticalScrollFactor();
        this.f4556a = displayMetrics.heightPixels;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void computeScroll() {
        k kVar = this.d;
        if (kVar == null || !kVar.computeScrollOffset()) {
            if (this.E) {
                this.E = false;
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int iB = this.d.b();
        int i9 = this.d.i();
        if (scrollX != iB || scrollY != i9) {
            overScrollBy(iB - scrollX, i9 - scrollY, scrollX, scrollY, 0, getScrollRange(), 0, this.f4571w, false);
        }
        if (awakenScrollBars()) {
            return;
        }
        postInvalidateOnAnimation();
    }

    public final boolean d() {
        return getScrollY() < 0 || getScrollY() > getScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        if (this.O || (this.P && d())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.Q >= Math.abs(velocityAlongScrollableDirection)) {
                k kVar2 = this.d;
                float f3 = 0.0f;
                if (kVar2 != null && kVar2.f() != 0.0f) {
                    f3 = this.N;
                }
                this.T = f3;
                k kVar3 = this.d;
                if (kVar3 != null) {
                    kVar3.abortAnimation();
                }
                stopNestedScroll();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (kVar = this.d) != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        this.c.setEmpty();
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getHeight() < getPaddingBottom() + getPaddingTop() + childAt.getHeight()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return !keyEvent.isAltPressed() ? arrowScroll(33) : fullScroll(33);
                }
                if (keyCode == 20) {
                    return !keyEvent.isAltPressed() ? arrowScroll(130) : fullScroll(130);
                }
                if (keyCode != 62) {
                    return false;
                }
                pageScroll(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
        return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
    }

    public final boolean f(View view, int i9, int i10) {
        Rect rect = this.c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i9 >= getScrollY() && rect.top - i9 <= getScrollY() + i10;
    }

    @Override // android.widget.ScrollView
    public final void fling(int i9) {
        this.N = i9;
        if (getChildCount() > 0) {
            int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int height2 = getChildAt(0).getHeight();
            k kVar = this.d;
            if (kVar != null) {
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                Math.max(0, height2 - height);
                kVar.k(scrollX, scrollY, 0, i9);
            }
            if (!this.E) {
                this.E = true;
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.ScrollView
    public final boolean fullScroll(int i9) {
        int childCount;
        boolean z10 = i9 == 130;
        int height = getHeight();
        Rect rect = this.c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            rect.bottom = getPaddingBottom() + getChildAt(childCount - 1).getBottom();
            rect.top = rect.bottom - height;
        }
        return h(i9, rect.top, rect.bottom);
    }

    public final void g(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.f4573z) {
            int i9 = action == 0 ? 1 : 0;
            this.H = (int) motionEvent.getX(i9);
            int y6 = (int) motionEvent.getY(i9);
            this.f4560f = y6;
            this.I = y6;
            this.f4573z = motionEvent.getPointerId(i9);
            VelocityTracker velocityTracker = this.f4564j;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public int getScrollableRange() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean h(int i9, int i10, int i11) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z11 = i9 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z13 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z11 && top < view.getTop()) || (!z11 && bottom > view.getBottom());
                    if (z12) {
                        if (z13 && z14) {
                            view = view2;
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i10 < scrollY || i11 > i12) {
            a(z11 ? i10 - scrollY : i11 - i12);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i9);
        }
        return z10;
    }

    public final void i(int i9) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f4558b > 250) {
            int iMax = Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
            int scrollY = getScrollY();
            int iMax2 = Math.max(0, Math.min(i9 + scrollY, iMax)) - scrollY;
            k kVar = this.d;
            if (kVar != null) {
                kVar.startScroll(getScrollX(), scrollY, 0, iMax2);
            }
            postInvalidateOnAnimation();
        } else {
            k kVar2 = this.d;
            if (kVar2 != null && !kVar2.g()) {
                this.T = this.d.f() != 0.0f ? this.N : 0.0f;
                this.d.abortAnimation();
                if (this.E) {
                    this.E = false;
                }
            }
            scrollBy(0, i9);
        }
        this.f4558b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.widget.ScrollView
    public final boolean isFillViewport() {
        return this.f4565p;
    }

    @Override // android.widget.ScrollView
    public final boolean isSmoothScrollingEnabled() {
        return this.f4566r;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.D) {
            this.D = false;
        }
        if (this.E) {
            this.E = false;
        }
        k kVar = this.f4559e;
        if (kVar != null) {
            kVar.f10691i = true;
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        if (motionEvent.getAction() == 8) {
            if (motionEvent.isFromSource(2)) {
                axisValue = motionEvent.getAxisValue(9);
            } else {
                axisValue = motionEvent.isFromSource(4194304) ? motionEvent.getAxisValue(26) : 0.0f;
            }
            int iRound = Math.round(axisValue * this.x);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i9 = scrollY - iRound;
                if (i9 < 0) {
                    scrollRange = 0;
                } else if (i9 <= scrollRange) {
                    scrollRange = i9;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        k kVar;
        int action = motionEvent.getAction();
        if (action == 2 && this.f4563i) {
            return true;
        }
        if (super.onInterceptTouchEvent(motionEvent) && this.f4563i) {
            return true;
        }
        int i9 = action & 255;
        boolean z10 = false;
        if (i9 == 0) {
            k kVar2 = this.d;
            float f3 = kVar2 != null ? kVar2.f() : 0.0f;
            this.J = Math.abs(f3) > 0.0f && Math.abs(f3) < 250.0f && (!this.U || (Math.abs(this.N) > this.S ? 1 : (Math.abs(this.N) == this.S ? 0 : -1)) > 0 || (Math.abs(this.T) > this.S ? 1 : (Math.abs(this.T) == this.S ? 0 : -1)) > 0);
            this.K = d();
            this.G = System.currentTimeMillis();
            int x = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 < childAt.getTop() - scrollY || y6 >= childAt.getBottom() - scrollY || x2 < childAt.getLeft() || x2 >= childAt.getRight()) {
                    this.f4563i = false;
                    velocityTracker = this.f4564j;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f4564j = null;
                    }
                } else {
                    this.H = x;
                    this.f4560f = y6;
                    this.I = y6;
                    this.f4573z = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f4564j;
                    if (velocityTracker3 == null) {
                        this.f4564j = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f4564j.addMovement(motionEvent);
                    k kVar3 = this.d;
                    if (kVar3 != null) {
                        kVar3.computeScrollOffset();
                    }
                    k kVar4 = this.d;
                    if (kVar4 != null && !kVar4.g()) {
                        z10 = true;
                    }
                    this.f4563i = z10;
                    if (z10 && !this.D) {
                        this.D = true;
                    }
                    startNestedScroll(2);
                }
            } else {
                this.f4563i = false;
                velocityTracker = this.f4564j;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f4564j = null;
                }
            }
        } else if (i9 == 1) {
            this.f4563i = false;
            this.f4573z = -1;
            velocityTracker2 = this.f4564j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f4564j = null;
            }
            kVar = this.d;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll();
        } else if (i9 == 2) {
            int i10 = this.f4573z;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int x4 = (int) motionEvent.getX(iFindPointerIndex);
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x4 - this.H);
                    int iAbs2 = Math.abs(y9 - this.I);
                    if (iAbs2 > this.f4567s && (2 & getNestedScrollAxes()) == 0) {
                        float f10 = iAbs;
                        float f11 = iAbs2;
                        if ((!this.O && (!this.P || !d())) || f10 == 0.0f || Math.abs(f11 / f10) > Math.tan(((double) this.R) * 0.017453292519943295d)) {
                            this.f4563i = true;
                            this.f4560f = y9;
                            if (this.f4564j == null) {
                                this.f4564j = VelocityTracker.obtain();
                            }
                            this.f4564j.addMovement(motionEvent);
                            this.C = 0;
                            if (!this.D) {
                                this.D = true;
                            }
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
        } else if (i9 == 3) {
            this.f4563i = false;
            this.f4573z = -1;
            velocityTracker2 = this.f4564j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f4564j = null;
            }
            kVar = this.d;
            if (kVar != null) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll();
        } else if (i9 == 5) {
            this.H = (int) motionEvent.getX(0);
            this.I = (int) motionEvent.getY(0);
        } else if (i9 == 6) {
            g(motionEvent);
        }
        return this.f4563i;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        int i13 = 0;
        this.f4561g = false;
        View view = this.f4562h;
        if (view != null && e(view, this)) {
            scrollToDescendant(this.f4562h);
        }
        this.f4562h = null;
        if (!isLaidOut()) {
            COUISavedState cOUISavedState = this.F;
            if (cOUISavedState != null) {
                hg.c.T(this, cOUISavedState.f4574a);
                this.F = null;
            }
            int iMax = Math.max(0, (getChildCount() > 0 ? getChildAt(0).getMeasuredHeight() : 0) - (((i12 - i10) - getPaddingBottom()) - getPaddingTop()));
            if (getScrollY() > iMax) {
                hg.c.T(this, iMax);
            } else if (getScrollY() < 0) {
                hg.c.T(this, 0);
            }
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
            int width2 = childAt.getWidth();
            if (width >= width2 || scrollX < 0) {
                scrollX = 0;
            } else if (width + scrollX > width2) {
                scrollX = width2 - width;
            }
            int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int height2 = childAt.getHeight();
            if (height < height2 && scrollY >= 0) {
                i13 = height + scrollY > height2 ? height2 - height : scrollY;
            }
            if (scrollX == getScrollX() && i13 == getScrollY()) {
                return;
            }
            scrollTo(scrollX, i13);
        }
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f4565p && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int paddingRight = getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin;
            int measuredHeight = getMeasuredHeight() - (((getPaddingBottom() + getPaddingTop()) + layoutParams.topMargin) + layoutParams.bottomMargin);
            if (childAt.getMeasuredHeight() < measuredHeight) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i9, paddingRight, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f10, boolean z10) {
        if (z10) {
            return false;
        }
        b((int) f10);
        return true;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onOverScrolled(int i9, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i9) {
            return;
        }
        if ((i10 < 0 || i10 > getScrollRange()) && this.E) {
            int scrollRange = i10 >= getScrollRange() ? getScrollRange() : 0;
            i10 = re.c.e(scrollRange, i10 - scrollRange, this.f4556a);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i10 = Math.min(Math.max(i10, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i10 < 0 && this.E) {
            if (this.W) {
                performHapticFeedback(307);
            }
            k kVar = this.f4559e;
            if (kVar != null) {
                kVar.notifyVerticalEdgeReached(i10, 0, this.f4571w);
            }
        }
        if (getScrollY() <= getScrollRange() && i10 > getScrollRange() && this.E) {
            if (this.W) {
                performHapticFeedback(307);
            }
            k kVar2 = this.f4559e;
            if (kVar2 != null) {
                kVar2.notifyVerticalEdgeReached(i10, getScrollRange(), this.f4571w);
            }
        }
        scrollTo(i9, i10);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (i9 == 2) {
            i9 = 130;
        } else if (i9 == 1) {
            i9 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i9) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i9);
        if (viewFindNextFocus != null && f(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i9, rect);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        COUISavedState cOUISavedState = (COUISavedState) parcelable;
        super.onRestoreInstanceState(cOUISavedState.getSuperState());
        this.F = cOUISavedState;
        requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.f4574a = getScrollY();
        return cOUISavedState;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f4556a = getContext().getResources().getDisplayMetrics().heightPixels;
        k kVar = this.d;
        if (kVar != null) {
            kVar.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !f(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        a(computeScrollDeltaToGetChildRectOnScreen(rect));
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i9;
        int iF;
        int scrollY;
        if (this.f4564j == null) {
            this.f4564j = VelocityTracker.obtain();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = 0;
        }
        motionEventObtain.offsetLocation(0.0f, this.C);
        int i10 = 2;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean zD = d();
                boolean z10 = this.L && this.J;
                boolean z11 = this.M && this.K && zD;
                if (z10 || z11) {
                    int y6 = (int) (motionEvent.getY() - this.I);
                    int iSqrt = (int) Math.sqrt(y6 * y6);
                    if (System.currentTimeMillis() - this.G < 100 && iSqrt < 10) {
                        Rect rect = new Rect();
                        int childCount = getChildCount() - 1;
                        View view = null;
                        while (childCount >= 0) {
                            View childAt = getChildAt(childCount);
                            if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                                childAt.getHitRect(rect);
                                boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                                motionEventObtain2.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                                if (zContains) {
                                    int[] iArr = {0, 1};
                                    int i11 = 0;
                                    boolean zDispatchTouchEvent = true;
                                    while (i11 < i10) {
                                        motionEventObtain2.setAction(iArr[i11]);
                                        zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain2);
                                        i11++;
                                        i10 = 2;
                                    }
                                    if (zDispatchTouchEvent) {
                                        view = childAt;
                                    }
                                }
                                motionEventObtain2.recycle();
                            }
                            childCount--;
                            i10 = 2;
                        }
                        Log.d("COUIScrollView", "findViewToDispatchClickEvent: target: " + view);
                    }
                }
                if (this.f4563i) {
                    if (this.f4564j == null) {
                        this.f4564j = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.f4564j;
                    velocityTracker.computeCurrentVelocity(1000, this.f4569u);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.f4573z);
                    if (Math.abs(yVelocity) <= this.f4568t) {
                        k kVar = this.d;
                        if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                    } else if (getScrollY() < 0) {
                        if (yVelocity > -1500) {
                            k kVar2 = this.d;
                            if (kVar2 != null) {
                                kVar2.j(-yVelocity);
                            }
                            k kVar3 = this.d;
                            if (kVar3 != null && kVar3.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                postInvalidateOnAnimation();
                            }
                        } else {
                            b(-yVelocity);
                        }
                    } else if (getScrollY() <= getScrollRange() || yVelocity >= 1500) {
                        b(-yVelocity);
                    } else {
                        k kVar4 = this.d;
                        if (kVar4 != null) {
                            kVar4.j(-yVelocity);
                        }
                        k kVar5 = this.d;
                        if (kVar5 != null && kVar5.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                    }
                    if ((getScrollY() < 0 || getScrollY() > getScrollRange()) && this.W) {
                        performHapticFeedback(307);
                    }
                    this.f4573z = -1;
                    this.f4563i = false;
                    VelocityTracker velocityTracker2 = this.f4564j;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f4564j = null;
                    }
                    if (this.D) {
                        this.D = false;
                    }
                } else {
                    k kVar6 = this.d;
                    if (kVar6 != null && kVar6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (actionMasked == 2) {
                k kVar7 = this.d;
                if (kVar7 != null && this.V) {
                    kVar7.n();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f4573z);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIScrollView", "Invalid pointerId=" + this.f4573z + " in onTouchEvent");
                } else {
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.f4560f - y9;
                    int[] iArr2 = this.B;
                    int[] iArr3 = this.A;
                    if (dispatchNestedPreScroll(0, i12, iArr2, iArr3)) {
                        i12 -= iArr2[1];
                        motionEventObtain.offsetLocation(0.0f, iArr3[1]);
                        this.C += iArr3[1];
                    }
                    if (!this.f4563i && Math.abs(i12) > this.f4567s) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f4563i = true;
                        i12 = i12 > 0 ? i12 - this.f4567s : i12 + this.f4567s;
                    }
                    int i13 = i12;
                    if (this.f4563i) {
                        this.f4560f = y9 - iArr3[1];
                        int scrollY2 = getScrollY();
                        int scrollRange = getScrollRange();
                        getOverScrollMode();
                        if (getScrollY() < 0) {
                            iF = re.c.f(i13, getScrollY(), this.f4570v);
                        } else {
                            if (getScrollY() > getScrollRange()) {
                                iF = re.c.f(i13, getScrollY() - getScrollRange(), this.f4570v);
                            } else {
                                i9 = i13;
                            }
                            overScrollBy(0, i9, 0, getScrollY(), 0, scrollRange, 0, this.f4570v, true);
                            scrollY = getScrollY() - scrollY2;
                            if (dispatchNestedScroll(0, scrollY, 0, i13 - scrollY, this.A)) {
                                int i14 = this.f4560f;
                                int i15 = iArr3[1];
                                this.f4560f = i14 - i15;
                                motionEventObtain.offsetLocation(0.0f, i15);
                                this.C += iArr3[1];
                            }
                        }
                        i9 = iF;
                        overScrollBy(0, i9, 0, getScrollY(), 0, scrollRange, 0, this.f4570v, true);
                        scrollY = getScrollY() - scrollY2;
                        if (dispatchNestedScroll(0, scrollY, 0, i13 - scrollY, this.A)) {
                            int i16 = this.f4560f;
                            int i17 = iArr3[1];
                            this.f4560f = i16 - i17;
                            motionEventObtain.offsetLocation(0.0f, i17);
                            this.C += iArr3[1];
                        }
                    }
                }
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.H = (int) motionEvent.getX(actionIndex);
                    int y10 = (int) motionEvent.getY(actionIndex);
                    this.f4560f = y10;
                    this.I = y10;
                    this.f4573z = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    g(motionEvent);
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f4573z);
                    if (iFindPointerIndex2 == -1) {
                        Log.e("COUIScrollView", "Invalid pointerId=" + this.f4573z + " in onTouchEvent ACTION_POINTER_UP");
                    } else {
                        this.f4560f = (int) motionEvent.getY(iFindPointerIndex2);
                    }
                }
            } else if (this.f4563i && getChildCount() > 0) {
                k kVar8 = this.d;
                if (kVar8 != null && kVar8.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f4573z = -1;
                this.f4563i = false;
                VelocityTracker velocityTracker3 = this.f4564j;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f4564j = null;
                }
                if (this.D) {
                    this.D = false;
                }
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            k kVar9 = this.d;
            if (kVar9 != null && !kVar9.g() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            k kVar10 = this.d;
            if (kVar10 != null && !kVar10.g()) {
                this.T = this.d.f() != 0.0f ? this.N : 0.0f;
                this.d.abortAnimation();
                if (this.E) {
                    this.E = false;
                }
            }
            this.H = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.f4560f = y11;
            this.I = y11;
            this.f4573z = motionEvent.getPointerId(0);
            startNestedScroll(2);
        }
        VelocityTracker velocityTracker4 = this.f4564j;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        k kVar = this.f4559e;
        if (kVar == null || i9 == 0) {
            return;
        }
        kVar.abortAnimation();
        this.f4559e.f10691i = true;
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        onOverScrolled(i11 + i9, i12 + i10, false, false);
        return false;
    }

    @Override // android.widget.ScrollView
    public final boolean pageScroll(int i9) {
        boolean z10 = i9 == 130;
        int height = getHeight();
        Rect rect = this.c;
        if (z10) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                if (rect.top + height > childAt.getBottom()) {
                    rect.top = childAt.getBottom() - height;
                }
            }
        } else {
            rect.top = getScrollY() - height;
            if (rect.top < 0) {
                rect.top = 0;
            }
        }
        int i10 = rect.top;
        int i11 = height + i10;
        rect.bottom = i11;
        return h(i9, i10, i11);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint()) {
            if (this.f4561g) {
                this.f4562h = view2;
            } else {
                scrollToDescendant(view2);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z11 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            } else {
                i(iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        return z11;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f4564j) != null) {
            velocityTracker.recycle();
            this.f4564j = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.widget.ScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f4561g = true;
        super.requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void scrollTo(int i9, int i10) {
        if (getChildCount() > 0) {
            if (getScrollX() == i9 && getScrollY() == i10) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (this.f4557a0 == null) {
                this.f4557a0 = Boolean.valueOf(s4.a.t() != 0);
            }
            if (this.f4557a0.booleanValue()) {
                hg.c.S(this, i9);
                hg.c.T(this, i10);
                onScrollChanged(i9, i10, scrollX, scrollY);
            } else {
                super.scrollTo(i9, i10);
            }
            if (awakenScrollBars()) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.ScrollView
    public final void scrollToDescendant(View view) {
        if (this.f4561g) {
            this.f4562h = view;
            return;
        }
        Rect rect = this.c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    public void setAvoidAccidentalTouch(boolean z10) {
        this.U = z10;
    }

    public void setCustomOverScrollDistFactor(float f3) {
        int i9 = (int) (this.f4572y * f3);
        this.f4570v = i9;
        this.f4571w = i9;
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.P = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.O = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i9) {
        this.Q = i9;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k kVar = this.f4559e;
        if (kVar == null || kVar.f10687e == z10) {
            return;
        }
        kVar.f10687e = z10;
        kVar.f10689g = 0L;
        kVar.f10688f = 0;
        kVar.f10690h = 1.0f;
    }

    public void setEnableVibrator(boolean z10) {
        this.W = z10;
    }

    public void setEventFilterTangent(float f3) {
        this.R = f3;
    }

    public void setFastFlingThreshold(float f3) {
        this.S = Math.max(f3, 0.0f);
    }

    @Override // android.widget.ScrollView
    public void setFillViewport(boolean z10) {
        if (z10 != this.f4565p) {
            this.f4565p = z10;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.V = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.M = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.L = z10;
    }

    @Override // android.widget.ScrollView
    public void setSmoothScrollingEnabled(boolean z10) {
        this.f4566r = z10;
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k kVar = this.f4559e;
        if (kVar != null) {
            kVar.getClass();
            k.f10683m = z10;
        }
    }

    public COUIScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.f4556a = 0;
        this.c = new Rect();
        this.d = null;
        this.f4559e = null;
        this.f4561g = true;
        this.f4562h = null;
        this.f4563i = false;
        this.f4566r = true;
        this.f4573z = -1;
        this.A = new int[2];
        this.B = new int[2];
        this.D = false;
        this.E = false;
        this.L = true;
        this.M = true;
        new Paint();
        this.O = false;
        this.P = false;
        this.Q = 2500;
        this.R = 20.0f;
        this.S = 1500.0f;
        this.U = true;
        this.V = true;
        this.W = true;
        this.f4557a0 = null;
        c(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIScrollView, i9, 0);
        this.W = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
