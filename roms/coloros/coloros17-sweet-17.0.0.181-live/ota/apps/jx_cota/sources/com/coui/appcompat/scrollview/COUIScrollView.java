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
import d5.k;
import java.util.ArrayList;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class COUIScrollView extends ScrollView {
    public long A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public boolean I;
    public boolean J;
    public int K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Boolean R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f3753c;
    public k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f3754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f3757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3758i;
    public VelocityTracker j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3761m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3762n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3763o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3764p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3766r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3767s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3768t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f3769u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f3770v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3771w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3772x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3773y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public COUISavedState f3774z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3775a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("ScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return okio.a.l(sb, this.f3775a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f3775a);
        }
    }

    public COUIScrollView(Context context) {
        super(context);
        this.f3751a = 0;
        this.f3753c = new Rect();
        this.d = null;
        this.f3754e = null;
        this.f3756g = true;
        this.f3757h = null;
        this.f3758i = false;
        this.f3760l = true;
        this.f3768t = -1;
        this.f3769u = new int[2];
        this.f3770v = new int[2];
        this.f3772x = false;
        this.f3773y = false;
        this.F = true;
        this.G = true;
        new Paint();
        this.I = false;
        this.J = false;
        this.K = 2500;
        this.L = 20.0f;
        this.M = 1500.0f;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = null;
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
        return this.d.g();
    }

    public final void a(int i7) {
        if (i7 != 0) {
            if (this.f3760l) {
                i(i7);
            } else {
                scrollBy(0, i7);
            }
        }
    }

    @Override // android.widget.ScrollView
    public final boolean arrowScroll(int i7) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !f(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i7 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i7 == 130 && getChildCount() > 0) {
                int bottom = getChildAt(0).getBottom() - ((getHeight() + getScrollY()) - getPaddingBottom());
                if (bottom < maxScrollAmount) {
                    maxScrollAmount = bottom;
                }
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i7 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            a(maxScrollAmount);
        } else {
            Rect rect = this.f3753c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            a(computeScrollDeltaToGetChildRectOnScreen(rect));
            viewFindNextFocus.requestFocus(i7);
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

    public final void b(int i7) {
        boolean z10 = (getScrollY() > 0 || i7 > 0) && (getScrollY() < getScrollRange() || i7 < 0);
        float f2 = i7;
        if (dispatchNestedPreFling(0.0f, f2)) {
            return;
        }
        dispatchNestedFling(0.0f, f2, z10);
        if (z10) {
            fling(i7);
        }
    }

    public final void c(Context context) {
        if (this.d == null) {
            k kVar = new k(context);
            this.f3754e = kVar;
            kVar.n(2.15f);
            k kVar2 = this.f3754e;
            kVar2.f5480a.f5466p = true;
            kVar2.f5481b.f5466p = true;
            this.d = kVar2;
            setEnableFlingSpeedIncrease(true);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3761m = viewConfiguration.getScaledTouchSlop();
        this.f3762n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3763o = viewConfiguration.getScaledMaximumFlingVelocity();
        int i7 = displayMetrics.heightPixels;
        this.f3767s = i7;
        this.f3764p = i7;
        this.f3765q = i7;
        this.f3766r = viewConfiguration.getScaledVerticalScrollFactor();
        this.f3751a = displayMetrics.heightPixels;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void computeScroll() {
        COUIScrollView cOUIScrollView;
        k kVar = this.d;
        if (kVar == null || !kVar.computeScrollOffset()) {
            if (this.f3773y) {
                this.f3773y = false;
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int iC = this.d.c();
        int iJ = this.d.j();
        if (scrollX == iC && scrollY == iJ) {
            cOUIScrollView = this;
        } else {
            int i7 = iJ - scrollY;
            cOUIScrollView = this;
            cOUIScrollView.overScrollBy(iC - scrollX, i7, scrollX, scrollY, 0, getScrollRange(), 0, this.f3765q, false);
        }
        if (cOUIScrollView.awakenScrollBars()) {
            return;
        }
        cOUIScrollView.postInvalidateOnAnimation();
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
        if (this.I || (this.J && d())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.K >= Math.abs(velocityAlongScrollableDirection)) {
                k kVar2 = this.d;
                float f2 = 0.0f;
                if (kVar2 != null && kVar2.g() != 0.0f) {
                    f2 = this.H;
                }
                this.N = f2;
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
        this.f3753c.setEmpty();
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getHeight() < getPaddingBottom() + getPaddingTop() + childAt.getHeight()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return !keyEvent.isAltPressed() ? arrowScroll(33) : fullScroll(33);
                    }
                    if (keyCode == 20) {
                        return !keyEvent.isAltPressed() ? arrowScroll(130) : fullScroll(130);
                    }
                    if (keyCode == 62) {
                        pageScroll(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 111) {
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

    public final boolean f(View view, int i7, int i10) {
        Rect rect = this.f3753c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i7 >= getScrollY() && rect.top - i7 <= getScrollY() + i10;
    }

    @Override // android.widget.ScrollView
    public final void fling(int i7) {
        this.H = i7;
        if (getChildCount() > 0) {
            int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            int height2 = getChildAt(0).getHeight();
            k kVar = this.d;
            if (kVar != null) {
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                Math.max(0, height2 - height);
                kVar.l(scrollX, scrollY, 0, i7);
            }
            if (!this.f3773y) {
                this.f3773y = true;
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.ScrollView
    public final boolean fullScroll(int i7) {
        int childCount;
        boolean z10 = i7 == 130;
        int height = getHeight();
        Rect rect = this.f3753c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            rect.bottom = getPaddingBottom() + getChildAt(childCount - 1).getBottom();
            rect.top = rect.bottom - height;
        }
        return h(i7, rect.top, rect.bottom);
    }

    public final void g(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.f3768t) {
            int i7 = action == 0 ? 1 : 0;
            this.B = (int) motionEvent.getX(i7);
            int y5 = (int) motionEvent.getY(i7);
            this.f3755f = y5;
            this.C = y5;
            this.f3768t = motionEvent.getPointerId(i7);
            VelocityTracker velocityTracker = this.j;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public int getScrollableRange() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean h(int i7, int i10, int i11) {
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
            a(z11 ? i10 - scrollY : i11 - i12);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i7);
        }
        return z10;
    }

    public final void i(int i7) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3752b > 250) {
            int iMax = Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
            int scrollY = getScrollY();
            int iMax2 = Math.max(0, Math.min(i7 + scrollY, iMax)) - scrollY;
            k kVar = this.d;
            if (kVar != null) {
                kVar.startScroll(getScrollX(), scrollY, 0, iMax2);
            }
            postInvalidateOnAnimation();
        } else {
            k kVar2 = this.d;
            if (kVar2 != null && !kVar2.h()) {
                this.N = this.d.g() != 0.0f ? this.H : 0.0f;
                this.d.abortAnimation();
                if (this.f3773y) {
                    this.f3773y = false;
                }
            }
            scrollBy(0, i7);
        }
        this.f3752b = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.widget.ScrollView
    public final boolean isFillViewport() {
        return this.f3759k;
    }

    @Override // android.widget.ScrollView
    public final boolean isSmoothScrollingEnabled() {
        return this.f3760l;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f3772x) {
            this.f3772x = false;
        }
        if (this.f3773y) {
            this.f3773y = false;
        }
        k kVar = this.f3754e;
        if (kVar != null) {
            kVar.f5487i = true;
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
            int iRound = Math.round(axisValue * this.f3766r);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i7 = scrollY - iRound;
                if (i7 < 0) {
                    scrollRange = 0;
                } else if (i7 <= scrollRange) {
                    scrollRange = i7;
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
        if ((action == 2 && this.f3758i) || (super.onInterceptTouchEvent(motionEvent) && this.f3758i)) {
            return true;
        }
        int i7 = action & 255;
        boolean z10 = false;
        if (i7 == 0) {
            k kVar2 = this.d;
            float fG = kVar2 != null ? kVar2.g() : 0.0f;
            this.D = Math.abs(fG) > 0.0f && Math.abs(fG) < 250.0f && (!this.O || (Math.abs(this.H) > this.M ? 1 : (Math.abs(this.H) == this.M ? 0 : -1)) > 0 || (Math.abs(this.N) > this.M ? 1 : (Math.abs(this.N) == this.M ? 0 : -1)) > 0);
            this.E = d();
            this.A = System.currentTimeMillis();
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int x7 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y5 < childAt.getTop() - scrollY || y5 >= childAt.getBottom() - scrollY || x7 < childAt.getLeft() || x7 >= childAt.getRight()) {
                    this.f3758i = false;
                    velocityTracker = this.j;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.j = null;
                    }
                } else {
                    this.B = x5;
                    this.f3755f = y5;
                    this.C = y5;
                    this.f3768t = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.j;
                    if (velocityTracker3 == null) {
                        this.j = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.j.addMovement(motionEvent);
                    k kVar3 = this.d;
                    if (kVar3 != null) {
                        kVar3.computeScrollOffset();
                    }
                    k kVar4 = this.d;
                    if (kVar4 != null && !kVar4.h()) {
                        z10 = true;
                    }
                    this.f3758i = z10;
                    if (z10 && !this.f3772x) {
                        this.f3772x = true;
                    }
                    startNestedScroll(2);
                }
            } else {
                this.f3758i = false;
                velocityTracker = this.j;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.j = null;
                }
            }
        } else if (i7 == 1) {
            this.f3758i = false;
            this.f3768t = -1;
            velocityTracker2 = this.j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.j = null;
            }
            kVar = this.d;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll();
        } else if (i7 == 2) {
            int i10 = this.f3768t;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int x10 = (int) motionEvent.getX(iFindPointerIndex);
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int iAbs = Math.abs(x10 - this.B);
                    int iAbs2 = Math.abs(y6 - this.C);
                    if (iAbs2 > this.f3761m && (2 & getNestedScrollAxes()) == 0) {
                        float f2 = iAbs;
                        float f10 = iAbs2;
                        if ((!this.I && (!this.J || !d())) || f2 == 0.0f || Math.abs(f10 / f2) > Math.tan(((double) this.L) * 0.017453292519943295d)) {
                            this.f3758i = true;
                            this.f3755f = y6;
                            if (this.j == null) {
                                this.j = VelocityTracker.obtain();
                            }
                            this.j.addMovement(motionEvent);
                            this.f3771w = 0;
                            if (!this.f3772x) {
                                this.f3772x = true;
                            }
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
        } else if (i7 == 3) {
            this.f3758i = false;
            this.f3768t = -1;
            velocityTracker2 = this.j;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.j = null;
            }
            kVar = this.d;
            if (kVar != null) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll();
        } else if (i7 == 5) {
            this.B = (int) motionEvent.getX(0);
            this.C = (int) motionEvent.getY(0);
        } else if (i7 == 6) {
            g(motionEvent);
        }
        return this.f3758i;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        int i13 = 0;
        this.f3756g = false;
        View view = this.f3757h;
        if (view != null && e(view, this)) {
            scrollToDescendant(this.f3757h);
        }
        this.f3757h = null;
        if (!isLaidOut()) {
            COUISavedState cOUISavedState = this.f3774z;
            if (cOUISavedState != null) {
                androidx.appcompat.app.b.m(this, cOUISavedState.f3775a);
                this.f3774z = null;
            }
            int iMax = Math.max(0, (getChildCount() > 0 ? getChildAt(0).getMeasuredHeight() : 0) - (((i12 - i10) - getPaddingBottom()) - getPaddingTop()));
            if (getScrollY() > iMax) {
                androidx.appcompat.app.b.m(this, iMax);
            } else if (getScrollY() < 0) {
                androidx.appcompat.app.b.m(this, 0);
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
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.f3759k && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int paddingRight = getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin;
            int measuredHeight = getMeasuredHeight() - (((getPaddingBottom() + getPaddingTop()) + layoutParams.topMargin) + layoutParams.bottomMargin);
            if (childAt.getMeasuredHeight() < measuredHeight) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i7, paddingRight, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f10, boolean z10) {
        if (z10) {
            return false;
        }
        b((int) f10);
        return true;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onOverScrolled(int i7, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i7) {
            return;
        }
        if ((i10 < 0 || i10 > getScrollRange()) && this.f3773y) {
            int scrollRange = i10 >= getScrollRange() ? getScrollRange() : 0;
            i10 = z7.d.a(scrollRange, i10 - scrollRange, this.f3751a);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i10 = Math.min(Math.max(i10, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i10 < 0 && this.f3773y) {
            if (this.Q) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            k kVar = this.f3754e;
            if (kVar != null) {
                kVar.notifyVerticalEdgeReached(i10, 0, this.f3765q);
            }
        }
        if (getScrollY() <= getScrollRange() && i10 > getScrollRange() && this.f3773y) {
            if (this.Q) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            k kVar2 = this.f3754e;
            if (kVar2 != null) {
                kVar2.notifyVerticalEdgeReached(i10, getScrollRange(), this.f3765q);
            }
        }
        scrollTo(i7, i10);
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
        awakenScrollBars();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i7, Rect rect) {
        if (i7 == 2) {
            i7 = 130;
        } else if (i7 == 1) {
            i7 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i7) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i7);
        if (viewFindNextFocus != null && f(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i7, rect);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        COUISavedState cOUISavedState = (COUISavedState) parcelable;
        super.onRestoreInstanceState(cOUISavedState.getSuperState());
        this.f3774z = cOUISavedState;
        requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.f3775a = getScrollY();
        return cOUISavedState;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.f3751a = getContext().getResources().getDisplayMetrics().heightPixels;
        k kVar = this.d;
        if (kVar != null) {
            kVar.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !f(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f3753c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        a(computeScrollDeltaToGetChildRectOnScreen(rect));
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0192  */
    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i7;
        int iB;
        int scrollY;
        if (this.j == null) {
            this.j = VelocityTracker.obtain();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3771w = 0;
        }
        motionEventObtain.offsetLocation(0.0f, this.f3771w);
        int i10 = 2;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean zD = d();
                boolean z10 = this.F && this.D;
                boolean z11 = this.G && this.E && zD;
                if (z10 || z11) {
                    int y5 = (int) (motionEvent.getY() - this.C);
                    int iSqrt = (int) Math.sqrt(y5 * y5);
                    if (System.currentTimeMillis() - this.A < 100 && iSqrt < 10) {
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
                if (this.f3758i) {
                    if (this.j == null) {
                        this.j = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.j;
                    velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.f3763o);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.f3768t);
                    if (Math.abs(yVelocity) <= this.f3762n) {
                        k kVar = this.d;
                        if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                    } else if (getScrollY() < 0) {
                        if (yVelocity > -1500) {
                            k kVar2 = this.d;
                            if (kVar2 != null) {
                                kVar2.k(-yVelocity);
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
                            kVar4.k(-yVelocity);
                        }
                        k kVar5 = this.d;
                        if (kVar5 != null && kVar5.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                    }
                    if ((getScrollY() < 0 || getScrollY() > getScrollRange()) && this.Q) {
                        performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
                    }
                    this.f3768t = -1;
                    this.f3758i = false;
                    VelocityTracker velocityTracker2 = this.j;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.j = null;
                    }
                    if (this.f3772x) {
                        this.f3772x = false;
                    }
                } else {
                    k kVar6 = this.d;
                    if (kVar6 != null && kVar6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (actionMasked == 2) {
                k kVar7 = this.d;
                if (kVar7 != null && this.P) {
                    kVar7.o();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3768t);
                if (iFindPointerIndex == -1) {
                    Log.e("COUIScrollView", "Invalid pointerId=" + this.f3768t + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.f3755f - y6;
                    int[] iArr2 = this.f3770v;
                    int[] iArr3 = this.f3769u;
                    if (dispatchNestedPreScroll(0, i12, iArr2, iArr3)) {
                        i12 -= iArr2[1];
                        motionEventObtain.offsetLocation(0.0f, iArr3[1]);
                        this.f3771w += iArr3[1];
                    }
                    if (!this.f3758i && Math.abs(i12) > this.f3761m) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3758i = true;
                        i12 = i12 > 0 ? i12 - this.f3761m : i12 + this.f3761m;
                    }
                    int i13 = i12;
                    if (this.f3758i) {
                        this.f3755f = y6 - iArr3[1];
                        int scrollY2 = getScrollY();
                        int scrollRange = getScrollRange();
                        getOverScrollMode();
                        if (getScrollY() < 0) {
                            iB = z7.d.b(i13, getScrollY(), this.f3764p);
                        } else {
                            if (getScrollY() > getScrollRange()) {
                                iB = z7.d.b(i13, getScrollY() - getScrollRange(), this.f3764p);
                            } else {
                                i7 = i13;
                            }
                            overScrollBy(0, i7, 0, getScrollY(), 0, scrollRange, 0, this.f3764p, true);
                            scrollY = getScrollY() - scrollY2;
                            if (dispatchNestedScroll(0, scrollY, 0, i13 - scrollY, this.f3769u)) {
                                int i14 = this.f3755f;
                                int i15 = iArr3[1];
                                this.f3755f = i14 - i15;
                                motionEventObtain.offsetLocation(0.0f, i15);
                                this.f3771w += iArr3[1];
                            }
                        }
                        i7 = iB;
                        overScrollBy(0, i7, 0, getScrollY(), 0, scrollRange, 0, this.f3764p, true);
                        scrollY = getScrollY() - scrollY2;
                        if (dispatchNestedScroll(0, scrollY, 0, i13 - scrollY, this.f3769u)) {
                            int i16 = this.f3755f;
                            int i17 = iArr3[1];
                            this.f3755f = i16 - i17;
                            motionEventObtain.offsetLocation(0.0f, i17);
                            this.f3771w += iArr3[1];
                        }
                    }
                }
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.B = (int) motionEvent.getX(actionIndex);
                    int y10 = (int) motionEvent.getY(actionIndex);
                    this.f3755f = y10;
                    this.C = y10;
                    this.f3768t = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    g(motionEvent);
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f3768t);
                    if (iFindPointerIndex2 == -1) {
                        Log.e("COUIScrollView", "Invalid pointerId=" + this.f3768t + " in onTouchEvent ACTION_POINTER_UP");
                    } else {
                        this.f3755f = (int) motionEvent.getY(iFindPointerIndex2);
                    }
                }
            } else if (this.f3758i && getChildCount() > 0) {
                k kVar8 = this.d;
                if (kVar8 != null && kVar8.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f3768t = -1;
                this.f3758i = false;
                VelocityTracker velocityTracker3 = this.j;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.j = null;
                }
                if (this.f3772x) {
                    this.f3772x = false;
                }
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            k kVar9 = this.d;
            if (kVar9 != null && !kVar9.h() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            k kVar10 = this.d;
            if (kVar10 != null && !kVar10.h()) {
                this.N = this.d.g() != 0.0f ? this.H : 0.0f;
                this.d.abortAnimation();
                if (this.f3773y) {
                    this.f3773y = false;
                }
            }
            this.B = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.f3755f = y11;
            this.C = y11;
            this.f3768t = motionEvent.getPointerId(0);
            startNestedScroll(2);
        }
        VelocityTracker velocityTracker4 = this.j;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        k kVar = this.f3754e;
        if (kVar == null || i7 == 0) {
            return;
        }
        kVar.abortAnimation();
        this.f3754e.f5487i = true;
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        onOverScrolled(i11 + i7, i12 + i10, false, false);
        return false;
    }

    @Override // android.widget.ScrollView
    public final boolean pageScroll(int i7) {
        boolean z10 = i7 == 130;
        int height = getHeight();
        Rect rect = this.f3753c;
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
        return h(i7, i10, i11);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint()) {
            if (this.f3756g) {
                this.f3757h = view2;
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
                return z11;
            }
            i(iComputeScrollDeltaToGetChildRectOnScreen);
        }
        return z11;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.j) != null) {
            velocityTracker.recycle();
            this.j = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.widget.ScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3756g = true;
        super.requestLayout();
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void scrollTo(int i7, int i10) {
        if (getChildCount() > 0) {
            if (getScrollX() == i7 && getScrollY() == i10) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (this.R == null) {
                this.R = Boolean.valueOf(pa.d.l() != 0);
            }
            if (this.R.booleanValue()) {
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

    @Override // android.widget.ScrollView
    public final void scrollToDescendant(View view) {
        if (this.f3756g) {
            this.f3757h = view;
            return;
        }
        Rect rect = this.f3753c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    public void setAvoidAccidentalTouch(boolean z10) {
        this.O = z10;
    }

    public void setCustomOverScrollDistFactor(float f2) {
        int i7 = (int) (this.f3767s * f2);
        this.f3764p = i7;
        this.f3765q = i7;
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.J = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.I = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i7) {
        this.K = i7;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k kVar = this.f3754e;
        if (kVar == null || kVar.f5483e == z10) {
            return;
        }
        kVar.f5483e = z10;
        kVar.f5485g = 0L;
        kVar.f5484f = 0;
        kVar.f5486h = 1.0f;
    }

    public void setEnableVibrator(boolean z10) {
        this.Q = z10;
    }

    public void setEventFilterTangent(float f2) {
        this.L = f2;
    }

    public void setFastFlingThreshold(float f2) {
        this.M = Math.max(f2, 0.0f);
    }

    @Override // android.widget.ScrollView
    public void setFillViewport(boolean z10) {
        if (z10 != this.f3759k) {
            this.f3759k = z10;
            requestLayout();
        }
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.P = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.G = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.F = z10;
    }

    @Override // android.widget.ScrollView
    public void setSmoothScrollingEnabled(boolean z10) {
        this.f3760l = z10;
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k kVar = this.f3754e;
        if (kVar != null) {
            kVar.getClass();
            k.f5478m = z10;
        }
    }

    public COUIScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f3751a = 0;
        this.f3753c = new Rect();
        this.d = null;
        this.f3754e = null;
        this.f3756g = true;
        this.f3757h = null;
        this.f3758i = false;
        this.f3760l = true;
        this.f3768t = -1;
        this.f3769u = new int[2];
        this.f3770v = new int[2];
        this.f3772x = false;
        this.f3773y = false;
        this.F = true;
        this.G = true;
        new Paint();
        this.I = false;
        this.J = false;
        this.K = 2500;
        this.L = 20.0f;
        this.M = 1500.0f;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = null;
        c(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIScrollView, i7, 0);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIScrollView_couiScrollViewEnableVibrator, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
