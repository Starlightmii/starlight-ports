package androidx.viewpager2.widget;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f2409b;

    public /* synthetic */ g(ViewPager2 viewPager2, int i9) {
        this.f2408a = i9;
        this.f2409b = viewPager2;
    }

    @Override // androidx.viewpager2.widget.k
    public void a(int i9) {
        switch (this.f2408a) {
            case 0:
                if (i9 == 0) {
                    this.f2409b.d();
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void c(int i9) {
        switch (this.f2408a) {
            case 0:
                ViewPager2 viewPager2 = this.f2409b;
                if (viewPager2.d != i9) {
                    viewPager2.d = i9;
                    viewPager2.f2387z.e();
                }
                break;
            default:
                ViewPager2 viewPager3 = this.f2409b;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.f2378j.requestFocus(2);
                }
                break;
        }
    }
}
