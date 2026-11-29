package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.e0;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.f;
import androidx.preference.a0;
import db.d;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p0.e;
import p0.g;
import p0.h;
import p0.i;
import r.c;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] P = {R.attr.layout_gravity};
    public static final f Q = new f(2);
    public float A;
    public int B;
    public VelocityTracker C;
    public int D;
    public EdgeEffect E;
    public EdgeEffect F;
    public boolean G;
    public boolean H;
    public int I;
    public ArrayList J;
    public i K;
    public i L;
    public ArrayList M;
    public final d N;
    public int O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0.f f2353b;
    public final Rect c;
    public Parcelable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Scroller f2354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f2356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2359j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2360p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2361r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2362s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2363t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2364u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2365v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2366w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f2367y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f2368z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Parcelable f2370b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f2369a = parcel.readInt();
            this.f2370b = parcel.readParcelable(classLoader);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return dc.a.h(sb2, this.f2369a, "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f2369a);
            parcel.writeParcelable(this.f2370b, i9);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f2352a = new ArrayList();
        this.f2353b = new p0.f();
        this.c = new Rect();
        this.f2357h = -3.4028235E38f;
        this.f2358i = Float.MAX_VALUE;
        this.f2362s = 1;
        this.B = -1;
        this.G = true;
        this.N = new d(this, 23);
        this.O = 0;
        g();
    }

    public static boolean b(int i9, int i10, int i11, View view, boolean z10) {
        int i12;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i13 = i10 + scrollX;
                if (i13 >= childAt.getLeft() && i13 < childAt.getRight() && (i12 = i11 + scrollY) >= childAt.getTop() && i12 < childAt.getBottom() && b(i9, i13 - childAt.getLeft(), i12 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i9);
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f2361r != z10) {
            this.f2361r = z10;
        }
    }

    public final boolean a(int i9) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i9);
        boolean zRequestFocus = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.c;
            if (i9 == 17) {
                int i10 = d(viewFindNextFocus, rect).left;
                int i11 = d(viewFindFocus, rect).left;
                if (viewFindFocus == null || i10 < i11) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            } else if (i9 == 66) {
                int i12 = d(viewFindNextFocus, rect).left;
                int i13 = d(viewFindFocus, rect).left;
                if (viewFindFocus == null || i12 > i13) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            }
        } else if (i9 != 17) {
        }
        if (zRequestFocus) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i9));
        }
        return zRequestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i9, int i10) {
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                if (getChildAt(i11).getVisibility() == 0) {
                    e();
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i10 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if (getChildAt(i9).getVisibility() == 0) {
                e();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        g gVar = (g) layoutParams;
        boolean z10 = gVar.f12498a | (view.getClass().getAnnotation(e.class) != null);
        gVar.f12498a = z10;
        if (!this.f2360p) {
            super.addView(view, i9, layoutParams);
        } else {
            if (z10) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            addViewInLayout(view, i9, layoutParams);
        }
    }

    public final void c(boolean z10) throws Throwable {
        int i9 = 0;
        boolean z11 = this.O == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f2354e.isFinished()) {
                this.f2354e.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f2354e.getCurrX();
                int currY = this.f2354e.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        i(currX);
                    }
                }
            }
        }
        while (true) {
            ArrayList arrayList = this.f2352a;
            if (i9 >= arrayList.size()) {
                break;
            }
            ((p0.f) arrayList.get(i9)).getClass();
            i9++;
        }
        if (z11) {
            d dVar = this.N;
            if (!z10) {
                dVar.run();
            } else {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.m(this, dVar);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i9) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() throws Throwable {
        if (this.f2354e.isFinished() || !this.f2354e.computeScrollOffset()) {
            c(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f2354e.getCurrX();
        int currY = this.f2354e.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!i(currX)) {
                this.f2354e.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = t0.f1408a;
        e0.k(this);
    }

    public final Rect d(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zA;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getAction() != 0) {
            zA = false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode != 61) {
                        zA = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zA = a(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zA = a(1);
                    } else {
                        zA = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zA = false;
                } else {
                    zA = a(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                zA = false;
            } else {
                zA = a(17);
            }
        }
        return zA;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            if (getChildAt(i9).getVisibility() == 0) {
                e();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        boolean zDraw = false;
        if (getOverScrollMode() != 0) {
            this.E.finish();
            this.F.finish();
        } else {
            if (!this.E.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f2357h * width);
                this.E.setSize(height, width);
                zDraw = this.E.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.F.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f2358i + 1.0f)) * width2);
                this.F.setSize(height2, width2);
                zDraw |= this.F.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2356g;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e() {
        ArrayList arrayList = this.f2352a;
        if (arrayList.size() <= 0) {
            return;
        }
        ((p0.f) arrayList.get(0)).getClass();
        throw null;
    }

    public final p0.f f() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2352a;
            if (i9 >= arrayList.size()) {
                return null;
            }
            p0.f fVar = (p0.f) arrayList.get(i9);
            if (fVar.f12496a == 0) {
                return fVar;
            }
            i9++;
        }
    }

    public final void g() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f2354e = new Scroller(context, Q);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.x = viewConfiguration.getScaledPagingTouchSlop();
        viewConfiguration.getScaledMaximumFlingVelocity();
        this.E = new EdgeEffect(context);
        this.F = new EdgeEffect(context);
        this.D = (int) (2.0f * f3);
        this.f2365v = (int) (f3 * 16.0f);
        t0.j(this, new a0(this, 4));
        if (e0.c(this) == 0) {
            e0.s(this, 1);
        }
        k0.u(this, new a8.d(this));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public p0.a getAdapter() {
        return null;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i9, int i10) {
        throw null;
    }

    public int getCurrentItem() {
        return 0;
    }

    public int getOffscreenPageLimit() {
        return this.f2362s;
    }

    public int getPageMargin() {
        return this.f2355f;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public final void h(int i9, int i10, float f3) {
        int iMax;
        int width;
        int left;
        if (this.I > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f12498a) {
                    int i12 = gVar.f12499b & 7;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i13 = iMax;
                    width = paddingLeft;
                    paddingLeft = i13;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        i iVar = this.K;
        if (iVar != null) {
            iVar.b(f3, i9);
        }
        ArrayList arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                i iVar2 = (i) this.J.get(i14);
                if (iVar2 != null) {
                    iVar2.b(f3, i9);
                }
            }
        }
        i iVar3 = this.L;
        if (iVar3 != null) {
            iVar3.b(f3, i9);
        }
        this.H = true;
    }

    public final boolean i(int i9) {
        int i10;
        ArrayList arrayList = this.f2352a;
        if (arrayList.size() == 0) {
            if (this.G) {
                return false;
            }
            this.H = false;
            h(0, 0, 0.0f);
            if (this.H) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f3 = clientWidth > 0 ? this.f2355f / clientWidth : 0.0f;
        int i11 = -1;
        boolean z10 = true;
        float f10 = 0.0f;
        int i12 = 0;
        p0.f fVar = null;
        while (i12 < arrayList.size()) {
            p0.f fVar2 = (p0.f) arrayList.get(i12);
            if (!z10 && fVar2.f12496a != (i10 = i11 + 1)) {
                p0.f fVar3 = this.f2353b;
                fVar3.f12497b = f10 + 0.0f + f3;
                fVar3.f12496a = i10;
                throw null;
            }
            f10 = fVar2.f12497b;
            float f11 = f10 + 0.0f + f3;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f11 || i12 == arrayList.size() - 1) {
                fVar = fVar2;
                break;
            }
            i11 = fVar2.f12496a;
            i12++;
            z10 = false;
            fVar = fVar2;
        }
        int clientWidth2 = getClientWidth();
        int i13 = this.f2355f;
        int i14 = clientWidth2 + i13;
        float f12 = clientWidth2;
        int i15 = fVar.f12496a;
        float f13 = ((i9 / f12) - fVar.f12497b) / (0.0f + (i13 / f12));
        this.H = false;
        h(i15, (int) (i14 * f13), f13);
        if (this.H) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final void j(int i9, int i10, int i11, int i12) throws Throwable {
        if (i10 > 0 && !this.f2352a.isEmpty()) {
            if (!this.f2354e.isFinished()) {
                this.f2354e.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)) * (((i9 - getPaddingLeft()) - getPaddingRight()) + i11)), getScrollY());
                return;
            }
        }
        p0.f fVarF = f();
        int iMin = (int) ((fVarF != null ? Math.min(fVarF.f12497b, this.f2358i) : 0.0f) * ((i9 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            c(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.N);
        Scroller scroller = this.f2354e;
        if (scroller != null && !scroller.isFinished()) {
            this.f2354e.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f2355f <= 0 || this.f2356g == null) {
            return;
        }
        this.f2352a.size();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Throwable {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.B = -1;
            this.f2363t = false;
            this.f2364u = false;
            VelocityTracker velocityTracker = this.C;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.C = null;
            }
            this.E.onRelease();
            this.F.onRelease();
            if (!this.E.isFinished()) {
                this.F.isFinished();
            }
            return false;
        }
        if (action != 0) {
            if (this.f2363t) {
                return true;
            }
            if (this.f2364u) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f2368z = x;
            this.f2367y = x;
            this.A = motionEvent.getY();
            this.B = motionEvent.getPointerId(0);
            this.f2364u = false;
            this.f2354e.computeScrollOffset();
            if (this.O != 2 || Math.abs(this.f2354e.getFinalX() - this.f2354e.getCurrX()) <= this.D) {
                c(false);
                this.f2363t = false;
            } else {
                this.f2354e.abortAnimation();
                this.f2363t = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i9 = this.B;
            if (i9 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i9);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f3 = x2 - this.f2367y;
                float fAbs = Math.abs(f3);
                float y6 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y6 - this.A);
                if (f3 != 0.0f) {
                    float f10 = this.f2367y;
                    if ((f10 >= this.f2366w || f3 <= 0.0f) && ((f10 <= getWidth() - this.f2366w || f3 >= 0.0f) && b((int) f3, (int) x2, (int) y6, this, false))) {
                        this.f2367y = x2;
                        this.f2364u = true;
                        return false;
                    }
                }
                float f11 = this.x;
                if (fAbs > f11 && fAbs * 0.5f > fAbs2) {
                    this.f2363t = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f12 = this.f2368z;
                    float f13 = this.x;
                    this.f2367y = f3 > 0.0f ? f12 + f13 : f12 - f13;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f11) {
                    this.f2364u = true;
                }
                if (this.f2363t) {
                    this.f2367y = x2;
                    getScrollX();
                    getClientWidth();
                    ArrayList arrayList = this.f2352a;
                    p0.f fVar = (p0.f) arrayList.get(0);
                    p0.f fVar2 = (p0.f) arrayList.get(arrayList.size() - 1);
                    int i10 = fVar.f12496a;
                    int i11 = fVar2.f12496a;
                    throw null;
                }
            }
        } else if (action == 6) {
            int actionIndex = motionEvent.getActionIndex();
            if (motionEvent.getPointerId(actionIndex) == this.B) {
                int i12 = actionIndex == 0 ? 1 : 0;
                this.f2367y = motionEvent.getX(i12);
                this.B = motionEvent.getPointerId(i12);
                VelocityTracker velocityTracker2 = this.C;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
        }
        if (this.C == null) {
            this.C = VelocityTracker.obtain();
        }
        this.C.addMovement(motionEvent);
        return this.f2363t;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) throws Throwable {
        boolean z11;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i13 = i11 - i9;
        int i14 = i12 - i10;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f12498a) {
                    int i17 = gVar.f12499b;
                    int i18 = i17 & 7;
                    int i19 = i17 & 112;
                    if (i18 != 1) {
                        if (i18 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i18 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i13 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i19 != 16) {
                            if (i19 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i19 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i14 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i20 = paddingLeft + scrollX;
                            childAt.layout(i20, paddingTop, childAt.getMeasuredWidth() + i20, childAt.getMeasuredHeight() + paddingTop);
                            i15++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i14 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i21 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i21;
                        int i22 = paddingLeft + scrollX;
                        childAt.layout(i22, paddingTop, childAt.getMeasuredWidth() + i22, childAt.getMeasuredHeight() + paddingTop);
                        i15++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i13 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i23 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i23;
                    if (i19 != 16) {
                        if (i19 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i19 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i14 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i24 = paddingLeft + scrollX;
                        childAt.layout(i24, paddingTop, childAt.getMeasuredWidth() + i24, childAt.getMeasuredHeight() + paddingTop);
                        i15++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i14 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i25 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i25;
                    int i26 = paddingLeft + scrollX;
                    childAt.layout(i26, paddingTop, childAt.getMeasuredWidth() + i26, childAt.getMeasuredHeight() + paddingTop);
                    i15++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt2 = getChildAt(i27);
            if (childAt2.getVisibility() != 8 && !((g) childAt2.getLayoutParams()).f12498a) {
                e();
            }
        }
        this.I = i15;
        if (this.G) {
            p0.f fVarF = f();
            int iMax3 = fVarF != null ? (int) (Math.max(this.f2357h, Math.min(fVarF.f12497b, this.f2358i)) * getClientWidth()) : 0;
            z11 = false;
            c(false);
            scrollTo(iMax3, 0);
            i(iMax3);
        } else {
            z11 = false;
        }
        this.G = z11;
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        g gVar;
        g gVar2;
        int i11;
        setMeasuredDimension(View.getDefaultSize(0, i9), View.getDefaultSize(0, i10));
        int measuredWidth = getMeasuredWidth();
        this.f2366w = Math.min(measuredWidth / 10, this.f2365v);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            int i13 = 1073741824;
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f12498a) {
                int i14 = gVar2.f12499b;
                int i15 = i14 & 7;
                int i16 = i14 & 112;
                boolean z10 = true;
                boolean z11 = i16 == 48 || i16 == 80;
                if (i15 != 3 && i15 != 5) {
                    z10 = false;
                }
                int i17 = Integer.MIN_VALUE;
                if (z11) {
                    i11 = Integer.MIN_VALUE;
                    i17 = 1073741824;
                } else {
                    i11 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i18 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i18 != -2) {
                    if (i18 == -1) {
                        i18 = paddingLeft;
                    }
                    i17 = 1073741824;
                } else {
                    i18 = paddingLeft;
                }
                int i19 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i19 == -2) {
                    i19 = measuredHeight;
                    i13 = i11;
                } else if (i19 == -1) {
                    i19 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i18, i17), View.MeasureSpec.makeMeasureSpec(i19, i13));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i12++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f2359j = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f2360p = false;
        int childCount2 = getChildCount();
        for (int i20 = 0; i20 < childCount2; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f12498a)) {
                gVar.getClass();
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * 0.0f), 1073741824), this.f2359j);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        int i10;
        int i11;
        int i12;
        int childCount = getChildCount();
        if ((i9 & 2) != 0) {
            i11 = 1;
            i12 = childCount;
            i10 = 0;
        } else {
            i10 = childCount - 1;
            i11 = -1;
            i12 = -1;
        }
        while (i10 != i12) {
            if (getChildAt(i10).getVisibility() == 0) {
                e();
            }
            i10 += i11;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.d = savedState.f2370b;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2369a = 0;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) throws Throwable {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 != i11) {
            int i13 = this.f2355f;
            j(i9, i11, i13, i13);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            motionEvent.getEdgeFlags();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f2360p) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(p0.a aVar) {
        ArrayList arrayList = this.M;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.M.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((h) this.M.get(i9)).c(this);
        }
    }

    public void setCurrentItem(int i9) {
        setScrollingCacheEnabled(false);
    }

    public void setOffscreenPageLimit(int i9) {
        if (i9 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i9 + " too small; defaulting to 1");
            i9 = 1;
        }
        if (i9 != this.f2362s) {
            this.f2362s = i9;
        }
    }

    @Deprecated
    public void setOnPageChangeListener(i iVar) {
        this.K = iVar;
    }

    public void setPageMargin(int i9) throws Throwable {
        int i10 = this.f2355f;
        this.f2355f = i9;
        int width = getWidth();
        j(width, width, i9, i10);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f2356g = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i9) {
        if (this.O == i9) {
            return;
        }
        this.O = i9;
        i iVar = this.K;
        if (iVar != null) {
            iVar.a(i9);
        }
        ArrayList arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar2 = (i) this.J.get(i10);
                if (iVar2 != null) {
                    iVar2.a(i9);
                }
            }
        }
        i iVar3 = this.L;
        if (iVar3 != null) {
            iVar3.a(i9);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2356g;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P);
        gVar.f12499b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    public void setPageMarginDrawable(int i9) {
        setPageMarginDrawable(c.b(getContext(), i9));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2352a = new ArrayList();
        this.f2353b = new p0.f();
        this.c = new Rect();
        this.f2357h = -3.4028235E38f;
        this.f2358i = Float.MAX_VALUE;
        this.f2362s = 1;
        this.B = -1;
        this.G = true;
        this.N = new d(this, 23);
        this.O = 0;
        g();
    }
}
