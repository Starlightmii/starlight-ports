package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2073b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2074c;

    public /* synthetic */ v1(int i7, Object obj) {
        this.f2072a = i7;
        this.f2074c = obj;
    }

    @Override // androidx.recyclerview.widget.f1
    public final void onScrollStateChanged(RecyclerView recyclerView, int i7) {
        switch (this.f2072a) {
            case 0:
                if (i7 == 0 && this.f2073b) {
                    this.f2073b = false;
                    ((k0) this.f2074c).j();
                    break;
                }
                break;
            default:
                if (i7 == 0 && this.f2073b) {
                    this.f2073b = false;
                    ((d5.a) this.f2074c).d();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.f1
    public final void onScrolled(RecyclerView recyclerView, int i7, int i10) {
        switch (this.f2072a) {
            case 0:
                if (i7 != 0 || i10 != 0) {
                    this.f2073b = true;
                }
                break;
            default:
                if (i7 != 0 || i10 != 0) {
                    this.f2073b = true;
                }
                break;
        }
    }
}
