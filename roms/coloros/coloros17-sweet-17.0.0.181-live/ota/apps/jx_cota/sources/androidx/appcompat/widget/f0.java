package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f735b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f0 f736c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j2 f737a;

    public static synchronized f0 a() {
        try {
            if (f736c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f736c;
    }

    public static synchronized PorterDuffColorFilter c(int i7, PorterDuff.Mode mode) {
        return j2.e(i7, mode);
    }

    public static synchronized void d() {
        if (f736c == null) {
            f0 f0Var = new f0();
            f736c = f0Var;
            f0Var.f737a = j2.b();
            j2 j2Var = f736c.f737a;
            e0 e0Var = new e0();
            synchronized (j2Var) {
                j2Var.f770e = e0Var;
            }
        }
    }

    public static void e(Drawable drawable, j3 j3Var, int[] iArr) {
        PorterDuff.Mode mode = j2.f764f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = j3Var.d;
        if (!z10 && !j3Var.f773c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z10 ? j3Var.f771a : null;
        PorterDuff.Mode mode2 = j3Var.f773c ? j3Var.f772b : j2.f764f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = j2.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i7) {
        return this.f737a.c(context, i7);
    }
}
