package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class v extends j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f2233a;

    public v(x xVar) {
        this.f2233a = xVar;
    }

    @Override // androidx.recyclerview.widget.j1
    public final void onScrolled(RecyclerView recyclerView, int i9, int i10) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        x xVar = this.f2233a;
        int iComputeVerticalScrollRange = xVar.f2256s.computeVerticalScrollRange();
        int i11 = xVar.f2255r;
        int i12 = iComputeVerticalScrollRange - i11;
        int i13 = xVar.f2240a;
        xVar.f2257t = i12 > 0 && i11 >= i13;
        int iComputeHorizontalScrollRange = xVar.f2256s.computeHorizontalScrollRange();
        int i14 = xVar.f2254q;
        boolean z10 = iComputeHorizontalScrollRange - i14 > 0 && i14 >= i13;
        xVar.f2258u = z10;
        boolean z11 = xVar.f2257t;
        if (!z11 && !z10) {
            if (xVar.f2259v != 0) {
                xVar.i(0);
                return;
            }
            return;
        }
        if (z11) {
            float f3 = i11;
            xVar.f2249l = (int) ((((f3 / 2.0f) + iComputeVerticalScrollOffset) * f3) / iComputeVerticalScrollRange);
            xVar.f2248k = Math.min(i11, (i11 * i11) / iComputeVerticalScrollRange);
        }
        if (xVar.f2258u) {
            float f10 = iComputeHorizontalScrollOffset;
            float f11 = i14;
            xVar.f2252o = (int) ((((f11 / 2.0f) + f10) * f11) / iComputeHorizontalScrollRange);
            xVar.f2251n = Math.min(i14, (i14 * i14) / iComputeHorizontalScrollRange);
        }
        int i15 = xVar.f2259v;
        if (i15 == 0 || i15 == 1) {
            xVar.i(1);
        }
    }
}
