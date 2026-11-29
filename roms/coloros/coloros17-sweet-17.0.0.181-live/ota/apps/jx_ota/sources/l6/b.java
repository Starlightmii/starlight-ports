package l6;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TabLayout f11349a;

    public b(TabLayout tabLayout) {
        this.f11349a = tabLayout;
    }

    @Override // p0.h
    public final void c(ViewPager viewPager) {
        TabLayout tabLayout = this.f11349a;
        if (tabLayout.Q == viewPager) {
            tabLayout.f();
        }
    }
}
