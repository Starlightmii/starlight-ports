package androidx.recyclerview.widget;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f2090e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f2091f = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2094c;
    public ArrayList d;

    public static s1 c(RecyclerView recyclerView, int i7, long j) {
        int iH = recyclerView.mChildHelper.h();
        for (int i10 = 0; i10 < iH; i10++) {
            s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.g(i10));
            if (childViewHolderInt.mPosition == i7 && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        i1 i1Var = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            s1 s1VarJ = i1Var.j(i7, j);
            if (s1VarJ != null) {
                if (!s1VarJ.isBound() || s1VarJ.isInvalid()) {
                    i1Var.a(s1VarJ, false);
                } else {
                    i1Var.g(s1VarJ.itemView);
                }
            }
            return s1VarJ;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i7, int i10) {
        if (recyclerView.isAttachedToWindow() && this.f2093b == 0) {
            this.f2093b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        v vVar = recyclerView.mPrefetchRegistry;
        vVar.f2067a = i7;
        vVar.f2068b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    public final void b(long j) {
        w wVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        w wVar2;
        ArrayList arrayList = this.f2092a;
        int size = arrayList.size();
        int i7 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i10);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.b(recyclerView3, false);
                i7 += recyclerView3.mPrefetchRegistry.d;
            }
        }
        ArrayList arrayList2 = this.d;
        arrayList2.ensureCapacity(i7);
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i12);
            if (recyclerView4.getWindowVisibility() == 0) {
                v vVar = recyclerView4.mPrefetchRegistry;
                int iAbs = Math.abs(vVar.f2068b) + Math.abs(vVar.f2067a);
                for (int i13 = 0; i13 < vVar.d * 2; i13 += 2) {
                    if (i11 >= arrayList2.size()) {
                        wVar2 = new w();
                        arrayList2.add(wVar2);
                    } else {
                        wVar2 = (w) arrayList2.get(i11);
                    }
                    int[] iArr = vVar.f2069c;
                    int i14 = iArr[i13 + 1];
                    wVar2.f2075a = i14 <= iAbs;
                    wVar2.f2076b = iAbs;
                    wVar2.f2077c = i14;
                    wVar2.d = recyclerView4;
                    wVar2.f2078e = iArr[i13];
                    i11++;
                }
            }
        }
        Collections.sort(arrayList2, f2091f);
        for (int i15 = 0; i15 < arrayList2.size() && (recyclerView = (wVar = (w) arrayList2.get(i15)).d) != null; i15++) {
            s1 s1VarC = c(recyclerView, wVar.f2078e, wVar.f2075a ? Long.MAX_VALUE : j);
            if (s1VarC != null && s1VarC.mNestedRecyclerView != null && s1VarC.isBound() && !s1VarC.isInvalid() && (recyclerView2 = s1VarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                v vVar2 = recyclerView2.mPrefetchRegistry;
                vVar2.b(recyclerView2, true);
                if (vVar2.d != 0) {
                    try {
                        Trace.beginSection("RV Nested Prefetch");
                        p1 p1Var = recyclerView2.mState;
                        p0 p0Var = recyclerView2.mAdapter;
                        p1Var.d = 1;
                        p1Var.f2022e = p0Var.getItemCount();
                        p1Var.f2024g = false;
                        p1Var.f2025h = false;
                        p1Var.f2026i = false;
                        for (int i16 = 0; i16 < vVar2.d * 2; i16 += 2) {
                            c(recyclerView2, vVar2.f2069c[i16], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            wVar.f2075a = false;
            wVar.f2076b = 0;
            wVar.f2077c = 0;
            wVar.d = null;
            wVar.f2078e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f2092a;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i7 = 0; i7 < size; i7++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i7);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f2094c);
        } finally {
            this.f2093b = 0L;
            Trace.endSection();
        }
    }
}
