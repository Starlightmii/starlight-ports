package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2169b;
    public final /* synthetic */ t c;

    public /* synthetic */ n(t tVar, ArrayList arrayList, int i9) {
        this.f2168a = i9;
        this.c = tVar;
        this.f2169b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2168a) {
            case 0:
                ArrayList arrayList = this.f2169b;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    t tVar = this.c;
                    if (!zHasNext) {
                        arrayList.clear();
                        tVar.f2213m.remove(arrayList);
                    } else {
                        s sVar = (s) it.next();
                        w1 w1Var = sVar.f2196a;
                        tVar.getClass();
                        View view = w1Var.itemView;
                        int i9 = sVar.d - sVar.f2197b;
                        int i10 = sVar.f2198e - sVar.c;
                        if (i9 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i10 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        tVar.f2216p.add(w1Var);
                        viewPropertyAnimatorAnimate.setDuration(tVar.f2031e).setListener(new p(tVar, w1Var, i9, view, i10, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f2169b;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    t tVar2 = this.c;
                    if (!zHasNext2) {
                        arrayList2.clear();
                        tVar2.f2214n.remove(arrayList2);
                    } else {
                        r rVar = (r) it2.next();
                        tVar2.getClass();
                        w1 w1Var2 = rVar.f2191a;
                        View view2 = w1Var2 == null ? null : w1Var2.itemView;
                        w1 w1Var3 = rVar.f2192b;
                        View view3 = w1Var3 != null ? w1Var3.itemView : null;
                        ArrayList arrayList3 = tVar2.f2218r;
                        long j2 = tVar2.f2032f;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j2);
                            arrayList3.add(rVar.f2191a);
                            duration.translationX(rVar.f2193e - rVar.c);
                            duration.translationY(rVar.f2194f - rVar.d);
                            duration.alpha(0.0f).setListener(new q(tVar2, rVar, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList3.add(rVar.f2192b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j2).alpha(1.0f).setListener(new q(tVar2, rVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                        it2 = it2;
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList4 = this.f2169b;
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    boolean zHasNext3 = it3.hasNext();
                    t tVar3 = this.c;
                    if (!zHasNext3) {
                        arrayList4.clear();
                        tVar3.f2212l.remove(arrayList4);
                    } else {
                        w1 w1Var4 = (w1) it3.next();
                        tVar3.getClass();
                        View view4 = w1Var4.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        tVar3.f2215o.add(w1Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(tVar3.c).setListener(new o(tVar3, w1Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
