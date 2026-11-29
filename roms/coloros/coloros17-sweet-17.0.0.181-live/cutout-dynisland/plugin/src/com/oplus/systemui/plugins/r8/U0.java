package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class U0 {
    public final View a;
    public Gn d;
    public Gn e;
    public Gn f;
    public int c = -1;
    public final C0416o1 b = C0416o1.a();

    public U0(View view) {
        this.a = view;
    }

    public final void a() {
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                if (this.f == null) {
                    this.f = new Gn();
                }
                Gn gn = this.f;
                gn.a = null;
                gn.d = false;
                gn.b = null;
                gn.c = false;
                WeakHashMap weakHashMap = Yp.a;
                ColorStateList colorStateListG = Qp.g(view);
                if (colorStateListG != null) {
                    gn.d = true;
                    gn.a = colorStateListG;
                }
                PorterDuff.Mode modeH = Qp.h(view);
                if (modeH != null) {
                    gn.c = true;
                    gn.b = modeH;
                }
                if (gn.d || gn.c) {
                    C0416o1.d(background, gn, view.getDrawableState());
                    return;
                }
            }
            Gn gn2 = this.e;
            if (gn2 != null) {
                C0416o1.d(background, gn2, view.getDrawableState());
                return;
            }
            Gn gn3 = this.d;
            if (gn3 != null) {
                C0416o1.d(background, gn3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        Gn gn = this.e;
        if (gn != null) {
            return gn.a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        Gn gn = this.e;
        if (gn != null) {
            return gn.b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListF;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = AbstractC0239hj.A;
        C0222h2 c0222h2L = C0222h2.l(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        View view2 = this.a;
        Context context2 = view2.getContext();
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(view2, context2, iArr, attributeSet, (TypedArray) c0222h2L.b, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                C0416o1 c0416o1 = this.b;
                Context context3 = view.getContext();
                int i2 = this.c;
                synchronized (c0416o1) {
                    colorStateListF = c0416o1.a.f(context3, i2);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                Qp.q(view, c0222h2L.f(1));
            }
            if (typedArray.hasValue(2)) {
                Qp.r(view, AbstractC0173f9.b(typedArray.getInt(2, -1), null));
            }
            c0222h2L.n();
        } catch (Throwable th) {
            c0222h2L.n();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i) {
        ColorStateList colorStateListF;
        this.c = i;
        C0416o1 c0416o1 = this.b;
        if (c0416o1 != null) {
            Context context = this.a.getContext();
            synchronized (c0416o1) {
                colorStateListF = c0416o1.a.f(context, i);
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
                this.d = new Gn();
            }
            Gn gn = this.d;
            gn.a = colorStateList;
            gn.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new Gn();
        }
        Gn gn = this.e;
        gn.a = colorStateList;
        gn.d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new Gn();
        }
        Gn gn = this.e;
        gn.b = mode;
        gn.c = true;
        a();
    }
}
