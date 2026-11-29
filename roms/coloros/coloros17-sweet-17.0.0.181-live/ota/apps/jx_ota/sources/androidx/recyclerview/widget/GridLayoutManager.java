package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public e0 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new c0();
        this.L = new Rect();
        q1(e1.K(context, attributeSet, i9, i10).f2060b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public boolean D0() {
        return this.f1998z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void F0(t1 t1Var, j0 j0Var, z zVar) {
        int iD = this.F;
        for (int i9 = 0; i9 < this.F && j0Var.b(t1Var) && iD > 0; i9++) {
            int i10 = j0Var.d;
            zVar.a(i10, Math.max(0, j0Var.f2134g));
            iD -= this.K.d(i10);
            j0Var.d += j0Var.f2132e;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final int L(m1 m1Var, t1 t1Var) {
        if (this.f1989p == 0) {
            return this.F;
        }
        if (t1Var.b() < 1) {
            return 0;
        }
        return m1(t1Var.b() - 1, m1Var, t1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View S0(m1 m1Var, t1 t1Var, boolean z10, boolean z11) {
        int i9;
        int iV;
        int iV2 = v();
        int i10 = 1;
        if (z11) {
            iV = v() - 1;
            i9 = -1;
            i10 = -1;
        } else {
            i9 = iV2;
            iV = 0;
        }
        int iB = t1Var.b();
        K0();
        int iK = this.f1991r.k();
        int iG = this.f1991r.g();
        View view = null;
        View view2 = null;
        while (iV != i9) {
            View viewU = u(iV);
            int iJ = e1.J(viewU);
            if (iJ >= 0 && iJ < iB && n1(iJ, m1Var, t1Var) == 0) {
                if (((f1) viewU.getLayoutParams()).f2095a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1991r.e(viewU) < iG && this.f1991r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            iV += i10;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x011a  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L55;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View U(android.view.View r23, int r24, androidx.recyclerview.widget.m1 r25, androidx.recyclerview.widget.t1 r26) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.U(android.view.View, int, androidx.recyclerview.widget.m1, androidx.recyclerview.widget.t1):android.view.View");
    }

    @Override // androidx.recyclerview.widget.e1
    public final void Y(m1 m1Var, t1 t1Var, View view, a0.e eVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof d0)) {
            X(view, eVar);
            return;
        }
        d0 d0Var = (d0) layoutParams;
        int iM1 = m1(d0Var.f2095a.getLayoutPosition(), m1Var, t1Var);
        if (this.f1989p == 0) {
            eVar.i(com.coui.appcompat.progressbar.o.g(d0Var.f2057e, d0Var.f2058f, iM1, 1, false));
        } else {
            eVar.i(com.coui.appcompat.progressbar.o.g(iM1, 1, d0Var.f2057e, d0Var.f2058f, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void Y0(m1 m1Var, t1 t1Var, j0 j0Var, i0 i0Var) {
        int i9;
        int i10;
        int i11;
        int iD;
        int iG;
        int I;
        int iD2;
        int iW;
        int iW2;
        ?? r10;
        View viewC;
        int iJ = this.f1991r.j();
        boolean z10 = iJ != 1073741824;
        int i12 = v() > 0 ? this.G[this.F] : 0;
        if (z10) {
            r1();
        }
        boolean z11 = j0Var.f2132e == 1;
        int iN1 = this.F;
        if (!z11) {
            iN1 = n1(j0Var.d, m1Var, t1Var) + o1(j0Var.d, m1Var, t1Var);
        }
        int i13 = 0;
        while (i13 < this.F && j0Var.b(t1Var) && iN1 > 0) {
            int i14 = j0Var.d;
            int iO1 = o1(i14, m1Var, t1Var);
            if (iO1 > this.F) {
                throw new IllegalArgumentException(dc.a.h(androidx.view.e.t("Item at position ", i14, " requires ", iO1, " spans but GridLayoutManager has only "), this.F, " spans."));
            }
            iN1 -= iO1;
            if (iN1 < 0 || (viewC = j0Var.c(m1Var)) == null) {
                break;
            }
            this.H[i13] = viewC;
            i13++;
        }
        if (i13 == 0) {
            i0Var.f2129b = true;
            return;
        }
        if (z11) {
            i11 = 1;
            i10 = i13;
            i9 = 0;
        } else {
            i9 = i13 - 1;
            i10 = -1;
            i11 = -1;
        }
        int i15 = 0;
        while (i9 != i10) {
            View view = this.H[i9];
            d0 d0Var = (d0) view.getLayoutParams();
            int iO2 = o1(e1.J(view), m1Var, t1Var);
            d0Var.f2058f = iO2;
            d0Var.f2057e = i15;
            i15 += iO2;
            i9 += i11;
        }
        float f3 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i13; i17++) {
            View view2 = this.H[i17];
            if (j0Var.f2138k != null) {
                r10 = 0;
                r10 = 0;
                if (z11) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z11) {
                r10 = 0;
                b(view2, -1, false);
            } else {
                r10 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f2081b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r10, r10, r10, r10);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view2));
            }
            p1(view2, iJ, r10);
            int iC = this.f1991r.c(view2);
            if (iC > i16) {
                i16 = iC;
            }
            float fD = (this.f1991r.d(view2) * 1.0f) / ((d0) view2.getLayoutParams()).f2058f;
            if (fD > f3) {
                f3 = fD;
            }
        }
        if (z10) {
            j1(Math.max(Math.round(f3 * this.F), i12));
            i16 = 0;
            for (int i18 = 0; i18 < i13; i18++) {
                View view3 = this.H[i18];
                p1(view3, 1073741824, true);
                int iC2 = this.f1991r.c(view3);
                if (iC2 > i16) {
                    i16 = iC2;
                }
            }
        }
        for (int i19 = 0; i19 < i13; i19++) {
            View view4 = this.H[i19];
            if (this.f1991r.c(view4) != i16) {
                d0 d0Var2 = (d0) view4.getLayoutParams();
                Rect rect2 = d0Var2.f2096b;
                int i20 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) d0Var2).topMargin + ((ViewGroup.MarginLayoutParams) d0Var2).bottomMargin;
                int i21 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) d0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) d0Var2).rightMargin;
                int iL1 = l1(d0Var2.f2057e, d0Var2.f2058f);
                if (this.f1989p == 1) {
                    iW2 = e1.w(iL1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) d0Var2).width, false);
                    iW = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iW = e1.w(iL1, 1073741824, i20, ((ViewGroup.MarginLayoutParams) d0Var2).height, false);
                    iW2 = iMakeMeasureSpec;
                }
                if (A0(view4, iW2, iW, (f1) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        i0Var.f2128a = i16;
        if (this.f1989p != 1) {
            if (j0Var.f2133f == -1) {
                int i22 = j0Var.f2131b;
                iG = i22 - i16;
                iD = i22;
            } else {
                int i23 = j0Var.f2131b;
                iD = i23 + i16;
                iG = i23;
            }
            I = 0;
            iD2 = 0;
        } else if (j0Var.f2133f == -1) {
            iD2 = j0Var.f2131b;
            I = iD2 - i16;
            iG = 0;
            iD = 0;
        } else {
            int i24 = j0Var.f2131b;
            I = i24;
            iD = 0;
            iD2 = i24 + i16;
            iG = 0;
        }
        for (int i25 = 0; i25 < i13; i25++) {
            View view5 = this.H[i25];
            d0 d0Var3 = (d0) view5.getLayoutParams();
            if (this.f1989p != 1) {
                I = I() + this.G[d0Var3.f2057e];
                iD2 = this.f1991r.d(view5) + I;
            } else if (X0()) {
                int iG2 = G() + this.G[this.F - d0Var3.f2057e];
                iD = iG2;
                iG = iG2 - this.f1991r.d(view5);
            } else {
                iG = G() + this.G[d0Var3.f2057e];
                iD = this.f1991r.d(view5) + iG;
            }
            e1.P(view5, iG, I, iD, iD2);
            if (d0Var3.f2095a.isRemoved() || d0Var3.f2095a.isUpdated()) {
                i0Var.c = true;
            }
            i0Var.d = view5.hasFocusable() | i0Var.d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.e1
    public final void Z(int i9, int i10) {
        this.K.e();
        ((SparseIntArray) this.K.c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Z0(m1 m1Var, t1 t1Var, h0 h0Var, int i9) {
        r1();
        if (t1Var.b() > 0 && !t1Var.f2223g) {
            boolean z10 = i9 == 1;
            int iN1 = n1(h0Var.f2122b, m1Var, t1Var);
            if (z10) {
                while (iN1 > 0) {
                    int i10 = h0Var.f2122b;
                    if (i10 <= 0) {
                        break;
                    }
                    int i11 = i10 - 1;
                    h0Var.f2122b = i11;
                    iN1 = n1(i11, m1Var, t1Var);
                }
            } else {
                int iB = t1Var.b() - 1;
                int i12 = h0Var.f2122b;
                while (i12 < iB) {
                    int i13 = i12 + 1;
                    int iN2 = n1(i13, m1Var, t1Var);
                    if (iN2 <= iN1) {
                        break;
                    }
                    i12 = i13;
                    iN1 = iN2;
                }
                h0Var.f2122b = i12;
            }
        }
        k1();
    }

    @Override // androidx.recyclerview.widget.e1
    public final void a0() {
        this.K.e();
        ((SparseIntArray) this.K.c).clear();
    }

    @Override // androidx.recyclerview.widget.e1
    public final void b0(int i9, int i10) {
        this.K.e();
        ((SparseIntArray) this.K.c).clear();
    }

    @Override // androidx.recyclerview.widget.e1
    public final void c0(int i9, int i10) {
        this.K.e();
        ((SparseIntArray) this.K.c).clear();
    }

    @Override // androidx.recyclerview.widget.e1
    public final void d0(int i9, int i10) {
        this.K.e();
        ((SparseIntArray) this.K.c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public void e0(m1 m1Var, t1 t1Var) {
        boolean z10 = t1Var.f2223g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z10) {
            int iV = v();
            for (int i9 = 0; i9 < iV; i9++) {
                d0 d0Var = (d0) u(i9).getLayoutParams();
                int layoutPosition = d0Var.f2095a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, d0Var.f2058f);
                sparseIntArray.put(layoutPosition, d0Var.f2057e);
            }
        }
        super.e0(m1Var, t1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean f(f1 f1Var) {
        return f1Var instanceof d0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final void f0(t1 t1Var) {
        super.f0(t1Var);
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void f1(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.f1(false);
    }

    public final void j1(int i9) {
        int i10;
        int[] iArr = this.G;
        int i11 = this.F;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i9) {
            iArr = new int[i11 + 1];
        }
        int i12 = 0;
        iArr[0] = 0;
        int i13 = i9 / i11;
        int i14 = i9 % i11;
        int i15 = 0;
        for (int i16 = 1; i16 <= i11; i16++) {
            i12 += i14;
            if (i12 <= 0 || i11 - i12 >= i14) {
                i10 = i13;
            } else {
                i10 = i13 + 1;
                i12 -= i11;
            }
            i15 += i10;
            iArr[i16] = i15;
        }
        this.G = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final int k(t1 t1Var) {
        return H0(t1Var);
    }

    public final void k1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final int l(t1 t1Var) {
        return I0(t1Var);
    }

    public final int l1(int i9, int i10) {
        if (this.f1989p != 1 || !X0()) {
            int[] iArr = this.G;
            return iArr[i10 + i9] - iArr[i9];
        }
        int[] iArr2 = this.G;
        int i11 = this.F;
        return iArr2[i11 - i9] - iArr2[(i11 - i9) - i10];
    }

    public final int m1(int i9, m1 m1Var, t1 t1Var) {
        if (!t1Var.f2223g) {
            return this.K.b(i9, this.F);
        }
        int iB = m1Var.b(i9);
        if (iB != -1) {
            return this.K.b(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i9);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final int n(t1 t1Var) {
        return H0(t1Var);
    }

    public final int n1(int i9, m1 m1Var, t1 t1Var) {
        if (!t1Var.f2223g) {
            e0 e0Var = this.K;
            int i10 = this.F;
            if (!e0Var.f2078a) {
                return e0Var.c(i9, i10);
            }
            SparseIntArray sparseIntArray = (SparseIntArray) e0Var.f2079b;
            int i11 = sparseIntArray.get(i9, -1);
            if (i11 != -1) {
                return i11;
            }
            int iC = e0Var.c(i9, i10);
            sparseIntArray.put(i9, iC);
            return iC;
        }
        int i12 = this.J.get(i9, -1);
        if (i12 != -1) {
            return i12;
        }
        int iB = m1Var.b(i9);
        if (iB == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i9);
            return 0;
        }
        e0 e0Var2 = this.K;
        int i13 = this.F;
        if (!e0Var2.f2078a) {
            return e0Var2.c(iB, i13);
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) e0Var2.f2079b;
        int i14 = sparseIntArray2.get(iB, -1);
        if (i14 != -1) {
            return i14;
        }
        int iC2 = e0Var2.c(iB, i13);
        sparseIntArray2.put(iB, iC2);
        return iC2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final int o(t1 t1Var) {
        return I0(t1Var);
    }

    public final int o1(int i9, m1 m1Var, t1 t1Var) {
        if (!t1Var.f2223g) {
            return this.K.d(i9);
        }
        int i10 = this.I.get(i9, -1);
        if (i10 != -1) {
            return i10;
        }
        int iB = m1Var.b(i9);
        if (iB != -1) {
            return this.K.d(iB);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i9);
        return 1;
    }

    public final void p1(View view, int i9, boolean z10) {
        int iW;
        int iW2;
        d0 d0Var = (d0) view.getLayoutParams();
        Rect rect = d0Var.f2096b;
        int i10 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) d0Var).topMargin + ((ViewGroup.MarginLayoutParams) d0Var).bottomMargin;
        int i11 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) d0Var).leftMargin + ((ViewGroup.MarginLayoutParams) d0Var).rightMargin;
        int iL1 = l1(d0Var.f2057e, d0Var.f2058f);
        if (this.f1989p == 1) {
            iW2 = e1.w(iL1, i9, i11, ((ViewGroup.MarginLayoutParams) d0Var).width, false);
            iW = e1.w(this.f1991r.l(), this.f2090m, i10, ((ViewGroup.MarginLayoutParams) d0Var).height, true);
        } else {
            int iW3 = e1.w(iL1, i9, i10, ((ViewGroup.MarginLayoutParams) d0Var).height, false);
            int iW4 = e1.w(this.f1991r.l(), this.f2089l, i11, ((ViewGroup.MarginLayoutParams) d0Var).width, true);
            iW = iW3;
            iW2 = iW4;
        }
        f1 f1Var = (f1) view.getLayoutParams();
        if (z10 ? A0(view, iW2, iW, f1Var) : y0(view, iW2, iW, f1Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final int q0(int i9, m1 m1Var, t1 t1Var) {
        r1();
        k1();
        return super.q0(i9, m1Var, t1Var);
    }

    public final void q1(int i9) {
        if (i9 == this.F) {
            return;
        }
        this.E = true;
        if (i9 < 1) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "Span count should be at least 1. Provided "));
        }
        this.F = i9;
        this.K.e();
        p0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final f1 r() {
        return this.f1989p == 0 ? new d0(-2, -1) : new d0(-1, -2);
    }

    public final void r1() {
        int iF;
        int I;
        if (this.f1989p == 1) {
            iF = this.f2091n - H();
            I = G();
        } else {
            iF = this.f2092o - F();
            I = I();
        }
        j1(iF - I);
    }

    @Override // androidx.recyclerview.widget.e1
    public final f1 s(Context context, AttributeSet attributeSet) {
        d0 d0Var = new d0(context, attributeSet);
        d0Var.f2057e = -1;
        d0Var.f2058f = 0;
        return d0Var;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public final int s0(int i9, m1 m1Var, t1 t1Var) {
        r1();
        k1();
        return super.s0(i9, m1Var, t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final f1 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            d0 d0Var = new d0((ViewGroup.MarginLayoutParams) layoutParams);
            d0Var.f2057e = -1;
            d0Var.f2058f = 0;
            return d0Var;
        }
        d0 d0Var2 = new d0(layoutParams);
        d0Var2.f2057e = -1;
        d0Var2.f2058f = 0;
        return d0Var2;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void v0(int i9, int i10, Rect rect) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.v0(i9, i10, rect);
        }
        int iH = H() + G();
        int iF = F() + I();
        if (this.f1989p == 1) {
            int iHeight = rect.height() + iF;
            RecyclerView recyclerView = this.f2081b;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            iG2 = e1.g(i10, iHeight, androidx.core.view.e0.d(recyclerView));
            int[] iArr = this.G;
            iG = e1.g(i9, iArr[iArr.length - 1] + iH, androidx.core.view.e0.e(this.f2081b));
        } else {
            int iWidth = rect.width() + iH;
            RecyclerView recyclerView2 = this.f2081b;
            WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
            iG = e1.g(i9, iWidth, androidx.core.view.e0.e(recyclerView2));
            int[] iArr2 = this.G;
            iG2 = e1.g(i10, iArr2[iArr2.length - 1] + iF, androidx.core.view.e0.d(this.f2081b));
        }
        this.f2081b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int x(m1 m1Var, t1 t1Var) {
        if (this.f1989p == 1) {
            return this.F;
        }
        if (t1Var.b() < 1) {
            return 0;
        }
        return m1(t1Var.b() - 1, m1Var, t1Var) + 1;
    }

    public GridLayoutManager(int i9, int i10) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new c0();
        this.L = new Rect();
        q1(i9);
    }

    public GridLayoutManager(int i9) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new c0();
        this.L = new Rect();
        q1(i9);
    }
}
