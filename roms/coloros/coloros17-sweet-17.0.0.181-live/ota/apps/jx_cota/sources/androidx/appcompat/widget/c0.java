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
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f664a;
    public j3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j3 f667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j3 f668f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f666c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f665b = f0.a();

    public c0(View view) {
        this.f664a = view;
    }

    public final void a() {
        View view = this.f664a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                if (this.f668f == null) {
                    this.f668f = new j3();
                }
                j3 j3Var = this.f668f;
                j3Var.f771a = null;
                j3Var.d = false;
                j3Var.f772b = null;
                j3Var.f773c = false;
                WeakHashMap weakHashMap = i0.o0.f6329a;
                ColorStateList colorStateListG = i0.f0.g(view);
                if (colorStateListG != null) {
                    j3Var.d = true;
                    j3Var.f771a = colorStateListG;
                }
                PorterDuff.Mode modeH = i0.f0.h(view);
                if (modeH != null) {
                    j3Var.f773c = true;
                    j3Var.f772b = modeH;
                }
                if (j3Var.d || j3Var.f773c) {
                    f0.e(background, j3Var, view.getDrawableState());
                    return;
                }
            }
            j3 j3Var2 = this.f667e;
            if (j3Var2 != null) {
                f0.e(background, j3Var2, view.getDrawableState());
                return;
            }
            j3 j3Var3 = this.d;
            if (j3Var3 != null) {
                f0.e(background, j3Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        j3 j3Var = this.f667e;
        if (j3Var != null) {
            return j3Var.f771a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        j3 j3Var = this.f667e;
        if (j3Var != null) {
            return j3Var.f772b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListF;
        View view = this.f664a;
        Context context = view.getContext();
        int[] iArr = R$styleable.ViewBackgroundHelper;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        TypedArray typedArray = l3VarF.f796b;
        View view2 = this.f664a;
        Context context2 = view2.getContext();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(view2, context2, iArr, attributeSet, l3VarF.f796b, i7, 0);
        try {
            int i10 = R$styleable.ViewBackgroundHelper_android_background;
            if (typedArray.hasValue(i10)) {
                this.f666c = typedArray.getResourceId(i10, -1);
                f0 f0Var = this.f665b;
                Context context3 = view.getContext();
                int i11 = this.f666c;
                synchronized (f0Var) {
                    colorStateListF = f0Var.f737a.f(context3, i11);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            int i12 = R$styleable.ViewBackgroundHelper_backgroundTint;
            if (typedArray.hasValue(i12)) {
                i0.f0.q(view, l3VarF.a(i12));
            }
            int i13 = R$styleable.ViewBackgroundHelper_backgroundTintMode;
            if (typedArray.hasValue(i13)) {
                i0.f0.r(view, l1.b(typedArray.getInt(i13, -1), null));
            }
            l3VarF.g();
        } catch (Throwable th) {
            l3VarF.g();
            throw th;
        }
    }

    public final void e() {
        this.f666c = -1;
        g(null);
        a();
    }

    public final void f(int i7) {
        ColorStateList colorStateListF;
        this.f666c = i7;
        f0 f0Var = this.f665b;
        if (f0Var != null) {
            Context context = this.f664a.getContext();
            synchronized (f0Var) {
                colorStateListF = f0Var.f737a.f(context, i7);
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
                this.d = new j3();
            }
            j3 j3Var = this.d;
            j3Var.f771a = colorStateList;
            j3Var.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f667e == null) {
            this.f667e = new j3();
        }
        j3 j3Var = this.f667e;
        j3Var.f771a = colorStateList;
        j3Var.d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f667e == null) {
            this.f667e = new j3();
        }
        j3 j3Var = this.f667e;
        j3Var.f772b = mode;
        j3Var.f773c = true;
        a();
    }
}
