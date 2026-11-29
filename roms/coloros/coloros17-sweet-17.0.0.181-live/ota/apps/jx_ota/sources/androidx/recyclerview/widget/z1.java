package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2270b = false;
    public final /* synthetic */ Object c;

    public /* synthetic */ z1(Object obj, int i9) {
        this.f2269a = i9;
        this.c = obj;
    }

    @Override // androidx.recyclerview.widget.j1
    public final void onScrollStateChanged(RecyclerView recyclerView, int i9) {
        switch (this.f2269a) {
            case 0:
                super.onScrollStateChanged(recyclerView, i9);
                if (i9 == 0 && this.f2270b) {
                    this.f2270b = false;
                    ((o0) this.c).j();
                    break;
                }
                break;
            default:
                super.onScrollStateChanged(recyclerView, i9);
                if (i9 == 0 && this.f2270b) {
                    this.f2270b = false;
                    ((k2.a) this.c).d();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.j1
    public final void onScrolled(RecyclerView recyclerView, int i9, int i10) {
        switch (this.f2269a) {
            case 0:
                if (i9 != 0 || i10 != 0) {
                    this.f2270b = true;
                }
                break;
            default:
                if (i9 != 0 || i10 != 0) {
                    this.f2270b = true;
                }
                break;
        }
    }
}
