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
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.romupdate.R;
import defpackage.ac;
import defpackage.i9;
import defpackage.j6;
import defpackage.j9;
import defpackage.k9;
import defpackage.l9;
import defpackage.m9;
import defpackage.ng;
import defpackage.xd;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements xd {
    public final Context a;
    public ListAdapter b;
    public j6 c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public final int m;
    public k9 n;
    public View o;
    public AdapterView.OnItemClickListener p;
    public final j9 q;
    public final m9 r;
    public final l9 s;
    public final j9 t;
    public final Handler u;
    public final Rect v;
    public Rect w;
    public boolean x;
    public final PopupWindow y;

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.d = -2;
        this.e = -2;
        this.h = 1002;
        this.l = 0;
        this.m = Integer.MAX_VALUE;
        j9 j9Var = new j9(1);
        j9Var.b = this;
        VarHandle.storeStoreFence();
        this.q = j9Var;
        m9 m9Var = new m9();
        m9Var.a = this;
        VarHandle.storeStoreFence();
        this.r = m9Var;
        l9 l9Var = new l9();
        l9Var.a = this;
        VarHandle.storeStoreFence();
        this.s = l9Var;
        j9 j9Var2 = new j9(0);
        j9Var2.b = this;
        VarHandle.storeStoreFence();
        this.t = j9Var2;
        this.v = new Rect();
        this.a = context;
        this.u = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.p, i, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i, 0);
        appCompatPopupWindow.a(context, attributeSet, i);
        this.y = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }

    public j6 a(Context context, boolean z) {
        return new j6(context, z);
    }

    @Override // defpackage.xd
    public final boolean b() {
        return this.y.isShowing();
    }

    public final int c() {
        return this.f;
    }

    @Override // defpackage.xd
    public final void d() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        j6 j6Var;
        j6 j6Var2 = this.c;
        Context context = this.a;
        PopupWindow popupWindow = this.y;
        if (j6Var2 == null) {
            j6 j6VarA = a(context, !this.x);
            this.c = j6VarA;
            j6VarA.setAdapter(this.b);
            this.c.setOnItemClickListener(this.p);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            j6 j6Var3 = this.c;
            i9 i9Var = new i9(0);
            i9Var.b = this;
            VarHandle.storeStoreFence();
            j6Var3.setOnItemSelectedListener(i9Var);
            this.c.setOnScrollListener(this.s);
            popupWindow.setContentView(this.c);
        }
        Drawable background = popupWindow.getBackground();
        Rect rect = this.v;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.i) {
                this.g = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = popupWindow.getMaxAvailableHeight(this.o, this.g, popupWindow.getInputMethodMode() == 2);
        int i3 = this.d;
        if (i3 == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i4 = this.e;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA = this.c.a(iMakeMeasureSpec, maxAvailableHeight);
            paddingBottom = iA + (iA > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i : 0);
        }
        boolean z = popupWindow.getInputMethodMode() == 2;
        popupWindow.setWindowLayoutType(this.h);
        if (!popupWindow.isShowing()) {
            int width = this.e;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.o.getWidth();
            }
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = paddingBottom;
            }
            popupWindow.setWidth(width);
            popupWindow.setHeight(i3);
            popupWindow.setIsClippedToScreen(true);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setTouchInterceptor(this.r);
            if (this.k) {
                popupWindow.setOverlapAnchor(this.j);
            }
            popupWindow.setEpicenterBounds(this.w);
            popupWindow.showAsDropDown(this.o, this.f, this.g, this.l);
            this.c.setSelection(-1);
            if ((!this.x || this.c.isInTouchMode()) && (j6Var = this.c) != null) {
                j6Var.i = true;
                j6Var.requestLayout();
            }
            if (this.x) {
                return;
            }
            this.u.post(this.t);
            return;
        }
        View view = this.o;
        WeakHashMap weakHashMap = ng.a;
        if (view.isAttachedToWindow()) {
            int width2 = this.e;
            if (width2 == -1) {
                width2 = -1;
            } else if (width2 == -2) {
                width2 = this.o.getWidth();
            }
            if (i3 == -1) {
                i3 = z ? paddingBottom : -1;
                int i5 = this.e;
                if (z) {
                    popupWindow.setWidth(i5 == -1 ? -1 : 0);
                    popupWindow.setHeight(0);
                } else {
                    popupWindow.setWidth(i5 == -1 ? -1 : 0);
                    popupWindow.setHeight(-1);
                }
            } else if (i3 == -2) {
                i3 = paddingBottom;
            }
            popupWindow.setOutsideTouchable(true);
            View view2 = this.o;
            int i6 = width2;
            int i7 = this.f;
            int i8 = this.g;
            int i9 = i6 < 0 ? -1 : i6;
            if (i3 < 0) {
                i3 = -1;
            }
            popupWindow.update(view2, i7, i8, i9, i3);
        }
    }

    @Override // defpackage.xd
    public final void dismiss() {
        PopupWindow popupWindow = this.y;
        popupWindow.dismiss();
        popupWindow.setContentView(null);
        this.c = null;
        this.u.removeCallbacks(this.q);
    }

    public final Drawable e() {
        return this.y.getBackground();
    }

    public final void g(Drawable drawable) {
        this.y.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.xd
    public final j6 h() {
        return this.c;
    }

    public final void i(int i) {
        this.g = i;
        this.i = true;
    }

    public final void k(int i) {
        this.f = i;
    }

    public final int m() {
        if (this.i) {
            return this.g;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        k9 k9Var = this.n;
        if (k9Var == null) {
            this.n = new k9(this, 0);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(k9Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.n);
        }
        j6 j6Var = this.c;
        if (j6Var != null) {
            j6Var.setAdapter(this.b);
        }
    }

    public final void p(int i) {
        Drawable background = this.y.getBackground();
        if (background == null) {
            this.e = i;
            return;
        }
        Rect rect = this.v;
        background.getPadding(rect);
        this.e = rect.left + rect.right + i;
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listPopupWindowStyle);
    }
}
