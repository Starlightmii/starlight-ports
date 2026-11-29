package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.oplus.systemui.plugins.R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0403ng {
    public final Context a;
    public final MenuC0069bg b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public InterfaceC0570tg h;
    public AbstractC0319kg i;
    public C0347lg j;
    public int f = 8388611;
    public final C0347lg k = new C0347lg(this);

    public C0403ng(int i, Context context, View view, MenuC0069bg menuC0069bg, boolean z) {
        this.a = context;
        this.b = menuC0069bg;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final AbstractC0319kg a() {
        AbstractC0319kg fm;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            AbstractC0375mg.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                fm = new T5(context, this.e, this.d, this.c);
            } else {
                View view = this.e;
                Context context2 = this.a;
                boolean z = this.c;
                fm = new Fm(this.d, context2, view, this.b, z);
            }
            fm.l(this.b);
            fm.r(this.k);
            fm.n(this.e);
            fm.i(this.h);
            fm.o(this.g);
            fm.p(this.f);
            this.i = fm;
        }
        return this.i;
    }

    public final boolean b() {
        AbstractC0319kg abstractC0319kg = this.i;
        return abstractC0319kg != null && abstractC0319kg.b();
    }

    public void c() {
        this.i = null;
        C0347lg c0347lg = this.j;
        if (c0347lg != null) {
            c0347lg.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        AbstractC0319kg abstractC0319kgA = a();
        abstractC0319kgA.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = Yp.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            abstractC0319kgA.q(i);
            abstractC0319kgA.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC0319kgA.b = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        abstractC0319kgA.d();
    }
}
