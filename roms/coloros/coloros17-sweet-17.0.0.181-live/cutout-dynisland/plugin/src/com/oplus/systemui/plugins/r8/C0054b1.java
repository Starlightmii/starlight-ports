package com.oplus.systemui.plugins.r8;

import android.view.Window;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0054b1 implements InterfaceC0460ph, InterfaceC0570tg {
    public final /* synthetic */ LayoutInflaterFactory2C0332l1 b;

    public /* synthetic */ C0054b1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1) {
        this.b = layoutInflaterFactory2C0332l1;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public void a(MenuC0069bg menuC0069bg, boolean z) {
        C0304k1 c0304k1;
        MenuC0069bg menuC0069bgK = menuC0069bg.k();
        int i = 0;
        boolean z2 = menuC0069bgK != menuC0069bg;
        if (z2) {
            menuC0069bg = menuC0069bgK;
        }
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.b;
        C0304k1[] c0304k1Arr = layoutInflaterFactory2C0332l1.F;
        int length = c0304k1Arr != null ? c0304k1Arr.length : 0;
        while (true) {
            if (i < length) {
                c0304k1 = c0304k1Arr[i];
                if (c0304k1 != null && c0304k1.h == menuC0069bg) {
                    break;
                } else {
                    i++;
                }
            } else {
                c0304k1 = null;
                break;
            }
        }
        if (c0304k1 != null) {
            if (!z2) {
                layoutInflaterFactory2C0332l1.j(c0304k1, z);
            } else {
                layoutInflaterFactory2C0332l1.h(c0304k1.a, c0304k1, menuC0069bgK);
                layoutInflaterFactory2C0332l1.j(c0304k1, true);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public boolean e(MenuC0069bg menuC0069bg) {
        Window.Callback callback;
        if (menuC0069bg != menuC0069bg.k()) {
            return true;
        }
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.b;
        if (!layoutInflaterFactory2C0332l1.z || (callback = layoutInflaterFactory2C0332l1.g.getCallback()) == null || layoutInflaterFactory2C0332l1.K) {
            return true;
        }
        callback.onMenuOpened(108, menuC0069bg);
        return true;
    }
}
