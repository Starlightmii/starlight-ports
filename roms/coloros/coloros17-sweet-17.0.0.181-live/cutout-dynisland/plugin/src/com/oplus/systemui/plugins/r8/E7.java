package com.oplus.systemui.plugins.r8;

import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class E7 {
    public final C0478q7 A;
    public final C0478q7 B;
    public final C0478q7 C;
    public final C0478q7 D;
    public final C0478q7 E;
    public final C0478q7[] F;
    public final ArrayList G;
    public final boolean[] H;
    public final ConstraintWidget$DimensionBehaviour[] I;
    public E7 J;
    public int K;
    public int L;
    public float M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public float T;
    public float U;
    public View V;
    public int W;
    public String X;
    public int Y;
    public int Z;
    public final float[] a0;
    public V5 b;
    public final E7[] b0;
    public V5 c;
    public final E7[] c0;
    public final C0478q7 x;
    public final C0478q7 y;
    public final C0478q7 z;
    public boolean a = false;
    public final androidx.constraintlayout.solver.widgets.analyzer.d d = new androidx.constraintlayout.solver.widgets.analyzer.d(this);
    public final androidx.constraintlayout.solver.widgets.analyzer.e e = new androidx.constraintlayout.solver.widgets.analyzer.e(this);
    public final boolean[] f = {true, true};
    public final int[] g = {0, 0, 0, 0};
    public int h = -1;
    public int i = -1;
    public int j = 0;
    public int k = 0;
    public final int[] l = new int[2];
    public int m = 0;
    public int n = 0;
    public float o = 1.0f;
    public int p = 0;
    public int q = 0;
    public float r = 1.0f;
    public int s = -1;
    public float t = 1.0f;
    public final int[] u = {IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE};
    public float v = 0.0f;
    public boolean w = false;

    public E7() {
        C0478q7 c0478q7 = new C0478q7(this, ConstraintAnchor$Type.b);
        this.x = c0478q7;
        C0478q7 c0478q8 = new C0478q7(this, ConstraintAnchor$Type.c);
        this.y = c0478q8;
        C0478q7 c0478q9 = new C0478q7(this, ConstraintAnchor$Type.d);
        this.z = c0478q9;
        C0478q7 c0478q10 = new C0478q7(this, ConstraintAnchor$Type.e);
        this.A = c0478q10;
        C0478q7 c0478q11 = new C0478q7(this, ConstraintAnchor$Type.f);
        this.B = c0478q11;
        C0478q7 c0478q12 = new C0478q7(this, ConstraintAnchor$Type.h);
        this.C = c0478q12;
        C0478q7 c0478q13 = new C0478q7(this, ConstraintAnchor$Type.i);
        this.D = c0478q13;
        C0478q7 c0478q14 = new C0478q7(this, ConstraintAnchor$Type.g);
        this.E = c0478q14;
        this.F = new C0478q7[]{c0478q7, c0478q9, c0478q8, c0478q10, c0478q11, c0478q14};
        ArrayList arrayList = new ArrayList();
        this.G = arrayList;
        this.H = new boolean[2];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.b;
        this.I = new ConstraintWidget$DimensionBehaviour[]{constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour};
        this.J = null;
        this.K = 0;
        this.L = 0;
        this.M = 0.0f;
        this.N = -1;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.T = 0.5f;
        this.U = 0.5f;
        this.W = 0;
        this.X = null;
        this.Y = 0;
        this.Z = 0;
        this.a0 = new float[]{-1.0f, -1.0f};
        this.b0 = new E7[]{null, null};
        this.c0 = new E7[]{null, null};
        arrayList.add(c0478q7);
        arrayList.add(c0478q8);
        arrayList.add(c0478q9);
        arrayList.add(c0478q10);
        arrayList.add(c0478q12);
        arrayList.add(c0478q13);
        arrayList.add(c0478q14);
        arrayList.add(c0478q11);
    }

    /* JADX WARN: Failed to calculate best type for var: r2v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v11 ??, new type: androidx.constraintlayout.solver.widgets.analyzer.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v12 ??, new type: androidx.constraintlayout.solver.widgets.analyzer.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v46 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v46 ??, new type: androidx.constraintlayout.solver.widgets.analyzer.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v55 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v55 ??, new type: androidx.constraintlayout.solver.widgets.analyzer.e
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v2 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public void a(com.oplus.systemui.plugins.r8.C0680xe r59) {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.E7.a(com.oplus.systemui.plugins.r8.xe):void");
    }

    public boolean b() {
        return this.W != 8;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x028f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0295  */
    /* JADX WARN: Code duplicated, block: B:175:0x029b  */
    /* JADX WARN: Code duplicated, block: B:177:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:192:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:195:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:203:0x0312  */
    /* JADX WARN: Code duplicated, block: B:205:0x0318  */
    /* JADX WARN: Code duplicated, block: B:216:0x032d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0337  */
    /* JADX WARN: Code duplicated, block: B:223:0x033b  */
    /* JADX WARN: Code duplicated, block: B:224:0x033d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0345  */
    /* JADX WARN: Code duplicated, block: B:233:0x0353  */
    /* JADX WARN: Code duplicated, block: B:234:0x0355  */
    /* JADX WARN: Code duplicated, block: B:237:0x0367 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x0369  */
    /* JADX WARN: Code duplicated, block: B:239:0x036e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0371  */
    /* JADX WARN: Code duplicated, block: B:250:0x0389  */
    /* JADX WARN: Code duplicated, block: B:262:0x03a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x03de  */
    /* JADX WARN: Code duplicated, block: B:288:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0179 A[ADDED_TO_REGION] */
    public final void c(C0680xe c0680xe, boolean z, boolean z2, boolean z3, boolean z4, C0131dm c0131dm, C0131dm c0131dm2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, boolean z5, C0478q7 c0478q7, C0478q7 c0478q8, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, int i5, int i6, int i7, int i8, float f2, boolean z10) {
        int iMin;
        int i9;
        int i10;
        C0131dm c0131dmJ;
        C0131dm c0131dmJ2;
        C0478q7 c0478q9;
        C0131dm c0131dm3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        int i12;
        boolean z15;
        boolean z16;
        int i13;
        E7 e7;
        C0131dm c0131dm4;
        C0131dm c0131dm5;
        C0131dm c0131dm6;
        int i14;
        E7 e8;
        int i15;
        int iMax;
        int iB;
        int i16;
        int iMin2;
        int i17;
        int i18;
        int i19;
        int i20;
        C0680xe c0680xe2 = c0680xe;
        int i21 = i7;
        int i22 = i8;
        C0131dm c0131dmJ3 = c0680xe2.j(c0478q7);
        C0131dm c0131dmJ4 = c0680xe2.j(c0478q8);
        C0131dm c0131dmJ5 = c0680xe2.j(c0478q7.d);
        C0131dm c0131dmJ6 = c0680xe2.j(c0478q8.d);
        boolean zD = c0478q7.d();
        boolean zD2 = c0478q8.d();
        boolean zD3 = this.E.d();
        int i23 = zD2 ? (zD ? 1 : 0) + 1 : zD ? 1 : 0;
        if (zD3) {
            i23++;
        }
        int i24 = i23;
        int i25 = z6 ? 3 : i5;
        int iOrdinal = constraintWidget$DimensionBehaviour.ordinal();
        boolean z17 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i25 == 4) ? false : true;
        if (this.W == 8) {
            iMin = 0;
            z17 = false;
        } else {
            iMin = i2;
        }
        if (z10) {
            if (!zD && !zD2 && !zD3) {
                c0680xe2.d(c0131dmJ3, i);
            } else if (zD && !zD2) {
                i9 = 8;
                c0680xe2.e(c0131dmJ3, c0131dmJ5, c0478q7.b(), 8);
            }
            i9 = 8;
        } else {
            i9 = 8;
        }
        if (z17) {
            if (i24 == 2 || z6 || !(i25 == 1 || i25 == 0)) {
                if (i21 == -2) {
                    i21 = iMin;
                }
                if (i22 == -2) {
                    i22 = iMin;
                }
                if (iMin > 0 && i25 != 1) {
                    iMin = 0;
                }
                if (i21 > 0) {
                    c0680xe2.f(c0131dmJ4, c0131dmJ3, i21, 8);
                    iMin = Math.max(iMin, i21);
                }
                if (i22 > 0) {
                    if (!z2 || i25 != 1) {
                        c0680xe2.g(c0131dmJ4, c0131dmJ3, i22, 8);
                    }
                    iMin = Math.min(iMin, i22);
                }
                if (i25 == 1) {
                    if (z2) {
                        c0680xe2.e(c0131dmJ4, c0131dmJ3, iMin, 8);
                    } else if (z7) {
                        c0680xe2.e(c0131dmJ4, c0131dmJ3, iMin, 5);
                        c0680xe2.g(c0131dmJ4, c0131dmJ3, iMin, 8);
                    } else {
                        c0680xe2.e(c0131dmJ4, c0131dmJ3, iMin, 5);
                        c0680xe2.g(c0131dmJ4, c0131dmJ3, iMin, 8);
                    }
                } else if (i25 == 2) {
                    ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.c;
                    ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.e;
                    ConstraintAnchor$Type constraintAnchor$Type3 = c0478q7.c;
                    if (constraintAnchor$Type3 == constraintAnchor$Type || constraintAnchor$Type3 == constraintAnchor$Type2) {
                        c0131dmJ = c0680xe2.j(this.J.e(constraintAnchor$Type));
                        c0131dmJ2 = c0680xe2.j(this.J.e(constraintAnchor$Type2));
                    } else {
                        c0131dmJ = c0680xe2.j(this.J.e(ConstraintAnchor$Type.b));
                        c0131dmJ2 = c0680xe2.j(this.J.e(ConstraintAnchor$Type.d));
                    }
                    A2 a2K = c0680xe2.k();
                    a2K.d.b(c0131dmJ4, -1.0f);
                    a2K.d.b(c0131dmJ3, 1.0f);
                    a2K.d.b(c0131dmJ2, f2);
                    a2K.d.b(c0131dmJ, -f2);
                    c0680xe2.c(a2K);
                    i10 = i21;
                } else {
                    i10 = i21;
                    z4 = true;
                }
                if (z10 || z7) {
                    boolean z18 = z4;
                    if (i24 >= 2 && z2 && z18) {
                        c0680xe2.f(c0131dmJ3, c0131dm, 0, 8);
                        C0478q7 c0478q10 = this.B;
                        boolean z19 = z || c0478q10.d == null;
                        if (!z && (c0478q9 = c0478q10.d) != null) {
                            E7 e9 = c0478q9.b;
                            if (e9.M != 0.0f) {
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = e9.I;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.d;
                                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 && constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour3) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                            } else {
                                z19 = false;
                            }
                        }
                        if (z19) {
                            c0680xe2.f(c0131dm2, c0131dmJ4, 0, 8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((zD || zD2 || zD3) && (!zD || zD2)) {
                    if (zD || !zD2) {
                        c0131dm3 = c0131dmJ6;
                        if (zD && zD2) {
                            E7 e10 = c0478q7.d.b;
                            E7 e11 = c0478q8.d.b;
                            z11 = z4;
                            E7 e12 = this.J;
                            int i26 = 6;
                            if (z17) {
                                if (i25 == 0) {
                                    if (i22 == 0 && i10 == 0) {
                                        z13 = false;
                                        z14 = true;
                                        i11 = 8;
                                        i12 = 8;
                                    } else {
                                        z13 = true;
                                        z14 = false;
                                        i11 = 5;
                                        i12 = 5;
                                    }
                                    if ((e10 instanceof P2) || (e11 instanceof P2)) {
                                        i26 = 6;
                                        z12 = false;
                                        i12 = 4;
                                    } else {
                                        i26 = 6;
                                        z12 = false;
                                    }
                                } else {
                                    if (i25 == 1) {
                                        i26 = 6;
                                        z12 = true;
                                        z13 = true;
                                        z14 = false;
                                        i11 = 8;
                                    } else if (i25 == 3) {
                                        if (this.s == -1) {
                                            if (z8) {
                                                z12 = true;
                                                i26 = z2 ? 5 : 4;
                                            } else {
                                                z12 = true;
                                                i26 = 8;
                                            }
                                            z13 = true;
                                            z14 = true;
                                            i11 = 8;
                                        } else if (z6) {
                                            if (i6 == 2 || i6 == 1) {
                                                i19 = 5;
                                                i20 = 4;
                                            } else {
                                                i19 = 8;
                                                i20 = 5;
                                            }
                                            i11 = i19;
                                            i12 = i20;
                                            i26 = 6;
                                            z12 = true;
                                            z13 = true;
                                            z14 = true;
                                        } else if (i22 > 0) {
                                            i26 = 6;
                                            z12 = true;
                                            z13 = true;
                                            z14 = true;
                                            i11 = 5;
                                        } else if (i22 != 0 || i10 != 0) {
                                            i26 = 6;
                                            z12 = true;
                                            z13 = true;
                                            z14 = true;
                                            i11 = 5;
                                        } else if (z8) {
                                            i11 = (e10 == e12 || e11 == e12) ? 5 : 4;
                                            i26 = 6;
                                            z12 = true;
                                            z13 = true;
                                            z14 = true;
                                        } else {
                                            i26 = 6;
                                            z12 = true;
                                            z13 = true;
                                            z14 = true;
                                            i11 = 5;
                                            i12 = 8;
                                        }
                                        i12 = 5;
                                    } else {
                                        z12 = false;
                                        z13 = false;
                                    }
                                    i12 = 4;
                                }
                                if (z12 || c0131dmJ5 != c0131dm3 || e10 == e12) {
                                    z15 = z12;
                                    z16 = true;
                                } else {
                                    z15 = false;
                                    z16 = false;
                                }
                                if (z13) {
                                    if (this.W == 8) {
                                        i26 = 4;
                                    }
                                    int i27 = i25;
                                    c0131dm6 = c0131dmJ5;
                                    int i28 = i26;
                                    c0131dm4 = c0131dmJ3;
                                    c0131dm5 = c0131dmJ4;
                                    e7 = e11;
                                    i13 = i27;
                                    c0680xe2 = c0680xe;
                                    i14 = 8;
                                    c0680xe2.b(c0131dm4, c0131dm6, c0478q7.b(), f, c0131dm3, c0131dm5, c0478q8.b(), i28);
                                } else {
                                    c0680xe2 = c0680xe;
                                    i13 = i25;
                                    e7 = e11;
                                    c0131dm4 = c0131dmJ3;
                                    c0131dm5 = c0131dmJ4;
                                    c0131dm6 = c0131dmJ5;
                                    i14 = 8;
                                }
                                if (this.W == i14) {
                                    return;
                                }
                                if (z15) {
                                    if (z2 || c0131dm6 == c0131dm3 || z17) {
                                        e8 = e7;
                                    } else {
                                        if (e10 instanceof P2) {
                                            e8 = e7;
                                        } else {
                                            e8 = e7;
                                            if (e8 instanceof P2) {
                                            }
                                            c0680xe2.f(c0131dm4, c0131dm6, c0478q7.b(), i18);
                                            c0680xe2.g(c0131dm5, c0131dm3, -c0478q8.b(), i18);
                                            i11 = i18;
                                        }
                                        i18 = 6;
                                        c0680xe2.f(c0131dm4, c0131dm6, c0478q7.b(), i18);
                                        c0680xe2.g(c0131dm5, c0131dm3, -c0478q8.b(), i18);
                                        i11 = i18;
                                    }
                                    i18 = i11;
                                    c0680xe2.f(c0131dm4, c0131dm6, c0478q7.b(), i18);
                                    c0680xe2.g(c0131dm5, c0131dm3, -c0478q8.b(), i18);
                                    i11 = i18;
                                } else {
                                    e8 = e7;
                                }
                                if (z2 || !z9 || (e10 instanceof P2) || (e8 instanceof P2)) {
                                    i15 = i11;
                                    iMax = i12;
                                } else {
                                    i15 = 6;
                                    iMax = 6;
                                    z16 = true;
                                }
                                if (z16) {
                                    if (z14 && (!z8 || z3)) {
                                        if (e10 != e12 && e8 != e12) {
                                            i26 = iMax;
                                        }
                                        if ((e10 instanceof Vb) || (e8 instanceof Vb)) {
                                            i26 = 5;
                                        }
                                        if ((e10 instanceof P2) || (e8 instanceof P2)) {
                                            i26 = 5;
                                        }
                                        if (z8) {
                                            i17 = 5;
                                        } else {
                                            i17 = i26;
                                        }
                                        iMax = Math.max(i17, iMax);
                                    }
                                    if (z2) {
                                        iMin2 = Math.min(i15, iMax);
                                        if (z6 || z8 || !(e10 == e12 || e8 == e12)) {
                                            i16 = iMin2;
                                        } else {
                                            i16 = 4;
                                        }
                                    } else {
                                        i16 = iMax;
                                    }
                                    c0680xe2.e(c0131dm4, c0131dm6, c0478q7.b(), i16);
                                    c0680xe2.e(c0131dm5, c0131dm3, -c0478q8.b(), i16);
                                }
                                if (z2) {
                                    if (c0131dm == c0131dm6) {
                                        iB = c0478q7.b();
                                    } else {
                                        iB = 0;
                                    }
                                    if (c0131dm6 != c0131dm) {
                                        c0680xe2.f(c0131dm4, c0131dm, iB, 5);
                                    }
                                }
                                if (z2 && z17 && i3 == 0 && i10 == 0) {
                                    if (z17 || i13 != 3) {
                                        c0680xe2.f(c0131dm5, c0131dm4, 0, 5);
                                    } else {
                                        c0680xe2.f(c0131dm5, c0131dm4, 0, 8);
                                    }
                                }
                            } else {
                                z12 = true;
                                z13 = true;
                            }
                            z14 = false;
                            i11 = 5;
                            i12 = 4;
                            if (z12) {
                                z15 = z12;
                                z16 = true;
                            } else {
                                z15 = z12;
                                z16 = true;
                            }
                            if (z13) {
                                if (this.W == 8) {
                                    i26 = 4;
                                }
                                int i29 = i25;
                                c0131dm6 = c0131dmJ5;
                                int i210 = i26;
                                c0131dm4 = c0131dmJ3;
                                c0131dm5 = c0131dmJ4;
                                e7 = e11;
                                i13 = i29;
                                c0680xe2 = c0680xe;
                                i14 = 8;
                                c0680xe2.b(c0131dm4, c0131dm6, c0478q7.b(), f, c0131dm3, c0131dm5, c0478q8.b(), i210);
                            } else {
                                c0680xe2 = c0680xe;
                                i13 = i25;
                                e7 = e11;
                                c0131dm4 = c0131dmJ3;
                                c0131dm5 = c0131dmJ4;
                                c0131dm6 = c0131dmJ5;
                                i14 = 8;
                            }
                            if (this.W == i14) {
                                return;
                            }
                            if (z15) {
                                if (z2) {
                                    e8 = e7;
                                    i18 = i11;
                                } else {
                                    e8 = e7;
                                    i18 = i11;
                                }
                                c0680xe2.f(c0131dm4, c0131dm6, c0478q7.b(), i18);
                                c0680xe2.g(c0131dm5, c0131dm3, -c0478q8.b(), i18);
                                i11 = i18;
                            } else {
                                e8 = e7;
                            }
                            if (z2) {
                                i15 = i11;
                                iMax = i12;
                            } else {
                                i15 = i11;
                                iMax = i12;
                            }
                            if (z16) {
                                if (z14) {
                                    if (e10 != e12) {
                                        i26 = iMax;
                                    }
                                    if (e10 instanceof Vb) {
                                        i26 = 5;
                                    } else {
                                        i26 = 5;
                                    }
                                    if (e10 instanceof P2) {
                                        i26 = 5;
                                    } else {
                                        i26 = 5;
                                    }
                                    if (z8) {
                                        i17 = 5;
                                    } else {
                                        i17 = i26;
                                    }
                                    iMax = Math.max(i17, iMax);
                                }
                                if (z2) {
                                    iMin2 = Math.min(i15, iMax);
                                    if (z6) {
                                        i16 = iMin2;
                                    } else {
                                        i16 = iMin2;
                                    }
                                } else {
                                    i16 = iMax;
                                }
                                c0680xe2.e(c0131dm4, c0131dm6, c0478q7.b(), i16);
                                c0680xe2.e(c0131dm5, c0131dm3, -c0478q8.b(), i16);
                            }
                            if (z2) {
                                if (c0131dm == c0131dm6) {
                                    iB = c0478q7.b();
                                } else {
                                    iB = 0;
                                }
                                if (c0131dm6 != c0131dm) {
                                    c0680xe2.f(c0131dm4, c0131dm, iB, 5);
                                }
                            }
                            if (z2) {
                                if (z17) {
                                    c0680xe2.f(c0131dm5, c0131dm4, 0, 5);
                                } else {
                                    c0680xe2.f(c0131dm5, c0131dm4, 0, 5);
                                }
                            }
                        }
                    } else {
                        c0131dm3 = c0131dmJ6;
                        c0680xe2.e(c0131dmJ4, c0131dm3, -c0478q8.b(), 8);
                        if (z2) {
                            c0680xe2.f(c0131dmJ3, c0131dm, 0, 5);
                        }
                    }
                    c0478q8 = c0478q8;
                    c0131dm5 = c0131dmJ4;
                    z11 = z4;
                } else {
                    c0478q8 = c0478q8;
                    c0131dm5 = c0131dmJ4;
                    z11 = z4;
                    c0131dm3 = c0131dmJ6;
                }
                if (z2 && z11) {
                    int iB2 = c0478q8.d != null ? c0478q8.b() : 0;
                    if (c0131dm3 != c0131dm2) {
                        c0680xe2.f(c0131dm2, c0131dm5, iB2, 5);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMax2 = Math.max(i21, iMin);
            if (i22 > 0) {
                iMax2 = Math.min(i22, iMax2);
            }
            c0680xe2.e(c0131dmJ4, c0131dmJ3, iMax2, 8);
            i10 = i21;
            z17 = false;
            if (z10) {
            }
            boolean z110 = z4;
            if (i24 >= 2) {
            }
        }
        if (z5) {
            c0680xe2.e(c0131dmJ4, c0131dmJ3, 0, 3);
            if (i3 > 0) {
                c0680xe2.f(c0131dmJ4, c0131dmJ3, i3, i9);
            }
            if (i4 < Integer.MAX_VALUE) {
                c0680xe2.g(c0131dmJ4, c0131dmJ3, i4, i9);
            }
        } else {
            c0680xe2.e(c0131dmJ4, c0131dmJ3, iMin, i9);
        }
        z4 = z4;
        i10 = i21;
        if (z10) {
        }
        boolean z111 = z4;
        if (i24 >= 2) {
        }
    }

    public final void d(C0680xe c0680xe) {
        c0680xe.j(this.x);
        c0680xe.j(this.y);
        c0680xe.j(this.z);
        c0680xe.j(this.A);
        if (this.Q > 0) {
            c0680xe.j(this.B);
        }
    }

    public C0478q7 e(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (constraintAnchor$Type.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.x;
            case 2:
                return this.y;
            case 3:
                return this.z;
            case 4:
                return this.A;
            case 5:
                return this.B;
            case 6:
                return this.E;
            case 7:
                return this.C;
            case 8:
                return this.D;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final ConstraintWidget$DimensionBehaviour f(int i) {
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.I;
        if (i == 0) {
            return constraintWidget$DimensionBehaviourArr[0];
        }
        if (i == 1) {
            return constraintWidget$DimensionBehaviourArr[1];
        }
        return null;
    }

    public final int g() {
        if (this.W == 8) {
            return 0;
        }
        return this.L;
    }

    public final E7 h(int i) {
        C0478q7 c0478q7;
        C0478q7 c0478q8;
        if (i != 0) {
            if (i == 1 && (c0478q8 = (c0478q7 = this.A).d) != null && c0478q8.d == c0478q7) {
                return c0478q8.b;
            }
            return null;
        }
        C0478q7 c0478q9 = this.z;
        C0478q7 c0478q10 = c0478q9.d;
        if (c0478q10 == null || c0478q10.d != c0478q9) {
            return null;
        }
        return c0478q10.b;
    }

    public final E7 i(int i) {
        C0478q7 c0478q7;
        C0478q7 c0478q8;
        if (i != 0) {
            if (i == 1 && (c0478q8 = (c0478q7 = this.y).d) != null && c0478q8.d == c0478q7) {
                return c0478q8.b;
            }
            return null;
        }
        C0478q7 c0478q9 = this.x;
        C0478q7 c0478q10 = c0478q9.d;
        if (c0478q10 == null || c0478q10.d != c0478q9) {
            return null;
        }
        return c0478q10.b;
    }

    public final int j() {
        if (this.W == 8) {
            return 0;
        }
        return this.K;
    }

    public final int k() {
        E7 e7 = this.J;
        return (e7 == null || !(e7 instanceof F7)) ? this.O : ((F7) e7).j0 + this.O;
    }

    public final int l() {
        E7 e7 = this.J;
        return (e7 == null || !(e7 instanceof F7)) ? this.P : ((F7) e7).k0 + this.P;
    }

    public final void m(ConstraintAnchor$Type constraintAnchor$Type, E7 e7, ConstraintAnchor$Type constraintAnchor$Type2, int i, int i2) {
        e(constraintAnchor$Type).a(e7.e(constraintAnchor$Type2), i, i2);
    }

    public final boolean n(int i) {
        C0478q7 c0478q7;
        C0478q7 c0478q8;
        int i2 = i * 2;
        C0478q7[] c0478q7Arr = this.F;
        C0478q7 c0478q9 = c0478q7Arr[i2];
        C0478q7 c0478q10 = c0478q9.d;
        return (c0478q10 == null || c0478q10.d == c0478q9 || (c0478q8 = (c0478q7 = c0478q7Arr[i2 + 1]).d) == null || c0478q8.d != c0478q7) ? false : true;
    }

    public final boolean o() {
        C0478q7 c0478q7 = this.x;
        C0478q7 c0478q8 = c0478q7.d;
        if (c0478q8 != null && c0478q8.d == c0478q7) {
            return true;
        }
        C0478q7 c0478q9 = this.z;
        C0478q7 c0478q10 = c0478q9.d;
        return c0478q10 != null && c0478q10.d == c0478q9;
    }

    public final boolean p() {
        C0478q7 c0478q7 = this.y;
        C0478q7 c0478q8 = c0478q7.d;
        if (c0478q8 != null && c0478q8.d == c0478q7) {
            return true;
        }
        C0478q7 c0478q9 = this.A;
        C0478q7 c0478q10 = c0478q9.d;
        return c0478q10 != null && c0478q10.d == c0478q9;
    }

    public void q() {
        this.x.e();
        this.y.e();
        this.z.e();
        this.A.e();
        this.B.e();
        this.C.e();
        this.D.e();
        this.E.e();
        this.J = null;
        this.v = 0.0f;
        this.K = 0;
        this.L = 0;
        this.M = 0.0f;
        this.N = -1;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0.5f;
        this.U = 0.5f;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.b;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.I;
        constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour;
        constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour;
        this.V = null;
        this.W = 0;
        this.Y = 0;
        this.Z = 0;
        float[] fArr = this.a0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.h = -1;
        this.i = -1;
        int[] iArr = this.u;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.j = 0;
        this.k = 0;
        this.o = 1.0f;
        this.r = 1.0f;
        this.n = IntCompanionObject.MAX_VALUE;
        this.q = IntCompanionObject.MAX_VALUE;
        this.m = 0;
        this.p = 0;
        this.s = -1;
        this.t = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.H;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public void r(R7 r7) {
        this.x.f();
        this.y.f();
        this.z.f();
        this.A.f();
        this.B.f();
        this.E.f();
        this.C.f();
        this.D.f();
    }

    public final void s(int i) {
        this.L = i;
        int i2 = this.S;
        if (i < i2) {
            this.L = i2;
        }
    }

    public final void t(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.I[0] = constraintWidget$DimensionBehaviour;
    }

    public String toString() {
        StringBuilder sbM = com.heytap.log.a.m("");
        sbM.append(this.X != null ? com.heytap.log.a.j(new StringBuilder("id: "), this.X, " ") : "");
        sbM.append("(");
        sbM.append(this.O);
        sbM.append(", ");
        sbM.append(this.P);
        sbM.append(") - (");
        sbM.append(this.K);
        sbM.append(" x ");
        return com.heytap.log.a.i(sbM, this.L, ")");
    }

    public final void u(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.I[1] = constraintWidget$DimensionBehaviour;
    }

    public final void v(int i) {
        this.K = i;
        int i2 = this.R;
        if (i < i2) {
            this.K = i2;
        }
    }

    public void w(boolean z, boolean z2) {
        int i;
        int i2;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.d;
        boolean z3 = z & dVar.g;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = this.e;
        boolean z4 = z2 & eVar.g;
        int i3 = dVar.h.g;
        int i4 = eVar.h.g;
        int i5 = dVar.i.g;
        int i6 = eVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.O = i3;
        }
        if (z4) {
            this.P = i4;
        }
        if (this.W == 8) {
            this.K = 0;
            this.L = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.b;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.I;
        if (z3) {
            if (constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour && i8 < (i2 = this.K)) {
                i8 = i2;
            }
            this.K = i8;
            int i10 = this.R;
            if (i8 < i10) {
                this.K = i10;
            }
        }
        if (z4) {
            if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour && i9 < (i = this.L)) {
                i9 = i;
            }
            this.L = i9;
            int i11 = this.S;
            if (i9 < i11) {
                this.L = i11;
            }
        }
    }

    public void x(C0680xe c0680xe) {
        int i;
        int i2;
        C0478q7 c0478q7 = this.x;
        c0680xe.getClass();
        int iM = C0680xe.m(c0478q7);
        int iM2 = C0680xe.m(this.y);
        int iM3 = C0680xe.m(this.z);
        int iM4 = C0680xe.m(this.A);
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.d;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = dVar.h;
        if (aVar.j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = dVar.i;
            if (aVar2.j) {
                iM = aVar.g;
                iM3 = aVar2.g;
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = this.e;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = eVar.h;
        if (aVar3.j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = eVar.i;
            if (aVar4.j) {
                iM2 = aVar3.g;
                iM4 = aVar4.g;
            }
        }
        int i3 = iM4 - iM2;
        if (iM3 - iM < 0 || i3 < 0 || iM == Integer.MIN_VALUE || iM == Integer.MAX_VALUE || iM2 == Integer.MIN_VALUE || iM2 == Integer.MAX_VALUE || iM3 == Integer.MIN_VALUE || iM3 == Integer.MAX_VALUE || iM4 == Integer.MIN_VALUE || iM4 == Integer.MAX_VALUE) {
            iM = 0;
            iM2 = 0;
            iM3 = 0;
            iM4 = 0;
        }
        int i4 = iM3 - iM;
        int i5 = iM4 - iM2;
        this.O = iM;
        this.P = iM2;
        if (this.W == 8) {
            this.K = 0;
            this.L = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.I;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.b;
        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && i4 < (i2 = this.K)) {
            i4 = i2;
        }
        if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2 && i5 < (i = this.L)) {
            i5 = i;
        }
        this.K = i4;
        this.L = i5;
        int i6 = this.S;
        if (i5 < i6) {
            this.L = i6;
        }
        int i7 = this.R;
        if (i4 < i7) {
            this.K = i7;
        }
    }
}
