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
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class d2 implements ShowableListMenu {
    public final Handler A;
    public final Rect B;
    public Rect C;
    public boolean D;
    public final h0 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f728b;
    public r1 c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f734j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f735p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f736r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f737s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a2 f738t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f739u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AdapterView.OnItemClickListener f740v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final z1 f741w;
    public final c2 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b2 f742y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z1 f743z;

    public d2(Context context) {
        this(context, null, R$attr.listPopupWindowStyle, 0);
    }

    public final int a() {
        return this.f730f;
    }

    public final Drawable b() {
        return this.E.getBackground();
    }

    public final void d(Drawable drawable) {
        this.E.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void dismiss() {
        h0 h0Var = this.E;
        h0Var.dismiss();
        h0Var.setContentView(null);
        this.c = null;
        this.A.removeCallbacks(this.f741w);
    }

    public final void e(int i9) {
        this.f731g = i9;
        this.f733i = true;
    }

    public final void g(int i9) {
        this.f730f = i9;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final ListView getListView() {
        return this.c;
    }

    public final int i() {
        if (this.f733i) {
            return this.f731g;
        }
        return 0;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final boolean isShowing() {
        return this.E.isShowing();
    }

    public void k(ListAdapter listAdapter) {
        a2 a2Var = this.f738t;
        if (a2Var == null) {
            this.f738t = new a2(this, 0);
        } else {
            ListAdapter listAdapter2 = this.f728b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(a2Var);
            }
        }
        this.f728b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f738t);
        }
        r1 r1Var = this.c;
        if (r1Var != null) {
            r1Var.setAdapter(this.f728b);
        }
    }

    public r1 l(Context context, boolean z10) {
        return new r1(context, z10);
    }

    public final void m(int i9) {
        Drawable background = this.E.getBackground();
        if (background == null) {
            this.f729e = i9;
            return;
        }
        Rect rect = this.B;
        background.getPadding(rect);
        this.f729e = rect.left + rect.right + i9;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public final void show() {
        int i9;
        int iMakeMeasureSpec;
        int paddingBottom;
        r1 r1Var;
        r1 r1Var2 = this.c;
        h0 h0Var = this.E;
        Context context = this.f727a;
        if (r1Var2 == null) {
            r1 r1VarL = l(context, !this.D);
            this.c = r1VarL;
            r1VarL.setAdapter(this.f728b);
            this.c.setOnItemClickListener(this.f740v);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new w1(this, 0));
            this.c.setOnScrollListener(this.f742y);
            h0Var.setContentView(this.c);
        }
        Drawable background = h0Var.getBackground();
        Rect rect = this.B;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i9 = rect.bottom + i10;
            if (!this.f733i) {
                this.f731g = -i10;
            }
        } else {
            rect.setEmpty();
            i9 = 0;
        }
        int iA = x1.a(h0Var, this.f739u, this.f731g, h0Var.getInputMethodMode() == 2);
        int i11 = this.d;
        if (i11 == -1) {
            paddingBottom = iA + i9;
        } else {
            int i12 = this.f729e;
            if (i12 != -2) {
                iMakeMeasureSpec = i12 != -1 ? View.MeasureSpec.makeMeasureSpec(i12, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i9 : 0);
        }
        boolean z10 = this.E.getInputMethodMode() == 2;
        androidx.core.widget.o.d(h0Var, this.f732h);
        if (h0Var.isShowing()) {
            View view = this.f739u;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            if (androidx.core.view.h0.b(view)) {
                int width = this.f729e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f739u.getWidth();
                }
                if (i11 == -1) {
                    i11 = z10 ? paddingBottom : -1;
                    if (z10) {
                        h0Var.setWidth(this.f729e == -1 ? -1 : 0);
                        h0Var.setHeight(0);
                    } else {
                        h0Var.setWidth(this.f729e == -1 ? -1 : 0);
                        h0Var.setHeight(-1);
                    }
                } else if (i11 == -2) {
                    i11 = paddingBottom;
                }
                h0Var.setOutsideTouchable(true);
                h0Var.update(this.f739u, this.f730f, this.f731g, width < 0 ? -1 : width, i11 < 0 ? -1 : i11);
                return;
            }
            return;
        }
        int width2 = this.f729e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f739u.getWidth();
        }
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = paddingBottom;
        }
        h0Var.setWidth(width2);
        h0Var.setHeight(i11);
        y1.b(h0Var, true);
        h0Var.setOutsideTouchable(true);
        h0Var.setTouchInterceptor(this.x);
        if (this.f735p) {
            androidx.core.widget.o.c(h0Var, this.f734j);
        }
        y1.a(h0Var, this.C);
        androidx.core.widget.n.a(h0Var, this.f739u, this.f730f, this.f731g, this.f736r);
        this.c.setSelection(-1);
        if ((!this.D || this.c.isInTouchMode()) && (r1Var = this.c) != null) {
            r1Var.setListSelectionHidden(true);
            r1Var.requestLayout();
        }
        if (this.D) {
            return;
        }
        this.A.post(this.f743z);
    }

    public d2(Context context, AttributeSet attributeSet, int i9, int i10) {
        Drawable drawable;
        int resourceId;
        this.d = -2;
        this.f729e = -2;
        this.f732h = 1002;
        this.f736r = 0;
        this.f737s = CborTagType.MAX_VALUE;
        this.f741w = new z1(this, 1);
        this.x = new c2(this);
        this.f742y = new b2(this);
        this.f743z = new z1(this, 0);
        this.B = new Rect();
        this.f727a = context;
        this.A = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i9, i10);
        this.f730f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f731g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f733i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        h0 h0Var = new h0(context, attributeSet, i9, i10);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.PopupWindow, i9, i10);
        int i11 = R$styleable.PopupWindow_overlapAnchor;
        if (typedArrayObtainStyledAttributes2.hasValue(i11)) {
            androidx.core.widget.o.c(h0Var, typedArrayObtainStyledAttributes2.getBoolean(i11, false));
        }
        int i12 = R$styleable.PopupWindow_android_popupBackground;
        if (typedArrayObtainStyledAttributes2.hasValue(i12) && (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i12, 0)) != 0) {
            drawable = hg.c.s(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes2.getDrawable(i12);
        }
        h0Var.setBackgroundDrawable(drawable);
        typedArrayObtainStyledAttributes2.recycle();
        this.E = h0Var;
        h0Var.setInputMethodMode(1);
    }
}
