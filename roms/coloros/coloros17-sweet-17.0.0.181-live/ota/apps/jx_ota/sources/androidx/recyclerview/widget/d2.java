package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2062b;

    public d2(c1 c1Var) {
        this.f2061a = c1Var;
        g2 g2Var = new g2();
        g2Var.f2109a = 0;
        this.f2062b = g2Var;
    }

    public void a() {
        int[] iArr = (int[]) this.f2061a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f2062b = null;
    }

    public void b(int i9) {
        int[] iArr = (int[]) this.f2061a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i9, 10) + 1];
            this.f2061a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i9 >= iArr.length) {
            int length = iArr.length;
            while (length <= i9) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f2061a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f2061a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View c(int i9, int i10, int i11, int i12) {
        View viewU;
        c1 c1Var = (c1) this.f2061a;
        int iD = c1Var.d();
        int iC = c1Var.c();
        int i13 = i10 > i9 ? 1 : -1;
        View view = null;
        while (i9 != i10) {
            switch (c1Var.f2048a) {
                case 0:
                    viewU = ((e1) c1Var.f2049b).u(i9);
                    break;
                default:
                    viewU = ((e1) c1Var.f2049b).u(i9);
                    break;
            }
            int iB = c1Var.b(viewU);
            int iA = c1Var.a(viewU);
            g2 g2Var = (g2) this.f2062b;
            g2Var.f2110b = iD;
            g2Var.c = iC;
            g2Var.d = iB;
            g2Var.f2111e = iA;
            if (i11 != 0) {
                g2Var.f2109a = i11;
                if (g2Var.a()) {
                    return viewU;
                }
            }
            if (i12 != 0) {
                g2Var.f2109a = i12;
                if (g2Var.a()) {
                    view = viewU;
                }
            }
            i9 += i13;
        }
        return view;
    }

    public boolean d(View view) {
        c1 c1Var = (c1) this.f2061a;
        int iD = c1Var.d();
        int iC = c1Var.c();
        int iB = c1Var.b(view);
        int iA = c1Var.a(view);
        g2 g2Var = (g2) this.f2062b;
        g2Var.f2110b = iD;
        g2Var.c = iC;
        g2Var.d = iB;
        g2Var.f2111e = iA;
        g2Var.f2109a = 24579;
        return g2Var.a();
    }

    public void e(int i9, int i10) {
        int[] iArr = (int[]) this.f2061a;
        if (iArr == null || i9 >= iArr.length) {
            return;
        }
        int i11 = i9 + i10;
        b(i11);
        int[] iArr2 = (int[]) this.f2061a;
        System.arraycopy(iArr2, i9, iArr2, i11, (iArr2.length - i9) - i10);
        Arrays.fill((int[]) this.f2061a, i9, i11, -1);
        ArrayList arrayList = (ArrayList) this.f2062b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f2062b).get(size);
            int i12 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2014a;
            if (i12 >= i9) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2014a = i12 + i10;
            }
        }
    }

    public void f(int i9, int i10) {
        int[] iArr = (int[]) this.f2061a;
        if (iArr == null || i9 >= iArr.length) {
            return;
        }
        int i11 = i9 + i10;
        b(i11);
        int[] iArr2 = (int[]) this.f2061a;
        System.arraycopy(iArr2, i11, iArr2, i9, (iArr2.length - i9) - i10);
        int[] iArr3 = (int[]) this.f2061a;
        Arrays.fill(iArr3, iArr3.length - i10, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f2062b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f2062b).get(size);
            int i12 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2014a;
            if (i12 >= i9) {
                if (i12 < i11) {
                    ((ArrayList) this.f2062b).remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2014a = i12 - i10;
                }
            }
        }
    }
}
