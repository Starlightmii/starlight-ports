package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2182b;

    public /* synthetic */ p0(int i9, RecyclerView recyclerView) {
        this.f2181a = i9;
        this.f2182b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f2182b;
        switch (this.f2181a) {
            case 0:
                if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.mIsAttached) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.mLayoutSuppressed) {
                        recyclerView.consumePendingUpdateOperations();
                    } else {
                        recyclerView.mLayoutWasDefered = true;
                    }
                    break;
                }
                break;
            default:
                a1 a1Var = recyclerView.mItemAnimator;
                if (a1Var != null) {
                    t tVar = (t) a1Var;
                    ArrayList arrayList = tVar.f2208h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = tVar.f2210j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = tVar.f2211k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = tVar.f2209i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty4 || !zIsEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            long j2 = tVar.d;
                            if (zHasNext) {
                                w1 w1Var = (w1) it.next();
                                View view = w1Var.itemView;
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                                tVar.f2217q.add(w1Var);
                                viewPropertyAnimatorAnimate.setDuration(j2).alpha(0.0f).setListener(new o(tVar, w1Var, viewPropertyAnimatorAnimate, view)).start();
                                it = it;
                            } else {
                                arrayList.clear();
                                if (!zIsEmpty2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    tVar.f2213m.add(arrayList5);
                                    arrayList2.clear();
                                    n nVar = new n(tVar, arrayList5, 0);
                                    if (zIsEmpty) {
                                        nVar.run();
                                    } else {
                                        View view2 = ((s) arrayList5.get(0)).f2196a.itemView;
                                        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                                        androidx.core.view.e0.n(view2, nVar, j2);
                                    }
                                }
                                if (!zIsEmpty3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    tVar.f2214n.add(arrayList6);
                                    arrayList3.clear();
                                    n nVar2 = new n(tVar, arrayList6, 1);
                                    if (zIsEmpty) {
                                        nVar2.run();
                                    } else {
                                        View view3 = ((r) arrayList6.get(0)).f2191a.itemView;
                                        WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                                        androidx.core.view.e0.n(view3, nVar2, j2);
                                    }
                                }
                                if (!zIsEmpty4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    tVar.f2212l.add(arrayList7);
                                    arrayList4.clear();
                                    n nVar3 = new n(tVar, arrayList7, 2);
                                    if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
                                        nVar3.run();
                                    } else {
                                        if (zIsEmpty) {
                                            j2 = 0;
                                        }
                                        long jMax = Math.max(!zIsEmpty2 ? tVar.f2031e : 0L, zIsEmpty3 ? 0L : tVar.f2032f) + j2;
                                        View view4 = ((w1) arrayList7.get(0)).itemView;
                                        WeakHashMap weakHashMap3 = androidx.core.view.t0.f1408a;
                                        androidx.core.view.e0.n(view4, nVar3, jMax);
                                    }
                                }
                            }
                        }
                    }
                }
                recyclerView.mPostedAnimatorRunner = false;
                break;
        }
    }
}
