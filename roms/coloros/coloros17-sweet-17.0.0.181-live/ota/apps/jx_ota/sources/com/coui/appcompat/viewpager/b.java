package com.coui.appcompat.viewpager;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.viewpager2.widget.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4839b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i9) {
        super(1);
        this.f4839b = i9;
        this.c = obj;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a() {
        switch (this.f4839b) {
            case 0:
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.c;
                cOUIViewPager2.d = true;
                cOUIViewPager2.f4822f.f2402i = true;
                break;
            default:
                ((ta.b) this.c).h();
                break;
        }
    }
}
