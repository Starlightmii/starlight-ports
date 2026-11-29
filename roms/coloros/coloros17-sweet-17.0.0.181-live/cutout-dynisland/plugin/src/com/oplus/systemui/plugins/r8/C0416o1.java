package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0416o1 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static C0416o1 c;
    public Oj a;

    public static synchronized C0416o1 a() {
        try {
            if (c == null) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized void c() {
        if (c == null) {
            C0416o1 c0416o1 = new C0416o1();
            c = c0416o1;
            c0416o1.a = Oj.b();
            Oj oj = c.a;
            C0388n1 c0388n1 = new C0388n1();
            synchronized (oj) {
                oj.e = c0388n1;
            }
        }
    }

    public static void d(Drawable drawable, Gn gn, int[] iArr) {
        PorterDuff.Mode mode = Oj.f;
        int[] state = drawable.getState();
        Rect rect = AbstractC0173f9.a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = gn.d;
        if (!z && !gn.c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z ? gn.a : null;
        PorterDuff.Mode mode2 = gn.c ? gn.b : Oj.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = Oj.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.c(context, i);
    }
}
