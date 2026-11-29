package p5;

import android.widget.HorizontalScrollView;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HorizontalScrollView f8213b;

    public /* synthetic */ g(HorizontalScrollView horizontalScrollView, int i7) {
        this.f8212a = i7;
        this.f8213b = horizontalScrollView;
    }

    @Override // e1.h
    public final void c(ViewPager viewPager) {
        switch (this.f8212a) {
            case 0:
                COUITabLayout cOUITabLayout = (COUITabLayout) this.f8213b;
                if (cOUITabLayout.f4003r0 == viewPager) {
                    cOUITabLayout.m();
                }
                break;
            default:
                TabLayout tabLayout = (TabLayout) this.f8213b;
                if (tabLayout.K == viewPager) {
                    tabLayout.f();
                }
                break;
        }
    }
}
