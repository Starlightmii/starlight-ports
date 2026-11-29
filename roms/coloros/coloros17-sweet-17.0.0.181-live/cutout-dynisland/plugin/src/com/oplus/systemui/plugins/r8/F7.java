package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class F7 extends E7 {
    public ArrayList d0;
    public C0222h2 e0;
    public J8 f0;
    public C0617v7 g0;
    public boolean h0;
    public C0680xe i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public U5[] n0;
    public U5[] o0;
    public int p0;
    public boolean q0;
    public boolean r0;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z4;
        J8 j8 = this.f0;
        F7 f7 = j8.a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourF = f7.f(0);
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourF2 = f7.f(1);
        int iK = f7.k();
        int iL = f7.l();
        ArrayList arrayList = j8.e;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.b;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = f7.e;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = f7.d;
        if (z && (constraintWidget$DimensionBehaviourF == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.c) || constraintWidget$DimensionBehaviourF2 == constraintWidget$DimensionBehaviour)) {
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z4 = z;
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) obj;
                if (fVar.f == i && !fVar.k()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && constraintWidget$DimensionBehaviourF == constraintWidget$DimensionBehaviour) {
                    f7.t(constraintWidget$DimensionBehaviour2);
                    f7.v(j8.d(f7, 0));
                    dVar.e.d(f7.j());
                }
            } else if (z4 && constraintWidget$DimensionBehaviourF2 == constraintWidget$DimensionBehaviour) {
                f7.u(constraintWidget$DimensionBehaviour2);
                f7.s(j8.d(f7, 1));
                eVar.e.d(f7.g());
            }
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.e;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = f7.I;
        if (i == 0) {
            i2 = 0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr[0];
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour3) {
                int iJ = f7.j() + iK;
                dVar.i.d(iJ);
                dVar.e.d(iJ - iK);
                i3 = 1;
                z2 = true;
            } else {
                z2 = true;
                i3 = i2;
            }
        } else {
            z2 = true;
            i2 = 0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr[1];
            if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) {
                int iG = f7.g() + iL;
                eVar.i.d(iG);
                eVar.e.d(iG - iL);
                i3 = 1;
            } else {
                i3 = i2;
            }
        }
        j8.g();
        int size2 = arrayList.size();
        int i5 = i2;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = (androidx.constraintlayout.solver.widgets.analyzer.f) obj2;
            if (fVar2.f == i && (fVar2.b != f7 || fVar2.g)) {
                fVar2.e();
            }
        }
        int size3 = arrayList.size();
        int i6 = i2;
        while (i6 < size3) {
            Object obj3 = arrayList.get(i6);
            i6++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar3 = (androidx.constraintlayout.solver.widgets.analyzer.f) obj3;
            if (fVar3.f == i && (i3 != 0 || fVar3.b != f7)) {
                if (!fVar3.h.j || !fVar3.i.j || (!(fVar3 instanceof V5) && !fVar3.e.j)) {
                    z3 = i2;
                    f7.t(constraintWidget$DimensionBehaviourF);
                    f7.u(constraintWidget$DimensionBehaviourF2);
                    return z3;
                }
            }
        }
        z3 = z2;
        f7.t(constraintWidget$DimensionBehaviourF);
        f7.u(constraintWidget$DimensionBehaviourF2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01f9 A[PHI: r0 r15
      0x01f9: PHI (r0v16 boolean) = (r0v15 boolean), (r0v18 boolean), (r0v18 boolean), (r0v18 boolean) binds: [B:92:0x01c7, B:101:0x01e5, B:102:0x01e7, B:104:0x01ed] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r15v5 boolean) = (r15v4 boolean), (r15v7 boolean), (r15v7 boolean), (r15v7 boolean) binds: [B:92:0x01c7, B:101:0x01e5, B:102:0x01e7, B:104:0x01ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e A[LOOP:3: B:62:0x010c->B:63:0x010e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0123 A[LOOP:5: B:65:0x0121->B:66:0x0123, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0193  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e1  */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void B() {
        boolean z;
        boolean z2;
        boolean[] zArr;
        int i;
        boolean z3;
        int iMax;
        int iJ;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z4;
        boolean z5;
        int iMax2;
        boolean z6;
        boolean z7;
        boolean z8;
        ?? r2;
        boolean z9;
        boolean z10;
        int size;
        int i2;
        boolean z11;
        boolean z12 = false;
        this.O = 0;
        this.P = 0;
        int iMax3 = Math.max(0, j());
        int iMax4 = Math.max(0, g());
        this.q0 = false;
        this.r0 = false;
        int i3 = this.p0;
        boolean z13 = true;
        boolean z14 = ((i3 & 64) == 64) || (i3 & 128) == 128;
        C0680xe c0680xe = this.i0;
        c0680xe.getClass();
        c0680xe.f = false;
        if (this.p0 != 0 && z14) {
            c0680xe.f = true;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.I;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ArrayList arrayList = this.d0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.c;
        boolean z15 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4;
        this.l0 = 0;
        this.m0 = 0;
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            E7 e7 = (E7) this.d0.get(i4);
            if (e7 instanceof F7) {
                ((F7) e7).B();
            }
        }
        int i5 = 0;
        boolean z16 = false;
        boolean z17 = true;
        boolean z18 = z15;
        while (z17) {
            boolean z19 = z13;
            int i6 = i5 + 1;
            try {
                c0680xe.r();
                this.l0 = z12 ? 1 : 0;
                this.m0 = z12 ? 1 : 0;
                d(c0680xe);
                int i7 = z12 ? 1 : 0;
                while (i7 < size2) {
                    z = z12;
                    try {
                        ((E7) this.d0.get(i7)).d(c0680xe);
                        i7++;
                        z12 = z ? 1 : 0;
                    } catch (Exception e) {
                        e = e;
                        z11 = z17;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                        z2 = z11;
                        zArr = AbstractC0423o8.K0;
                        if (z2) {
                            zArr[2] = z;
                            x(c0680xe);
                            size = this.d0.size();
                            for (i2 = z ? 1 : 0; i2 < size; i2++) {
                                ((E7) this.d0.get(i2)).x(c0680xe);
                            }
                        } else {
                            x(c0680xe);
                            for (i = z ? 1 : 0; i < size2; i++) {
                                ((E7) this.d0.get(i)).x(c0680xe);
                            }
                        }
                        if (z18 == 0) {
                            z3 = z ? 1 : 0;
                        } else {
                            z3 = z ? 1 : 0;
                        }
                        z3 = z10;
                        z3 = z10;
                        iMax = Math.max(this.R, j());
                        iJ = j();
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.b;
                        z5 = z3;
                        z4 = z16;
                        if (iMax > iJ) {
                            v(iMax);
                            constraintWidget$DimensionBehaviourArr[z ? 1 : 0] = constraintWidget$DimensionBehaviour;
                            boolean z20 = z19 ? 1 : 0;
                            z4 = z20 ? 1 : 0;
                            z5 = z20;
                        }
                        iMax2 = Math.max(this.S, g());
                        z7 = z5;
                        z6 = z4;
                        if (iMax2 > g()) {
                            s(iMax2);
                            constraintWidget$DimensionBehaviourArr[z19 ? 1 : 0] = constraintWidget$DimensionBehaviour;
                            z9 = z19 ? 1 : 0;
                            z6 = z9 ? 1 : 0;
                        }
                        if (z6) {
                            z7 = z9;
                            z8 = z7;
                        } else {
                            if (constraintWidget$DimensionBehaviourArr[z ? 1 : 0] == constraintWidget$DimensionBehaviour4) {
                                z7 = z9;
                                r2 = z19 ? 1 : 0;
                                z7 = z7;
                                z6 = z6;
                            } else {
                                z7 = z9;
                                r2 = z19 ? 1 : 0;
                                z7 = z7;
                                z6 = z6;
                            }
                            if (constraintWidget$DimensionBehaviourArr[r2] == constraintWidget$DimensionBehaviour4) {
                                z7 = z9;
                                z8 = z7;
                            } else {
                                z7 = z9;
                                z8 = z7;
                            }
                        }
                        i5 = i6;
                        z12 = z ? 1 : 0;
                        constraintWidget$DimensionBehaviourArr = constraintWidget$DimensionBehaviourArr;
                        z18 = z18;
                        z13 = true;
                        z17 = z8;
                        z16 = z6;
                    }
                }
                z = z12;
                z(c0680xe);
                try {
                    Fi fi = c0680xe.b;
                    if (c0680xe.f) {
                        int i8 = z ? 1 : 0;
                        while (true) {
                            if (i8 >= c0680xe.i) {
                                for (int i9 = z ? 1 : 0; i9 < c0680xe.i; i9++) {
                                    A2 a2 = c0680xe.e[i9];
                                    a2.a.e = a2.b;
                                }
                                break;
                            }
                            if (!c0680xe.e[i8].e) {
                                c0680xe.o(fi);
                                break;
                            }
                            i8++;
                        }
                    } else {
                        c0680xe.o(fi);
                    }
                    z2 = z19 ? 1 : 0;
                } catch (Exception e2) {
                    e = e2;
                    z11 = z19 ? 1 : 0;
                    e.printStackTrace();
                    System.out.println("EXCEPTION : " + e);
                    z2 = z11;
                }
            } catch (Exception e3) {
                e = e3;
                z = z12 ? 1 : 0;
                z11 = z17;
            }
            zArr = AbstractC0423o8.K0;
            if (z2) {
                zArr[2] = z;
                x(c0680xe);
                size = this.d0.size();
                while (i2 < size) {
                    ((E7) this.d0.get(i2)).x(c0680xe);
                }
            } else {
                x(c0680xe);
                while (i < size2) {
                    ((E7) this.d0.get(i)).x(c0680xe);
                }
            }
            if (z18 == 0 && i6 < 8 && zArr[2]) {
                int i10 = z ? 1 : 0;
                int iMax5 = i10;
                int iMax6 = iMax5;
                while (i10 < size2) {
                    E7 e8 = (E7) this.d0.get(i10);
                    iMax5 = Math.max(iMax5, e8.j() + e8.O);
                    iMax6 = Math.max(iMax6, e8.g() + e8.P);
                    i10++;
                }
                int iMax7 = Math.max(this.R, iMax5);
                int iMax8 = Math.max(this.S, iMax6);
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || j() >= iMax7) {
                    z3 = z ? 1 : 0;
                    z16 = z16;
                } else {
                    v(iMax7);
                    constraintWidget$DimensionBehaviourArr[z ? 1 : 0] = constraintWidget$DimensionBehaviour4;
                    z10 = z19 ? 1 : 0;
                    z16 = z10 ? 1 : 0;
                }
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 && g() < iMax8) {
                    z3 = z10;
                    s(iMax8);
                    constraintWidget$DimensionBehaviourArr[z19 ? 1 : 0] = constraintWidget$DimensionBehaviour4;
                    z3 = z19 ? 1 : 0;
                    z16 = z3 ? 1 : 0;
                }
            } else {
                z3 = z ? 1 : 0;
            }
            z3 = z10;
            z3 = z10;
            iMax = Math.max(this.R, j());
            iJ = j();
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.b;
            z5 = z3;
            z4 = z16;
            if (iMax > iJ) {
                v(iMax);
                constraintWidget$DimensionBehaviourArr[z ? 1 : 0] = constraintWidget$DimensionBehaviour;
                boolean z21 = z19 ? 1 : 0;
                z4 = z21 ? 1 : 0;
                z5 = z21;
            }
            iMax2 = Math.max(this.S, g());
            z7 = z5;
            z6 = z4;
            if (iMax2 > g()) {
                s(iMax2);
                constraintWidget$DimensionBehaviourArr[z19 ? 1 : 0] = constraintWidget$DimensionBehaviour;
                z9 = z19 ? 1 : 0;
                z6 = z9 ? 1 : 0;
            }
            if (z6) {
                z7 = z9;
                z8 = z7;
            } else {
                if (constraintWidget$DimensionBehaviourArr[z ? 1 : 0] == constraintWidget$DimensionBehaviour4 || iMax3 <= 0 || j() <= iMax3) {
                    z7 = z9;
                    r2 = z19 ? 1 : 0;
                    z7 = z7;
                    z6 = z6;
                } else {
                    boolean z22 = z19 ? 1 : 0;
                    this.q0 = z22;
                    constraintWidget$DimensionBehaviourArr[z ? 1 : 0] = constraintWidget$DimensionBehaviour;
                    v(iMax3);
                    boolean z23 = z22 ? 1 : 0;
                    z6 = z23 ? 1 : 0;
                    z7 = z23;
                    r2 = z22;
                }
                if (constraintWidget$DimensionBehaviourArr[r2] == constraintWidget$DimensionBehaviour4 || iMax4 <= 0 || g() <= iMax4) {
                    z7 = z9;
                    z8 = z7;
                } else {
                    this.r0 = r2;
                    constraintWidget$DimensionBehaviourArr[r2] = constraintWidget$DimensionBehaviour;
                    s(iMax4);
                    z8 = true;
                    z6 = true;
                }
            }
            i5 = i6;
            z12 = z ? 1 : 0;
            constraintWidget$DimensionBehaviourArr = constraintWidget$DimensionBehaviourArr;
            z18 = z18;
            z13 = true;
            z17 = z8;
            z16 = z6;
        }
        boolean z24 = z12 ? 1 : 0;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = constraintWidget$DimensionBehaviourArr;
        this.d0 = arrayList;
        if (z16) {
            constraintWidget$DimensionBehaviourArr2[z24 ? 1 : 0] = constraintWidget$DimensionBehaviour3;
            constraintWidget$DimensionBehaviourArr2[1] = constraintWidget$DimensionBehaviour2;
        }
        r(c0680xe.k);
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final void q() {
        this.i0.r();
        this.j0 = 0;
        this.k0 = 0;
        this.d0.clear();
        super.q();
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final void r(R7 r7) {
        super.r(r7);
        int size = this.d0.size();
        for (int i = 0; i < size; i++) {
            ((E7) this.d0.get(i)).r(r7);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.E7
    public final void w(boolean z, boolean z2) {
        super.w(z, z2);
        int size = this.d0.size();
        for (int i = 0; i < size; i++) {
            ((E7) this.d0.get(i)).w(z, z2);
        }
    }

    public final void y(E7 e7, int i) {
        if (i == 0) {
            int i2 = this.l0 + 1;
            U5[] u5Arr = this.o0;
            if (i2 >= u5Arr.length) {
                this.o0 = (U5[]) Arrays.copyOf(u5Arr, u5Arr.length * 2);
            }
            U5[] u5Arr2 = this.o0;
            int i3 = this.l0;
            u5Arr2[i3] = new U5(e7, 0, this.h0);
            this.l0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.m0 + 1;
            U5[] u5Arr3 = this.n0;
            if (i4 >= u5Arr3.length) {
                this.n0 = (U5[]) Arrays.copyOf(u5Arr3, u5Arr3.length * 2);
            }
            U5[] u5Arr4 = this.n0;
            int i5 = this.m0;
            u5Arr4[i5] = new U5(e7, 1, this.h0);
            this.m0 = i5 + 1;
        }
    }

    public final void z(C0680xe c0680xe) {
        int i;
        int i2;
        a(c0680xe);
        int size = this.d0.size();
        int i3 = 0;
        boolean z = false;
        while (true) {
            i = 1;
            if (i3 >= size) {
                break;
            }
            E7 e7 = (E7) this.d0.get(i3);
            boolean[] zArr = e7.H;
            zArr[0] = false;
            zArr[1] = false;
            if (e7 instanceof P2) {
                z = true;
            }
            i3++;
        }
        if (z) {
            for (int i4 = 0; i4 < size; i4++) {
                E7 e8 = (E7) this.d0.get(i4);
                if (e8 instanceof P2) {
                    P2 p2 = (P2) e8;
                    for (int i5 = 0; i5 < p2.e0; i5++) {
                        E7 e9 = p2.d0[i5];
                        int i6 = p2.f0;
                        if (i6 == 0 || i6 == 1) {
                            e9.H[0] = true;
                        } else if (i6 == 2 || i6 == 3) {
                            e9.H[1] = true;
                        }
                    }
                }
            }
        }
        for (int i7 = 0; i7 < size; i7++) {
            E7 e10 = (E7) this.d0.get(i7);
            e10.getClass();
            if (e10 instanceof Vb) {
                e10.a(c0680xe);
            }
        }
        int i8 = 0;
        while (i8 < size) {
            E7 e11 = (E7) this.d0.get(i8);
            boolean z2 = e11 instanceof F7;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.c;
            if (z2) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = e11.I;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[i];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.b;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                    e11.t(constraintWidget$DimensionBehaviour4);
                }
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    e11.u(constraintWidget$DimensionBehaviour4);
                }
                e11.a(c0680xe);
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                    e11.t(constraintWidget$DimensionBehaviour2);
                }
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    e11.u(constraintWidget$DimensionBehaviour3);
                }
                i2 = i;
            } else {
                e11.h = -1;
                e11.i = -1;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.I;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr2[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.e;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = e11.I;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour || constraintWidget$DimensionBehaviourArr3[0] != constraintWidget$DimensionBehaviour6) {
                    i2 = i;
                } else {
                    C0478q7 c0478q7 = e11.x;
                    int i9 = c0478q7.e;
                    int iJ = j();
                    C0478q7 c0478q8 = e11.z;
                    i2 = i;
                    int i10 = iJ - c0478q8.e;
                    c0478q7.g = c0680xe.j(c0478q7);
                    c0478q8.g = c0680xe.j(c0478q8);
                    c0680xe.d(c0478q7.g, i9);
                    c0680xe.d(c0478q8.g, i10);
                    e11.h = 2;
                    e11.O = i9;
                    int i11 = i10 - i9;
                    e11.K = i11;
                    int i12 = e11.R;
                    if (i11 < i12) {
                        e11.K = i12;
                    }
                }
                if (constraintWidget$DimensionBehaviourArr2[i2] != constraintWidget$DimensionBehaviour && constraintWidget$DimensionBehaviourArr3[i2] == constraintWidget$DimensionBehaviour6) {
                    C0478q7 c0478q9 = e11.y;
                    int i13 = c0478q9.e;
                    int iG = g();
                    C0478q7 c0478q10 = e11.A;
                    int i14 = iG - c0478q10.e;
                    c0478q9.g = c0680xe.j(c0478q9);
                    c0478q10.g = c0680xe.j(c0478q10);
                    c0680xe.d(c0478q9.g, i13);
                    c0680xe.d(c0478q10.g, i14);
                    if (e11.Q > 0 || e11.W == 8) {
                        C0478q7 c0478q11 = e11.B;
                        C0131dm c0131dmJ = c0680xe.j(c0478q11);
                        c0478q11.g = c0131dmJ;
                        c0680xe.d(c0131dmJ, e11.Q + i13);
                    }
                    e11.i = 2;
                    e11.P = i13;
                    int i15 = i14 - i13;
                    e11.L = i15;
                    int i16 = e11.S;
                    if (i15 < i16) {
                        e11.L = i16;
                    }
                }
                if (!(e11 instanceof Vb)) {
                    e11.a(c0680xe);
                }
            }
            i8++;
            i = i2;
        }
        int i17 = i;
        if (this.l0 > 0) {
            fr.d(this, c0680xe, 0);
        }
        if (this.m0 > 0) {
            fr.d(this, c0680xe, i17);
        }
    }
}
