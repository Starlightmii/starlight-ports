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
import com.heytap.backup.sdk.common.utils.ModuleType;
import com.heytap.mcssdk.mode.Message;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends e1 implements r1 {
    public final h0 A;
    public final i0 B;
    public final int C;
    public final int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j0 f1990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.emoji2.text.f f1991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1992s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1993t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1995v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1996w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1997y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public SavedState f1998z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new k0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2000b;
        public boolean c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            parcel.writeInt(this.f1999a);
            parcel.writeInt(this.f2000b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i9) {
        this.f1989p = 1;
        this.f1993t = false;
        this.f1994u = false;
        this.f1995v = false;
        this.f1996w = true;
        this.x = -1;
        this.f1997y = Integer.MIN_VALUE;
        this.f1998z = null;
        this.A = new h0();
        this.B = new i0();
        this.C = 2;
        this.D = new int[2];
        e1(i9);
        c(null);
        if (this.f1993t) {
            this.f1993t = false;
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public void B0(RecyclerView recyclerView, int i9) {
        l0 l0Var = new l0(recyclerView.getContext());
        l0Var.f2200a = i9;
        C0(l0Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public boolean D0() {
        return this.f1998z == null && this.f1992s == this.f1995v;
    }

    public void E0(t1 t1Var, int[] iArr) {
        int i9;
        int iL = t1Var.f2219a != -1 ? this.f1991r.l() : 0;
        if (this.f1990q.f2133f == -1) {
            i9 = 0;
        } else {
            i9 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i9;
    }

    public void F0(t1 t1Var, j0 j0Var, z zVar) {
        int i9 = j0Var.d;
        if (i9 < 0 || i9 >= t1Var.b()) {
            return;
        }
        zVar.a(i9, Math.max(0, j0Var.f2134g));
    }

    public final int G0(t1 t1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        androidx.emoji2.text.f fVar = this.f1991r;
        boolean z10 = !this.f1996w;
        return u4.d.n(t1Var, fVar, N0(z10), M0(z10), this, this.f1996w);
    }

    public final int H0(t1 t1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        androidx.emoji2.text.f fVar = this.f1991r;
        boolean z10 = !this.f1996w;
        return u4.d.o(t1Var, fVar, N0(z10), M0(z10), this, this.f1996w, this.f1994u);
    }

    public final int I0(t1 t1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        androidx.emoji2.text.f fVar = this.f1991r;
        boolean z10 = !this.f1996w;
        return u4.d.p(t1Var, fVar, N0(z10), M0(z10), this, this.f1996w);
    }

    public final int J0(int i9) {
        if (i9 == 1) {
            return (this.f1989p != 1 && X0()) ? 1 : -1;
        }
        if (i9 == 2) {
            return (this.f1989p != 1 && X0()) ? -1 : 1;
        }
        if (i9 == 17) {
            return this.f1989p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i9 == 33) {
            return this.f1989p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i9 != 66) {
            return (i9 == 130 && this.f1989p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f1989p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void K0() {
        if (this.f1990q == null) {
            j0 j0Var = new j0();
            j0Var.f2130a = true;
            j0Var.f2135h = 0;
            j0Var.f2136i = 0;
            j0Var.f2138k = null;
            this.f1990q = j0Var;
        }
    }

    public final int L0(m1 m1Var, j0 j0Var, t1 t1Var, boolean z10) {
        int i9 = j0Var.c;
        int i10 = j0Var.f2134g;
        if (i10 != Integer.MIN_VALUE) {
            if (i9 < 0) {
                j0Var.f2134g = i10 + i9;
            }
            a1(m1Var, j0Var);
        }
        int i11 = j0Var.c + j0Var.f2135h;
        while (true) {
            if ((!j0Var.f2139l && i11 <= 0) || !j0Var.b(t1Var)) {
                break;
            }
            i0 i0Var = this.B;
            i0Var.f2128a = 0;
            i0Var.f2129b = false;
            i0Var.c = false;
            i0Var.d = false;
            Y0(m1Var, t1Var, j0Var, i0Var);
            if (!i0Var.f2129b) {
                int i12 = j0Var.f2131b;
                int i13 = i0Var.f2128a;
                j0Var.f2131b = (j0Var.f2133f * i13) + i12;
                if (!i0Var.c || j0Var.f2138k != null || !t1Var.f2223g) {
                    j0Var.c -= i13;
                    i11 -= i13;
                }
                int i14 = j0Var.f2134g;
                if (i14 != Integer.MIN_VALUE) {
                    int i15 = i14 + i13;
                    j0Var.f2134g = i15;
                    int i16 = j0Var.c;
                    if (i16 < 0) {
                        j0Var.f2134g = i15 + i16;
                    }
                    a1(m1Var, j0Var);
                }
                if (z10 && i0Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i9 - j0Var.c;
    }

    public final View M0(boolean z10) {
        return this.f1994u ? R0(0, v(), z10, true) : R0(v() - 1, -1, z10, true);
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean N() {
        return true;
    }

    public final View N0(boolean z10) {
        return this.f1994u ? R0(v() - 1, -1, z10, true) : R0(0, v(), z10, true);
    }

    public final int O0() {
        View viewR0 = R0(0, v(), false, true);
        if (viewR0 == null) {
            return -1;
        }
        return e1.J(viewR0);
    }

    public final int P0() {
        View viewR0 = R0(v() - 1, -1, false, true);
        if (viewR0 == null) {
            return -1;
        }
        return e1.J(viewR0);
    }

    public final View Q0(int i9, int i10) {
        int i11;
        int i12;
        K0();
        if (i10 <= i9 && i10 >= i9) {
            return u(i9);
        }
        if (this.f1991r.e(u(i9)) < this.f1991r.k()) {
            i11 = 16644;
            i12 = 16388;
        } else {
            i11 = 4161;
            i12 = Message.MESSAGE_NOTIFICATION;
        }
        return this.f1989p == 0 ? this.c.c(i9, i10, i11, i12) : this.d.c(i9, i10, i11, i12);
    }

    public final View R0(int i9, int i10, boolean z10, boolean z11) {
        K0();
        int i11 = ModuleType.TYPE_WEATHER;
        int i12 = z10 ? 24579 : 320;
        if (!z11) {
            i11 = 0;
        }
        return this.f1989p == 0 ? this.c.c(i9, i10, i12, i11) : this.d.c(i9, i10, i12, i11);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View S0(m1 m1Var, t1 t1Var, boolean z10, boolean z11) {
        int i9;
        int iV;
        int i10;
        K0();
        int iV2 = v();
        if (z11) {
            iV = v() - 1;
            i9 = -1;
            i10 = -1;
        } else {
            i9 = iV2;
            iV = 0;
            i10 = 1;
        }
        int iB = t1Var.b();
        int iK = this.f1991r.k();
        int iG = this.f1991r.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i9) {
            View viewU = u(iV);
            int iJ = e1.J(viewU);
            int iE = this.f1991r.e(viewU);
            int iB2 = this.f1991r.b(viewU);
            if (iJ >= 0 && iJ < iB) {
                if (!((f1) viewU.getLayoutParams()).f2095a.isRemoved()) {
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

    @Override // androidx.recyclerview.widget.e1
    public final void T(RecyclerView recyclerView) {
    }

    public final int T0(int i9, m1 m1Var, t1 t1Var, boolean z10) {
        int iG;
        int iG2 = this.f1991r.g() - i9;
        if (iG2 <= 0) {
            return 0;
        }
        int i10 = -d1(-iG2, m1Var, t1Var);
        int i11 = i9 + i10;
        if (!z10 || (iG = this.f1991r.g() - i11) <= 0) {
            return i10;
        }
        this.f1991r.p(iG);
        return iG + i10;
    }

    @Override // androidx.recyclerview.widget.e1
    public View U(View view, int i9, m1 m1Var, t1 t1Var) {
        int iJ0;
        View viewQ0;
        c1();
        if (v() == 0 || (iJ0 = J0(i9)) == Integer.MIN_VALUE) {
            return null;
        }
        K0();
        g1(iJ0, (int) (this.f1991r.l() * 0.33333334f), false, t1Var);
        j0 j0Var = this.f1990q;
        j0Var.f2134g = Integer.MIN_VALUE;
        j0Var.f2130a = false;
        L0(m1Var, j0Var, t1Var, true);
        if (iJ0 == -1) {
            viewQ0 = this.f1994u ? Q0(v() - 1, -1) : Q0(0, v());
        } else {
            viewQ0 = this.f1994u ? Q0(0, v()) : Q0(v() - 1, -1);
        }
        View viewW0 = iJ0 == -1 ? W0() : V0();
        if (!viewW0.hasFocusable()) {
            return viewQ0;
        }
        if (viewQ0 == null) {
            return null;
        }
        return viewW0;
    }

    public final int U0(int i9, m1 m1Var, t1 t1Var, boolean z10) {
        int iK;
        int iK2 = i9 - this.f1991r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i10 = -d1(iK2, m1Var, t1Var);
        int i11 = i9 + i10;
        if (!z10 || (iK = i11 - this.f1991r.k()) <= 0) {
            return i10;
        }
        this.f1991r.p(-iK);
        return i10 - iK;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void V(AccessibilityEvent accessibilityEvent) {
        super.V(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(O0());
            accessibilityEvent.setToIndex(P0());
        }
    }

    public final View V0() {
        return u(this.f1994u ? 0 : v() - 1);
    }

    public final View W0() {
        return u(this.f1994u ? v() - 1 : 0);
    }

    public final boolean X0() {
        return E() == 1;
    }

    public void Y0(m1 m1Var, t1 t1Var, j0 j0Var, i0 i0Var) {
        int I;
        int i9;
        int iD;
        int i10;
        int iD2;
        View viewC = j0Var.c(m1Var);
        if (viewC == null) {
            i0Var.f2129b = true;
            return;
        }
        f1 f1Var = (f1) viewC.getLayoutParams();
        if (j0Var.f2138k == null) {
            if (this.f1994u == (j0Var.f2133f == -1)) {
                b(viewC, -1, false);
            } else {
                b(viewC, 0, false);
            }
        } else {
            if (this.f1994u == (j0Var.f2133f == -1)) {
                b(viewC, -1, true);
            } else {
                b(viewC, 0, true);
            }
        }
        f1 f1Var2 = (f1) viewC.getLayoutParams();
        Rect itemDecorInsetsForChild = this.f2081b.getItemDecorInsetsForChild(viewC);
        int i11 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
        int i12 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
        int iW = e1.w(this.f2091n, this.f2089l, H() + G() + ((ViewGroup.MarginLayoutParams) f1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) f1Var2).rightMargin + i11, ((ViewGroup.MarginLayoutParams) f1Var2).width, d());
        int iW2 = e1.w(this.f2092o, this.f2090m, F() + I() + ((ViewGroup.MarginLayoutParams) f1Var2).topMargin + ((ViewGroup.MarginLayoutParams) f1Var2).bottomMargin + i12, ((ViewGroup.MarginLayoutParams) f1Var2).height, e());
        if (y0(viewC, iW, iW2, f1Var2)) {
            viewC.measure(iW, iW2);
        }
        i0Var.f2128a = this.f1991r.c(viewC);
        if (this.f1989p == 1) {
            if (X0()) {
                iD = this.f2091n - H();
                iD2 = iD - this.f1991r.d(viewC);
            } else {
                int iG = G();
                iD = this.f1991r.d(viewC) + iG;
                iD2 = iG;
            }
            if (j0Var.f2133f == -1) {
                i10 = j0Var.f2131b;
                I = i10 - i0Var.f2128a;
            } else {
                I = j0Var.f2131b;
                i10 = i0Var.f2128a + I;
            }
        } else {
            I = I();
            int iD3 = this.f1991r.d(viewC) + I;
            if (j0Var.f2133f == -1) {
                iD = j0Var.f2131b;
                i9 = iD - i0Var.f2128a;
            } else {
                i9 = j0Var.f2131b;
                iD = i0Var.f2128a + i9;
            }
            int i13 = i9;
            i10 = iD3;
            iD2 = i13;
        }
        e1.P(viewC, iD2, I, iD, i10);
        if (f1Var.f2095a.isRemoved() || f1Var.f2095a.isUpdated()) {
            i0Var.c = true;
        }
        i0Var.d = viewC.hasFocusable();
    }

    public void Z0(m1 m1Var, t1 t1Var, h0 h0Var, int i9) {
    }

    @Override // androidx.recyclerview.widget.r1
    public final PointF a(int i9) {
        if (v() == 0) {
            return null;
        }
        int i10 = (i9 < e1.J(u(0))) != this.f1994u ? -1 : 1;
        return this.f1989p == 0 ? new PointF(i10, 0.0f) : new PointF(0.0f, i10);
    }

    public final void a1(m1 m1Var, j0 j0Var) {
        if (!j0Var.f2130a || j0Var.f2139l) {
            return;
        }
        int i9 = j0Var.f2134g;
        int i10 = j0Var.f2136i;
        if (j0Var.f2133f == -1) {
            int iV = v();
            if (i9 < 0) {
                return;
            }
            int iF = (this.f1991r.f() - i9) + i10;
            if (this.f1994u) {
                for (int i11 = 0; i11 < iV; i11++) {
                    View viewU = u(i11);
                    if (this.f1991r.e(viewU) < iF || this.f1991r.o(viewU) < iF) {
                        b1(m1Var, 0, i11);
                        return;
                    }
                }
                return;
            }
            int i12 = iV - 1;
            for (int i13 = i12; i13 >= 0; i13--) {
                View viewU2 = u(i13);
                if (this.f1991r.e(viewU2) < iF || this.f1991r.o(viewU2) < iF) {
                    b1(m1Var, i12, i13);
                    return;
                }
            }
            return;
        }
        if (i9 < 0) {
            return;
        }
        int i14 = i9 - i10;
        int iV2 = v();
        if (!this.f1994u) {
            for (int i15 = 0; i15 < iV2; i15++) {
                View viewU3 = u(i15);
                if (this.f1991r.b(viewU3) > i14 || this.f1991r.n(viewU3) > i14) {
                    b1(m1Var, 0, i15);
                    return;
                }
            }
            return;
        }
        int i16 = iV2 - 1;
        for (int i17 = i16; i17 >= 0; i17--) {
            View viewU4 = u(i17);
            if (this.f1991r.b(viewU4) > i14 || this.f1991r.n(viewU4) > i14) {
                b1(m1Var, i16, i17);
                return;
            }
        }
    }

    public final void b1(m1 m1Var, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        if (i10 <= i9) {
            while (i9 > i10) {
                View viewU = u(i9);
                n0(i9);
                m1Var.g(viewU);
                i9--;
            }
            return;
        }
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            View viewU2 = u(i11);
            n0(i11);
            m1Var.g(viewU2);
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final void c(String str) {
        RecyclerView recyclerView;
        if (this.f1998z != null || (recyclerView = this.f2081b) == null) {
            return;
        }
        recyclerView.assertNotInLayoutOrScroll(str);
    }

    public final void c1() {
        if (this.f1989p == 1 || !X0()) {
            this.f1994u = this.f1993t;
        } else {
            this.f1994u = !this.f1993t;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean d() {
        return this.f1989p == 0;
    }

    public final int d1(int i9, m1 m1Var, t1 t1Var) {
        if (v() == 0 || i9 == 0) {
            return 0;
        }
        K0();
        this.f1990q.f2130a = true;
        int i10 = i9 > 0 ? 1 : -1;
        int iAbs = Math.abs(i9);
        g1(i10, iAbs, true, t1Var);
        j0 j0Var = this.f1990q;
        int iL0 = L0(m1Var, j0Var, t1Var, false) + j0Var.f2134g;
        if (iL0 < 0) {
            return 0;
        }
        if (iAbs > iL0) {
            i9 = i10 * iL0;
        }
        this.f1991r.p(-i9);
        this.f1990q.f2137j = i9;
        return i9;
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean e() {
        return this.f1989p == 1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x020c  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0213  */
    /* JADX WARN: Code duplicated, block: B:126:0x0216 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0218  */
    /* JADX WARN: Code duplicated, block: B:129:0x021c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0220  */
    /* JADX WARN: Code duplicated, block: B:133:0x0227  */
    /* JADX WARN: Code duplicated, block: B:134:0x022d  */
    /* JADX WARN: Code duplicated, block: B:91:0x018a  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    @Override // androidx.recyclerview.widget.e1
    public void e0(m1 m1Var, t1 t1Var) {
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
        f1 f1Var;
        int i9;
        int i10;
        int i11;
        List list;
        int i12;
        int i13;
        int iT0;
        int i14;
        View viewQ;
        int iE2;
        int iG2;
        int i15;
        int i16 = -1;
        if (!(this.f1998z == null && this.x == -1) && t1Var.b() == 0) {
            k0(m1Var);
            return;
        }
        SavedState savedState = this.f1998z;
        if (savedState != null && (i15 = savedState.f1999a) >= 0) {
            this.x = i15;
        }
        K0();
        this.f1990q.f2130a = false;
        c1();
        RecyclerView recyclerView2 = this.f2081b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f2080a.c.contains(focusedChild)) {
            focusedChild = null;
        }
        h0 h0Var = this.A;
        if (!h0Var.f2123e || this.x != -1 || this.f1998z != null) {
            h0Var.d();
            h0Var.d = this.f1994u ^ this.f1995v;
            if (t1Var.f2223g || (i9 = this.x) == -1) {
                if (v() != 0) {
                    recyclerView = this.f2081b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f2080a.c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        f1Var = (f1) focusedChild2.getLayoutParams();
                        if (!f1Var.f2095a.isRemoved() || f1Var.f2095a.getLayoutPosition() < 0 || f1Var.f2095a.getLayoutPosition() >= t1Var.b()) {
                            z10 = this.f1992s;
                            z11 = this.f1995v;
                            if (z10 == z11 || (viewS0 = S0(m1Var, t1Var, h0Var.d, z11)) == null) {
                                h0Var.a();
                                if (this.f1995v) {
                                    iB = t1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                h0Var.f2122b = iB;
                            } else {
                                h0Var.b(viewS0, e1.J(viewS0));
                                if (!t1Var.f2223g && D0()) {
                                    iE = this.f1991r.e(viewS0);
                                    iB2 = this.f1991r.b(viewS0);
                                    iK = this.f1991r.k();
                                    iG = this.f1991r.g();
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
                                        if (h0Var.d) {
                                            iK = iG;
                                        }
                                        h0Var.c = iK;
                                    }
                                }
                            }
                        } else {
                            h0Var.c(focusedChild2, e1.J(focusedChild2));
                        }
                    } else {
                        z10 = this.f1992s;
                        z11 = this.f1995v;
                        if (z10 == z11) {
                            h0Var.a();
                            if (this.f1995v) {
                                iB = t1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            h0Var.f2122b = iB;
                        } else {
                            h0Var.b(viewS0, e1.J(viewS0));
                            if (!t1Var.f2223g) {
                                iE = this.f1991r.e(viewS0);
                                iB2 = this.f1991r.b(viewS0);
                                iK = this.f1991r.k();
                                iG = this.f1991r.g();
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
                                    if (h0Var.d) {
                                        iK = iG;
                                    }
                                    h0Var.c = iK;
                                } else {
                                    if (h0Var.d) {
                                        iK = iG;
                                    }
                                    h0Var.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    h0Var.a();
                    if (this.f1995v) {
                        iB = t1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    h0Var.f2122b = iB;
                }
            } else if (i9 < 0 || i9 >= t1Var.b()) {
                this.x = -1;
                this.f1997y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.f2081b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        f1Var = (f1) focusedChild2.getLayoutParams();
                        if (f1Var.f2095a.isRemoved()) {
                            z10 = this.f1992s;
                            z11 = this.f1995v;
                            if (z10 == z11) {
                                h0Var.a();
                                if (this.f1995v) {
                                    iB = t1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                h0Var.f2122b = iB;
                            } else {
                                h0Var.b(viewS0, e1.J(viewS0));
                                if (!t1Var.f2223g) {
                                    iE = this.f1991r.e(viewS0);
                                    iB2 = this.f1991r.b(viewS0);
                                    iK = this.f1991r.k();
                                    iG = this.f1991r.g();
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
                                        if (h0Var.d) {
                                            iK = iG;
                                        }
                                        h0Var.c = iK;
                                    } else {
                                        if (h0Var.d) {
                                            iK = iG;
                                        }
                                        h0Var.c = iK;
                                    }
                                }
                            }
                        } else {
                            z10 = this.f1992s;
                            z11 = this.f1995v;
                            if (z10 == z11) {
                                h0Var.a();
                                if (this.f1995v) {
                                    iB = t1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                h0Var.f2122b = iB;
                            } else {
                                h0Var.b(viewS0, e1.J(viewS0));
                                if (!t1Var.f2223g) {
                                    iE = this.f1991r.e(viewS0);
                                    iB2 = this.f1991r.b(viewS0);
                                    iK = this.f1991r.k();
                                    iG = this.f1991r.g();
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
                                        if (h0Var.d) {
                                            iK = iG;
                                        }
                                        h0Var.c = iK;
                                    } else {
                                        if (h0Var.d) {
                                            iK = iG;
                                        }
                                        h0Var.c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = this.f1992s;
                        z11 = this.f1995v;
                        if (z10 == z11) {
                            h0Var.a();
                            if (this.f1995v) {
                                iB = t1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            h0Var.f2122b = iB;
                        } else {
                            h0Var.b(viewS0, e1.J(viewS0));
                            if (!t1Var.f2223g) {
                                iE = this.f1991r.e(viewS0);
                                iB2 = this.f1991r.b(viewS0);
                                iK = this.f1991r.k();
                                iG = this.f1991r.g();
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
                                    if (h0Var.d) {
                                        iK = iG;
                                    }
                                    h0Var.c = iK;
                                } else {
                                    if (h0Var.d) {
                                        iK = iG;
                                    }
                                    h0Var.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    h0Var.a();
                    if (this.f1995v) {
                        iB = t1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    h0Var.f2122b = iB;
                }
            } else {
                int i17 = this.x;
                h0Var.f2122b = i17;
                SavedState savedState2 = this.f1998z;
                if (savedState2 != null && savedState2.f1999a >= 0) {
                    boolean z14 = savedState2.c;
                    h0Var.d = z14;
                    if (z14) {
                        h0Var.c = this.f1991r.g() - this.f1998z.f2000b;
                    } else {
                        h0Var.c = this.f1991r.k() + this.f1998z.f2000b;
                    }
                } else if (this.f1997y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i17);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            h0Var.d = (this.x < e1.J(u(0))) == this.f1994u;
                        }
                        h0Var.a();
                    } else if (this.f1991r.c(viewQ2) > this.f1991r.l()) {
                        h0Var.a();
                    } else if (this.f1991r.e(viewQ2) - this.f1991r.k() < 0) {
                        h0Var.c = this.f1991r.k();
                        h0Var.d = false;
                    } else if (this.f1991r.g() - this.f1991r.b(viewQ2) < 0) {
                        h0Var.c = this.f1991r.g();
                        h0Var.d = true;
                    } else {
                        h0Var.c = h0Var.d ? this.f1991r.m() + this.f1991r.b(viewQ2) : this.f1991r.e(viewQ2);
                    }
                } else {
                    boolean z15 = this.f1994u;
                    h0Var.d = z15;
                    if (z15) {
                        h0Var.c = this.f1991r.g() - this.f1997y;
                    } else {
                        h0Var.c = this.f1991r.k() + this.f1997y;
                    }
                }
            }
            h0Var.f2123e = true;
        } else if (focusedChild != null && (this.f1991r.e(focusedChild) >= this.f1991r.g() || this.f1991r.b(focusedChild) <= this.f1991r.k())) {
            h0Var.c(focusedChild, e1.J(focusedChild));
        }
        j0 j0Var = this.f1990q;
        j0Var.f2133f = j0Var.f2137j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(t1Var, iArr);
        int iK2 = this.f1991r.k() + Math.max(0, iArr[0]);
        int iH = this.f1991r.h() + Math.max(0, iArr[1]);
        if (t1Var.f2223g && (i14 = this.x) != -1 && this.f1997y != Integer.MIN_VALUE && (viewQ = q(i14)) != null) {
            if (this.f1994u) {
                iG2 = this.f1991r.g() - this.f1991r.b(viewQ);
                iE2 = this.f1997y;
            } else {
                iE2 = this.f1991r.e(viewQ) - this.f1991r.k();
                iG2 = this.f1997y;
            }
            int i18 = iG2 - iE2;
            if (i18 > 0) {
                iK2 += i18;
            } else {
                iH -= i18;
            }
        }
        if (!h0Var.d ? !this.f1994u : this.f1994u) {
            i16 = 1;
        }
        Z0(m1Var, t1Var, h0Var, i16);
        p(m1Var);
        this.f1990q.f2139l = this.f1991r.i() == 0 && this.f1991r.f() == 0;
        this.f1990q.getClass();
        this.f1990q.f2136i = 0;
        if (h0Var.d) {
            i1(h0Var.f2122b, h0Var.c);
            j0 j0Var2 = this.f1990q;
            j0Var2.f2135h = iK2;
            L0(m1Var, j0Var2, t1Var, false);
            j0 j0Var3 = this.f1990q;
            i11 = j0Var3.f2131b;
            int i19 = j0Var3.d;
            int i20 = j0Var3.c;
            if (i20 > 0) {
                iH += i20;
            }
            h1(h0Var.f2122b, h0Var.c);
            j0 j0Var4 = this.f1990q;
            j0Var4.f2135h = iH;
            j0Var4.d += j0Var4.f2132e;
            L0(m1Var, j0Var4, t1Var, false);
            j0 j0Var5 = this.f1990q;
            i10 = j0Var5.f2131b;
            int i21 = j0Var5.c;
            if (i21 > 0) {
                i1(i19, i11);
                j0 j0Var6 = this.f1990q;
                j0Var6.f2135h = i21;
                L0(m1Var, j0Var6, t1Var, false);
                i11 = this.f1990q.f2131b;
            }
        } else {
            h1(h0Var.f2122b, h0Var.c);
            j0 j0Var7 = this.f1990q;
            j0Var7.f2135h = iH;
            L0(m1Var, j0Var7, t1Var, false);
            j0 j0Var8 = this.f1990q;
            i10 = j0Var8.f2131b;
            int i22 = j0Var8.d;
            int i23 = j0Var8.c;
            if (i23 > 0) {
                iK2 += i23;
            }
            i1(h0Var.f2122b, h0Var.c);
            j0 j0Var9 = this.f1990q;
            j0Var9.f2135h = iK2;
            j0Var9.d += j0Var9.f2132e;
            L0(m1Var, j0Var9, t1Var, false);
            j0 j0Var10 = this.f1990q;
            int i24 = j0Var10.f2131b;
            int i25 = j0Var10.c;
            if (i25 > 0) {
                h1(i22, i10);
                j0 j0Var11 = this.f1990q;
                j0Var11.f2135h = i25;
                L0(m1Var, j0Var11, t1Var, false);
                i10 = this.f1990q.f2131b;
            }
            i11 = i24;
        }
        if (v() > 0) {
            if (this.f1994u ^ this.f1995v) {
                int iT1 = T0(i10, m1Var, t1Var, true);
                i12 = i11 + iT1;
                i13 = i10 + iT1;
                iT0 = U0(i12, m1Var, t1Var, false);
            } else {
                int iU0 = U0(i11, m1Var, t1Var, true);
                i12 = i11 + iU0;
                i13 = i10 + iU0;
                iT0 = T0(i13, m1Var, t1Var, false);
            }
            i11 = i12 + iT0;
            i10 = i13 + iT0;
        }
        if (t1Var.f2227k && v() != 0 && !t1Var.f2223g && D0()) {
            List list2 = m1Var.d;
            int size = list2.size();
            int iJ = e1.J(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i26 = 0; i26 < size; i26++) {
                w1 w1Var = (w1) list2.get(i26);
                if (!w1Var.isRemoved()) {
                    if ((w1Var.getLayoutPosition() < iJ) != this.f1994u) {
                        iC += this.f1991r.c(w1Var.itemView);
                    } else {
                        iC2 += this.f1991r.c(w1Var.itemView);
                    }
                }
            }
            this.f1990q.f2138k = list2;
            if (iC > 0) {
                i1(e1.J(W0()), i11);
                j0 j0Var12 = this.f1990q;
                j0Var12.f2135h = iC;
                j0Var12.c = 0;
                j0Var12.a(null);
                L0(m1Var, this.f1990q, t1Var, false);
            }
            if (iC2 > 0) {
                h1(e1.J(V0()), i10);
                j0 j0Var13 = this.f1990q;
                j0Var13.f2135h = iC2;
                j0Var13.c = 0;
                list = null;
                j0Var13.a(null);
                L0(m1Var, this.f1990q, t1Var, false);
            } else {
                list = null;
            }
            this.f1990q.f2138k = list;
        }
        if (t1Var.f2223g) {
            h0Var.d();
        } else {
            androidx.emoji2.text.f fVar = this.f1991r;
            fVar.f1553a = fVar.l();
        }
        this.f1992s = this.f1995v;
    }

    public final void e1(int i9) {
        if (i9 != 0 && i9 != 1) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "invalid orientation:"));
        }
        c(null);
        if (i9 != this.f1989p || this.f1991r == null) {
            androidx.emoji2.text.f fVarA = androidx.emoji2.text.f.a(this, i9);
            this.f1991r = fVarA;
            this.A.f2121a = fVarA;
            this.f1989p = i9;
            p0();
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public void f0(t1 t1Var) {
        this.f1998z = null;
        this.x = -1;
        this.f1997y = Integer.MIN_VALUE;
        this.A.d();
    }

    public void f1(boolean z10) {
        c(null);
        if (this.f1995v == z10) {
            return;
        }
        this.f1995v = z10;
        p0();
    }

    @Override // androidx.recyclerview.widget.e1
    public final void g0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f1998z = savedState;
            if (this.x != -1) {
                savedState.f1999a = -1;
            }
            p0();
        }
    }

    public final void g1(int i9, int i10, boolean z10, t1 t1Var) {
        int iK;
        this.f1990q.f2139l = this.f1991r.i() == 0 && this.f1991r.f() == 0;
        this.f1990q.f2133f = i9;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(t1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z11 = i9 == 1;
        j0 j0Var = this.f1990q;
        int i11 = z11 ? iMax2 : iMax;
        j0Var.f2135h = i11;
        if (!z11) {
            iMax = iMax2;
        }
        j0Var.f2136i = iMax;
        if (z11) {
            j0Var.f2135h = this.f1991r.h() + i11;
            View viewV0 = V0();
            j0 j0Var2 = this.f1990q;
            j0Var2.f2132e = this.f1994u ? -1 : 1;
            int iJ = e1.J(viewV0);
            j0 j0Var3 = this.f1990q;
            j0Var2.d = iJ + j0Var3.f2132e;
            j0Var3.f2131b = this.f1991r.b(viewV0);
            iK = this.f1991r.b(viewV0) - this.f1991r.g();
        } else {
            View viewW0 = W0();
            j0 j0Var4 = this.f1990q;
            j0Var4.f2135h = this.f1991r.k() + j0Var4.f2135h;
            j0 j0Var5 = this.f1990q;
            j0Var5.f2132e = this.f1994u ? 1 : -1;
            int iJ2 = e1.J(viewW0);
            j0 j0Var6 = this.f1990q;
            j0Var5.d = iJ2 + j0Var6.f2132e;
            j0Var6.f2131b = this.f1991r.e(viewW0);
            iK = (-this.f1991r.e(viewW0)) + this.f1991r.k();
        }
        j0 j0Var7 = this.f1990q;
        j0Var7.c = i10;
        if (z10) {
            j0Var7.c = i10 - iK;
        }
        j0Var7.f2134g = iK;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void h(int i9, int i10, t1 t1Var, z zVar) {
        if (this.f1989p != 0) {
            i9 = i10;
        }
        if (v() == 0 || i9 == 0) {
            return;
        }
        K0();
        g1(i9 > 0 ? 1 : -1, Math.abs(i9), true, t1Var);
        F0(t1Var, this.f1990q, zVar);
    }

    @Override // androidx.recyclerview.widget.e1
    public final Parcelable h0() {
        SavedState savedState = this.f1998z;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f1999a = savedState.f1999a;
            savedState2.f2000b = savedState.f2000b;
            savedState2.c = savedState.c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (v() > 0) {
            K0();
            boolean z10 = this.f1992s ^ this.f1994u;
            savedState3.c = z10;
            if (z10) {
                View viewV0 = V0();
                savedState3.f2000b = this.f1991r.g() - this.f1991r.b(viewV0);
                savedState3.f1999a = e1.J(viewV0);
            } else {
                View viewW0 = W0();
                savedState3.f1999a = e1.J(viewW0);
                savedState3.f2000b = this.f1991r.e(viewW0) - this.f1991r.k();
            }
        } else {
            savedState3.f1999a = -1;
        }
        return savedState3;
    }

    public final void h1(int i9, int i10) {
        this.f1990q.c = this.f1991r.g() - i10;
        j0 j0Var = this.f1990q;
        j0Var.f2132e = this.f1994u ? -1 : 1;
        j0Var.d = i9;
        j0Var.f2133f = 1;
        j0Var.f2131b = i10;
        j0Var.f2134g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.e1
    public final void i(int i9, z zVar) {
        boolean z10;
        int i10;
        SavedState savedState = this.f1998z;
        if (savedState == null || (i10 = savedState.f1999a) < 0) {
            c1();
            z10 = this.f1994u;
            i10 = this.x;
            if (i10 == -1) {
                i10 = z10 ? i9 - 1 : 0;
            }
        } else {
            z10 = savedState.c;
        }
        int i11 = z10 ? -1 : 1;
        for (int i12 = 0; i12 < this.C && i10 >= 0 && i10 < i9; i12++) {
            zVar.a(i10, 0);
            i10 += i11;
        }
    }

    public final void i1(int i9, int i10) {
        this.f1990q.c = i10 - this.f1991r.k();
        j0 j0Var = this.f1990q;
        j0Var.d = i9;
        j0Var.f2132e = this.f1994u ? 1 : -1;
        j0Var.f2133f = -1;
        j0Var.f2131b = i10;
        j0Var.f2134g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.e1
    public final int j(t1 t1Var) {
        return G0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public int k(t1 t1Var) {
        return H0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public int l(t1 t1Var) {
        return I0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final int m(t1 t1Var) {
        return G0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public int n(t1 t1Var) {
        return H0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public int o(t1 t1Var) {
        return I0(t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final View q(int i9) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iJ = i9 - e1.J(u(0));
        if (iJ >= 0 && iJ < iV) {
            View viewU = u(iJ);
            if (e1.J(viewU) == i9) {
                return viewU;
            }
        }
        return super.q(i9);
    }

    @Override // androidx.recyclerview.widget.e1
    public int q0(int i9, m1 m1Var, t1 t1Var) {
        if (this.f1989p == 1) {
            return 0;
        }
        return d1(i9, m1Var, t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public f1 r() {
        return new f1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.e1
    public final void r0(int i9) {
        this.x = i9;
        this.f1997y = Integer.MIN_VALUE;
        SavedState savedState = this.f1998z;
        if (savedState != null) {
            savedState.f1999a = -1;
        }
        p0();
    }

    @Override // androidx.recyclerview.widget.e1
    public int s0(int i9, m1 m1Var, t1 t1Var) {
        if (this.f1989p == 0) {
            return 0;
        }
        return d1(i9, m1Var, t1Var);
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean z0() {
        if (this.f2090m == 1073741824 || this.f2089l == 1073741824) {
            return false;
        }
        int iV = v();
        for (int i9 = 0; i9 < iV; i9++) {
            ViewGroup.LayoutParams layoutParams = u(i9).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f1989p = 1;
        this.f1993t = false;
        this.f1994u = false;
        this.f1995v = false;
        this.f1996w = true;
        this.x = -1;
        this.f1997y = Integer.MIN_VALUE;
        this.f1998z = null;
        this.A = new h0();
        this.B = new i0();
        this.C = 2;
        this.D = new int[2];
        d1 d1VarK = e1.K(context, attributeSet, i9, i10);
        e1(d1VarK.f2059a);
        boolean z10 = d1VarK.c;
        c(null);
        if (z10 != this.f1993t) {
            this.f1993t = z10;
            p0();
        }
        f1(d1VarK.d);
    }
}
