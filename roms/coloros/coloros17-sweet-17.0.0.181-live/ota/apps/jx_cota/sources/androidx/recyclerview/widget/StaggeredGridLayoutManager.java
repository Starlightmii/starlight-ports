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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends a1 implements n1 {
    public final z1 B;
    public final int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final w1 H;
    public final boolean I;
    public int[] J;
    public final q K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b2[] f1815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.emoji2.text.f f1816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.emoji2.text.f f1817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1818t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1819u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c0 f1820v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1821w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BitSet f1823y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1822x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1824z = -1;
    public int A = Integer.MIN_VALUE;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a2();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1830c;
        public int[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1831e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f1832f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f1833g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1834h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1835i;
        public boolean j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.f1828a);
            parcel.writeInt(this.f1829b);
            parcel.writeInt(this.f1830c);
            if (this.f1830c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.f1831e);
            if (this.f1831e > 0) {
                parcel.writeIntArray(this.f1832f);
            }
            parcel.writeInt(this.f1834h ? 1 : 0);
            parcel.writeInt(this.f1835i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.f1833g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i7, int i10) {
        this.f1814p = -1;
        this.f1821w = false;
        z1 z1Var = new z1();
        this.B = z1Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new w1(this);
        this.I = true;
        this.K = new q(1, this);
        z0 z0VarK = a1.K(context, attributeSet, i7, i10);
        int i11 = z0VarK.f2100a;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i11 != this.f1818t) {
            this.f1818t = i11;
            androidx.emoji2.text.f fVar = this.f1816r;
            this.f1816r = this.f1817s;
            this.f1817s = fVar;
            p0();
        }
        int i12 = z0VarK.f2101b;
        c(null);
        if (i12 != this.f1814p) {
            z1Var.a();
            p0();
            this.f1814p = i12;
            this.f1823y = new BitSet(this.f1814p);
            this.f1815q = new b2[this.f1814p];
            for (int i13 = 0; i13 < this.f1814p; i13++) {
                this.f1815q[i13] = new b2(this, i13);
            }
            p0();
        }
        boolean z10 = z0VarK.f2102c;
        c(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.f1834h != z10) {
            savedState.f1834h = z10;
        }
        this.f1821w = z10;
        p0();
        c0 c0Var = new c0();
        c0Var.f1869a = true;
        c0Var.f1873f = 0;
        c0Var.f1874g = 0;
        this.f1820v = c0Var;
        this.f1816r = androidx.emoji2.text.f.a(this, this.f1818t);
        this.f1817s = androidx.emoji2.text.f.a(this, 1 - this.f1818t);
    }

    public static int g1(int i7, int i10, int i11) {
        int mode;
        return (!(i10 == 0 && i11 == 0) && ((mode = View.MeasureSpec.getMode(i7)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i7) - i10) - i11), mode) : i7;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void B0(RecyclerView recyclerView, int i7) {
        h0 h0Var = new h0(recyclerView.getContext());
        h0Var.f2000a = i7;
        C0(h0Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean D0() {
        return this.F == null;
    }

    public final boolean E0() {
        int iN0;
        if (v() != 0 && this.C != 0 && this.f1847g) {
            if (this.f1822x) {
                iN0 = O0();
                N0();
            } else {
                iN0 = N0();
                O0();
            }
            z1 z1Var = this.B;
            if (iN0 == 0 && S0() != null) {
                z1Var.a();
                this.f1846f = true;
                p0();
                return true;
            }
        }
        return false;
    }

    public final int F0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        androidx.emoji2.text.f fVar = this.f1816r;
        boolean z10 = !this.I;
        return pa.e.d(p1Var, fVar, K0(z10), J0(z10), this, this.I);
    }

    public final int G0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        androidx.emoji2.text.f fVar = this.f1816r;
        boolean z10 = !this.I;
        return pa.e.e(p1Var, fVar, K0(z10), J0(z10), this, this.I, this.f1822x);
    }

    public final int H0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        androidx.emoji2.text.f fVar = this.f1816r;
        boolean z10 = !this.I;
        return pa.e.f(p1Var, fVar, K0(z10), J0(z10), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int I0(i1 i1Var, c0 c0Var, p1 p1Var) {
        b2 b2Var;
        ?? r10;
        int i7;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 1;
        this.f1823y.set(0, this.f1814p, true);
        c0 c0Var2 = this.f1820v;
        int i15 = c0Var2.f1876i ? c0Var.f1872e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : c0Var.f1872e == 1 ? c0Var.f1874g + c0Var.f1870b : c0Var.f1873f - c0Var.f1870b;
        int i16 = c0Var.f1872e;
        for (int i17 = 0; i17 < this.f1814p; i17++) {
            if (!this.f1815q[i17].f1863a.isEmpty()) {
                f1(this.f1815q[i17], i16, i15);
            }
        }
        int iG = this.f1822x ? this.f1816r.g() : this.f1816r.k();
        boolean z10 = false;
        while (true) {
            int i18 = c0Var.f1871c;
            if (((i18 < 0 || i18 >= p1Var.b()) ? i13 : i14) == 0 || (!c0Var2.f1876i && this.f1823y.isEmpty())) {
                break;
            }
            View view = i1Var.j(c0Var.f1871c, Long.MAX_VALUE).itemView;
            c0Var.f1871c += c0Var.d;
            x1 x1Var = (x1) view.getLayoutParams();
            int layoutPosition = x1Var.f1860a.getLayoutPosition();
            z1 z1Var = this.B;
            int[] iArr = (int[]) z1Var.f2103a;
            int i19 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i19 == -1) {
                if (W0(c0Var.f1872e)) {
                    i12 = this.f1814p - i14;
                    i11 = -1;
                    i10 = -1;
                } else {
                    i10 = i14;
                    i11 = this.f1814p;
                    i12 = i13;
                }
                b2 b2Var2 = null;
                if (c0Var.f1872e == i14) {
                    int iK2 = this.f1816r.k();
                    int i20 = Integer.MAX_VALUE;
                    while (i12 != i11) {
                        b2 b2Var3 = this.f1815q[i12];
                        int iF = b2Var3.f(iK2);
                        if (iF < i20) {
                            i20 = iF;
                            b2Var2 = b2Var3;
                        }
                        i12 += i10;
                    }
                } else {
                    int iG2 = this.f1816r.g();
                    int i21 = Integer.MIN_VALUE;
                    while (i12 != i11) {
                        b2 b2Var4 = this.f1815q[i12];
                        int iH2 = b2Var4.h(iG2);
                        if (iH2 > i21) {
                            b2Var2 = b2Var4;
                            i21 = iH2;
                        }
                        i12 += i10;
                    }
                }
                b2Var = b2Var2;
                z1Var.b(layoutPosition);
                ((int[]) z1Var.f2103a)[layoutPosition] = b2Var.f1866e;
            } else {
                b2Var = this.f1815q[i19];
            }
            x1Var.f2095e = b2Var;
            if (c0Var.f1872e == 1) {
                r10 = 0;
                b(view, -1, false);
            } else {
                r10 = 0;
                b(view, 0, false);
            }
            if (this.f1818t == 1) {
                i7 = 1;
                U0(view, a1.w(this.f1819u, this.f1851l, r10, ((ViewGroup.MarginLayoutParams) x1Var).width, r10), a1.w(this.f1854o, this.f1852m, F() + I(), ((ViewGroup.MarginLayoutParams) x1Var).height, true));
            } else {
                i7 = 1;
                U0(view, a1.w(this.f1853n, this.f1851l, H() + G(), ((ViewGroup.MarginLayoutParams) x1Var).width, true), a1.w(this.f1819u, this.f1852m, 0, ((ViewGroup.MarginLayoutParams) x1Var).height, false));
            }
            if (c0Var.f1872e == i7) {
                iC = b2Var.f(iG);
                iH = this.f1816r.c(view) + iC;
            } else {
                iH = b2Var.h(iG);
                iC = iH - this.f1816r.c(view);
            }
            if (c0Var.f1872e == 1) {
                b2 b2Var5 = x1Var.f2095e;
                b2Var5.getClass();
                x1 x1Var2 = (x1) view.getLayoutParams();
                x1Var2.f2095e = b2Var5;
                ArrayList arrayList = b2Var5.f1863a;
                arrayList.add(view);
                b2Var5.f1865c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    b2Var5.f1864b = Integer.MIN_VALUE;
                }
                if (x1Var2.f1860a.isRemoved() || x1Var2.f1860a.isUpdated()) {
                    b2Var5.d = b2Var5.f1867f.f1816r.c(view) + b2Var5.d;
                }
            } else {
                b2 b2Var6 = x1Var.f2095e;
                b2Var6.getClass();
                x1 x1Var3 = (x1) view.getLayoutParams();
                x1Var3.f2095e = b2Var6;
                ArrayList arrayList2 = b2Var6.f1863a;
                arrayList2.add(0, view);
                b2Var6.f1864b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    b2Var6.f1865c = Integer.MIN_VALUE;
                }
                if (x1Var3.f1860a.isRemoved() || x1Var3.f1860a.isUpdated()) {
                    b2Var6.d = b2Var6.f1867f.f1816r.c(view) + b2Var6.d;
                }
            }
            if (T0() && this.f1818t == 1) {
                iC2 = this.f1817s.g() - (((this.f1814p - 1) - b2Var.f1866e) * this.f1819u);
                iK = iC2 - this.f1817s.c(view);
            } else {
                iK = this.f1817s.k() + (b2Var.f1866e * this.f1819u);
                iC2 = this.f1817s.c(view) + iK;
            }
            if (this.f1818t == 1) {
                a1.P(view, iK, iC, iC2, iH);
            } else {
                a1.P(view, iC, iK, iH, iC2);
            }
            f1(b2Var, c0Var2.f1872e, i15);
            Y0(i1Var, c0Var2);
            if (c0Var2.f1875h && view.hasFocusable()) {
                this.f1823y.set(b2Var.f1866e, false);
            }
            i14 = 1;
            z10 = true;
            i13 = 0;
        }
        if (!z10) {
            Y0(i1Var, c0Var2);
        }
        int iK3 = c0Var2.f1872e == -1 ? this.f1816r.k() - Q0(this.f1816r.k()) : P0(this.f1816r.g()) - this.f1816r.g();
        if (iK3 > 0) {
            return Math.min(c0Var.f1870b, iK3);
        }
        return 0;
    }

    public final View J0(boolean z10) {
        int iK = this.f1816r.k();
        int iG = this.f1816r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.f1816r.e(viewU);
            int iB = this.f1816r.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z10) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View K0(boolean z10) {
        int iK = this.f1816r.k();
        int iG = this.f1816r.g();
        int iV = v();
        View view = null;
        for (int i7 = 0; i7 < iV; i7++) {
            View viewU = u(i7);
            int iE = this.f1816r.e(viewU);
            if (this.f1816r.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z10) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void L0(i1 i1Var, p1 p1Var, boolean z10) {
        int iG;
        int iP0 = P0(Integer.MIN_VALUE);
        if (iP0 != Integer.MIN_VALUE && (iG = this.f1816r.g() - iP0) > 0) {
            int i7 = iG - (-c1(-iG, i1Var, p1Var));
            if (!z10 || i7 <= 0) {
                return;
            }
            this.f1816r.o(i7);
        }
    }

    public final void M0(i1 i1Var, p1 p1Var, boolean z10) {
        int iK;
        int iQ0 = Q0(Integer.MAX_VALUE);
        if (iQ0 != Integer.MAX_VALUE && (iK = iQ0 - this.f1816r.k()) > 0) {
            int iC1 = iK - c1(iK, i1Var, p1Var);
            if (!z10 || iC1 <= 0) {
                return;
            }
            this.f1816r.o(-iC1);
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean N() {
        return this.C != 0;
    }

    public final int N0() {
        if (v() == 0) {
            return 0;
        }
        return a1.J(u(0));
    }

    public final int O0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return a1.J(u(iV - 1));
    }

    public final int P0(int i7) {
        int iF = this.f1815q[0].f(i7);
        for (int i10 = 1; i10 < this.f1814p; i10++) {
            int iF2 = this.f1815q[i10].f(i7);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void Q(int i7) {
        super.Q(i7);
        for (int i10 = 0; i10 < this.f1814p; i10++) {
            b2 b2Var = this.f1815q[i10];
            int i11 = b2Var.f1864b;
            if (i11 != Integer.MIN_VALUE) {
                b2Var.f1864b = i11 + i7;
            }
            int i12 = b2Var.f1865c;
            if (i12 != Integer.MIN_VALUE) {
                b2Var.f1865c = i12 + i7;
            }
        }
    }

    public final int Q0(int i7) {
        int iH = this.f1815q[0].h(i7);
        for (int i10 = 1; i10 < this.f1814p; i10++) {
            int iH2 = this.f1815q[i10].h(i7);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void R(int i7) {
        super.R(i7);
        for (int i10 = 0; i10 < this.f1814p; i10++) {
            b2 b2Var = this.f1815q[i10];
            int i11 = b2Var.f1864b;
            if (i11 != Integer.MIN_VALUE) {
                b2Var.f1864b = i11 + i7;
            }
            int i12 = b2Var.f1865c;
            if (i12 != Integer.MIN_VALUE) {
                b2Var.f1865c = i12 + i7;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[LOOP:0: B:25:0x003f->B:29:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[EDGE_INSN: B:30:0x0053->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[LOOP:1: B:34:0x0066->B:38:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0054 A[EDGE_INSN: B:64:0x0054->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x007b A[EDGE_INSN: B:66:0x007b->B:40:0x007b BREAK  A[LOOP:1: B:34:0x0066->B:38:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public final void R0(int i7, int i10, int i11) {
        int i12;
        int i13;
        z1 z1Var;
        int[] iArr;
        int iO0;
        ArrayList arrayList;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int size;
        int i14;
        int i15;
        int size2;
        int iO1 = this.f1822x ? O0() : N0();
        if (i11 == 8) {
            if (i7 < i10) {
                i12 = i10 + 1;
            } else {
                i12 = i7 + 1;
                i13 = i10;
            }
            z1Var = this.B;
            iArr = (int[]) z1Var.f2103a;
            if (iArr != null && i13 < iArr.length) {
                arrayList = (ArrayList) z1Var.f2104b;
                if (arrayList != null) {
                    if (arrayList == null) {
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                                break;
                            }
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2104b).get(size2);
                            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a == i13) {
                                break;
                            } else {
                                size2--;
                            }
                        }
                    } else {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                        break;
                    }
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                        ((ArrayList) z1Var.f2104b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                    }
                    size = ((ArrayList) z1Var.f2104b).size();
                    i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i14 = -1;
                            break;
                        } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2104b).get(i14)).f1825a >= i13) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    if (i14 != -1) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2104b).get(i14);
                        ((ArrayList) z1Var.f2104b).remove(i14);
                        i15 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f1825a;
                    } else {
                        i15 = -1;
                    }
                } else {
                    i15 = -1;
                }
                if (i15 == -1) {
                    int[] iArr2 = (int[]) z1Var.f2103a;
                    Arrays.fill(iArr2, i13, iArr2.length, -1);
                    int length = ((int[]) z1Var.f2103a).length;
                } else {
                    Arrays.fill((int[]) z1Var.f2103a, i13, Math.min(i15 + 1, ((int[]) z1Var.f2103a).length), -1);
                }
            }
            if (i11 != 1) {
                z1Var.e(i7, i10);
            } else if (i11 != 2) {
                z1Var.f(i7, i10);
            } else if (i11 == 8) {
                z1Var.f(i7, 1);
                z1Var.e(i10, 1);
            }
            if (i12 <= iO1) {
                return;
            }
            if (this.f1822x) {
                iO0 = N0();
            } else {
                iO0 = O0();
            }
            if (i13 <= iO0) {
                p0();
            }
        }
        i12 = i7 + i10;
        i13 = i7;
        z1Var = this.B;
        iArr = (int[]) z1Var.f2103a;
        if (iArr != null) {
            arrayList = (ArrayList) z1Var.f2104b;
            if (arrayList != null) {
                if (arrayList == null) {
                    size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 >= 0) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                            break;
                        }
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2104b).get(size2);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a == i13) {
                            break;
                            break;
                        }
                        size2--;
                    }
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                    break;
                }
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                    ((ArrayList) z1Var.f2104b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
                size = ((ArrayList) z1Var.f2104b).size();
                i14 = 0;
                while (true) {
                    if (i14 < size) {
                        i14 = -1;
                        break;
                    } else {
                        if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2104b).get(i14)).f1825a >= i13) {
                            break;
                            break;
                        }
                        i14++;
                    }
                }
                if (i14 != -1) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2104b).get(i14);
                    ((ArrayList) z1Var.f2104b).remove(i14);
                    i15 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3.f1825a;
                } else {
                    i15 = -1;
                }
            } else {
                i15 = -1;
            }
            if (i15 == -1) {
                int[] iArr3 = (int[]) z1Var.f2103a;
                Arrays.fill(iArr3, i13, iArr3.length, -1);
                int length2 = ((int[]) z1Var.f2103a).length;
            } else {
                Arrays.fill((int[]) z1Var.f2103a, i13, Math.min(i15 + 1, ((int[]) z1Var.f2103a).length), -1);
            }
        }
        if (i11 != 1) {
            z1Var.e(i7, i10);
        } else if (i11 != 2) {
            z1Var.f(i7, i10);
        } else if (i11 == 8) {
            z1Var.f(i7, 1);
            z1Var.e(i10, 1);
        }
        if (i12 <= iO1) {
            return;
        }
        if (this.f1822x) {
            iO0 = N0();
        } else {
            iO0 = O0();
        }
        if (i13 <= iO0) {
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void S() {
        this.B.a();
        for (int i7 = 0; i7 < this.f1814p; i7++) {
            this.f1815q[i7].b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View S0() {
        boolean z10;
        boolean z11;
        int iV = v();
        int i7 = iV - 1;
        BitSet bitSet = new BitSet(this.f1814p);
        bitSet.set(0, this.f1814p, true);
        byte b10 = (this.f1818t == 1 && T0()) ? (byte) 1 : (byte) -1;
        if (this.f1822x) {
            iV = -1;
        } else {
            i7 = 0;
        }
        int i10 = i7 < iV ? 1 : -1;
        while (i7 != iV) {
            View viewU = u(i7);
            x1 x1Var = (x1) viewU.getLayoutParams();
            if (bitSet.get(x1Var.f2095e.f1866e)) {
                b2 b2Var = x1Var.f2095e;
                if (this.f1822x) {
                    int i11 = b2Var.f1865c;
                    if (i11 == Integer.MIN_VALUE) {
                        b2Var.a();
                        i11 = b2Var.f1865c;
                    }
                    if (i11 < this.f1816r.g()) {
                        ArrayList arrayList = b2Var.f1863a;
                        ((x1) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return viewU;
                    }
                } else {
                    int i12 = b2Var.f1864b;
                    if (i12 == Integer.MIN_VALUE) {
                        View view = (View) b2Var.f1863a.get(0);
                        x1 x1Var2 = (x1) view.getLayoutParams();
                        b2Var.f1864b = b2Var.f1867f.f1816r.e(view);
                        x1Var2.getClass();
                        i12 = b2Var.f1864b;
                    }
                    if (i12 > this.f1816r.k()) {
                        ((x1) ((View) b2Var.f1863a.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                }
                bitSet.clear(x1Var.f2095e.f1866e);
            }
            i7 += i10;
            if (i7 != iV) {
                View viewU2 = u(i7);
                if (this.f1822x) {
                    int iB = this.f1816r.b(viewU);
                    int iB2 = this.f1816r.b(viewU2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (x1Var.f2095e.f1866e - ((x1) viewU2.getLayoutParams()).f2095e.f1866e < 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (b10 < 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10 != z11) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewU;
                }
                int iE = this.f1816r.e(viewU);
                int iE2 = this.f1816r.e(viewU2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (x1Var.f2095e.f1866e - ((x1) viewU2.getLayoutParams()).f2095e.f1866e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b10 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewU;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void T(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1843b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i7 = 0; i7 < this.f1814p; i7++) {
            this.f1815q[i7].b();
        }
        recyclerView.requestLayout();
    }

    public final boolean T0() {
        return E() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0046  */
    /* JADX WARN: Code duplicated, block: B:37:0x0051  */
    @Override // androidx.recyclerview.widget.a1
    public final View U(View view, int i7, i1 i1Var, p1 p1Var) {
        View viewFindContainingItemView;
        int i10;
        if (v() != 0) {
            RecyclerView recyclerView = this.f1843b;
            if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.f1842a.f1951c.contains(viewFindContainingItemView)) {
                viewFindContainingItemView = null;
            }
            if (viewFindContainingItemView != null) {
                b1();
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 17) {
                            if (i7 != 33) {
                                if (i7 == 66 ? this.f1818t == 0 : !(i7 != 130 || this.f1818t != 1)) {
                                    i10 = 1;
                                }
                            } else if (this.f1818t == 1) {
                                i10 = -1;
                            }
                            i10 = Integer.MIN_VALUE;
                        } else if (this.f1818t == 0) {
                            i10 = -1;
                        } else {
                            i10 = Integer.MIN_VALUE;
                        }
                    } else if (this.f1818t != 1 && T0()) {
                        i10 = -1;
                    } else {
                        i10 = 1;
                    }
                } else if (this.f1818t != 1 && T0()) {
                    i10 = 1;
                } else {
                    i10 = -1;
                }
                if (i10 != Integer.MIN_VALUE) {
                    x1 x1Var = (x1) viewFindContainingItemView.getLayoutParams();
                    x1Var.getClass();
                    b2 b2Var = x1Var.f2095e;
                    int iO0 = i10 == 1 ? O0() : N0();
                    e1(iO0, p1Var);
                    d1(i10);
                    c0 c0Var = this.f1820v;
                    c0Var.f1871c = c0Var.d + iO0;
                    c0Var.f1870b = (int) (this.f1816r.l() * 0.33333334f);
                    c0Var.f1875h = true;
                    c0Var.f1869a = false;
                    I0(i1Var, c0Var, p1Var);
                    this.D = this.f1822x;
                    View viewG = b2Var.g(iO0, i10);
                    if (viewG != null && viewG != viewFindContainingItemView) {
                        return viewG;
                    }
                    if (W0(i10)) {
                        for (int i11 = this.f1814p - 1; i11 >= 0; i11--) {
                            View viewG2 = this.f1815q[i11].g(iO0, i10);
                            if (viewG2 != null && viewG2 != viewFindContainingItemView) {
                                return viewG2;
                            }
                        }
                    } else {
                        for (int i12 = 0; i12 < this.f1814p; i12++) {
                            View viewG3 = this.f1815q[i12].g(iO0, i10);
                            if (viewG3 != null && viewG3 != viewFindContainingItemView) {
                                return viewG3;
                            }
                        }
                    }
                    boolean z10 = (this.f1821w ^ true) == (i10 == -1);
                    View viewQ = q(z10 ? b2Var.c() : b2Var.d());
                    if (viewQ != null && viewQ != viewFindContainingItemView) {
                        return viewQ;
                    }
                    if (W0(i10)) {
                        for (int i13 = this.f1814p - 1; i13 >= 0; i13--) {
                            if (i13 != b2Var.f1866e) {
                                View viewQ2 = q(z10 ? this.f1815q[i13].c() : this.f1815q[i13].d());
                                if (viewQ2 != null && viewQ2 != viewFindContainingItemView) {
                                    return viewQ2;
                                }
                            }
                        }
                    } else {
                        for (int i14 = 0; i14 < this.f1814p; i14++) {
                            View viewQ3 = q(z10 ? this.f1815q[i14].c() : this.f1815q[i14].d());
                            if (viewQ3 != null && viewQ3 != viewFindContainingItemView) {
                                return viewQ3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void U0(View view, int i7, int i10) {
        RecyclerView recyclerView = this.f1843b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
        x1 x1Var = (x1) view.getLayoutParams();
        int iG1 = g1(i7, ((ViewGroup.MarginLayoutParams) x1Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) x1Var).rightMargin + rect.right);
        int iG2 = g1(i10, ((ViewGroup.MarginLayoutParams) x1Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) x1Var).bottomMargin + rect.bottom);
        if (y0(view, iG1, iG2, x1Var)) {
            view.measure(iG1, iG2);
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void V(AccessibilityEvent accessibilityEvent) {
        super.V(accessibilityEvent);
        if (v() > 0) {
            View viewK0 = K0(false);
            View viewJ0 = J0(false);
            if (viewK0 == null || viewJ0 == null) {
                return;
            }
            int iJ = a1.J(viewK0);
            int iJ2 = a1.J(viewJ0);
            if (iJ < iJ2) {
                accessibilityEvent.setFromIndex(iJ);
                accessibilityEvent.setToIndex(iJ2);
            } else {
                accessibilityEvent.setFromIndex(iJ2);
                accessibilityEvent.setToIndex(iJ);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:255:0x0417  */
    /* JADX WARN: Code duplicated, block: B:266:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x01fc A[SYNTHETIC] */
    public final void V0(i1 i1Var, p1 p1Var, boolean z10) {
        boolean z11;
        SavedState savedState;
        int iV;
        int i7;
        int iJ;
        int iJ2;
        int iV2;
        int i10;
        boolean z12;
        SavedState savedState2 = this.F;
        w1 w1Var = this.H;
        if (!(savedState2 == null && this.f1824z == -1) && p1Var.b() == 0) {
            k0(i1Var);
            w1Var.a();
            return;
        }
        boolean z13 = (w1Var.f2087e && this.f1824z == -1 && this.F == null) ? false : true;
        z1 z1Var = this.B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = w1Var.f2089g;
        if (z13) {
            w1Var.a();
            SavedState savedState3 = this.F;
            if (savedState3 != null) {
                int i11 = savedState3.f1830c;
                if (i11 > 0) {
                    if (i11 == this.f1814p) {
                        for (int i12 = 0; i12 < this.f1814p; i12++) {
                            this.f1815q[i12].b();
                            SavedState savedState4 = this.F;
                            int iG = savedState4.d[i12];
                            if (iG != Integer.MIN_VALUE) {
                                iG += savedState4.f1835i ? this.f1816r.g() : this.f1816r.k();
                            }
                            b2 b2Var = this.f1815q[i12];
                            b2Var.f1864b = iG;
                            b2Var.f1865c = iG;
                        }
                    } else {
                        savedState3.d = null;
                        savedState3.f1830c = 0;
                        savedState3.f1831e = 0;
                        savedState3.f1832f = null;
                        savedState3.f1833g = null;
                        savedState3.f1828a = savedState3.f1829b;
                    }
                }
                SavedState savedState5 = this.F;
                this.E = savedState5.j;
                boolean z14 = savedState5.f1834h;
                c(null);
                SavedState savedState6 = this.F;
                if (savedState6 != null && savedState6.f1834h != z14) {
                    savedState6.f1834h = z14;
                }
                this.f1821w = z14;
                p0();
                b1();
                SavedState savedState7 = this.F;
                int i13 = savedState7.f1828a;
                if (i13 != -1) {
                    this.f1824z = i13;
                    w1Var.f2086c = savedState7.f1835i;
                } else {
                    w1Var.f2086c = this.f1822x;
                }
                if (savedState7.f1831e > 1) {
                    z1Var.f2103a = savedState7.f1832f;
                    z1Var.f2104b = savedState7.f1833g;
                }
            } else {
                b1();
                w1Var.f2086c = this.f1822x;
            }
            if (p1Var.f2024g || (i10 = this.f1824z) == -1) {
                if (this.D) {
                    int iB = p1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iJ2 = 0;
                            break;
                        }
                        iJ2 = a1.J(u(iV2));
                        if (iJ2 < 0 && iJ2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = p1Var.b();
                    iV = v();
                    i7 = 0;
                    while (true) {
                        if (i7 >= iV) {
                            iJ2 = 0;
                            break;
                        }
                        iJ = a1.J(u(i7));
                        if (iJ < 0 && iJ < iB2) {
                            iJ2 = iJ;
                            break;
                        }
                        i7++;
                    }
                }
                w1Var.f2084a = iJ2;
                w1Var.f2085b = Integer.MIN_VALUE;
            } else if (i10 < 0 || i10 >= p1Var.b()) {
                this.f1824z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = p1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iJ2 = 0;
                            break;
                        } else {
                            iJ2 = a1.J(u(iV2));
                            if (iJ2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = p1Var.b();
                    iV = v();
                    i7 = 0;
                    while (true) {
                        if (i7 >= iV) {
                            iJ2 = 0;
                            break;
                        } else {
                            iJ = a1.J(u(i7));
                            if (iJ < 0) {
                            }
                            i7++;
                        }
                    }
                }
                w1Var.f2084a = iJ2;
                w1Var.f2085b = Integer.MIN_VALUE;
            } else {
                SavedState savedState8 = this.F;
                if (savedState8 == null || savedState8.f1828a == -1 || savedState8.f1830c < 1) {
                    View viewQ = q(this.f1824z);
                    if (viewQ != null) {
                        w1Var.f2084a = this.f1822x ? O0() : N0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (w1Var.f2086c) {
                                w1Var.f2085b = (this.f1816r.g() - this.A) - this.f1816r.b(viewQ);
                            } else {
                                w1Var.f2085b = (this.f1816r.k() + this.A) - this.f1816r.e(viewQ);
                            }
                        } else if (this.f1816r.c(viewQ) > this.f1816r.l()) {
                            w1Var.f2085b = w1Var.f2086c ? this.f1816r.g() : this.f1816r.k();
                        } else {
                            int iE = this.f1816r.e(viewQ) - this.f1816r.k();
                            if (iE < 0) {
                                w1Var.f2085b = -iE;
                            } else {
                                int iG2 = this.f1816r.g() - this.f1816r.b(viewQ);
                                if (iG2 < 0) {
                                    w1Var.f2085b = iG2;
                                } else {
                                    w1Var.f2085b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i14 = this.f1824z;
                        w1Var.f2084a = i14;
                        int i15 = this.A;
                        if (i15 == Integer.MIN_VALUE) {
                            if (v() != 0) {
                                if ((i14 < N0()) != this.f1822x) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                            } else if (this.f1822x) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            w1Var.f2086c = z12;
                            w1Var.f2085b = z12 ? staggeredGridLayoutManager.f1816r.g() : staggeredGridLayoutManager.f1816r.k();
                        } else if (w1Var.f2086c) {
                            w1Var.f2085b = staggeredGridLayoutManager.f1816r.g() - i15;
                        } else {
                            w1Var.f2085b = staggeredGridLayoutManager.f1816r.k() + i15;
                        }
                        w1Var.d = true;
                    }
                } else {
                    w1Var.f2085b = Integer.MIN_VALUE;
                    w1Var.f2084a = this.f1824z;
                }
            }
            w1Var.f2087e = true;
        }
        if (this.F == null && this.f1824z == -1 && (w1Var.f2086c != this.D || T0() != this.E)) {
            z1Var.a();
            w1Var.d = true;
        }
        if (v() > 0 && ((savedState = this.F) == null || savedState.f1830c < 1)) {
            if (w1Var.d) {
                for (int i16 = 0; i16 < this.f1814p; i16++) {
                    this.f1815q[i16].b();
                    int i17 = w1Var.f2085b;
                    if (i17 != Integer.MIN_VALUE) {
                        b2 b2Var2 = this.f1815q[i16];
                        b2Var2.f1864b = i17;
                        b2Var2.f1865c = i17;
                    }
                }
            } else if (z13 || w1Var.f2088f == null) {
                for (int i18 = 0; i18 < this.f1814p; i18++) {
                    b2 b2Var3 = this.f1815q[i18];
                    boolean z15 = this.f1822x;
                    int i19 = w1Var.f2085b;
                    int iF = z15 ? b2Var3.f(Integer.MIN_VALUE) : b2Var3.h(Integer.MIN_VALUE);
                    b2Var3.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = b2Var3.f1867f;
                        if ((!z15 || iF >= staggeredGridLayoutManager2.f1816r.g()) && (z15 || iF <= staggeredGridLayoutManager2.f1816r.k())) {
                            if (i19 != Integer.MIN_VALUE) {
                                iF += i19;
                            }
                            b2Var3.f1865c = iF;
                            b2Var3.f1864b = iF;
                        }
                    }
                }
                b2[] b2VarArr = this.f1815q;
                int length = b2VarArr.length;
                int[] iArr = w1Var.f2088f;
                if (iArr == null || iArr.length < length) {
                    w1Var.f2088f = new int[staggeredGridLayoutManager.f1815q.length];
                }
                for (int i20 = 0; i20 < length; i20++) {
                    w1Var.f2088f[i20] = b2VarArr[i20].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i21 = 0; i21 < this.f1814p; i21++) {
                    b2 b2Var4 = this.f1815q[i21];
                    b2Var4.b();
                    int i22 = w1Var.f2088f[i21];
                    b2Var4.f1864b = i22;
                    b2Var4.f1865c = i22;
                }
            }
        }
        p(i1Var);
        c0 c0Var = this.f1820v;
        c0Var.f1869a = false;
        int iL = this.f1817s.l();
        this.f1819u = iL / this.f1814p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f1817s.i());
        e1(w1Var.f2084a, p1Var);
        if (w1Var.f2086c) {
            d1(-1);
            I0(i1Var, c0Var, p1Var);
            d1(1);
            c0Var.f1871c = w1Var.f2084a + c0Var.d;
            I0(i1Var, c0Var, p1Var);
        } else {
            d1(1);
            I0(i1Var, c0Var, p1Var);
            d1(-1);
            c0Var.f1871c = w1Var.f2084a + c0Var.d;
            I0(i1Var, c0Var, p1Var);
        }
        if (this.f1817s.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i23 = 0; i23 < iV3; i23++) {
                View viewU = u(i23);
                float fC = this.f1817s.c(viewU);
                if (fC >= fMax) {
                    ((x1) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i24 = this.f1819u;
            int iRound = Math.round(fMax * this.f1814p);
            if (this.f1817s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f1817s.l());
            }
            this.f1819u = iRound / this.f1814p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f1817s.i());
            if (this.f1819u != i24) {
                for (int i25 = 0; i25 < iV3; i25++) {
                    View viewU2 = u(i25);
                    x1 x1Var = (x1) viewU2.getLayoutParams();
                    x1Var.getClass();
                    if (T0() && this.f1818t == 1) {
                        int i26 = -((this.f1814p - 1) - x1Var.f2095e.f1866e);
                        viewU2.offsetLeftAndRight((this.f1819u * i26) - (i26 * i24));
                    } else {
                        int i27 = x1Var.f2095e.f1866e;
                        int i28 = this.f1819u * i27;
                        int i29 = i27 * i24;
                        if (this.f1818t == 1) {
                            viewU2.offsetLeftAndRight(i28 - i29);
                        } else {
                            viewU2.offsetTopAndBottom(i28 - i29);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f1822x) {
                L0(i1Var, p1Var, true);
                M0(i1Var, p1Var, false);
            } else {
                M0(i1Var, p1Var, true);
                L0(i1Var, p1Var, false);
            }
        }
        if (z10 && !p1Var.f2024g && this.C != 0 && v() > 0 && S0() != null) {
            RecyclerView recyclerView = this.f1843b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z11 = E0();
        }
        if (p1Var.f2024g) {
            w1Var.a();
        }
        this.D = w1Var.f2086c;
        this.E = T0();
        if (z11) {
            w1Var.a();
            V0(i1Var, p1Var, false);
        }
    }

    public final boolean W0(int i7) {
        if (this.f1818t == 0) {
            return (i7 == -1) != this.f1822x;
        }
        return ((i7 == -1) == this.f1822x) == T0();
    }

    public final void X0(int i7, p1 p1Var) {
        int iN0;
        int i10;
        if (i7 > 0) {
            iN0 = O0();
            i10 = 1;
        } else {
            iN0 = N0();
            i10 = -1;
        }
        c0 c0Var = this.f1820v;
        c0Var.f1869a = true;
        e1(iN0, p1Var);
        d1(i10);
        c0Var.f1871c = iN0 + c0Var.d;
        c0Var.f1870b = Math.abs(i7);
    }

    public final void Y0(i1 i1Var, c0 c0Var) {
        int iMin;
        if (!c0Var.f1869a || c0Var.f1876i) {
            return;
        }
        if (c0Var.f1870b == 0) {
            if (c0Var.f1872e == -1) {
                Z0(i1Var, c0Var.f1874g);
                return;
            } else {
                a1(i1Var, c0Var.f1873f);
                return;
            }
        }
        int i7 = 1;
        if (c0Var.f1872e == -1) {
            int i10 = c0Var.f1873f;
            int iH = this.f1815q[0].h(i10);
            while (i7 < this.f1814p) {
                int iH2 = this.f1815q[i7].h(i10);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i7++;
            }
            int i11 = i10 - iH;
            Z0(i1Var, i11 < 0 ? c0Var.f1874g : c0Var.f1874g - Math.min(i11, c0Var.f1870b));
            return;
        }
        int i12 = c0Var.f1874g;
        int iF = this.f1815q[0].f(i12);
        while (i7 < this.f1814p) {
            int iF2 = this.f1815q[i7].f(i12);
            if (iF2 < iF) {
                iF = iF2;
            }
            i7++;
        }
        int i13 = iF - c0Var.f1874g;
        if (i13 < 0) {
            iMin = c0Var.f1873f;
        } else {
            iMin = Math.min(i13, c0Var.f1870b) + c0Var.f1873f;
        }
        a1(i1Var, iMin);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void Z(int i7, int i10) {
        R0(i7, i10, 1);
    }

    public final void Z0(i1 i1Var, int i7) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f1816r.e(viewU) < i7 || this.f1816r.n(viewU) < i7) {
                return;
            }
            x1 x1Var = (x1) viewU.getLayoutParams();
            x1Var.getClass();
            if (x1Var.f2095e.f1863a.size() == 1) {
                return;
            }
            b2 b2Var = x1Var.f2095e;
            ArrayList arrayList = b2Var.f1863a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            x1 x1Var2 = (x1) view.getLayoutParams();
            x1Var2.f2095e = null;
            if (x1Var2.f1860a.isRemoved() || x1Var2.f1860a.isUpdated()) {
                b2Var.d -= b2Var.f1867f.f1816r.c(view);
            }
            if (size == 1) {
                b2Var.f1864b = Integer.MIN_VALUE;
            }
            b2Var.f1865c = Integer.MIN_VALUE;
            m0(viewU, i1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.n1
    public final PointF a(int i7) {
        int i10 = -1;
        if (v() != 0) {
            if ((i7 < N0()) == this.f1822x) {
                i10 = 1;
            }
        } else if (this.f1822x) {
            i10 = 1;
        }
        PointF pointF = new PointF();
        if (i10 == 0) {
            return null;
        }
        if (this.f1818t == 0) {
            pointF.x = i10;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i10;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void a0() {
        this.B.a();
        p0();
    }

    public final void a1(i1 i1Var, int i7) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f1816r.b(viewU) > i7 || this.f1816r.m(viewU) > i7) {
                return;
            }
            x1 x1Var = (x1) viewU.getLayoutParams();
            x1Var.getClass();
            if (x1Var.f2095e.f1863a.size() == 1) {
                return;
            }
            b2 b2Var = x1Var.f2095e;
            ArrayList arrayList = b2Var.f1863a;
            View view = (View) arrayList.remove(0);
            x1 x1Var2 = (x1) view.getLayoutParams();
            x1Var2.f2095e = null;
            if (arrayList.size() == 0) {
                b2Var.f1865c = Integer.MIN_VALUE;
            }
            if (x1Var2.f1860a.isRemoved() || x1Var2.f1860a.isUpdated()) {
                b2Var.d -= b2Var.f1867f.f1816r.c(view);
            }
            b2Var.f1864b = Integer.MIN_VALUE;
            m0(viewU, i1Var);
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void b0(int i7, int i10) {
        R0(i7, i10, 8);
    }

    public final void b1() {
        if (this.f1818t == 1 || !T0()) {
            this.f1822x = this.f1821w;
        } else {
            this.f1822x = !this.f1821w;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void c(String str) {
        RecyclerView recyclerView;
        if (this.F != null || (recyclerView = this.f1843b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void c0(int i7, int i10) {
        R0(i7, i10, 2);
    }

    public final int c1(int i7, i1 i1Var, p1 p1Var) {
        if (v() == 0 || i7 == 0) {
            return 0;
        }
        X0(i7, p1Var);
        c0 c0Var = this.f1820v;
        int iI0 = I0(i1Var, c0Var, p1Var);
        if (c0Var.f1870b >= iI0) {
            i7 = i7 < 0 ? -iI0 : iI0;
        }
        this.f1816r.o(-i7);
        this.D = this.f1822x;
        c0Var.f1870b = 0;
        Y0(i1Var, c0Var);
        return i7;
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean d() {
        return this.f1818t == 0;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void d0(int i7, int i10) {
        R0(i7, i10, 4);
    }

    public final void d1(int i7) {
        c0 c0Var = this.f1820v;
        c0Var.f1872e = i7;
        c0Var.d = this.f1822x != (i7 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean e() {
        return this.f1818t == 1;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void e0(i1 i1Var, p1 p1Var) {
        V0(i1Var, p1Var, true);
    }

    public final void e1(int i7, p1 p1Var) {
        int iL;
        int iL2;
        int i10;
        c0 c0Var = this.f1820v;
        boolean z10 = false;
        c0Var.f1870b = 0;
        c0Var.f1871c = i7;
        o1 o1Var = this.f1845e;
        if (!(o1Var != null && o1Var.g()) || (i10 = p1Var.f2019a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f1822x == (i10 < i7)) {
                iL = this.f1816r.l();
                iL2 = 0;
            } else {
                iL2 = this.f1816r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView == null || !recyclerView.mClipToPadding) {
            c0Var.f1874g = this.f1816r.f() + iL;
            c0Var.f1873f = -iL2;
        } else {
            c0Var.f1873f = this.f1816r.k() - iL2;
            c0Var.f1874g = this.f1816r.g() + iL;
        }
        c0Var.f1875h = false;
        c0Var.f1869a = true;
        if (this.f1816r.i() == 0 && this.f1816r.f() == 0) {
            z10 = true;
        }
        c0Var.f1876i = z10;
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean f(b1 b1Var) {
        return b1Var instanceof x1;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void f0(p1 p1Var) {
        this.f1824z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final void f1(b2 b2Var, int i7, int i10) {
        int i11 = b2Var.d;
        int i12 = b2Var.f1866e;
        if (i7 != -1) {
            int i13 = b2Var.f1865c;
            if (i13 == Integer.MIN_VALUE) {
                b2Var.a();
                i13 = b2Var.f1865c;
            }
            if (i13 - i11 >= i10) {
                this.f1823y.set(i12, false);
                return;
            }
            return;
        }
        int i14 = b2Var.f1864b;
        if (i14 == Integer.MIN_VALUE) {
            View view = (View) b2Var.f1863a.get(0);
            x1 x1Var = (x1) view.getLayoutParams();
            b2Var.f1864b = b2Var.f1867f.f1816r.e(view);
            x1Var.getClass();
            i14 = b2Var.f1864b;
        }
        if (i14 + i11 <= i10) {
            this.f1823y.set(i12, false);
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void g0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.F = savedState;
            if (this.f1824z != -1) {
                savedState.d = null;
                savedState.f1830c = 0;
                savedState.f1828a = -1;
                savedState.f1829b = -1;
                savedState.d = null;
                savedState.f1830c = 0;
                savedState.f1831e = 0;
                savedState.f1832f = null;
                savedState.f1833g = null;
            }
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void h(int i7, int i10, p1 p1Var, v vVar) {
        c0 c0Var;
        int iF;
        int iH;
        if (this.f1818t != 0) {
            i7 = i10;
        }
        if (v() == 0 || i7 == 0) {
            return;
        }
        X0(i7, p1Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f1814p) {
            this.J = new int[this.f1814p];
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f1814p;
            c0Var = this.f1820v;
            if (i11 >= i13) {
                break;
            }
            if (c0Var.d == -1) {
                iF = c0Var.f1873f;
                iH = this.f1815q[i11].h(iF);
            } else {
                iF = this.f1815q[i11].f(c0Var.f1874g);
                iH = c0Var.f1874g;
            }
            int i14 = iF - iH;
            if (i14 >= 0) {
                this.J[i12] = i14;
                i12++;
            }
            i11++;
        }
        Arrays.sort(this.J, 0, i12);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = c0Var.f1871c;
            if (i16 < 0 || i16 >= p1Var.b()) {
                return;
            }
            vVar.a(c0Var.f1871c, this.J[i15]);
            c0Var.f1871c += c0Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final Parcelable h0() {
        int iH;
        int iK;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f1830c = savedState.f1830c;
            savedState2.f1828a = savedState.f1828a;
            savedState2.f1829b = savedState.f1829b;
            savedState2.d = savedState.d;
            savedState2.f1831e = savedState.f1831e;
            savedState2.f1832f = savedState.f1832f;
            savedState2.f1834h = savedState.f1834h;
            savedState2.f1835i = savedState.f1835i;
            savedState2.j = savedState.j;
            savedState2.f1833g = savedState.f1833g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.f1834h = this.f1821w;
        savedState3.f1835i = this.D;
        savedState3.j = this.E;
        z1 z1Var = this.B;
        if (z1Var == null || (iArr = (int[]) z1Var.f2103a) == null) {
            savedState3.f1831e = 0;
        } else {
            savedState3.f1832f = iArr;
            savedState3.f1831e = iArr.length;
            savedState3.f1833g = (ArrayList) z1Var.f2104b;
        }
        if (v() <= 0) {
            savedState3.f1828a = -1;
            savedState3.f1829b = -1;
            savedState3.f1830c = 0;
            return savedState3;
        }
        savedState3.f1828a = this.D ? O0() : N0();
        View viewJ0 = this.f1822x ? J0(true) : K0(true);
        savedState3.f1829b = viewJ0 != null ? a1.J(viewJ0) : -1;
        int i7 = this.f1814p;
        savedState3.f1830c = i7;
        savedState3.d = new int[i7];
        for (int i10 = 0; i10 < this.f1814p; i10++) {
            if (this.D) {
                iH = this.f1815q[i10].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = this.f1816r.g();
                    iH -= iK;
                }
            } else {
                iH = this.f1815q[i10].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = this.f1816r.k();
                    iH -= iK;
                }
            }
            savedState3.d[i10] = iH;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void i0(int i7) {
        if (i7 == 0) {
            E0();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final int j(p1 p1Var) {
        return F0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int k(p1 p1Var) {
        return G0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int l(p1 p1Var) {
        return H0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int m(p1 p1Var) {
        return F0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int n(p1 p1Var) {
        return G0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int o(p1 p1Var) {
        return H0(p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int q0(int i7, i1 i1Var, p1 p1Var) {
        return c1(i7, i1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final b1 r() {
        return this.f1818t == 0 ? new x1(-2, -1) : new x1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void r0(int i7) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.f1828a != i7) {
            savedState.d = null;
            savedState.f1830c = 0;
            savedState.f1828a = -1;
            savedState.f1829b = -1;
        }
        this.f1824z = i7;
        this.A = Integer.MIN_VALUE;
        p0();
    }

    @Override // androidx.recyclerview.widget.a1
    public final b1 s(Context context, AttributeSet attributeSet) {
        return new x1(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int s0(int i7, i1 i1Var, p1 p1Var) {
        return c1(i7, i1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.a1
    public final b1 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new x1((ViewGroup.MarginLayoutParams) layoutParams) : new x1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void v0(int i7, int i10, Rect rect) {
        int iG;
        int iG2;
        int i11 = this.f1814p;
        int iH = H() + G();
        int iF = F() + I();
        if (this.f1818t == 1) {
            int iHeight = rect.height() + iF;
            RecyclerView recyclerView = this.f1843b;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            iG2 = a1.g(i10, iHeight, recyclerView.getMinimumHeight());
            iG = a1.g(i7, (this.f1819u * i11) + iH, this.f1843b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iH;
            RecyclerView recyclerView2 = this.f1843b;
            WeakHashMap weakHashMap2 = i0.o0.f6329a;
            iG = a1.g(i7, iWidth, recyclerView2.getMinimumWidth());
            iG2 = a1.g(i10, (this.f1819u * i11) + iF, this.f1843b.getMinimumHeight());
        }
        this.f1843b.setMeasuredDimension(iG, iG2);
    }
}
