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
    public a0 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7, i10);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new y();
        this.L = new Rect();
        q1(a1.K(context, attributeSet, i7, i10).f2101b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public boolean D0() {
        return this.f1809z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void F0(p1 p1Var, f0 f0Var, v vVar) {
        int iC = this.F;
        for (int i7 = 0; i7 < this.F && f0Var.b(p1Var) && iC > 0; i7++) {
            int i10 = f0Var.d;
            vVar.a(i10, Math.max(0, f0Var.f1917g));
            iC -= this.K.c(i10);
            f0Var.d += f0Var.f1915e;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final int L(i1 i1Var, p1 p1Var) {
        if (this.f1799p == 0) {
            return this.F;
        }
        if (p1Var.b() < 1) {
            return 0;
        }
        return m1(p1Var.b() - 1, i1Var, p1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View S0(i1 i1Var, p1 p1Var, boolean z10, boolean z11) {
        int i7;
        int iV;
        int iV2 = v();
        int i10 = 1;
        if (z11) {
            iV = v() - 1;
            i7 = -1;
            i10 = -1;
        } else {
            i7 = iV2;
            iV = 0;
        }
        int iB = p1Var.b();
        K0();
        int iK = this.f1801r.k();
        int iG = this.f1801r.g();
        View view = null;
        View view2 = null;
        while (iV != i7) {
            View viewU = u(iV);
            int iJ = a1.J(viewU);
            if (iJ >= 0 && iJ < iB && n1(iJ, i1Var, p1Var) == 0) {
                if (((b1) viewU.getLayoutParams()).f1860a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1801r.e(viewU) < iG && this.f1801r.b(viewU) >= iK) {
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

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View U(android.view.View r23, int r24, androidx.recyclerview.widget.i1 r25, androidx.recyclerview.widget.p1 r26) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.U(android.view.View, int, androidx.recyclerview.widget.i1, androidx.recyclerview.widget.p1):android.view.View");
    }

    @Override // androidx.recyclerview.widget.a1
    public final void Y(i1 i1Var, p1 p1Var, View view, j0.g gVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof z)) {
            X(view, gVar);
            return;
        }
        z zVar = (z) layoutParams;
        int iM1 = m1(zVar.f1860a.getLayoutPosition(), i1Var, p1Var);
        if (this.f1799p == 0) {
            gVar.j(j0.f.a(zVar.f2098e, zVar.f2099f, iM1, 1, false));
        } else {
            gVar.j(j0.f.a(iM1, 1, zVar.f2098e, zVar.f2099f, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void Y0(i1 i1Var, p1 p1Var, f0 f0Var, e0 e0Var) {
        int i7;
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
        int iJ = this.f1801r.j();
        boolean z10 = iJ != 1073741824;
        int i12 = v() > 0 ? this.G[this.F] : 0;
        if (z10) {
            r1();
        }
        boolean z11 = f0Var.f1915e == 1;
        int iN1 = this.F;
        if (!z11) {
            iN1 = n1(f0Var.d, i1Var, p1Var) + o1(f0Var.d, i1Var, p1Var);
        }
        int i13 = 0;
        while (i13 < this.F && f0Var.b(p1Var) && iN1 > 0) {
            int i14 = f0Var.d;
            int iO1 = o1(i14, i1Var, p1Var);
            if (iO1 > this.F) {
                throw new IllegalArgumentException(okio.a.l(a0.c.r("Item at position ", i14, iO1, " requires ", " spans but GridLayoutManager has only "), this.F, " spans."));
            }
            iN1 -= iO1;
            if (iN1 < 0 || (viewC = f0Var.c(i1Var)) == null) {
                break;
            }
            this.H[i13] = viewC;
            i13++;
        }
        if (i13 == 0) {
            e0Var.f1910b = true;
            return;
        }
        if (z11) {
            i11 = 1;
            i10 = i13;
            i7 = 0;
        } else {
            i7 = i13 - 1;
            i10 = -1;
            i11 = -1;
        }
        int i15 = 0;
        while (i7 != i10) {
            View view = this.H[i7];
            z zVar = (z) view.getLayoutParams();
            int iO2 = o1(a1.J(view), i1Var, p1Var);
            zVar.f2099f = iO2;
            zVar.f2098e = i15;
            i15 += iO2;
            i7 += i11;
        }
        float f2 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i13; i17++) {
            View view2 = this.H[i17];
            if (f0Var.f1920k != null) {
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
            RecyclerView recyclerView = this.f1843b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r10, r10, r10, r10);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view2));
            }
            p1(view2, iJ, r10);
            int iC = this.f1801r.c(view2);
            if (iC > i16) {
                i16 = iC;
            }
            float fD = (this.f1801r.d(view2) * 1.0f) / ((z) view2.getLayoutParams()).f2099f;
            if (fD > f2) {
                f2 = fD;
            }
        }
        if (z10) {
            j1(Math.max(Math.round(f2 * this.F), i12));
            i16 = 0;
            for (int i18 = 0; i18 < i13; i18++) {
                View view3 = this.H[i18];
                p1(view3, 1073741824, true);
                int iC2 = this.f1801r.c(view3);
                if (iC2 > i16) {
                    i16 = iC2;
                }
            }
        }
        for (int i19 = 0; i19 < i13; i19++) {
            View view4 = this.H[i19];
            if (this.f1801r.c(view4) != i16) {
                z zVar2 = (z) view4.getLayoutParams();
                Rect rect2 = zVar2.f1861b;
                int i20 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) zVar2).topMargin + ((ViewGroup.MarginLayoutParams) zVar2).bottomMargin;
                int i21 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) zVar2).leftMargin + ((ViewGroup.MarginLayoutParams) zVar2).rightMargin;
                int iL1 = l1(zVar2.f2098e, zVar2.f2099f);
                if (this.f1799p == 1) {
                    iW2 = a1.w(iL1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) zVar2).width, false);
                    iW = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iW = a1.w(iL1, 1073741824, i20, ((ViewGroup.MarginLayoutParams) zVar2).height, false);
                    iW2 = iMakeMeasureSpec;
                }
                if (A0(view4, iW2, iW, (b1) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        e0Var.f1909a = i16;
        if (this.f1799p != 1) {
            if (f0Var.f1916f == -1) {
                int i22 = f0Var.f1913b;
                iG = i22 - i16;
                iD = i22;
            } else {
                int i23 = f0Var.f1913b;
                iD = i23 + i16;
                iG = i23;
            }
            I = 0;
            iD2 = 0;
        } else if (f0Var.f1916f == -1) {
            iD2 = f0Var.f1913b;
            I = iD2 - i16;
            iG = 0;
            iD = 0;
        } else {
            int i24 = f0Var.f1913b;
            I = i24;
            iD = 0;
            iD2 = i24 + i16;
            iG = 0;
        }
        for (int i25 = 0; i25 < i13; i25++) {
            View view5 = this.H[i25];
            z zVar3 = (z) view5.getLayoutParams();
            if (this.f1799p != 1) {
                I = I() + this.G[zVar3.f2098e];
                iD2 = this.f1801r.d(view5) + I;
            } else if (X0()) {
                int iG2 = G() + this.G[this.F - zVar3.f2098e];
                iD = iG2;
                iG = iG2 - this.f1801r.d(view5);
            } else {
                iG = G() + this.G[zVar3.f2098e];
                iD = this.f1801r.d(view5) + iG;
            }
            a1.P(view5, iG, I, iD, iD2);
            if (zVar3.f1860a.isRemoved() || zVar3.f1860a.isUpdated()) {
                e0Var.f1911c = true;
            }
            e0Var.d = view5.hasFocusable() | e0Var.d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void Z(int i7, int i10) {
        this.K.d();
        this.K.f1840b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Z0(i1 i1Var, p1 p1Var, d0 d0Var, int i7) {
        r1();
        if (p1Var.b() > 0 && !p1Var.f2024g) {
            boolean z10 = i7 == 1;
            int iN1 = n1(d0Var.f1888b, i1Var, p1Var);
            if (z10) {
                while (iN1 > 0) {
                    int i10 = d0Var.f1888b;
                    if (i10 <= 0) {
                        break;
                    }
                    int i11 = i10 - 1;
                    d0Var.f1888b = i11;
                    iN1 = n1(i11, i1Var, p1Var);
                }
            } else {
                int iB = p1Var.b() - 1;
                int i12 = d0Var.f1888b;
                while (i12 < iB) {
                    int i13 = i12 + 1;
                    int iN2 = n1(i13, i1Var, p1Var);
                    if (iN2 <= iN1) {
                        break;
                    }
                    i12 = i13;
                    iN1 = iN2;
                }
                d0Var.f1888b = i12;
            }
        }
        k1();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void a0() {
        this.K.d();
        this.K.f1840b.clear();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void b0(int i7, int i10) {
        this.K.d();
        this.K.f1840b.clear();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void c0(int i7, int i10) {
        this.K.d();
        this.K.f1840b.clear();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void d0(int i7, int i10) {
        this.K.d();
        this.K.f1840b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public void e0(i1 i1Var, p1 p1Var) {
        boolean z10 = p1Var.f2024g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z10) {
            int iV = v();
            for (int i7 = 0; i7 < iV; i7++) {
                z zVar = (z) u(i7).getLayoutParams();
                int layoutPosition = zVar.f1860a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, zVar.f2099f);
                sparseIntArray.put(layoutPosition, zVar.f2098e);
            }
        }
        super.e0(i1Var, p1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean f(b1 b1Var) {
        return b1Var instanceof z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final void f0(p1 p1Var) {
        super.f0(p1Var);
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void f1(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.f1(false);
    }

    public final void j1(int i7) {
        int i10;
        int[] iArr = this.G;
        int i11 = this.F;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i7) {
            iArr = new int[i11 + 1];
        }
        int i12 = 0;
        iArr[0] = 0;
        int i13 = i7 / i11;
        int i14 = i7 % i11;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final int k(p1 p1Var) {
        return H0(p1Var);
    }

    public final void k1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final int l(p1 p1Var) {
        return I0(p1Var);
    }

    public final int l1(int i7, int i10) {
        if (this.f1799p != 1 || !X0()) {
            int[] iArr = this.G;
            return iArr[i10 + i7] - iArr[i7];
        }
        int[] iArr2 = this.G;
        int i11 = this.F;
        return iArr2[i11 - i7] - iArr2[(i11 - i7) - i10];
    }

    public final int m1(int i7, i1 i1Var, p1 p1Var) {
        if (!p1Var.f2024g) {
            return this.K.a(i7, this.F);
        }
        int iB = i1Var.b(i7);
        if (iB != -1) {
            return this.K.a(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i7);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final int n(p1 p1Var) {
        return H0(p1Var);
    }

    public final int n1(int i7, i1 i1Var, p1 p1Var) {
        if (!p1Var.f2024g) {
            a0 a0Var = this.K;
            int i10 = this.F;
            if (!a0Var.f1841c) {
                return a0Var.b(i7, i10);
            }
            SparseIntArray sparseIntArray = a0Var.f1839a;
            int i11 = sparseIntArray.get(i7, -1);
            if (i11 != -1) {
                return i11;
            }
            int iB = a0Var.b(i7, i10);
            sparseIntArray.put(i7, iB);
            return iB;
        }
        int i12 = this.J.get(i7, -1);
        if (i12 != -1) {
            return i12;
        }
        int iB2 = i1Var.b(i7);
        if (iB2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i7);
            return 0;
        }
        a0 a0Var2 = this.K;
        int i13 = this.F;
        if (!a0Var2.f1841c) {
            return a0Var2.b(iB2, i13);
        }
        SparseIntArray sparseIntArray2 = a0Var2.f1839a;
        int i14 = sparseIntArray2.get(iB2, -1);
        if (i14 != -1) {
            return i14;
        }
        int iB3 = a0Var2.b(iB2, i13);
        sparseIntArray2.put(iB2, iB3);
        return iB3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final int o(p1 p1Var) {
        return I0(p1Var);
    }

    public final int o1(int i7, i1 i1Var, p1 p1Var) {
        if (!p1Var.f2024g) {
            return this.K.c(i7);
        }
        int i10 = this.I.get(i7, -1);
        if (i10 != -1) {
            return i10;
        }
        int iB = i1Var.b(i7);
        if (iB != -1) {
            return this.K.c(iB);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i7);
        return 1;
    }

    public final void p1(View view, int i7, boolean z10) {
        int iW;
        int iW2;
        z zVar = (z) view.getLayoutParams();
        Rect rect = zVar.f1861b;
        int i10 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) zVar).topMargin + ((ViewGroup.MarginLayoutParams) zVar).bottomMargin;
        int i11 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) zVar).leftMargin + ((ViewGroup.MarginLayoutParams) zVar).rightMargin;
        int iL1 = l1(zVar.f2098e, zVar.f2099f);
        if (this.f1799p == 1) {
            iW2 = a1.w(iL1, i7, i11, ((ViewGroup.MarginLayoutParams) zVar).width, false);
            iW = a1.w(this.f1801r.l(), this.f1852m, i10, ((ViewGroup.MarginLayoutParams) zVar).height, true);
        } else {
            int iW3 = a1.w(iL1, i7, i10, ((ViewGroup.MarginLayoutParams) zVar).height, false);
            int iW4 = a1.w(this.f1801r.l(), this.f1851l, i11, ((ViewGroup.MarginLayoutParams) zVar).width, true);
            iW = iW3;
            iW2 = iW4;
        }
        b1 b1Var = (b1) view.getLayoutParams();
        if (z10 ? A0(view, iW2, iW, b1Var) : y0(view, iW2, iW, b1Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final int q0(int i7, i1 i1Var, p1 p1Var) {
        r1();
        k1();
        return super.q0(i7, i1Var, p1Var);
    }

    public final void q1(int i7) {
        if (i7 == this.F) {
            return;
        }
        this.E = true;
        if (i7 < 1) {
            throw new IllegalArgumentException(okio.a.f(i7, "Span count should be at least 1. Provided "));
        }
        this.F = i7;
        this.K.d();
        p0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final b1 r() {
        return this.f1799p == 0 ? new z(-2, -1) : new z(-1, -2);
    }

    public final void r1() {
        int iF;
        int I;
        if (this.f1799p == 1) {
            iF = this.f1853n - H();
            I = G();
        } else {
            iF = this.f1854o - F();
            I = I();
        }
        j1(iF - I);
    }

    @Override // androidx.recyclerview.widget.a1
    public final b1 s(Context context, AttributeSet attributeSet) {
        z zVar = new z(context, attributeSet);
        zVar.f2098e = -1;
        zVar.f2099f = 0;
        return zVar;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public final int s0(int i7, i1 i1Var, p1 p1Var) {
        r1();
        k1();
        return super.s0(i7, i1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final b1 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            z zVar = new z((ViewGroup.MarginLayoutParams) layoutParams);
            zVar.f2098e = -1;
            zVar.f2099f = 0;
            return zVar;
        }
        z zVar2 = new z(layoutParams);
        zVar2.f2098e = -1;
        zVar2.f2099f = 0;
        return zVar2;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void v0(int i7, int i10, Rect rect) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.v0(i7, i10, rect);
        }
        int iH = H() + G();
        int iF = F() + I();
        if (this.f1799p == 1) {
            int iHeight = rect.height() + iF;
            RecyclerView recyclerView = this.f1843b;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            iG2 = a1.g(i10, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = a1.g(i7, iArr[iArr.length - 1] + iH, this.f1843b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iH;
            RecyclerView recyclerView2 = this.f1843b;
            WeakHashMap weakHashMap2 = i0.o0.f6329a;
            iG = a1.g(i7, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = a1.g(i10, iArr2[iArr2.length - 1] + iF, this.f1843b.getMinimumHeight());
        }
        this.f1843b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int x(i1 i1Var, p1 p1Var) {
        if (this.f1799p == 1) {
            return this.F;
        }
        if (p1Var.b() < 1) {
            return 0;
        }
        return m1(p1Var.b() - 1, i1Var, p1Var) + 1;
    }

    public GridLayoutManager(int i7, int i10) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new y();
        this.L = new Rect();
        q1(i7);
    }

    public GridLayoutManager(int i7) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new y();
        this.L = new Rect();
        q1(i7);
    }
}
