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
import d5.k;
import java.util.ArrayList;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class COUIHorizontalScrollView extends HorizontalScrollView {
    public boolean A;
    public boolean B;
    public int C;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public Boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f3704c;
    public k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f3705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f3709i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3713n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3717r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3718s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3719t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3721v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3722w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3723x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3724y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f3725z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3726a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return okio.a.l(sb, this.f3726a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f3726a);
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
        return this.d.b();
    }

    public final void a(int i7) {
        if (i7 != 0) {
            if (this.f3710k) {
                h(i7);
            } else {
                scrollBy(i7, 0);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i7) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !e(viewFindNextFocus, maxScrollAmount)) {
            if (i7 == 17 && getScrollX() < maxScrollAmount) {
                maxScrollAmount = getScrollX();
            } else if (i7 == 66 && getChildCount() > 0) {
                int right = getChildAt(0).getRight() - (getWidth() + getScrollX());
                if (right < maxScrollAmount) {
                    maxScrollAmount = right;
                }
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i7 != 66) {
                maxScrollAmount = -maxScrollAmount;
            }
            a(maxScrollAmount);
        } else {
            Rect rect = this.f3704c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            a(computeScrollDeltaToGetChildRectOnScreen(rect));
            viewFindNextFocus.requestFocus(i7);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || e(viewFindFocus, 0)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public final View b(int i7, int i10, boolean z10) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = focusables.get(i11);
            int left = view2.getLeft();
            int right = view2.getRight();
            if (i7 < right && left < i10) {
                boolean z12 = i7 < left && right < i10;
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

    public final void c(Context context) {
        if (this.d == null) {
            k kVar = new k(context);
            this.f3705e = kVar;
            kVar.n(3.2f);
            k kVar2 = this.f3705e;
            kVar2.f5480a.f5466p = true;
            kVar2.f5481b.f5466p = true;
            this.d = kVar2;
            setEnableFlingSpeedIncrease(true);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3711l = viewConfiguration.getScaledTouchSlop();
        this.f3712m = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3713n = viewConfiguration.getScaledMaximumFlingVelocity();
        int i7 = displayMetrics.widthPixels;
        this.f3714o = i7;
        this.f3715p = i7;
        this.f3702a = i7;
        this.f3716q = viewConfiguration.getScaledHorizontalScrollFactor();
        setOverScrollMode(0);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void computeScroll() {
        COUIHorizontalScrollView cOUIHorizontalScrollView;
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
        int iC = this.d.c();
        int iJ = this.d.j();
        if (scrollX == iC && scrollY == iJ) {
            cOUIHorizontalScrollView = this;
        } else {
            int i7 = iJ - scrollY;
            cOUIHorizontalScrollView = this;
            cOUIHorizontalScrollView.overScrollBy(iC - scrollX, i7, scrollX, scrollY, getScrollRange(), 0, this.f3715p, 0, false);
            cOUIHorizontalScrollView.onScrollChanged(cOUIHorizontalScrollView.getScrollX(), cOUIHorizontalScrollView.getScrollY(), scrollX, scrollY);
        }
        if (cOUIHorizontalScrollView.awakenScrollBars()) {
            return;
        }
        cOUIHorizontalScrollView.postInvalidateOnAnimation();
    }

    public final boolean d() {
        return getScrollX() < 0 || getScrollX() > getScrollRange();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        if (this.A || (this.B && d())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.C >= Math.abs(velocityAlongScrollableDirection)) {
                k kVar2 = this.d;
                if (kVar2 != null) {
                    int i7 = (kVar2.b() > 0.0f ? 1 : (kVar2.b() == 0.0f ? 0 : -1));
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

    public final boolean e(View view, int i7) {
        Rect rect = this.f3704c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.right + i7 >= getScrollX()) {
            return rect.left - i7 <= getWidth() + getScrollX();
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        this.f3704c.setEmpty();
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getWidth() < getPaddingRight() + getPaddingLeft() + childAt.getWidth()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 21) {
                        return !keyEvent.isAltPressed() ? arrowScroll(17) : fullScroll(17);
                    }
                    if (keyCode == 22) {
                        return !keyEvent.isAltPressed() ? arrowScroll(66) : fullScroll(66);
                    }
                    if (keyCode == 62) {
                        pageScroll(keyEvent.isShiftPressed() ? 17 : 66);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 66);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(66)) {
                return true;
            }
        }
        return false;
    }

    public final void f(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.f3717r) {
            int i7 = action == 0 ? 1 : 0;
            int x5 = (int) motionEvent.getX(i7);
            this.f3706f = x5;
            this.f3719t = x5;
            this.f3720u = (int) motionEvent.getY(i7);
            this.f3717r = motionEvent.getPointerId(i7);
            VelocityTracker velocityTracker = this.f3709i;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i7) {
        this.f3725z = i7;
        if (getChildCount() > 0) {
            Math.max(0, (getChildAt(0).getRight() - getPaddingLeft()) - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            k kVar = this.d;
            if (kVar != null) {
                kVar.l(getScrollX(), getScrollY(), i7, 0);
            }
            if (!this.E) {
                this.E = true;
            }
            boolean z10 = i7 > 0;
            View viewFindFocus = findFocus();
            k kVar2 = this.d;
            int i10 = kVar2 != null ? (int) kVar2.f5480a.j : 0;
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
    public final boolean fullScroll(int i7) {
        boolean z10 = i7 == 66;
        int width = getWidth();
        Rect rect = this.f3704c;
        rect.left = 0;
        rect.right = width;
        if (z10 && getChildCount() > 0) {
            rect.right = getChildAt(0).getRight();
            rect.left = rect.right - width;
        }
        return g(i7, rect.left, rect.right);
    }

    public final boolean g(int i7, int i10, int i11) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i12 = width + scrollX;
        boolean z10 = false;
        boolean z11 = i7 == 17;
        View viewB = b(i10, i11, z11);
        if (viewB == null) {
            viewB = this;
        }
        if (i10 < scrollX || i11 > i12) {
            a(z11 ? i10 - scrollX : i11 - i12);
            z10 = true;
        }
        if (viewB != findFocus()) {
            viewB.requestFocus(i7);
        }
        return z10;
    }

    public int getScrollableRange() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void h(int i7) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3703b > 250) {
            int iMax = Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            int scrollX = getScrollX();
            int iMax2 = Math.max(0, Math.min(i7 + scrollX, iMax)) - scrollX;
            k kVar = this.d;
            if (kVar != null) {
                kVar.startScroll(scrollX, getScrollY(), iMax2, 0);
            }
            postInvalidateOnAnimation();
        } else {
            k kVar2 = this.d;
            if (kVar2 != null && !kVar2.h()) {
                this.d.b();
                this.d.abortAnimation();
                if (this.E) {
                    this.E = false;
                }
            }
            scrollBy(i7, 0);
        }
        this.f3703b = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isFillViewport() {
        return this.j;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isSmoothScrollingEnabled() {
        return this.f3710k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.E) {
            this.E = false;
        }
        k kVar = this.f3705e;
        if (kVar != null) {
            kVar.f5487i = true;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f3708h) {
            if (motionEvent.isFromSource(2)) {
                axisValue = (motionEvent.getMetaState() & 1) != 0 ? -motionEvent.getAxisValue(9) : motionEvent.getAxisValue(10);
            } else {
                axisValue = motionEvent.isFromSource(4194304) ? motionEvent.getAxisValue(26) : 0.0f;
            }
            int iRound = Math.round(axisValue * this.f3716q);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollX = getScrollX();
                int i7 = iRound + scrollX;
                if (i7 < 0) {
                    scrollRange = 0;
                } else if (i7 <= scrollRange) {
                    scrollRange = i7;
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
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        k kVar;
        int action = motionEvent.getAction();
        if (action == 2 && this.f3708h) {
            return true;
        }
        int i7 = action & 255;
        if (i7 == 0) {
            k kVar2 = this.d;
            float fB = kVar2 != null ? kVar2.b() : 0.0f;
            this.f3721v = Math.abs(fB) > 0.0f && Math.abs(fB) < 250.0f && ((Math.abs(this.f3725z) > 1500.0f ? 1 : (Math.abs(this.f3725z) == 1500.0f ? 0 : -1)) > 0);
            this.f3722w = d();
            this.f3718s = System.currentTimeMillis();
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int y6 = (int) motionEvent.getY();
            if (getChildCount() > 0) {
                int scrollX = getScrollX();
                View childAt = getChildAt(0);
                if (y6 < childAt.getTop() || y6 >= childAt.getBottom() || x5 < childAt.getLeft() - scrollX || x5 >= childAt.getRight() - scrollX) {
                    this.f3708h = false;
                    velocityTracker = this.f3709i;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f3709i = null;
                    }
                } else {
                    this.f3706f = x5;
                    this.f3719t = x5;
                    this.f3720u = y5;
                    this.f3717r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f3709i;
                    if (velocityTracker2 == null) {
                        this.f3709i = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f3709i.addMovement(motionEvent);
                    k kVar3 = this.d;
                    this.f3708h = (kVar3 == null || kVar3.h()) ? false : true;
                }
            } else {
                this.f3708h = false;
                velocityTracker = this.f3709i;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f3709i = null;
                }
            }
        } else if (i7 == 1) {
            this.f3708h = false;
            this.f3717r = -1;
            kVar = this.d;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
        } else if (i7 == 2) {
            int i10 = this.f3717r;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIHorScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int x7 = (int) motionEvent.getX(iFindPointerIndex);
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x7 - this.f3719t);
                    int iAbs2 = Math.abs(y10 - this.f3720u);
                    if (iAbs > this.f3711l && (getNestedScrollAxes() & 1) == 0) {
                        float f2 = iAbs;
                        float f10 = iAbs2;
                        if ((!this.A && (!this.B || !d())) || f10 == 0.0f || Math.abs(f2 / f10) > Math.tan(((double) this.D) * 0.017453292519943295d)) {
                            this.f3708h = true;
                            this.f3706f = x7;
                            if (this.f3709i == null) {
                                this.f3709i = VelocityTracker.obtain();
                            }
                            this.f3709i.addMovement(motionEvent);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
        } else if (i7 == 3) {
            this.f3708h = false;
            this.f3717r = -1;
            kVar = this.d;
            if (kVar != null) {
                postInvalidateOnAnimation();
            }
        } else if (i7 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int x10 = (int) motionEvent.getX(actionIndex);
            this.f3706f = x10;
            this.f3719t = x10;
            this.f3720u = (int) motionEvent.getY(actionIndex);
            this.f3717r = motionEvent.getPointerId(actionIndex);
        } else if (i7 == 6) {
            f(motionEvent);
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f3717r);
            if (iFindPointerIndex2 == -1) {
                Log.e("COUIHorScrollView", "Invalid pointerId=" + this.f3717r + " in onInterceptTouchEvent ACTION_POINTER_UP");
            } else {
                int x11 = (int) motionEvent.getX(iFindPointerIndex2);
                this.f3706f = x11;
                this.f3719t = x11;
                this.f3720u = (int) motionEvent.getY(iFindPointerIndex2);
            }
        }
        return this.f3708h;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.j && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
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
    public final void onOverScrolled(int i7, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i7) {
            return;
        }
        if ((i7 < 0 || i7 > getScrollRange()) && this.E) {
            int scrollRange = i7 >= getScrollRange() ? getScrollRange() : 0;
            i7 = z7.d.a(scrollRange, i7 - scrollRange, this.f3702a);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getWidth() <= getScrollableRange())) {
            i7 = Math.min(Math.max(i7, 0), getScrollRange());
        }
        if (getScrollX() >= 0 && i7 < 0 && this.E) {
            if (this.G) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            k kVar = this.f3705e;
            if (kVar != null) {
                kVar.notifyHorizontalEdgeReached(i7, 0, this.f3715p);
            }
        }
        if (getScrollX() <= getScrollRange() && i7 > getScrollRange() && this.E) {
            if (this.G) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            k kVar2 = this.f3705e;
            if (kVar2 != null) {
                kVar2.notifyHorizontalEdgeReached(i7, getScrollRange(), this.f3715p);
            }
        }
        if (this.H == null) {
            this.H = Boolean.valueOf(pa.d.l() != 0);
        }
        if (this.H.booleanValue()) {
            androidx.appcompat.app.b.l(this, i7);
            androidx.appcompat.app.b.m(this, i10);
        } else {
            super.scrollTo(i7, i10);
        }
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
        awakenScrollBars();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i7, Rect rect) {
        if (i7 == 2) {
            i7 = 66;
        } else if (i7 == 1) {
            i7 = 17;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i7) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i7);
        if (viewFindNextFocus != null && e(viewFindNextFocus, 0)) {
            return viewFindNextFocus.requestFocus(i7, rect);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        int i13 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.f3714o = i13;
        this.f3715p = i13;
        this.f3702a = i13;
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !e(viewFindFocus, getRight() - getLeft())) {
            return;
        }
        Rect rect = this.f3704c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        a(computeScrollDeltaToGetChildRectOnScreen(rect));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f3709i == null) {
            this.f3709i = VelocityTracker.obtain();
        }
        this.f3709i.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (getChildCount() == 0) {
                return false;
            }
            k kVar = this.d;
            if (kVar != null && !kVar.h() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            k kVar2 = this.d;
            if (kVar2 != null && !kVar2.h()) {
                this.d.b();
                this.d.abortAnimation();
                if (this.E) {
                    this.E = false;
                }
            }
            int x5 = (int) motionEvent.getX();
            this.f3706f = x5;
            this.f3719t = x5;
            this.f3720u = (int) motionEvent.getY();
            this.f3717r = motionEvent.getPointerId(0);
            return true;
        }
        if (action == 1) {
            boolean zD = d();
            boolean z10 = this.f3723x && this.f3721v;
            boolean z11 = this.f3724y && this.f3722w && zD;
            if (z10 || z11) {
                int x7 = (int) (motionEvent.getX() - this.f3719t);
                int iSqrt = (int) Math.sqrt(x7 * x7);
                if (System.currentTimeMillis() - this.f3718s < 100 && iSqrt < 10) {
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
                                for (int i7 = 0; i7 < 2; i7++) {
                                    motionEventObtain.setAction(iArr[i7]);
                                    zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain);
                                }
                            }
                            motionEventObtain.recycle();
                        }
                    }
                }
            }
            if (this.f3708h) {
                if (this.f3709i == null) {
                    this.f3709i = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.f3709i;
                velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.f3713n);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f3717r);
                if (Math.abs(xVelocity) <= this.f3712m) {
                    k kVar3 = this.d;
                    if (kVar3 != null && kVar3.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    }
                } else if (getScrollX() < 0) {
                    if (xVelocity > -1500) {
                        k kVar4 = this.d;
                        if (kVar4 != null) {
                            kVar4.f(-xVelocity);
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
                            kVar6.f(-xVelocity);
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
                if ((getScrollX() < 0 || getScrollX() > getScrollRange()) && this.G) {
                    performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
                }
                this.f3717r = -1;
                this.f3708h = false;
                VelocityTracker velocityTracker2 = this.f3709i;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f3709i = null;
                    return true;
                }
            } else {
                k kVar8 = this.d;
                if (kVar8 != null && kVar8.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 2) {
            k kVar9 = this.d;
            if (kVar9 != null && this.F) {
                kVar9.o();
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f3717r);
            if (iFindPointerIndex == -1) {
                Log.e("COUIHorScrollView", "Invalid pointerId=" + this.f3717r + " in onTouchEvent");
                return true;
            }
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int iB = this.f3706f - x10;
            if (!this.f3708h && Math.abs(iB) > this.f3711l) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                this.f3708h = true;
                iB = iB > 0 ? iB - this.f3711l : iB + this.f3711l;
            }
            if (this.f3708h) {
                this.f3706f = x10;
                int scrollRange = getScrollRange();
                if (getScrollX() < 0) {
                    iB = z7.d.b(iB, getScrollX(), this.f3714o);
                } else if (getScrollX() > getScrollRange()) {
                    iB = z7.d.b(iB, getScrollX() - getScrollRange(), this.f3714o);
                }
                overScrollBy(iB, 0, getScrollX(), 0, scrollRange, 0, this.f3714o, 0, true);
                return true;
            }
        } else if (action != 3) {
            if (action == 6) {
                f(motionEvent);
                return true;
            }
        } else if (this.f3708h && getChildCount() > 0) {
            k kVar10 = this.d;
            if (kVar10 != null && kVar10.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
            this.f3717r = -1;
            this.f3708h = false;
            VelocityTracker velocityTracker3 = this.f3709i;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f3709i = null;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        k kVar;
        super.onVisibilityChanged(view, i7);
        if (i7 == 0 || (kVar = this.f3705e) == null) {
            return;
        }
        kVar.abortAnimation();
        this.f3705e.f5487i = true;
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        onOverScrolled(i11 + i7, i12 + i10, false, false);
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i7) {
        boolean z10 = i7 == 66;
        int width = getWidth();
        Rect rect = this.f3704c;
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
        return g(i7, i10, i11);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint() && !this.f3707g) {
            Rect rect = this.f3704c;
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
                return z11;
            }
            h(iComputeScrollDeltaToGetChildRectOnScreen);
        }
        return z11;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f3709i) != null) {
            velocityTracker.recycle();
            this.f3709i = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3707g = true;
        super.requestLayout();
    }

    public void setAvoidAccidentalTouch(boolean z10) {
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.B = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.A = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i7) {
        this.C = i7;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k kVar = this.f3705e;
        if (kVar == null || kVar.f5483e == z10) {
            return;
        }
        kVar.f5483e = z10;
        kVar.f5485g = 0L;
        kVar.f5484f = 0;
        kVar.f5486h = 1.0f;
    }

    public void setEnableVibrator(boolean z10) {
        this.G = z10;
    }

    public void setEventFilterTangent(float f2) {
        this.D = f2;
    }

    public void setFastFlingThreshold(float f2) {
        Math.max(f2, 0.0f);
    }

    @Override // android.widget.HorizontalScrollView
    public void setFillViewport(boolean z10) {
        if (z10 != this.j) {
            this.j = z10;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.F = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.f3724y = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.f3723x = z10;
    }

    @Override // android.widget.HorizontalScrollView
    public void setSmoothScrollingEnabled(boolean z10) {
        this.f3710k = z10;
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k kVar = this.f3705e;
        if (kVar != null) {
            kVar.getClass();
            k.f5478m = z10;
        }
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3702a = 0;
        this.f3704c = new Rect();
        this.d = null;
        this.f3705e = null;
        this.f3707g = true;
        this.f3708h = false;
        this.f3710k = true;
        this.f3717r = -1;
        this.f3723x = true;
        this.f3724y = true;
        this.A = false;
        this.B = false;
        this.C = 2500;
        this.D = 20.0f;
        this.E = false;
        this.F = true;
        this.G = true;
        this.H = null;
        c(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalScrollView, i7, 0);
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIHorizontalScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        this.f3702a = 0;
        this.f3704c = new Rect();
        this.d = null;
        this.f3705e = null;
        this.f3707g = true;
        this.f3708h = false;
        this.f3710k = true;
        this.f3717r = -1;
        this.f3723x = true;
        this.f3724y = true;
        this.A = false;
        this.B = false;
        this.C = 2500;
        this.D = 20.0f;
        this.E = false;
        this.F = true;
        this.G = true;
        this.H = null;
        c(context);
    }
}
