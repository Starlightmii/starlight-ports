package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1970a;

    public k1(RecyclerView recyclerView) {
        this.f1970a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void a() {
        RecyclerView recyclerView = this.f1970a;
        recyclerView.assertNotInLayoutOrScroll(null);
        recyclerView.mState.f2023f = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (recyclerView.mAdapterHelper.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.r0
    public final void b(int i7, int i10, Object obj) {
        RecyclerView recyclerView = this.f1970a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        if (i10 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f1856b;
        arrayList.add(bVar.h(obj, 4, i7, i10));
        bVar.f1859f |= 4;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void c(int i7, int i10) {
        RecyclerView recyclerView = this.f1970a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        if (i10 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f1856b;
        arrayList.add(bVar.h(null, 1, i7, i10));
        bVar.f1859f |= 1;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void d(int i7, int i10) {
        RecyclerView recyclerView = this.f1970a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        bVar.getClass();
        if (i7 == i10) {
            return;
        }
        ArrayList arrayList = bVar.f1856b;
        arrayList.add(bVar.h(null, 8, i7, i10));
        bVar.f1859f |= 8;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void e(int i7, int i10) {
        RecyclerView recyclerView = this.f1970a;
        recyclerView.assertNotInLayoutOrScroll(null);
        b bVar = recyclerView.mAdapterHelper;
        if (i10 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f1856b;
        arrayList.add(bVar.h(null, 2, i7, i10));
        bVar.f1859f |= 2;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void f() {
        p0 p0Var;
        RecyclerView recyclerView = this.f1970a;
        if (recyclerView.mPendingSavedState == null || (p0Var = recyclerView.mAdapter) == null || !p0Var.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }

    public final void g() {
        boolean z10 = RecyclerView.POST_UPDATES_ON_ANIMATION;
        RecyclerView recyclerView = this.f1970a;
        if (!z10 || !recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            recyclerView.postOnAnimation(runnable);
        }
    }
}
