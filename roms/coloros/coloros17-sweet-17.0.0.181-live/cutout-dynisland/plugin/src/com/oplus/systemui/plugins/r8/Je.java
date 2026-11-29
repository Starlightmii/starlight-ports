package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import java.util.WeakHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Je implements Wl {
    public final Context b;
    public ListAdapter c;
    public C0340l9 d;
    public int g;
    public int h;
    public boolean j;
    public boolean k;
    public boolean l;
    public C0283j8 o;
    public View p;
    public AdapterView.OnItemClickListener q;
    public final Handler v;
    public Rect x;
    public boolean y;
    public final C0639w1 z;
    public final int e = -2;
    public int f = -2;
    public final int i = 1002;
    public int m = 0;
    public final int n = IntCompanionObject.MAX_VALUE;
    public final Ge r = new Ge(this, 1);
    public final Ie s = new Ie(this);
    public final He t = new He(this);
    public final Ge u = new Ge(this, 0);
    public final Rect w = new Rect();

    public Je(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.b = context;
        this.v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0239hj.o, i, 0);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0639w1 c0639w1 = new C0639w1(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0239hj.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            AbstractC0572ti.c(c0639w1, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c0639w1.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : fr.u(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.z = c0639w1;
        c0639w1.setInputMethodMode(1);
    }

    public C0340l9 a(Context context, boolean z) {
        return new C0340l9(context, z);
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final boolean b() {
        return this.z.isShowing();
    }

    public final int c() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final void d() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        C0340l9 c0340l9;
        C0340l9 c0340l10 = this.d;
        C0639w1 c0639w1 = this.z;
        Context context = this.b;
        if (c0340l10 == null) {
            C0340l9 c0340l9A = a(context, !this.y);
            this.d = c0340l9A;
            c0340l9A.setAdapter(this.c);
            this.d.setOnItemClickListener(this.q);
            this.d.setFocusable(true);
            this.d.setFocusableInTouchMode(true);
            this.d.setOnItemSelectedListener(new De(0, this));
            this.d.setOnScrollListener(this.t);
            c0639w1.setContentView(this.d);
        }
        Drawable background = c0639w1.getBackground();
        Rect rect = this.w;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.j) {
                this.h = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = Ee.a(c0639w1, this.p, this.h, c0639w1.getInputMethodMode() == 2);
        int i3 = this.e;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.f;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.d.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.d.getPaddingBottom() + this.d.getPaddingTop() + i : 0);
        }
        boolean z = this.z.getInputMethodMode() == 2;
        AbstractC0572ti.d(c0639w1, this.i);
        if (c0639w1.isShowing()) {
            View view = this.p;
            WeakHashMap weakHashMap = Yp.a;
            if (view.isAttachedToWindow()) {
                int width = this.f;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.p.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    if (z) {
                        c0639w1.setWidth(this.f == -1 ? -1 : 0);
                        c0639w1.setHeight(0);
                    } else {
                        c0639w1.setWidth(this.f == -1 ? -1 : 0);
                        c0639w1.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                c0639w1.setOutsideTouchable(true);
                int i5 = width;
                c0639w1.update(this.p, this.g, this.h, i5 < 0 ? -1 : i5, i3 < 0 ? -1 : i3);
                return;
            }
            return;
        }
        int width2 = this.f;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.p.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        c0639w1.setWidth(width2);
        c0639w1.setHeight(i3);
        Fe.b(c0639w1, true);
        c0639w1.setOutsideTouchable(true);
        c0639w1.setTouchInterceptor(this.s);
        if (this.l) {
            AbstractC0572ti.c(c0639w1, this.k);
        }
        Fe.a(c0639w1, this.x);
        c0639w1.showAsDropDown(this.p, this.g, this.h, this.m);
        this.d.setSelection(-1);
        if ((!this.y || this.d.isInTouchMode()) && (c0340l9 = this.d) != null) {
            c0340l9.setListSelectionHidden(true);
            c0340l9.requestLayout();
        }
        if (this.y) {
            return;
        }
        this.v.post(this.u);
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final void dismiss() {
        C0639w1 c0639w1 = this.z;
        c0639w1.dismiss();
        c0639w1.setContentView(null);
        this.d = null;
        this.v.removeCallbacks(this.r);
    }

    public final Drawable e() {
        return this.z.getBackground();
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final C0340l9 f() {
        return this.d;
    }

    public final void h(Drawable drawable) {
        this.z.setBackgroundDrawable(drawable);
    }

    public final void i(int i) {
        this.h = i;
        this.j = true;
    }

    public final void k(int i) {
        this.g = i;
    }

    public final int m() {
        if (this.j) {
            return this.h;
        }
        return 0;
    }

    public void q(ListAdapter listAdapter) {
        C0283j8 c0283j8 = this.o;
        if (c0283j8 == null) {
            this.o = new C0283j8(1, this);
        } else {
            ListAdapter listAdapter2 = this.c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c0283j8);
            }
        }
        this.c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.o);
        }
        C0340l9 c0340l9 = this.d;
        if (c0340l9 != null) {
            c0340l9.setAdapter(this.c);
        }
    }

    public final void r(int i) {
        Drawable background = this.z.getBackground();
        if (background == null) {
            this.f = i;
            return;
        }
        Rect rect = this.w;
        background.getPadding(rect);
        this.f = rect.left + rect.right + i;
    }
}
