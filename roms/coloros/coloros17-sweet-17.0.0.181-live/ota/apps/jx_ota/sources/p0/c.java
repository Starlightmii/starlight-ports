package p0;

import android.database.DataSetObserver;
import androidx.viewpager.widget.PagerTitleStrip;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes.dex */
public final class c extends DataSetObserver implements i, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PagerTitleStrip f12494a;

    public c(PagerTitleStrip pagerTitleStrip) {
        this.f12494a = pagerTitleStrip;
    }

    @Override // p0.i
    public final void a(int i9) {
    }

    @Override // p0.i
    public final void b(float f3, int i9) {
        if (f3 > 0.5f) {
            i9++;
        }
        this.f12494a.c(i9, f3, false);
    }

    @Override // p0.h
    public final void c(ViewPager viewPager) {
        this.f12494a.a();
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        PagerTitleStrip pagerTitleStrip = this.f12494a;
        int currentItem = pagerTitleStrip.f2341a.getCurrentItem();
        pagerTitleStrip.f2341a.getAdapter();
        pagerTitleStrip.b(currentItem);
        float f3 = pagerTitleStrip.f2344f;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        pagerTitleStrip.c(pagerTitleStrip.f2341a.getCurrentItem(), f3, true);
    }
}
