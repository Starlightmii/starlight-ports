package com.oplus.systemui.plugins.r8;

import android.view.View;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0413nq extends PagerSnapHelper {
    public final /* synthetic */ ViewPager2 a;

    public C0413nq(ViewPager2 viewPager2) {
        this.a = viewPager2;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        Object obj = this.a.o.c;
        return super.findSnapView(layoutManager);
    }
}
