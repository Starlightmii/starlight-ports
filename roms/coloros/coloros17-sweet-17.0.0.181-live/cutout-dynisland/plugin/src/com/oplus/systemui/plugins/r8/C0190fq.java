package com.oplus.systemui.plugins.r8;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0190fq extends AbstractC0329kq {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewPager2 b;

    public /* synthetic */ C0190fq(ViewPager2 viewPager2, int i) {
        this.a = i;
        this.b = viewPager2;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public void a(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b.d();
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void c(int i) {
        switch (this.a) {
            case 0:
                ViewPager2 viewPager2 = this.b;
                if (viewPager2.e != i) {
                    viewPager2.e = i;
                    viewPager2.u.a();
                }
                break;
            default:
                ViewPager2 viewPager3 = this.b;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.k.requestFocus(2);
                }
                break;
        }
    }
}
