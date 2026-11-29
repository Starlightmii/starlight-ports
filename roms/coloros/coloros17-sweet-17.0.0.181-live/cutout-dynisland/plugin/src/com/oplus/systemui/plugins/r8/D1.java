package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class D1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ D1(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Object obj = this.c;
        switch (this.b) {
            case 0:
                P1 p1 = (P1) obj;
                if (!p1.getInternalPopup().b()) {
                    p1.g.l(F1.b(p1), F1.a(p1));
                }
                ViewTreeObserver viewTreeObserver = p1.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    E1.a(viewTreeObserver, this);
                }
                break;
            case 1:
                L1 l1 = (L1) obj;
                P1 p2 = l1.E;
                l1.getClass();
                WeakHashMap weakHashMap = Yp.a;
                if (p2.isAttachedToWindow() && p2.getGlobalVisibleRect(l1.C)) {
                    l1.s();
                    l1.d();
                } else {
                    l1.dismiss();
                }
                break;
            case 2:
                T5 t5 = (T5) obj;
                if (t5.b()) {
                    ArrayList arrayList = t5.i;
                    if (arrayList.size() > 0) {
                        int i = 0;
                        if (!((S5) arrayList.get(0)).a.y) {
                            View view = t5.p;
                            if (view != null && view.isShown()) {
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj2 = arrayList.get(i);
                                    i++;
                                    ((S5) obj2).a.d();
                                }
                            } else {
                                t5.dismiss();
                            }
                        }
                    }
                }
                break;
            default:
                Fm fm = (Fm) obj;
                if (fm.b()) {
                    C0542sg c0542sg = fm.i;
                    if (!c0542sg.y) {
                        View view2 = fm.n;
                        if (view2 != null && view2.isShown()) {
                            c0542sg.d();
                        } else {
                            fm.dismiss();
                        }
                    }
                }
                break;
        }
    }
}
