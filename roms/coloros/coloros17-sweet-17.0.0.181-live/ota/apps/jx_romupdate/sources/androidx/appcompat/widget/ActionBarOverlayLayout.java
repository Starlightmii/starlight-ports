package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.NestedScrollView;
import com.oplus.romupdate.R;
import defpackage.a6;
import defpackage.ab;
import defpackage.ah;
import defpackage.ba;
import defpackage.bh;
import defpackage.hh;
import defpackage.ih;
import defpackage.j8;
import defpackage.k3;
import defpackage.kg;
import defpackage.na;
import defpackage.ng;
import defpackage.s0;
import defpackage.t0;
import defpackage.ug;
import defpackage.ya;
import defpackage.z5;
import defpackage.za;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
@RestrictTo
public class ActionBarOverlayLayout extends ViewGroup implements z5, ya, za {
    public static final int[] A = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public a6 e;
    public Drawable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public final Rect m;
    public final Rect n;
    public final Rect o;
    public ih p;
    public ih q;
    public ih r;
    public ih s;
    public ah t;
    public OverScroller u;
    public ViewPropertyAnimator v;
    public final s0 w;
    public final t0 x;
    public final t0 y;
    public final ab z;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.m = new Rect();
        this.n = new Rect();
        this.o = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        ih ihVar = ih.b;
        this.p = ihVar;
        this.q = ihVar;
        this.r = ihVar;
        this.s = ihVar;
        this.w = new s0(this);
        t0 t0Var = new t0(0);
        t0Var.b = this;
        VarHandle.storeStoreFence();
        this.x = t0Var;
        t0 t0Var2 = new t0(1);
        t0Var2.b = this;
        VarHandle.storeStoreFence();
        this.y = t0Var2;
        i(context);
        this.z = new ab();
    }

    public static boolean g(View view, Rect rect, boolean z) {
        boolean z2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.ya
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.ya
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.za
    public final void c(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(nestedScrollView, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // defpackage.ya
    public final void d(int[] iArr, int i, int i2, int i3) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f == null || this.g) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f.setBounds(0, translationY, getWidth(), this.f.getIntrinsicHeight() + translationY);
        this.f.draw(canvas);
    }

    @Override // defpackage.ya
    public final void e(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(nestedScrollView, i, i2, i3, i4);
        }
    }

    @Override // defpackage.ya
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        ab abVar = this.z;
        return abVar.b | abVar.a;
    }

    public final void h() {
        removeCallbacks(this.x);
        removeCallbacks(this.y);
        ViewPropertyAnimator viewPropertyAnimator = this.v;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(A);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.g = context.getApplicationInfo().targetSdkVersion < 19;
        this.u = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((j) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((j) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            this.h = true;
            this.g = getContext().getApplicationInfo().targetSdkVersion < 19;
        }
    }

    public final void k() {
        a6 a6VarM;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof a6) {
                a6VarM = (a6) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    k3.k("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                a6VarM = ((Toolbar) callbackFindViewById).m();
            }
            this.e = a6VarM;
        }
    }

    public final void l(boolean z) {
        if (z != this.i) {
            this.i = z;
            if (z) {
                return;
            }
            h();
            h();
            this.d.setTranslationY(-Math.max(0, Math.min(0, this.d.getHeight())));
        }
    }

    public final void m(Menu menu, na naVar) {
        k();
        j jVar = (j) this.e;
        Toolbar toolbar = jVar.a;
        if (jVar.m == null) {
            jVar.m = new b(toolbar.getContext());
        }
        b bVar = jVar.m;
        bVar.e = naVar;
        ba baVar = (ba) menu;
        if (baVar == null && toolbar.a == null) {
            return;
        }
        toolbar.d();
        ba baVar2 = toolbar.a.p;
        if (baVar2 == baVar) {
            return;
        }
        if (baVar2 != null) {
            baVar2.r(toolbar.I);
            baVar2.r(toolbar.J);
        }
        if (toolbar.J == null) {
            toolbar.J = new h(toolbar);
        }
        bVar.o = true;
        Context context = toolbar.j;
        if (baVar != null) {
            baVar.b(bVar, context);
            baVar.b(toolbar.J, toolbar.j);
        } else {
            bVar.i(context, null);
            toolbar.J.i(toolbar.j, null);
            bVar.g();
            toolbar.J.g();
        }
        ActionMenuView actionMenuView = toolbar.a;
        int i = toolbar.k;
        if (actionMenuView.r != i) {
            actionMenuView.r = i;
            if (i == 0) {
                actionMenuView.q = actionMenuView.getContext();
            } else {
                actionMenuView.q = new ContextThemeWrapper(actionMenuView.getContext(), i);
            }
        }
        ActionMenuView actionMenuView2 = toolbar.a;
        actionMenuView2.t = bVar;
        bVar.h = actionMenuView2;
        actionMenuView2.p = bVar.c;
        toolbar.I = bVar;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        ih ihVarF = ih.f(windowInsets);
        boolean zG = g(this.d, new Rect(ihVarF.b(), ihVarF.d(), ihVarF.c(), ihVarF.a()), false);
        WeakHashMap weakHashMap = ng.a;
        Rect rect = this.m;
        kg.a(this, ihVarF, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        hh hhVar = ihVarF.a;
        ih ihVarG = hhVar.g(i, i2, i3, i4);
        this.p = ihVarG;
        boolean z = true;
        if (!this.q.equals(ihVarG)) {
            this.q = this.p;
            zG = true;
        }
        Rect rect2 = this.n;
        if (rect2.equals(rect)) {
            z = zG;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return hhVar.a().a.c().a.b().e();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = ng.a;
        requestApplyInsets();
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
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap weakHashMap = ng.a;
        boolean z = (getWindowSystemUiVisibility() & CpioConstants.C_IRUSR) != 0;
        if (z) {
            measuredHeight = this.a;
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.m;
        Rect rect2 = this.o;
        rect2.set(rect);
        ih ihVar = this.p;
        this.r = ihVar;
        if (this.h || z) {
            j8 j8VarA = j8.a(ihVar.b(), this.r.d() + measuredHeight, this.r.c(), this.r.a());
            bh bhVar = new bh(this.r);
            bhVar.b(j8VarA);
            this.r = bhVar.a();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.r = ihVar.a.g(0, measuredHeight, 0, 0);
        }
        g(this.c, rect2, true);
        if (!this.s.equals(this.r)) {
            ih ihVar2 = this.r;
            this.s = ihVar2;
            ContentFrameLayout contentFrameLayout = this.c;
            WindowInsets windowInsetsE = ihVar2.e();
            if (windowInsetsE != null && !contentFrameLayout.dispatchApplyWindowInsets(windowInsetsE).equals(windowInsetsE)) {
                ih.f(windowInsetsE);
            }
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.i || !z) {
            return false;
        }
        this.u.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.u.getFinalY() > this.d.getHeight()) {
            h();
            this.y.run();
        } else {
            h();
            this.x.run();
        }
        this.j = true;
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
        int i5 = this.k + i2;
        this.k = i5;
        h();
        this.d.setTranslationY(-Math.max(0, Math.min(i5, this.d.getHeight())));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        ug ugVar;
        this.z.a = i;
        ActionBarContainer actionBarContainer = this.d;
        this.k = actionBarContainer != null ? -((int) actionBarContainer.getTranslationY()) : 0;
        h();
        ah ahVar = this.t;
        if (ahVar == null || (ugVar = ahVar.s) == null) {
            return;
        }
        ugVar.a();
        ahVar.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.i || this.j) {
            return;
        }
        if (this.k <= this.d.getHeight()) {
            h();
            postDelayed(this.x, 600L);
        } else {
            h();
            postDelayed(this.y, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.l ^ i;
        this.l = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & CpioConstants.C_IRUSR) != 0;
        ah ahVar = this.t;
        if (ahVar != null) {
            ahVar.o = !z2;
            if (z || !z2) {
                if (ahVar.p) {
                    ahVar.p = false;
                    ahVar.e(true);
                }
            } else if (!ahVar.p) {
                ahVar.p = true;
                ahVar.e(true);
            }
        }
        if ((i2 & CpioConstants.C_IRUSR) == 0 || this.t == null) {
            return;
        }
        WeakHashMap weakHashMap = ng.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        ah ahVar = this.t;
        if (ahVar != null) {
            ahVar.n = i;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }
}
