package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2104b;

    public z1(y0 y0Var) {
        this.f2103a = y0Var;
        c2 c2Var = new c2();
        c2Var.f1877a = 0;
        this.f2104b = c2Var;
    }

    public void a() {
        int[] iArr = (int[]) this.f2103a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f2104b = null;
    }

    public void b(int i7) {
        int[] iArr = (int[]) this.f2103a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i7, 10) + 1];
            this.f2103a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i7 >= iArr.length) {
            int length = iArr.length;
            while (length <= i7) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f2103a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f2103a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View c(int i7, int i10, int i11, int i12) {
        View viewU;
        y0 y0Var = (y0) this.f2103a;
        int iD = y0Var.d();
        int iC = y0Var.c();
        int i13 = i10 > i7 ? 1 : -1;
        View view = null;
        while (i7 != i10) {
            switch (y0Var.f2096a) {
                case 0:
                    viewU = ((a1) y0Var.f2097b).u(i7);
                    break;
                default:
                    viewU = ((a1) y0Var.f2097b).u(i7);
                    break;
            }
            int iB = y0Var.b(viewU);
            int iA = y0Var.a(viewU);
            c2 c2Var = (c2) this.f2104b;
            c2Var.f1878b = iD;
            c2Var.f1879c = iC;
            c2Var.d = iB;
            c2Var.f1880e = iA;
            if (i11 != 0) {
                c2Var.f1877a = i11;
                if (c2Var.a()) {
                    return viewU;
                }
            }
            if (i12 != 0) {
                c2Var.f1877a = i12;
                if (c2Var.a()) {
                    view = viewU;
                }
            }
            i7 += i13;
        }
        return view;
    }

    public boolean d(View view) {
        y0 y0Var = (y0) this.f2103a;
        int iD = y0Var.d();
        int iC = y0Var.c();
        int iB = y0Var.b(view);
        int iA = y0Var.a(view);
        c2 c2Var = (c2) this.f2104b;
        c2Var.f1878b = iD;
        c2Var.f1879c = iC;
        c2Var.d = iB;
        c2Var.f1880e = iA;
        c2Var.f1877a = 24579;
        return c2Var.a();
    }

    public void e(int i7, int i10) {
        int[] iArr = (int[]) this.f2103a;
        if (iArr == null || i7 >= iArr.length) {
            return;
        }
        int i11 = i7 + i10;
        b(i11);
        int[] iArr2 = (int[]) this.f2103a;
        System.arraycopy(iArr2, i7, iArr2, i11, (iArr2.length - i7) - i10);
        Arrays.fill((int[]) this.f2103a, i7, i11, -1);
        ArrayList arrayList = (ArrayList) this.f2104b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f2104b).get(size);
            int i12 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a;
            if (i12 >= i7) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a = i12 + i10;
            }
        }
    }

    public void f(int i7, int i10) {
        int[] iArr = (int[]) this.f2103a;
        if (iArr == null || i7 >= iArr.length) {
            return;
        }
        int i11 = i7 + i10;
        b(i11);
        int[] iArr2 = (int[]) this.f2103a;
        System.arraycopy(iArr2, i11, iArr2, i7, (iArr2.length - i7) - i10);
        int[] iArr3 = (int[]) this.f2103a;
        Arrays.fill(iArr3, iArr3.length - i10, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f2104b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f2104b).get(size);
            int i12 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a;
            if (i12 >= i7) {
                if (i12 < i11) {
                    ((ArrayList) this.f2104b).remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a = i12 - i10;
                }
            }
        }
    }
}
