package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1977b;

    public /* synthetic */ l0(RecyclerView recyclerView, int i7) {
        this.f1976a = i7;
        this.f1977b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f1977b;
        int i7 = 1;
        switch (this.f1976a) {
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
                w0 w0Var = recyclerView.mItemAnimator;
                if (w0Var != null) {
                    p pVar = (p) w0Var;
                    ArrayList arrayList = pVar.f2009h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = pVar.j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = pVar.f2011k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = pVar.f2010i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty4 || !zIsEmpty3) {
                        int size = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            long j = pVar.d;
                            if (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10 += i7;
                                s1 s1Var = (s1) obj;
                                View view = s1Var.itemView;
                                ArrayList arrayList5 = arrayList;
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                                pVar.f2017q.add(s1Var);
                                viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new k(pVar, s1Var, viewPropertyAnimatorAnimate, view)).start();
                                arrayList = arrayList5;
                                zIsEmpty = zIsEmpty;
                                i7 = 1;
                            } else {
                                boolean z10 = zIsEmpty;
                                arrayList.clear();
                                if (!zIsEmpty2) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList2);
                                    pVar.f2013m.add(arrayList6);
                                    arrayList2.clear();
                                    j jVar = new j(pVar, arrayList6, 0);
                                    if (z10) {
                                        jVar.run();
                                    } else {
                                        View view2 = ((o) arrayList6.get(0)).f1994a.itemView;
                                        WeakHashMap weakHashMap = i0.o0.f6329a;
                                        view2.postOnAnimationDelayed(jVar, j);
                                    }
                                }
                                if (!zIsEmpty3) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList3);
                                    pVar.f2014n.add(arrayList7);
                                    arrayList3.clear();
                                    j jVar2 = new j(pVar, arrayList7, 1);
                                    if (z10) {
                                        jVar2.run();
                                    } else {
                                        View view3 = ((n) arrayList7.get(0)).f1988a.itemView;
                                        WeakHashMap weakHashMap2 = i0.o0.f6329a;
                                        view3.postOnAnimationDelayed(jVar2, j);
                                    }
                                }
                                if (!zIsEmpty4) {
                                    ArrayList arrayList8 = new ArrayList();
                                    arrayList8.addAll(arrayList4);
                                    pVar.f2012l.add(arrayList8);
                                    arrayList4.clear();
                                    j jVar3 = new j(pVar, arrayList8, 2);
                                    if (z10 && zIsEmpty2 && zIsEmpty3) {
                                        jVar3.run();
                                    } else {
                                        if (z10) {
                                            j = 0;
                                        }
                                        long jMax = Math.max(!zIsEmpty2 ? pVar.f2082e : 0L, zIsEmpty3 ? 0L : pVar.f2083f) + j;
                                        View view4 = ((s1) arrayList8.get(0)).itemView;
                                        WeakHashMap weakHashMap3 = i0.o0.f6329a;
                                        view4.postOnAnimationDelayed(jVar3, jMax);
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
