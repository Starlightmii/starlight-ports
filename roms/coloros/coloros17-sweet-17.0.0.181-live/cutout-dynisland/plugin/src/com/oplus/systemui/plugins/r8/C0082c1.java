package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0082c1 extends Hc {
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public /* synthetic */ C0082c1(int i, Object obj) {
        this.k = i;
        this.l = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public final void a() {
        Object obj = this.l;
        switch (this.k) {
            case 0:
                LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = ((RunnableC0026a1) obj).c;
                layoutInflaterFactory2C0332l1.o.setAlpha(1.0f);
                layoutInflaterFactory2C0332l1.r.d(null);
                layoutInflaterFactory2C0332l1.r = null;
                break;
            case 1:
                LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l2 = (LayoutInflaterFactory2C0332l1) obj;
                layoutInflaterFactory2C0332l2.o.setAlpha(1.0f);
                layoutInflaterFactory2C0332l2.r.d(null);
                layoutInflaterFactory2C0332l2.r = null;
                break;
            default:
                C0667x1 c0667x1 = (C0667x1) obj;
                ((LayoutInflaterFactory2C0332l1) c0667x1.d).o.setVisibility(8);
                LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l3 = (LayoutInflaterFactory2C0332l1) c0667x1.d;
                PopupWindow popupWindow = layoutInflaterFactory2C0332l3.p;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C0332l3.o.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0332l3.o.getParent();
                    WeakHashMap weakHashMap = Yp.a;
                    Op.c(view);
                }
                layoutInflaterFactory2C0332l3.o.e();
                layoutInflaterFactory2C0332l3.r.d(null);
                layoutInflaterFactory2C0332l3.r = null;
                ViewGroup viewGroup = layoutInflaterFactory2C0332l3.u;
                WeakHashMap weakHashMap2 = Yp.a;
                Op.c(viewGroup);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Hc, com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void c() {
        Object obj = this.l;
        switch (this.k) {
            case 0:
                ((RunnableC0026a1) obj).c.o.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) obj;
                layoutInflaterFactory2C0332l1.o.setVisibility(0);
                if (layoutInflaterFactory2C0332l1.o.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C0332l1.o.getParent();
                    WeakHashMap weakHashMap = Yp.a;
                    Op.c(view);
                }
                break;
        }
    }
}
