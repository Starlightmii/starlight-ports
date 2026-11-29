package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f725b = PorterDuff.Mode.SRC_IN;
    public static d0 c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k2 f726a;

    public static synchronized d0 a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i9, PorterDuff.Mode mode) {
        return k2.e(i9, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            d0 d0Var = new d0();
            c = d0Var;
            d0Var.f726a = k2.b();
            k2 k2Var = c.f726a;
            c0 c0Var = new c0(0);
            synchronized (k2Var) {
                k2Var.f803e = c0Var;
            }
        }
    }

    public static void e(Drawable drawable, l3 l3Var, int[] iArr) {
        PorterDuff.Mode mode = k2.f798f;
        int[] state = drawable.getState();
        Rect rect = l1.f806a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = l3Var.f808b;
        if (!z10 && !l3Var.f807a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z10 ? (ColorStateList) l3Var.c : null;
        PorterDuff.Mode mode2 = l3Var.f807a ? (PorterDuff.Mode) l3Var.d : k2.f798f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = k2.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i9) {
        return this.f726a.c(context, i9);
    }
}
