package com.oplus.systemui.plugins.r8;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0162eq extends AbstractC0273iq {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0162eq(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0273iq, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        switch (this.a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.b;
                viewPager2.f = true;
                viewPager2.m.l = true;
                break;
            default:
                ((C0357lq) this.b).a();
                break;
        }
    }
}
