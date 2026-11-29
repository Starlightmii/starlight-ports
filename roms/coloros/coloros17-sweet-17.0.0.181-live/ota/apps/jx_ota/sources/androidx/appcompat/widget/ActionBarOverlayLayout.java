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
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements i1, androidx.core.view.t, androidx.core.view.u {
    public static final int[] H = {R$attr.actionBarSize, R.attr.windowContentOverlay};
    public e A;
    public OverScroller B;
    public ViewPropertyAnimator C;
    public final a2.y D;
    public final d E;
    public final d F;
    public final androidx.core.view.v G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f569b;
    public ContentFrameLayout c;
    public ActionBarContainer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j1 f570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f575j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f576p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f577r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f579t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f580u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f581v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public androidx.core.view.n1 f582w;
    public androidx.core.view.n1 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.core.view.n1 f583y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.core.view.n1 f584z;

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public static boolean d(View view, Rect rect, boolean z10) {
        boolean z11;
        f fVar = (f) view.getLayoutParams();
        int i9 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
        int i10 = rect.left;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) fVar).leftMargin = i10;
            z11 = true;
        } else {
            z11 = false;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) fVar).topMargin = i12;
            z11 = true;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) fVar).rightMargin = i14;
            z11 = true;
        }
        if (z10) {
            int i15 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
            int i16 = rect.bottom;
            if (i15 != i16) {
                ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = i16;
                return true;
            }
        }
        return z11;
    }

    @Override // androidx.core.view.t
    public final void a(View view, View view2, int i9, int i10) {
        if (i10 == 0) {
            onNestedScrollAccepted(view, view2, i9);
        }
    }

    @Override // androidx.core.view.t
    public final void b(View view, int i9) {
        if (i9 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.t
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f571f == null || this.f572g) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f571f.setBounds(0, translationY, getWidth(), this.f571f.getIntrinsicHeight() + translationY);
        this.f571f.draw(canvas);
    }

    public final void e() {
        removeCallbacks(this.E);
        removeCallbacks(this.F);
        ViewPropertyAnimator viewPropertyAnimator = this.C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void f(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(H);
        this.f568a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f571f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f572g = context.getApplicationInfo().targetSdkVersion < 19;
        this.B = new OverScroller(context);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.core.view.u
    public final void g(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        i(view, i9, i10, i11, i12, i13);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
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
        androidx.core.view.v vVar = this.G;
        return vVar.c | vVar.f1411b;
    }

    public CharSequence getTitle() {
        k();
        return ((y3) this.f570e).f899a.getTitle();
    }

    public final void h(int i9) {
        k();
        if (i9 == 2) {
            ((y3) this.f570e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i9 == 5) {
            ((y3) this.f570e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i9 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.core.view.t
    public final void i(View view, int i9, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            onNestedScroll(view, i9, i10, i11, i12);
        }
    }

    @Override // androidx.core.view.t
    public final boolean j(View view, View view2, int i9, int i10) {
        return i10 == 0 && onStartNestedScroll(view, view2, i9);
    }

    public final void k() {
        j1 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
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
            this.f570e = wrapper;
        }
    }

    public final void l(MenuBuilder menuBuilder, MenuPresenter.Callback callback) {
        k();
        y3 y3Var = (y3) this.f570e;
        o oVar = y3Var.f909m;
        Toolbar toolbar = y3Var.f899a;
        if (oVar == null) {
            o oVar2 = new o(toolbar.getContext());
            y3Var.f909m = oVar2;
            oVar2.setId(R$id.action_menu_presenter);
        }
        y3Var.f909m.setCallback(callback);
        toolbar.setMenu(menuBuilder, y3Var.f909m);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        androidx.core.view.n1 n1VarF = androidx.core.view.n1.f(windowInsets, this);
        boolean zD = d(this.d, new Rect(n1VarF.b(), n1VarF.d(), n1VarF.c(), n1VarF.a()), false);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        Rect rect = this.f579t;
        androidx.core.view.k0.b(this, n1VarF, rect);
        int i9 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        androidx.core.view.l1 l1Var = n1VarF.f1401a;
        androidx.core.view.n1 n1VarJ = l1Var.j(i9, i10, i11, i12);
        this.f582w = n1VarJ;
        boolean z10 = true;
        if (!this.x.equals(n1VarJ)) {
            this.x = this.f582w;
            zD = true;
        }
        Rect rect2 = this.f580u;
        if (rect2.equals(rect)) {
            z10 = zD;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return l1Var.a().f1401a.c().f1401a.b().e();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f(getContext());
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.i0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin + paddingLeft;
                int i15 = ((ViewGroup.MarginLayoutParams) fVar).topMargin + paddingTop;
                childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.d, i9, 0, i10, 0);
        f fVar = (f) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        boolean z10 = (androidx.core.view.e0.g(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f568a;
            if (this.f574i && this.d.getTabContainer() != null) {
                measuredHeight += this.f568a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f579t;
        Rect rect2 = this.f581v;
        rect2.set(rect);
        androidx.core.view.n1 n1Var = this.f582w;
        this.f583y = n1Var;
        if (this.f573h || z10) {
            u.c cVarA = u.c.a(n1Var.b(), this.f583y.d() + measuredHeight, this.f583y.c(), this.f583y.a());
            androidx.core.view.e1 e1Var = new androidx.core.view.e1(this.f583y);
            e1Var.d(cVarA);
            this.f583y = e1Var.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f583y = n1Var.f1401a.j(0, measuredHeight, 0, 0);
        }
        d(this.c, rect2, true);
        if (!this.f584z.equals(this.f583y)) {
            androidx.core.view.n1 n1Var2 = this.f583y;
            this.f584z = n1Var2;
            androidx.core.view.t0.b(this.c, n1Var2);
        }
        measureChildWithMargins(this.c, i9, 0, i10, 0);
        f fVar2 = (f) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar2).leftMargin + ((ViewGroup.MarginLayoutParams) fVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar2).topMargin + ((ViewGroup.MarginLayoutParams) fVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i9, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f10, boolean z10) {
        if (!this.f575j || !z10) {
            return false;
        }
        this.B.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, CborTagType.MAX_VALUE);
        if (this.B.getFinalY() > this.d.getHeight()) {
            e();
            this.F.run();
        } else {
            e();
            this.E.run();
        }
        this.f576p = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        int i13 = this.f577r + i10;
        this.f577r = i13;
        setActionBarHideOffset(i13);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        androidx.appcompat.app.v0 v0Var;
        g.j jVar;
        this.G.f1411b = i9;
        this.f577r = getActionBarHideOffset();
        e();
        e eVar = this.A;
        if (eVar == null || (jVar = (v0Var = (androidx.appcompat.app.v0) eVar).G) == null) {
            return;
        }
        jVar.a();
        v0Var.G = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        if ((i9 & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.f575j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f575j || this.f576p) {
            return;
        }
        if (this.f577r <= this.d.getHeight()) {
            e();
            postDelayed(this.E, 600L);
        } else {
            e();
            postDelayed(this.F, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i9) {
        super.onWindowSystemUiVisibilityChanged(i9);
        k();
        int i10 = this.f578s ^ i9;
        this.f578s = i9;
        boolean z10 = (i9 & 4) == 0;
        boolean z11 = (i9 & 256) != 0;
        e eVar = this.A;
        if (eVar != null) {
            androidx.appcompat.app.v0 v0Var = (androidx.appcompat.app.v0) eVar;
            v0Var.B = !z11;
            if (z10 || !z11) {
                if (v0Var.D) {
                    v0Var.D = false;
                    v0Var.t0(true);
                }
            } else if (!v0Var.D) {
                v0Var.D = true;
                v0Var.t0(true);
            }
        }
        if ((i10 & 256) == 0 || this.A == null) {
            return;
        }
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.i0.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        this.f569b = i9;
        e eVar = this.A;
        if (eVar != null) {
            ((androidx.appcompat.app.v0) eVar).A = i9;
        }
    }

    public void setActionBarHideOffset(int i9) {
        e();
        this.d.setTranslationY(-Math.max(0, Math.min(i9, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(e eVar) {
        this.A = eVar;
        if (getWindowToken() != null) {
            ((androidx.appcompat.app.v0) this.A).A = this.f569b;
            int i9 = this.f578s;
            if (i9 != 0) {
                onWindowSystemUiVisibilityChanged(i9);
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                androidx.core.view.i0.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f574i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f575j) {
            this.f575j = z10;
            if (z10) {
                return;
            }
            e();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i9) {
        k();
        y3 y3Var = (y3) this.f570e;
        y3Var.d = i9 != 0 ? hg.c.s(y3Var.f899a.getContext(), i9) : null;
        y3Var.c();
    }

    public void setLogo(int i9) {
        k();
        y3 y3Var = (y3) this.f570e;
        y3Var.f901e = i9 != 0 ? hg.c.s(y3Var.f899a.getContext(), i9) : null;
        y3Var.c();
    }

    public void setOverlayMode(boolean z10) {
        this.f573h = z10;
        this.f572g = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i9) {
    }

    @Override // androidx.appcompat.widget.i1
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((y3) this.f570e).f907k = callback;
    }

    @Override // androidx.appcompat.widget.i1
    public void setWindowTitle(CharSequence charSequence) {
        k();
        y3 y3Var = (y3) this.f570e;
        if (y3Var.f903g) {
            return;
        }
        y3Var.f904h = charSequence;
        if ((y3Var.f900b & 8) != 0) {
            Toolbar toolbar = y3Var.f899a;
            toolbar.setTitle(charSequence);
            if (y3Var.f903g) {
                androidx.core.view.t0.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f569b = 0;
        this.f579t = new Rect();
        this.f580u = new Rect();
        this.f581v = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        androidx.core.view.n1 n1Var = androidx.core.view.n1.f1400b;
        this.f582w = n1Var;
        this.x = n1Var;
        this.f583y = n1Var;
        this.f584z = n1Var;
        this.D = new a2.y(this, 1);
        this.E = new d(this, 0);
        this.F = new d(this, 1);
        f(context);
        this.G = new androidx.core.view.v();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new f(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        y3 y3Var = (y3) this.f570e;
        y3Var.d = drawable;
        y3Var.c();
    }
}
