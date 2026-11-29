package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class Mn implements InterfaceC0598ug {
    public MenuC0069bg b;
    public C0180fg c;
    public final /* synthetic */ Toolbar d;

    public Mn(Toolbar toolbar) {
        this.d = toolbar;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void a(MenuC0069bg menuC0069bg, boolean z) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void c() {
        if (this.c != null) {
            MenuC0069bg menuC0069bg = this.b;
            if (menuC0069bg != null) {
                int size = menuC0069bg.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.b.getItem(i) == this.c) {
                        return;
                    }
                }
            }
            e(this.c);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean e(C0180fg c0180fg) {
        Toolbar toolbar = this.d;
        KeyEvent.Callback callback = toolbar.j;
        if (callback instanceof F6) {
            ((F6) callback).d();
        }
        toolbar.removeView(toolbar.j);
        toolbar.removeView(toolbar.i);
        toolbar.j = null;
        ArrayList arrayList = toolbar.F;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.c = null;
        toolbar.requestLayout();
        c0180fg.C = false;
        c0180fg.n.p(false);
        toolbar.s();
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean g(Qm qm) {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final void j(Context context, MenuC0069bg menuC0069bg) {
        C0180fg c0180fg;
        MenuC0069bg menuC0069bg2 = this.b;
        if (menuC0069bg2 != null && (c0180fg = this.c) != null) {
            menuC0069bg2.d(c0180fg);
        }
        this.b = menuC0069bg;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0598ug
    public final boolean k(C0180fg c0180fg) {
        Toolbar toolbar = this.d;
        toolbar.c();
        ViewParent parent = toolbar.i.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.i);
            }
            toolbar.addView(toolbar.i);
        }
        View actionView = c0180fg.getActionView();
        toolbar.j = actionView;
        this.c = c0180fg;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.j);
            }
            Nn nnH = Toolbar.h();
            nnH.a = (toolbar.o & 112) | 8388611;
            nnH.b = 2;
            toolbar.j.setLayoutParams(nnH);
            toolbar.addView(toolbar.j);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((Nn) childAt.getLayoutParams()).b != 2 && childAt != toolbar.b) {
                toolbar.removeViewAt(childCount);
                toolbar.F.add(childAt);
            }
        }
        toolbar.requestLayout();
        c0180fg.C = true;
        c0180fg.n.p(false);
        KeyEvent.Callback callback = toolbar.j;
        if (callback instanceof F6) {
            ((F6) callback).a();
        }
        toolbar.s();
        return true;
    }
}
