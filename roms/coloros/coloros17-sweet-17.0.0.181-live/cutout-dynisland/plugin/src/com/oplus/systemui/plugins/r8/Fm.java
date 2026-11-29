package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.oplus.systemui.plugins.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Fm extends AbstractC0319kg implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context c;
    public final MenuC0069bg d;
    public final Yf e;
    public final boolean f;
    public final int g;
    public final int h;
    public final C0542sg i;
    public C0347lg l;
    public View m;
    public View n;
    public InterfaceC0570tg o;
    public ViewTreeObserver p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean u;
    public final D1 j = new D1(3, this);
    public final F3 k = new F3(2, this);
    public int t = 0;

    public Fm(int i, Context context, View view, MenuC0069bg menuC0069bg, boolean z) {
        this.c = context;
        this.d = menuC0069bg;
        this.f = z;
        this.e = new Yf(menuC0069bg, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.m = view;
        this.i = new C0542sg(context, null, i);
        menuC0069bg.b(this, context);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void a(MenuC0069bg menuC0069bg, boolean z) {
        if (menuC0069bg != this.d) {
            return;
        }
        dismiss();
        InterfaceC0570tg interfaceC0570tg = this.o;
        if (interfaceC0570tg != null) {
            interfaceC0570tg.a(menuC0069bg, z);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final boolean b() {
        return !this.q && this.i.z.isShowing();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void c() {
        this.r = false;
        Yf yf = this.e;
        if (yf != null) {
            yf.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final void d() {
        View view;
        if (b()) {
            return;
        }
        if (this.q || (view = this.m) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.n = view;
        C0542sg c0542sg = this.i;
        c0542sg.z.setOnDismissListener(this);
        c0542sg.q = this;
        c0542sg.y = true;
        c0542sg.z.setFocusable(true);
        View view2 = this.n;
        boolean z = this.p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.p = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.j);
        }
        view2.addOnAttachStateChangeListener(this.k);
        c0542sg.p = view2;
        c0542sg.m = this.t;
        boolean z2 = this.r;
        Context context = this.c;
        Yf yf = this.e;
        if (!z2) {
            this.s = AbstractC0319kg.m(yf, context, this.g);
            this.r = true;
        }
        c0542sg.r(this.s);
        c0542sg.z.setInputMethodMode(2);
        Rect rect = this.b;
        c0542sg.x = rect != null ? new Rect(rect) : null;
        c0542sg.d();
        C0340l9 c0340l9 = c0542sg.d;
        c0340l9.setOnKeyListener(this);
        if (this.u) {
            MenuC0069bg menuC0069bg = this.d;
            if (menuC0069bg.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0340l9, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC0069bg.m);
                }
                frameLayout.setEnabled(false);
                c0340l9.addHeaderView(frameLayout, null, false);
            }
        }
        c0542sg.q(yf);
        c0542sg.d();
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final void dismiss() {
        if (b()) {
            this.i.dismiss();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Wl
    public final C0340l9 f() {
        return this.i.d;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean g(Qm qm) {
        if (qm.hasVisibleItems()) {
            View view = this.n;
            C0403ng c0403ng = new C0403ng(this.h, this.c, view, qm, this.f);
            InterfaceC0570tg interfaceC0570tg = this.o;
            c0403ng.h = interfaceC0570tg;
            AbstractC0319kg abstractC0319kg = c0403ng.i;
            if (abstractC0319kg != null) {
                abstractC0319kg.i(interfaceC0570tg);
            }
            boolean zU = AbstractC0319kg.u(qm);
            c0403ng.g = zU;
            AbstractC0319kg abstractC0319kg2 = c0403ng.i;
            if (abstractC0319kg2 != null) {
                abstractC0319kg2.o(zU);
            }
            c0403ng.j = this.l;
            this.l = null;
            this.d.c(false);
            C0542sg c0542sg = this.i;
            int width = c0542sg.g;
            int iM = c0542sg.m();
            int i = this.t;
            View view2 = this.m;
            WeakHashMap weakHashMap = Yp.a;
            if ((Gravity.getAbsoluteGravity(i, view2.getLayoutDirection()) & 7) == 5) {
                width += this.m.getWidth();
            }
            if (!c0403ng.b()) {
                if (c0403ng.e != null) {
                    c0403ng.d(width, iM, true, true);
                }
            }
            InterfaceC0570tg interfaceC0570tg2 = this.o;
            if (interfaceC0570tg2 != null) {
                interfaceC0570tg2.e(qm);
            }
            return true;
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void i(InterfaceC0570tg interfaceC0570tg) {
        this.o = interfaceC0570tg;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void l(MenuC0069bg menuC0069bg) {
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void n(View view) {
        this.m = view;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void o(boolean z) {
        this.e.d = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.q = true;
        this.d.c(true);
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.p = this.n.getViewTreeObserver();
            }
            this.p.removeGlobalOnLayoutListener(this.j);
            this.p = null;
        }
        this.n.removeOnAttachStateChangeListener(this.k);
        C0347lg c0347lg = this.l;
        if (c0347lg != null) {
            c0347lg.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void p(int i) {
        this.t = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void q(int i) {
        this.i.g = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.l = (C0347lg) onDismissListener;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void s(boolean z) {
        this.u = z;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0319kg
    public final void t(int i) {
        this.i.i(i);
    }
}
