package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2097a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2098b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f2100f;

    public f2(StaggeredGridLayoutManager staggeredGridLayoutManager, int i9) {
        this.f2100f = staggeredGridLayoutManager;
        this.f2099e = i9;
    }

    public final void a() {
        ArrayList arrayList = this.f2097a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        b2 b2Var = (b2) view.getLayoutParams();
        this.c = this.f2100f.f2006r.b(view);
        b2Var.getClass();
    }

    public final void b() {
        this.f2097a.clear();
        this.f2098b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public final int c() {
        boolean z10 = this.f2100f.f2011w;
        ArrayList arrayList = this.f2097a;
        return z10 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z10 = this.f2100f.f2011w;
        ArrayList arrayList = this.f2097a;
        return z10 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i9, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f2100f;
        int iK = staggeredGridLayoutManager.f2006r.k();
        int iG = staggeredGridLayoutManager.f2006r.g();
        int i11 = i10 > i9 ? 1 : -1;
        while (i9 != i10) {
            View view = (View) this.f2097a.get(i9);
            int iE = staggeredGridLayoutManager.f2006r.e(view);
            int iB = staggeredGridLayoutManager.f2006r.b(view);
            boolean z10 = iE <= iG;
            boolean z11 = iB >= iK;
            if (z10 && z11 && (iE < iK || iB > iG)) {
                return e1.J(view);
            }
            i9 += i11;
        }
        return -1;
    }

    public final int f(int i9) {
        int i10 = this.c;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f2097a.size() == 0) {
            return i9;
        }
        a();
        return this.c;
    }

    public final View g(int i9, int i10) {
        ArrayList arrayList = this.f2097a;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f2100f;
        View view = null;
        if (i10 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f2011w && e1.J(view2) >= i9) || ((!staggeredGridLayoutManager.f2011w && e1.J(view2) <= i9) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                View view3 = (View) arrayList.get(i11);
                if ((staggeredGridLayoutManager.f2011w && e1.J(view3) <= i9) || ((!staggeredGridLayoutManager.f2011w && e1.J(view3) >= i9) || !view3.hasFocusable())) {
                    break;
                }
                i11++;
                view = view3;
            }
        }
        return view;
    }

    public final int h(int i9) {
        int i10 = this.f2098b;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f2097a.size() == 0) {
            return i9;
        }
        View view = (View) this.f2097a.get(0);
        b2 b2Var = (b2) view.getLayoutParams();
        this.f2098b = this.f2100f.f2006r.e(view);
        b2Var.getClass();
        return this.f2098b;
    }
}
