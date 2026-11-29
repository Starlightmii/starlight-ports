package androidx.viewpager2.widget;

/* JADX INFO: loaded from: classes.dex */
public final class h extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f2309b;

    public /* synthetic */ h(ViewPager2 viewPager2, int i7) {
        this.f2308a = i7;
        this.f2309b = viewPager2;
    }

    @Override // androidx.viewpager2.widget.l
    public void a(int i7) {
        switch (this.f2308a) {
            case 0:
                if (i7 == 0) {
                    this.f2309b.d();
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void c(int i7) {
        switch (this.f2308a) {
            case 0:
                ViewPager2 viewPager2 = this.f2309b;
                if (viewPager2.d != i7) {
                    viewPager2.d = i7;
                    viewPager2.f2283t.e();
                }
                break;
            default:
                ViewPager2 viewPager3 = this.f2309b;
                viewPager3.clearFocus();
                if (viewPager3.hasFocus()) {
                    viewPager3.j.requestFocus(2);
                }
                break;
        }
    }
}
