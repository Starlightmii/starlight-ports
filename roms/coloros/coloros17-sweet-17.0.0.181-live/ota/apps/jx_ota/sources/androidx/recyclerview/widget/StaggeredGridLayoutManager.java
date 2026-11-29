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
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends e1 implements r1 {
    public final d2 B;
    public final int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final a2 H;
    public final boolean I;
    public int[] J;
    public final u K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2004p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final f2[] f2005q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.emoji2.text.f f2006r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.emoji2.text.f f2007s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2008t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2009u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final g0 f2010v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2011w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BitSet f2012y;
    public boolean x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2013z = -1;
    public int A = Integer.MIN_VALUE;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new e2();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2017b;
        public int c;
        public int[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2018e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f2019f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f2020g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2021h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2022i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2023j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            parcel.writeInt(this.f2016a);
            parcel.writeInt(this.f2017b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.f2018e);
            if (this.f2018e > 0) {
                parcel.writeIntArray(this.f2019f);
            }
            parcel.writeInt(this.f2021h ? 1 : 0);
            parcel.writeInt(this.f2022i ? 1 : 0);
            parcel.writeInt(this.f2023j ? 1 : 0);
            parcel.writeList(this.f2020g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f2004p = -1;
        this.f2011w = false;
        d2 d2Var = new d2();
        this.B = d2Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new a2(this);
        this.I = true;
        this.K = new u(this, 1);
        d1 d1VarK = e1.K(context, attributeSet, i9, i10);
        int i11 = d1VarK.f2059a;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i11 != this.f2008t) {
            this.f2008t = i11;
            androidx.emoji2.text.f fVar = this.f2006r;
            this.f2006r = this.f2007s;
            this.f2007s = fVar;
            p0();
        }
        int i12 = d1VarK.f2060b;
        c(null);
        if (i12 != this.f2004p) {
            d2Var.a();
            p0();
            this.f2004p = i12;
            this.f2012y = new BitSet(this.f2004p);
            this.f2005q = new f2[this.f2004p];
            for (int i13 = 0; i13 < this.f2004p; i13++) {
                this.f2005q[i13] = new f2(this, i13);
            }
            p0();
        }
        boolean z10 = d1VarK.c;
        c(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.f2021h != z10) {
            savedState.f2021h = z10;
        }
        this.f2011w = z10;
        p0();
        g0 g0Var = new g0();
        g0Var.f2102a = true;
        g0Var.f2105f = 0;
        g0Var.f2106g = 0;
        this.f2010v = g0Var;
        this.f2006r = androidx.emoji2.text.f.a(this, this.f2008t);
        this.f2007s = androidx.emoji2.text.f.a(this, 1 - this.f2008t);
    }

    public static int h1(int i9, int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return i9;
        }
        int mode = View.MeasureSpec.getMode(i9);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i9) - i10) - i11), mode) : i9;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void B0(RecyclerView recyclerView, int i9) {
        l0 l0Var = new l0(recyclerView.getContext());
        l0Var.f2200a = i9;
        C0(l0Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean D0() {
        return this.F == null;
    }

    public final int E0(int i9) {
        if (v() == 0) {
            return this.x ? 1 : -1;
        }
        return (i9 < O0()) != this.x ? -1 : 1;
    }

    public final boolean F0() {
        int iO0;
        if (v() != 0 && this.C != 0 && this.f2084g) {
            if (this.x) {
                iO0 = P0();
                O0();
            } else {
                iO0 = O0();
                P0();
            }
            d2 d2Var = this.B;
            if (iO0 == 0 && T0() != null) {
                d2Var.a();
                this.f2083f = true;
                p0();
                return true;
            }
        }
        return false;
    }

    public final int G0(t1 t1Var) {
        if (v() == 0) {
            return 0;
        }
        androidx.emoji2.text.f fVar = this.f2006r;
        boolean z10 = !this.I;
        return u4.d.n(t1Var, fVar, L0(z10), K0(z10), this, this.I);
    }

    public final int H0(t1 t1Var) {
        if (v() == 0) {
            return 0;
        }
        androidx.emoji2.text.f fVar = this.f2006r;
        boolean z10 = !this.I;
        return u4.d.o(t1Var, fVar, L0(z10), K0(z10), this, this.I, this.x);
    }

    public final int I0(t1 t1Var) {
        if (v() == 0) {
            return 0;
        }
        androidx.emoji2.text.f fVar = this.f2006r;
        boolean z10 = !this.I;
        return u4.d.p(t1Var, fVar, L0(z10), K0(z10), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int J0(m1 m1Var, g0 g0Var, t1 t1Var) {
        f2 f2Var;
        ?? r6;
        int i9;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        int i15 = 1;
        this.f2012y.set(0, this.f2004p, true);
        g0 g0Var2 = this.f2010v;
        int i16 = g0Var2.f2108i ? g0Var.f2104e == 1 ? CborTagType.MAX_VALUE : Integer.MIN_VALUE : g0Var.f2104e == 1 ? g0Var.f2106g + g0Var.f2103b : g0Var.f2105f - g0Var.f2103b;
        int i17 = g0Var.f2104e;
        for (int i18 = 0; i18 < this.f2004p; i18++) {
            if (!this.f2005q[i18].f2097a.isEmpty()) {
                g1(this.f2005q[i18], i17, i16);
            }
        }
        int iG = this.x ? this.f2006r.g() : this.f2006r.k();
        boolean z10 = false;
        while (true) {
            int i19 = g0Var.c;
            if (((i19 < 0 || i19 >= t1Var.b()) ? i14 : i15) == 0 || (!g0Var2.f2108i && this.f2012y.isEmpty())) {
                break;
            }
            View view = m1Var.j(g0Var.c, Long.MAX_VALUE).itemView;
            g0Var.c += g0Var.d;
            b2 b2Var = (b2) view.getLayoutParams();
            int layoutPosition = b2Var.f2095a.getLayoutPosition();
            d2 d2Var = this.B;
            int[] iArr = (int[]) d2Var.f2061a;
            int i20 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i20 == -1) {
                if (X0(g0Var.f2104e)) {
                    i13 = this.f2004p - i15;
                    i12 = -1;
                    i11 = -1;
                } else {
                    i11 = i15;
                    i12 = this.f2004p;
                    i13 = i14;
                }
                f2 f2Var2 = null;
                if (g0Var.f2104e == i15) {
                    int iK2 = this.f2006r.k();
                    int i21 = CborTagType.MAX_VALUE;
                    while (i13 != i12) {
                        f2 f2Var3 = this.f2005q[i13];
                        int iF = f2Var3.f(iK2);
                        if (iF < i21) {
                            i21 = iF;
                            f2Var2 = f2Var3;
                        }
                        i13 += i11;
                    }
                } else {
                    int iG2 = this.f2006r.g();
                    int i22 = Integer.MIN_VALUE;
                    while (i13 != i12) {
                        f2 f2Var4 = this.f2005q[i13];
                        int iH2 = f2Var4.h(iG2);
                        if (iH2 > i22) {
                            f2Var2 = f2Var4;
                            i22 = iH2;
                        }
                        i13 += i11;
                    }
                }
                f2Var = f2Var2;
                d2Var.b(layoutPosition);
                ((int[]) d2Var.f2061a)[layoutPosition] = f2Var.f2099e;
            } else {
                f2Var = this.f2005q[i20];
            }
            b2Var.f2046e = f2Var;
            if (g0Var.f2104e == 1) {
                r6 = 0;
                b(view, -1, false);
            } else {
                r6 = 0;
                b(view, 0, false);
            }
            if (this.f2008t == 1) {
                i9 = 1;
                V0(view, e1.w(this.f2009u, this.f2089l, r6, ((ViewGroup.MarginLayoutParams) b2Var).width, r6), e1.w(this.f2092o, this.f2090m, F() + I(), ((ViewGroup.MarginLayoutParams) b2Var).height, true));
            } else {
                i9 = 1;
                V0(view, e1.w(this.f2091n, this.f2089l, H() + G(), ((ViewGroup.MarginLayoutParams) b2Var).width, true), e1.w(this.f2009u, this.f2090m, 0, ((ViewGroup.MarginLayoutParams) b2Var).height, false));
            }
            if (g0Var.f2104e == i9) {
                iC = f2Var.f(iG);
                iH = this.f2006r.c(view) + iC;
            } else {
                iH = f2Var.h(iG);
                iC = iH - this.f2006r.c(view);
            }
            if (g0Var.f2104e == 1) {
                f2 f2Var5 = b2Var.f2046e;
                f2Var5.getClass();
                b2 b2Var2 = (b2) view.getLayoutParams();
                b2Var2.f2046e = f2Var5;
                ArrayList arrayList = f2Var5.f2097a;
                arrayList.add(view);
                f2Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    f2Var5.f2098b = Integer.MIN_VALUE;
                }
                if (b2Var2.f2095a.isRemoved() || b2Var2.f2095a.isUpdated()) {
                    f2Var5.d = f2Var5.f2100f.f2006r.c(view) + f2Var5.d;
                }
            } else {
                f2 f2Var6 = b2Var.f2046e;
                f2Var6.getClass();
                b2 b2Var3 = (b2) view.getLayoutParams();
                b2Var3.f2046e = f2Var6;
                ArrayList arrayList2 = f2Var6.f2097a;
                arrayList2.add(0, view);
                f2Var6.f2098b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    f2Var6.c = Integer.MIN_VALUE;
                }
                if (b2Var3.f2095a.isRemoved() || b2Var3.f2095a.isUpdated()) {
                    f2Var6.d = f2Var6.f2100f.f2006r.c(view) + f2Var6.d;
                }
            }
            if (U0() && this.f2008t == 1) {
                iC2 = this.f2007s.g() - (((this.f2004p - 1) - f2Var.f2099e) * this.f2009u);
                iK = iC2 - this.f2007s.c(view);
            } else {
                iK = this.f2007s.k() + (f2Var.f2099e * this.f2009u);
                iC2 = this.f2007s.c(view) + iK;
            }
            if (this.f2008t == 1) {
                e1.P(view, iK, iC, iC2, iH);
            } else {
                e1.P(view, iC, iK, iH, iC2);
            }
            g1(f2Var, g0Var2.f2104e, i16);
            Z0(m1Var, g0Var2);
            if (g0Var2.f2107h && view.hasFocusable()) {
                i10 = 0;
                this.f2012y.set(f2Var.f2099e, false);
            } else {
                i10 = 0;
            }
            i14 = i10;
            i15 = 1;
            z10 = true;
        }
        int i23 = i14;
        if (!z10) {
            Z0(m1Var, g0Var2);
        }
        int iK3 = g0Var2.f2104e == -1 ? this.f2006r.k() - R0(this.f2006r.k()) : Q0(this.f2006r.g()) - this.f2006r.g();
        return iK3 > 0 ? Math.min(g0Var.f2103b, iK3) : i23;
    }

    public final View K0(boolean z10) {
        int iK = this.f2006r.k();
        int iG = this.f2006r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.f2006r.e(viewU);
            int iB = this.f2006r.b(viewU);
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

    public final View L0(boolean z10) {
        int iK = this.f2006r.k();
        int iG = this.f2006r.g();
        int iV = v();
        View view = null;
        for (int i9 = 0; i9 < iV; i9++) {
            View viewU = u(i9);
            int iE = this.f2006r.e(viewU);
            if (this.f2006r.b(viewU) > iK && iE < iG) {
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

    public final void M0(m1 m1Var, t1 t1Var, boolean z10) {
        int iG;
        int iQ0 = Q0(Integer.MIN_VALUE);
        if (iQ0 != Integer.MIN_VALUE && (iG = this.f2006r.g() - iQ0) > 0) {
            int i9 = iG - (-d1(-iG, m1Var, t1Var));
            if (!z10 || i9 <= 0) {
                return;
            }
            this.f2006r.p(i9);
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean N() {
        return this.C != 0;
    }

    public final void N0(m1 m1Var, t1 t1Var, boolean z10) {
        int iK;
        int iR0 = R0(CborTagType.MAX_VALUE);
        if (iR0 != Integer.MAX_VALUE && (iK = iR0 - this.f2006r.k()) > 0) {
            int iD1 = iK - d1(iK, m1Var, t1Var);
            if (!z10 || iD1 <= 0) {
                return;
            }
            this.f2006r.p(-iD1);
        }
    }

    public final int O0() {
        if (v() == 0) {
            return 0;
        }
        return e1.J(u(0));
    }

    public final int P0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return e1.J(u(iV - 1));
    }

    @Override // androidx.recyclerview.widget.e1
    public final void Q(int i9) {
        super.Q(i9);
        for (int i10 = 0; i10 < this.f2004p; i10++) {
            f2 f2Var = this.f2005q[i10];
            int i11 = f2Var.f2098b;
            if (i11 != Integer.MIN_VALUE) {
                f2Var.f2098b = i11 + i9;
            }
            int i12 = f2Var.c;
            if (i12 != Integer.MIN_VALUE) {
                f2Var.c = i12 + i9;
            }
        }
    }

    public final int Q0(int i9) {
        int iF = this.f2005q[0].f(i9);
        for (int i10 = 1; i10 < this.f2004p; i10++) {
            int iF2 = this.f2005q[i10].f(i9);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void R(int i9) {
        super.R(i9);
        for (int i10 = 0; i10 < this.f2004p; i10++) {
            f2 f2Var = this.f2005q[i10];
            int i11 = f2Var.f2098b;
            if (i11 != Integer.MIN_VALUE) {
                f2Var.f2098b = i11 + i9;
            }
            int i12 = f2Var.c;
            if (i12 != Integer.MIN_VALUE) {
                f2Var.c = i12 + i9;
            }
        }
    }

    public final int R0(int i9) {
        int iH = this.f2005q[0].h(i9);
        for (int i10 = 1; i10 < this.f2004p; i10++) {
            int iH2 = this.f2005q[i10].h(i9);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void S() {
        this.B.a();
        for (int i9 = 0; i9 < this.f2004p; i9++) {
            this.f2005q[i9].b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x003a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052 A[LOOP:0: B:26:0x0040->B:30:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 A[LOOP:1: B:34:0x0067->B:38:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x007c A[EDGE_INSN: B:66:0x007c->B:40:0x007c BREAK  A[LOOP:1: B:34:0x0067->B:38:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public final void S0(int i9, int i10, int i11) {
        int i12;
        int i13;
        d2 d2Var;
        int[] iArr;
        int iP0;
        ArrayList arrayList;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int size;
        int i14;
        int i15;
        int size2;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2;
        int iP1 = this.x ? P0() : O0();
        if (i11 == 8) {
            if (i9 < i10) {
                i12 = i10 + 1;
            } else {
                i12 = i9 + 1;
                i13 = i10;
            }
            d2Var = this.B;
            iArr = (int[]) d2Var.f2061a;
            if (iArr != null && i13 < iArr.length) {
                arrayList = (ArrayList) d2Var.f2062b;
                if (arrayList == null) {
                    i15 = -1;
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                    if (arrayList != null) {
                        for (size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) d2Var.f2062b).get(size2);
                            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f2014a == i13) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2;
                                break;
                            }
                        }
                    }
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                        ((ArrayList) d2Var.f2062b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                    }
                    size = ((ArrayList) d2Var.f2062b).size();
                    i14 = 0;
                    while (true) {
                        if (i14 < size) {
                            i14 = -1;
                            break;
                        } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) d2Var.f2062b).get(i14)).f2014a >= i13) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    if (i14 != -1) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) d2Var.f2062b).get(i14);
                        ((ArrayList) d2Var.f2062b).remove(i14);
                        i15 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3.f2014a;
                    } else {
                        i15 = -1;
                    }
                }
                if (i15 == -1) {
                    int[] iArr2 = (int[]) d2Var.f2061a;
                    Arrays.fill(iArr2, i13, iArr2.length, -1);
                    int length = ((int[]) d2Var.f2061a).length;
                } else {
                    Arrays.fill((int[]) d2Var.f2061a, i13, Math.min(i15 + 1, ((int[]) d2Var.f2061a).length), -1);
                }
            }
            if (i11 != 1) {
                d2Var.e(i9, i10);
            } else if (i11 != 2) {
                d2Var.f(i9, i10);
            } else if (i11 == 8) {
                d2Var.f(i9, 1);
                d2Var.e(i10, 1);
            }
            if (i12 <= iP1) {
                return;
            }
            if (this.x) {
                iP0 = O0();
            } else {
                iP0 = P0();
            }
            if (i13 <= iP0) {
                p0();
            }
        }
        i12 = i9 + i10;
        i13 = i9;
        d2Var = this.B;
        iArr = (int[]) d2Var.f2061a;
        if (iArr != null) {
            arrayList = (ArrayList) d2Var.f2062b;
            if (arrayList == null) {
                i15 = -1;
            } else {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                if (arrayList != null) {
                    while (size2 >= 0) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) d2Var.f2062b).get(size2);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f2014a == i13) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2;
                            break;
                        }
                    }
                }
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                    ((ArrayList) d2Var.f2062b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
                size = ((ArrayList) d2Var.f2062b).size();
                i14 = 0;
                while (true) {
                    if (i14 < size) {
                        i14 = -1;
                        break;
                    } else {
                        if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) d2Var.f2062b).get(i14)).f2014a >= i13) {
                            break;
                            break;
                        }
                        i14++;
                    }
                }
                if (i14 != -1) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem4 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) d2Var.f2062b).get(i14);
                    ((ArrayList) d2Var.f2062b).remove(i14);
                    i15 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem4.f2014a;
                } else {
                    i15 = -1;
                }
            }
            if (i15 == -1) {
                int[] iArr3 = (int[]) d2Var.f2061a;
                Arrays.fill(iArr3, i13, iArr3.length, -1);
                int length2 = ((int[]) d2Var.f2061a).length;
            } else {
                Arrays.fill((int[]) d2Var.f2061a, i13, Math.min(i15 + 1, ((int[]) d2Var.f2061a).length), -1);
            }
        }
        if (i11 != 1) {
            d2Var.e(i9, i10);
        } else if (i11 != 2) {
            d2Var.f(i9, i10);
        } else if (i11 == 8) {
            d2Var.f(i9, 1);
            d2Var.e(i10, 1);
        }
        if (i12 <= iP1) {
            return;
        }
        if (this.x) {
            iP0 = O0();
        } else {
            iP0 = P0();
        }
        if (i13 <= iP0) {
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final void T(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2081b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i9 = 0; i9 < this.f2004p; i9++) {
            this.f2005q[i9].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x002c A[SYNTHETIC] */
    public final View T0() {
        boolean z10;
        boolean z11;
        int iV = v();
        int i9 = iV - 1;
        BitSet bitSet = new BitSet(this.f2004p);
        bitSet.set(0, this.f2004p, true);
        byte b4 = (this.f2008t == 1 && U0()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iV = -1;
        } else {
            i9 = 0;
        }
        int i10 = i9 < iV ? 1 : -1;
        while (i9 != iV) {
            View viewU = u(i9);
            b2 b2Var = (b2) viewU.getLayoutParams();
            if (bitSet.get(b2Var.f2046e.f2099e)) {
                f2 f2Var = b2Var.f2046e;
                if (this.x) {
                    int i11 = f2Var.c;
                    if (i11 == Integer.MIN_VALUE) {
                        f2Var.a();
                        i11 = f2Var.c;
                    }
                    if (i11 < this.f2006r.g()) {
                        ArrayList arrayList = f2Var.f2097a;
                        ((b2) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(b2Var.f2046e.f2099e);
                } else {
                    int i12 = f2Var.f2098b;
                    if (i12 == Integer.MIN_VALUE) {
                        View view = (View) f2Var.f2097a.get(0);
                        b2 b2Var2 = (b2) view.getLayoutParams();
                        f2Var.f2098b = f2Var.f2100f.f2006r.e(view);
                        b2Var2.getClass();
                        i12 = f2Var.f2098b;
                    }
                    if (i12 > this.f2006r.k()) {
                        ((b2) ((View) f2Var.f2097a.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(b2Var.f2046e.f2099e);
                }
            }
            i9 += i10;
            if (i9 != iV) {
                View viewU2 = u(i9);
                if (this.x) {
                    int iB = this.f2006r.b(viewU);
                    int iB2 = this.f2006r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        if (b2Var.f2046e.f2099e - ((b2) viewU2.getLayoutParams()).f2046e.f2099e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b4 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iE = this.f2006r.e(viewU);
                    int iE2 = this.f2006r.e(viewU2);
                    if (iE > iE2) {
                        return viewU;
                    }
                    if (iE == iE2) {
                        if (b2Var.f2046e.f2099e - ((b2) viewU2.getLayoutParams()).f2046e.f2099e < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (b4 < 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 != z11) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0059  */
    /* JADX WARN: Code duplicated, block: B:46:0x0061  */
    @Override // androidx.recyclerview.widget.e1
    public final View U(View view, int i9, m1 m1Var, t1 t1Var) {
        View viewFindContainingItemView;
        int i10;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.f2080a.c.contains(viewFindContainingItemView)) {
            viewFindContainingItemView = null;
        }
        if (viewFindContainingItemView == null) {
            return null;
        }
        c1();
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 17) {
                    if (i9 != 33) {
                        if (i9 == 66 ? this.f2008t == 0 : !(i9 != 130 || this.f2008t != 1)) {
                            i10 = 1;
                        }
                    } else if (this.f2008t == 1) {
                        i10 = -1;
                    }
                    i10 = Integer.MIN_VALUE;
                } else if (this.f2008t == 0) {
                    i10 = -1;
                } else {
                    i10 = Integer.MIN_VALUE;
                }
            } else if (this.f2008t != 1 && U0()) {
                i10 = -1;
            } else {
                i10 = 1;
            }
        } else if (this.f2008t != 1 && U0()) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        b2 b2Var = (b2) viewFindContainingItemView.getLayoutParams();
        b2Var.getClass();
        f2 f2Var = b2Var.f2046e;
        int iP0 = i10 == 1 ? P0() : O0();
        f1(iP0, t1Var);
        e1(i10);
        g0 g0Var = this.f2010v;
        g0Var.c = g0Var.d + iP0;
        g0Var.f2103b = (int) (this.f2006r.l() * 0.33333334f);
        g0Var.f2107h = true;
        g0Var.f2102a = false;
        J0(m1Var, g0Var, t1Var);
        this.D = this.x;
        View viewG = f2Var.g(iP0, i10);
        if (viewG != null && viewG != viewFindContainingItemView) {
            return viewG;
        }
        if (X0(i10)) {
            for (int i11 = this.f2004p - 1; i11 >= 0; i11--) {
                View viewG2 = this.f2005q[i11].g(iP0, i10);
                if (viewG2 != null && viewG2 != viewFindContainingItemView) {
                    return viewG2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f2004p; i12++) {
                View viewG3 = this.f2005q[i12].g(iP0, i10);
                if (viewG3 != null && viewG3 != viewFindContainingItemView) {
                    return viewG3;
                }
            }
        }
        boolean z10 = (this.f2011w ^ true) == (i10 == -1);
        View viewQ = q(z10 ? f2Var.c() : f2Var.d());
        if (viewQ != null && viewQ != viewFindContainingItemView) {
            return viewQ;
        }
        if (X0(i10)) {
            for (int i13 = this.f2004p - 1; i13 >= 0; i13--) {
                if (i13 != f2Var.f2099e) {
                    View viewQ2 = q(z10 ? this.f2005q[i13].c() : this.f2005q[i13].d());
                    if (viewQ2 != null && viewQ2 != viewFindContainingItemView) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f2004p; i14++) {
                View viewQ3 = q(z10 ? this.f2005q[i14].c() : this.f2005q[i14].d());
                if (viewQ3 != null && viewQ3 != viewFindContainingItemView) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    public final boolean U0() {
        return E() == 1;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void V(AccessibilityEvent accessibilityEvent) {
        super.V(accessibilityEvent);
        if (v() > 0) {
            View viewL0 = L0(false);
            View viewK0 = K0(false);
            if (viewL0 == null || viewK0 == null) {
                return;
            }
            int iJ = e1.J(viewL0);
            int iJ2 = e1.J(viewK0);
            if (iJ < iJ2) {
                accessibilityEvent.setFromIndex(iJ);
                accessibilityEvent.setToIndex(iJ2);
            } else {
                accessibilityEvent.setFromIndex(iJ2);
                accessibilityEvent.setToIndex(iJ);
            }
        }
    }

    public final void V0(View view, int i9, int i10) {
        RecyclerView recyclerView = this.f2081b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
        b2 b2Var = (b2) view.getLayoutParams();
        int iH1 = h1(i9, ((ViewGroup.MarginLayoutParams) b2Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) b2Var).rightMargin + rect.right);
        int iH2 = h1(i10, ((ViewGroup.MarginLayoutParams) b2Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) b2Var).bottomMargin + rect.bottom);
        if (y0(view, iH1, iH2, b2Var)) {
            view.measure(iH1, iH2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:116:0x01da  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:246:0x0405  */
    /* JADX WARN: Code duplicated, block: B:257:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01ea A[SYNTHETIC] */
    public final void W0(m1 m1Var, t1 t1Var, boolean z10) {
        boolean z11;
        SavedState savedState;
        int iV;
        int i9;
        int iJ;
        int iJ2;
        int iV2;
        int i10;
        SavedState savedState2 = this.F;
        a2 a2Var = this.H;
        if (!(savedState2 == null && this.f2013z == -1) && t1Var.b() == 0) {
            k0(m1Var);
            a2Var.a();
            return;
        }
        boolean z12 = (a2Var.f2035e && this.f2013z == -1 && this.F == null) ? false : true;
        d2 d2Var = this.B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = a2Var.f2037g;
        if (z12) {
            a2Var.a();
            SavedState savedState3 = this.F;
            if (savedState3 != null) {
                int i11 = savedState3.c;
                if (i11 > 0) {
                    if (i11 == this.f2004p) {
                        for (int i12 = 0; i12 < this.f2004p; i12++) {
                            this.f2005q[i12].b();
                            SavedState savedState4 = this.F;
                            int iG = savedState4.d[i12];
                            if (iG != Integer.MIN_VALUE) {
                                iG += savedState4.f2022i ? this.f2006r.g() : this.f2006r.k();
                            }
                            f2 f2Var = this.f2005q[i12];
                            f2Var.f2098b = iG;
                            f2Var.c = iG;
                        }
                    } else {
                        savedState3.d = null;
                        savedState3.c = 0;
                        savedState3.f2018e = 0;
                        savedState3.f2019f = null;
                        savedState3.f2020g = null;
                        savedState3.f2016a = savedState3.f2017b;
                    }
                }
                SavedState savedState5 = this.F;
                this.E = savedState5.f2023j;
                boolean z13 = savedState5.f2021h;
                c(null);
                SavedState savedState6 = this.F;
                if (savedState6 != null && savedState6.f2021h != z13) {
                    savedState6.f2021h = z13;
                }
                this.f2011w = z13;
                p0();
                c1();
                SavedState savedState7 = this.F;
                int i13 = savedState7.f2016a;
                if (i13 != -1) {
                    this.f2013z = i13;
                    a2Var.c = savedState7.f2022i;
                } else {
                    a2Var.c = this.x;
                }
                if (savedState7.f2018e > 1) {
                    d2Var.f2061a = savedState7.f2019f;
                    d2Var.f2062b = savedState7.f2020g;
                }
            } else {
                c1();
                a2Var.c = this.x;
            }
            if (t1Var.f2223g || (i10 = this.f2013z) == -1) {
                if (this.D) {
                    int iB = t1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iJ2 = 0;
                            break;
                        }
                        iJ2 = e1.J(u(iV2));
                        if (iJ2 < 0 && iJ2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = t1Var.b();
                    iV = v();
                    i9 = 0;
                    while (true) {
                        if (i9 >= iV) {
                            iJ2 = 0;
                            break;
                        }
                        iJ = e1.J(u(i9));
                        if (iJ < 0 && iJ < iB2) {
                            iJ2 = iJ;
                            break;
                        }
                        i9++;
                    }
                }
                a2Var.f2033a = iJ2;
                a2Var.f2034b = Integer.MIN_VALUE;
            } else if (i10 < 0 || i10 >= t1Var.b()) {
                this.f2013z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = t1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iJ2 = 0;
                            break;
                        } else {
                            iJ2 = e1.J(u(iV2));
                            if (iJ2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = t1Var.b();
                    iV = v();
                    i9 = 0;
                    while (true) {
                        if (i9 >= iV) {
                            iJ2 = 0;
                            break;
                        } else {
                            iJ = e1.J(u(i9));
                            if (iJ < 0) {
                            }
                            i9++;
                        }
                    }
                }
                a2Var.f2033a = iJ2;
                a2Var.f2034b = Integer.MIN_VALUE;
            } else {
                SavedState savedState8 = this.F;
                if (savedState8 == null || savedState8.f2016a == -1 || savedState8.c < 1) {
                    View viewQ = q(this.f2013z);
                    if (viewQ != null) {
                        a2Var.f2033a = this.x ? P0() : O0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (a2Var.c) {
                                a2Var.f2034b = (this.f2006r.g() - this.A) - this.f2006r.b(viewQ);
                            } else {
                                a2Var.f2034b = (this.f2006r.k() + this.A) - this.f2006r.e(viewQ);
                            }
                        } else if (this.f2006r.c(viewQ) > this.f2006r.l()) {
                            a2Var.f2034b = a2Var.c ? this.f2006r.g() : this.f2006r.k();
                        } else {
                            int iE = this.f2006r.e(viewQ) - this.f2006r.k();
                            if (iE < 0) {
                                a2Var.f2034b = -iE;
                            } else {
                                int iG2 = this.f2006r.g() - this.f2006r.b(viewQ);
                                if (iG2 < 0) {
                                    a2Var.f2034b = iG2;
                                } else {
                                    a2Var.f2034b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i14 = this.f2013z;
                        a2Var.f2033a = i14;
                        int i15 = this.A;
                        if (i15 == Integer.MIN_VALUE) {
                            boolean z14 = E0(i14) == 1;
                            a2Var.c = z14;
                            a2Var.f2034b = z14 ? staggeredGridLayoutManager.f2006r.g() : staggeredGridLayoutManager.f2006r.k();
                        } else if (a2Var.c) {
                            a2Var.f2034b = staggeredGridLayoutManager.f2006r.g() - i15;
                        } else {
                            a2Var.f2034b = staggeredGridLayoutManager.f2006r.k() + i15;
                        }
                        a2Var.d = true;
                    }
                } else {
                    a2Var.f2034b = Integer.MIN_VALUE;
                    a2Var.f2033a = this.f2013z;
                }
            }
            a2Var.f2035e = true;
        }
        if (this.F == null && this.f2013z == -1 && (a2Var.c != this.D || U0() != this.E)) {
            d2Var.a();
            a2Var.d = true;
        }
        if (v() > 0 && ((savedState = this.F) == null || savedState.c < 1)) {
            if (a2Var.d) {
                for (int i16 = 0; i16 < this.f2004p; i16++) {
                    this.f2005q[i16].b();
                    int i17 = a2Var.f2034b;
                    if (i17 != Integer.MIN_VALUE) {
                        f2 f2Var2 = this.f2005q[i16];
                        f2Var2.f2098b = i17;
                        f2Var2.c = i17;
                    }
                }
            } else if (z12 || a2Var.f2036f == null) {
                for (int i18 = 0; i18 < this.f2004p; i18++) {
                    f2 f2Var3 = this.f2005q[i18];
                    boolean z15 = this.x;
                    int i19 = a2Var.f2034b;
                    int iF = z15 ? f2Var3.f(Integer.MIN_VALUE) : f2Var3.h(Integer.MIN_VALUE);
                    f2Var3.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = f2Var3.f2100f;
                        if ((!z15 || iF >= staggeredGridLayoutManager2.f2006r.g()) && (z15 || iF <= staggeredGridLayoutManager2.f2006r.k())) {
                            if (i19 != Integer.MIN_VALUE) {
                                iF += i19;
                            }
                            f2Var3.c = iF;
                            f2Var3.f2098b = iF;
                        }
                    }
                }
                f2[] f2VarArr = this.f2005q;
                int length = f2VarArr.length;
                int[] iArr = a2Var.f2036f;
                if (iArr == null || iArr.length < length) {
                    a2Var.f2036f = new int[staggeredGridLayoutManager.f2005q.length];
                }
                for (int i20 = 0; i20 < length; i20++) {
                    a2Var.f2036f[i20] = f2VarArr[i20].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i21 = 0; i21 < this.f2004p; i21++) {
                    f2 f2Var4 = this.f2005q[i21];
                    f2Var4.b();
                    int i22 = a2Var.f2036f[i21];
                    f2Var4.f2098b = i22;
                    f2Var4.c = i22;
                }
            }
        }
        p(m1Var);
        g0 g0Var = this.f2010v;
        g0Var.f2102a = false;
        int iL = this.f2007s.l();
        this.f2009u = iL / this.f2004p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f2007s.i());
        f1(a2Var.f2033a, t1Var);
        if (a2Var.c) {
            e1(-1);
            J0(m1Var, g0Var, t1Var);
            e1(1);
            g0Var.c = a2Var.f2033a + g0Var.d;
            J0(m1Var, g0Var, t1Var);
        } else {
            e1(1);
            J0(m1Var, g0Var, t1Var);
            e1(-1);
            g0Var.c = a2Var.f2033a + g0Var.d;
            J0(m1Var, g0Var, t1Var);
        }
        if (this.f2007s.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i23 = 0; i23 < iV3; i23++) {
                View viewU = u(i23);
                float fC = this.f2007s.c(viewU);
                if (fC >= fMax) {
                    ((b2) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i24 = this.f2009u;
            int iRound = Math.round(fMax * this.f2004p);
            if (this.f2007s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f2007s.l());
            }
            this.f2009u = iRound / this.f2004p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f2007s.i());
            if (this.f2009u != i24) {
                for (int i25 = 0; i25 < iV3; i25++) {
                    View viewU2 = u(i25);
                    b2 b2Var = (b2) viewU2.getLayoutParams();
                    b2Var.getClass();
                    if (U0() && this.f2008t == 1) {
                        int i26 = -((this.f2004p - 1) - b2Var.f2046e.f2099e);
                        viewU2.offsetLeftAndRight((this.f2009u * i26) - (i26 * i24));
                    } else {
                        int i27 = b2Var.f2046e.f2099e;
                        int i28 = this.f2009u * i27;
                        int i29 = i27 * i24;
                        if (this.f2008t == 1) {
                            viewU2.offsetLeftAndRight(i28 - i29);
                        } else {
                            viewU2.offsetTopAndBottom(i28 - i29);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.x) {
                M0(m1Var, t1Var, true);
                N0(m1Var, t1Var, false);
            } else {
                N0(m1Var, t1Var, true);
                M0(m1Var, t1Var, false);
            }
        }
        if (z10 && !t1Var.f2223g && this.C != 0 && v() > 0 && T0() != null) {
            RecyclerView recyclerView = this.f2081b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z11 = F0();
        }
        if (t1Var.f2223g) {
            a2Var.a();
        }
        this.D = a2Var.c;
        this.E = U0();
        if (z11) {
            a2Var.a();
            W0(m1Var, t1Var, false);
        }
    }

    public final boolean X0(int i9) {
        if (this.f2008t == 0) {
            return (i9 == -1) != this.x;
        }
        return ((i9 == -1) == this.x) == U0();
    }

    public final void Y0(int i9, t1 t1Var) {
        int iO0;
        int i10;
        if (i9 > 0) {
            iO0 = P0();
            i10 = 1;
        } else {
            iO0 = O0();
            i10 = -1;
        }
        g0 g0Var = this.f2010v;
        g0Var.f2102a = true;
        f1(iO0, t1Var);
        e1(i10);
        g0Var.c = iO0 + g0Var.d;
        g0Var.f2103b = Math.abs(i9);
    }

    @Override // androidx.recyclerview.widget.e1
    public final void Z(int i9, int i10) {
        S0(i9, i10, 1);
    }

    public final void Z0(m1 m1Var, g0 g0Var) {
        int iMin;
        if (!g0Var.f2102a || g0Var.f2108i) {
            return;
        }
        if (g0Var.f2103b == 0) {
            if (g0Var.f2104e == -1) {
                a1(m1Var, g0Var.f2106g);
                return;
            } else {
                b1(m1Var, g0Var.f2105f);
                return;
            }
        }
        int i9 = 1;
        if (g0Var.f2104e == -1) {
            int i10 = g0Var.f2105f;
            int iH = this.f2005q[0].h(i10);
            while (i9 < this.f2004p) {
                int iH2 = this.f2005q[i9].h(i10);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i9++;
            }
            int i11 = i10 - iH;
            a1(m1Var, i11 < 0 ? g0Var.f2106g : g0Var.f2106g - Math.min(i11, g0Var.f2103b));
            return;
        }
        int i12 = g0Var.f2106g;
        int iF = this.f2005q[0].f(i12);
        while (i9 < this.f2004p) {
            int iF2 = this.f2005q[i9].f(i12);
            if (iF2 < iF) {
                iF = iF2;
            }
            i9++;
        }
        int i13 = iF - g0Var.f2106g;
        if (i13 < 0) {
            iMin = g0Var.f2105f;
        } else {
            iMin = Math.min(i13, g0Var.f2103b) + g0Var.f2105f;
        }
        b1(m1Var, iMin);
    }

    @Override // androidx.recyclerview.widget.r1
    public final PointF a(int i9) {
        int iE0 = E0(i9);
        PointF pointF = new PointF();
        if (iE0 == 0) {
            return null;
        }
        if (this.f2008t == 0) {
            pointF.x = iE0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iE0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void a0() {
        this.B.a();
        p0();
    }

    public final void a1(m1 m1Var, int i9) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f2006r.e(viewU) < i9 || this.f2006r.o(viewU) < i9) {
                return;
            }
            b2 b2Var = (b2) viewU.getLayoutParams();
            b2Var.getClass();
            if (b2Var.f2046e.f2097a.size() == 1) {
                return;
            }
            f2 f2Var = b2Var.f2046e;
            ArrayList arrayList = f2Var.f2097a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            b2 b2Var2 = (b2) view.getLayoutParams();
            b2Var2.f2046e = null;
            if (b2Var2.f2095a.isRemoved() || b2Var2.f2095a.isUpdated()) {
                f2Var.d -= f2Var.f2100f.f2006r.c(view);
            }
            if (size == 1) {
                f2Var.f2098b = Integer.MIN_VALUE;
            }
            f2Var.c = Integer.MIN_VALUE;
            m0(viewU, m1Var);
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final void b0(int i9, int i10) {
        S0(i9, i10, 8);
    }

    public final void b1(m1 m1Var, int i9) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f2006r.b(viewU) > i9 || this.f2006r.n(viewU) > i9) {
                return;
            }
            b2 b2Var = (b2) viewU.getLayoutParams();
            b2Var.getClass();
            if (b2Var.f2046e.f2097a.size() == 1) {
                return;
            }
            f2 f2Var = b2Var.f2046e;
            ArrayList arrayList = f2Var.f2097a;
            View view = (View) arrayList.remove(0);
            b2 b2Var2 = (b2) view.getLayoutParams();
            b2Var2.f2046e = null;
            if (arrayList.size() == 0) {
                f2Var.c = Integer.MIN_VALUE;
            }
            if (b2Var2.f2095a.isRemoved() || b2Var2.f2095a.isUpdated()) {
                f2Var.d -= f2Var.f2100f.f2006r.c(view);
            }
            f2Var.f2098b = Integer.MIN_VALUE;
            m0(viewU, m1Var);
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final void c(String str) {
        RecyclerView recyclerView;
        if (this.F != null || (recyclerView = this.f2081b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    @Override // androidx.recyclerview.widget.e1
    public final void c0(int i9, int i10) {
        S0(i9, i10, 2);
    }

    public final void c1() {
        if (this.f2008t == 1 || !U0()) {
            this.x = this.f2011w;
        } else {
            this.x = !this.f2011w;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean d() {
        return this.f2008t == 0;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void d0(int i9, int i10) {
        S0(i9, i10, 4);
    }

    public final int d1(int i9, m1 m1Var, t1 t1Var) {
        if (v() == 0 || i9 == 0) {
            return 0;
        }
        Y0(i9, t1Var);
        g0 g0Var = this.f2010v;
        int iJ0 = J0(m1Var, g0Var, t1Var);
        if (g0Var.f2103b >= iJ0) {
            i9 = i9 < 0 ? -iJ0 : iJ0;
        }
        this.f2006r.p(-i9);
        this.D = this.x;
        g0Var.f2103b = 0;
        Z0(m1Var, g0Var);
        return i9;
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean e() {
        return this.f2008t == 1;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void e0(m1 m1Var, t1 t1Var) {
        W0(m1Var, t1Var, true);
    }

    public final void e1(int i9) {
        g0 g0Var = this.f2010v;
        g0Var.f2104e = i9;
        g0Var.d = this.x != (i9 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean f(f1 f1Var) {
        return f1Var instanceof b2;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void f0(t1 t1Var) {
        this.f2013z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final void f1(int i9, t1 t1Var) {
        int iL;
        int iL2;
        int i10;
        g0 g0Var = this.f2010v;
        boolean z10 = false;
        g0Var.f2103b = 0;
        g0Var.c = i9;
        s1 s1Var = this.f2082e;
        if (!(s1Var != null && s1Var.g()) || (i10 = t1Var.f2219a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.x == (i10 < i9)) {
                iL = this.f2006r.l();
                iL2 = 0;
            } else {
                iL2 = this.f2006r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView == null || !recyclerView.mClipToPadding) {
            g0Var.f2106g = this.f2006r.f() + iL;
            g0Var.f2105f = -iL2;
        } else {
            g0Var.f2105f = this.f2006r.k() - iL2;
            g0Var.f2106g = this.f2006r.g() + iL;
        }
        g0Var.f2107h = false;
        g0Var.f2102a = true;
        if (this.f2006r.i() == 0 && this.f2006r.f() == 0) {
            z10 = true;
        }
        g0Var.f2108i = z10;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void g0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.F = savedState;
            if (this.f2013z != -1) {
                savedState.d = null;
                savedState.c = 0;
                savedState.f2016a = -1;
                savedState.f2017b = -1;
                savedState.d = null;
                savedState.c = 0;
                savedState.f2018e = 0;
                savedState.f2019f = null;
                savedState.f2020g = null;
            }
            p0();
        }
    }

    public final void g1(f2 f2Var, int i9, int i10) {
        int i11 = f2Var.d;
        int i12 = f2Var.f2099e;
        if (i9 != -1) {
            int i13 = f2Var.c;
            if (i13 == Integer.MIN_VALUE) {
                f2Var.a();
                i13 = f2Var.c;
            }
            if (i13 - i11 >= i10) {
                this.f2012y.set(i12, false);
                return;
            }
            return;
        }
        int i14 = f2Var.f2098b;
        if (i14 == Integer.MIN_VALUE) {
            View view = (View) f2Var.f2097a.get(0);
            b2 b2Var = (b2) view.getLayoutParams();
            f2Var.f2098b = f2Var.f2100f.f2006r.e(view);
            b2Var.getClass();
            i14 = f2Var.f2098b;
        }
        if (i14 + i11 <= i10) {
            this.f2012y.set(i12, false);
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final void h(int i9, int i10, t1 t1Var, z zVar) {
        g0 g0Var;
        int iF;
        int iH;
        if (this.f2008t != 0) {
            i9 = i10;
        }
        if (v() == 0 || i9 == 0) {
            return;
        }
        Y0(i9, t1Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f2004p) {
            this.J = new int[this.f2004p];
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f2004p;
            g0Var = this.f2010v;
            if (i11 >= i13) {
                break;
            }
            if (g0Var.d == -1) {
                iF = g0Var.f2105f;
                iH = this.f2005q[i11].h(iF);
            } else {
                iF = this.f2005q[i11].f(g0Var.f2106g);
                iH = g0Var.f2106g;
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
            int i16 = g0Var.c;
            if (i16 < 0 || i16 >= t1Var.b()) {
                return;
            }
            zVar.a(g0Var.c, this.J[i15]);
            g0Var.c += g0Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final Parcelable h0() {
        int iH;
        int iK;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.c = savedState.c;
            savedState2.f2016a = savedState.f2016a;
            savedState2.f2017b = savedState.f2017b;
            savedState2.d = savedState.d;
            savedState2.f2018e = savedState.f2018e;
            savedState2.f2019f = savedState.f2019f;
            savedState2.f2021h = savedState.f2021h;
            savedState2.f2022i = savedState.f2022i;
            savedState2.f2023j = savedState.f2023j;
            savedState2.f2020g = savedState.f2020g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.f2021h = this.f2011w;
        savedState3.f2022i = this.D;
        savedState3.f2023j = this.E;
        d2 d2Var = this.B;
        if (d2Var == null || (iArr = (int[]) d2Var.f2061a) == null) {
            savedState3.f2018e = 0;
        } else {
            savedState3.f2019f = iArr;
            savedState3.f2018e = iArr.length;
            savedState3.f2020g = (ArrayList) d2Var.f2062b;
        }
        if (v() > 0) {
            savedState3.f2016a = this.D ? P0() : O0();
            View viewK0 = this.x ? K0(true) : L0(true);
            savedState3.f2017b = viewK0 != null ? e1.J(viewK0) : -1;
            int i9 = this.f2004p;
            savedState3.c = i9;
            savedState3.d = new int[i9];
            for (int i10 = 0; i10 < this.f2004p; i10++) {
                if (this.D) {
                    iH = this.f2005q[i10].f(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.f2006r.g();
                        iH -= iK;
                    }
                } else {
                    iH = this.f2005q[i10].h(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.f2006r.k();
                        iH -= iK;
                    }
                }
                savedState3.d[i10] = iH;
            }
        } else {
            savedState3.f2016a = -1;
            savedState3.f2017b = -1;
            savedState3.c = 0;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void i0(int i9) {
        if (i9 == 0) {
            F0();
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final int j(t1 t1Var) {
        return G0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int k(t1 t1Var) {
        return H0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int l(t1 t1Var) {
        return I0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int m(t1 t1Var) {
        return G0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int n(t1 t1Var) {
        return H0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int o(t1 t1Var) {
        return I0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int q0(int i9, m1 m1Var, t1 t1Var) {
        return d1(i9, m1Var, t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final f1 r() {
        return this.f2008t == 0 ? new b2(-2, -1) : new b2(-1, -2);
    }

    @Override // androidx.recyclerview.widget.e1
    public final void r0(int i9) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.f2016a != i9) {
            savedState.d = null;
            savedState.c = 0;
            savedState.f2016a = -1;
            savedState.f2017b = -1;
        }
        this.f2013z = i9;
        this.A = Integer.MIN_VALUE;
        p0();
    }

    @Override // androidx.recyclerview.widget.e1
    public final f1 s(Context context, AttributeSet attributeSet) {
        return new b2(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int s0(int i9, m1 m1Var, t1 t1Var) {
        return d1(i9, m1Var, t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final f1 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b2((ViewGroup.MarginLayoutParams) layoutParams) : new b2(layoutParams);
    }

    @Override // androidx.recyclerview.widget.e1
    public final void v0(int i9, int i10, Rect rect) {
        int iG;
        int iG2;
        int i11 = this.f2004p;
        int iH = H() + G();
        int iF = F() + I();
        if (this.f2008t == 1) {
            int iHeight = rect.height() + iF;
            RecyclerView recyclerView = this.f2081b;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            iG2 = e1.g(i10, iHeight, androidx.core.view.e0.d(recyclerView));
            iG = e1.g(i9, (this.f2009u * i11) + iH, androidx.core.view.e0.e(this.f2081b));
        } else {
            int iWidth = rect.width() + iH;
            RecyclerView recyclerView2 = this.f2081b;
            WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
            iG = e1.g(i9, iWidth, androidx.core.view.e0.e(recyclerView2));
            iG2 = e1.g(i10, (this.f2009u * i11) + iF, androidx.core.view.e0.d(this.f2081b));
        }
        this.f2081b.setMeasuredDimension(iG, iG2);
    }
}
