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
import androidx.core.widget.NestedScrollView;
import com.support.scrollview.R$styleable;
import d5.k;
import i0.o0;
import i0.q;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class COUINestedScrollView extends NestedScrollView {
    public int E;
    public long F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;
    public boolean O;
    public int P;
    public float Q;
    public float R;
    public float S;
    public boolean T;
    public boolean U;
    public final ArrayList V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Rect f3727a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final k f3728b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final k f3729c0;
    public int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f3730e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3731f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f3732g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f3733h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public VelocityTracker f3734i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f3735j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f3736k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f3737l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f3738m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3739n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f3740o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int[] f3741p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f3742q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f3743r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f3744s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final int f3745t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public COUISavedState f3746u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f3747v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f3748w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Boolean f3749x0;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3750a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("NestedScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return okio.a.l(sb, this.f3750a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f3750a);
        }
    }

    public COUINestedScrollView(Context context) {
        this(context, null);
    }

    public static boolean D(View view, COUINestedScrollView cOUINestedScrollView) {
        if (view == cOUINestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && D((View) parent, cOUINestedScrollView);
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.f3728b0 == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.f3728b0.g();
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f3747v0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f3747v0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f3747v0;
    }

    public final boolean A() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    public final void B(int i7) {
        if (i7 != 0) {
            if (this.f3735j0) {
                w(0, i7, false);
            } else {
                scrollBy(0, i7);
            }
        }
    }

    public final boolean C() {
        return getScrollY() < 0 || getScrollY() > getScrollRange();
    }

    public final boolean E(View view, int i7, int i10) {
        Rect rect = this.f3727a0;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i7 >= getScrollY() && rect.top - i7 <= getScrollY() + i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    public final void F(int i7, int i10, int[] iArr) {
        int scrollRange;
        int scrollY = getScrollY();
        if (getOverScrollMode() != 2 && (getOverScrollMode() != 1 || getChildAt(0).getHeight() > getHeight())) {
            scrollRange = i7;
        } else if (getScrollY() + i7 < 0) {
            scrollRange = -getScrollY();
        } else if (getScrollY() + i7 > getScrollRange()) {
            scrollRange = getScrollRange() - getScrollY();
        } else {
            scrollRange = i7;
        }
        scrollBy(0, scrollRange);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        h(0, scrollY2, 0, scrollRange - scrollY2, null, i10, iArr);
    }

    public final void G(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3739n0) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.G = (int) motionEvent.getX(i7);
            int y5 = (int) motionEvent.getY(i7);
            this.d0 = y5;
            this.H = y5;
            this.f3739n0 = motionEvent.getPointerId(i7);
            VelocityTracker velocityTracker = this.f3734i0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean H(int i7, int i10, int i11) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z11 = i7 == 33;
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
            B(z11 ? i10 - scrollY : i11 - i12);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i7);
        }
        return z10;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        k kVar = this.f3728b0;
        if (kVar == null || !kVar.computeScrollOffset()) {
            if (this.f3748w0) {
                this.f3748w0 = false;
                return;
            }
            return;
        }
        int iJ = kVar.j();
        if (!A() && getOverScrollMode() != 0 && (iJ < 0 || iJ > getScrollRange())) {
            if (kVar != null) {
                kVar.abortAnimation();
            }
            super.z(1);
            kVar.abortAnimation();
            return;
        }
        int i7 = iJ - this.f3743r0;
        this.f3743r0 = iJ;
        int[] iArr = this.f3741p0;
        iArr[1] = 0;
        f(0, i7, iArr, null, 1);
        int i10 = i7 - iArr[1];
        int scrollRange = getScrollRange();
        if (i10 != 0) {
            int scrollY = getScrollY();
            r(i10, getScrollX(), scrollY, scrollRange, this.f3745t0);
            int scrollY2 = getScrollY() - scrollY;
            iArr[1] = 0;
            h(0, scrollY2, 0, i10 - scrollY2, this.f3740o0, 1, iArr);
            int i11 = iArr[1];
        }
        if (kVar.h()) {
            super.z(1);
        } else {
            WeakHashMap weakHashMap = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean d(int i7) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !E(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i7 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i7 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i7 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            B(maxScrollAmount);
        } else {
            Rect rect = this.f3727a0;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            B(e(rect));
            viewFindNextFocus.requestFocus(i7);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || E(viewFindFocus, 0, getHeight())) {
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
        return super.dispatchKeyEvent(keyEvent) || k(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        if (this.N || (this.O && C())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            Log.d("COUINestedScrollView", "dispatchTouchEvent: current velocity " + velocityAlongScrollableDirection + " threshold " + this.P);
            if (motionEvent.getActionMasked() == 0 && this.P >= Math.abs(velocityAlongScrollableDirection)) {
                k kVar2 = this.f3728b0;
                float f2 = 0.0f;
                if (kVar2 != null && kVar2.g() != 0.0f) {
                    f2 = this.M;
                }
                this.S = f2;
                k kVar3 = this.f3728b0;
                if (kVar3 != null) {
                    kVar3.abortAnimation();
                }
                super.z(0);
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (kVar = this.f3728b0) != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, i0.s
    public final void g(View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
        F(i12, i13, iArr);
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

    @Override // androidx.core.widget.NestedScrollView, i0.r
    public final void i(View view, int i7, int i10, int i11, int i12, int i13) {
        F(i12, i13, null);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean k(KeyEvent keyEvent) {
        this.f3727a0.setEmpty();
        if (A()) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return !keyEvent.isAltPressed() ? d(33) : m(33);
                }
                if (keyCode == 20) {
                    return !keyEvent.isAltPressed() ? d(130) : m(130);
                }
                if (keyCode == 62) {
                    s(keyEvent.isShiftPressed() ? 33 : 130);
                    return false;
                }
            }
        } else if (isFocused() && keyEvent.getKeyCode() != 4) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void l(int i7) {
        this.M = i7;
        if (getChildCount() > 0) {
            k kVar = this.f3728b0;
            if (kVar != null) {
                kVar.l(getScrollX(), getScrollY(), 0, i7);
            }
            x(2, 1);
            this.f3743r0 = getScrollY();
            WeakHashMap weakHashMap = o0.f6329a;
            postInvalidateOnAnimation();
            if (this.f3748w0) {
                return;
            }
            this.f3748w0 = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean m(int i7) {
        int childCount;
        boolean z10 = i7 == 130;
        int height = getHeight();
        Rect rect = this.f3727a0;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return H(i7, rect.top, rect.bottom);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3731f0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f3729c0;
        if (kVar != null) {
            kVar.f5487i = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f3733h0) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i7 = scrollY - verticalScrollFactorCompat;
                if (i7 < 0) {
                    scrollRange = 0;
                } else if (i7 <= scrollRange) {
                    scrollRange = i7;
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
        k kVar2 = this.f3728b0;
        int action = motionEvent.getAction();
        if (action == 2 && this.f3733h0) {
            return true;
        }
        int i7 = action & 255;
        if (i7 == 0) {
            float fG = kVar2 != null ? kVar2.g() : 0.0f;
            boolean z10 = !this.T || Math.abs(this.M) > this.R || Math.abs(this.S) > this.R;
            this.I = Math.abs(fG) > 0.0f && Math.abs(fG) < 250.0f && z10;
            this.J = C();
            this.F = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder("onInterceptTouchEvent: ACTION_DOWN, isFastFlingY = ");
            sb.append(z10);
            sb.append(", isSlowScrolling = ");
            sb.append(this.I);
            sb.append(", \nMath.abs(scrollVelocityY) > 0 = ");
            sb.append(Math.abs(fG) > 0.0f);
            sb.append(", \nscrollVelocityY = ");
            sb.append(fG);
            sb.append(", \nMath.abs(scrollVelocityY) < SLOW_SCROLL_THRESHOLD = ");
            sb.append(Math.abs(fG) < 250.0f);
            sb.append(", \nisOverScrolling = ");
            sb.append(this.J);
            sb.append(", scrollVelocityY = ");
            sb.append(Math.abs(fG));
            sb.append(", mFlingVelocityY = ");
            sb.append(this.M);
            Log.d("COUINestedScrollView", sb.toString());
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int x7 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y5 < childAt.getTop() - scrollY || y5 >= childAt.getBottom() - scrollY || x7 < childAt.getLeft() || x7 >= childAt.getRight()) {
                    this.f3733h0 = false;
                    velocityTracker = this.f3734i0;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f3734i0 = null;
                    }
                } else {
                    this.G = x5;
                    this.d0 = y5;
                    this.H = y5;
                    this.f3739n0 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f3734i0;
                    if (velocityTracker3 == null) {
                        this.f3734i0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f3734i0.addMovement(motionEvent);
                    if (kVar2 != null) {
                        kVar2.computeScrollOffset();
                    }
                    this.f3733h0 = (kVar2 == null || kVar2.h()) ? false : true;
                    x(2, 0);
                }
            } else {
                this.f3733h0 = false;
                velocityTracker = this.f3734i0;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f3734i0 = null;
                }
            }
        } else if (i7 == 1) {
            this.f3733h0 = false;
            this.f3739n0 = -1;
            velocityTracker2 = this.f3734i0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f3734i0 = null;
            }
            kVar = this.f3728b0;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap = o0.f6329a;
                postInvalidateOnAnimation();
            }
            super.z(0);
        } else if (i7 == 2) {
            int i10 = this.f3739n0;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int x10 = (int) motionEvent.getX(iFindPointerIndex);
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x10 - this.G);
                    int iAbs2 = Math.abs(y6 - this.H);
                    if (iAbs2 > this.f3736k0 && (2 & getNestedScrollAxes()) == 0) {
                        float f2 = iAbs;
                        float f10 = iAbs2;
                        if ((!this.N && (!this.O || !C())) || f2 == 0.0f || Math.abs(f10 / f2) > Math.tan(((double) this.Q) * 0.017453292519943295d)) {
                            this.f3733h0 = true;
                            this.d0 = y6;
                            if (this.f3734i0 == null) {
                                this.f3734i0 = VelocityTracker.obtain();
                            }
                            this.f3734i0.addMovement(motionEvent);
                            this.f3742q0 = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
        } else if (i7 == 3) {
            this.f3733h0 = false;
            this.f3739n0 = -1;
            velocityTracker2 = this.f3734i0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f3734i0 = null;
            }
            kVar = this.f3728b0;
            if (kVar != null) {
                WeakHashMap weakHashMap2 = o0.f6329a;
                postInvalidateOnAnimation();
            }
            super.z(0);
        } else if (i7 == 5) {
            this.G = (int) motionEvent.getX(0);
            this.H = (int) motionEvent.getY(0);
        } else if (i7 == 6) {
            G(motionEvent);
        }
        return this.f3733h0;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int scrollY = getScrollY();
        super.onLayout(z10, i7, i10, i11, i12);
        int i13 = 0;
        this.f3730e0 = false;
        View view = this.f3732g0;
        if (view != null && D(view, this)) {
            View view2 = this.f3732g0;
            Rect rect = this.f3727a0;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        this.f3732g0 = null;
        if (!this.f3731f0) {
            if (this.f3746u0 != null) {
                scrollTo(getScrollX(), this.f3746u0.f3750a);
                this.f3746u0 = null;
            }
            androidx.appcompat.app.b.m(this, scrollY);
        }
        androidx.appcompat.app.b.m(this, scrollY);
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
        this.f3731f0 = true;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i10, int i11, int i12) {
        F(i12, 0, null);
        this.f3743r0 += i12;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onOverScrolled(int i7, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i7) {
            return;
        }
        if ((i10 < 0 || i10 > getScrollRange()) && this.f3748w0) {
            int scrollRange = i10 >= getScrollRange() ? getScrollRange() : 0;
            i10 = z7.d.a(scrollRange, i10 - scrollRange, this.E);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i10 = Math.min(Math.max(i10, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i10 < 0 && this.f3748w0) {
            if (this.W) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            k kVar = this.f3729c0;
            if (kVar != null) {
                kVar.notifyVerticalEdgeReached(i10, 0, this.f3745t0);
            }
        }
        if (getScrollY() <= getScrollRange() && i10 > getScrollRange() && this.f3748w0) {
            if (this.W) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            k kVar2 = this.f3729c0;
            if (kVar2 != null) {
                kVar2.notifyVerticalEdgeReached(i10, getScrollRange(), this.f3745t0);
            }
        }
        this.f3743r0 = i10;
        scrollTo(i7, i10);
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
        awakenScrollBars();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i7, Rect rect) {
        if (i7 == 2) {
            i7 = 130;
        } else if (i7 == 1) {
            i7 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i7) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i7);
        if (viewFindNextFocus != null && E(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i7, rect);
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
        this.f3746u0 = cOUISavedState;
        requestLayout();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.f3750a = getScrollY();
        return cOUISavedState;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i7, int i10, int i11, int i12) {
        super.onScrollChanged(i7, i10, i11, i12);
        ArrayList arrayList = this.V;
        if (arrayList.size() > 0) {
            throw a0.c.i(arrayList, 0);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.E = getContext().getResources().getDisplayMetrics().heightPixels;
        if (getScrollY() > getScrollRange()) {
            androidx.appcompat.app.b.m(this, getScrollRange());
            scrollTo(getScrollX(), getScrollY());
        }
        k kVar = this.f3728b0;
        if (kVar != null) {
            kVar.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !E(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f3727a0;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        B(e(rect));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i7;
        k kVar;
        int i10 = this.f3744s0;
        int i11 = this.f3736k0;
        k kVar2 = this.f3728b0;
        if (this.f3734i0 == null) {
            this.f3734i0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3742q0 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f3742q0);
        if (actionMasked != 0) {
            q qVar = this.f1304y;
            if (actionMasked == 1) {
                boolean zC = C();
                boolean z10 = this.K && this.I;
                boolean z11 = this.L && this.J && zC;
                if (z10 || z11) {
                    int y5 = (int) (motionEvent.getY() - this.H);
                    int i12 = -1;
                    int iSqrt = (int) Math.sqrt(y5 * y5);
                    if (System.currentTimeMillis() - this.F >= 100 || iSqrt >= 10) {
                        i7 = -1;
                    } else {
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
                                    boolean zDispatchTouchEvent = true;
                                    for (int i13 = 0; i13 < 2; i13++) {
                                        motionEventObtain2.setAction(iArr[i13]);
                                        zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain2);
                                    }
                                    if (zDispatchTouchEvent) {
                                        view = childAt;
                                    }
                                }
                                motionEventObtain2.recycle();
                            }
                            childCount--;
                            i12 = i12;
                        }
                        i7 = i12;
                        Log.d("COUINestedScrollView", "findViewToDispatchClickEvent: target: " + view);
                    }
                } else {
                    i7 = -1;
                }
                if (this.f3733h0) {
                    if (this.f3734i0 == null) {
                        this.f3734i0 = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.f3734i0;
                    velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.f3738m0);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.f3739n0);
                    if (Math.abs(yVelocity) <= this.f3737l0) {
                        k kVar3 = this.f3728b0;
                        if (kVar3 != null && kVar3.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap weakHashMap = o0.f6329a;
                            postInvalidateOnAnimation();
                        }
                    } else if (getScrollY() < 0) {
                        if (yVelocity > -1500) {
                            if (kVar2 != null) {
                                kVar2.k(-yVelocity);
                            }
                            k kVar4 = this.f3728b0;
                            if (kVar4 != null && kVar4.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                WeakHashMap weakHashMap2 = o0.f6329a;
                                postInvalidateOnAnimation();
                            }
                        } else {
                            int i14 = -yVelocity;
                            float f2 = i14;
                            if (!qVar.b(0.0f, f2)) {
                                dispatchNestedFling(0.0f, f2, true);
                                l(i14);
                            }
                        }
                    } else if (getScrollY() <= getScrollRange()) {
                        int i15 = -yVelocity;
                        float f10 = i15;
                        if (!qVar.b(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            l(i15);
                        }
                    } else if (yVelocity < 1500) {
                        if (kVar2 != null) {
                            kVar2.k(-yVelocity);
                        }
                        k kVar5 = this.f3728b0;
                        if (kVar5 != null && kVar5.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap weakHashMap3 = o0.f6329a;
                            postInvalidateOnAnimation();
                        }
                    } else {
                        int i16 = -yVelocity;
                        float f11 = i16;
                        if (!qVar.b(0.0f, f11)) {
                            dispatchNestedFling(0.0f, f11, true);
                            l(i16);
                        }
                    }
                    if ((getScrollY() < 0 || getScrollY() > getScrollRange()) && this.W) {
                        performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
                    }
                    this.f3739n0 = i7;
                    this.f3733h0 = false;
                    VelocityTracker velocityTracker2 = this.f3734i0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f3734i0 = null;
                    }
                    super.z(0);
                }
            } else if (actionMasked == 2) {
                if (kVar2 != null && this.U) {
                    kVar2.o();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3739n0);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.f3739n0 + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i17 = this.d0 - y6;
                    if (!this.f3733h0 && Math.abs(i17) > i11) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3733h0 = true;
                        i17 = i17 > 0 ? i17 - i11 : i17 + i11;
                    }
                    int i18 = i17;
                    if (this.f3733h0) {
                        boolean zC2 = this.f1304y.c(0, i18, this.f3741p0, this.f3740o0, 0);
                        int[] iArr2 = this.f3741p0;
                        int[] iArr3 = this.f3740o0;
                        if (zC2) {
                            i18 -= iArr2[1];
                            this.f3742q0 += iArr3[1];
                        }
                        int iB = i18;
                        this.d0 = y6 - iArr3[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        if (getScrollY() < 0) {
                            iB = z7.d.b(iB, getScrollY(), i10);
                        } else if (getScrollY() > getScrollRange()) {
                            iB = z7.d.b(iB, getScrollY() - getScrollRange(), i10);
                        }
                        int i19 = iB;
                        if (r(i19, 0, getScrollY(), scrollRange, this.f3745t0) && !qVar.f(0)) {
                            this.f3734i0.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        iArr2[1] = 0;
                        h(0, scrollY2, 0, i19 - scrollY2, this.f3740o0, 0, iArr2);
                        int i20 = this.d0;
                        int i21 = iArr3[1];
                        this.d0 = i20 - i21;
                        this.f3742q0 += i21;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3733h0 && getChildCount() > 0 && (kVar = this.f3728b0) != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap4 = o0.f6329a;
                    postInvalidateOnAnimation();
                }
                this.f3739n0 = -1;
                this.f3733h0 = false;
                VelocityTracker velocityTracker3 = this.f3734i0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f3734i0 = null;
                }
                super.z(0);
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.G = (int) motionEvent.getX(actionIndex);
                int y10 = (int) motionEvent.getY(actionIndex);
                this.d0 = y10;
                this.H = y10;
                this.f3739n0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                G(motionEvent);
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f3739n0);
                if (iFindPointerIndex2 == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.f3739n0 + " in onTouchEvent ACTION_POINTER_UP");
                } else {
                    this.d0 = (int) motionEvent.getY(iFindPointerIndex2);
                }
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            boolean z12 = (kVar2 == null || kVar2.h()) ? false : true;
            this.f3733h0 = z12;
            if (z12 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (kVar2 != null && !kVar2.h()) {
                this.S = kVar2.g() != 0.0f ? this.M : 0.0f;
                kVar2.abortAnimation();
                if (this.f3748w0) {
                    this.f3748w0 = false;
                }
            }
            this.G = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.d0 = y11;
            this.H = y11;
            this.f3739n0 = motionEvent.getPointerId(0);
            x(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f3734i0;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        k kVar;
        super.onVisibilityChanged(view, i7);
        if (i7 == 0 || (kVar = this.f3729c0) == null) {
            return;
        }
        kVar.abortAnimation();
        this.f3729c0.f5487i = true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    public final boolean r(int i7, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        int overScrollMode = getOverScrollMode();
        boolean z12 = computeHorizontalScrollRange() > (computeHorizontalScrollExtent() - getPaddingLeft()) - getPaddingRight();
        boolean z13 = computeVerticalScrollRange() > (computeVerticalScrollExtent() - getPaddingTop()) - getPaddingBottom();
        boolean z14 = overScrollMode == 0 || (overScrollMode == 1 && z12);
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        int i16 = i11 + i7;
        int i17 = !z15 ? 0 : i13;
        int i18 = -i17;
        int i19 = i17 + i12;
        if (z14 || (i10 <= 0 && i10 >= 0)) {
            i14 = i10;
            z10 = false;
        } else {
            i14 = 0;
            z10 = true;
        }
        if (z15) {
            i15 = i16;
            z11 = false;
        } else if (i16 > i19) {
            i15 = i19;
            z11 = true;
        } else if (i16 < i18) {
            z11 = true;
            i15 = i18;
        } else {
            i15 = i16;
            z11 = false;
        }
        if (this.f3728b0 != null && z11 && !this.f1304y.f(1)) {
            this.f3728b0.springBack(i14, i15, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i14, i15, z10, z11);
        return z10 || z11;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f3730e0) {
            this.f3732g0 = view2;
        } else {
            Rect rect = this.f3727a0;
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
        if (z10 && (velocityTracker = this.f3734i0) != null) {
            velocityTracker.recycle();
            this.f3734i0 = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3730e0 = true;
        super.requestLayout();
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void s(int i7) {
        boolean z10 = i7 == 130;
        int height = getHeight();
        Rect rect = this.f3727a0;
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
        H(i7, i10, i11);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void scrollTo(int i7, int i10) {
        if (getChildCount() > 0) {
            if (getScrollX() == i7 && getScrollY() == i10) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (this.f3749x0 == null) {
                this.f3749x0 = Boolean.valueOf(pa.d.l() != 0);
            }
            if (this.f3749x0.booleanValue()) {
                androidx.appcompat.app.b.l(this, i7);
                androidx.appcompat.app.b.m(this, i10);
                onScrollChanged(i7, i10, scrollX, scrollY);
            } else {
                super.scrollTo(i7, i10);
            }
            if (awakenScrollBars()) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    public void setAvoidAccidentalTouch(boolean z10) {
        this.T = z10;
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.O = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.N = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i7) {
        this.P = i7;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k kVar = this.f3729c0;
        if (kVar == null || kVar.f5483e == z10) {
            return;
        }
        kVar.f5483e = z10;
        kVar.f5485g = 0L;
        kVar.f5484f = 0;
        kVar.f5486h = 1.0f;
    }

    public void setEnableVibrator(boolean z10) {
        this.W = z10;
    }

    public void setEventFilterTangent(float f2) {
        this.Q = f2;
    }

    public void setFastFlingThreshold(float f2) {
        this.R = Math.max(f2, 0.0f);
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.U = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.L = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.K = z10;
    }

    public void setOnScrollChangeListener(c cVar) {
    }

    @Override // androidx.core.widget.NestedScrollView
    public void setSmoothScrollingEnabled(boolean z10) {
        this.f3735j0 = z10;
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k kVar = this.f3729c0;
        if (kVar != null) {
            kVar.getClass();
            k.f5478m = z10;
        }
    }

    public COUINestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUINestedScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.E = 0;
        this.K = true;
        this.L = true;
        new Paint();
        this.N = false;
        this.O = false;
        this.P = 2500;
        this.Q = 20.0f;
        this.R = 1500.0f;
        this.T = true;
        this.U = true;
        this.V = new ArrayList();
        this.W = true;
        this.f3727a0 = new Rect();
        this.f3728b0 = null;
        this.f3729c0 = null;
        this.f3730e0 = true;
        this.f3731f0 = false;
        this.f3732g0 = null;
        this.f3733h0 = false;
        this.f3735j0 = true;
        this.f3739n0 = -1;
        this.f3740o0 = new int[2];
        this.f3741p0 = new int[2];
        this.f3748w0 = false;
        this.f3749x0 = null;
        k kVar = new k(context);
        this.f3729c0 = kVar;
        kVar.n(2.15f);
        k kVar2 = this.f3729c0;
        kVar2.f5480a.f5466p = true;
        kVar2.f5481b.f5466p = true;
        this.f3728b0 = kVar2;
        setEnableFlingSpeedIncrease(true);
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3736k0 = viewConfiguration.getScaledTouchSlop();
        this.f3737l0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3738m0 = viewConfiguration.getScaledMaximumFlingVelocity();
        int i10 = displayMetrics.heightPixels;
        this.f3744s0 = i10;
        this.f3745t0 = i10;
        this.E = i10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINestedScrollView, i7, 0);
        this.W = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUINestedScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
