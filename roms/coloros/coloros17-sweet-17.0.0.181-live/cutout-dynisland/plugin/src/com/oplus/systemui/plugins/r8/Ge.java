package com.oplus.systemui.plugins.r8;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Ge implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Je c;

    public /* synthetic */ Ge(Je je, int i) {
        this.b = i;
        this.c = je;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Je je = this.c;
        switch (this.b) {
            case 0:
                C0340l9 c0340l9 = je.d;
                if (c0340l9 != null) {
                    c0340l9.setListSelectionHidden(true);
                    c0340l9.requestLayout();
                }
                break;
            default:
                C0340l9 c0340l10 = je.d;
                if (c0340l10 != null) {
                    WeakHashMap weakHashMap = Yp.a;
                    if (c0340l10.isAttachedToWindow() && je.d.getCount() > je.d.getChildCount() && je.d.getChildCount() <= je.n) {
                        je.z.setInputMethodMode(2);
                        je.d();
                        break;
                    }
                }
                break;
        }
    }
}
