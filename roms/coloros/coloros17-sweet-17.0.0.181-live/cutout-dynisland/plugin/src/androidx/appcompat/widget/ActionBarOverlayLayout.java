package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0025a0;
import com.oplus.systemui.plugins.r8.C0275j0;
import com.oplus.systemui.plugins.r8.C0552sq;
import com.oplus.systemui.plugins.r8.InterfaceC0479q8;
import com.oplus.systemui.plugins.r8.InterfaceC0506r8;
import com.oplus.systemui.plugins.r8.InterfaceC0570tg;
import com.oplus.systemui.plugins.r8.Lc;
import com.oplus.systemui.plugins.r8.Lq;
import com.oplus.systemui.plugins.r8.MenuC0069bg;
import com.oplus.systemui.plugins.r8.Mn;
import com.oplus.systemui.plugins.r8.Op;
import com.oplus.systemui.plugins.r8.Oq;
import com.oplus.systemui.plugins.r8.Qp;
import com.oplus.systemui.plugins.r8.Sg;
import com.oplus.systemui.plugins.r8.Sn;
import com.oplus.systemui.plugins.r8.Tg;
import com.oplus.systemui.plugins.r8.Ug;
import com.oplus.systemui.plugins.r8.Vq;
import com.oplus.systemui.plugins.r8.Wq;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.r8.Y;
import com.oplus.systemui.plugins.r8.Yp;
import com.oplus.systemui.plugins.r8.Z;
import com.oplus.systemui.plugins.r8.fr;
import java.util.WeakHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0479q8, Sg, Tg {
    public static final int[] C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final Y A;
    public final Ug B;
    public int b;
    public int c;
    public ContentFrameLayout d;
    public ActionBarContainer e;
    public InterfaceC0506r8 f;
    public Drawable g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public final Rect o;
    public final Rect p;
    public final Rect q;
    public Wq r;
    public Wq s;
    public Wq t;
    public Wq u;
    public Z v;
    public OverScroller w;
    public ViewPropertyAnimator x;
    public final X y;
    public final Y z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0;
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        Wq wq = Wq.b;
        this.r = wq;
        this.s = wq;
        this.t = wq;
        this.u = wq;
        this.y = new X(0, this);
        this.z = new Y(this, 0);
        this.A = new Y(this, 1);
        i(context);
        this.B = new Ug();
    }

    public static boolean g(View view, Rect rect, boolean z) {
        boolean z2;
        C0025a0 c0025a0 = (C0025a0) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c0025a0).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c0025a0).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c0025a0).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c0025a0).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c0025a0).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c0025a0).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c0025a0).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c0025a0).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // com.oplus.systemui.plugins.r8.Sg
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Sg
    public final void b(ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(viewGroup, i, i2, i3, i4);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Tg
    public final void c(ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        b(viewGroup, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0025a0;
    }

    @Override // com.oplus.systemui.plugins.r8.Sg
    public final void d(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.g == null || this.h) {
            return;
        }
        if (this.e.getVisibility() == 0) {
            translationY = (int) (this.e.getTranslationY() + this.e.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.g.setBounds(0, translationY, getWidth(), this.g.getIntrinsicHeight() + translationY);
        this.g.draw(canvas);
    }

    @Override // com.oplus.systemui.plugins.r8.Sg
    public final void e(int i, int i2, int i3, int[] iArr) {
    }

    @Override // com.oplus.systemui.plugins.r8.Sg
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0025a0(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0025a0(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        Ug ug = this.B;
        return ug.b | ug.a;
    }

    public CharSequence getTitle() {
        k();
        return ((Sn) this.f).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.z);
        removeCallbacks(this.A);
        ViewPropertyAnimator viewPropertyAnimator = this.x;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(C);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.g = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.h = context.getApplicationInfo().targetSdkVersion < 19;
        this.w = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((Sn) this.f).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((Sn) this.f).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        InterfaceC0506r8 wrapper;
        if (this.d == null) {
            this.d = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.e = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC0506r8) {
                wrapper = (InterfaceC0506r8) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f = wrapper;
        }
    }

    public final void l(MenuC0069bg menuC0069bg, InterfaceC0570tg interfaceC0570tg) {
        k();
        Sn sn = (Sn) this.f;
        C0275j0 c0275j0 = sn.m;
        Toolbar toolbar = sn.a;
        if (c0275j0 == null) {
            sn.m = new C0275j0(toolbar.getContext());
        }
        C0275j0 c0275j1 = sn.m;
        c0275j1.f = interfaceC0570tg;
        if (menuC0069bg == null && toolbar.b == null) {
            return;
        }
        toolbar.f();
        MenuC0069bg menuC0069bg2 = toolbar.b.q;
        if (menuC0069bg2 == menuC0069bg) {
            return;
        }
        if (menuC0069bg2 != null) {
            menuC0069bg2.r(toolbar.K);
            menuC0069bg2.r(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = new Mn(toolbar);
        }
        c0275j1.r = true;
        if (menuC0069bg != null) {
            menuC0069bg.b(c0275j1, toolbar.k);
            menuC0069bg.b(toolbar.L, toolbar.k);
        } else {
            c0275j1.j(toolbar.k, null);
            toolbar.L.j(toolbar.k, null);
            c0275j1.c();
            toolbar.L.c();
        }
        toolbar.b.setPopupTheme(toolbar.l);
        toolbar.b.setPresenter(c0275j1);
        toolbar.K = c0275j1;
        toolbar.s();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        Wq wqB = Wq.b(windowInsets, this);
        Vq vq = wqB.a;
        boolean zG = g(this.e, new Rect(vq.g().a, vq.g().b, vq.g().c, vq.g().d), false);
        WeakHashMap weakHashMap = Yp.a;
        Rect rect = this.o;
        Qp.b(this, wqB, rect);
        Wq wqH = vq.h(rect.left, rect.top, rect.right, rect.bottom);
        this.r = wqH;
        boolean z = true;
        if (!this.s.equals(wqH)) {
            this.s = this.r;
            zG = true;
        }
        Rect rect2 = this.p;
        if (rect2.equals(rect)) {
            z = zG;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return vq.a().a.c().a.b().a();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = Yp.a;
        Op.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0025a0 c0025a0 = (C0025a0) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0025a0).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0025a0).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.e, i, 0, i2, 0);
        C0025a0 c0025a0 = (C0025a0) this.e.getLayoutParams();
        int iMax = Math.max(0, this.e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0025a0).leftMargin + ((ViewGroup.MarginLayoutParams) c0025a0).rightMargin);
        int iMax2 = Math.max(0, this.e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0025a0).topMargin + ((ViewGroup.MarginLayoutParams) c0025a0).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.e.getMeasuredState());
        WeakHashMap weakHashMap = Yp.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.b;
            if (this.j && this.e.getTabContainer() != null) {
                measuredHeight += this.b;
            }
        } else {
            measuredHeight = this.e.getVisibility() != 8 ? this.e.getMeasuredHeight() : 0;
        }
        Rect rect = this.o;
        Rect rect2 = this.q;
        rect2.set(rect);
        Wq wq = this.r;
        this.t = wq;
        if (this.i || z) {
            Lc lcA = Lc.a(wq.a.g().a, this.t.a.g().b + measuredHeight, this.t.a.g().c, this.t.a.g().d);
            Oq oq = new Oq(this.t);
            oq.d(lcA);
            this.t = oq.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.t = wq.a.h(0, measuredHeight, 0, 0);
        }
        g(this.d, rect2, true);
        if (!this.u.equals(this.t)) {
            Wq wq2 = this.t;
            this.u = wq2;
            ContentFrameLayout contentFrameLayout = this.d;
            WindowInsets windowInsetsA = wq2.a();
            if (windowInsetsA != null) {
                WindowInsets windowInsetsA2 = Op.a(contentFrameLayout, windowInsetsA);
                if (!windowInsetsA2.equals(windowInsetsA)) {
                    Wq.b(windowInsetsA2, contentFrameLayout);
                }
            }
        }
        measureChildWithMargins(this.d, i, 0, i2, 0);
        C0025a0 c0025a1 = (C0025a0) this.d.getLayoutParams();
        int iMax3 = Math.max(iMax, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0025a1).leftMargin + ((ViewGroup.MarginLayoutParams) c0025a1).rightMargin);
        int iMax4 = Math.max(iMax2, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0025a1).topMargin + ((ViewGroup.MarginLayoutParams) c0025a1).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.k || !z) {
            return false;
        }
        this.w.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
        if (this.w.getFinalY() > this.e.getHeight()) {
            h();
            this.A.run();
        } else {
            h();
            this.z.run();
        }
        this.l = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.m + i2;
        this.m = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        Lq lq;
        C0552sq c0552sq;
        this.B.a = i;
        this.m = getActionBarHideOffset();
        h();
        Z z = this.v;
        if (z == null || (c0552sq = (lq = (Lq) z).s1) == null) {
            return;
        }
        c0552sq.a();
        lq.s1 = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.e.getVisibility() != 0) {
            return false;
        }
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.k || this.l) {
            return;
        }
        if (this.m <= this.e.getHeight()) {
            h();
            postDelayed(this.z, 600L);
        } else {
            h();
            postDelayed(this.A, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.n ^ i;
        this.n = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        Z z3 = this.v;
        if (z3 != null) {
            Lq lq = (Lq) z3;
            lq.o1 = !z2;
            if (z || !z2) {
                if (lq.p1) {
                    lq.p1 = false;
                    lq.R(true);
                }
            } else if (!lq.p1) {
                lq.p1 = true;
                lq.R(true);
            }
        }
        if ((i2 & 256) == 0 || this.v == null) {
            return;
        }
        WeakHashMap weakHashMap = Yp.a;
        Op.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.c = i;
        Z z = this.v;
        if (z != null) {
            ((Lq) z).n1 = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.e.setTranslationY(-Math.max(0, Math.min(i, this.e.getHeight())));
    }

    public void setActionBarVisibilityCallback(Z z) {
        this.v = z;
        if (getWindowToken() != null) {
            ((Lq) this.v).n1 = this.c;
            int i = this.n;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = Yp.a;
                Op.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.j = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.k) {
            this.k = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        Sn sn = (Sn) this.f;
        sn.d = i != 0 ? fr.u(sn.a.getContext(), i) : null;
        sn.c();
    }

    public void setLogo(int i) {
        k();
        Sn sn = (Sn) this.f;
        sn.e = i != 0 ? fr.u(sn.a.getContext(), i) : null;
        sn.c();
    }

    public void setOverlayMode(boolean z) {
        this.i = z;
        this.h = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0479q8
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((Sn) this.f).k = callback;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0479q8
    public void setWindowTitle(CharSequence charSequence) {
        k();
        Sn sn = (Sn) this.f;
        if (sn.g) {
            return;
        }
        sn.h = charSequence;
        if ((sn.b & 8) != 0) {
            Toolbar toolbar = sn.a;
            toolbar.setTitle(charSequence);
            if (sn.g) {
                Yp.f(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0025a0(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        Sn sn = (Sn) this.f;
        sn.d = drawable;
        sn.c();
    }
}
