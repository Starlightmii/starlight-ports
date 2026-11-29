package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f1961c;

    public /* synthetic */ j(p pVar, ArrayList arrayList, int i7) {
        this.f1959a = i7;
        this.f1961c = pVar;
        this.f1960b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1959a) {
            case 0:
                ArrayList arrayList = this.f1960b;
                int size = arrayList.size();
                int i7 = 0;
                while (true) {
                    p pVar = this.f1961c;
                    if (i7 >= size) {
                        arrayList.clear();
                        pVar.f2013m.remove(arrayList);
                    } else {
                        Object obj = arrayList.get(i7);
                        i7++;
                        o oVar = (o) obj;
                        s1 s1Var = oVar.f1994a;
                        pVar.getClass();
                        View view = s1Var.itemView;
                        int i10 = oVar.d - oVar.f1995b;
                        int i11 = oVar.f1997e - oVar.f1996c;
                        if (i10 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i11 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        pVar.f2016p.add(s1Var);
                        viewPropertyAnimatorAnimate.setDuration(pVar.f2082e).setListener(new l(pVar, s1Var, i10, view, i11, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f1960b;
                int size2 = arrayList2.size();
                int i12 = 0;
                while (true) {
                    p pVar2 = this.f1961c;
                    if (i12 >= size2) {
                        arrayList2.clear();
                        pVar2.f2014n.remove(arrayList2);
                        break;
                    } else {
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        n nVar = (n) obj2;
                        pVar2.getClass();
                        s1 s1Var2 = nVar.f1988a;
                        View view2 = s1Var2 == null ? null : s1Var2.itemView;
                        s1 s1Var3 = nVar.f1989b;
                        View view3 = s1Var3 != null ? s1Var3.itemView : null;
                        ArrayList arrayList3 = pVar2.f2018r;
                        long j = pVar2.f2083f;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList3.add(nVar.f1988a);
                            duration.translationX(nVar.f1991e - nVar.f1990c);
                            duration.translationY(nVar.f1992f - nVar.d);
                            duration.alpha(0.0f).setListener(new m(pVar2, nVar, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList3.add(nVar.f1989b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new m(pVar2, nVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f1960b;
                int size3 = arrayList4.size();
                int i13 = 0;
                while (true) {
                    p pVar3 = this.f1961c;
                    if (i13 >= size3) {
                        arrayList4.clear();
                        pVar3.f2012l.remove(arrayList4);
                    } else {
                        Object obj3 = arrayList4.get(i13);
                        i13++;
                        s1 s1Var4 = (s1) obj3;
                        pVar3.getClass();
                        View view4 = s1Var4.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        pVar3.f2015o.add(s1Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(pVar3.f2081c).setListener(new k(pVar3, s1Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
