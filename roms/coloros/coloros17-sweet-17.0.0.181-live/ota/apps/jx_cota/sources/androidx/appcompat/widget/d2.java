package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public class d2 implements ShowableListMenu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r1 f686c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f691i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a2 f695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final z1 f698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c2 f699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b2 f700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final z1 f701t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Handler f702u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f703v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Rect f704w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f705x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final j0 f706y;

    public d2(Context context) {
        this(context, null, R$attr.listPopupWindowStyle, 0);
    }

    public final int a() {
        return this.f688f;
    }

    public final Drawable b() {
        return this.f706y.getBackground();
    }

    public final void d(Drawable drawable) {
        this.f706y.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void dismiss() {
        j0 j0Var = this.f706y;
        j0Var.dismiss();
        j0Var.setContentView(null);
        this.f686c = null;
        this.f702u.removeCallbacks(this.f698q);
    }

    public final void e(int i7) {
        this.f689g = i7;
        this.f691i = true;
    }

    public final void g(int i7) {
        this.f688f = i7;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final ListView getListView() {
        return this.f686c;
    }

    public final int i() {
        if (this.f691i) {
            return this.f689g;
        }
        return 0;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final boolean isShowing() {
        return this.f706y.isShowing();
    }

    public void k(ListAdapter listAdapter) {
        a2 a2Var = this.f695n;
        if (a2Var == null) {
            this.f695n = new a2(0, this);
        } else {
            ListAdapter listAdapter2 = this.f685b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(a2Var);
            }
        }
        this.f685b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f695n);
        }
        r1 r1Var = this.f686c;
        if (r1Var != null) {
            r1Var.setAdapter(this.f685b);
        }
    }

    public r1 l(Context context, boolean z10) {
        return new r1(context, z10);
    }

    public final void m(int i7) {
        Drawable background = this.f706y.getBackground();
        if (background == null) {
            this.f687e = i7;
            return;
        }
        Rect rect = this.f703v;
        background.getPadding(rect);
        this.f687e = rect.left + rect.right + i7;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void show() {
        int i7;
        int iMakeMeasureSpec;
        int paddingBottom;
        r1 r1Var;
        r1 r1Var2 = this.f686c;
        j0 j0Var = this.f706y;
        Context context = this.f684a;
        if (r1Var2 == null) {
            r1 r1VarL = l(context, !this.f705x);
            this.f686c = r1VarL;
            r1VarL.setAdapter(this.f685b);
            this.f686c.setOnItemClickListener(this.f697p);
            this.f686c.setFocusable(true);
            this.f686c.setFocusableInTouchMode(true);
            this.f686c.setOnItemSelectedListener(new w1(0, this));
            this.f686c.setOnScrollListener(this.f700s);
            j0Var.setContentView(this.f686c);
        }
        Drawable background = j0Var.getBackground();
        Rect rect = this.f703v;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i7 = rect.bottom + i10;
            if (!this.f691i) {
                this.f689g = -i10;
            }
        } else {
            rect.setEmpty();
            i7 = 0;
        }
        int iA = x1.a(j0Var, this.f696o, this.f689g, j0Var.getInputMethodMode() == 2);
        int i11 = this.d;
        if (i11 == -1) {
            paddingBottom = iA + i7;
        } else {
            int i12 = this.f687e;
            if (i12 != -2) {
                iMakeMeasureSpec = i12 != -1 ? View.MeasureSpec.makeMeasureSpec(i12, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f686c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f686c.getPaddingBottom() + this.f686c.getPaddingTop() + i7 : 0);
        }
        boolean z10 = this.f706y.getInputMethodMode() == 2;
        androidx.core.widget.m.d(j0Var, this.f690h);
        if (j0Var.isShowing()) {
            if (this.f696o.isAttachedToWindow()) {
                int width = this.f687e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f696o.getWidth();
                }
                if (i11 == -1) {
                    i11 = z10 ? paddingBottom : -1;
                    if (z10) {
                        j0Var.setWidth(this.f687e == -1 ? -1 : 0);
                        j0Var.setHeight(0);
                    } else {
                        j0Var.setWidth(this.f687e == -1 ? -1 : 0);
                        j0Var.setHeight(-1);
                    }
                } else if (i11 == -2) {
                    i11 = paddingBottom;
                }
                j0Var.setOutsideTouchable(true);
                View view = this.f696o;
                int i13 = this.f688f;
                int i14 = this.f689g;
                if (width < 0) {
                    width = -1;
                }
                j0Var.update(view, i13, i14, width, i11 < 0 ? -1 : i11);
                return;
            }
            return;
        }
        int width2 = this.f687e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f696o.getWidth();
        }
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = paddingBottom;
        }
        j0Var.setWidth(width2);
        j0Var.setHeight(i11);
        y1.b(j0Var, true);
        j0Var.setOutsideTouchable(true);
        j0Var.setTouchInterceptor(this.f699r);
        if (this.f692k) {
            androidx.core.widget.m.c(j0Var, this.j);
        }
        y1.a(j0Var, this.f704w);
        j0Var.showAsDropDown(this.f696o, this.f688f, this.f689g, this.f693l);
        this.f686c.setSelection(-1);
        if ((!this.f705x || this.f686c.isInTouchMode()) && (r1Var = this.f686c) != null) {
            r1Var.setListSelectionHidden(true);
            r1Var.requestLayout();
        }
        if (this.f705x) {
            return;
        }
        this.f702u.post(this.f701t);
    }

    public d2(Context context, AttributeSet attributeSet, int i7, int i10) {
        Drawable drawable;
        int resourceId;
        this.d = -2;
        this.f687e = -2;
        this.f690h = 1002;
        this.f693l = 0;
        this.f694m = Integer.MAX_VALUE;
        this.f698q = new z1(this, 1);
        this.f699r = new c2(this);
        this.f700s = new b2(this);
        this.f701t = new z1(this, 0);
        this.f703v = new Rect();
        this.f684a = context;
        this.f702u = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i7, i10);
        this.f688f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f689g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f691i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        j0 j0Var = new j0(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.PopupWindow, i7, i10);
        int i11 = R$styleable.PopupWindow_overlapAnchor;
        if (typedArrayObtainStyledAttributes2.hasValue(i11)) {
            androidx.core.widget.m.c(j0Var, typedArrayObtainStyledAttributes2.getBoolean(i11, false));
        }
        int i12 = R$styleable.PopupWindow_android_popupBackground;
        if (typedArrayObtainStyledAttributes2.hasValue(i12) && (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i12, 0)) != 0) {
            drawable = pa.e.n(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes2.getDrawable(i12);
        }
        j0Var.setBackgroundDrawable(drawable);
        typedArrayObtainStyledAttributes2.recycle();
        this.f706y = j0Var;
        j0Var.setInputMethodMode(1);
    }
}
