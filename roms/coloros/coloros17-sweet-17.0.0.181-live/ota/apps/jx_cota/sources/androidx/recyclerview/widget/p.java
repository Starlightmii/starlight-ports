package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends w0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f2007s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f2009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f2010i;
    public ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f2011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f2012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f2013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f2014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f2015o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f2016p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f2017q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f2018r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((s1) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.w0
    public final boolean a(s1 s1Var, s1 s1Var2, v0 v0Var, v0 v0Var2) {
        int i7;
        int i10;
        int i11 = v0Var.f2070a;
        int i12 = v0Var.f2071b;
        if (s1Var2.shouldIgnore()) {
            int i13 = v0Var.f2070a;
            i10 = v0Var.f2071b;
            i7 = i13;
        } else {
            i7 = v0Var2.f2070a;
            i10 = v0Var2.f2071b;
        }
        if (s1Var == s1Var2) {
            return g(s1Var, i11, i12, i7, i10);
        }
        float translationX = s1Var.itemView.getTranslationX();
        float translationY = s1Var.itemView.getTranslationY();
        float alpha = s1Var.itemView.getAlpha();
        l(s1Var);
        s1Var.itemView.setTranslationX(translationX);
        s1Var.itemView.setTranslationY(translationY);
        s1Var.itemView.setAlpha(alpha);
        l(s1Var2);
        s1Var2.itemView.setTranslationX(-((int) ((i7 - i11) - translationX)));
        s1Var2.itemView.setTranslationY(-((int) ((i10 - i12) - translationY)));
        s1Var2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f2011k;
        n nVar = new n();
        nVar.f1988a = s1Var;
        nVar.f1989b = s1Var2;
        nVar.f1990c = i11;
        nVar.d = i12;
        nVar.f1991e = i7;
        nVar.f1992f = i10;
        arrayList.add(nVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.w0
    public final void d(s1 s1Var) {
        View view = s1Var.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((o) arrayList.get(size)).f1994a == s1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(s1Var);
                arrayList.remove(size);
            }
        }
        j(this.f2011k, s1Var);
        if (this.f2009h.remove(s1Var)) {
            view.setAlpha(1.0f);
            c(s1Var);
        }
        if (this.f2010i.remove(s1Var)) {
            view.setAlpha(1.0f);
            c(s1Var);
        }
        ArrayList arrayList2 = this.f2014n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, s1Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f2013m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((o) arrayList5.get(size4)).f1994a == s1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(s1Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.f2012l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(s1Var)) {
                view.setAlpha(1.0f);
                c(s1Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f2017q.remove(s1Var);
        this.f2015o.remove(s1Var);
        this.f2018r.remove(s1Var);
        this.f2016p.remove(s1Var);
        i();
    }

    @Override // androidx.recyclerview.widget.w0
    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            o oVar = (o) arrayList.get(size);
            View view = oVar.f1994a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(oVar.f1994a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f2009h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((s1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f2010i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            s1 s1Var = (s1) arrayList3.get(size3);
            s1Var.itemView.setAlpha(1.0f);
            c(s1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f2011k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            n nVar = (n) arrayList4.get(size4);
            s1 s1Var2 = nVar.f1988a;
            if (s1Var2 != null) {
                k(nVar, s1Var2);
            }
            s1 s1Var3 = nVar.f1989b;
            if (s1Var3 != null) {
                k(nVar, s1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f2013m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    o oVar2 = (o) arrayList6.get(size6);
                    View view2 = oVar2.f1994a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(oVar2.f1994a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f2012l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    s1 s1Var4 = (s1) arrayList8.get(size8);
                    s1Var4.itemView.setAlpha(1.0f);
                    c(s1Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f2014n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    n nVar2 = (n) arrayList10.get(size10);
                    s1 s1Var5 = nVar2.f1988a;
                    if (s1Var5 != null) {
                        k(nVar2, s1Var5);
                    }
                    s1 s1Var6 = nVar2.f1989b;
                    if (s1Var6 != null) {
                        k(nVar2, s1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f2017q);
            h(this.f2016p);
            h(this.f2015o);
            h(this.f2018r);
            ArrayList arrayList11 = this.f2080b;
            if (arrayList11.size() > 0) {
                throw a0.c.i(arrayList11, 0);
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.w0
    public final boolean f() {
        return (this.f2010i.isEmpty() && this.f2011k.isEmpty() && this.j.isEmpty() && this.f2009h.isEmpty() && this.f2016p.isEmpty() && this.f2017q.isEmpty() && this.f2015o.isEmpty() && this.f2018r.isEmpty() && this.f2013m.isEmpty() && this.f2012l.isEmpty() && this.f2014n.isEmpty()) ? false : true;
    }

    public final boolean g(s1 s1Var, int i7, int i10, int i11, int i12) {
        View view = s1Var.itemView;
        int translationX = i7 + ((int) view.getTranslationX());
        int translationY = i10 + ((int) s1Var.itemView.getTranslationY());
        l(s1Var);
        int i13 = i11 - translationX;
        int i14 = i12 - translationY;
        if (i13 == 0 && i14 == 0) {
            c(s1Var);
            return false;
        }
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ArrayList arrayList = this.j;
        o oVar = new o();
        oVar.f1994a = s1Var;
        oVar.f1995b = translationX;
        oVar.f1996c = translationY;
        oVar.d = i11;
        oVar.f1997e = i12;
        arrayList.add(oVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f2080b;
        if (arrayList.size() > 0) {
            throw a0.c.i(arrayList, 0);
        }
        arrayList.clear();
    }

    public final void j(ArrayList arrayList, s1 s1Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            n nVar = (n) arrayList.get(size);
            if (k(nVar, s1Var) && nVar.f1988a == null && nVar.f1989b == null) {
                arrayList.remove(nVar);
            }
        }
    }

    public final boolean k(n nVar, s1 s1Var) {
        if (nVar.f1989b == s1Var) {
            nVar.f1989b = null;
        } else {
            if (nVar.f1988a != s1Var) {
                return false;
            }
            nVar.f1988a = null;
        }
        s1Var.itemView.setAlpha(1.0f);
        s1Var.itemView.setTranslationX(0.0f);
        s1Var.itemView.setTranslationY(0.0f);
        c(s1Var);
        return true;
    }

    public final void l(s1 s1Var) {
        if (f2007s == null) {
            f2007s = new ValueAnimator().getInterpolator();
        }
        s1Var.itemView.animate().setInterpolator(f2007s);
        d(s1Var);
    }
}
