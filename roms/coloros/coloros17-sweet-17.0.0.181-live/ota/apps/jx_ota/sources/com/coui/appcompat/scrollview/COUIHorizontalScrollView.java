package com.coui.appcompat.scrollview;

import android.content.Context;
import android.content.res.TypedArray;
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
import android.widget.HorizontalScrollView;
import com.support.scrollview.R$styleable;
import java.util.ArrayList;
import k2.k;

/* JADX INFO: loaded from: classes.dex */
public class COUIHorizontalScrollView extends HorizontalScrollView {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public float F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public Boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4520b;
    public final Rect c;
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f4521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f4525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4526j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4527p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4529s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4530t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4531u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4532v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f4533w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4534y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4535z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4536a;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return dc.a.h(sb2, this.f4536a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f4536a);
        }
    }

    public COUIHorizontalScrollView(Context context) {
        this(context, null);
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingLeft()) - getPaddingRight()));
        }
        return 0;
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.d == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.d.a();
    }

    public final void a(int i9) {
        if (i9 != 0) {
            if (this.f4527p) {
                g(i9);
            } else {
                scrollBy(i9, 0);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i9) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i9);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !d(viewFindNextFocus, maxScrollAmount)) {
            if (i9 == 17 && getScrollX() < maxScrollAmount) {
                maxScrollAmount = getScrollX();
            } else if (i9 == 66 && getChildCount() > 0) {
                int right = getChildAt(0).getRight() - (getWidth() + getScrollX());
                if (right < maxScrollAmount) {
                    maxScrollAmount = right;
                }
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i9 != 66) {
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
        if (viewFindFocus == null || !viewFindFocus.isFocused() || d(viewFindFocus, 0)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public final View b(int i9, int i10, boolean z10) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = focusables.get(i11);
            int left = view2.getLeft();
            int right = view2.getRight();
            if (i9 < right && left < i10) {
                boolean z12 = i9 < left && right < i10;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z10 && left < view.getLeft()) || (!z10 && right > view.getRight());
                    if (z11) {
                        if (z12 && z13) {
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else if (z13) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    public final boolean c() {
        return getScrollX() < 0 || getScrollX() > getScrollRange();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void computeScroll() {
        k kVar = this.d;
        if (kVar == null || !kVar.computeScrollOffset()) {
            if (this.K) {
                this.K = false;
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int iB = this.d.b();
        int i9 = this.d.i();
        if (scrollX != iB || scrollY != i9) {
            overScrollBy(iB - scrollX, i9 - scrollY, scrollX, scrollY, getScrollRange(), 0, this.f4532v, 0, false);
            onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
        }
        if (awakenScrollBars()) {
            return;
        }
        postInvalidateOnAnimation();
    }

    public final boolean d(View view, int i9) {
        Rect rect = this.c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.right + i9 >= getScrollX()) {
            if (rect.left - i9 <= getWidth() + getScrollX()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        if (this.G || (this.H && c())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.I >= Math.abs(velocityAlongScrollableDirection)) {
                k kVar2 = this.d;
                if (kVar2 != null) {
                    int i9 = (kVar2.a() > 0.0f ? 1 : (kVar2.a() == 0.0f ? 0 : -1));
                }
                k kVar3 = this.d;
                if (kVar3 != null) {
                    kVar3.abortAnimation();
                }
                stopNestedScroll();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (kVar = this.d) != null && kVar.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.x) {
            int i9 = action == 0 ? 1 : 0;
            int x = (int) motionEvent.getX(i9);
            this.f4522f = x;
            this.f4535z = x;
            this.A = (int) motionEvent.getY(i9);
            this.x = motionEvent.getPointerId(i9);
            VelocityTracker velocityTracker = this.f4525i;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        this.c.setEmpty();
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getWidth() < getPaddingRight() + getPaddingLeft() + childAt.getWidth()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 21) {
                    return !keyEvent.isAltPressed() ? arrowScroll(17) : fullScroll(17);
                }
                if (keyCode == 22) {
                    return !keyEvent.isAltPressed() ? arrowScroll(66) : fullScroll(66);
                }
                if (keyCode != 62) {
                    return false;
                }
                pageScroll(keyEvent.isShiftPressed() ? 17 : 66);
                return false;
            }
        }
        if (!isFocused()) {
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 66);
        return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(66)) ? false : true;
    }

    public final boolean f(int i9, int i10, int i11) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i12 = width + scrollX;
        boolean z10 = false;
        boolean z11 = i9 == 17;
        View viewB = b(i10, i11, z11);
        if (viewB == null) {
            viewB = this;
        }
        if (i10 < scrollX || i11 > i12) {
            a(z11 ? i10 - scrollX : i11 - i12);
            z10 = true;
        }
        if (viewB != findFocus()) {
            viewB.requestFocus(i9);
        }
        return z10;
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i9) {
        this.F = i9;
        if (getChildCount() > 0) {
            Math.max(0, (getChildAt(0).getRight() - getPaddingLeft()) - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            k kVar = this.d;
            if (kVar != null) {
                kVar.k(getScrollX(), getScrollY(), i9, 0);
            }
            if (!this.K) {
                this.K = true;
            }
            boolean z10 = i9 > 0;
            View viewFindFocus = findFocus();
            k kVar2 = this.d;
            int i10 = kVar2 != null ? (int) kVar2.f10685a.f10666j : 0;
            int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength() / 2;
            int i11 = i10 + horizontalFadingEdgeLength;
            int width = (getWidth() + i10) - horizontalFadingEdgeLength;
            View viewB = (viewFindFocus == null || viewFindFocus.getLeft() >= width || viewFindFocus.getRight() <= i11) ? b(i11, width, z10) : viewFindFocus;
            if (viewB == null) {
                viewB = this;
            }
            if (viewB != viewFindFocus) {
                viewB.requestFocus(z10 ? 66 : 17);
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean fullScroll(int i9) {
        boolean z10 = i9 == 66;
        int width = getWidth();
        Rect rect = this.c;
        rect.left = 0;
        rect.right = width;
        if (z10 && getChildCount() > 0) {
            rect.right = getChildAt(0).getRight();
            rect.left = rect.right - width;
        }
        return f(i9, rect.left, rect.right);
    }

    public final void g(int i9) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f4520b > 250) {
            int iMax = Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            int scrollX = getScrollX();
            int iMax2 = Math.max(0, Math.min(i9 + scrollX, iMax)) - scrollX;
            k kVar = this.d;
            if (kVar != null) {
                kVar.startScroll(scrollX, getScrollY(), iMax2, 0);
            }
            postInvalidateOnAnimation();
        } else {
            k kVar2 = this.d;
            if (kVar2 != null && !kVar2.g()) {
                this.d.a();
                this.d.abortAnimation();
                if (this.K) {
                    this.K = false;
                }
            }
            scrollBy(i9, 0);
        }
        this.f4520b = AnimationUtils.currentAnimationTimeMillis();
    }

    public int getScrollableRange() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isFillViewport() {
        return this.f4526j;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isSmoothScrollingEnabled() {
        return this.f4527p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.K) {
            this.K = false;
        }
        k kVar = this.f4521e;
        if (kVar != null) {
            kVar.f10691i = true;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f4524h) {
            if (motionEvent.isFromSource(2)) {
                axisValue = (motionEvent.getMetaState() & 1) != 0 ? -motionEvent.getAxisValue(9) : motionEvent.getAxisValue(10);
            } else {
                axisValue = motionEvent.isFromSource(4194304) ? motionEvent.getAxisValue(26) : 0.0f;
            }
            int iRound = Math.round(axisValue * this.f4533w);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollX = getScrollX();
                int i9 = iRound + scrollX;
                if (i9 < 0) {
                    scrollRange = 0;
                } else if (i9 <= scrollRange) {
                    scrollRange = i9;
                }
                if (scrollRange != scrollX) {
                    super.scrollTo(scrollRange, getScrollY());
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d4  */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        k kVar;
        int action = motionEvent.getAction();
        if (action == 2 && this.f4524h) {
            return true;
        }
        int i9 = action & 255;
        if (i9 == 0) {
            k kVar2 = this.d;
            float fA = kVar2 != null ? kVar2.a() : 0.0f;
            this.B = Math.abs(fA) > 0.0f && Math.abs(fA) < 250.0f && ((Math.abs(this.F) > 1500.0f ? 1 : (Math.abs(this.F) == 1500.0f ? 0 : -1)) > 0);
            this.C = c();
            this.f4534y = System.currentTimeMillis();
            int x = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int y9 = (int) motionEvent.getY();
            if (getChildCount() > 0) {
                int scrollX = getScrollX();
                View childAt = getChildAt(0);
                if (y9 < childAt.getTop() || y9 >= childAt.getBottom() || x < childAt.getLeft() - scrollX || x >= childAt.getRight() - scrollX) {
                    this.f4524h = false;
                    velocityTracker = this.f4525i;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f4525i = null;
                    }
                } else {
                    this.f4522f = x;
                    this.f4535z = x;
                    this.A = y6;
                    this.x = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f4525i;
                    if (velocityTracker2 == null) {
                        this.f4525i = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f4525i.addMovement(motionEvent);
                    k kVar3 = this.d;
                    this.f4524h = (kVar3 == null || kVar3.g()) ? false : true;
                }
            } else {
                this.f4524h = false;
                velocityTracker = this.f4525i;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f4525i = null;
                }
            }
        } else if (i9 == 1) {
            this.f4524h = false;
            this.x = -1;
            kVar = this.d;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
        } else if (i9 == 2) {
            int i10 = this.x;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIHorScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int x2 = (int) motionEvent.getX(iFindPointerIndex);
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x2 - this.f4535z);
                    int iAbs2 = Math.abs(y10 - this.A);
                    if (iAbs > this.f4528r && (getNestedScrollAxes() & 1) == 0) {
                        float f3 = iAbs;
                        float f10 = iAbs2;
                        if ((!this.G && (!this.H || !c())) || f10 == 0.0f || Math.abs(f3 / f10) > Math.tan(((double) this.J) * 0.017453292519943295d)) {
                            this.f4524h = true;
                            this.f4522f = x2;
                            if (this.f4525i == null) {
                                this.f4525i = VelocityTracker.obtain();
                            }
                            this.f4525i.addMovement(motionEvent);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
        } else if (i9 == 3) {
            this.f4524h = false;
            this.x = -1;
            kVar = this.d;
            if (kVar != null) {
                postInvalidateOnAnimation();
            }
        } else if (i9 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int x4 = (int) motionEvent.getX(actionIndex);
            this.f4522f = x4;
            this.f4535z = x4;
            this.A = (int) motionEvent.getY(actionIndex);
            this.x = motionEvent.getPointerId(actionIndex);
        } else if (i9 == 6) {
            e(motionEvent);
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.x);
            if (iFindPointerIndex2 == -1) {
                Log.e("COUIHorScrollView", "Invalid pointerId=" + this.x + " in onInterceptTouchEvent ACTION_POINTER_UP");
            } else {
                int x10 = (int) motionEvent.getX(iFindPointerIndex2);
                this.f4522f = x10;
                this.f4535z = x10;
                this.A = (int) motionEvent.getY(iFindPointerIndex2);
            }
        }
        return this.f4524h;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f4526j && View.MeasureSpec.getMode(i9) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int paddingRight = getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin;
            int paddingBottom = getPaddingBottom() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            int measuredWidth = getMeasuredWidth() - paddingRight;
            if (childAt.getMeasuredWidth() < measuredWidth) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), ViewGroup.getChildMeasureSpec(i10, paddingBottom, layoutParams.height));
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i9, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i9) {
            return;
        }
        if ((i9 < 0 || i9 > getScrollRange()) && this.K) {
            int scrollRange = i9 >= getScrollRange() ? getScrollRange() : 0;
            i9 = re.c.e(scrollRange, i9 - scrollRange, this.f4519a);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getWidth() <= getScrollableRange())) {
            i9 = Math.min(Math.max(i9, 0), getScrollRange());
        }
        if (getScrollX() >= 0 && i9 < 0 && this.K) {
            if (this.M) {
                performHapticFeedback(307);
            }
            k kVar = this.f4521e;
            if (kVar != null) {
                kVar.notifyHorizontalEdgeReached(i9, 0, this.f4532v);
            }
        }
        if (getScrollX() <= getScrollRange() && i9 > getScrollRange() && this.K) {
            if (this.M) {
                performHapticFeedback(307);
            }
            k kVar2 = this.f4521e;
            if (kVar2 != null) {
                kVar2.notifyHorizontalEdgeReached(i9, getScrollRange(), this.f4532v);
            }
        }
        if (this.N == null) {
            this.N = Boolean.valueOf(s4.a.t() != 0);
        }
        if (this.N.booleanValue()) {
            hg.c.S(this, i9);
            hg.c.T(this, i10);
        } else {
            super.scrollTo(i9, i10);
        }
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (i9 == 2) {
            i9 = 66;
        } else if (i9 == 1) {
            i9 = 17;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i9) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i9);
        if (viewFindNextFocus != null && d(viewFindNextFocus, 0)) {
            return viewFindNextFocus.requestFocus(i9, rect);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        int i13 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.f4531u = i13;
        this.f4532v = i13;
        this.f4519a = i13;
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !d(viewFindFocus, getRight() - getLeft())) {
            return;
        }
        Rect rect = this.c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        a(computeScrollDeltaToGetChildRectOnScreen(rect));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f4525i == null) {
            this.f4525i = VelocityTracker.obtain();
        }
        this.f4525i.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (getChildCount() == 0) {
                return false;
            }
            k kVar = this.d;
            if (kVar != null && !kVar.g() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            k kVar2 = this.d;
            if (kVar2 != null && !kVar2.g()) {
                this.d.a();
                this.d.abortAnimation();
                if (this.K) {
                    this.K = false;
                }
            }
            int x = (int) motionEvent.getX();
            this.f4522f = x;
            this.f4535z = x;
            this.A = (int) motionEvent.getY();
            this.x = motionEvent.getPointerId(0);
        } else if (action == 1) {
            boolean zC = c();
            boolean z10 = this.D && this.B;
            boolean z11 = this.E && this.C && zC;
            if (z10 || z11) {
                int x2 = (int) (motionEvent.getX() - this.f4535z);
                int iSqrt = (int) Math.sqrt(x2 * x2);
                if (System.currentTimeMillis() - this.f4534y < 100 && iSqrt < 10) {
                    Rect rect = new Rect();
                    for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = getChildAt(childCount);
                        if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                            childAt.getHitRect(rect);
                            boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                            motionEventObtain.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                            if (zContains) {
                                int[] iArr = {0, 1};
                                boolean zDispatchTouchEvent = true;
                                for (int i9 = 0; i9 < 2; i9++) {
                                    motionEventObtain.setAction(iArr[i9]);
                                    zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain);
                                }
                            }
                            motionEventObtain.recycle();
                        }
                    }
                }
            }
            if (this.f4524h) {
                if (this.f4525i == null) {
                    this.f4525i = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.f4525i;
                velocityTracker.computeCurrentVelocity(1000, this.f4530t);
                int xVelocity = (int) velocityTracker.getXVelocity(this.x);
                if (Math.abs(xVelocity) <= this.f4529s) {
                    k kVar3 = this.d;
                    if (kVar3 != null && kVar3.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    }
                } else if (getScrollX() < 0) {
                    if (xVelocity > -1500) {
                        k kVar4 = this.d;
                        if (kVar4 != null) {
                            kVar4.e(-xVelocity);
                        }
                        k kVar5 = this.d;
                        if (kVar5 != null && kVar5.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                            postInvalidateOnAnimation();
                        }
                    } else {
                        fling(-xVelocity);
                    }
                } else if (getScrollX() > getScrollRange()) {
                    if (xVelocity < 1500) {
                        k kVar6 = this.d;
                        if (kVar6 != null) {
                            kVar6.e(-xVelocity);
                        }
                        k kVar7 = this.d;
                        if (kVar7 != null && kVar7.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                            postInvalidateOnAnimation();
                        }
                    } else {
                        fling(-xVelocity);
                    }
                } else if (getScrollX() > 0 && getScrollX() < getScrollRange()) {
                    fling(-xVelocity);
                }
                if ((getScrollX() < 0 || getScrollX() > getScrollRange()) && this.M) {
                    performHapticFeedback(307);
                }
                this.x = -1;
                this.f4524h = false;
                VelocityTracker velocityTracker2 = this.f4525i;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f4525i = null;
                }
            } else {
                k kVar8 = this.d;
                if (kVar8 != null && kVar8.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 2) {
            k kVar9 = this.d;
            if (kVar9 != null && this.L) {
                kVar9.n();
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(this.x);
            if (iFindPointerIndex == -1) {
                Log.e("COUIHorScrollView", "Invalid pointerId=" + this.x + " in onTouchEvent");
            } else {
                int x4 = (int) motionEvent.getX(iFindPointerIndex);
                int iF = this.f4522f - x4;
                if (!this.f4524h && Math.abs(iF) > this.f4528r) {
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    this.f4524h = true;
                    iF = iF > 0 ? iF - this.f4528r : iF + this.f4528r;
                }
                if (this.f4524h) {
                    this.f4522f = x4;
                    int scrollRange = getScrollRange();
                    if (getScrollX() < 0) {
                        iF = re.c.f(iF, getScrollX(), this.f4531u);
                    } else if (getScrollX() > getScrollRange()) {
                        iF = re.c.f(iF, getScrollX() - getScrollRange(), this.f4531u);
                    }
                    overScrollBy(iF, 0, getScrollX(), 0, scrollRange, 0, this.f4531u, 0, true);
                }
            }
        } else if (action != 3) {
            if (action == 6) {
                e(motionEvent);
            }
        } else if (this.f4524h && getChildCount() > 0) {
            k kVar10 = this.d;
            if (kVar10 != null && kVar10.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
            this.x = -1;
            this.f4524h = false;
            VelocityTracker velocityTracker3 = this.f4525i;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f4525i = null;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        k kVar;
        super.onVisibilityChanged(view, i9);
        if (i9 == 0 || (kVar = this.f4521e) == null) {
            return;
        }
        kVar.abortAnimation();
        this.f4521e.f10691i = true;
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        onOverScrolled(i11 + i9, i12 + i10, false, false);
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i9) {
        boolean z10 = i9 == 66;
        int width = getWidth();
        Rect rect = this.c;
        if (z10) {
            rect.left = getScrollX() + width;
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (rect.left + width > childAt.getRight()) {
                    rect.left = childAt.getRight() - width;
                }
            }
        } else {
            rect.left = getScrollX() - width;
            if (rect.left < 0) {
                rect.left = 0;
            }
        }
        int i10 = rect.left;
        int i11 = width + i10;
        rect.right = i11;
        return f(i9, i10, i11);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint() && !this.f4523g) {
            Rect rect = this.c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, 0);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z11 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z11) {
            if (z10) {
                scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, 0);
            } else {
                g(iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        return z11;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f4525i) != null) {
            velocityTracker.recycle();
            this.f4525i = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f4523g = true;
        super.requestLayout();
    }

    public void setAvoidAccidentalTouch(boolean z10) {
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.H = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.G = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i9) {
        this.I = i9;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k kVar = this.f4521e;
        if (kVar == null || kVar.f10687e == z10) {
            return;
        }
        kVar.f10687e = z10;
        kVar.f10689g = 0L;
        kVar.f10688f = 0;
        kVar.f10690h = 1.0f;
    }

    public void setEnableVibrator(boolean z10) {
        this.M = z10;
    }

    public void setEventFilterTangent(float f3) {
        this.J = f3;
    }

    public void setFastFlingThreshold(float f3) {
        Math.max(f3, 0.0f);
    }

    @Override // android.widget.HorizontalScrollView
    public void setFillViewport(boolean z10) {
        if (z10 != this.f4526j) {
            this.f4526j = z10;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.L = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.E = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.D = z10;
    }

    @Override // android.widget.HorizontalScrollView
    public void setSmoothScrollingEnabled(boolean z10) {
        this.f4527p = z10;
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k kVar = this.f4521e;
        if (kVar != null) {
            kVar.getClass();
            k.f10683m = z10;
        }
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4519a = 0;
        this.c = new Rect();
        this.d = null;
        this.f4521e = null;
        this.f4523g = true;
        this.f4524h = false;
        this.f4527p = true;
        this.x = -1;
        this.D = true;
        this.E = true;
        this.G = false;
        this.H = false;
        this.I = 2500;
        this.J = 20.0f;
        this.K = false;
        this.L = true;
        this.M = true;
        this.N = null;
        k kVar = new k(context);
        this.f4521e = kVar;
        kVar.m(3.2f);
        k kVar2 = this.f4521e;
        kVar2.f10685a.f10672p = true;
        kVar2.f10686b.f10672p = true;
        this.d = kVar2;
        setEnableFlingSpeedIncrease(true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4528r = viewConfiguration.getScaledTouchSlop();
        this.f4529s = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4530t = viewConfiguration.getScaledMaximumFlingVelocity();
        int i10 = displayMetrics.widthPixels;
        this.f4531u = i10;
        this.f4532v = i10;
        this.f4519a = i10;
        this.f4533w = viewConfiguration.getScaledHorizontalScrollFactor();
        setOverScrollMode(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalScrollView, i9, 0);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIHorizontalScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
