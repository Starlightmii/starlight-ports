package x4;

/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.recyclerview.widget.a0 {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f10540f;

    public h(int i7, int i10, d0 d0Var) {
        this.d = i7;
        this.f10539e = i10;
        this.f10540f = d0Var;
    }

    @Override // androidx.recyclerview.widget.a0
    public final int c(int i7) {
        int i10 = this.f10539e;
        if (i7 < 0 || i7 >= this.d || this.f10540f.getItemViewType(i7) != 0) {
            return i10;
        }
        return 1;
    }
}
