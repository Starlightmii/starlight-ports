package com.oplus.systemui.plugins.r8;

import android.R;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0357lq extends AbstractC0246hq {
    public final Wg a = new Wg(16, this);
    public final C0248i0 b = new C0248i0(14, this);
    public C0162eq c;
    public final /* synthetic */ ViewPager2 d;

    public C0357lq(ViewPager2 viewPager2) {
        this.d = viewPager2;
    }

    public final void a() {
        int itemCount;
        ViewPager2 viewPager2 = this.d;
        int i = R.id.accessibilityActionPageLeft;
        Yp.c(R.id.accessibilityActionPageLeft, viewPager2);
        Yp.b(0, viewPager2);
        Yp.c(R.id.accessibilityActionPageRight, viewPager2);
        Yp.b(0, viewPager2);
        Yp.c(R.id.accessibilityActionPageUp, viewPager2);
        Yp.b(0, viewPager2);
        Yp.c(R.id.accessibilityActionPageDown, viewPager2);
        Yp.b(0, viewPager2);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.s) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        C0248i0 c0248i0 = this.b;
        Wg wg = this.a;
        if (orientation != 0) {
            if (viewPager2.e < itemCount - 1) {
                Yp.d(viewPager2, new F(null, R.id.accessibilityActionPageDown, null, null), wg);
            }
            if (viewPager2.e > 0) {
                Yp.d(viewPager2, new F(null, R.id.accessibilityActionPageUp, null, null), c0248i0);
                return;
            }
            return;
        }
        boolean z = viewPager2.h.getLayoutDirection() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.e < itemCount - 1) {
            Yp.d(viewPager2, new F(null, i2, null, null), wg);
        }
        if (viewPager2.e > 0) {
            Yp.d(viewPager2, new F(null, i, null, null), c0248i0);
        }
    }
}
