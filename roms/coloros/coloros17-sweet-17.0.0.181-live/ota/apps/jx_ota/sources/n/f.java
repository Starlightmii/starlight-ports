package n;

import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.analyzer.n;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public final d A;
    public final d B;
    public final d C;
    public final d D;
    public final d E;
    public final d F;
    public final d[] G;
    public final ArrayList H;
    public final boolean[] I;
    public ConstraintWidget$DimensionBehaviour[] J;
    public f K;
    public int L;
    public int M;
    public float N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public float V;
    public View W;
    public int X;
    public String Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f11693a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.c f11694b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float[] f11695b0;
    public androidx.constraintlayout.solver.widgets.analyzer.c c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final f[] f11696c0;
    public final f[] d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public f f11698e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public f f11700f0;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d f11718y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final d f11719z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11692a = false;
    public final androidx.constraintlayout.solver.widgets.analyzer.k d = new androidx.constraintlayout.solver.widgets.analyzer.k(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f11697e = new n(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f11699f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f11701g = {0, 0, 0, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11702h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11703i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11704j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11705k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f11706l = new int[2];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11707m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11708n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11709o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11710p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11711q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11712r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11713s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f11714t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f11715u = {CborTagType.MAX_VALUE, CborTagType.MAX_VALUE};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f11716v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11717w = false;

    public f() {
        d dVar = new d(this, ConstraintAnchor$Type.LEFT);
        this.f11718y = dVar;
        d dVar2 = new d(this, ConstraintAnchor$Type.TOP);
        this.f11719z = dVar2;
        d dVar3 = new d(this, ConstraintAnchor$Type.RIGHT);
        this.A = dVar3;
        d dVar4 = new d(this, ConstraintAnchor$Type.BOTTOM);
        this.B = dVar4;
        d dVar5 = new d(this, ConstraintAnchor$Type.BASELINE);
        this.C = dVar5;
        d dVar6 = new d(this, ConstraintAnchor$Type.CENTER_X);
        this.D = dVar6;
        d dVar7 = new d(this, ConstraintAnchor$Type.CENTER_Y);
        this.E = dVar7;
        d dVar8 = new d(this, ConstraintAnchor$Type.CENTER);
        this.F = dVar8;
        this.G = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar8};
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = new boolean[2];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        this.J = new ConstraintWidget$DimensionBehaviour[]{constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour};
        this.K = null;
        this.L = 0;
        this.M = 0;
        this.N = 0.0f;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.U = 0.5f;
        this.V = 0.5f;
        this.X = 0;
        this.Y = null;
        this.Z = 0;
        this.f11693a0 = 0;
        this.f11695b0 = new float[]{-1.0f, -1.0f};
        this.f11696c0 = new f[]{null, null};
        this.d0 = new f[]{null, null};
        this.f11698e0 = null;
        this.f11700f0 = null;
        arrayList.add(dVar);
        arrayList.add(dVar2);
        arrayList.add(dVar3);
        arrayList.add(dVar4);
        arrayList.add(dVar6);
        arrayList.add(dVar7);
        arrayList.add(dVar8);
        arrayList.add(dVar5);
    }

    public void A(boolean z10, boolean z11) {
        int i9;
        int i10;
        androidx.constraintlayout.solver.widgets.analyzer.k kVar = this.d;
        boolean z12 = z10 & kVar.f1179g;
        n nVar = this.f11697e;
        boolean z13 = z11 & nVar.f1179g;
        int i11 = kVar.f1180h.f1160g;
        int i12 = nVar.f1180h.f1160g;
        int i13 = kVar.f1181i.f1160g;
        int i14 = nVar.f1181i.f1160g;
        int i15 = i14 - i12;
        if (i13 - i11 < 0 || i15 < 0 || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE) {
            i13 = 0;
            i14 = 0;
            i11 = 0;
            i12 = 0;
        }
        int i16 = i13 - i11;
        int i17 = i14 - i12;
        if (z12) {
            this.P = i11;
        }
        if (z13) {
            this.Q = i12;
        }
        if (this.X == 8) {
            this.L = 0;
            this.M = 0;
            return;
        }
        if (z12) {
            if (this.J[0] == ConstraintWidget$DimensionBehaviour.FIXED && i16 < (i10 = this.L)) {
                i16 = i10;
            }
            this.L = i16;
            int i18 = this.S;
            if (i16 < i18) {
                this.L = i18;
            }
        }
        if (z13) {
            if (this.J[1] == ConstraintWidget$DimensionBehaviour.FIXED && i17 < (i9 = this.M)) {
                i17 = i9;
            }
            this.M = i17;
            int i19 = this.T;
            if (i17 < i19) {
                this.M = i19;
            }
        }
    }

    public void B(m.e eVar) {
        int i9;
        int i10;
        d dVar = this.f11718y;
        eVar.getClass();
        int iM = m.e.m(dVar);
        int iM2 = m.e.m(this.f11719z);
        int iM3 = m.e.m(this.A);
        int iM4 = m.e.m(this.B);
        androidx.constraintlayout.solver.widgets.analyzer.k kVar = this.d;
        androidx.constraintlayout.solver.widgets.analyzer.f fVar = kVar.f1180h;
        if (fVar.f1163j) {
            androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = kVar.f1181i;
            if (fVar2.f1163j) {
                iM = fVar.f1160g;
                iM3 = fVar2.f1160g;
            }
        }
        n nVar = this.f11697e;
        androidx.constraintlayout.solver.widgets.analyzer.f fVar3 = nVar.f1180h;
        if (fVar3.f1163j) {
            androidx.constraintlayout.solver.widgets.analyzer.f fVar4 = nVar.f1181i;
            if (fVar4.f1163j) {
                iM2 = fVar3.f1160g;
                iM4 = fVar4.f1160g;
            }
        }
        int i11 = iM4 - iM2;
        if (iM3 - iM < 0 || i11 < 0 || iM == Integer.MIN_VALUE || iM == Integer.MAX_VALUE || iM2 == Integer.MIN_VALUE || iM2 == Integer.MAX_VALUE || iM3 == Integer.MIN_VALUE || iM3 == Integer.MAX_VALUE || iM4 == Integer.MIN_VALUE || iM4 == Integer.MAX_VALUE) {
            iM = 0;
            iM2 = 0;
            iM3 = 0;
            iM4 = 0;
        }
        int i12 = iM3 - iM;
        int i13 = iM4 - iM2;
        this.P = iM;
        this.Q = iM2;
        if (this.X == 8) {
            this.L = 0;
            this.M = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.FIXED;
        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && i12 < (i10 = this.L)) {
            i12 = i10;
        }
        if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2 && i13 < (i9 = this.M)) {
            i13 = i9;
        }
        this.L = i12;
        this.M = i13;
        int i14 = this.T;
        if (i13 < i14) {
            this.M = i14;
        }
        int i15 = this.S;
        if (i12 < i15) {
            this.L = i15;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void a(m.e r57) {
        /*
            Method dump skipped, instruction units count: 1628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.f.a(m.e):void");
    }

    public boolean b() {
        return this.X != 8;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x01b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01cf A[PHI: r3 r6
      0x01cf: PHI (r3v18 int) = (r3v8 int), (r3v8 int), (r3v19 int) binds: [B:116:0x01e1, B:117:0x01e3, B:112:0x01c8] A[DONT_GENERATE, DONT_INLINE]
      0x01cf: PHI (r6v30 m.i) = (r6v20 m.i), (r6v20 m.i), (r6v31 m.i) binds: [B:116:0x01e1, B:117:0x01e3, B:112:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x01db  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:184:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:186:0x0304  */
    /* JADX WARN: Code duplicated, block: B:189:0x031e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:190:0x031f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0325  */
    /* JADX WARN: Code duplicated, block: B:193:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x0336  */
    /* JADX WARN: Code duplicated, block: B:202:0x034e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0354 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x0364  */
    /* JADX WARN: Code duplicated, block: B:212:0x036a  */
    /* JADX WARN: Code duplicated, block: B:213:0x036c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x0372 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x0377  */
    /* JADX WARN: Code duplicated, block: B:222:0x037d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0381  */
    /* JADX WARN: Code duplicated, block: B:227:0x0386  */
    /* JADX WARN: Code duplicated, block: B:229:0x038a  */
    /* JADX WARN: Code duplicated, block: B:231:0x038d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0394  */
    /* JADX WARN: Code duplicated, block: B:236:0x039a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x03a2 A[PHI: r2
      0x03a2: PHI (r2v24 int) = (r2v23 int), (r2v28 int), (r2v28 int), (r2v28 int) binds: [B:233:0x0392, B:235:0x0398, B:236:0x039a, B:238:0x039e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:243:0x03b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:245:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:247:0x03be  */
    /* JADX WARN: Code duplicated, block: B:248:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:257:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:259:0x03de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:262:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:263:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:267:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:269:0x0407 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x043b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:76:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0117  */
    /* JADX WARN: Code duplicated, block: B:85:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0130  */
    /* JADX WARN: Code duplicated, block: B:94:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x018a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0192  */
    public final void c(m.e eVar, boolean z10, boolean z11, boolean z12, boolean z13, m.i iVar, m.i iVar2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, boolean z14, d dVar, d dVar2, int i9, int i10, int i11, int i12, float f3, boolean z15, boolean z16, boolean z17, boolean z18, int i13, int i14, int i15, int i16, float f10, boolean z19) {
        int i17;
        boolean z20;
        int iMin;
        int i18;
        int i19;
        ConstraintAnchor$Type constraintAnchor$Type;
        ConstraintAnchor$Type constraintAnchor$Type2;
        m.i iVarJ;
        m.i iVarJ2;
        int i20;
        char c;
        char c4;
        d dVar3;
        m.i iVar3;
        int i21;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        int i22;
        int i23;
        boolean z25;
        boolean z26;
        int i24;
        f fVar;
        m.i iVar4;
        m.i iVar5;
        int iMin2;
        int i25;
        int i26;
        int i27;
        int iC;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int iC2;
        int i34 = i15;
        int i35 = i16;
        m.i iVarJ3 = eVar.j(dVar);
        m.i iVarJ4 = eVar.j(dVar2);
        m.i iVarJ5 = eVar.j(dVar.d);
        m.i iVarJ6 = eVar.j(dVar2.d);
        boolean zF = dVar.f();
        boolean zF2 = dVar2.f();
        boolean zF3 = this.F.f();
        int i36 = zF2 ? (zF ? 1 : 0) + 1 : zF ? 1 : 0;
        if (zF3) {
            i36++;
        }
        int i37 = i36;
        int i38 = z15 ? 3 : i13;
        int i39 = e.f11691b[constraintWidget$DimensionBehaviour.ordinal()];
        if (i39 != 1 && i39 != 2 && i39 != 3 && i39 == 4) {
            i17 = i38;
            if (i17 != 4) {
                z20 = true;
            }
            if (this.X == 8) {
                iMin = 0;
                z20 = false;
            } else {
                iMin = i10;
            }
            if (!z19) {
                if (zF && !zF2 && !zF3) {
                    eVar.d(iVarJ3, i9);
                } else if (zF && !zF2) {
                    i18 = 8;
                    eVar.e(iVarJ3, iVarJ5, dVar.c(), 8);
                }
                i18 = 8;
            } else {
                i18 = 8;
            }
            if (!z20) {
                if (i37 != 2 || z15 || (i17 != 1 && i17 != 0)) {
                    if (i34 == -2) {
                        i34 = iMin;
                    }
                    if (i35 == -2) {
                        i35 = iMin;
                    }
                    if (iMin > 0 && i17 != 1) {
                        iMin = 0;
                    }
                    if (i34 > 0) {
                        eVar.f(iVarJ4, iVarJ3, i34, 8);
                        iMin = Math.max(iMin, i34);
                    }
                    if (i35 > 0) {
                        if (z11 || i17 != 1) {
                            eVar.g(iVarJ4, iVarJ3, i35, 8);
                        }
                        iMin = Math.min(iMin, i35);
                    }
                    if (i17 == 1) {
                        if (z11) {
                            eVar.e(iVarJ4, iVarJ3, iMin, 8);
                        } else if (z16) {
                            eVar.e(iVarJ4, iVarJ3, iMin, 5);
                            eVar.g(iVarJ4, iVarJ3, iMin, 8);
                        } else {
                            eVar.e(iVarJ4, iVarJ3, iMin, 5);
                            eVar.g(iVarJ4, iVarJ3, iMin, 8);
                        }
                    } else if (i17 == 2) {
                        constraintAnchor$Type = ConstraintAnchor$Type.TOP;
                        constraintAnchor$Type2 = dVar.c;
                        if (constraintAnchor$Type2 != constraintAnchor$Type || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM) {
                            iVarJ = eVar.j(this.K.h(constraintAnchor$Type));
                            iVarJ2 = eVar.j(this.K.h(ConstraintAnchor$Type.BOTTOM));
                        } else {
                            iVarJ = eVar.j(this.K.h(ConstraintAnchor$Type.LEFT));
                            iVarJ2 = eVar.j(this.K.h(ConstraintAnchor$Type.RIGHT));
                        }
                        m.c cVarK = eVar.k();
                        cVarK.d.f(iVarJ4, -1.0f);
                        cVarK.d.f(iVarJ3, 1.0f);
                        cVarK.d.f(iVarJ2, f10);
                        cVarK.d.f(iVarJ, -f10);
                        eVar.c(cVarK);
                    } else {
                        i37 = i37 == true ? 1 : 0;
                        i19 = i34;
                        z13 = true;
                    }
                    if (!z19) {
                        i20 = 8;
                        c = 1;
                        c4 = 2;
                    } else {
                        if (!z16) {
                            if ((!zF || zF2 || zF3) && (!zF || zF2)) {
                                if (!zF || !zF2) {
                                    iVar3 = iVarJ6;
                                    i21 = 5;
                                    if (zF && zF2) {
                                        f fVar2 = dVar.d.f11686b;
                                        f fVar3 = dVar2.d.f11686b;
                                        f fVar4 = this.K;
                                        int i40 = 6;
                                        if (z20) {
                                            if (i17 == 0) {
                                                if (i35 == 0 && i19 == 0) {
                                                    z23 = false;
                                                    z24 = true;
                                                    i33 = 8;
                                                    i22 = 8;
                                                } else {
                                                    z23 = true;
                                                    z24 = false;
                                                    i33 = 5;
                                                    i22 = 5;
                                                }
                                                if ((fVar2 instanceof a) || (fVar3 instanceof a)) {
                                                    i23 = i33;
                                                    z22 = false;
                                                    z21 = true;
                                                    i22 = 4;
                                                } else {
                                                    i23 = i33;
                                                    z22 = false;
                                                    z21 = true;
                                                }
                                            } else {
                                                if (i17 == 1) {
                                                    i40 = 6;
                                                    z22 = true;
                                                    z23 = true;
                                                    z21 = true;
                                                    z24 = false;
                                                    i22 = 4;
                                                } else {
                                                    if (i17 != 3) {
                                                        z21 = true;
                                                        z22 = false;
                                                        z23 = false;
                                                    } else if (this.f11713s == -1) {
                                                        if (z17) {
                                                            z22 = true;
                                                            z23 = true;
                                                            z21 = true;
                                                            z24 = true;
                                                            i40 = z11 ? 5 : 4;
                                                        } else {
                                                            z22 = true;
                                                            z23 = true;
                                                            z21 = true;
                                                            z24 = true;
                                                            i40 = 8;
                                                        }
                                                        i22 = 5;
                                                    } else if (z15) {
                                                        if (i14 != 2) {
                                                            z21 = true;
                                                            if (i14 != 1) {
                                                                i31 = 8;
                                                                i32 = 5;
                                                            }
                                                            i23 = i31;
                                                            i22 = i32;
                                                            z22 = z21;
                                                            z23 = z22;
                                                            z24 = z23;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        i31 = 5;
                                                        i32 = 4;
                                                        i23 = i31;
                                                        i22 = i32;
                                                        z22 = z21;
                                                        z23 = z22;
                                                        z24 = z23;
                                                    } else {
                                                        z21 = true;
                                                        if (i35 > 0) {
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i40 = 6;
                                                            i22 = 5;
                                                        } else if (i35 != 0 || i19 != 0) {
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i40 = 6;
                                                            i22 = 4;
                                                        } else if (z17) {
                                                            i23 = (fVar2 == fVar4 || fVar3 == fVar4) ? 5 : 4;
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i40 = 6;
                                                            i22 = 4;
                                                        } else {
                                                            z22 = true;
                                                            z23 = true;
                                                            z24 = true;
                                                            i40 = 6;
                                                            i22 = 8;
                                                        }
                                                        i23 = 5;
                                                    }
                                                    if (z22 || iVarJ5 != iVar3 || fVar2 == fVar4) {
                                                        z25 = z22;
                                                        z26 = z21;
                                                    } else {
                                                        z26 = false;
                                                        z25 = false;
                                                    }
                                                    if (z23) {
                                                        if (this.X == 8) {
                                                            i40 = 4;
                                                        }
                                                        fVar = fVar2;
                                                        i24 = 8;
                                                        eVar.b(iVarJ3, iVarJ5, dVar.c(), f3, iVar3, iVarJ4, dVar2.c(), i40);
                                                    } else {
                                                        i24 = 8;
                                                        fVar = fVar2;
                                                    }
                                                    if (this.X == i24) {
                                                        return;
                                                    }
                                                    iVar4 = iVar3;
                                                    if (z25) {
                                                        if (z11 || iVarJ5 == iVar4 || z20 || !((fVar instanceof a) || (fVar3 instanceof a))) {
                                                            i30 = i23;
                                                        } else {
                                                            i30 = 6;
                                                        }
                                                        iVar5 = iVarJ3;
                                                        eVar.f(iVar5, iVarJ5, dVar.c(), i30);
                                                        iVarJ4 = iVarJ4;
                                                        eVar.g(iVarJ4, iVar4, -dVar2.c(), i30);
                                                        i23 = i30;
                                                    } else {
                                                        iVarJ4 = iVarJ4;
                                                        iVar5 = iVarJ3;
                                                    }
                                                    if (z11 || !z18 || (fVar instanceof a) || (fVar3 instanceof a)) {
                                                        iMin2 = i22;
                                                        i25 = i23;
                                                    } else {
                                                        iMin2 = 6;
                                                        i25 = 6;
                                                        z26 = z21;
                                                    }
                                                    if (z26) {
                                                        if (z24 && (!z17 || z12)) {
                                                            if (fVar != fVar4 || fVar3 == fVar4) {
                                                                i29 = 6;
                                                            } else {
                                                                i29 = iMin2;
                                                            }
                                                            if ((fVar instanceof k) || (fVar3 instanceof k)) {
                                                                i29 = 5;
                                                            }
                                                            if ((fVar instanceof a) || (fVar3 instanceof a)) {
                                                                i29 = 5;
                                                            }
                                                            if (z17) {
                                                                i29 = 5;
                                                            }
                                                            iMin2 = Math.max(i29, iMin2);
                                                        }
                                                        if (z11) {
                                                            iMin2 = Math.min(i25, iMin2);
                                                            if (z15 || z17 || !(fVar == fVar4 || fVar3 == fVar4)) {
                                                                i28 = iMin2;
                                                            } else {
                                                                i28 = 4;
                                                            }
                                                        } else {
                                                            i28 = iMin2;
                                                        }
                                                        eVar.e(iVar5, iVarJ5, dVar.c(), i28);
                                                        eVar.e(iVarJ4, iVar4, -dVar2.c(), i28);
                                                    }
                                                    if (z11) {
                                                        if (iVar == iVarJ5) {
                                                            iC = dVar.c();
                                                        } else {
                                                            iC = 0;
                                                        }
                                                        if (iVarJ5 != iVar) {
                                                            i26 = 5;
                                                            eVar.f(iVar5, iVar, iC, 5);
                                                        } else {
                                                            i26 = 5;
                                                        }
                                                    } else {
                                                        i26 = 5;
                                                    }
                                                    if (z11 && z20 && i11 == 0 && i19 == 0) {
                                                        if (z20 || i27 != 3) {
                                                            i27 = i17;
                                                            eVar.f(iVarJ4, iVar5, 0, i26);
                                                        } else {
                                                            eVar.f(iVarJ4, iVar5, 0, i24);
                                                        }
                                                    }
                                                }
                                                i23 = 8;
                                                if (z22) {
                                                    z25 = z22;
                                                    z26 = z21;
                                                } else {
                                                    z25 = z22;
                                                    z26 = z21;
                                                }
                                                if (z23) {
                                                    if (this.X == 8) {
                                                        i40 = 4;
                                                    }
                                                    fVar = fVar2;
                                                    i24 = 8;
                                                    eVar.b(iVarJ3, iVarJ5, dVar.c(), f3, iVar3, iVarJ4, dVar2.c(), i40);
                                                } else {
                                                    i24 = 8;
                                                    fVar = fVar2;
                                                }
                                                if (this.X == i24) {
                                                    return;
                                                }
                                                iVar4 = iVar3;
                                                if (z25) {
                                                    if (z11) {
                                                        i30 = i23;
                                                    } else {
                                                        i30 = i23;
                                                    }
                                                    iVar5 = iVarJ3;
                                                    eVar.f(iVar5, iVarJ5, dVar.c(), i30);
                                                    iVarJ4 = iVarJ4;
                                                    eVar.g(iVarJ4, iVar4, -dVar2.c(), i30);
                                                    i23 = i30;
                                                } else {
                                                    iVarJ4 = iVarJ4;
                                                    iVar5 = iVarJ3;
                                                }
                                                if (z11) {
                                                    iMin2 = i22;
                                                    i25 = i23;
                                                } else {
                                                    iMin2 = i22;
                                                    i25 = i23;
                                                }
                                                if (z26) {
                                                    if (z24) {
                                                        if (fVar != fVar4) {
                                                            i29 = 6;
                                                        } else {
                                                            i29 = 6;
                                                        }
                                                        if (fVar instanceof k) {
                                                            i29 = 5;
                                                        } else {
                                                            i29 = 5;
                                                        }
                                                        if (fVar instanceof a) {
                                                            i29 = 5;
                                                        } else {
                                                            i29 = 5;
                                                        }
                                                        if (z17) {
                                                            i29 = 5;
                                                        }
                                                        iMin2 = Math.max(i29, iMin2);
                                                    }
                                                    if (z11) {
                                                        iMin2 = Math.min(i25, iMin2);
                                                        if (z15) {
                                                            i28 = iMin2;
                                                        } else {
                                                            i28 = iMin2;
                                                        }
                                                    } else {
                                                        i28 = iMin2;
                                                    }
                                                    eVar.e(iVar5, iVarJ5, dVar.c(), i28);
                                                    eVar.e(iVarJ4, iVar4, -dVar2.c(), i28);
                                                }
                                                if (z11) {
                                                    i26 = 5;
                                                } else {
                                                    if (iVar == iVarJ5) {
                                                        iC = dVar.c();
                                                    } else {
                                                        iC = 0;
                                                    }
                                                    if (iVarJ5 != iVar) {
                                                        i26 = 5;
                                                        eVar.f(iVar5, iVar, iC, 5);
                                                    } else {
                                                        i26 = 5;
                                                    }
                                                }
                                                if (z11) {
                                                    if (z20) {
                                                        i27 = i17;
                                                        eVar.f(iVarJ4, iVar5, 0, i26);
                                                    } else {
                                                        i27 = i17;
                                                        eVar.f(iVarJ4, iVar5, 0, i26);
                                                    }
                                                }
                                            }
                                            i40 = 6;
                                            if (z22) {
                                                z25 = z22;
                                                z26 = z21;
                                            } else {
                                                z25 = z22;
                                                z26 = z21;
                                            }
                                            if (z23) {
                                                if (this.X == 8) {
                                                    i40 = 4;
                                                }
                                                fVar = fVar2;
                                                i24 = 8;
                                                eVar.b(iVarJ3, iVarJ5, dVar.c(), f3, iVar3, iVarJ4, dVar2.c(), i40);
                                            } else {
                                                i24 = 8;
                                                fVar = fVar2;
                                            }
                                            if (this.X == i24) {
                                                return;
                                            }
                                            iVar4 = iVar3;
                                            if (z25) {
                                                if (z11) {
                                                    i30 = i23;
                                                } else {
                                                    i30 = i23;
                                                }
                                                iVar5 = iVarJ3;
                                                eVar.f(iVar5, iVarJ5, dVar.c(), i30);
                                                iVarJ4 = iVarJ4;
                                                eVar.g(iVarJ4, iVar4, -dVar2.c(), i30);
                                                i23 = i30;
                                            } else {
                                                iVarJ4 = iVarJ4;
                                                iVar5 = iVarJ3;
                                            }
                                            if (z11) {
                                                iMin2 = i22;
                                                i25 = i23;
                                            } else {
                                                iMin2 = i22;
                                                i25 = i23;
                                            }
                                            if (z26) {
                                                if (z24) {
                                                    if (fVar != fVar4) {
                                                        i29 = 6;
                                                    } else {
                                                        i29 = 6;
                                                    }
                                                    if (fVar instanceof k) {
                                                        i29 = 5;
                                                    } else {
                                                        i29 = 5;
                                                    }
                                                    if (fVar instanceof a) {
                                                        i29 = 5;
                                                    } else {
                                                        i29 = 5;
                                                    }
                                                    if (z17) {
                                                        i29 = 5;
                                                    }
                                                    iMin2 = Math.max(i29, iMin2);
                                                }
                                                if (z11) {
                                                    iMin2 = Math.min(i25, iMin2);
                                                    if (z15) {
                                                        i28 = iMin2;
                                                    } else {
                                                        i28 = iMin2;
                                                    }
                                                } else {
                                                    i28 = iMin2;
                                                }
                                                eVar.e(iVar5, iVarJ5, dVar.c(), i28);
                                                eVar.e(iVarJ4, iVar4, -dVar2.c(), i28);
                                            }
                                            if (z11) {
                                                i26 = 5;
                                            } else {
                                                if (iVar == iVarJ5) {
                                                    iC = dVar.c();
                                                } else {
                                                    iC = 0;
                                                }
                                                if (iVarJ5 != iVar) {
                                                    i26 = 5;
                                                    eVar.f(iVar5, iVar, iC, 5);
                                                } else {
                                                    i26 = 5;
                                                }
                                            }
                                            if (z11) {
                                                if (z20) {
                                                    i27 = i17;
                                                    eVar.f(iVarJ4, iVar5, 0, i26);
                                                } else {
                                                    i27 = i17;
                                                    eVar.f(iVarJ4, iVar5, 0, i26);
                                                }
                                            }
                                        } else {
                                            z21 = true;
                                            z22 = true;
                                            z23 = true;
                                        }
                                        z24 = false;
                                        i22 = 4;
                                        i23 = 5;
                                        if (z22) {
                                            z25 = z22;
                                            z26 = z21;
                                        } else {
                                            z25 = z22;
                                            z26 = z21;
                                        }
                                        if (z23) {
                                            if (this.X == 8) {
                                                i40 = 4;
                                            }
                                            fVar = fVar2;
                                            i24 = 8;
                                            eVar.b(iVarJ3, iVarJ5, dVar.c(), f3, iVar3, iVarJ4, dVar2.c(), i40);
                                        } else {
                                            i24 = 8;
                                            fVar = fVar2;
                                        }
                                        if (this.X == i24) {
                                            return;
                                        }
                                        iVar4 = iVar3;
                                        if (z25) {
                                            if (z11) {
                                                i30 = i23;
                                            } else {
                                                i30 = i23;
                                            }
                                            iVar5 = iVarJ3;
                                            eVar.f(iVar5, iVarJ5, dVar.c(), i30);
                                            iVarJ4 = iVarJ4;
                                            eVar.g(iVarJ4, iVar4, -dVar2.c(), i30);
                                            i23 = i30;
                                        } else {
                                            iVarJ4 = iVarJ4;
                                            iVar5 = iVarJ3;
                                        }
                                        if (z11) {
                                            iMin2 = i22;
                                            i25 = i23;
                                        } else {
                                            iMin2 = i22;
                                            i25 = i23;
                                        }
                                        if (z26) {
                                            if (z24) {
                                                if (fVar != fVar4) {
                                                    i29 = 6;
                                                } else {
                                                    i29 = 6;
                                                }
                                                if (fVar instanceof k) {
                                                    i29 = 5;
                                                } else {
                                                    i29 = 5;
                                                }
                                                if (fVar instanceof a) {
                                                    i29 = 5;
                                                } else {
                                                    i29 = 5;
                                                }
                                                if (z17) {
                                                    i29 = 5;
                                                }
                                                iMin2 = Math.max(i29, iMin2);
                                            }
                                            if (z11) {
                                                iMin2 = Math.min(i25, iMin2);
                                                if (z15) {
                                                    i28 = iMin2;
                                                } else {
                                                    i28 = iMin2;
                                                }
                                            } else {
                                                i28 = iMin2;
                                            }
                                            eVar.e(iVar5, iVarJ5, dVar.c(), i28);
                                            eVar.e(iVarJ4, iVar4, -dVar2.c(), i28);
                                        }
                                        if (z11) {
                                            i26 = 5;
                                        } else {
                                            if (iVar == iVarJ5) {
                                                iC = dVar.c();
                                            } else {
                                                iC = 0;
                                            }
                                            if (iVarJ5 != iVar) {
                                                i26 = 5;
                                                eVar.f(iVar5, iVar, iC, 5);
                                            } else {
                                                i26 = 5;
                                            }
                                        }
                                        if (z11) {
                                            if (z20) {
                                                i27 = i17;
                                                eVar.f(iVarJ4, iVar5, 0, i26);
                                            } else {
                                                i27 = i17;
                                                eVar.f(iVarJ4, iVar5, 0, i26);
                                            }
                                        }
                                    }
                                    if (!z11) {
                                        i27 = i17;
                                        return;
                                    }
                                    if (z13) {
                                        if (dVar2.d != null) {
                                            iC2 = dVar2.c();
                                        } else {
                                            iC2 = 0;
                                        }
                                        if (iVar4 != iVar2) {
                                            eVar.f(iVar2, iVarJ4, iC2, i26);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                eVar.e(iVarJ4, iVar3, -dVar2.c(), 8);
                                if (z11) {
                                    iVar3 = iVarJ6;
                                    i21 = 5;
                                    eVar.f(iVarJ3, iVar, 0, 5);
                                } else {
                                    iVar3 = iVarJ6;
                                    iVar4 = iVar3;
                                }
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                                if (!z11) {
                                    i27 = i17;
                                    return;
                                }
                                if (z13) {
                                    if (dVar2.d != null) {
                                        iC2 = dVar2.c();
                                    } else {
                                        iC2 = 0;
                                    }
                                    if (iVar4 != iVar2) {
                                        eVar.f(iVar2, iVarJ4, iC2, i26);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            iVar4 = iVarJ6;
                            i26 = 5;
                            if (!z11) {
                                i27 = i17;
                                return;
                            }
                            if (z13) {
                                if (dVar2.d != null) {
                                    iC2 = dVar2.c();
                                } else {
                                    iC2 = 0;
                                }
                                if (iVar4 != iVar2) {
                                    eVar.f(iVar2, iVarJ4, iC2, i26);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        c4 = 2;
                        i20 = 8;
                        c = 1;
                    }
                    if (i37 >= c4 && z11 && z13) {
                        eVar.f(iVarJ3, iVar, 0, i20);
                        d dVar4 = this.C;
                        char c6 = (z10 || dVar4.d == null) ? c : (char) 0;
                        if (!z10 && (dVar3 = dVar4.d) != null) {
                            f fVar5 = dVar3.f11686b;
                            if (fVar5.N != 0.0f) {
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar5.J;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 && constraintWidget$DimensionBehaviourArr[c] == constraintWidget$DimensionBehaviour3) {
                                    c6 = c;
                                } else {
                                    c6 = 0;
                                }
                            } else {
                                c6 = 0;
                            }
                        }
                        if (c6 != 0) {
                            eVar.f(iVar2, iVarJ4, 0, i20);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iMax = Math.max(i34, iMin);
                if (i35 > 0) {
                    iMax = Math.min(i35, iMax);
                }
                eVar.e(iVarJ4, iVarJ3, iMax, 8);
                i19 = i34;
                z20 = false;
                if (!z19) {
                    i20 = 8;
                    c = 1;
                    c4 = 2;
                } else {
                    if (!z16) {
                        if (zF) {
                            if (!zF) {
                                iVar3 = iVarJ6;
                                i21 = 5;
                                if (zF) {
                                    i26 = i21;
                                    iVar4 = iVar3;
                                    iVarJ4 = iVarJ4;
                                    z13 = z13;
                                } else {
                                    i26 = i21;
                                    iVar4 = iVar3;
                                    iVarJ4 = iVarJ4;
                                    z13 = z13;
                                }
                            } else {
                                iVar3 = iVarJ6;
                                i21 = 5;
                                if (zF) {
                                    i26 = i21;
                                    iVar4 = iVar3;
                                    iVarJ4 = iVarJ4;
                                    z13 = z13;
                                } else {
                                    i26 = i21;
                                    iVar4 = iVar3;
                                    iVarJ4 = iVarJ4;
                                    z13 = z13;
                                }
                            }
                        } else if (!zF) {
                            iVar3 = iVarJ6;
                            i21 = 5;
                            if (zF) {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            } else {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            }
                        } else {
                            iVar3 = iVarJ6;
                            i21 = 5;
                            if (zF) {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            } else {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            }
                        }
                        if (!z11) {
                            i27 = i17;
                            return;
                        }
                        if (z13) {
                            if (dVar2.d != null) {
                                iC2 = dVar2.c();
                            } else {
                                iC2 = 0;
                            }
                            if (iVar4 != iVar2) {
                                eVar.f(iVar2, iVarJ4, iC2, i26);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    c4 = 2;
                    i20 = 8;
                    c = 1;
                }
                if (i37 >= c4) {
                }
            }
            if (z14) {
                eVar.e(iVarJ4, iVarJ3, 0, 3);
                if (i11 > 0) {
                    eVar.f(iVarJ4, iVarJ3, i11, i18);
                }
                if (i12 < Integer.MAX_VALUE) {
                    eVar.g(iVarJ4, iVarJ3, i12, i18);
                }
            } else {
                eVar.e(iVarJ4, iVarJ3, iMin, i18);
            }
            z13 = z13;
            i37 = i37 == true ? 1 : 0;
            i19 = i34;
            if (!z19) {
                i20 = 8;
                c = 1;
                c4 = 2;
            } else {
                if (!z16) {
                    if (zF) {
                        if (!zF) {
                            iVar3 = iVarJ6;
                            i21 = 5;
                            if (zF) {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            } else {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            }
                        } else {
                            iVar3 = iVarJ6;
                            i21 = 5;
                            if (zF) {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            } else {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            }
                        }
                    } else if (!zF) {
                        iVar3 = iVarJ6;
                        i21 = 5;
                        if (zF) {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        } else {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        }
                    } else {
                        iVar3 = iVarJ6;
                        i21 = 5;
                        if (zF) {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        } else {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        }
                    }
                    if (!z11) {
                        i27 = i17;
                        return;
                    }
                    if (z13) {
                        if (dVar2.d != null) {
                            iC2 = dVar2.c();
                        } else {
                            iC2 = 0;
                        }
                        if (iVar4 != iVar2) {
                            eVar.f(iVar2, iVarJ4, iC2, i26);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c4 = 2;
                i20 = 8;
                c = 1;
            }
            if (i37 >= c4) {
            }
        }
        i17 = i38;
        z20 = false;
        if (this.X == 8) {
            iMin = 0;
            z20 = false;
        } else {
            iMin = i10;
        }
        if (!z19) {
            i18 = 8;
        } else if (zF) {
            if (zF) {
                i18 = 8;
            } else {
                i18 = 8;
            }
        } else if (zF) {
            i18 = 8;
        } else {
            i18 = 8;
        }
        if (!z20) {
            if (i37 != 2) {
                if (i34 == -2) {
                    i34 = iMin;
                }
                if (i35 == -2) {
                    i35 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i34 > 0) {
                    eVar.f(iVarJ4, iVarJ3, i34, 8);
                    iMin = Math.max(iMin, i34);
                }
                if (i35 > 0) {
                    if (z11) {
                        eVar.g(iVarJ4, iVarJ3, i35, 8);
                    } else {
                        eVar.g(iVarJ4, iVarJ3, i35, 8);
                    }
                    iMin = Math.min(iMin, i35);
                }
                if (i17 == 1) {
                    if (z11) {
                        eVar.e(iVarJ4, iVarJ3, iMin, 8);
                    } else if (z16) {
                        eVar.e(iVarJ4, iVarJ3, iMin, 5);
                        eVar.g(iVarJ4, iVarJ3, iMin, 8);
                    } else {
                        eVar.e(iVarJ4, iVarJ3, iMin, 5);
                        eVar.g(iVarJ4, iVarJ3, iMin, 8);
                    }
                } else if (i17 == 2) {
                    constraintAnchor$Type = ConstraintAnchor$Type.TOP;
                    constraintAnchor$Type2 = dVar.c;
                    if (constraintAnchor$Type2 != constraintAnchor$Type) {
                        iVarJ = eVar.j(this.K.h(constraintAnchor$Type));
                        iVarJ2 = eVar.j(this.K.h(ConstraintAnchor$Type.BOTTOM));
                    } else {
                        iVarJ = eVar.j(this.K.h(constraintAnchor$Type));
                        iVarJ2 = eVar.j(this.K.h(ConstraintAnchor$Type.BOTTOM));
                    }
                    m.c cVarK2 = eVar.k();
                    cVarK2.d.f(iVarJ4, -1.0f);
                    cVarK2.d.f(iVarJ3, 1.0f);
                    cVarK2.d.f(iVarJ2, f10);
                    cVarK2.d.f(iVarJ, -f10);
                    eVar.c(cVarK2);
                    i19 = i34;
                    z20 = false;
                } else {
                    i37 = i37 == true ? 1 : 0;
                    i19 = i34;
                    z13 = true;
                }
            } else {
                if (i34 == -2) {
                    i34 = iMin;
                }
                if (i35 == -2) {
                    i35 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i34 > 0) {
                    eVar.f(iVarJ4, iVarJ3, i34, 8);
                    iMin = Math.max(iMin, i34);
                }
                if (i35 > 0) {
                    if (z11) {
                        eVar.g(iVarJ4, iVarJ3, i35, 8);
                    } else {
                        eVar.g(iVarJ4, iVarJ3, i35, 8);
                    }
                    iMin = Math.min(iMin, i35);
                }
                if (i17 == 1) {
                    if (z11) {
                        eVar.e(iVarJ4, iVarJ3, iMin, 8);
                    } else if (z16) {
                        eVar.e(iVarJ4, iVarJ3, iMin, 5);
                        eVar.g(iVarJ4, iVarJ3, iMin, 8);
                    } else {
                        eVar.e(iVarJ4, iVarJ3, iMin, 5);
                        eVar.g(iVarJ4, iVarJ3, iMin, 8);
                    }
                } else if (i17 == 2) {
                    constraintAnchor$Type = ConstraintAnchor$Type.TOP;
                    constraintAnchor$Type2 = dVar.c;
                    if (constraintAnchor$Type2 != constraintAnchor$Type) {
                        iVarJ = eVar.j(this.K.h(constraintAnchor$Type));
                        iVarJ2 = eVar.j(this.K.h(ConstraintAnchor$Type.BOTTOM));
                    } else {
                        iVarJ = eVar.j(this.K.h(constraintAnchor$Type));
                        iVarJ2 = eVar.j(this.K.h(ConstraintAnchor$Type.BOTTOM));
                    }
                    m.c cVarK3 = eVar.k();
                    cVarK3.d.f(iVarJ4, -1.0f);
                    cVarK3.d.f(iVarJ3, 1.0f);
                    cVarK3.d.f(iVarJ2, f10);
                    cVarK3.d.f(iVarJ, -f10);
                    eVar.c(cVarK3);
                    i19 = i34;
                    z20 = false;
                } else {
                    i37 = i37 == true ? 1 : 0;
                    i19 = i34;
                    z13 = true;
                }
            }
            if (!z19) {
                i20 = 8;
                c = 1;
                c4 = 2;
            } else {
                if (!z16) {
                    if (zF) {
                        if (!zF) {
                            iVar3 = iVarJ6;
                            i21 = 5;
                            if (zF) {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            } else {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            }
                        } else {
                            iVar3 = iVarJ6;
                            i21 = 5;
                            if (zF) {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            } else {
                                i26 = i21;
                                iVar4 = iVar3;
                                iVarJ4 = iVarJ4;
                                z13 = z13;
                            }
                        }
                    } else if (!zF) {
                        iVar3 = iVarJ6;
                        i21 = 5;
                        if (zF) {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        } else {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        }
                    } else {
                        iVar3 = iVarJ6;
                        i21 = 5;
                        if (zF) {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        } else {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        }
                    }
                    if (!z11) {
                        i27 = i17;
                        return;
                    }
                    if (z13) {
                        if (dVar2.d != null) {
                            iC2 = dVar2.c();
                        } else {
                            iC2 = 0;
                        }
                        if (iVar4 != iVar2) {
                            eVar.f(iVar2, iVarJ4, iC2, i26);
                            return;
                        }
                        return;
                    }
                    return;
                }
                c4 = 2;
                i20 = 8;
                c = 1;
            }
            if (i37 >= c4) {
            }
        }
        if (z14) {
            eVar.e(iVarJ4, iVarJ3, 0, 3);
            if (i11 > 0) {
                eVar.f(iVarJ4, iVarJ3, i11, i18);
            }
            if (i12 < Integer.MAX_VALUE) {
                eVar.g(iVarJ4, iVarJ3, i12, i18);
            }
        } else {
            eVar.e(iVarJ4, iVarJ3, iMin, i18);
        }
        z13 = z13;
        i37 = i37 == true ? 1 : 0;
        i19 = i34;
        if (!z19) {
            i20 = 8;
            c = 1;
            c4 = 2;
        } else {
            if (!z16) {
                if (zF) {
                    if (!zF) {
                        iVar3 = iVarJ6;
                        i21 = 5;
                        if (zF) {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        } else {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        }
                    } else {
                        iVar3 = iVarJ6;
                        i21 = 5;
                        if (zF) {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        } else {
                            i26 = i21;
                            iVar4 = iVar3;
                            iVarJ4 = iVarJ4;
                            z13 = z13;
                        }
                    }
                } else if (!zF) {
                    iVar3 = iVarJ6;
                    i21 = 5;
                    if (zF) {
                        i26 = i21;
                        iVar4 = iVar3;
                        iVarJ4 = iVarJ4;
                        z13 = z13;
                    } else {
                        i26 = i21;
                        iVar4 = iVar3;
                        iVarJ4 = iVarJ4;
                        z13 = z13;
                    }
                } else {
                    iVar3 = iVarJ6;
                    i21 = 5;
                    if (zF) {
                        i26 = i21;
                        iVar4 = iVar3;
                        iVarJ4 = iVarJ4;
                        z13 = z13;
                    } else {
                        i26 = i21;
                        iVar4 = iVar3;
                        iVarJ4 = iVarJ4;
                        z13 = z13;
                    }
                }
                if (!z11) {
                    i27 = i17;
                    return;
                }
                if (z13) {
                    if (dVar2.d != null) {
                        iC2 = dVar2.c();
                    } else {
                        iC2 = 0;
                    }
                    if (iVar4 != iVar2) {
                        eVar.f(iVar2, iVarJ4, iC2, i26);
                        return;
                    }
                    return;
                }
                return;
            }
            c4 = 2;
            i20 = 8;
            c = 1;
        }
        if (i37 >= c4) {
        }
    }

    public final void d(ConstraintAnchor$Type constraintAnchor$Type, f fVar, ConstraintAnchor$Type constraintAnchor$Type2, int i9) {
        ConstraintAnchor$Type constraintAnchor$Type3;
        ConstraintAnchor$Type constraintAnchor$Type4;
        boolean z10;
        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.CENTER;
        if (constraintAnchor$Type == constraintAnchor$Type5) {
            if (constraintAnchor$Type2 != constraintAnchor$Type5) {
                ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.LEFT;
                if (constraintAnchor$Type2 == constraintAnchor$Type6 || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT) {
                    d(constraintAnchor$Type6, fVar, constraintAnchor$Type2, 0);
                    d(ConstraintAnchor$Type.RIGHT, fVar, constraintAnchor$Type2, 0);
                    h(constraintAnchor$Type5).a(fVar.h(constraintAnchor$Type2), 0);
                    return;
                }
                ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.TOP;
                if (constraintAnchor$Type2 == constraintAnchor$Type7 || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM) {
                    d(constraintAnchor$Type7, fVar, constraintAnchor$Type2, 0);
                    d(ConstraintAnchor$Type.BOTTOM, fVar, constraintAnchor$Type2, 0);
                    h(constraintAnchor$Type5).a(fVar.h(constraintAnchor$Type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.LEFT;
            d dVarH = h(constraintAnchor$Type8);
            ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.RIGHT;
            d dVarH2 = h(constraintAnchor$Type9);
            ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.TOP;
            d dVarH3 = h(constraintAnchor$Type10);
            ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.BOTTOM;
            d dVarH4 = h(constraintAnchor$Type11);
            boolean z11 = true;
            if ((dVarH == null || !dVarH.f()) && (dVarH2 == null || !dVarH2.f())) {
                d(constraintAnchor$Type8, fVar, constraintAnchor$Type8, 0);
                d(constraintAnchor$Type9, fVar, constraintAnchor$Type9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((dVarH3 == null || !dVarH3.f()) && (dVarH4 == null || !dVarH4.f())) {
                d(constraintAnchor$Type10, fVar, constraintAnchor$Type10, 0);
                d(constraintAnchor$Type11, fVar, constraintAnchor$Type11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                h(constraintAnchor$Type5).a(fVar.h(constraintAnchor$Type5), 0);
                return;
            }
            if (z10) {
                ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.CENTER_X;
                h(constraintAnchor$Type12).a(fVar.h(constraintAnchor$Type12), 0);
                return;
            } else {
                if (z11) {
                    ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.CENTER_Y;
                    h(constraintAnchor$Type13).a(fVar.h(constraintAnchor$Type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.CENTER_X;
        if (constraintAnchor$Type == constraintAnchor$Type14 && (constraintAnchor$Type2 == (constraintAnchor$Type4 = ConstraintAnchor$Type.LEFT) || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT)) {
            d dVarH5 = h(constraintAnchor$Type4);
            d dVarH6 = fVar.h(constraintAnchor$Type2);
            d dVarH7 = h(ConstraintAnchor$Type.RIGHT);
            dVarH5.a(dVarH6, 0);
            dVarH7.a(dVarH6, 0);
            h(constraintAnchor$Type14).a(dVarH6, 0);
            return;
        }
        ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.CENTER_Y;
        if (constraintAnchor$Type == constraintAnchor$Type15 && (constraintAnchor$Type2 == (constraintAnchor$Type3 = ConstraintAnchor$Type.TOP) || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM)) {
            d dVarH8 = fVar.h(constraintAnchor$Type2);
            h(constraintAnchor$Type3).a(dVarH8, 0);
            h(ConstraintAnchor$Type.BOTTOM).a(dVarH8, 0);
            h(constraintAnchor$Type15).a(dVarH8, 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type14 && constraintAnchor$Type2 == constraintAnchor$Type14) {
            ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.LEFT;
            h(constraintAnchor$Type16).a(fVar.h(constraintAnchor$Type16), 0);
            ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.RIGHT;
            h(constraintAnchor$Type17).a(fVar.h(constraintAnchor$Type17), 0);
            h(constraintAnchor$Type14).a(fVar.h(constraintAnchor$Type2), 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type15 && constraintAnchor$Type2 == constraintAnchor$Type15) {
            ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.TOP;
            h(constraintAnchor$Type18).a(fVar.h(constraintAnchor$Type18), 0);
            ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.BOTTOM;
            h(constraintAnchor$Type19).a(fVar.h(constraintAnchor$Type19), 0);
            h(constraintAnchor$Type15).a(fVar.h(constraintAnchor$Type2), 0);
            return;
        }
        d dVarH9 = h(constraintAnchor$Type);
        d dVarH10 = fVar.h(constraintAnchor$Type2);
        if (dVarH9.g(dVarH10)) {
            ConstraintAnchor$Type constraintAnchor$Type20 = ConstraintAnchor$Type.BASELINE;
            if (constraintAnchor$Type == constraintAnchor$Type20) {
                d dVarH11 = h(ConstraintAnchor$Type.TOP);
                d dVarH12 = h(ConstraintAnchor$Type.BOTTOM);
                if (dVarH11 != null) {
                    dVarH11.h();
                }
                if (dVarH12 != null) {
                    dVarH12.h();
                }
                i9 = 0;
            } else if (constraintAnchor$Type == ConstraintAnchor$Type.TOP || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM) {
                d dVarH13 = h(constraintAnchor$Type20);
                if (dVarH13 != null) {
                    dVarH13.h();
                }
                d dVarH14 = h(constraintAnchor$Type5);
                if (dVarH14.d != dVarH10) {
                    dVarH14.h();
                }
                d dVarD = h(constraintAnchor$Type).d();
                d dVarH15 = h(constraintAnchor$Type15);
                if (dVarH15.f()) {
                    dVarD.h();
                    dVarH15.h();
                }
            } else if (constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT) {
                d dVarH16 = h(constraintAnchor$Type5);
                if (dVarH16.d != dVarH10) {
                    dVarH16.h();
                }
                d dVarD2 = h(constraintAnchor$Type).d();
                d dVarH17 = h(constraintAnchor$Type14);
                if (dVarH17.f()) {
                    dVarD2.h();
                    dVarH17.h();
                }
            }
            dVarH9.a(dVarH10, i9);
        }
    }

    public final void e(d dVar, d dVar2, int i9) {
        if (dVar.f11686b == this) {
            d(dVar.c, dVar2.f11686b, dVar2.c, i9);
        }
    }

    public void f(f fVar, HashMap map) {
        this.f11702h = fVar.f11702h;
        this.f11703i = fVar.f11703i;
        this.f11704j = fVar.f11704j;
        this.f11705k = fVar.f11705k;
        int[] iArr = fVar.f11706l;
        int i9 = iArr[0];
        int[] iArr2 = this.f11706l;
        iArr2[0] = i9;
        iArr2[1] = iArr[1];
        this.f11707m = fVar.f11707m;
        this.f11708n = fVar.f11708n;
        this.f11710p = fVar.f11710p;
        this.f11711q = fVar.f11711q;
        this.f11712r = fVar.f11712r;
        this.f11713s = fVar.f11713s;
        this.f11714t = fVar.f11714t;
        int[] iArr3 = fVar.f11715u;
        this.f11715u = Arrays.copyOf(iArr3, iArr3.length);
        this.f11716v = fVar.f11716v;
        this.f11717w = fVar.f11717w;
        this.x = fVar.x;
        this.f11718y.h();
        this.f11719z.h();
        this.A.h();
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.J = (ConstraintWidget$DimensionBehaviour[]) Arrays.copyOf(this.J, 2);
        this.K = this.K == null ? null : (f) map.get(fVar.K);
        this.L = fVar.L;
        this.M = fVar.M;
        this.N = fVar.N;
        this.O = fVar.O;
        this.P = fVar.P;
        this.Q = fVar.Q;
        this.R = fVar.R;
        this.S = fVar.S;
        this.T = fVar.T;
        this.U = fVar.U;
        this.V = fVar.V;
        this.W = fVar.W;
        this.X = fVar.X;
        this.Y = fVar.Y;
        this.Z = fVar.Z;
        this.f11693a0 = fVar.f11693a0;
        float[] fArr = fVar.f11695b0;
        float f3 = fArr[0];
        float[] fArr2 = this.f11695b0;
        fArr2[0] = f3;
        fArr2[1] = fArr[1];
        f[] fVarArr = fVar.f11696c0;
        f fVar2 = fVarArr[0];
        f[] fVarArr2 = this.f11696c0;
        fVarArr2[0] = fVar2;
        fVarArr2[1] = fVarArr[1];
        f[] fVarArr3 = fVar.d0;
        f fVar3 = fVarArr3[0];
        f[] fVarArr4 = this.d0;
        fVarArr4[0] = fVar3;
        fVarArr4[1] = fVarArr3[1];
        f fVar4 = fVar.f11698e0;
        this.f11698e0 = fVar4 == null ? null : (f) map.get(fVar4);
        f fVar5 = fVar.f11700f0;
        this.f11700f0 = fVar5 != null ? (f) map.get(fVar5) : null;
    }

    public final void g(m.e eVar) {
        eVar.j(this.f11718y);
        eVar.j(this.f11719z);
        eVar.j(this.A);
        eVar.j(this.B);
        if (this.R > 0) {
            eVar.j(this.C);
        }
    }

    public d h(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (e.f11690a[constraintAnchor$Type.ordinal()]) {
            case 1:
                return this.f11718y;
            case 2:
                return this.f11719z;
            case 3:
                return this.A;
            case 4:
                return this.B;
            case 5:
                return this.C;
            case 6:
                return this.F;
            case 7:
                return this.D;
            case 8:
                return this.E;
            case 9:
                return null;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final ConstraintWidget$DimensionBehaviour i(int i9) {
        if (i9 == 0) {
            return this.J[0];
        }
        if (i9 == 1) {
            return this.J[1];
        }
        return null;
    }

    public final int j() {
        if (this.X == 8) {
            return 0;
        }
        return this.M;
    }

    public final f k(int i9) {
        d dVar;
        d dVar2;
        if (i9 != 0) {
            if (i9 == 1 && (dVar2 = (dVar = this.B).d) != null && dVar2.d == dVar) {
                return dVar2.f11686b;
            }
            return null;
        }
        d dVar3 = this.A;
        d dVar4 = dVar3.d;
        if (dVar4 == null || dVar4.d != dVar3) {
            return null;
        }
        return dVar4.f11686b;
    }

    public final f l(int i9) {
        d dVar;
        d dVar2;
        if (i9 != 0) {
            if (i9 == 1 && (dVar2 = (dVar = this.f11719z).d) != null && dVar2.d == dVar) {
                return dVar2.f11686b;
            }
            return null;
        }
        d dVar3 = this.f11718y;
        d dVar4 = dVar3.d;
        if (dVar4 == null || dVar4.d != dVar3) {
            return null;
        }
        return dVar4.f11686b;
    }

    public final int m() {
        if (this.X == 8) {
            return 0;
        }
        return this.L;
    }

    public final int n() {
        f fVar = this.K;
        return (fVar == null || !(fVar instanceof g)) ? this.P : ((g) fVar).m0 + this.P;
    }

    public final int o() {
        f fVar = this.K;
        return (fVar == null || !(fVar instanceof g)) ? this.Q : ((g) fVar).f11726n0 + this.Q;
    }

    public final void p(ConstraintAnchor$Type constraintAnchor$Type, f fVar, ConstraintAnchor$Type constraintAnchor$Type2, int i9, int i10) {
        h(constraintAnchor$Type).b(fVar.h(constraintAnchor$Type2), i9, i10, true);
    }

    public final boolean q(int i9) {
        d dVar;
        d dVar2;
        int i10 = i9 * 2;
        d[] dVarArr = this.G;
        d dVar3 = dVarArr[i10];
        d dVar4 = dVar3.d;
        return (dVar4 == null || dVar4.d == dVar3 || (dVar2 = (dVar = dVarArr[i10 + 1]).d) == null || dVar2.d != dVar) ? false : true;
    }

    public final boolean r() {
        d dVar = this.f11718y;
        d dVar2 = dVar.d;
        if (dVar2 != null && dVar2.d == dVar) {
            return true;
        }
        d dVar3 = this.A;
        d dVar4 = dVar3.d;
        return dVar4 != null && dVar4.d == dVar3;
    }

    public final boolean s() {
        d dVar = this.f11719z;
        d dVar2 = dVar.d;
        if (dVar2 != null && dVar2.d == dVar) {
            return true;
        }
        d dVar3 = this.B;
        d dVar4 = dVar3.d;
        return dVar4 != null && dVar4.d == dVar3;
    }

    public void t() {
        this.f11718y.h();
        this.f11719z.h();
        this.A.h();
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.K = null;
        this.f11716v = 0.0f;
        this.L = 0;
        this.M = 0;
        this.N = 0.0f;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0.5f;
        this.V = 0.5f;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour;
        constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour;
        this.W = null;
        this.X = 0;
        this.Z = 0;
        this.f11693a0 = 0;
        float[] fArr = this.f11695b0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f11702h = -1;
        this.f11703i = -1;
        int[] iArr = this.f11715u;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f11704j = 0;
        this.f11705k = 0;
        this.f11709o = 1.0f;
        this.f11712r = 1.0f;
        this.f11708n = CborTagType.MAX_VALUE;
        this.f11711q = CborTagType.MAX_VALUE;
        this.f11707m = 0;
        this.f11710p = 0;
        this.f11713s = -1;
        this.f11714t = 1.0f;
        boolean[] zArr = this.f11699f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.I;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public String toString() {
        StringBuilder sbS = androidx.view.e.s("");
        sbS.append(this.Y != null ? androidx.view.e.p(new StringBuilder("id: "), this.Y, " ") : "");
        sbS.append("(");
        sbS.append(this.P);
        sbS.append(", ");
        sbS.append(this.Q);
        sbS.append(") - (");
        sbS.append(this.L);
        sbS.append(" x ");
        return dc.a.h(sbS, this.M, ")");
    }

    public final void u() {
        f fVar = this.K;
        if (fVar != null && (fVar instanceof g)) {
            ((g) fVar).getClass();
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((d) arrayList.get(i9)).h();
        }
    }

    public void v(jc.i iVar) {
        this.f11718y.i();
        this.f11719z.i();
        this.A.i();
        this.B.i();
        this.C.i();
        this.F.i();
        this.D.i();
        this.E.i();
    }

    public final void w(int i9) {
        this.M = i9;
        int i10 = this.T;
        if (i9 < i10) {
            this.M = i10;
        }
    }

    public final void x(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.J[0] = constraintWidget$DimensionBehaviour;
    }

    public final void y(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.J[1] = constraintWidget$DimensionBehaviour;
    }

    public final void z(int i9) {
        this.L = i9;
        int i10 = this.S;
        if (i9 < i10) {
            this.L = i10;
        }
    }
}
