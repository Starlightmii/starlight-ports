package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2069c;
    public int d;

    public final void a(int i7, int i10) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i11 = this.d;
        int i12 = i11 * 2;
        int[] iArr = this.f2069c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f2069c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i12 >= iArr.length) {
            int[] iArr3 = new int[i11 * 4];
            this.f2069c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f2069c;
        iArr4[i12] = i7;
        iArr4[i12 + 1] = i10;
        this.d++;
    }

    public final void b(RecyclerView recyclerView, boolean z10) {
        this.d = 0;
        int[] iArr = this.f2069c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        a1 a1Var = recyclerView.mLayout;
        if (recyclerView.mAdapter == null || a1Var == null || !a1Var.f1849i) {
            return;
        }
        if (z10) {
            if (!recyclerView.mAdapterHelper.g()) {
                a1Var.i(recyclerView.mAdapter.getItemCount(), this);
            }
        } else if (!recyclerView.hasPendingAdapterUpdates()) {
            a1Var.h(this.f2067a, this.f2068b, recyclerView.mState, this);
        }
        int i7 = this.d;
        if (i7 > a1Var.j) {
            a1Var.j = i7;
            a1Var.f1850k = z10;
            recyclerView.mRecycler.l();
        }
    }
}
