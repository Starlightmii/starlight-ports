package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f689a;
    public l3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l3 f691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l3 f692f;
    public int c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f690b = d0.a();

    public a0(View view) {
        this.f689a = view;
    }

    public final void a() {
        View view = this.f689a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                if (this.f692f == null) {
                    this.f692f = new l3();
                }
                l3 l3Var = this.f692f;
                l3Var.c = null;
                l3Var.f808b = false;
                l3Var.d = null;
                l3Var.f807a = false;
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                ColorStateList colorStateListG = androidx.core.view.k0.g(view);
                if (colorStateListG != null) {
                    l3Var.f808b = true;
                    l3Var.c = colorStateListG;
                }
                PorterDuff.Mode modeH = androidx.core.view.k0.h(view);
                if (modeH != null) {
                    l3Var.f807a = true;
                    l3Var.d = modeH;
                }
                if (l3Var.f808b || l3Var.f807a) {
                    d0.e(background, l3Var, view.getDrawableState());
                    return;
                }
            }
            l3 l3Var2 = this.f691e;
            if (l3Var2 != null) {
                d0.e(background, l3Var2, view.getDrawableState());
                return;
            }
            l3 l3Var3 = this.d;
            if (l3Var3 != null) {
                d0.e(background, l3Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        l3 l3Var = this.f691e;
        if (l3Var != null) {
            return (ColorStateList) l3Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        l3 l3Var = this.f691e;
        if (l3Var != null) {
            return (PorterDuff.Mode) l3Var.d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i9) {
        ColorStateList colorStateListF;
        View view = this.f689a;
        Context context = view.getContext();
        int[] iArr = R$styleable.ViewBackgroundHelper;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        TypedArray typedArray = n3VarF.f820b;
        View view2 = this.f689a;
        Context context2 = view2.getContext();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(view2, context2, iArr, attributeSet, n3VarF.f820b, i9, 0);
        try {
            int i10 = R$styleable.ViewBackgroundHelper_android_background;
            if (typedArray.hasValue(i10)) {
                this.c = typedArray.getResourceId(i10, -1);
                d0 d0Var = this.f690b;
                Context context3 = view.getContext();
                int i11 = this.c;
                synchronized (d0Var) {
                    colorStateListF = d0Var.f726a.f(i11, context3);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            int i12 = R$styleable.ViewBackgroundHelper_backgroundTint;
            if (typedArray.hasValue(i12)) {
                androidx.core.view.k0.q(view, n3VarF.a(i12));
            }
            int i13 = R$styleable.ViewBackgroundHelper_backgroundTintMode;
            if (typedArray.hasValue(i13)) {
                androidx.core.view.k0.r(view, l1.b(typedArray.getInt(i13, -1), null));
            }
            n3VarF.g();
        } catch (Throwable th) {
            n3VarF.g();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i9) {
        ColorStateList colorStateListF;
        this.c = i9;
        d0 d0Var = this.f690b;
        if (d0Var != null) {
            Context context = this.f689a.getContext();
            synchronized (d0Var) {
                colorStateListF = d0Var.f726a.f(i9, context);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new l3();
            }
            l3 l3Var = this.d;
            l3Var.c = colorStateList;
            l3Var.f808b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f691e == null) {
            this.f691e = new l3();
        }
        l3 l3Var = this.f691e;
        l3Var.c = colorStateList;
        l3Var.f808b = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f691e == null) {
            this.f691e = new l3();
        }
        l3 l3Var = this.f691e;
        l3Var.d = mode;
        l3Var.f807a = true;
        a();
    }
}
