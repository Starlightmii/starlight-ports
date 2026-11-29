package androidx.viewpager2.widget;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2407b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, int i9) {
        super(0);
        this.f2407b = i9;
        this.c = obj;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a() {
        switch (this.f2407b) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.c;
                viewPager2.f2373e = true;
                viewPager2.f2380r.f2402i = true;
                break;
            default:
                ((jc.i) this.c).e();
                break;
        }
    }
}
