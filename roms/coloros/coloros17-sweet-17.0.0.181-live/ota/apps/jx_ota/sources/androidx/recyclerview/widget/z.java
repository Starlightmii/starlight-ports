package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2266b;
    public int[] c;
    public int d;

    public final void a(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i11 = this.d;
        int i12 = i11 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i12 >= iArr.length) {
            int[] iArr3 = new int[i11 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i12] = i9;
        iArr4[i12 + 1] = i10;
        this.d++;
    }

    public final void b(RecyclerView recyclerView, boolean z10) {
        this.d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        e1 e1Var = recyclerView.mLayout;
        if (recyclerView.mAdapter == null || e1Var == null || !e1Var.f2086i) {
            return;
        }
        if (z10) {
            if (!recyclerView.mAdapterHelper.g()) {
                e1Var.i(recyclerView.mAdapter.getItemCount(), this);
            }
        } else if (!recyclerView.hasPendingAdapterUpdates()) {
            e1Var.h(this.f2265a, this.f2266b, recyclerView.mState, this);
        }
        int i9 = this.d;
        if (i9 > e1Var.f2087j) {
            e1Var.f2087j = i9;
            e1Var.f2088k = z10;
            recyclerView.mRecycler.l();
        }
    }
}
