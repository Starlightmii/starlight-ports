package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements i1, i0.r, i0.s {
    public static final int[] C = {R$attr.actionBarSize, R.attr.windowContentOverlay};
    public static final i0.i1 D;
    public static final Rect E;
    public final i0.t A;
    public final h B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f490c;
    public ActionBarContainer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j1 f491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f495i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i0.i1 f502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i0.i1 f503r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i0.i1 f504s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i0.i1 f505t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f506u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f507v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f508w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f509x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e f510y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final e f511z;

    static {
        i0.z0 z0Var = new i0.z0();
        z0Var.c(a0.f.a(0, 1, 0, 1));
        D = z0Var.b();
        E = new Rect();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public static boolean d(View view, Rect rect, boolean z10) {
        boolean z11;
        g gVar = (g) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin;
        int i10 = rect.left;
        if (i7 != i10) {
            ((ViewGroup.MarginLayoutParams) gVar).leftMargin = i10;
            z11 = true;
        } else {
            z11 = false;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) gVar).topMargin = i12;
            z11 = true;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) gVar).rightMargin = i14;
            z11 = true;
        }
        if (z10) {
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            int i16 = rect.bottom;
            if (i15 != i16) {
                ((ViewGroup.MarginLayoutParams) gVar).bottomMargin = i16;
                return true;
            }
        }
        return z11;
    }

    @Override // i0.r
    public final void a(View view, View view2, int i7, int i10) {
        if (i10 == 0) {
            onNestedScrollAccepted(view, view2, i7);
        }
    }

    @Override // i0.r
    public final void b(View view, int i7) {
        if (i7 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // i0.r
    public final void c(View view, int i7, int i10, int[] iArr, int i11) {
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f492f != null) {
            if (this.d.getVisibility() == 0) {
                translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f492f.setBounds(0, translationY, getWidth(), this.f492f.getIntrinsicHeight() + translationY);
            this.f492f.draw(canvas);
        }
    }

    public final void e() {
        removeCallbacks(this.f510y);
        removeCallbacks(this.f511z);
        ViewPropertyAnimator viewPropertyAnimator = this.f508w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void f(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(C);
        this.f488a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f492f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f507v = new OverScroller(context);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // i0.s
    public final void g(View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
        i(view, i7, i10, i11, i12, i13);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        i0.t tVar = this.A;
        return tVar.f6337b | tVar.f6336a;
    }

    public CharSequence getTitle() {
        k();
        return ((w3) this.f491e).f882a.getTitle();
    }

    public final void h(int i7) {
        k();
        if (i7 == 2) {
            ((w3) this.f491e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i7 == 5) {
            ((w3) this.f491e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i7 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // i0.r
    public final void i(View view, int i7, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            onNestedScroll(view, i7, i10, i11, i12);
        }
    }

    @Override // i0.r
    public final boolean j(View view, View view2, int i7, int i10) {
        return i10 == 0 && onStartNestedScroll(view, view2, i7);
    }

    public final void k() {
        j1 wrapper;
        if (this.f490c == null) {
            this.f490c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R$id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R$id.action_bar);
            if (callbackFindViewById instanceof j1) {
                wrapper = (j1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f491e = wrapper;
        }
    }

    public final void l(MenuBuilder menuBuilder, MenuPresenter.Callback callback) {
        k();
        w3 w3Var = (w3) this.f491e;
        q qVar = w3Var.f892m;
        Toolbar toolbar = w3Var.f882a;
        if (qVar == null) {
            q qVar2 = new q(toolbar.getContext());
            w3Var.f892m = qVar2;
            qVar2.setId(R$id.action_menu_presenter);
        }
        w3Var.f892m.setCallback(callback);
        toolbar.setMenu(menuBuilder, w3Var.f892m);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        i0.i1 i1VarF = i0.i1.f(windowInsets, this);
        boolean zD = d(this.d, new Rect(i1VarF.b(), i1VarF.d(), i1VarF.c(), i1VarF.a()), false);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        Rect rect = this.f498m;
        i0.f0.b(this, i1VarF, rect);
        int i7 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        i0.g1 g1Var = i1VarF.f6318a;
        i0.i1 i1VarJ = g1Var.j(i7, i10, i11, i12);
        this.f502q = i1VarJ;
        boolean z10 = true;
        if (!this.f503r.equals(i1VarJ)) {
            this.f503r = this.f502q;
            zD = true;
        }
        Rect rect2 = this.f499n;
        if (rect2.equals(rect)) {
            z10 = zD;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return g1Var.a().f6318a.c().f6318a.b().e();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f(getContext());
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.d0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin + paddingLeft;
                int i15 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + paddingTop;
                childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.d, i7, 0, i10, 0);
        g gVar = (g) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) gVar).leftMargin + ((ViewGroup.MarginLayoutParams) gVar).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap weakHashMap = i0.o0.f6329a;
        boolean z10 = (getWindowSystemUiVisibility() & CpioConstants.C_IRUSR) != 0;
        if (z10) {
            measuredHeight = this.f488a;
            if (this.f494h && this.d.getTabContainer() != null) {
                measuredHeight += this.f488a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f498m;
        Rect rect2 = this.f500o;
        rect2.set(rect);
        this.f504s = this.f502q;
        if (this.f493g || z10) {
            a0.f fVarA = a0.f.a(this.f504s.b(), this.f504s.d() + measuredHeight, this.f504s.c(), this.f504s.a());
            i0.z0 z0Var = new i0.z0(this.f504s);
            z0Var.c(fVarA);
            this.f504s = z0Var.b();
        } else {
            h hVar = this.B;
            i0.i1 i1Var = D;
            Rect rect3 = this.f501p;
            i0.f0.b(hVar, i1Var, rect3);
            if (rect3.equals(E)) {
                a0.f fVarA2 = a0.f.a(this.f504s.b(), this.f504s.d() + measuredHeight, this.f504s.c(), this.f504s.a());
                i0.z0 z0Var2 = new i0.z0(this.f504s);
                z0Var2.c(fVarA2);
                this.f504s = z0Var2.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f504s = this.f504s.f6318a.j(0, measuredHeight, 0, 0);
            }
        }
        d(this.f490c, rect2, true);
        if (!this.f505t.equals(this.f504s)) {
            i0.i1 i1Var2 = this.f504s;
            this.f505t = i1Var2;
            i0.o0.b(this.f490c, i1Var2);
        }
        measureChildWithMargins(this.f490c, i7, 0, i10, 0);
        g gVar2 = (g) this.f490c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f490c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) gVar2).leftMargin + ((ViewGroup.MarginLayoutParams) gVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f490c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar2).topMargin + ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f490c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i7, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f10, boolean z10) {
        if (!this.f495i || !z10) {
            return false;
        }
        this.f507v.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f507v.getFinalY() > this.d.getHeight()) {
            e();
            this.f511z.run();
        } else {
            e();
            this.f510y.run();
        }
        this.j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i10, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i10, int i11, int i12) {
        int i13 = this.f496k + i10;
        this.f496k = i13;
        setActionBarHideOffset(i13);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        androidx.appcompat.app.w0 w0Var;
        g.j jVar;
        this.A.f6336a = i7;
        this.f496k = getActionBarHideOffset();
        e();
        f fVar = this.f506u;
        if (fVar == null || (jVar = (w0Var = (androidx.appcompat.app.w0) fVar).f451t) == null) {
            return;
        }
        jVar.a();
        w0Var.f451t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        if ((i7 & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.f495i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f495i || this.j) {
            return;
        }
        if (this.f496k <= this.d.getHeight()) {
            e();
            postDelayed(this.f510y, 600L);
        } else {
            e();
            postDelayed(this.f511z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i7) {
        super.onWindowSystemUiVisibilityChanged(i7);
        k();
        int i10 = this.f497l ^ i7;
        this.f497l = i7;
        boolean z10 = (i7 & 4) == 0;
        boolean z11 = (i7 & CpioConstants.C_IRUSR) != 0;
        f fVar = this.f506u;
        if (fVar != null) {
            androidx.appcompat.app.w0 w0Var = (androidx.appcompat.app.w0) fVar;
            w0Var.f446o = !z11;
            if (z10 || !z11) {
                if (w0Var.f448q) {
                    w0Var.f448q = false;
                    w0Var.e(true);
                }
            } else if (!w0Var.f448q) {
                w0Var.f448q = true;
                w0Var.e(true);
            }
        }
        if ((i10 & CpioConstants.C_IRUSR) == 0 || this.f506u == null) {
            return;
        }
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.d0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        this.f489b = i7;
        f fVar = this.f506u;
        if (fVar != null) {
            ((androidx.appcompat.app.w0) fVar).f445n = i7;
        }
    }

    public void setActionBarHideOffset(int i7) {
        e();
        this.d.setTranslationY(-Math.max(0, Math.min(i7, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(f fVar) {
        this.f506u = fVar;
        if (getWindowToken() != null) {
            ((androidx.appcompat.app.w0) this.f506u).f445n = this.f489b;
            int i7 = this.f497l;
            if (i7 != 0) {
                onWindowSystemUiVisibilityChanged(i7);
                WeakHashMap weakHashMap = i0.o0.f6329a;
                i0.d0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f494h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f495i) {
            this.f495i = z10;
            if (z10) {
                return;
            }
            e();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i7) {
        k();
        w3 w3Var = (w3) this.f491e;
        w3Var.d = i7 != 0 ? pa.e.n(w3Var.f882a.getContext(), i7) : null;
        w3Var.c();
    }

    public void setLogo(int i7) {
        k();
        w3 w3Var = (w3) this.f491e;
        w3Var.f885e = i7 != 0 ? pa.e.n(w3Var.f882a.getContext(), i7) : null;
        w3Var.c();
    }

    public void setOverlayMode(boolean z10) {
        this.f493g = z10;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i7) {
    }

    @Override // androidx.appcompat.widget.i1
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((w3) this.f491e).f890k = callback;
    }

    @Override // androidx.appcompat.widget.i1
    public void setWindowTitle(CharSequence charSequence) {
        k();
        w3 w3Var = (w3) this.f491e;
        if (w3Var.f887g) {
            return;
        }
        w3Var.f888h = charSequence;
        if ((w3Var.f883b & 8) != 0) {
            Toolbar toolbar = w3Var.f882a;
            toolbar.setTitle(charSequence);
            if (w3Var.f887g) {
                i0.o0.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f489b = 0;
        this.f498m = new Rect();
        this.f499n = new Rect();
        this.f500o = new Rect();
        this.f501p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        i0.i1 i1Var = i0.i1.f6317b;
        this.f502q = i1Var;
        this.f503r = i1Var;
        this.f504s = i1Var;
        this.f505t = i1Var;
        this.f509x = new d(0, this);
        this.f510y = new e(this, 0);
        this.f511z = new e(this, 1);
        f(context);
        this.A = new i0.t();
        h hVar = new h(context);
        hVar.setWillNotDraw(true);
        this.B = hVar;
        addView(hVar);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new g(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        w3 w3Var = (w3) this.f491e;
        w3Var.d = drawable;
        w3Var.c();
    }
}
