package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2176a;

    public o1(RecyclerView recyclerView) {
        this.f2176a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a() {
        RecyclerView recyclerView = this.f2176a;
        recyclerView.assertNotInLayoutOrScroll(null);
        recyclerView.mState.f2222f = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (recyclerView.mAdapterHelper.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void c(int i9, int i10, Object obj) {
        RecyclerView recyclerView = this.f2176a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        if (i10 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f2039b;
        arrayList.add(bVar.h(4, obj, i9, i10));
        bVar.f2041f |= 4;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void d(int i9, int i10) {
        RecyclerView recyclerView = this.f2176a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        if (i10 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f2039b;
        arrayList.add(bVar.h(1, null, i9, i10));
        bVar.f2041f |= 1;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void e(int i9, int i10) {
        RecyclerView recyclerView = this.f2176a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        bVar.getClass();
        if (i9 == i10) {
            return;
        }
        ArrayList arrayList = bVar.f2039b;
        arrayList.add(bVar.h(8, null, i9, i10));
        bVar.f2041f |= 8;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void f(int i9, int i10) {
        RecyclerView recyclerView = this.f2176a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        if (i10 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f2039b;
        arrayList.add(bVar.h(2, null, i9, i10));
        bVar.f2041f |= 2;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void g() {
        t0 t0Var;
        RecyclerView recyclerView = this.f2176a;
        if (recyclerView.mPendingSavedState == null || (t0Var = recyclerView.mAdapter) == null || !t0Var.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }

    public final void h() {
        boolean z10 = RecyclerView.POST_UPDATES_ON_ANIMATION;
        RecyclerView recyclerView = this.f2176a;
        if (!z10 || !recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.m(recyclerView, runnable);
        }
    }
}
