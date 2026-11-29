package androidx.viewpager2.widget;

import androidx.emoji2.text.t;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2307c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i7, Object obj) {
        super(0);
        this.f2306b = i7;
        this.f2307c = obj;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void a() {
        switch (this.f2306b) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f2307c;
                viewPager2.f2269e = true;
                viewPager2.f2275l.f2302i = true;
                break;
            default:
                ((t) this.f2307c).e();
                break;
        }
    }
}
