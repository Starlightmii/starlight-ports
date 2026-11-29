package com.coui.appcompat.scrollview;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.e0;
import androidx.core.view.s;
import androidx.core.view.t0;
import androidx.core.widget.NestedScrollView;
import com.support.scrollview.R$styleable;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k2.k;

/* JADX INFO: loaded from: classes.dex */
public class COUINestedScrollView extends NestedScrollView {
    public COUISavedState A0;
    public float B0;
    public boolean C0;
    public Boolean D0;
    public int J;
    public long K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public float R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public float W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f4537a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f4538b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f4539c0;
    public final ArrayList d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f4540e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f4541f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Rect f4542g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final k f4543h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final k f4544i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4545j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f4546k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f4547l0;
    public View m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f4548n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public VelocityTracker f4549o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f4550p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int f4551q0;
    public final int r0;
    public final int s0;
    public int t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int[] f4552u0;
    public final int[] v0;
    public int w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4553x0;
    public final int y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int f4554z0;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4555a;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NestedScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return dc.a.h(sb2, this.f4555a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f4555a);
        }
    }

    public COUINestedScrollView(Context context) {
        this(context, null);
    }

    public static boolean B(View view, COUINestedScrollView cOUINestedScrollView) {
        if (view == cOUINestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && B((View) parent, cOUINestedScrollView);
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.f4543h0 == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.f4543h0.f();
    }

    private float getVerticalScrollFactorCompat() {
        if (this.B0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.B0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.B0;
    }

    public final boolean A() {
        return getScrollY() < 0 || getScrollY() > getScrollRange();
    }

    public final boolean C(View view, int i9, int i10) {
        Rect rect = this.f4542g0;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i9 >= getScrollY() && rect.top - i9 <= getScrollY() + i10;
    }

    public final void D(int i9, int i10, int[] iArr) {
        int scrollY = getScrollY();
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getHeight())) {
            if (getScrollY() + i9 < 0) {
                i9 = -getScrollY();
            } else if (getScrollY() + i9 > getScrollRange()) {
                i9 = getScrollRange() - getScrollY();
            }
        }
        scrollBy(0, i9);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.E.d(scrollY2, i9 - scrollY2, null, iArr, i10);
    }

    public final void E(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.t0) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.L = (int) motionEvent.getX(i9);
            int y6 = (int) motionEvent.getY(i9);
            this.f4545j0 = y6;
            this.M = y6;
            this.t0 = motionEvent.getPointerId(i9);
            VelocityTracker velocityTracker = this.f4549o0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean F(int i9, int i10, int i11) {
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
            z(z11 ? i10 - scrollY : i11 - i12);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i9);
        }
        return z10;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        k kVar = this.f4543h0;
        if (kVar == null || !kVar.computeScrollOffset()) {
            if (this.C0) {
                this.C0 = false;
                return;
            }
            return;
        }
        int i9 = kVar.i();
        if (!y() && getOverScrollMode() != 0 && (i9 < 0 || i9 > getScrollRange())) {
            if (kVar != null) {
                kVar.abortAnimation();
            }
            super.x(1);
            kVar.abortAnimation();
            return;
        }
        int i10 = i9 - this.f4553x0;
        this.f4553x0 = i9;
        int[] iArr = this.v0;
        iArr[1] = 0;
        this.E.c(0, i10, iArr, null, 1);
        int i11 = i10 - iArr[1];
        int scrollRange = getScrollRange();
        if (i11 != 0) {
            int scrollY = getScrollY();
            q(i11, getScrollX(), scrollY, scrollRange, this.f4554z0);
            int scrollY2 = getScrollY() - scrollY;
            iArr[1] = 0;
            this.E.d(scrollY2, i11 - scrollY2, this.f4552u0, iArr, 1);
            int i12 = iArr[1];
        }
        if (kVar.g()) {
            super.x(1);
        } else {
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean d(int i9) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i9);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !C(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i9 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i9 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i9 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            z(maxScrollAmount);
        } else {
            Rect rect = this.f4542g0;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            z(e(rect));
            viewFindNextFocus.requestFocus(i9);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || C(viewFindFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || h(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        if (this.S || (this.T && A())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            Log.d("COUINestedScrollView", "dispatchTouchEvent: current velocity " + velocityAlongScrollableDirection + " threshold " + this.U);
            if (motionEvent.getActionMasked() == 0 && this.U >= Math.abs(velocityAlongScrollableDirection)) {
                k kVar2 = this.f4543h0;
                float f3 = 0.0f;
                if (kVar2 != null && kVar2.f() != 0.0f) {
                    f3 = this.R;
                }
                this.f4537a0 = f3;
                k kVar3 = this.f4543h0;
                if (kVar3 != null) {
                    kVar3.abortAnimation();
                }
                super.x(0);
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (kVar = this.f4543h0) != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.u
    public final void g(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        D(i12, i13, iArr);
    }

    public int getCOUIScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public int getScrollableRange() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean h(KeyEvent keyEvent) {
        this.f4542g0.setEmpty();
        if (!y()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? d(33) : l(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? d(130) : l(130);
        }
        if (keyCode != 62) {
            return false;
        }
        r(keyEvent.isShiftPressed() ? 33 : 130);
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.t
    public final void i(View view, int i9, int i10, int i11, int i12, int i13) {
        D(i12, i13, null);
    }

    public final void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void k(int i9) {
        this.R = i9;
        if (getChildCount() > 0) {
            k kVar = this.f4543h0;
            if (kVar != null) {
                kVar.k(getScrollX(), getScrollY(), 0, i9);
            }
            v(2, 1);
            this.f4553x0 = getScrollY();
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
            if (this.C0) {
                return;
            }
            this.C0 = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean l(int i9) {
        int childCount;
        boolean z10 = i9 == 130;
        int height = getHeight();
        Rect rect = this.f4542g0;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return F(i9, rect.top, rect.bottom);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4547l0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f4544i0;
        if (kVar != null) {
            kVar.f10691i = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f4548n0) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i9 = scrollY - verticalScrollFactorCompat;
                if (i9 < 0) {
                    scrollRange = 0;
                } else if (i9 <= scrollRange) {
                    scrollRange = i9;
                }
                if (scrollRange != scrollY) {
                    scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0226  */
    /* JADX WARN: Code duplicated, block: B:109:0x022c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        k kVar;
        k kVar2 = this.f4543h0;
        int action = motionEvent.getAction();
        if (action == 2 && this.f4548n0) {
            return true;
        }
        int i9 = action & 255;
        if (i9 == 0) {
            float f3 = kVar2 != null ? kVar2.f() : 0.0f;
            boolean z10 = !this.f4538b0 || Math.abs(this.R) > this.W || Math.abs(this.f4537a0) > this.W;
            this.N = Math.abs(f3) > 0.0f && Math.abs(f3) < 250.0f && z10;
            this.O = A();
            this.K = System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder("onInterceptTouchEvent: ACTION_DOWN, isFastFlingY = ");
            sb2.append(z10);
            sb2.append(", isSlowScrolling = ");
            sb2.append(this.N);
            sb2.append(", \nMath.abs(scrollVelocityY) > 0 = ");
            sb2.append(Math.abs(f3) > 0.0f);
            sb2.append(", \nscrollVelocityY = ");
            sb2.append(f3);
            sb2.append(", \nMath.abs(scrollVelocityY) < SLOW_SCROLL_THRESHOLD = ");
            sb2.append(Math.abs(f3) < 250.0f);
            sb2.append(", \nisOverScrolling = ");
            sb2.append(this.O);
            sb2.append(", scrollVelocityY = ");
            sb2.append(Math.abs(f3));
            sb2.append(", mFlingVelocityY = ");
            sb2.append(this.R);
            Log.d("COUINestedScrollView", sb2.toString());
            int x = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 < childAt.getTop() - scrollY || y6 >= childAt.getBottom() - scrollY || x2 < childAt.getLeft() || x2 >= childAt.getRight()) {
                    this.f4548n0 = false;
                    velocityTracker = this.f4549o0;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f4549o0 = null;
                    }
                } else {
                    this.L = x;
                    this.f4545j0 = y6;
                    this.M = y6;
                    this.t0 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f4549o0;
                    if (velocityTracker3 == null) {
                        this.f4549o0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f4549o0.addMovement(motionEvent);
                    if (kVar2 != null) {
                        kVar2.computeScrollOffset();
                    }
                    this.f4548n0 = (kVar2 == null || kVar2.g()) ? false : true;
                    v(2, 0);
                }
            } else {
                this.f4548n0 = false;
                velocityTracker = this.f4549o0;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f4549o0 = null;
                }
            }
        } else if (i9 == 1) {
            this.f4548n0 = false;
            this.t0 = -1;
            velocityTracker2 = this.f4549o0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f4549o0 = null;
            }
            kVar = this.f4543h0;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.k(this);
            }
            super.x(0);
        } else if (i9 == 2) {
            int i10 = this.t0;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int x4 = (int) motionEvent.getX(iFindPointerIndex);
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x4 - this.L);
                    int iAbs2 = Math.abs(y9 - this.M);
                    if (iAbs2 > this.f4551q0 && (2 & getNestedScrollAxes()) == 0) {
                        float f10 = iAbs;
                        float f11 = iAbs2;
                        if ((!this.S && (!this.T || !A())) || f10 == 0.0f || Math.abs(f11 / f10) > Math.tan(((double) this.V) * 0.017453292519943295d)) {
                            this.f4548n0 = true;
                            this.f4545j0 = y9;
                            if (this.f4549o0 == null) {
                                this.f4549o0 = VelocityTracker.obtain();
                            }
                            this.f4549o0.addMovement(motionEvent);
                            this.w0 = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
        } else if (i9 == 3) {
            this.f4548n0 = false;
            this.t0 = -1;
            velocityTracker2 = this.f4549o0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f4549o0 = null;
            }
            kVar = this.f4543h0;
            if (kVar != null) {
                WeakHashMap weakHashMap2 = t0.f1408a;
                e0.k(this);
            }
            super.x(0);
        } else if (i9 == 5) {
            this.L = (int) motionEvent.getX(0);
            this.M = (int) motionEvent.getY(0);
        } else if (i9 == 6) {
            E(motionEvent);
        }
        return this.f4548n0;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int scrollY = getScrollY();
        super.onLayout(z10, i9, i10, i11, i12);
        int i13 = 0;
        this.f4546k0 = false;
        View view = this.m0;
        if (view != null && B(view, this)) {
            View view2 = this.m0;
            Rect rect = this.f4542g0;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        this.m0 = null;
        if (!this.f4547l0) {
            if (this.A0 != null) {
                scrollTo(getScrollX(), this.A0.f4555a);
                this.A0 = null;
            }
            hg.c.T(this, scrollY);
        }
        hg.c.T(this, scrollY);
        if (this.f4541f0) {
            int scrollX = getScrollX();
            int scrollY2 = getScrollY();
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
                if (height < height2 && scrollY2 >= 0) {
                    i13 = height + scrollY2 > height2 ? height2 - height : scrollY2;
                }
                if (scrollX != getScrollX() || i13 != getScrollY()) {
                    scrollTo(scrollX, i13);
                }
            }
        } else {
            scrollTo(getScrollX(), getScrollY());
        }
        this.f4547l0 = true;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        D(i12, 0, null);
        this.f4553x0 += i12;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onOverScrolled(int i9, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i9) {
            return;
        }
        if ((i10 < 0 || i10 > getScrollRange()) && this.C0) {
            int scrollRange = i10 >= getScrollRange() ? getScrollRange() : 0;
            i10 = re.c.e(scrollRange, i10 - scrollRange, this.J);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i10 = Math.min(Math.max(i10, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i10 < 0 && this.C0) {
            if (this.f4540e0) {
                performHapticFeedback(307);
            }
            k kVar = this.f4544i0;
            if (kVar != null) {
                kVar.notifyVerticalEdgeReached(i10, 0, this.f4554z0);
            }
        }
        if (getScrollY() <= getScrollRange() && i10 > getScrollRange() && this.C0) {
            if (this.f4540e0) {
                performHapticFeedback(307);
            }
            k kVar2 = this.f4544i0;
            if (kVar2 != null) {
                kVar2.notifyVerticalEdgeReached(i10, getScrollRange(), this.f4554z0);
            }
        }
        this.f4553x0 = i10;
        scrollTo(i9, i10);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (i9 == 2) {
            i9 = 130;
        } else if (i9 == 1) {
            i9 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i9) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i9);
        if (viewFindNextFocus != null && C(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i9, rect);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof COUISavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        COUISavedState cOUISavedState = (COUISavedState) parcelable;
        super.onRestoreInstanceState(cOUISavedState.getSuperState());
        this.A0 = cOUISavedState;
        requestLayout();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.f4555a = getScrollY();
        return cOUISavedState;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i9, int i10, int i11, int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
        ArrayList arrayList = this.d0;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.J = getContext().getResources().getDisplayMetrics().heightPixels;
        if (getScrollY() > getScrollRange()) {
            hg.c.T(this, getScrollRange());
            scrollTo(getScrollX(), getScrollY());
        }
        k kVar = this.f4543h0;
        if (kVar != null) {
            kVar.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !C(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f4542g0;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        z(e(rect));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        k kVar;
        k kVar2;
        int i9 = this.y0;
        int i10 = -1;
        int i11 = this.f4551q0;
        k kVar3 = this.f4543h0;
        if (this.f4549o0 == null) {
            this.f4549o0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.w0 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.w0);
        if (actionMasked != 0) {
            s sVar = this.E;
            if (actionMasked == 1) {
                boolean zA = A();
                boolean z10 = this.P && this.N;
                boolean z11 = this.Q && this.O && zA;
                if (z10 || z11) {
                    int y6 = (int) (motionEvent.getY() - this.M);
                    int iSqrt = (int) Math.sqrt(y6 * y6);
                    kVar = kVar3;
                    if (System.currentTimeMillis() - this.K < 100 && iSqrt < 10) {
                        Rect rect = new Rect();
                        View view = null;
                        for (int childCount = getChildCount() - 1; childCount >= 0; childCount += i10) {
                            View childAt = getChildAt(childCount);
                            if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                                childAt.getHitRect(rect);
                                boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                                motionEventObtain2.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                                if (zContains) {
                                    int[] iArr = {0, 1};
                                    boolean zDispatchTouchEvent = true;
                                    for (int i12 = 0; i12 < 2; i12++) {
                                        motionEventObtain2.setAction(iArr[i12]);
                                        zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain2);
                                    }
                                    if (zDispatchTouchEvent) {
                                        view = childAt;
                                    }
                                }
                                motionEventObtain2.recycle();
                                i10 = -1;
                            }
                        }
                        Log.d("COUINestedScrollView", "findViewToDispatchClickEvent: target: " + view);
                    }
                } else {
                    kVar = kVar3;
                }
                if (this.f4548n0) {
                    if (this.f4549o0 == null) {
                        this.f4549o0 = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.f4549o0;
                    velocityTracker.computeCurrentVelocity(1000, this.s0);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.t0);
                    if (Math.abs(yVelocity) <= this.r0) {
                        k kVar4 = this.f4543h0;
                        if (kVar4 != null && kVar4.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap weakHashMap = t0.f1408a;
                            e0.k(this);
                        }
                    } else if (getScrollY() >= 0) {
                        k kVar5 = kVar;
                        if (getScrollY() <= getScrollRange()) {
                            int i13 = -yVelocity;
                            float f3 = i13;
                            if (!sVar.b(0.0f, f3)) {
                                dispatchNestedFling(0.0f, f3, true);
                                k(i13);
                            }
                        } else if (yVelocity < 1500) {
                            if (kVar5 != null) {
                                kVar5.j(-yVelocity);
                            }
                            k kVar6 = this.f4543h0;
                            if (kVar6 != null && kVar6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                WeakHashMap weakHashMap2 = t0.f1408a;
                                e0.k(this);
                            }
                        } else {
                            int i14 = -yVelocity;
                            float f10 = i14;
                            if (!sVar.b(0.0f, f10)) {
                                dispatchNestedFling(0.0f, f10, true);
                                k(i14);
                            }
                        }
                    } else if (yVelocity > -1500) {
                        if (kVar != null) {
                            kVar.j(-yVelocity);
                        }
                        k kVar7 = this.f4543h0;
                        if (kVar7 != null && kVar7.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap weakHashMap3 = t0.f1408a;
                            e0.k(this);
                        }
                    } else {
                        int i15 = -yVelocity;
                        float f11 = i15;
                        if (!sVar.b(0.0f, f11)) {
                            dispatchNestedFling(0.0f, f11, true);
                            k(i15);
                        }
                    }
                    if ((getScrollY() < 0 || getScrollY() > getScrollRange()) && this.f4540e0) {
                        performHapticFeedback(307);
                    }
                    this.t0 = -1;
                    this.f4548n0 = false;
                    VelocityTracker velocityTracker2 = this.f4549o0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f4549o0 = null;
                    }
                    super.x(0);
                }
            } else if (actionMasked == 2) {
                if (kVar3 != null && this.f4539c0) {
                    kVar3.n();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.t0);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.t0 + " in onTouchEvent");
                } else {
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    int iF = this.f4545j0 - y9;
                    if (!this.f4548n0 && Math.abs(iF) > i11) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f4548n0 = true;
                        iF = iF > 0 ? iF - i11 : iF + i11;
                    }
                    if (this.f4548n0) {
                        boolean zC = this.E.c(0, iF, this.v0, this.f4552u0, 0);
                        int[] iArr2 = this.v0;
                        int[] iArr3 = this.f4552u0;
                        if (zC) {
                            iF -= iArr2[1];
                            this.w0 += iArr3[1];
                        }
                        this.f4545j0 = y9 - iArr3[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        if (getScrollY() < 0) {
                            iF = re.c.f(iF, getScrollY(), i9);
                        } else if (getScrollY() > getScrollRange()) {
                            iF = re.c.f(iF, getScrollY() - getScrollRange(), i9);
                        }
                        int i16 = iF;
                        if (q(i16, 0, getScrollY(), scrollRange, this.f4554z0) && !sVar.g(0)) {
                            this.f4549o0.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        iArr2[1] = 0;
                        this.E.d(scrollY2, i16 - scrollY2, this.f4552u0, iArr2, 0);
                        int i17 = this.f4545j0;
                        int i18 = iArr3[1];
                        this.f4545j0 = i17 - i18;
                        this.w0 += i18;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f4548n0 && getChildCount() > 0 && (kVar2 = this.f4543h0) != null && kVar2.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap4 = t0.f1408a;
                    e0.k(this);
                }
                this.t0 = -1;
                this.f4548n0 = false;
                VelocityTracker velocityTracker3 = this.f4549o0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f4549o0 = null;
                }
                super.x(0);
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.L = (int) motionEvent.getX(actionIndex);
                int y10 = (int) motionEvent.getY(actionIndex);
                this.f4545j0 = y10;
                this.M = y10;
                this.t0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                E(motionEvent);
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.t0);
                if (iFindPointerIndex2 == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.t0 + " in onTouchEvent ACTION_POINTER_UP");
                } else {
                    this.f4545j0 = (int) motionEvent.getY(iFindPointerIndex2);
                }
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            boolean z12 = (kVar3 == null || kVar3.g()) ? false : true;
            this.f4548n0 = z12;
            if (z12 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (kVar3 != null && !kVar3.g()) {
                this.f4537a0 = kVar3.f() != 0.0f ? this.R : 0.0f;
                kVar3.abortAnimation();
                if (this.C0) {
                    this.C0 = false;
                }
            }
            this.L = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.f4545j0 = y11;
            this.M = y11;
            this.t0 = motionEvent.getPointerId(0);
            v(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f4549o0;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        k kVar;
        super.onVisibilityChanged(view, i9);
        if (i9 == 0 || (kVar = this.f4544i0) == null) {
            return;
        }
        kVar.abortAnimation();
        this.f4544i0.f10691i = true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    public final boolean q(int i9, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10;
        boolean z11;
        int overScrollMode = getOverScrollMode();
        boolean z12 = computeHorizontalScrollRange() > (computeHorizontalScrollExtent() - getPaddingLeft()) - getPaddingRight();
        boolean z13 = computeVerticalScrollRange() > (computeVerticalScrollExtent() - getPaddingTop()) - getPaddingBottom();
        boolean z14 = overScrollMode == 0 || (overScrollMode == 1 && z12);
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        int i15 = i11 + i9;
        int i16 = !z15 ? 0 : i13;
        int i17 = -i16;
        int i18 = i16 + i12;
        if (z14 || (i10 <= 0 && i10 >= 0)) {
            i14 = i10;
            z10 = false;
        } else {
            i14 = 0;
            z10 = true;
        }
        if (z15) {
            z11 = false;
        } else if (i15 > i18) {
            z11 = true;
            i15 = i18;
        } else if (i15 < i17) {
            z11 = true;
            i15 = i17;
        } else {
            z11 = false;
        }
        if (this.f4543h0 != null && z11 && !this.E.g(1)) {
            this.f4543h0.springBack(i14, i15, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i14, i15, z10, z11);
        return z10 || z11;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void r(int i9) {
        boolean z10 = i9 == 130;
        int height = getHeight();
        Rect rect = this.f4542g0;
        if (z10) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i10 = rect.top;
        int i11 = height + i10;
        rect.bottom = i11;
        F(i9, i10, i11);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f4546k0) {
            this.m0 = view2;
        } else {
            Rect rect = this.f4542g0;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f4549o0) != null) {
            velocityTracker.recycle();
            this.f4549o0 = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f4546k0 = true;
        super.requestLayout();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void scrollTo(int i9, int i10) {
        if (getChildCount() > 0) {
            if (getScrollX() == i9 && getScrollY() == i10) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (this.D0 == null) {
                this.D0 = Boolean.valueOf(s4.a.t() != 0);
            }
            if (this.D0.booleanValue()) {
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

    public void setAvoidAccidentalTouch(boolean z10) {
        this.f4538b0 = z10;
    }

    public void setClampScrollRange(boolean z10) {
        this.f4541f0 = z10;
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.T = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.S = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i9) {
        this.U = i9;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k kVar = this.f4544i0;
        if (kVar == null || kVar.f10687e == z10) {
            return;
        }
        kVar.f10687e = z10;
        kVar.f10689g = 0L;
        kVar.f10688f = 0;
        kVar.f10690h = 1.0f;
    }

    public void setEnableVibrator(boolean z10) {
        this.f4540e0 = z10;
    }

    public void setEventFilterTangent(float f3) {
        this.V = f3;
    }

    public void setFastFlingThreshold(float f3) {
        this.W = Math.max(f3, 0.0f);
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.f4539c0 = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.Q = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.P = z10;
    }

    public void setOnScrollChangeListener(c cVar) {
    }

    @Override // androidx.core.widget.NestedScrollView
    public void setSmoothScrollingEnabled(boolean z10) {
        this.f4550p0 = z10;
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k kVar = this.f4544i0;
        if (kVar != null) {
            kVar.getClass();
            k.f10683m = z10;
        }
    }

    public final boolean y() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final void z(int i9) {
        if (i9 != 0) {
            if (this.f4550p0) {
                u(0, i9, false);
            } else {
                scrollBy(0, i9);
            }
        }
    }

    public COUINestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUINestedScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.J = 0;
        this.P = true;
        this.Q = true;
        new Paint();
        this.S = false;
        this.T = false;
        this.U = 2500;
        this.V = 20.0f;
        this.W = 1500.0f;
        this.f4538b0 = true;
        this.f4539c0 = true;
        this.d0 = new ArrayList();
        this.f4540e0 = true;
        this.f4541f0 = true;
        this.f4542g0 = new Rect();
        this.f4543h0 = null;
        this.f4544i0 = null;
        this.f4546k0 = true;
        this.f4547l0 = false;
        this.m0 = null;
        this.f4548n0 = false;
        this.f4550p0 = true;
        this.t0 = -1;
        this.f4552u0 = new int[2];
        this.v0 = new int[2];
        this.C0 = false;
        this.D0 = null;
        k kVar = new k(context);
        this.f4544i0 = kVar;
        kVar.m(2.15f);
        k kVar2 = this.f4544i0;
        kVar2.f10685a.f10672p = true;
        kVar2.f10686b.f10672p = true;
        this.f4543h0 = kVar2;
        setEnableFlingSpeedIncrease(true);
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f4551q0 = viewConfiguration.getScaledTouchSlop();
        this.r0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.s0 = viewConfiguration.getScaledMaximumFlingVelocity();
        int i10 = displayMetrics.heightPixels;
        this.y0 = i10;
        this.f4554z0 = i10;
        this.J = i10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINestedScrollView, i9, 0);
        this.f4540e0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUINestedScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
