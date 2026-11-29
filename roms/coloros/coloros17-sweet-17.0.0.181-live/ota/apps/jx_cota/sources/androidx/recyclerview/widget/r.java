package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class r extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f2033a;

    public r(t tVar) {
        this.f2033a = tVar;
    }

    @Override // androidx.recyclerview.widget.f1
    public final void onScrolled(RecyclerView recyclerView, int i7, int i10) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        t tVar = this.f2033a;
        int iComputeVerticalScrollRange = tVar.f2057s.computeVerticalScrollRange();
        int i11 = tVar.f2056r;
        int i12 = iComputeVerticalScrollRange - i11;
        int i13 = tVar.f2041a;
        tVar.f2058t = i12 > 0 && i11 >= i13;
        int iComputeHorizontalScrollRange = tVar.f2057s.computeHorizontalScrollRange();
        int i14 = tVar.f2055q;
        boolean z10 = iComputeHorizontalScrollRange - i14 > 0 && i14 >= i13;
        tVar.f2059u = z10;
        boolean z11 = tVar.f2058t;
        if (!z11 && !z10) {
            if (tVar.f2060v != 0) {
                tVar.f(0);
                return;
            }
            return;
        }
        if (z11) {
            float f2 = i11;
            tVar.f2050l = (int) ((((f2 / 2.0f) + iComputeVerticalScrollOffset) * f2) / iComputeVerticalScrollRange);
            tVar.f2049k = Math.min(i11, (i11 * i11) / iComputeVerticalScrollRange);
        }
        if (tVar.f2059u) {
            float f10 = iComputeHorizontalScrollOffset;
            float f11 = i14;
            tVar.f2053o = (int) ((((f11 / 2.0f) + f10) * f11) / iComputeHorizontalScrollRange);
            tVar.f2052n = Math.min(i14, (i14 * i14) / iComputeHorizontalScrollRange);
        }
        int i15 = tVar.f2060v;
        if (i15 == 0 || i15 == 1) {
            tVar.f(1);
        }
    }
}
