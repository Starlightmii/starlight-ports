package androidx.viewpager.widget;

import a8.m;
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
import androidx.customview.view.AbsSavedState;
import d5.d;
import e1.e;
import e1.f;
import e1.g;
import e1.h;
import e1.i;
import i0.f0;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] J = {R.attr.layout_gravity};
    public static final d K = new d(1);
    public boolean A;
    public boolean B;
    public int C;
    public ArrayList D;
    public i E;
    public i F;
    public ArrayList G;
    public final m H;
    public int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f2241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2242c;
    public Parcelable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Scroller f2243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f2245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2247i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2250m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2254q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2255r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f2256s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f2257t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2258u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2259v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public VelocityTracker f2260w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2261x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public EdgeEffect f2262y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public EdgeEffect f2263z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Parcelable f2265b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f2264a = parcel.readInt();
            this.f2265b = parcel.readParcelable(classLoader);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            return okio.a.l(sb, this.f2264a, "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f2264a);
            parcel.writeParcelable(this.f2265b, i7);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f2240a = new ArrayList();
        this.f2241b = new f();
        this.f2242c = new Rect();
        this.d = null;
        this.f2246h = -3.4028235E38f;
        this.f2247i = Float.MAX_VALUE;
        this.f2250m = 1;
        this.f2259v = -1;
        this.A = true;
        this.H = new m(7, this);
        this.I = 0;
        h();
    }

    public static boolean c(int i7, int i10, int i11, View view, boolean z10) {
        int i12;
        if (!(view instanceof ViewGroup)) {
            return z10 ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i13 = i10 + scrollX;
            if (i13 < childAt.getLeft() || i13 >= childAt.getRight() || (i12 = i11 + scrollY) < childAt.getTop() || i12 >= childAt.getBottom() || !c(i7, i13 - childAt.getLeft(), i12 - childAt.getTop(), childAt, true)) {
            }
        }
        if (z10 || !view.canScrollHorizontally(-i7)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f2249l != z10) {
            this.f2249l = z10;
        }
    }

    public final void a(h hVar) {
        if (this.G == null) {
            this.G = new ArrayList();
        }
        this.G.add(hVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i7, int i10) {
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                if (getChildAt(i11).getVisibility() == 0) {
                    f();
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
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7).getVisibility() == 0) {
                f();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        g gVar = (g) layoutParams;
        boolean z10 = gVar.f5544a | (view.getClass().getAnnotation(e.class) != null);
        gVar.f5544a = z10;
        if (!this.f2248k) {
            super.addView(view, i7, layoutParams);
        } else {
            if (z10) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            addViewInLayout(view, i7, layoutParams);
        }
    }

    public final boolean b(int i7) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        boolean zRequestFocus = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f2242c;
            if (i7 == 17) {
                int i10 = e(viewFindNextFocus, rect).left;
                int i11 = e(viewFindFocus, rect).left;
                if (viewFindFocus == null || i10 < i11) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            } else if (i7 == 66) {
                int i12 = e(viewFindNextFocus, rect).left;
                int i13 = e(viewFindFocus, rect).left;
                if (viewFindFocus == null || i12 > i13) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            }
        } else if (i7 != 17) {
        }
        if (zRequestFocus) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i7));
        }
        return zRequestFocus;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f2243e.isFinished() || !this.f2243e.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f2243e.getCurrX();
        int currY = this.f2243e.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!j(currX)) {
                this.f2243e.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = o0.f6329a;
        postInvalidateOnAnimation();
    }

    public final void d(boolean z10) {
        int i7 = 0;
        boolean z11 = this.I == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f2243e.isFinished()) {
                this.f2243e.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f2243e.getCurrX();
                int currY = this.f2243e.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        j(currX);
                    }
                }
            }
        }
        while (true) {
            ArrayList arrayList = this.f2240a;
            if (i7 >= arrayList.size()) {
                break;
            }
            ((f) arrayList.get(i7)).getClass();
            i7++;
        }
        if (z11) {
            m mVar = this.H;
            if (!z10) {
                mVar.run();
            } else {
                WeakHashMap weakHashMap = o0.f6329a;
                postOnAnimation(mVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zB;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zB = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode != 61) {
                            zB = false;
                        } else if (keyEvent.hasNoModifiers()) {
                            zB = b(2);
                        } else if (keyEvent.hasModifiers(1)) {
                            zB = b(1);
                        } else {
                            zB = false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zB = false;
                    } else {
                        zB = b(66);
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zB = false;
                } else {
                    zB = b(17);
                }
            }
            if (!zB) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (getChildAt(i7).getVisibility() == 0) {
                f();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        boolean zDraw = false;
        if (getOverScrollMode() != 0) {
            this.f2262y.finish();
            this.f2263z.finish();
        } else {
            if (!this.f2262y.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f2246h * width);
                this.f2262y.setSize(height, width);
                zDraw = this.f2262y.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f2263z.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f2247i + 1.0f)) * width2);
                this.f2263z.setSize(height2, width2);
                zDraw |= this.f2263z.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            WeakHashMap weakHashMap = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2245g;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final Rect e(View view, Rect rect) {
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

    public final void f() {
        ArrayList arrayList = this.f2240a;
        if (arrayList.size() <= 0) {
            return;
        }
        ((f) arrayList.get(0)).getClass();
        throw null;
    }

    public final f g() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f2240a;
            if (i7 >= arrayList.size()) {
                return null;
            }
            f fVar = (f) arrayList.get(i7);
            if (fVar.f5542a == 0) {
                return fVar;
            }
            i7++;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public e1.a getAdapter() {
        return null;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i7, int i10) {
        throw null;
    }

    public int getCurrentItem() {
        return 0;
    }

    public int getOffscreenPageLimit() {
        return this.f2250m;
    }

    public int getPageMargin() {
        return this.f2244f;
    }

    public final void h() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f2243e = new Scroller(context, K);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f2255r = viewConfiguration.getScaledPagingTouchSlop();
        viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2262y = new EdgeEffect(context);
        this.f2263z = new EdgeEffect(context);
        this.f2261x = (int) (2.0f * f2);
        this.f2253p = (int) (f2 * 16.0f);
        o0.j(this, new com.google.android.material.button.e(2, this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        f0.u(this, new y(this));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public final void i(int i7, int i10, float f2) {
        int iMax;
        int width;
        int left;
        if (this.C > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f5544a) {
                    int i12 = gVar.f5545b & 7;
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
        i iVar = this.E;
        if (iVar != null) {
            iVar.b(f2, i7);
        }
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                i iVar2 = (i) this.D.get(i14);
                if (iVar2 != null) {
                    iVar2.b(f2, i7);
                }
            }
        }
        i iVar3 = this.F;
        if (iVar3 != null) {
            iVar3.b(f2, i7);
        }
        this.B = true;
    }

    public final boolean j(int i7) {
        int i10;
        ArrayList arrayList = this.f2240a;
        if (arrayList.size() == 0) {
            if (!this.A) {
                this.B = false;
                i(0, 0, 0.0f);
                if (!this.B) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f2244f / clientWidth : 0.0f;
        int i11 = -1;
        boolean z10 = true;
        float f10 = 0.0f;
        int i12 = 0;
        f fVar = null;
        while (i12 < arrayList.size()) {
            f fVar2 = (f) arrayList.get(i12);
            if (!z10 && fVar2.f5542a != (i10 = i11 + 1)) {
                f fVar3 = this.f2241b;
                fVar3.f5543b = f10 + 0.0f + f2;
                fVar3.f5542a = i10;
                throw null;
            }
            f10 = fVar2.f5543b;
            float f11 = f10 + 0.0f + f2;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f11 || i12 == arrayList.size() - 1) {
                fVar = fVar2;
                break;
            }
            i11 = fVar2.f5542a;
            i12++;
            z10 = false;
            fVar = fVar2;
        }
        int clientWidth2 = getClientWidth();
        int i13 = this.f2244f;
        int i14 = clientWidth2 + i13;
        float f12 = clientWidth2;
        int i15 = fVar.f5542a;
        float f13 = ((i7 / f12) - fVar.f5543b) / (0.0f + (i13 / f12));
        this.B = false;
        i(i15, (int) (i14 * f13), f13);
        if (this.B) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final void k(int i7, int i10, int i11, int i12) {
        if (i10 > 0 && !this.f2240a.isEmpty()) {
            if (!this.f2243e.isFinished()) {
                this.f2243e.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)) * (((i7 - getPaddingLeft()) - getPaddingRight()) + i11)), getScrollY());
                return;
            }
        }
        f fVarG = g();
        int iMin = (int) ((fVarG != null ? Math.min(fVarG.f5543b, this.f2247i) : 0.0f) * ((i7 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            d(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.H);
        Scroller scroller = this.f2243e;
        if (scroller != null && !scroller.isFinished()) {
            this.f2243e.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f2244f <= 0 || this.f2245g == null) {
            return;
        }
        this.f2240a.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        if (r13.f2252o != false) goto L84;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        boolean z11;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i13 = i11 - i7;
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
                if (gVar.f5544a) {
                    int i17 = gVar.f5545b;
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
            if (childAt2.getVisibility() != 8 && !((g) childAt2.getLayoutParams()).f5544a) {
                f();
            }
        }
        this.C = i15;
        if (this.A) {
            f fVarG = g();
            int iMax3 = fVarG != null ? (int) (Math.max(this.f2246h, Math.min(fVarG.f5543b, this.f2247i)) * getClientWidth()) : 0;
            z11 = false;
            d(false);
            scrollTo(iMax3, 0);
            j(iMax3);
        } else {
            z11 = false;
        }
        this.A = z11;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        g gVar;
        g gVar2;
        int i11;
        setMeasuredDimension(View.getDefaultSize(0, i7), View.getDefaultSize(0, i10));
        int measuredWidth = getMeasuredWidth();
        this.f2254q = Math.min(measuredWidth / 10, this.f2253p);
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
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f5544a) {
                int i14 = gVar2.f5545b;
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
        this.j = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f2248k = false;
        int childCount2 = getChildCount();
        for (int i20 = 0; i20 < childCount2; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f5544a)) {
                gVar.getClass();
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * 0.0f), 1073741824), this.j);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i7, Rect rect) {
        int i10;
        int i11;
        int i12;
        int childCount = getChildCount();
        if ((i7 & 2) != 0) {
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
                f();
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
        this.d = savedState.f2265b;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2264a = 0;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        if (i7 != i11) {
            int i13 = this.f2244f;
            k(i7, i11, i13, i13);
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
        if (this.f2248k) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(e1.a aVar) {
        ArrayList arrayList = this.G;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.G.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((h) this.G.get(i7)).c(this);
        }
    }

    public void setCurrentItem(int i7) {
        setScrollingCacheEnabled(false);
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i7 + " too small; defaulting to 1");
            i7 = 1;
        }
        if (i7 != this.f2250m) {
            this.f2250m = i7;
        }
    }

    @Deprecated
    public void setOnPageChangeListener(i iVar) {
        this.E = iVar;
    }

    public void setPageMargin(int i7) {
        int i10 = this.f2244f;
        this.f2244f = i7;
        int width = getWidth();
        k(width, width, i7, i10);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f2245g = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i7) {
        if (this.I == i7) {
            return;
        }
        this.I = i7;
        i iVar = this.E;
        if (iVar != null) {
            iVar.a(i7);
        }
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar2 = (i) this.D.get(i10);
                if (iVar2 != null) {
                    iVar2.a(i7);
                }
            }
        }
        i iVar3 = this.F;
        if (iVar3 != null) {
            iVar3.a(i7);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2245g;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, J);
        gVar.f5545b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    public void setPageMarginDrawable(int i7) {
        setPageMarginDrawable(y.a.b(getContext(), i7));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2240a = new ArrayList();
        this.f2241b = new f();
        this.f2242c = new Rect();
        this.d = null;
        this.f2246h = -3.4028235E38f;
        this.f2247i = Float.MAX_VALUE;
        this.f2250m = 1;
        this.f2259v = -1;
        this.A = true;
        this.H = new m(7, this);
        this.I = 0;
        h();
    }
}
