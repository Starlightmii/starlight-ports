package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f2042e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f2043f = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2045b;
    public long c;
    public ArrayList d;

    public static w1 c(RecyclerView recyclerView, int i9, long j2) {
        int iH = recyclerView.mChildHelper.h();
        for (int i10 = 0; i10 < iH; i10++) {
            w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.g(i10));
            if (childViewHolderInt.mPosition == i9 && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        m1 m1Var = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            w1 w1VarJ = m1Var.j(i9, j2);
            if (w1VarJ != null) {
                if (!w1VarJ.isBound() || w1VarJ.isInvalid()) {
                    m1Var.a(w1VarJ, false);
                } else {
                    m1Var.g(w1VarJ.itemView);
                }
            }
            return w1VarJ;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i9, int i10) {
        if (recyclerView.isAttachedToWindow() && this.f2045b == 0) {
            this.f2045b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        z zVar = recyclerView.mPrefetchRegistry;
        zVar.f2265a = i9;
        zVar.f2266b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x011b  */
    public final void b(long j2) {
        a0 a0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        a0 a0Var2;
        ArrayList arrayList = this.f2044a;
        int size = arrayList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i10);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.b(recyclerView3, false);
                i9 += recyclerView3.mPrefetchRegistry.d;
            }
        }
        ArrayList arrayList2 = this.d;
        arrayList2.ensureCapacity(i9);
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i12);
            if (recyclerView4.getWindowVisibility() == 0) {
                z zVar = recyclerView4.mPrefetchRegistry;
                int iAbs = Math.abs(zVar.f2266b) + Math.abs(zVar.f2265a);
                for (int i13 = 0; i13 < zVar.d * 2; i13 += 2) {
                    if (i11 >= arrayList2.size()) {
                        a0Var2 = new a0();
                        arrayList2.add(a0Var2);
                    } else {
                        a0Var2 = (a0) arrayList2.get(i11);
                    }
                    int[] iArr = zVar.c;
                    int i14 = iArr[i13 + 1];
                    a0Var2.f2026a = i14 <= iAbs;
                    a0Var2.f2027b = iAbs;
                    a0Var2.c = i14;
                    a0Var2.d = recyclerView4;
                    a0Var2.f2028e = iArr[i13];
                    i11++;
                }
            }
        }
        Collections.sort(arrayList2, f2043f);
        for (int i15 = 0; i15 < arrayList2.size() && (recyclerView = (a0Var = (a0) arrayList2.get(i15)).d) != null; i15++) {
            w1 w1VarC = c(recyclerView, a0Var.f2028e, a0Var.f2026a ? Long.MAX_VALUE : j2);
            if (w1VarC != null && w1VarC.mNestedRecyclerView != null && w1VarC.isBound() && !w1VarC.isInvalid() && (recyclerView2 = w1VarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                z zVar2 = recyclerView2.mPrefetchRegistry;
                zVar2.b(recyclerView2, true);
                if (zVar2.d != 0) {
                    try {
                        androidx.core.os.h.a("RV Nested Prefetch");
                        t1 t1Var = recyclerView2.mState;
                        t0 t0Var = recyclerView2.mAdapter;
                        t1Var.d = 1;
                        t1Var.f2221e = t0Var.getItemCount();
                        t1Var.f2223g = false;
                        t1Var.f2224h = false;
                        t1Var.f2225i = false;
                        for (int i16 = 0; i16 < zVar2.d * 2; i16 += 2) {
                            c(recyclerView2, zVar2.c[i16], j2);
                        }
                        androidx.core.os.h.b();
                    } catch (Throwable th) {
                        androidx.core.os.h.b();
                        throw th;
                    }
                }
            }
            a0Var.f2026a = false;
            a0Var.f2027b = 0;
            a0Var.c = 0;
            a0Var.d = null;
            a0Var.f2028e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            androidx.core.os.h.a("RV Prefetch");
            ArrayList arrayList = this.f2044a;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i9 = 0; i9 < size; i9++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i9);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
        } finally {
            this.f2045b = 0L;
            androidx.core.os.h.b();
        }
    }
}
