package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.heytap.mcssdk.constant.MessageConstant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends a1 implements n1 {
    public final d0 A;
    public final e0 B;
    public final int C;
    public final int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f0 f1800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.emoji2.text.f f1801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1806w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1807x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1808y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public SavedState f1809z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new g0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1812c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.f1810a);
            parcel.writeInt(this.f1811b);
            parcel.writeInt(this.f1812c ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i7) {
        this.f1799p = 1;
        this.f1803t = false;
        this.f1804u = false;
        this.f1805v = false;
        this.f1806w = true;
        this.f1807x = -1;
        this.f1808y = Integer.MIN_VALUE;
        this.f1809z = null;
        this.A = new d0();
        this.B = new e0();
        this.C = 2;
        this.D = new int[2];
        e1(i7);
        c(null);
        if (this.f1803t) {
            this.f1803t = false;
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public void B0(RecyclerView recyclerView, int i7) {
        h0 h0Var = new h0(recyclerView.getContext());
        h0Var.f2000a = i7;
        C0(h0Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public boolean D0() {
        return this.f1809z == null && this.f1802s == this.f1805v;
    }

    public void E0(p1 p1Var, int[] iArr) {
        int i7;
        int iL = p1Var.f2019a != -1 ? this.f1801r.l() : 0;
        if (this.f1800q.f1916f == -1) {
            i7 = 0;
        } else {
            i7 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i7;
    }

    public void F0(p1 p1Var, f0 f0Var, v vVar) {
        int i7 = f0Var.d;
        if (i7 < 0 || i7 >= p1Var.b()) {
            return;
        }
        vVar.a(i7, Math.max(0, f0Var.f1917g));
    }

    public final int G0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        androidx.emoji2.text.f fVar = this.f1801r;
        boolean z10 = !this.f1806w;
        return pa.e.d(p1Var, fVar, N0(z10), M0(z10), this, this.f1806w);
    }

    public final int H0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        androidx.emoji2.text.f fVar = this.f1801r;
        boolean z10 = !this.f1806w;
        return pa.e.e(p1Var, fVar, N0(z10), M0(z10), this, this.f1806w, this.f1804u);
    }

    public final int I0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        androidx.emoji2.text.f fVar = this.f1801r;
        boolean z10 = !this.f1806w;
        return pa.e.f(p1Var, fVar, N0(z10), M0(z10), this, this.f1806w);
    }

    public final int J0(int i7) {
        if (i7 == 1) {
            return (this.f1799p != 1 && X0()) ? 1 : -1;
        }
        if (i7 == 2) {
            return (this.f1799p != 1 && X0()) ? -1 : 1;
        }
        if (i7 == 17) {
            return this.f1799p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i7 == 33) {
            return this.f1799p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i7 != 66) {
            return (i7 == 130 && this.f1799p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f1799p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void K0() {
        if (this.f1800q == null) {
            f0 f0Var = new f0();
            f0Var.f1912a = true;
            f0Var.f1918h = 0;
            f0Var.f1919i = 0;
            f0Var.f1920k = null;
            this.f1800q = f0Var;
        }
    }

    public final int L0(i1 i1Var, f0 f0Var, p1 p1Var, boolean z10) {
        int i7 = f0Var.f1914c;
        int i10 = f0Var.f1917g;
        if (i10 != Integer.MIN_VALUE) {
            if (i7 < 0) {
                f0Var.f1917g = i10 + i7;
            }
            a1(i1Var, f0Var);
        }
        int i11 = f0Var.f1914c + f0Var.f1918h;
        while (true) {
            if ((!f0Var.f1921l && i11 <= 0) || !f0Var.b(p1Var)) {
                break;
            }
            e0 e0Var = this.B;
            e0Var.f1909a = 0;
            e0Var.f1910b = false;
            e0Var.f1911c = false;
            e0Var.d = false;
            Y0(i1Var, p1Var, f0Var, e0Var);
            if (!e0Var.f1910b) {
                int i12 = f0Var.f1913b;
                int i13 = e0Var.f1909a;
                f0Var.f1913b = (f0Var.f1916f * i13) + i12;
                if (!e0Var.f1911c || f0Var.f1920k != null || !p1Var.f2024g) {
                    f0Var.f1914c -= i13;
                    i11 -= i13;
                }
                int i14 = f0Var.f1917g;
                if (i14 != Integer.MIN_VALUE) {
                    int i15 = i14 + i13;
                    f0Var.f1917g = i15;
                    int i16 = f0Var.f1914c;
                    if (i16 < 0) {
                        f0Var.f1917g = i15 + i16;
                    }
                    a1(i1Var, f0Var);
                }
                if (z10 && e0Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i7 - f0Var.f1914c;
    }

    public final View M0(boolean z10) {
        return this.f1804u ? R0(0, v(), z10, true) : R0(v() - 1, -1, z10, true);
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean N() {
        return true;
    }

    public final View N0(boolean z10) {
        return this.f1804u ? R0(v() - 1, -1, z10, true) : R0(0, v(), z10, true);
    }

    public final int O0() {
        View viewR0 = R0(0, v(), false, true);
        if (viewR0 == null) {
            return -1;
        }
        return a1.J(viewR0);
    }

    public final int P0() {
        View viewR0 = R0(v() - 1, -1, false, true);
        if (viewR0 == null) {
            return -1;
        }
        return a1.J(viewR0);
    }

    public final View Q0(int i7, int i10) {
        int i11;
        int i12;
        K0();
        if (i10 <= i7 && i10 >= i7) {
            return u(i7);
        }
        if (this.f1801r.e(u(i7)) < this.f1801r.k()) {
            i11 = 16644;
            i12 = 16388;
        } else {
            i11 = 4161;
            i12 = MessageConstant.MessageType.MESSAGE_NOTIFICATION;
        }
        return this.f1799p == 0 ? this.f1844c.c(i7, i10, i11, i12) : this.d.c(i7, i10, i11, i12);
    }

    public final View R0(int i7, int i10, boolean z10, boolean z11) {
        K0();
        int i11 = z10 ? 24579 : 320;
        int i12 = z11 ? 320 : 0;
        return this.f1799p == 0 ? this.f1844c.c(i7, i10, i11, i12) : this.d.c(i7, i10, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View S0(i1 i1Var, p1 p1Var, boolean z10, boolean z11) {
        int i7;
        int iV;
        int i10;
        K0();
        int iV2 = v();
        if (z11) {
            iV = v() - 1;
            i7 = -1;
            i10 = -1;
        } else {
            i7 = iV2;
            iV = 0;
            i10 = 1;
        }
        int iB = p1Var.b();
        int iK = this.f1801r.k();
        int iG = this.f1801r.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i7) {
            View viewU = u(iV);
            int iJ = a1.J(viewU);
            int iE = this.f1801r.e(viewU);
            int iB2 = this.f1801r.b(viewU);
            if (iJ >= 0 && iJ < iB) {
                if (!((b1) viewU.getLayoutParams()).f1860a.isRemoved()) {
                    boolean z12 = iB2 <= iK && iE < iK;
                    boolean z13 = iE >= iG && iB2 > iG;
                    if (!z12 && !z13) {
                        return viewU;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewU;
                        } else if (view == null) {
                            view = viewU;
                        }
                    } else if (z12) {
                        view2 = viewU;
                    } else if (view == null) {
                        view = viewU;
                    }
                } else if (view3 == null) {
                    view3 = viewU;
                }
            }
            iV += i10;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void T(RecyclerView recyclerView) {
    }

    public final int T0(int i7, i1 i1Var, p1 p1Var, boolean z10) {
        int iG;
        int iG2 = this.f1801r.g() - i7;
        if (iG2 <= 0) {
            return 0;
        }
        int i10 = -d1(-iG2, i1Var, p1Var);
        int i11 = i7 + i10;
        if (!z10 || (iG = this.f1801r.g() - i11) <= 0) {
            return i10;
        }
        this.f1801r.o(iG);
        return iG + i10;
    }

    @Override // androidx.recyclerview.widget.a1
    public View U(View view, int i7, i1 i1Var, p1 p1Var) {
        int iJ0;
        View viewQ0;
        c1();
        if (v() != 0 && (iJ0 = J0(i7)) != Integer.MIN_VALUE) {
            K0();
            g1(iJ0, (int) (this.f1801r.l() * 0.33333334f), false, p1Var);
            f0 f0Var = this.f1800q;
            f0Var.f1917g = Integer.MIN_VALUE;
            f0Var.f1912a = false;
            L0(i1Var, f0Var, p1Var, true);
            if (iJ0 == -1) {
                viewQ0 = this.f1804u ? Q0(v() - 1, -1) : Q0(0, v());
            } else {
                viewQ0 = this.f1804u ? Q0(0, v()) : Q0(v() - 1, -1);
            }
            View viewW0 = iJ0 == -1 ? W0() : V0();
            if (!viewW0.hasFocusable()) {
                return viewQ0;
            }
            if (viewQ0 != null) {
                return viewW0;
            }
        }
        return null;
    }

    public final int U0(int i7, i1 i1Var, p1 p1Var, boolean z10) {
        int iK;
        int iK2 = i7 - this.f1801r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i10 = -d1(iK2, i1Var, p1Var);
        int i11 = i7 + i10;
        if (!z10 || (iK = i11 - this.f1801r.k()) <= 0) {
            return i10;
        }
        this.f1801r.o(-iK);
        return i10 - iK;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void V(AccessibilityEvent accessibilityEvent) {
        super.V(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(O0());
            accessibilityEvent.setToIndex(P0());
        }
    }

    public final View V0() {
        return u(this.f1804u ? 0 : v() - 1);
    }

    public final View W0() {
        return u(this.f1804u ? v() - 1 : 0);
    }

    public final boolean X0() {
        return E() == 1;
    }

    public void Y0(i1 i1Var, p1 p1Var, f0 f0Var, e0 e0Var) {
        int I;
        int i7;
        int iD;
        int i10;
        int iD2;
        View viewC = f0Var.c(i1Var);
        if (viewC == null) {
            e0Var.f1910b = true;
            return;
        }
        b1 b1Var = (b1) viewC.getLayoutParams();
        if (f0Var.f1920k == null) {
            if (this.f1804u == (f0Var.f1916f == -1)) {
                b(viewC, -1, false);
            } else {
                b(viewC, 0, false);
            }
        } else {
            if (this.f1804u == (f0Var.f1916f == -1)) {
                b(viewC, -1, true);
            } else {
                b(viewC, 0, true);
            }
        }
        b1 b1Var2 = (b1) viewC.getLayoutParams();
        Rect itemDecorInsetsForChild = this.f1843b.getItemDecorInsetsForChild(viewC);
        int i11 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
        int i12 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
        int iW = a1.w(this.f1853n, this.f1851l, H() + G() + ((ViewGroup.MarginLayoutParams) b1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) b1Var2).rightMargin + i11, ((ViewGroup.MarginLayoutParams) b1Var2).width, d());
        int iW2 = a1.w(this.f1854o, this.f1852m, F() + I() + ((ViewGroup.MarginLayoutParams) b1Var2).topMargin + ((ViewGroup.MarginLayoutParams) b1Var2).bottomMargin + i12, ((ViewGroup.MarginLayoutParams) b1Var2).height, e());
        if (y0(viewC, iW, iW2, b1Var2)) {
            viewC.measure(iW, iW2);
        }
        e0Var.f1909a = this.f1801r.c(viewC);
        if (this.f1799p == 1) {
            if (X0()) {
                iD = this.f1853n - H();
                iD2 = iD - this.f1801r.d(viewC);
            } else {
                int iG = G();
                iD = this.f1801r.d(viewC) + iG;
                iD2 = iG;
            }
            if (f0Var.f1916f == -1) {
                i10 = f0Var.f1913b;
                I = i10 - e0Var.f1909a;
            } else {
                I = f0Var.f1913b;
                i10 = e0Var.f1909a + I;
            }
        } else {
            I = I();
            int iD3 = this.f1801r.d(viewC) + I;
            if (f0Var.f1916f == -1) {
                iD = f0Var.f1913b;
                i7 = iD - e0Var.f1909a;
            } else {
                i7 = f0Var.f1913b;
                iD = e0Var.f1909a + i7;
            }
            int i13 = i7;
            i10 = iD3;
            iD2 = i13;
        }
        a1.P(viewC, iD2, I, iD, i10);
        if (b1Var.f1860a.isRemoved() || b1Var.f1860a.isUpdated()) {
            e0Var.f1911c = true;
        }
        e0Var.d = viewC.hasFocusable();
    }

    public void Z0(i1 i1Var, p1 p1Var, d0 d0Var, int i7) {
    }

    @Override // androidx.recyclerview.widget.n1
    public final PointF a(int i7) {
        if (v() == 0) {
            return null;
        }
        int i10 = (i7 < a1.J(u(0))) != this.f1804u ? -1 : 1;
        return this.f1799p == 0 ? new PointF(i10, 0.0f) : new PointF(0.0f, i10);
    }

    public final void a1(i1 i1Var, f0 f0Var) {
        if (!f0Var.f1912a || f0Var.f1921l) {
            return;
        }
        int i7 = f0Var.f1917g;
        int i10 = f0Var.f1919i;
        if (f0Var.f1916f == -1) {
            int iV = v();
            if (i7 < 0) {
                return;
            }
            int iF = (this.f1801r.f() - i7) + i10;
            if (this.f1804u) {
                for (int i11 = 0; i11 < iV; i11++) {
                    View viewU = u(i11);
                    if (this.f1801r.e(viewU) < iF || this.f1801r.n(viewU) < iF) {
                        b1(i1Var, 0, i11);
                        return;
                    }
                }
                return;
            }
            int i12 = iV - 1;
            for (int i13 = i12; i13 >= 0; i13--) {
                View viewU2 = u(i13);
                if (this.f1801r.e(viewU2) < iF || this.f1801r.n(viewU2) < iF) {
                    b1(i1Var, i12, i13);
                    return;
                }
            }
            return;
        }
        if (i7 < 0) {
            return;
        }
        int i14 = i7 - i10;
        int iV2 = v();
        if (!this.f1804u) {
            for (int i15 = 0; i15 < iV2; i15++) {
                View viewU3 = u(i15);
                if (this.f1801r.b(viewU3) > i14 || this.f1801r.m(viewU3) > i14) {
                    b1(i1Var, 0, i15);
                    return;
                }
            }
            return;
        }
        int i16 = iV2 - 1;
        for (int i17 = i16; i17 >= 0; i17--) {
            View viewU4 = u(i17);
            if (this.f1801r.b(viewU4) > i14 || this.f1801r.m(viewU4) > i14) {
                b1(i1Var, i16, i17);
                return;
            }
        }
    }

    public final void b1(i1 i1Var, int i7, int i10) {
        if (i7 == i10) {
            return;
        }
        if (i10 <= i7) {
            while (i7 > i10) {
                View viewU = u(i7);
                n0(i7);
                i1Var.g(viewU);
                i7--;
            }
            return;
        }
        for (int i11 = i10 - 1; i11 >= i7; i11--) {
            View viewU2 = u(i11);
            n0(i11);
            i1Var.g(viewU2);
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void c(String str) {
        RecyclerView recyclerView;
        if (this.f1809z != null || (recyclerView = this.f1843b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    public final void c1() {
        if (this.f1799p == 1 || !X0()) {
            this.f1804u = this.f1803t;
        } else {
            this.f1804u = !this.f1803t;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean d() {
        return this.f1799p == 0;
    }

    public final int d1(int i7, i1 i1Var, p1 p1Var) {
        if (v() != 0 && i7 != 0) {
            K0();
            this.f1800q.f1912a = true;
            int i10 = i7 > 0 ? 1 : -1;
            int iAbs = Math.abs(i7);
            g1(i10, iAbs, true, p1Var);
            f0 f0Var = this.f1800q;
            int iL0 = L0(i1Var, f0Var, p1Var, false) + f0Var.f1917g;
            if (iL0 >= 0) {
                if (iAbs > iL0) {
                    i7 = i10 * iL0;
                }
                this.f1801r.o(-i7);
                this.f1800q.j = i7;
                return i7;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean e() {
        return this.f1799p == 1;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0213  */
    /* JADX WARN: Code duplicated, block: B:126:0x0216 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x021a  */
    /* JADX WARN: Code duplicated, block: B:130:0x021d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x021f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0223  */
    /* JADX WARN: Code duplicated, block: B:135:0x0227  */
    /* JADX WARN: Code duplicated, block: B:137:0x022e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0234  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    @Override // androidx.recyclerview.widget.a1
    public void e0(i1 i1Var, p1 p1Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z10;
        boolean z11;
        View viewS0;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z12;
        boolean z13;
        b1 b1Var;
        int i7;
        int iE2;
        int i10;
        int i11;
        List list;
        int i12;
        int i13;
        int iT0;
        int i14;
        View viewQ;
        int iE3;
        int iG2;
        int i15;
        int i16 = -1;
        if (!(this.f1809z == null && this.f1807x == -1) && p1Var.b() == 0) {
            k0(i1Var);
            return;
        }
        SavedState savedState = this.f1809z;
        if (savedState != null && (i15 = savedState.f1810a) >= 0) {
            this.f1807x = i15;
        }
        K0();
        this.f1800q.f1912a = false;
        c1();
        RecyclerView recyclerView2 = this.f1843b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f1842a.f1951c.contains(focusedChild)) {
            focusedChild = null;
        }
        d0 d0Var = this.A;
        if (!d0Var.f1890e || this.f1807x != -1 || this.f1809z != null) {
            d0Var.d();
            d0Var.d = this.f1804u ^ this.f1805v;
            if (p1Var.f2024g || (i7 = this.f1807x) == -1) {
                if (v() != 0) {
                    recyclerView = this.f1843b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f1842a.f1951c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        b1Var = (b1) focusedChild2.getLayoutParams();
                        if (!b1Var.f1860a.isRemoved() || b1Var.f1860a.getLayoutPosition() < 0 || b1Var.f1860a.getLayoutPosition() >= p1Var.b()) {
                            z10 = this.f1802s;
                            z11 = this.f1805v;
                            if (z10 == z11 || (viewS0 = S0(i1Var, p1Var, d0Var.d, z11)) == null) {
                                d0Var.a();
                                if (this.f1805v) {
                                    iB = p1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                d0Var.f1888b = iB;
                            } else {
                                d0Var.b(viewS0, a1.J(viewS0));
                                if (!p1Var.f2024g && D0()) {
                                    iE = this.f1801r.e(viewS0);
                                    iB2 = this.f1801r.b(viewS0);
                                    iK = this.f1801r.k();
                                    iG = this.f1801r.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z12 || z13) {
                                        if (d0Var.d) {
                                            iK = iG;
                                        }
                                        d0Var.f1889c = iK;
                                    }
                                }
                            }
                        } else {
                            d0Var.c(focusedChild2, a1.J(focusedChild2));
                        }
                    } else {
                        z10 = this.f1802s;
                        z11 = this.f1805v;
                        if (z10 == z11) {
                            d0Var.a();
                            if (this.f1805v) {
                                iB = p1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            d0Var.f1888b = iB;
                        } else {
                            d0Var.b(viewS0, a1.J(viewS0));
                            if (!p1Var.f2024g) {
                                iE = this.f1801r.e(viewS0);
                                iB2 = this.f1801r.b(viewS0);
                                iK = this.f1801r.k();
                                iG = this.f1801r.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (d0Var.d) {
                                        iK = iG;
                                    }
                                    d0Var.f1889c = iK;
                                } else {
                                    if (d0Var.d) {
                                        iK = iG;
                                    }
                                    d0Var.f1889c = iK;
                                }
                            }
                        }
                    }
                } else {
                    d0Var.a();
                    if (this.f1805v) {
                        iB = p1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    d0Var.f1888b = iB;
                }
            } else if (i7 < 0 || i7 >= p1Var.b()) {
                this.f1807x = -1;
                this.f1808y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.f1843b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        b1Var = (b1) focusedChild2.getLayoutParams();
                        if (b1Var.f1860a.isRemoved()) {
                            z10 = this.f1802s;
                            z11 = this.f1805v;
                            if (z10 == z11) {
                                d0Var.a();
                                if (this.f1805v) {
                                    iB = p1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                d0Var.f1888b = iB;
                            } else {
                                d0Var.b(viewS0, a1.J(viewS0));
                                if (!p1Var.f2024g) {
                                    iE = this.f1801r.e(viewS0);
                                    iB2 = this.f1801r.b(viewS0);
                                    iK = this.f1801r.k();
                                    iG = this.f1801r.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (d0Var.d) {
                                            iK = iG;
                                        }
                                        d0Var.f1889c = iK;
                                    } else {
                                        if (d0Var.d) {
                                            iK = iG;
                                        }
                                        d0Var.f1889c = iK;
                                    }
                                }
                            }
                        } else {
                            z10 = this.f1802s;
                            z11 = this.f1805v;
                            if (z10 == z11) {
                                d0Var.a();
                                if (this.f1805v) {
                                    iB = p1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                d0Var.f1888b = iB;
                            } else {
                                d0Var.b(viewS0, a1.J(viewS0));
                                if (!p1Var.f2024g) {
                                    iE = this.f1801r.e(viewS0);
                                    iB2 = this.f1801r.b(viewS0);
                                    iK = this.f1801r.k();
                                    iG = this.f1801r.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (d0Var.d) {
                                            iK = iG;
                                        }
                                        d0Var.f1889c = iK;
                                    } else {
                                        if (d0Var.d) {
                                            iK = iG;
                                        }
                                        d0Var.f1889c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = this.f1802s;
                        z11 = this.f1805v;
                        if (z10 == z11) {
                            d0Var.a();
                            if (this.f1805v) {
                                iB = p1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            d0Var.f1888b = iB;
                        } else {
                            d0Var.b(viewS0, a1.J(viewS0));
                            if (!p1Var.f2024g) {
                                iE = this.f1801r.e(viewS0);
                                iB2 = this.f1801r.b(viewS0);
                                iK = this.f1801r.k();
                                iG = this.f1801r.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (d0Var.d) {
                                        iK = iG;
                                    }
                                    d0Var.f1889c = iK;
                                } else {
                                    if (d0Var.d) {
                                        iK = iG;
                                    }
                                    d0Var.f1889c = iK;
                                }
                            }
                        }
                    }
                } else {
                    d0Var.a();
                    if (this.f1805v) {
                        iB = p1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    d0Var.f1888b = iB;
                }
            } else {
                int i17 = this.f1807x;
                d0Var.f1888b = i17;
                SavedState savedState2 = this.f1809z;
                if (savedState2 != null && savedState2.f1810a >= 0) {
                    boolean z14 = savedState2.f1812c;
                    d0Var.d = z14;
                    if (z14) {
                        d0Var.f1889c = this.f1801r.g() - this.f1809z.f1811b;
                    } else {
                        d0Var.f1889c = this.f1801r.k() + this.f1809z.f1811b;
                    }
                } else if (this.f1808y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i17);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            d0Var.d = (this.f1807x < a1.J(u(0))) == this.f1804u;
                        }
                        d0Var.a();
                    } else if (this.f1801r.c(viewQ2) > this.f1801r.l()) {
                        d0Var.a();
                    } else if (this.f1801r.e(viewQ2) - this.f1801r.k() < 0) {
                        d0Var.f1889c = this.f1801r.k();
                        d0Var.d = false;
                    } else if (this.f1801r.g() - this.f1801r.b(viewQ2) < 0) {
                        d0Var.f1889c = this.f1801r.g();
                        d0Var.d = true;
                    } else {
                        if (d0Var.d) {
                            int iB3 = this.f1801r.b(viewQ2);
                            androidx.emoji2.text.f fVar = this.f1801r;
                            iE2 = (Integer.MIN_VALUE == fVar.f1380a ? 0 : fVar.l() - fVar.f1380a) + iB3;
                        } else {
                            iE2 = this.f1801r.e(viewQ2);
                        }
                        d0Var.f1889c = iE2;
                    }
                } else {
                    boolean z15 = this.f1804u;
                    d0Var.d = z15;
                    if (z15) {
                        d0Var.f1889c = this.f1801r.g() - this.f1808y;
                    } else {
                        d0Var.f1889c = this.f1801r.k() + this.f1808y;
                    }
                }
            }
            d0Var.f1890e = true;
        } else if (focusedChild != null && (this.f1801r.e(focusedChild) >= this.f1801r.g() || this.f1801r.b(focusedChild) <= this.f1801r.k())) {
            d0Var.c(focusedChild, a1.J(focusedChild));
        }
        f0 f0Var = this.f1800q;
        f0Var.f1916f = f0Var.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(p1Var, iArr);
        int iK2 = this.f1801r.k() + Math.max(0, iArr[0]);
        int iH = this.f1801r.h() + Math.max(0, iArr[1]);
        if (p1Var.f2024g && (i14 = this.f1807x) != -1 && this.f1808y != Integer.MIN_VALUE && (viewQ = q(i14)) != null) {
            if (this.f1804u) {
                iG2 = this.f1801r.g() - this.f1801r.b(viewQ);
                iE3 = this.f1808y;
            } else {
                iE3 = this.f1801r.e(viewQ) - this.f1801r.k();
                iG2 = this.f1808y;
            }
            int i18 = iG2 - iE3;
            if (i18 > 0) {
                iK2 += i18;
            } else {
                iH -= i18;
            }
        }
        if (!d0Var.d ? !this.f1804u : this.f1804u) {
            i16 = 1;
        }
        Z0(i1Var, p1Var, d0Var, i16);
        p(i1Var);
        this.f1800q.f1921l = this.f1801r.i() == 0 && this.f1801r.f() == 0;
        this.f1800q.getClass();
        this.f1800q.f1919i = 0;
        if (d0Var.d) {
            i1(d0Var.f1888b, d0Var.f1889c);
            f0 f0Var2 = this.f1800q;
            f0Var2.f1918h = iK2;
            L0(i1Var, f0Var2, p1Var, false);
            f0 f0Var3 = this.f1800q;
            i11 = f0Var3.f1913b;
            int i19 = f0Var3.d;
            int i20 = f0Var3.f1914c;
            if (i20 > 0) {
                iH += i20;
            }
            h1(d0Var.f1888b, d0Var.f1889c);
            f0 f0Var4 = this.f1800q;
            f0Var4.f1918h = iH;
            f0Var4.d += f0Var4.f1915e;
            L0(i1Var, f0Var4, p1Var, false);
            f0 f0Var5 = this.f1800q;
            i10 = f0Var5.f1913b;
            int i21 = f0Var5.f1914c;
            if (i21 > 0) {
                i1(i19, i11);
                f0 f0Var6 = this.f1800q;
                f0Var6.f1918h = i21;
                L0(i1Var, f0Var6, p1Var, false);
                i11 = this.f1800q.f1913b;
            }
        } else {
            h1(d0Var.f1888b, d0Var.f1889c);
            f0 f0Var7 = this.f1800q;
            f0Var7.f1918h = iH;
            L0(i1Var, f0Var7, p1Var, false);
            f0 f0Var8 = this.f1800q;
            i10 = f0Var8.f1913b;
            int i22 = f0Var8.d;
            int i23 = f0Var8.f1914c;
            if (i23 > 0) {
                iK2 += i23;
            }
            i1(d0Var.f1888b, d0Var.f1889c);
            f0 f0Var9 = this.f1800q;
            f0Var9.f1918h = iK2;
            f0Var9.d += f0Var9.f1915e;
            L0(i1Var, f0Var9, p1Var, false);
            f0 f0Var10 = this.f1800q;
            int i24 = f0Var10.f1913b;
            int i25 = f0Var10.f1914c;
            if (i25 > 0) {
                h1(i22, i10);
                f0 f0Var11 = this.f1800q;
                f0Var11.f1918h = i25;
                L0(i1Var, f0Var11, p1Var, false);
                i10 = this.f1800q.f1913b;
            }
            i11 = i24;
        }
        if (v() > 0) {
            if (this.f1804u ^ this.f1805v) {
                int iT1 = T0(i10, i1Var, p1Var, true);
                i12 = i11 + iT1;
                i13 = i10 + iT1;
                iT0 = U0(i12, i1Var, p1Var, false);
            } else {
                int iU0 = U0(i11, i1Var, p1Var, true);
                i12 = i11 + iU0;
                i13 = i10 + iU0;
                iT0 = T0(i13, i1Var, p1Var, false);
            }
            i11 = i12 + iT0;
            i10 = i13 + iT0;
        }
        if (p1Var.f2027k && v() != 0 && !p1Var.f2024g && D0()) {
            List list2 = i1Var.d;
            int size = list2.size();
            int iJ = a1.J(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i26 = 0; i26 < size; i26++) {
                s1 s1Var = (s1) list2.get(i26);
                if (!s1Var.isRemoved()) {
                    if ((s1Var.getLayoutPosition() < iJ) != this.f1804u) {
                        iC += this.f1801r.c(s1Var.itemView);
                    } else {
                        iC2 += this.f1801r.c(s1Var.itemView);
                    }
                }
            }
            this.f1800q.f1920k = list2;
            if (iC > 0) {
                i1(a1.J(W0()), i11);
                f0 f0Var12 = this.f1800q;
                f0Var12.f1918h = iC;
                f0Var12.f1914c = 0;
                f0Var12.a(null);
                L0(i1Var, this.f1800q, p1Var, false);
            }
            if (iC2 > 0) {
                h1(a1.J(V0()), i10);
                f0 f0Var13 = this.f1800q;
                f0Var13.f1918h = iC2;
                f0Var13.f1914c = 0;
                list = null;
                f0Var13.a(null);
                L0(i1Var, this.f1800q, p1Var, false);
            } else {
                list = null;
            }
            this.f1800q.f1920k = list;
        }
        if (p1Var.f2024g) {
            d0Var.d();
        } else {
            androidx.emoji2.text.f fVar2 = this.f1801r;
            fVar2.f1380a = fVar2.l();
        }
        this.f1802s = this.f1805v;
    }

    public final void e1(int i7) {
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException(okio.a.f(i7, "invalid orientation:"));
        }
        c(null);
        if (i7 != this.f1799p || this.f1801r == null) {
            androidx.emoji2.text.f fVarA = androidx.emoji2.text.f.a(this, i7);
            this.f1801r = fVarA;
            this.A.f1887a = fVarA;
            this.f1799p = i7;
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public void f0(p1 p1Var) {
        this.f1809z = null;
        this.f1807x = -1;
        this.f1808y = Integer.MIN_VALUE;
        this.A.d();
    }

    public void f1(boolean z10) {
        c(null);
        if (this.f1805v == z10) {
            return;
        }
        this.f1805v = z10;
        p0();
    }

    @Override // androidx.recyclerview.widget.a1
    public final void g0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f1809z = savedState;
            if (this.f1807x != -1) {
                savedState.f1810a = -1;
            }
            p0();
        }
    }

    public final void g1(int i7, int i10, boolean z10, p1 p1Var) {
        int iK;
        this.f1800q.f1921l = this.f1801r.i() == 0 && this.f1801r.f() == 0;
        this.f1800q.f1916f = i7;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(p1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z11 = i7 == 1;
        f0 f0Var = this.f1800q;
        int i11 = z11 ? iMax2 : iMax;
        f0Var.f1918h = i11;
        if (!z11) {
            iMax = iMax2;
        }
        f0Var.f1919i = iMax;
        if (z11) {
            f0Var.f1918h = this.f1801r.h() + i11;
            View viewV0 = V0();
            f0 f0Var2 = this.f1800q;
            f0Var2.f1915e = this.f1804u ? -1 : 1;
            int iJ = a1.J(viewV0);
            f0 f0Var3 = this.f1800q;
            f0Var2.d = iJ + f0Var3.f1915e;
            f0Var3.f1913b = this.f1801r.b(viewV0);
            iK = this.f1801r.b(viewV0) - this.f1801r.g();
        } else {
            View viewW0 = W0();
            f0 f0Var4 = this.f1800q;
            f0Var4.f1918h = this.f1801r.k() + f0Var4.f1918h;
            f0 f0Var5 = this.f1800q;
            f0Var5.f1915e = this.f1804u ? 1 : -1;
            int iJ2 = a1.J(viewW0);
            f0 f0Var6 = this.f1800q;
            f0Var5.d = iJ2 + f0Var6.f1915e;
            f0Var6.f1913b = this.f1801r.e(viewW0);
            iK = (-this.f1801r.e(viewW0)) + this.f1801r.k();
        }
        f0 f0Var7 = this.f1800q;
        f0Var7.f1914c = i10;
        if (z10) {
            f0Var7.f1914c = i10 - iK;
        }
        f0Var7.f1917g = iK;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void h(int i7, int i10, p1 p1Var, v vVar) {
        if (this.f1799p != 0) {
            i7 = i10;
        }
        if (v() == 0 || i7 == 0) {
            return;
        }
        K0();
        g1(i7 > 0 ? 1 : -1, Math.abs(i7), true, p1Var);
        F0(p1Var, this.f1800q, vVar);
    }

    @Override // androidx.recyclerview.widget.a1
    public final Parcelable h0() {
        SavedState savedState = this.f1809z;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f1810a = savedState.f1810a;
            savedState2.f1811b = savedState.f1811b;
            savedState2.f1812c = savedState.f1812c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (v() <= 0) {
            savedState3.f1810a = -1;
            return savedState3;
        }
        K0();
        boolean z10 = this.f1802s ^ this.f1804u;
        savedState3.f1812c = z10;
        if (z10) {
            View viewV0 = V0();
            savedState3.f1811b = this.f1801r.g() - this.f1801r.b(viewV0);
            savedState3.f1810a = a1.J(viewV0);
            return savedState3;
        }
        View viewW0 = W0();
        savedState3.f1810a = a1.J(viewW0);
        savedState3.f1811b = this.f1801r.e(viewW0) - this.f1801r.k();
        return savedState3;
    }

    public final void h1(int i7, int i10) {
        this.f1800q.f1914c = this.f1801r.g() - i10;
        f0 f0Var = this.f1800q;
        f0Var.f1915e = this.f1804u ? -1 : 1;
        f0Var.d = i7;
        f0Var.f1916f = 1;
        f0Var.f1913b = i10;
        f0Var.f1917g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void i(int i7, v vVar) {
        boolean z10;
        int i10;
        SavedState savedState = this.f1809z;
        if (savedState == null || (i10 = savedState.f1810a) < 0) {
            c1();
            z10 = this.f1804u;
            i10 = this.f1807x;
            if (i10 == -1) {
                i10 = z10 ? i7 - 1 : 0;
            }
        } else {
            z10 = savedState.f1812c;
        }
        int i11 = z10 ? -1 : 1;
        for (int i12 = 0; i12 < this.C && i10 >= 0 && i10 < i7; i12++) {
            vVar.a(i10, 0);
            i10 += i11;
        }
    }

    public final void i1(int i7, int i10) {
        this.f1800q.f1914c = i10 - this.f1801r.k();
        f0 f0Var = this.f1800q;
        f0Var.d = i7;
        f0Var.f1915e = this.f1804u ? 1 : -1;
        f0Var.f1916f = -1;
        f0Var.f1913b = i10;
        f0Var.f1917g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.a1
    public final int j(p1 p1Var) {
        return G0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public int k(p1 p1Var) {
        return H0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public int l(p1 p1Var) {
        return I0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int m(p1 p1Var) {
        return G0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public int n(p1 p1Var) {
        return H0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public int o(p1 p1Var) {
        return I0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final View q(int i7) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iJ = i7 - a1.J(u(0));
        if (iJ >= 0 && iJ < iV) {
            View viewU = u(iJ);
            if (a1.J(viewU) == i7) {
                return viewU;
            }
        }
        return super.q(i7);
    }

    @Override // androidx.recyclerview.widget.a1
    public int q0(int i7, i1 i1Var, p1 p1Var) {
        if (this.f1799p == 1) {
            return 0;
        }
        return d1(i7, i1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public b1 r() {
        return new b1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void r0(int i7) {
        this.f1807x = i7;
        this.f1808y = Integer.MIN_VALUE;
        SavedState savedState = this.f1809z;
        if (savedState != null) {
            savedState.f1810a = -1;
        }
        p0();
    }

    @Override // androidx.recyclerview.widget.a1
    public int s0(int i7, i1 i1Var, p1 p1Var) {
        if (this.f1799p == 0) {
            return 0;
        }
        return d1(i7, i1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean z0() {
        if (this.f1852m != 1073741824 && this.f1851l != 1073741824) {
            int iV = v();
            for (int i7 = 0; i7 < iV; i7++) {
                ViewGroup.LayoutParams layoutParams = u(i7).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i7, int i10) {
        this.f1799p = 1;
        this.f1803t = false;
        this.f1804u = false;
        this.f1805v = false;
        this.f1806w = true;
        this.f1807x = -1;
        this.f1808y = Integer.MIN_VALUE;
        this.f1809z = null;
        this.A = new d0();
        this.B = new e0();
        this.C = 2;
        this.D = new int[2];
        z0 z0VarK = a1.K(context, attributeSet, i7, i10);
        e1(z0VarK.f2100a);
        boolean z10 = z0VarK.f2102c;
        c(null);
        if (z10 != this.f1803t) {
            this.f1803t = z10;
            p0();
        }
        f1(z0VarK.d);
    }
}
