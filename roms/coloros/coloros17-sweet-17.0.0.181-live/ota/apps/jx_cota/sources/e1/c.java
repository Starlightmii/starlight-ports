package e1;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerTitleStrip;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes.dex */
public final class c extends DataSetObserver implements i, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PagerTitleStrip f5540a;

    public c(PagerTitleStrip pagerTitleStrip) {
        this.f5540a = pagerTitleStrip;
    }

    @Override // e1.i
    public final void a(int i7) {
    }

    @Override // e1.i
    public final void b(float f2, int i7) {
        if (f2 > 0.5f) {
            i7++;
        }
        this.f5540a.c(i7, f2, false);
    }

    @Override // e1.h
    public final void c(ViewPager viewPager) {
        this.f5540a.a();
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        PagerTitleStrip pagerTitleStrip = this.f5540a;
        int currentItem = pagerTitleStrip.f2229a.getCurrentItem();
        pagerTitleStrip.f2229a.getAdapter();
        pagerTitleStrip.b(currentItem);
        float f2 = pagerTitleStrip.f2233f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        pagerTitleStrip.c(pagerTitleStrip.f2229a.getCurrentItem(), f2, true);
    }
}
