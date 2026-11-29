package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t extends a1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f2206s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f2208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f2209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f2210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f2211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f2212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f2213m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f2214n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f2215o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f2216p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f2217q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f2218r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((w1) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean a(w1 w1Var, w1 w1Var2, z0 z0Var, z0 z0Var2) {
        int i9;
        int i10;
        int i11 = z0Var.f2267a;
        int i12 = z0Var.f2268b;
        if (w1Var2.shouldIgnore()) {
            int i13 = z0Var.f2267a;
            i10 = z0Var.f2268b;
            i9 = i13;
        } else {
            i9 = z0Var2.f2267a;
            i10 = z0Var2.f2268b;
        }
        if (w1Var == w1Var2) {
            return g(w1Var, i11, i12, i9, i10);
        }
        float translationX = w1Var.itemView.getTranslationX();
        float translationY = w1Var.itemView.getTranslationY();
        float alpha = w1Var.itemView.getAlpha();
        l(w1Var);
        w1Var.itemView.setTranslationX(translationX);
        w1Var.itemView.setTranslationY(translationY);
        w1Var.itemView.setAlpha(alpha);
        l(w1Var2);
        w1Var2.itemView.setTranslationX(-((int) ((i9 - i11) - translationX)));
        w1Var2.itemView.setTranslationY(-((int) ((i10 - i12) - translationY)));
        w1Var2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f2211k;
        r rVar = new r();
        rVar.f2191a = w1Var;
        rVar.f2192b = w1Var2;
        rVar.c = i11;
        rVar.d = i12;
        rVar.f2193e = i9;
        rVar.f2194f = i10;
        arrayList.add(rVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void d(w1 w1Var) {
        View view = w1Var.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.f2210j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((s) arrayList.get(size)).f2196a == w1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(w1Var);
                arrayList.remove(size);
            }
        }
        j(this.f2211k, w1Var);
        if (this.f2208h.remove(w1Var)) {
            view.setAlpha(1.0f);
            c(w1Var);
        }
        if (this.f2209i.remove(w1Var)) {
            view.setAlpha(1.0f);
            c(w1Var);
        }
        ArrayList arrayList2 = this.f2214n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, w1Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f2213m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((s) arrayList5.get(size4)).f2196a == w1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(w1Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.f2212l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(w1Var)) {
                view.setAlpha(1.0f);
                c(w1Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f2217q.remove(w1Var);
        this.f2215o.remove(w1Var);
        this.f2218r.remove(w1Var);
        this.f2216p.remove(w1Var);
        i();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void e() {
        ArrayList arrayList = this.f2210j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            s sVar = (s) arrayList.get(size);
            View view = sVar.f2196a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(sVar.f2196a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f2208h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((w1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f2209i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            w1 w1Var = (w1) arrayList3.get(size3);
            w1Var.itemView.setAlpha(1.0f);
            c(w1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f2211k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            r rVar = (r) arrayList4.get(size4);
            w1 w1Var2 = rVar.f2191a;
            if (w1Var2 != null) {
                k(rVar, w1Var2);
            }
            w1 w1Var3 = rVar.f2192b;
            if (w1Var3 != null) {
                k(rVar, w1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f2213m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    s sVar2 = (s) arrayList6.get(size6);
                    View view2 = sVar2.f2196a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(sVar2.f2196a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f2212l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    w1 w1Var4 = (w1) arrayList8.get(size8);
                    w1Var4.itemView.setAlpha(1.0f);
                    c(w1Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f2214n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    r rVar2 = (r) arrayList10.get(size10);
                    w1 w1Var5 = rVar2.f2191a;
                    if (w1Var5 != null) {
                        k(rVar2, w1Var5);
                    }
                    w1 w1Var6 = rVar2.f2192b;
                    if (w1Var6 != null) {
                        k(rVar2, w1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f2217q);
            h(this.f2216p);
            h(this.f2215o);
            h(this.f2218r);
            ArrayList arrayList11 = this.f2030b;
            if (arrayList11.size() > 0) {
                androidx.view.e.y(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean f() {
        return (this.f2209i.isEmpty() && this.f2211k.isEmpty() && this.f2210j.isEmpty() && this.f2208h.isEmpty() && this.f2216p.isEmpty() && this.f2217q.isEmpty() && this.f2215o.isEmpty() && this.f2218r.isEmpty() && this.f2213m.isEmpty() && this.f2212l.isEmpty() && this.f2214n.isEmpty()) ? false : true;
    }

    public final boolean g(w1 w1Var, int i9, int i10, int i11, int i12) {
        View view = w1Var.itemView;
        int translationX = i9 + ((int) view.getTranslationX());
        int translationY = i10 + ((int) w1Var.itemView.getTranslationY());
        l(w1Var);
        int i13 = i11 - translationX;
        int i14 = i12 - translationY;
        if (i13 == 0 && i14 == 0) {
            c(w1Var);
            return false;
        }
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ArrayList arrayList = this.f2210j;
        s sVar = new s();
        sVar.f2196a = w1Var;
        sVar.f2197b = translationX;
        sVar.c = translationY;
        sVar.d = i11;
        sVar.f2198e = i12;
        arrayList.add(sVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f2030b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            androidx.view.e.y(arrayList.get(0));
            throw null;
        }
    }

    public final void j(ArrayList arrayList, w1 w1Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r rVar = (r) arrayList.get(size);
            if (k(rVar, w1Var) && rVar.f2191a == null && rVar.f2192b == null) {
                arrayList.remove(rVar);
            }
        }
    }

    public final boolean k(r rVar, w1 w1Var) {
        if (rVar.f2192b == w1Var) {
            rVar.f2192b = null;
        } else {
            if (rVar.f2191a != w1Var) {
                return false;
            }
            rVar.f2191a = null;
        }
        w1Var.itemView.setAlpha(1.0f);
        w1Var.itemView.setTranslationX(0.0f);
        w1Var.itemView.setTranslationY(0.0f);
        c(w1Var);
        return true;
    }

    public final void l(w1 w1Var) {
        if (f2206s == null) {
            f2206s = new ValueAnimator().getInterpolator();
        }
        w1Var.itemView.animate().setInterpolator(f2206s);
        d(w1Var);
    }
}
