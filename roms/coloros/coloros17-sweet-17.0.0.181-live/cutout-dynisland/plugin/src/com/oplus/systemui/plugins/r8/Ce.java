package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: loaded from: classes2.dex */
public final class Ce implements InterfaceC0598ug, AdapterView.OnItemClickListener {
    public Context b;
    public LayoutInflater c;
    public MenuC0069bg d;
    public ExpandedMenuView e;
    public InterfaceC0570tg f;
    public Be g;

    public Ce(ContextWrapper contextWrapper) {
        this.b = contextWrapper;
        this.c = LayoutInflater.from(contextWrapper);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void a(MenuC0069bg menuC0069bg, boolean z) {
        InterfaceC0570tg interfaceC0570tg = this.f;
        if (interfaceC0570tg != null) {
            interfaceC0570tg.a(menuC0069bg, z);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void c() {
        Be be = this.g;
        if (be != null) {
            be.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean e(C0180fg c0180fg) {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean g(Qm qm) {
        if (!qm.hasVisibleItems()) {
            return false;
        }
        DialogInterfaceOnKeyListenerC0097cg dialogInterfaceOnKeyListenerC0097cg = new DialogInterfaceOnKeyListenerC0097cg();
        dialogInterfaceOnKeyListenerC0097cg.b = qm;
        Context context = qm.a;
        C0108d c0108d = new C0108d(context);
        C0498r0 c0498r0 = (C0498r0) c0108d.c;
        Ce ce = new Ce(c0498r0.a);
        dialogInterfaceOnKeyListenerC0097cg.d = ce;
        ce.f = dialogInterfaceOnKeyListenerC0097cg;
        qm.b(ce, context);
        Ce ce2 = dialogInterfaceOnKeyListenerC0097cg.d;
        if (ce2.g == null) {
            ce2.g = new Be(ce2);
        }
        c0498r0.g = ce2.g;
        c0498r0.h = dialogInterfaceOnKeyListenerC0097cg;
        View view = qm.o;
        if (view != null) {
            c0498r0.e = view;
        } else {
            c0498r0.c = qm.n;
            c0498r0.d = qm.m;
        }
        c0498r0.f = dialogInterfaceOnKeyListenerC0097cg;
        DialogC0610v0 dialogC0610v0A = c0108d.a();
        dialogInterfaceOnKeyListenerC0097cg.c = dialogC0610v0A;
        dialogC0610v0A.setOnDismissListener(dialogInterfaceOnKeyListenerC0097cg);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC0097cg.c.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC0097cg.c.show();
        InterfaceC0570tg interfaceC0570tg = this.f;
        if (interfaceC0570tg == null) {
            return true;
        }
        interfaceC0570tg.e(qm);
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void i(InterfaceC0570tg interfaceC0570tg) {
        throw null;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void j(Context context, MenuC0069bg menuC0069bg) {
        if (this.b != null) {
            this.b = context;
            if (this.c == null) {
                this.c = LayoutInflater.from(context);
            }
        }
        this.d = menuC0069bg;
        Be be = this.g;
        if (be != null) {
            be.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean k(C0180fg c0180fg) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.d.q(this.g.getItem(i), this, 0);
    }
}
