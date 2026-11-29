package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0239hj;
import com.oplus.systemui.plugins.r8.AbstractC0664wq;
import com.oplus.systemui.plugins.r8.C0073bk;
import com.oplus.systemui.plugins.r8.C0180fg;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0275j0;
import com.oplus.systemui.plugins.r8.C0527s1;
import com.oplus.systemui.plugins.r8.C0583u1;
import com.oplus.systemui.plugins.r8.InterfaceC0506r8;
import com.oplus.systemui.plugins.r8.Ln;
import com.oplus.systemui.plugins.r8.M2;
import com.oplus.systemui.plugins.r8.MenuC0069bg;
import com.oplus.systemui.plugins.r8.Mn;
import com.oplus.systemui.plugins.r8.Nn;
import com.oplus.systemui.plugins.r8.On;
import com.oplus.systemui.plugins.r8.Pn;
import com.oplus.systemui.plugins.r8.Qn;
import com.oplus.systemui.plugins.r8.Sn;
import com.oplus.systemui.plugins.r8.Tn;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.Vp;
import com.oplus.systemui.plugins.r8.W;
import com.oplus.systemui.plugins.r8.Wg;
import com.oplus.systemui.plugins.r8.Ym;
import com.oplus.systemui.plugins.r8.Yp;
import com.oplus.systemui.plugins.r8.fr;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public boolean D;
    public final ArrayList E;
    public final ArrayList F;
    public final int[] G;
    public final Vg H;
    public final Vg I;
    public Sn J;
    public C0275j0 K;
    public Mn L;
    public boolean M;
    public OnBackInvokedCallback N;
    public OnBackInvokedDispatcher O;
    public boolean P;
    public final M2 Q;
    public ActionMenuView b;
    public AppCompatTextView c;
    public AppCompatTextView d;
    public C0527s1 e;
    public C0583u1 f;
    public final Drawable g;
    public final CharSequence h;
    public C0527s1 i;
    public View j;
    public Context k;
    public int l;
    public int m;
    public int n;
    public final int o;
    public final int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public C0073bk u;
    public int v;
    public int w;
    public final int x;
    public CharSequence y;
    public CharSequence z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.x = 8388627;
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new int[2];
        this.H = new Vg(12);
        new ArrayList();
        this.I = new Vg(15, this);
        this.Q = new M2(8, this);
        Context context2 = getContext();
        int[] iArr = AbstractC0239hj.y;
        C0222h2 c0222h2L = C0222h2.l(context2, attributeSet, iArr, R.attr.toolbarStyle);
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(this, context, iArr, attributeSet, (TypedArray) c0222h2L.b, R.attr.toolbarStyle, 0);
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        this.m = typedArray.getResourceId(28, 0);
        this.n = typedArray.getResourceId(19, 0);
        this.x = typedArray.getInteger(0, 8388627);
        this.o = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.t = dimensionPixelOffset;
        this.s = dimensionPixelOffset;
        this.r = dimensionPixelOffset;
        this.q = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.q = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.r = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.s = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.t = dimensionPixelOffset5;
        }
        this.p = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C0073bk c0073bk = this.u;
        c0073bk.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c0073bk.e = dimensionPixelSize;
            c0073bk.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c0073bk.f = dimensionPixelSize2;
            c0073bk.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c0073bk.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.v = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.w = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.g = c0222h2L.g(4);
        this.h = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.k = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableG = c0222h2L.g(16);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableG2 = c0222h2L.g(11);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c0222h2L.f(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c0222h2L.f(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        c0222h2L.n();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new Ym(getContext());
    }

    public static Nn h() {
        Nn nn = new Nn(-2, -2);
        nn.b = 0;
        nn.a = 8388627;
        return nn;
    }

    public static Nn i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof Nn;
        if (z) {
            Nn nn = (Nn) layoutParams;
            Nn nn2 = new Nn(nn);
            nn2.b = 0;
            nn2.b = nn.b;
            return nn2;
        }
        if (z) {
            Nn nn3 = new Nn((Nn) layoutParams);
            nn3.b = 0;
            return nn3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Nn nn4 = new Nn(layoutParams);
            nn4.b = 0;
            return nn4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Nn nn5 = new Nn(marginLayoutParams);
        nn5.b = 0;
        ((ViewGroup.MarginLayoutParams) nn5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) nn5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) nn5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) nn5).bottomMargin = marginLayoutParams.bottomMargin;
        return nn5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        WeakHashMap weakHashMap = Yp.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                Nn nn = (Nn) childAt.getLayoutParams();
                if (nn.b == 0 && r(childAt)) {
                    int i3 = nn.a;
                    WeakHashMap weakHashMap2 = Yp.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            Nn nn2 = (Nn) childAt2.getLayoutParams();
            if (nn2.b == 0 && r(childAt2)) {
                int i5 = nn2.a;
                WeakHashMap weakHashMap3 = Yp.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        Nn nnI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            nnI = h();
        } else {
            nnI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (Nn) layoutParams;
        }
        nnI.b = 1;
        if (!z || this.j == null) {
            addView(view, nnI);
        } else {
            view.setLayoutParams(nnI);
            this.F.add(view);
        }
    }

    public final void c() {
        if (this.i == null) {
            C0527s1 c0527s1 = new C0527s1(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.i = c0527s1;
            c0527s1.setImageDrawable(this.g);
            this.i.setContentDescription(this.h);
            Nn nnH = h();
            nnH.a = (this.o & 112) | 8388611;
            nnH.b = 2;
            this.i.setLayoutParams(nnH);
            this.i.setOnClickListener(new W(2, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof Nn);
    }

    public final void d() {
        if (this.u == null) {
            C0073bk c0073bk = new C0073bk();
            c0073bk.a = 0;
            c0073bk.b = 0;
            c0073bk.c = Integer.MIN_VALUE;
            c0073bk.d = Integer.MIN_VALUE;
            c0073bk.e = 0;
            c0073bk.f = 0;
            c0073bk.g = false;
            c0073bk.h = false;
            this.u = c0073bk;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.b;
        if (actionMenuView.q == null) {
            MenuC0069bg menuC0069bg = (MenuC0069bg) actionMenuView.getMenu();
            if (this.L == null) {
                this.L = new Mn(this);
            }
            this.b.setExpandedActionViewsExclusive(true);
            menuC0069bg.b(this.L, this.k);
            s();
        }
    }

    public final void f() {
        if (this.b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.b = actionMenuView;
            actionMenuView.setPopupTheme(this.l);
            this.b.setOnMenuItemClickListener(this.I);
            ActionMenuView actionMenuView2 = this.b;
            Wg wg = new Wg(15, this);
            actionMenuView2.getClass();
            actionMenuView2.v = wg;
            Nn nnH = h();
            nnH.a = (this.o & 112) | 8388613;
            this.b.setLayoutParams(nnH);
            b(this.b, false);
        }
    }

    public final void g() {
        if (this.e == null) {
            this.e = new C0527s1(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            Nn nnH = h();
            nnH.a = (this.o & 112) | 8388611;
            this.e.setLayoutParams(nnH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0527s1 c0527s1 = this.i;
        if (c0527s1 != null) {
            return c0527s1.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0527s1 c0527s1 = this.i;
        if (c0527s1 != null) {
            return c0527s1.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0073bk c0073bk = this.u;
        if (c0073bk != null) {
            return c0073bk.g ? c0073bk.a : c0073bk.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.w;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0073bk c0073bk = this.u;
        if (c0073bk != null) {
            return c0073bk.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0073bk c0073bk = this.u;
        if (c0073bk != null) {
            return c0073bk.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0073bk c0073bk = this.u;
        if (c0073bk != null) {
            return c0073bk.g ? c0073bk.b : c0073bk.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.v;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC0069bg menuC0069bg;
        ActionMenuView actionMenuView = this.b;
        return (actionMenuView == null || (menuC0069bg = actionMenuView.q) == null || !menuC0069bg.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.w, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = Yp.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = Yp.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C0583u1 c0583u1 = this.f;
        if (c0583u1 != null) {
            return c0583u1.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C0583u1 c0583u1 = this.f;
        if (c0583u1 != null) {
            return c0583u1.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.b.getMenu();
    }

    public View getNavButtonView() {
        return this.e;
    }

    public CharSequence getNavigationContentDescription() {
        C0527s1 c0527s1 = this.e;
        if (c0527s1 != null) {
            return c0527s1.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0527s1 c0527s1 = this.e;
        if (c0527s1 != null) {
            return c0527s1.getDrawable();
        }
        return null;
    }

    public C0275j0 getOuterActionMenuPresenter() {
        return this.K;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.b.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.k;
    }

    public int getPopupTheme() {
        return this.l;
    }

    public CharSequence getSubtitle() {
        return this.z;
    }

    public final TextView getSubtitleTextView() {
        return this.d;
    }

    public CharSequence getTitle() {
        return this.y;
    }

    public int getTitleMarginBottom() {
        return this.t;
    }

    public int getTitleMarginEnd() {
        return this.r;
    }

    public int getTitleMarginStart() {
        return this.q;
    }

    public int getTitleMarginTop() {
        return this.s;
    }

    public final TextView getTitleTextView() {
        return this.c;
    }

    public InterfaceC0506r8 getWrapper() {
        Drawable drawable;
        if (this.J == null) {
            Sn sn = new Sn();
            sn.n = 0;
            sn.a = this;
            sn.h = getTitle();
            sn.i = getSubtitle();
            sn.g = sn.h != null;
            sn.f = getNavigationIcon();
            C0222h2 c0222h2L = C0222h2.l(getContext(), null, AbstractC0239hj.a, R.attr.actionBarStyle);
            sn.o = c0222h2L.g(15);
            TypedArray typedArray = (TypedArray) c0222h2L.b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                sn.g = true;
                sn.h = text;
                if ((sn.b & 8) != 0) {
                    Toolbar toolbar = sn.a;
                    toolbar.setTitle(text);
                    if (sn.g) {
                        Yp.f(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                sn.i = text2;
                if ((sn.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableG = c0222h2L.g(20);
            if (drawableG != null) {
                sn.e = drawableG;
                sn.c();
            }
            Drawable drawableG2 = c0222h2L.g(17);
            if (drawableG2 != null) {
                sn.d = drawableG2;
                sn.c();
            }
            if (sn.f == null && (drawable = sn.o) != null) {
                sn.f = drawable;
                int i = sn.b & 4;
                Toolbar toolbar2 = sn.a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            sn.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = sn.c;
                if (view != null && (sn.b & 16) != 0) {
                    removeView(view);
                }
                sn.c = viewInflate;
                if (viewInflate != null && (sn.b & 16) != 0) {
                    addView(viewInflate);
                }
                sn.a(sn.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.u.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.m = resourceId2;
                AppCompatTextView appCompatTextView = this.c;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.n = resourceId3;
                AppCompatTextView appCompatTextView2 = this.d;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            c0222h2L.n();
            if (R.string.abc_action_bar_up_description != sn.n) {
                sn.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i2 = sn.n;
                    sn.j = i2 != 0 ? getContext().getString(i2) : null;
                    sn.b();
                }
            }
            sn.j = getNavigationContentDescription();
            setNavigationOnClickListener(new Qn(sn));
            this.J = sn;
        }
        return this.J;
    }

    public final int j(int i, View view) {
        Nn nn = (Nn) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = nn.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.x & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) nn).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) nn).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) nn).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    public final int n(View view, int i, int i2, int[] iArr) {
        Nn nn = (Nn) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) nn).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) nn).rightMargin + iMax;
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        Nn nn = (Nn) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) nn).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) nn).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.Q);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.D = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0281  */
    /* JADX WARN: Code duplicated, block: B:102:0x0286  */
    /* JADX WARN: Code duplicated, block: B:105:0x0295 A[LOOP:0: B:104:0x0293->B:105:0x0295, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02ad A[LOOP:1: B:107:0x02ab->B:108:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02cd A[LOOP:2: B:110:0x02cb->B:111:0x02cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0313 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0315  */
    /* JADX WARN: Code duplicated, block: B:117:0x0319  */
    /* JADX WARN: Code duplicated, block: B:120:0x0321 A[LOOP:3: B:119:0x031f->B:120:0x0321, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:89:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0222  */
    /* JADX WARN: Code duplicated, block: B:95:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x0259  */
    /* JADX WARN: Code duplicated, block: B:98:0x025c  */
    /* JADX WARN: Code duplicated, block: B:99:0x027e  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        Nn nn;
        Nn nn2;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        int paddingTop;
        int i7;
        int iMax2;
        int i8;
        int i9;
        int iMax3;
        int i10;
        int i11;
        int i12;
        int iMax4;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList;
        int size;
        int iN2;
        int i17;
        int size2;
        int i18;
        int i19;
        int size3;
        int i20;
        int i21;
        int measuredWidth;
        int i22;
        int i23;
        int size4;
        int i24;
        WeakHashMap weakHashMap = Yp.a;
        boolean z4 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i25 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (r(this.e)) {
            if (z4) {
                iO = o(this.e, i25, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(this.e, paddingLeft, iMin2, iArr);
            }
            if (r(this.i)) {
                if (z4) {
                    iO = o(this.i, iO, iMin2, iArr);
                } else {
                    iN = n(this.i, iN, iMin2, iArr);
                }
            }
            if (r(this.b)) {
                if (z4) {
                    iN = n(this.b, iN, iMin2, iArr);
                } else {
                    iO = o(this.b, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i25 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i25 - currentContentInsetRight);
            if (r(this.j)) {
                if (z4) {
                    iMin = o(this.j, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.j, iMax, iMin2, iArr);
                }
            }
            if (r(this.f)) {
                if (z4) {
                    iMin = o(this.f, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.f, iMax, iMin2, iArr);
                }
            }
            zR = r(this.c);
            zR2 = r(this.d);
            if (zR) {
                Nn nn3 = (Nn) this.c.getLayoutParams();
                measuredHeight = this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) nn3).topMargin + ((ViewGroup.MarginLayoutParams) nn3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                Nn nn4 = (Nn) this.d.getLayoutParams();
                measuredHeight = this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) nn4).topMargin + ((ViewGroup.MarginLayoutParams) nn4).bottomMargin + measuredHeight;
            }
            if (!zR || zR2) {
                if (zR) {
                    appCompatTextView = this.c;
                } else {
                    appCompatTextView = this.d;
                }
                if (zR2) {
                    appCompatTextView2 = this.d;
                } else {
                    appCompatTextView2 = this.c;
                }
                nn = (Nn) appCompatTextView.getLayoutParams();
                nn2 = (Nn) appCompatTextView2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zR && this.c.getMeasuredWidth() > 0) || (zR2 && this.d.getMeasuredWidth() > 0);
                i6 = this.x & 112;
                z3 = z4;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) nn).topMargin + this.s;
                } else if (i6 != 80) {
                    iMax4 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i13 = ((ViewGroup.MarginLayoutParams) nn).topMargin + this.s;
                    if (iMax4 < i13) {
                        iMax4 = i13;
                    } else {
                        i14 = (((height - paddingBottom) - i5) - iMax4) - paddingTop2;
                        i15 = ((ViewGroup.MarginLayoutParams) nn).bottomMargin;
                        i16 = this.t;
                        if (i14 < i15 + i16) {
                            iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) nn2).bottomMargin + i16) - i14));
                        }
                    }
                    paddingTop = paddingTop2 + iMax4;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) nn2).bottomMargin) - this.t) - i5;
                }
                if (z3) {
                    if (z2) {
                        i10 = this.q;
                    } else {
                        i10 = 0;
                    }
                    int i26 = i10 - iArr[1];
                    iMin -= Math.max(0, i26);
                    iArr[1] = Math.max(0, -i26);
                    if (zR) {
                        Nn nn5 = (Nn) this.c.getLayoutParams();
                        int measuredWidth2 = iMin - this.c.getMeasuredWidth();
                        int measuredHeight2 = this.c.getMeasuredHeight() + paddingTop;
                        this.c.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i11 = measuredWidth2 - this.r;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) nn5).bottomMargin;
                    } else {
                        i11 = iMin;
                    }
                    if (zR2) {
                        int i27 = paddingTop + ((ViewGroup.MarginLayoutParams) ((Nn) this.d.getLayoutParams())).topMargin;
                        this.d.layout(iMin - this.d.getMeasuredWidth(), i27, iMin, this.d.getMeasuredHeight() + i27);
                        i12 = iMin - this.r;
                    } else {
                        i12 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i11, i12);
                    }
                    iMax3 = iMax;
                } else {
                    if (z2) {
                        i7 = this.q;
                    } else {
                        i7 = 0;
                    }
                    int i28 = i7 - iArr[0];
                    iMax2 = Math.max(0, i28) + iMax;
                    iArr[0] = Math.max(0, -i28);
                    if (zR) {
                        Nn nn6 = (Nn) this.c.getLayoutParams();
                        int measuredWidth3 = this.c.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.c.getMeasuredHeight() + paddingTop;
                        this.c.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i8 = measuredWidth3 + this.r;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) nn6).bottomMargin;
                    } else {
                        i8 = iMax2;
                    }
                    if (zR2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((Nn) this.d.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.d.getMeasuredWidth() + iMax2;
                        this.d.layout(iMax2, i29, measuredWidth4, this.d.getMeasuredHeight() + i29);
                        i9 = measuredWidth4 + this.r;
                    } else {
                        i9 = iMax2;
                    }
                    if (z2) {
                        iMax3 = Math.max(i8, i9);
                    } else {
                        iMax3 = iMax2;
                    }
                }
            } else {
                iMax3 = iMax;
            }
            arrayList = this.E;
            a(3, arrayList);
            size = arrayList.size();
            iN2 = iMax3;
            for (i17 = 0; i17 < size; i17++) {
                iN2 = n((View) arrayList.get(i17), iN2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i18 = 0; i18 < size2; i18++) {
                iMin = o((View) arrayList.get(i18), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i30 = iArr[0];
            i19 = iArr[1];
            size3 = arrayList.size();
            i20 = i30;
            i21 = 0;
            measuredWidth = 0;
            while (i21 < size3) {
                View view = (View) arrayList.get(i21);
                Nn nn7 = (Nn) view.getLayoutParams();
                int i31 = i19;
                int i32 = ((ViewGroup.MarginLayoutParams) nn7).leftMargin - i20;
                int i33 = ((ViewGroup.MarginLayoutParams) nn7).rightMargin - i31;
                int iMax5 = Math.max(0, i32);
                int iMax6 = Math.max(0, i33);
                int iMax7 = Math.max(0, -i32);
                int iMax8 = Math.max(0, -i33);
                measuredWidth += view.getMeasuredWidth() + iMax5 + iMax6;
                i21++;
                i20 = iMax7;
                i19 = iMax8;
            }
            i22 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i23 = measuredWidth + i22;
            if (i22 >= iN2) {
                if (i23 > iMin) {
                    iN2 = i22 - (i23 - iMin);
                } else {
                    iN2 = i22;
                }
            }
            size4 = arrayList.size();
            for (i24 = 0; i24 < size4; i24++) {
                iN2 = n((View) arrayList.get(i24), iN2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i25;
        if (r(this.i)) {
            if (z4) {
                iO = o(this.i, iO, iMin2, iArr);
            } else {
                iN = n(this.i, iN, iMin2, iArr);
            }
        }
        if (r(this.b)) {
            if (z4) {
                iN = n(this.b, iN, iMin2, iArr);
            } else {
                iO = o(this.b, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i25 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i25 - currentContentInsetRight2);
        if (r(this.j)) {
            if (z4) {
                iMin = o(this.j, iMin, iMin2, iArr);
            } else {
                iMax = n(this.j, iMax, iMin2, iArr);
            }
        }
        if (r(this.f)) {
            if (z4) {
                iMin = o(this.f, iMin, iMin2, iArr);
            } else {
                iMax = n(this.f, iMax, iMin2, iArr);
            }
        }
        zR = r(this.c);
        zR2 = r(this.d);
        if (zR) {
            Nn nn8 = (Nn) this.c.getLayoutParams();
            measuredHeight = this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) nn8).topMargin + ((ViewGroup.MarginLayoutParams) nn8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            Nn nn9 = (Nn) this.d.getLayoutParams();
            measuredHeight = this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) nn9).topMargin + ((ViewGroup.MarginLayoutParams) nn9).bottomMargin + measuredHeight;
        }
        if (zR) {
            if (zR) {
                appCompatTextView = this.c;
            } else {
                appCompatTextView = this.d;
            }
            if (zR2) {
                appCompatTextView2 = this.d;
            } else {
                appCompatTextView2 = this.c;
            }
            nn = (Nn) appCompatTextView.getLayoutParams();
            nn2 = (Nn) appCompatTextView2.getLayoutParams();
            i5 = measuredHeight;
            if (zR) {
            }
            i6 = this.x & 112;
            z3 = z4;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) nn).topMargin + this.s;
            } else if (i6 != 80) {
                iMax4 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) nn).topMargin + this.s;
                if (iMax4 < i13) {
                    iMax4 = i13;
                } else {
                    i14 = (((height - paddingBottom) - i5) - iMax4) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) nn).bottomMargin;
                    i16 = this.t;
                    if (i14 < i15 + i16) {
                        iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) nn2).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) nn2).bottomMargin) - this.t) - i5;
            }
            if (z3) {
                if (z2) {
                    i10 = this.q;
                } else {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zR) {
                    Nn nn10 = (Nn) this.c.getLayoutParams();
                    int measuredWidth5 = iMin - this.c.getMeasuredWidth();
                    int measuredHeight4 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i11 = measuredWidth5 - this.r;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) nn10).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zR2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((Nn) this.d.getLayoutParams())).topMargin;
                    this.d.layout(iMin - this.d.getMeasuredWidth(), i211, iMin, this.d.getMeasuredHeight() + i211);
                    i12 = iMin - this.r;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax3 = iMax;
            } else {
                if (z2) {
                    i7 = this.q;
                } else {
                    i7 = 0;
                }
                int i212 = i7 - iArr[0];
                iMax2 = Math.max(0, i212) + iMax;
                iArr[0] = Math.max(0, -i212);
                if (zR) {
                    Nn nn11 = (Nn) this.c.getLayoutParams();
                    int measuredWidth6 = this.c.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i8 = measuredWidth6 + this.r;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) nn11).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zR2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((Nn) this.d.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.d.getMeasuredWidth() + iMax2;
                    this.d.layout(iMax2, i213, measuredWidth7, this.d.getMeasuredHeight() + i213);
                    i9 = measuredWidth7 + this.r;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax3 = Math.max(i8, i9);
                } else {
                    iMax3 = iMax2;
                }
            }
        } else {
            if (zR) {
                appCompatTextView = this.c;
            } else {
                appCompatTextView = this.d;
            }
            if (zR2) {
                appCompatTextView2 = this.d;
            } else {
                appCompatTextView2 = this.c;
            }
            nn = (Nn) appCompatTextView.getLayoutParams();
            nn2 = (Nn) appCompatTextView2.getLayoutParams();
            i5 = measuredHeight;
            if (zR) {
            }
            i6 = this.x & 112;
            z3 = z4;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) nn).topMargin + this.s;
            } else if (i6 != 80) {
                iMax4 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) nn).topMargin + this.s;
                if (iMax4 < i13) {
                    iMax4 = i13;
                } else {
                    i14 = (((height - paddingBottom) - i5) - iMax4) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) nn).bottomMargin;
                    i16 = this.t;
                    if (i14 < i15 + i16) {
                        iMax4 = Math.max(0, iMax4 - ((((ViewGroup.MarginLayoutParams) nn2).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) nn2).bottomMargin) - this.t) - i5;
            }
            if (z3) {
                if (z2) {
                    i10 = this.q;
                } else {
                    i10 = 0;
                }
                int i214 = i10 - iArr[1];
                iMin -= Math.max(0, i214);
                iArr[1] = Math.max(0, -i214);
                if (zR) {
                    Nn nn12 = (Nn) this.c.getLayoutParams();
                    int measuredWidth8 = iMin - this.c.getMeasuredWidth();
                    int measuredHeight6 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i11 = measuredWidth8 - this.r;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) nn12).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zR2) {
                    int i215 = paddingTop + ((ViewGroup.MarginLayoutParams) ((Nn) this.d.getLayoutParams())).topMargin;
                    this.d.layout(iMin - this.d.getMeasuredWidth(), i215, iMin, this.d.getMeasuredHeight() + i215);
                    i12 = iMin - this.r;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax3 = iMax;
            } else {
                if (z2) {
                    i7 = this.q;
                } else {
                    i7 = 0;
                }
                int i216 = i7 - iArr[0];
                iMax2 = Math.max(0, i216) + iMax;
                iArr[0] = Math.max(0, -i216);
                if (zR) {
                    Nn nn13 = (Nn) this.c.getLayoutParams();
                    int measuredWidth9 = this.c.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i8 = measuredWidth9 + this.r;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) nn13).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zR2) {
                    int i217 = paddingTop + ((ViewGroup.MarginLayoutParams) ((Nn) this.d.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.d.getMeasuredWidth() + iMax2;
                    this.d.layout(iMax2, i217, measuredWidth10, this.d.getMeasuredHeight() + i217);
                    i9 = measuredWidth10 + this.r;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax3 = Math.max(i8, i9);
                } else {
                    iMax3 = iMax2;
                }
            }
        }
        arrayList = this.E;
        a(3, arrayList);
        size = arrayList.size();
        iN2 = iMax3;
        while (i17 < size) {
            iN2 = n((View) arrayList.get(i17), iN2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i18 < size2) {
            iMin = o((View) arrayList.get(i18), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i34 = iArr[0];
        i19 = iArr[1];
        size3 = arrayList.size();
        i20 = i34;
        i21 = 0;
        measuredWidth = 0;
        while (i21 < size3) {
            View view2 = (View) arrayList.get(i21);
            Nn nn14 = (Nn) view2.getLayoutParams();
            int i35 = i19;
            int i36 = ((ViewGroup.MarginLayoutParams) nn14).leftMargin - i20;
            int i37 = ((ViewGroup.MarginLayoutParams) nn14).rightMargin - i35;
            int iMax9 = Math.max(0, i36);
            int iMax10 = Math.max(0, i37);
            int iMax11 = Math.max(0, -i36);
            int iMax12 = Math.max(0, -i37);
            measuredWidth += view2.getMeasuredWidth() + iMax9 + iMax10;
            i21++;
            i20 = iMax11;
            i19 = iMax12;
        }
        i22 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i23 = measuredWidth + i22;
        if (i22 >= iN2) {
            if (i23 > iMin) {
                iN2 = i22 - (i23 - iMin);
            } else {
                iN2 = i22;
            }
        }
        size4 = arrayList.size();
        while (i24 < size4) {
            iN2 = n((View) arrayList.get(i24), iN2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = AbstractC0664wq.a(this);
        int i3 = !zA ? 1 : 0;
        int i4 = 0;
        if (r(this.e)) {
            q(this.e, i, 0, i2, this.p);
            iK = k(this.e) + this.e.getMeasuredWidth();
            iMax = Math.max(0, l(this.e) + this.e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.e.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.i)) {
            q(this.i, i, 0, i2, this.p);
            iK = k(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.G;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.b)) {
            q(this.b, i, iMax3, i2, this.p);
            iK2 = k(this.b) + this.b.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.b) + this.b.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - iK2);
        if (r(this.j)) {
            iMax5 += p(this.j, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.j) + this.j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.j.getMeasuredState());
        }
        if (r(this.f)) {
            iMax5 += p(this.f, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((Nn) childAt.getLayoutParams()).b == 0 && r(childAt)) {
                iMax5 += p(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i6 = iMax5;
        int i7 = this.s + this.t;
        int i8 = this.q + this.r;
        if (r(this.c)) {
            p(this.c, i, i6 + i8, i2, i7, iArr);
            int iK3 = k(this.c) + this.c.getMeasuredWidth();
            iL = l(this.c) + this.c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.d)) {
            iMax2 = Math.max(iMax2, p(this.d, i, i6 + i8, i2, i7 + iL, iArr));
            iL += l(this.d) + this.d.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.d.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i6 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.M) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            View childAt2 = getChildAt(i9);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof Pn)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Pn pn = (Pn) parcelable;
        super.onRestoreInstanceState(pn.getSuperState());
        ActionMenuView actionMenuView = this.b;
        MenuC0069bg menuC0069bg = actionMenuView != null ? actionMenuView.q : null;
        int i = pn.a;
        if (i != 0 && this.L != null && menuC0069bg != null && (menuItemFindItem = menuC0069bg.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (pn.b) {
            M2 m2 = this.Q;
            removeCallbacks(m2);
            post(m2);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        C0073bk c0073bk = this.u;
        boolean z = i == 1;
        if (z == c0073bk.g) {
            return;
        }
        c0073bk.g = z;
        if (!c0073bk.h) {
            c0073bk.a = c0073bk.e;
            c0073bk.b = c0073bk.f;
            return;
        }
        if (z) {
            int i2 = c0073bk.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = c0073bk.e;
            }
            c0073bk.a = i2;
            int i3 = c0073bk.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c0073bk.f;
            }
            c0073bk.b = i3;
            return;
        }
        int i4 = c0073bk.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = c0073bk.e;
        }
        c0073bk.a = i4;
        int i5 = c0073bk.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c0073bk.f;
        }
        c0073bk.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0275j0 c0275j0;
        C0180fg c0180fg;
        Pn pn = new Pn(super.onSaveInstanceState());
        Mn mn = this.L;
        if (mn != null && (c0180fg = mn.c) != null) {
            pn.a = c0180fg.a;
        }
        ActionMenuView actionMenuView = this.b;
        pn.b = (actionMenuView == null || (c0275j0 = actionMenuView.u) == null || !c0275j0.f()) ? false : true;
        return pn;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.C = false;
        return true;
    }

    public final int p(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public final void s() {
        boolean z;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcherA = Ln.a(this);
        Mn mn = this.L;
        if (mn == null || mn.c == null || onBackInvokedDispatcherA == null) {
            z = false;
        } else {
            WeakHashMap weakHashMap = Yp.a;
            if (isAttachedToWindow() && this.P) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z && this.O == null) {
            if (this.N == null) {
                this.N = Ln.b(new x(17, this));
            }
            Ln.c(onBackInvokedDispatcherA, this.N);
            this.O = onBackInvokedDispatcherA;
            return;
        }
        if (z || (onBackInvokedDispatcher = this.O) == null) {
            return;
        }
        Ln.d(onBackInvokedDispatcher, this.N);
        this.O = null;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.P != z) {
            this.P = z;
            s();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(fr.u(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.M = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.w) {
            this.w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.v) {
            this.v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(fr.u(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(fr.u(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(On on) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.l != i) {
            this.l = i;
            if (i == 0) {
                this.k = getContext();
            } else {
                this.k = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.t = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.r = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.q = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        Nn nn = new Nn(context, attributeSet);
        nn.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0239hj.b);
        nn.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        nn.b = 0;
        return nn;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0527s1 c0527s1 = this.i;
        if (c0527s1 != null) {
            c0527s1.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.i.setImageDrawable(drawable);
        } else {
            C0527s1 c0527s1 = this.i;
            if (c0527s1 != null) {
                c0527s1.setImageDrawable(this.g);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f == null) {
                this.f = new C0583u1(getContext());
            }
            if (!m(this.f)) {
                b(this.f, true);
            }
        } else {
            C0583u1 c0583u1 = this.f;
            if (c0583u1 != null && m(c0583u1)) {
                removeView(this.f);
                this.F.remove(this.f);
            }
        }
        C0583u1 c0583u2 = this.f;
        if (c0583u2 != null) {
            c0583u2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f == null) {
            this.f = new C0583u1(getContext());
        }
        C0583u1 c0583u1 = this.f;
        if (c0583u1 != null) {
            c0583u1.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C0527s1 c0527s1 = this.e;
        if (c0527s1 != null) {
            c0527s1.setContentDescription(charSequence);
            Tn.a(this.e, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!m(this.e)) {
                b(this.e, true);
            }
        } else {
            C0527s1 c0527s1 = this.e;
            if (c0527s1 != null && m(c0527s1)) {
                removeView(this.e);
                this.F.remove(this.e);
            }
        }
        C0527s1 c0527s2 = this.e;
        if (c0527s2 != null) {
            c0527s2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.d;
            if (appCompatTextView != null && m(appCompatTextView)) {
                removeView(this.d);
                this.F.remove(this.d);
            }
        } else {
            if (this.d == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.d = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.d.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.n;
                if (i != 0) {
                    this.d.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.d.setTextColor(colorStateList);
                }
            }
            if (!m(this.d)) {
                b(this.d, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.d;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.z = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.c;
            if (appCompatTextView != null && m(appCompatTextView)) {
                removeView(this.c);
                this.F.remove(this.c);
            }
        } else {
            if (this.c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
                this.c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!m(this.c)) {
                b(this.c, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }
}
