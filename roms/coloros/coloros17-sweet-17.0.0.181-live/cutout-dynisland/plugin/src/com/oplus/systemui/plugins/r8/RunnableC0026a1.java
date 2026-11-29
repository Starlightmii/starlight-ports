package com.oplus.systemui.plugins.r8;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0026a1 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ LayoutInflaterFactory2C0332l1 c;

    public /* synthetic */ RunnableC0026a1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1, int i) {
        this.b = i;
        this.c = layoutInflaterFactory2C0332l1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ViewGroup viewGroup;
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.c;
        switch (this.b) {
            case 0:
                if ((layoutInflaterFactory2C0332l1.T & 1) != 0) {
                    layoutInflaterFactory2C0332l1.l(0);
                }
                if ((layoutInflaterFactory2C0332l1.T & 4096) != 0) {
                    layoutInflaterFactory2C0332l1.l(108);
                }
                layoutInflaterFactory2C0332l1.S = false;
                layoutInflaterFactory2C0332l1.T = 0;
                break;
            default:
                layoutInflaterFactory2C0332l1.p.showAtLocation(layoutInflaterFactory2C0332l1.o, 55, 0, 0);
                C0524rq c0524rq = layoutInflaterFactory2C0332l1.r;
                if (c0524rq != null) {
                    c0524rq.b();
                }
                if (layoutInflaterFactory2C0332l1.t && (viewGroup = layoutInflaterFactory2C0332l1.u) != null) {
                    WeakHashMap weakHashMap = Yp.a;
                    z = viewGroup.isLaidOut();
                }
                if (!z) {
                    layoutInflaterFactory2C0332l1.o.setAlpha(1.0f);
                    layoutInflaterFactory2C0332l1.o.setVisibility(0);
                } else {
                    layoutInflaterFactory2C0332l1.o.setAlpha(0.0f);
                    C0524rq c0524rqA = Yp.a(layoutInflaterFactory2C0332l1.o);
                    c0524rqA.a(1.0f);
                    layoutInflaterFactory2C0332l1.r = c0524rqA;
                    c0524rqA.d(new C0082c1(0, this));
                }
                break;
        }
    }
}
