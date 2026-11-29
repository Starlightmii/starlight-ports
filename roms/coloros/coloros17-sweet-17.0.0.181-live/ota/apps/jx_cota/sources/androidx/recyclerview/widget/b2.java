package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1863a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1864b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1865c = Integer.MIN_VALUE;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1867f;

    public b2(StaggeredGridLayoutManager staggeredGridLayoutManager, int i7) {
        this.f1867f = staggeredGridLayoutManager;
        this.f1866e = i7;
    }

    public final void a() {
        ArrayList arrayList = this.f1863a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        x1 x1Var = (x1) view.getLayoutParams();
        this.f1865c = this.f1867f.f1816r.b(view);
        x1Var.getClass();
    }

    public final void b() {
        this.f1863a.clear();
        this.f1864b = Integer.MIN_VALUE;
        this.f1865c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public final int c() {
        boolean z10 = this.f1867f.f1821w;
        ArrayList arrayList = this.f1863a;
        return z10 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z10 = this.f1867f.f1821w;
        ArrayList arrayList = this.f1863a;
        return z10 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i7, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1867f;
        int iK = staggeredGridLayoutManager.f1816r.k();
        int iG = staggeredGridLayoutManager.f1816r.g();
        int i11 = i10 > i7 ? 1 : -1;
        while (i7 != i10) {
            View view = (View) this.f1863a.get(i7);
            int iE = staggeredGridLayoutManager.f1816r.e(view);
            int iB = staggeredGridLayoutManager.f1816r.b(view);
            boolean z10 = iE <= iG;
            boolean z11 = iB >= iK;
            if (z10 && z11 && (iE < iK || iB > iG)) {
                return a1.J(view);
            }
            i7 += i11;
        }
        return -1;
    }

    public final int f(int i7) {
        int i10 = this.f1865c;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f1863a.size() == 0) {
            return i7;
        }
        a();
        return this.f1865c;
    }

    public final View g(int i7, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1867f;
        ArrayList arrayList = this.f1863a;
        View view = null;
        if (i10 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f1821w && a1.J(view2) >= i7) || ((!staggeredGridLayoutManager.f1821w && a1.J(view2) <= i7) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            View view3 = (View) arrayList.get(i11);
            if ((staggeredGridLayoutManager.f1821w && a1.J(view3) <= i7) || ((!staggeredGridLayoutManager.f1821w && a1.J(view3) >= i7) || !view3.hasFocusable())) {
                break;
            }
            i11++;
            view = view3;
        }
        return view;
    }

    public final int h(int i7) {
        int i10 = this.f1864b;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f1863a.size() == 0) {
            return i7;
        }
        View view = (View) this.f1863a.get(0);
        x1 x1Var = (x1) view.getLayoutParams();
        this.f1864b = this.f1867f.f1816r.e(view);
        x1Var.getClass();
        return this.f1864b;
    }
}
