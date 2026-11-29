package p;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public int A;
    public float B;
    public int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final c J;
    public final c K;
    public final c L;
    public final c M;
    public final c N;
    public final c O;
    public final c P;
    public final c Q;
    public final c[] R;
    public final ArrayList S;
    public final boolean[] T;
    public d[] U;
    public e V;
    public int W;
    public int X;
    public float Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f8022a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.c f8023b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f8024b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q.c f8025c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f8026c0;
    public int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f8028e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f8030f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f8032g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f8034h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f8036i0;
    public String j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f8037j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8038k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f8039k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8040l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f8041l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8042m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f8043m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8044n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final float[] f8045n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8046o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final e[] f8047o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8048p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final e[] f8049p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8050q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public e f8051q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8052r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public e f8053r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8054s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f8055s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f8056t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f8057t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8059v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f8060w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8061x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8062y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f8063z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8021a = false;
    public q.k d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.m f8027e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f8029f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8031g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8033h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8035i = -1;

    public e() {
        new HashMap();
        this.f8038k = false;
        this.f8040l = false;
        this.f8042m = false;
        this.f8044n = false;
        this.f8046o = -1;
        this.f8048p = -1;
        this.f8050q = 0;
        this.f8052r = 0;
        this.f8054s = 0;
        this.f8056t = new int[2];
        this.f8058u = 0;
        this.f8059v = 0;
        this.f8060w = 1.0f;
        this.f8061x = 0;
        this.f8062y = 0;
        this.f8063z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        c cVar = new c(this, 2);
        this.J = cVar;
        c cVar2 = new c(this, 3);
        this.K = cVar2;
        c cVar3 = new c(this, 4);
        this.L = cVar3;
        c cVar4 = new c(this, 5);
        this.M = cVar4;
        c cVar5 = new c(this, 6);
        this.N = cVar5;
        c cVar6 = new c(this, 8);
        this.O = cVar6;
        c cVar7 = new c(this, 9);
        this.P = cVar7;
        c cVar8 = new c(this, 7);
        this.Q = cVar8;
        this.R = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar8};
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        this.T = new boolean[2];
        d dVar = d.f8017a;
        this.U = new d[]{dVar, dVar};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.f8022a0 = 0;
        this.f8024b0 = 0;
        this.f8026c0 = 0;
        this.f8030f0 = 0.5f;
        this.f8032g0 = 0.5f;
        this.f8036i0 = 0;
        this.f8037j0 = false;
        this.f8039k0 = null;
        this.f8041l0 = 0;
        this.f8043m0 = 0;
        this.f8045n0 = new float[]{-1.0f, -1.0f};
        this.f8047o0 = new e[]{null, null};
        this.f8049p0 = new e[]{null, null};
        this.f8051q0 = null;
        this.f8053r0 = null;
        this.f8055s0 = -1;
        this.f8057t0 = -1;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        arrayList.add(cVar4);
        arrayList.add(cVar6);
        arrayList.add(cVar7);
        arrayList.add(cVar8);
        arrayList.add(cVar5);
    }

    public static void H(StringBuilder sb, int i7, int i10, String str) {
        if (i7 == i10) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i7);
        sb.append(",\n");
    }

    public static void I(StringBuilder sb, String str, float f2, float f10) {
        if (f2 == f10) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f2);
        sb.append(",\n");
    }

    public static void p(StringBuilder sb, String str, int i7, int i10, int i11, int i12, int i13, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        H(sb, i7, 0, "      size");
        H(sb, i10, 0, "      min");
        H(sb, i11, Integer.MAX_VALUE, "      max");
        H(sb, i12, 0, "      matchMin");
        H(sb, i13, 0, "      matchDef");
        I(sb, "      matchPercent", f2, 1.0f);
        sb.append("    },\n");
    }

    public static void q(StringBuilder sb, String str, c cVar) {
        if (cVar.f8013f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(cVar.f8013f);
        sb.append("'");
        if (cVar.f8015h != Integer.MIN_VALUE || cVar.f8014g != 0) {
            sb.append(",");
            sb.append(cVar.f8014g);
            if (cVar.f8015h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(cVar.f8015h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A() {
        return this.f8031g && this.f8036i0 != 8;
    }

    public boolean B() {
        if (this.f8038k) {
            return true;
        }
        return this.J.f8011c && this.L.f8011c;
    }

    public boolean C() {
        if (this.f8040l) {
            return true;
        }
        return this.K.f8011c && this.M.f8011c;
    }

    public void D() {
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.V = null;
        this.D = 0.0f;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.f8022a0 = 0;
        this.f8024b0 = 0;
        this.f8026c0 = 0;
        this.d0 = 0;
        this.f8028e0 = 0;
        this.f8030f0 = 0.5f;
        this.f8032g0 = 0.5f;
        d[] dVarArr = this.U;
        d dVar = d.f8017a;
        dVarArr[0] = dVar;
        dVarArr[1] = dVar;
        this.f8034h0 = null;
        this.f8036i0 = 0;
        this.f8041l0 = 0;
        this.f8043m0 = 0;
        float[] fArr = this.f8045n0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f8046o = -1;
        this.f8048p = -1;
        int[] iArr = this.C;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f8052r = 0;
        this.f8054s = 0;
        this.f8060w = 1.0f;
        this.f8063z = 1.0f;
        this.f8059v = Integer.MAX_VALUE;
        this.f8062y = Integer.MAX_VALUE;
        this.f8058u = 0;
        this.f8061x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f8029f;
        zArr[0] = true;
        zArr[1] = true;
        this.G = false;
        boolean[] zArr2 = this.T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f8031g = true;
        int[] iArr2 = this.f8056t;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f8033h = -1;
        this.f8035i = -1;
    }

    public final void E() {
        e eVar = this.V;
        if (eVar != null && (eVar instanceof f)) {
            ((f) eVar).getClass();
        }
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((c) arrayList.get(i7)).j();
        }
    }

    public final void F() {
        this.f8038k = false;
        this.f8040l = false;
        this.f8042m = false;
        this.f8044n = false;
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            c cVar = (c) arrayList.get(i7);
            cVar.f8011c = false;
            cVar.f8010b = 0;
        }
    }

    public void G(t8.a aVar) {
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.Q.k();
        this.O.k();
        this.P.k();
    }

    public final void J(int i7) {
        this.f8026c0 = i7;
        this.E = i7 > 0;
    }

    public final void K(int i7, int i10) {
        if (this.f8038k) {
            return;
        }
        this.J.l(i7);
        this.L.l(i10);
        this.f8022a0 = i7;
        this.W = i10 - i7;
        this.f8038k = true;
    }

    public final void L(int i7, int i10) {
        if (this.f8040l) {
            return;
        }
        this.K.l(i7);
        this.M.l(i10);
        this.f8024b0 = i7;
        this.X = i10 - i7;
        if (this.E) {
            this.N.l(i7 + this.f8026c0);
        }
        this.f8040l = true;
    }

    public final void M(int i7) {
        this.X = i7;
        int i10 = this.f8028e0;
        if (i7 < i10) {
            this.X = i10;
        }
    }

    public final void N(d dVar) {
        this.U[0] = dVar;
    }

    public final void O(d dVar) {
        this.U[1] = dVar;
    }

    public final void P(int i7) {
        this.W = i7;
        int i10 = this.d0;
        if (i7 < i10) {
            this.W = i10;
        }
    }

    public void Q(boolean z10, boolean z11) {
        int i7;
        int i10;
        q.k kVar = this.d;
        boolean z12 = z10 & kVar.f8355g;
        q.m mVar = this.f8027e;
        boolean z13 = z11 & mVar.f8355g;
        int i11 = kVar.f8356h.f8333g;
        int i12 = mVar.f8356h.f8333g;
        int i13 = kVar.f8357i.f8333g;
        int i14 = mVar.f8357i.f8333g;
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
            this.f8022a0 = i11;
        }
        if (z13) {
            this.f8024b0 = i12;
        }
        if (this.f8036i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        d dVar = d.f8017a;
        if (z12) {
            if (this.U[0] == dVar && i16 < (i10 = this.W)) {
                i16 = i10;
            }
            this.W = i16;
            int i18 = this.d0;
            if (i16 < i18) {
                this.W = i18;
            }
        }
        if (z13) {
            if (this.U[1] == dVar && i17 < (i7 = this.X)) {
                i17 = i7;
            }
            this.X = i17;
            int i19 = this.f8028e0;
            if (i17 < i19) {
                this.X = i19;
            }
        }
    }

    public void R(n.c cVar, boolean z10) {
        int i7;
        int i10;
        q.m mVar;
        q.k kVar;
        c cVar2 = this.J;
        cVar.getClass();
        int iN = n.c.n(cVar2);
        int iN2 = n.c.n(this.K);
        int iN3 = n.c.n(this.L);
        int iN4 = n.c.n(this.M);
        if (z10 && (kVar = this.d) != null) {
            q.f fVar = kVar.f8356h;
            if (fVar.j) {
                q.f fVar2 = kVar.f8357i;
                if (fVar2.j) {
                    iN = fVar.f8333g;
                    iN3 = fVar2.f8333g;
                }
            }
        }
        if (z10 && (mVar = this.f8027e) != null) {
            q.f fVar3 = mVar.f8356h;
            if (fVar3.j) {
                q.f fVar4 = mVar.f8357i;
                if (fVar4.j) {
                    iN2 = fVar3.f8333g;
                    iN4 = fVar4.f8333g;
                }
            }
        }
        int i11 = iN4 - iN2;
        if (iN3 - iN < 0 || i11 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i12 = iN3 - iN;
        int i13 = iN4 - iN2;
        this.f8022a0 = iN;
        this.f8024b0 = iN2;
        if (this.f8036i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        d[] dVarArr = this.U;
        d dVar = dVarArr[0];
        d dVar2 = d.f8017a;
        if (dVar == dVar2 && i12 < (i10 = this.W)) {
            i12 = i10;
        }
        if (dVarArr[1] == dVar2 && i13 < (i7 = this.X)) {
            i13 = i7;
        }
        this.W = i12;
        this.X = i13;
        int i14 = this.f8028e0;
        if (i13 < i14) {
            this.X = i14;
        }
        int i15 = this.d0;
        if (i12 < i15) {
            this.W = i15;
        }
        int i16 = this.f8059v;
        d dVar3 = d.f8019c;
        if (i16 > 0 && dVar == dVar3) {
            this.W = Math.min(this.W, i16);
        }
        int i17 = this.f8062y;
        if (i17 > 0 && this.U[1] == dVar3) {
            this.X = Math.min(this.X, i17);
        }
        int i18 = this.W;
        if (i12 != i18) {
            this.f8033h = i18;
        }
        int i19 = this.X;
        if (i13 != i19) {
            this.f8035i = i19;
        }
    }

    public final void a(f fVar, n.c cVar, HashSet hashSet, int i7, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            k.b(fVar, cVar, this);
            hashSet.remove(this);
            b(cVar, fVar.X(64));
        }
        if (i7 == 0) {
            HashSet hashSet2 = this.J.f8009a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).d.a(fVar, cVar, hashSet, i7, true);
                }
            }
            HashSet hashSet3 = this.L.f8009a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((c) it2.next()).d.a(fVar, cVar, hashSet, i7, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.K.f8009a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((c) it3.next()).d.a(fVar, cVar, hashSet, i7, true);
            }
        }
        HashSet hashSet5 = this.M.f8009a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((c) it4.next()).d.a(fVar, cVar, hashSet, i7, true);
            }
        }
        HashSet hashSet6 = this.N.f8009a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((c) it5.next()).d.a(fVar, cVar, hashSet, i7, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0210  */
    /* JADX WARN: Code duplicated, block: B:128:0x0218  */
    /* JADX WARN: Code duplicated, block: B:131:0x0221  */
    /* JADX WARN: Code duplicated, block: B:133:0x0227  */
    /* JADX WARN: Code duplicated, block: B:134:0x0232  */
    /* JADX WARN: Code duplicated, block: B:137:0x023e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0247  */
    /* JADX WARN: Code duplicated, block: B:148:0x026d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0293  */
    /* JADX WARN: Code duplicated, block: B:164:0x029e  */
    /* JADX WARN: Code duplicated, block: B:167:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:190:0x0302  */
    /* JADX WARN: Code duplicated, block: B:254:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:256:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:265:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:267:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:269:0x03de  */
    /* JADX WARN: Code duplicated, block: B:272:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:276:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:280:0x040f  */
    /* JADX WARN: Code duplicated, block: B:282:0x0414 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x041a  */
    /* JADX WARN: Code duplicated, block: B:288:0x0420  */
    /* JADX WARN: Code duplicated, block: B:292:0x042a  */
    /* JADX WARN: Code duplicated, block: B:295:0x0434  */
    /* JADX WARN: Code duplicated, block: B:298:0x043a  */
    /* JADX WARN: Code duplicated, block: B:300:0x043d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0456  */
    /* JADX WARN: Code duplicated, block: B:322:0x049d  */
    /* JADX WARN: Code duplicated, block: B:337:0x054b  */
    /* JADX WARN: Code duplicated, block: B:353:0x059c  */
    /* JADX WARN: Code duplicated, block: B:356:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:357:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:360:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:397:0x0670  */
    /* JADX WARN: Code duplicated, block: B:399:0x0676  */
    /* JADX WARN: Code duplicated, block: B:401:0x067d  */
    /* JADX WARN: Code duplicated, block: B:402:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:405:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x012b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0135  */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x0170  */
    /* JADX WARN: Code duplicated, block: B:92:0x017b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r37v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r4v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r60v0, types: [p.e] */
    /* JADX WARN: Type inference failed for: r9v12, types: [boolean] */
    public void b(n.c cVar, boolean z10) {
        int i7;
        int i10;
        int i11;
        int i12;
        int i13;
        ?? r19;
        int i14;
        boolean z11;
        HashSet hashSet;
        e eVar;
        f fVar;
        WeakReference weakReference;
        WeakReference weakReference2;
        e eVar2;
        f fVar2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr;
        c cVar2;
        boolean[] zArr2;
        boolean z12;
        ?? r12;
        int i15;
        int i16;
        int i17;
        boolean z13;
        int i18;
        int i19;
        d dVar;
        d dVar2;
        boolean z14;
        d dVar3;
        boolean z15;
        int i20;
        float f2;
        int i21;
        int i22;
        n.g gVar;
        n.g gVar2;
        int i23;
        int i24;
        boolean z16;
        int i25;
        boolean z17;
        boolean z18;
        c cVar3;
        boolean z19;
        n.g gVar3;
        n.g gVar4;
        int i26;
        ?? r20;
        d dVar4;
        boolean z20;
        ?? r5;
        boolean z21;
        ?? r110;
        n.g gVar5;
        n.g gVar6;
        n.g gVar7;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        ?? r27;
        q.m mVar;
        q.k kVar;
        int i32;
        int i33;
        int i34;
        ?? Y;
        boolean z22;
        q.k kVar2;
        q.m mVar2;
        boolean z23;
        n.c cVar4 = cVar;
        c cVar5 = this.J;
        n.g gVarK = cVar4.k(cVar5);
        c cVar6 = this.L;
        n.g gVarK2 = cVar4.k(cVar6);
        c cVar7 = this.K;
        n.g gVarK3 = cVar4.k(cVar7);
        c cVar8 = this.M;
        n.g gVarK4 = cVar4.k(cVar8);
        c cVar9 = this.N;
        n.g gVarK5 = cVar4.k(cVar9);
        e eVar3 = this.V;
        d dVar5 = d.f8018b;
        if (eVar3 != null) {
            d[] dVarArr = eVar3.U;
            i10 = 0;
            i12 = dVarArr[0] == dVar5 ? 1 : 0;
            int i35 = dVarArr[1] == dVar5 ? 1 : 0;
            int i36 = this.f8050q;
            if (i36 != 1) {
                i7 = 1;
                if (i36 == 2) {
                    i12 = 0;
                } else if (i36 != 3) {
                }
                i11 = i35;
            } else {
                i7 = 1;
                i11 = 0;
            }
            i13 = this.f8036i0;
            r19 = i11;
            boolean[] zArr3 = this.T;
            if (i13 != 8 && !this.f8037j0) {
                ArrayList arrayList = this.S;
                int size = arrayList.size();
                i14 = i12;
                int i37 = i10;
                while (true) {
                    if (i37 >= size) {
                        if (zArr3[i10] || zArr3[i7]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i38 = size;
                    HashSet hashSet2 = ((c) arrayList.get(i37)).f8009a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i37++;
                    size = i38;
                }
            } else {
                i14 = i12;
            }
            z11 = this.f8038k;
            if (z11 || this.f8040l) {
                if (z11) {
                    cVar4.d(gVarK, this.f8022a0);
                    cVar4.d(gVarK2, this.f8022a0 + this.W);
                    if (i14 != 0 && (eVar2 = this.V) != null) {
                        fVar2 = (f) eVar2;
                        weakReference3 = fVar2.L0;
                        if (weakReference3 != null || weakReference3.get() == null || cVar5.d() > ((c) fVar2.L0.get()).d()) {
                            fVar2.L0 = new WeakReference(cVar5);
                        }
                        weakReference4 = fVar2.N0;
                        if (weakReference4 != null || weakReference4.get() == null || cVar6.d() > ((c) fVar2.N0.get()).d()) {
                            fVar2.N0 = new WeakReference(cVar6);
                        }
                    }
                }
                if (this.f8040l) {
                    cVar4.d(gVarK3, this.f8024b0);
                    cVar4.d(gVarK4, this.f8024b0 + this.X);
                    hashSet = cVar9.f8009a;
                    if (hashSet != null && hashSet.size() > 0) {
                        cVar4.d(gVarK5, this.f8024b0 + this.f8026c0);
                    }
                    if (r19 != 0 && (eVar = this.V) != null) {
                        fVar = (f) eVar;
                        weakReference = fVar.K0;
                        if (weakReference != null || weakReference.get() == null || cVar7.d() > ((c) fVar.K0.get()).d()) {
                            fVar.K0 = new WeakReference(cVar7);
                        }
                        weakReference2 = fVar.M0;
                        if (weakReference2 != null || weakReference2.get() == null || cVar8.d() > ((c) fVar.M0.get()).d()) {
                            fVar.M0 = new WeakReference(cVar8);
                        }
                    }
                }
                if (this.f8038k && this.f8040l) {
                    ?? r13 = i10;
                    this.f8038k = r13;
                    this.f8040l = r13;
                    return;
                }
            }
            zArr = this.f8029f;
            if (z10 || (kVar2 = this.d) == null || (mVar2 = this.f8027e) == null) {
                cVar2 = cVar9;
                zArr2 = zArr;
            } else {
                cVar2 = cVar9;
                q.f fVar3 = kVar2.f8356h;
                zArr2 = zArr;
                if (fVar3.j && kVar2.f8357i.j && mVar2.f8356h.j && mVar2.f8357i.j) {
                    cVar4.d(gVarK, fVar3.f8333g);
                    cVar4.d(gVarK2, this.d.f8357i.f8333g);
                    cVar4.d(gVarK3, this.f8027e.f8356h.f8333g);
                    cVar4.d(gVarK4, this.f8027e.f8357i.f8333g);
                    cVar4.d(gVarK5, this.f8027e.f8343k.f8333g);
                    if (this.V == null) {
                        z23 = false;
                    } else {
                        if (i14 != 0 && zArr2[0] && !y()) {
                            cVar4.f(cVar4.k(this.V.L), gVarK2, 0, 8);
                        }
                        if (r19 == 0 || !zArr2[i7] || z()) {
                            z23 = false;
                        } else {
                            z23 = false;
                            cVar4.f(cVar4.k(this.V.M), gVarK4, 0, 8);
                        }
                    }
                    this.f8038k = z23;
                    this.f8040l = z23;
                    return;
                }
            }
            if (this.V != null) {
                if (x(0)) {
                    ((f) this.V).S(this, 0);
                    int i39 = i7;
                    i34 = i39 == true ? 1 : 0;
                    Y = i39;
                } else {
                    i34 = i7;
                    Y = y();
                }
                if (x(i34)) {
                    ((f) this.V).S(this, i34);
                    z22 = true;
                } else {
                    z22 = z();
                }
                if (Y != 0 && i14 != 0 && this.f8036i0 != 8 && cVar5.f8013f == null && cVar6.f8013f == null) {
                    cVar4.f(cVar4.k(this.V.L), gVarK2, 0, 1);
                }
                if (!z22 && r19 != 0 && this.f8036i0 != 8 && cVar7.f8013f == null && cVar8.f8013f == null && cVar2 == null) {
                    cVar4.f(cVar4.k(this.V.M), gVarK4, 0, 1);
                }
                z12 = z22;
                r12 = Y;
            } else {
                cVar5 = cVar5;
                z12 = false;
                r12 = 0;
            }
            i15 = this.W;
            i16 = this.d0;
            if (i15 >= i16) {
                i16 = i15;
            }
            i17 = this.X;
            z13 = z12;
            i18 = this.f8028e0;
            if (i17 < i18) {
                i19 = i18;
            } else {
                i19 = i17;
            }
            d[] dVarArr2 = this.U;
            dVar = dVarArr2[0];
            dVar2 = d.f8019c;
            if (dVar != dVar2) {
                z14 = true;
            } else {
                z14 = false;
            }
            dVar3 = dVarArr2[1];
            if (dVar3 != dVar2) {
                z15 = true;
            } else {
                z15 = false;
            }
            i20 = this.Z;
            this.A = i20;
            f2 = this.Y;
            this.B = f2;
            i21 = this.f8052r;
            i22 = this.f8054s;
            if (f2 > 0.0f) {
                gVar = gVarK4;
                if (this.f8036i0 != 8) {
                    if (dVar == dVar2 || i21 != 0) {
                        i23 = i21;
                    } else {
                        i23 = 3;
                    }
                    if (dVar3 == dVar2 || i22 != 0) {
                        i33 = i22;
                    } else {
                        i33 = 3;
                    }
                    if (dVar != dVar2 && dVar3 == dVar2) {
                        gVar2 = gVarK5;
                        if (i23 == 3 && i33 == 3) {
                            if (i20 == -1) {
                                if (z14 && !z15) {
                                    this.A = 0;
                                } else if (!z14 && z15) {
                                    this.A = 1;
                                    if (i20 == -1) {
                                        this.B = 1.0f / f2;
                                    }
                                }
                            }
                            if (this.A == 0 && (!cVar7.h() || !cVar8.h())) {
                                this.A = 1;
                            } else if (this.A == 1 && (!cVar5.h() || !cVar6.h())) {
                                this.A = 0;
                            }
                            if (this.A == -1 && (!cVar7.h() || !cVar8.h() || !cVar5.h() || !cVar6.h())) {
                                if (cVar7.h() && cVar8.h()) {
                                    this.A = 0;
                                } else if (cVar5.h() && cVar6.h()) {
                                    this.B = 1.0f / this.B;
                                    this.A = 1;
                                }
                            }
                            if (this.A == -1) {
                                int i40 = this.f8058u;
                                if (i40 > 0 && this.f8061x == 0) {
                                    this.A = 0;
                                } else if (i40 == 0 && this.f8061x > 0) {
                                    this.B = 1.0f / this.B;
                                    this.A = 1;
                                }
                            }
                        }
                        i14 = i14;
                        z16 = true;
                        i24 = i33;
                        int[] iArr = this.f8056t;
                        iArr[0] = i23;
                        iArr[1] = i24;
                        if (z16) {
                            int i41 = this.A;
                            i25 = -1;
                            boolean z24 = i41 != 0 || i41 == -1;
                            if (z16 || !((i32 = this.A) == 1 || i32 == i25)) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            if (this.U[0] == dVar5 || !(this instanceof f)) {
                                z18 = false;
                            } else {
                                z18 = true;
                            }
                            if (z18) {
                                i16 = 0;
                            }
                            cVar3 = this.Q;
                            z19 = !cVar3.h();
                            boolean z25 = zArr3[0];
                            boolean z26 = zArr3[1];
                            if (this.f8046o != 2 || this.f8038k) {
                                gVar3 = gVarK;
                                gVar4 = gVarK2;
                                i26 = i23;
                                r20 = r12;
                                dVar4 = dVar5;
                                z20 = z13;
                                r5 = i14;
                                z21 = z19;
                                r110 = r19;
                            } else {
                                if (z10 && (kVar = this.d) != null) {
                                    q.f fVar4 = kVar.f8356h;
                                    if (fVar4.j && kVar.f8357i.j) {
                                        if (z10) {
                                            cVar4.d(gVarK, fVar4.f8333g);
                                            cVar4.d(gVarK2, this.d.f8357i.f8333g);
                                            if (this.V != null && i14 != 0 && zArr2[0] && !y()) {
                                                cVar4.f(cVar4.k(this.V.L), gVarK2, 0, 8);
                                            }
                                        }
                                        gVar3 = gVarK;
                                        gVar4 = gVarK2;
                                        i26 = i23;
                                        r20 = r12;
                                        dVar4 = dVar5;
                                        z20 = z13;
                                        r5 = i14;
                                        z21 = z19;
                                        r110 = r19;
                                    }
                                }
                                e eVar4 = this.V;
                                n.g gVarK6 = eVar4 != null ? cVar4.k(eVar4.L) : null;
                                e eVar5 = this.V;
                                n.g gVarK7 = eVar5 != null ? cVar4.k(eVar5.J) : null;
                                boolean z27 = zArr2[0];
                                d[] dVarArr3 = this.U;
                                i26 = i23;
                                ?? r111 = r12;
                                boolean z28 = z19;
                                ?? r10 = i14;
                                gVar4 = gVarK2;
                                dVar4 = dVar5;
                                gVar3 = gVarK;
                                cVar4 = cVar;
                                d(cVar4, true, r10, r19, z27, gVarK7, gVarK6, dVarArr3[0], z18, this.J, this.L, this.f8022a0, i16, this.d0, this.C[0], this.f8030f0, z24, dVarArr3[1] == dVar2, r111, z13, z25, i26, i24, this.f8058u, this.f8059v, this.f8060w, z28);
                                z20 = z13;
                                r20 = r111 == true ? 1 : 0;
                                r110 = r19 == true ? 1 : 0;
                                r5 = r10;
                                z21 = z28;
                            }
                            if (z10 || (mVar = this.f8027e) == null) {
                                gVar5 = r33;
                                gVar6 = gVar;
                                gVar7 = gVar2;
                                i27 = 0;
                                i28 = 8;
                                i29 = 1;
                                i30 = 1;
                            } else {
                                q.f fVar5 = mVar.f8356h;
                                if (fVar5.j && mVar.f8357i.j) {
                                    int i42 = fVar5.f8333g;
                                    gVar5 = gVarK3;
                                    cVar4.d(gVar5, i42);
                                    gVar6 = gVar;
                                    cVar4.d(gVar6, this.f8027e.f8357i.f8333g);
                                    gVar7 = gVar2;
                                    cVar4.d(gVar7, this.f8027e.f8343k.f8333g);
                                    e eVar6 = this.V;
                                    if (eVar6 == null || z20 || r110 == 0) {
                                        i27 = 0;
                                        i28 = 8;
                                        i29 = 1;
                                    } else {
                                        i29 = 1;
                                        if (zArr2[1]) {
                                            i27 = 0;
                                            i28 = 8;
                                            cVar4.f(cVar4.k(eVar6.M), gVar6, 0, 8);
                                        } else {
                                            i27 = 0;
                                            i28 = 8;
                                        }
                                    }
                                    i30 = i27;
                                } else {
                                    gVar5 = r33;
                                    gVar6 = gVar;
                                    gVar7 = gVar2;
                                    i27 = 0;
                                    i28 = 8;
                                    i29 = 1;
                                    i30 = 1;
                                }
                            }
                            if (this.f8048p == 2) {
                                i31 = i27;
                            } else {
                                i31 = i30;
                            }
                            if (i31 == 0 && !this.f8040l) {
                                int i43 = (this.U[i29] == dVar4 && (this instanceof f)) ? i29 : i27;
                                int i44 = i43 != 0 ? i27 : i19;
                                e eVar7 = this.V;
                                n.g gVarK8 = eVar7 != null ? cVar4.k(eVar7.M) : null;
                                e eVar8 = this.V;
                                n.g gVarK9 = eVar8 != null ? cVar4.k(eVar8.K) : null;
                                int i45 = this.f8026c0;
                                if (i45 > 0 || this.f8036i0 == i28) {
                                    r27 = z21;
                                    c cVar10 = cVar2;
                                    if (cVar10.f8013f != null) {
                                        cVar4.e(gVar7, gVar5, i45, i28);
                                        cVar4.e(gVar7, cVar4.k(cVar10.f8013f), cVar10.e(), i28);
                                        if (r110 != 0) {
                                            cVar4.f(gVarK8, cVar4.k(cVar8), i27, 5);
                                        }
                                        r27 = i27;
                                    } else if (this.f8036i0 == i28) {
                                        cVar4.e(gVar7, gVar5, cVar10.e(), i28);
                                        r27 = z21;
                                    } else {
                                        cVar4.e(gVar7, gVar5, i45, i28);
                                        r27 = z21;
                                    }
                                }
                                r27 = z21;
                                boolean z29 = zArr2[i29];
                                d[] dVarArr4 = this.U;
                                int i46 = i27;
                                cVar4 = cVar;
                                d(cVar4, false, r110, r5, z29, gVarK9, gVarK8, dVarArr4[i29], i43, this.K, this.M, this.f8024b0, i44, this.f8028e0, this.C[i29], this.f8032g0, z17, dVarArr4[i46] == dVar2 ? 1 : i46, z20, r20, z26, i24, i26, this.f8061x, this.f8062y, this.f8063z, r27);
                            }
                            if (z16) {
                                if (this.A == 1) {
                                    float f10 = this.B;
                                    n.b bVarL = cVar4.l();
                                    bVarL.d.g(gVar6, -1.0f);
                                    bVarL.d.g(gVar5, 1.0f);
                                    bVarL.d.g(gVar4, f10);
                                    bVarL.d.g(gVar3, -f10);
                                    cVar4.c(bVarL);
                                } else {
                                    n.g gVar8 = gVar5;
                                    float f11 = this.B;
                                    n.b bVarL2 = cVar4.l();
                                    bVarL2.d.g(gVar4, -1.0f);
                                    bVarL2.d.g(gVar3, 1.0f);
                                    bVarL2.d.g(gVar6, f11);
                                    bVarL2.d.g(gVar8, -f11);
                                    cVar4.c(bVarL2);
                                }
                            }
                            if (cVar3.h()) {
                                e eVar9 = cVar3.f8013f.d;
                                float radians = (float) Math.toRadians(this.D + 90.0f);
                                int iE = cVar3.e();
                                n.g gVarK10 = cVar4.k(j(2));
                                n.g gVarK11 = cVar4.k(j(3));
                                n.g gVarK12 = cVar4.k(j(4));
                                n.g gVarK13 = cVar4.k(j(5));
                                n.g gVarK14 = cVar4.k(eVar9.j(2));
                                n.g gVarK15 = cVar4.k(eVar9.j(3));
                                n.g gVarK16 = cVar4.k(eVar9.j(4));
                                n.g gVarK17 = cVar4.k(eVar9.j(5));
                                n.b bVarL3 = cVar4.l();
                                double d = radians;
                                double dSin = Math.sin(d);
                                double d2 = iE;
                                bVarL3.d.g(gVarK15, 0.5f);
                                bVarL3.d.g(gVarK17, 0.5f);
                                bVarL3.d.g(gVarK11, -0.5f);
                                bVarL3.d.g(gVarK13, -0.5f);
                                bVarL3.f7174b = -((float) (dSin * d2));
                                cVar4.c(bVarL3);
                                n.b bVarL4 = cVar4.l();
                                float fCos = (float) (Math.cos(d) * d2);
                                bVarL4.d.g(gVarK14, 0.5f);
                                bVarL4.d.g(gVarK16, 0.5f);
                                bVarL4.d.g(gVarK10, -0.5f);
                                bVarL4.d.g(gVarK12, -0.5f);
                                bVarL4.f7174b = -fCos;
                                cVar4.c(bVarL4);
                            }
                            this.f8038k = false;
                            this.f8040l = false;
                        }
                        i25 = -1;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (this.U[0] == dVar5) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            i16 = 0;
                        }
                        cVar3 = this.Q;
                        z19 = !cVar3.h();
                        boolean z210 = zArr3[0];
                        boolean z211 = zArr3[1];
                        if (this.f8046o != 2) {
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            i26 = i23;
                            r20 = r12;
                            dVar4 = dVar5;
                            z20 = z13;
                            r5 = i14;
                            z21 = z19;
                            r110 = r19;
                        } else {
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            i26 = i23;
                            r20 = r12;
                            dVar4 = dVar5;
                            z20 = z13;
                            r5 = i14;
                            z21 = z19;
                            r110 = r19;
                        }
                        if (z10) {
                            gVar5 = r33;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i27 = 0;
                            i28 = 8;
                            i29 = 1;
                            i30 = 1;
                        } else {
                            gVar5 = r33;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i27 = 0;
                            i28 = 8;
                            i29 = 1;
                            i30 = 1;
                        }
                        if (this.f8048p == 2) {
                            i31 = i27;
                        } else {
                            i31 = i30;
                        }
                        if (i31 == 0) {
                        }
                        if (z16) {
                            if (this.A == 1) {
                                float f12 = this.B;
                                n.b bVarL5 = cVar4.l();
                                bVarL5.d.g(gVar6, -1.0f);
                                bVarL5.d.g(gVar5, 1.0f);
                                bVarL5.d.g(gVar4, f12);
                                bVarL5.d.g(gVar3, -f12);
                                cVar4.c(bVarL5);
                            } else {
                                n.g gVar9 = gVar5;
                                float f13 = this.B;
                                n.b bVarL6 = cVar4.l();
                                bVarL6.d.g(gVar4, -1.0f);
                                bVarL6.d.g(gVar3, 1.0f);
                                bVarL6.d.g(gVar6, f13);
                                bVarL6.d.g(gVar9, -f13);
                                cVar4.c(bVarL6);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar10 = cVar3.f8013f.d;
                            float radians2 = (float) Math.toRadians(this.D + 90.0f);
                            int iE2 = cVar3.e();
                            n.g gVarK18 = cVar4.k(j(2));
                            n.g gVarK19 = cVar4.k(j(3));
                            n.g gVarK110 = cVar4.k(j(4));
                            n.g gVarK111 = cVar4.k(j(5));
                            n.g gVarK112 = cVar4.k(eVar10.j(2));
                            n.g gVarK113 = cVar4.k(eVar10.j(3));
                            n.g gVarK114 = cVar4.k(eVar10.j(4));
                            n.g gVarK115 = cVar4.k(eVar10.j(5));
                            n.b bVarL7 = cVar4.l();
                            double d9 = radians2;
                            double dSin2 = Math.sin(d9);
                            double d10 = iE2;
                            bVarL7.d.g(gVarK113, 0.5f);
                            bVarL7.d.g(gVarK115, 0.5f);
                            bVarL7.d.g(gVarK19, -0.5f);
                            bVarL7.d.g(gVarK111, -0.5f);
                            bVarL7.f7174b = -((float) (dSin2 * d10));
                            cVar4.c(bVarL7);
                            n.b bVarL8 = cVar4.l();
                            float fCos2 = (float) (Math.cos(d9) * d10);
                            bVarL8.d.g(gVarK112, 0.5f);
                            bVarL8.d.g(gVarK114, 0.5f);
                            bVarL8.d.g(gVarK18, -0.5f);
                            bVarL8.d.g(gVarK110, -0.5f);
                            bVarL8.f7174b = -fCos2;
                            cVar4.c(bVarL8);
                        }
                        this.f8038k = false;
                        this.f8040l = false;
                    }
                    gVar2 = gVarK5;
                    if (dVar == dVar2 || i23 != 3) {
                        if (dVar3 == dVar2) {
                            if (i33 == 3) {
                                this.A = 1;
                                if (i20 == -1) {
                                    this.B = 1.0f / f2;
                                }
                                i19 = (int) (this.B * i15);
                                if (dVar != dVar2) {
                                    i24 = 4;
                                }
                            }
                        }
                        i14 = i14;
                        z16 = true;
                    } else {
                        this.A = 0;
                        i16 = (int) (i17 * f2);
                        i14 = i14;
                        if (dVar3 != dVar2) {
                            i23 = 4;
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                    }
                    i24 = i33;
                    int[] iArr2 = this.f8056t;
                    iArr2[0] = i23;
                    iArr2[1] = i24;
                    if (z16) {
                        int i47 = this.A;
                        i25 = -1;
                        if (i47 != 0) {
                        }
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (this.U[0] == dVar5) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            i16 = 0;
                        }
                        cVar3 = this.Q;
                        z19 = !cVar3.h();
                        boolean z212 = zArr3[0];
                        boolean z213 = zArr3[1];
                        if (this.f8046o != 2) {
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            i26 = i23;
                            r20 = r12;
                            dVar4 = dVar5;
                            z20 = z13;
                            r5 = i14;
                            z21 = z19;
                            r110 = r19;
                        } else {
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            i26 = i23;
                            r20 = r12;
                            dVar4 = dVar5;
                            z20 = z13;
                            r5 = i14;
                            z21 = z19;
                            r110 = r19;
                        }
                        if (z10) {
                            gVar5 = r33;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i27 = 0;
                            i28 = 8;
                            i29 = 1;
                            i30 = 1;
                        } else {
                            gVar5 = r33;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i27 = 0;
                            i28 = 8;
                            i29 = 1;
                            i30 = 1;
                        }
                        if (this.f8048p == 2) {
                            i31 = i27;
                        } else {
                            i31 = i30;
                        }
                        if (i31 == 0) {
                        }
                        if (z16) {
                            if (this.A == 1) {
                                float f14 = this.B;
                                n.b bVarL9 = cVar4.l();
                                bVarL9.d.g(gVar6, -1.0f);
                                bVarL9.d.g(gVar5, 1.0f);
                                bVarL9.d.g(gVar4, f14);
                                bVarL9.d.g(gVar3, -f14);
                                cVar4.c(bVarL9);
                            } else {
                                n.g gVar10 = gVar5;
                                float f15 = this.B;
                                n.b bVarL10 = cVar4.l();
                                bVarL10.d.g(gVar4, -1.0f);
                                bVarL10.d.g(gVar3, 1.0f);
                                bVarL10.d.g(gVar6, f15);
                                bVarL10.d.g(gVar10, -f15);
                                cVar4.c(bVarL10);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar11 = cVar3.f8013f.d;
                            float radians3 = (float) Math.toRadians(this.D + 90.0f);
                            int iE3 = cVar3.e();
                            n.g gVarK116 = cVar4.k(j(2));
                            n.g gVarK117 = cVar4.k(j(3));
                            n.g gVarK118 = cVar4.k(j(4));
                            n.g gVarK119 = cVar4.k(j(5));
                            n.g gVarK1110 = cVar4.k(eVar11.j(2));
                            n.g gVarK1111 = cVar4.k(eVar11.j(3));
                            n.g gVarK1112 = cVar4.k(eVar11.j(4));
                            n.g gVarK1113 = cVar4.k(eVar11.j(5));
                            n.b bVarL11 = cVar4.l();
                            double d11 = radians3;
                            double dSin3 = Math.sin(d11);
                            double d12 = iE3;
                            bVarL11.d.g(gVarK1111, 0.5f);
                            bVarL11.d.g(gVarK1113, 0.5f);
                            bVarL11.d.g(gVarK117, -0.5f);
                            bVarL11.d.g(gVarK119, -0.5f);
                            bVarL11.f7174b = -((float) (dSin3 * d12));
                            cVar4.c(bVarL11);
                            n.b bVarL12 = cVar4.l();
                            float fCos3 = (float) (Math.cos(d11) * d12);
                            bVarL12.d.g(gVarK1110, 0.5f);
                            bVarL12.d.g(gVarK1112, 0.5f);
                            bVarL12.d.g(gVarK116, -0.5f);
                            bVarL12.d.g(gVarK118, -0.5f);
                            bVarL12.f7174b = -fCos3;
                            cVar4.c(bVarL12);
                        }
                        this.f8038k = false;
                        this.f8040l = false;
                    }
                    i25 = -1;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (this.U[0] == dVar5) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i16 = 0;
                    }
                    cVar3 = this.Q;
                    z19 = !cVar3.h();
                    boolean z214 = zArr3[0];
                    boolean z215 = zArr3[1];
                    if (this.f8046o != 2) {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    } else {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    }
                    if (z10) {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    } else {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    }
                    if (this.f8048p == 2) {
                        i31 = i27;
                    } else {
                        i31 = i30;
                    }
                    if (i31 == 0) {
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f16 = this.B;
                            n.b bVarL13 = cVar4.l();
                            bVarL13.d.g(gVar6, -1.0f);
                            bVarL13.d.g(gVar5, 1.0f);
                            bVarL13.d.g(gVar4, f16);
                            bVarL13.d.g(gVar3, -f16);
                            cVar4.c(bVarL13);
                        } else {
                            n.g gVar11 = gVar5;
                            float f17 = this.B;
                            n.b bVarL14 = cVar4.l();
                            bVarL14.d.g(gVar4, -1.0f);
                            bVarL14.d.g(gVar3, 1.0f);
                            bVarL14.d.g(gVar6, f17);
                            bVarL14.d.g(gVar11, -f17);
                            cVar4.c(bVarL14);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar12 = cVar3.f8013f.d;
                        float radians4 = (float) Math.toRadians(this.D + 90.0f);
                        int iE4 = cVar3.e();
                        n.g gVarK1114 = cVar4.k(j(2));
                        n.g gVarK1115 = cVar4.k(j(3));
                        n.g gVarK1116 = cVar4.k(j(4));
                        n.g gVarK1117 = cVar4.k(j(5));
                        n.g gVarK1118 = cVar4.k(eVar12.j(2));
                        n.g gVarK1119 = cVar4.k(eVar12.j(3));
                        n.g gVarK11110 = cVar4.k(eVar12.j(4));
                        n.g gVarK11111 = cVar4.k(eVar12.j(5));
                        n.b bVarL15 = cVar4.l();
                        double d13 = radians4;
                        double dSin4 = Math.sin(d13);
                        double d14 = iE4;
                        bVarL15.d.g(gVarK1119, 0.5f);
                        bVarL15.d.g(gVarK11111, 0.5f);
                        bVarL15.d.g(gVarK1115, -0.5f);
                        bVarL15.d.g(gVarK1117, -0.5f);
                        bVarL15.f7174b = -((float) (dSin4 * d14));
                        cVar4.c(bVarL15);
                        n.b bVarL16 = cVar4.l();
                        float fCos4 = (float) (Math.cos(d13) * d14);
                        bVarL16.d.g(gVarK1118, 0.5f);
                        bVarL16.d.g(gVarK11110, 0.5f);
                        bVarL16.d.g(gVarK1114, -0.5f);
                        bVarL16.d.g(gVarK1116, -0.5f);
                        bVarL16.f7174b = -fCos4;
                        cVar4.c(bVarL16);
                    }
                    this.f8038k = false;
                    this.f8040l = false;
                }
                z16 = false;
                int[] iArr3 = this.f8056t;
                iArr3[0] = i23;
                iArr3[1] = i24;
                if (z16) {
                    int i48 = this.A;
                    i25 = -1;
                    if (i48 != 0) {
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (this.U[0] == dVar5) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i16 = 0;
                    }
                    cVar3 = this.Q;
                    z19 = !cVar3.h();
                    boolean z216 = zArr3[0];
                    boolean z217 = zArr3[1];
                    if (this.f8046o != 2) {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    } else {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    }
                    if (z10) {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    } else {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    }
                    if (this.f8048p == 2) {
                        i31 = i27;
                    } else {
                        i31 = i30;
                    }
                    if (i31 == 0) {
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f18 = this.B;
                            n.b bVarL17 = cVar4.l();
                            bVarL17.d.g(gVar6, -1.0f);
                            bVarL17.d.g(gVar5, 1.0f);
                            bVarL17.d.g(gVar4, f18);
                            bVarL17.d.g(gVar3, -f18);
                            cVar4.c(bVarL17);
                        } else {
                            n.g gVar12 = gVar5;
                            float f19 = this.B;
                            n.b bVarL18 = cVar4.l();
                            bVarL18.d.g(gVar4, -1.0f);
                            bVarL18.d.g(gVar3, 1.0f);
                            bVarL18.d.g(gVar6, f19);
                            bVarL18.d.g(gVar12, -f19);
                            cVar4.c(bVarL18);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar13 = cVar3.f8013f.d;
                        float radians5 = (float) Math.toRadians(this.D + 90.0f);
                        int iE5 = cVar3.e();
                        n.g gVarK11112 = cVar4.k(j(2));
                        n.g gVarK11113 = cVar4.k(j(3));
                        n.g gVarK11114 = cVar4.k(j(4));
                        n.g gVarK11115 = cVar4.k(j(5));
                        n.g gVarK11116 = cVar4.k(eVar13.j(2));
                        n.g gVarK11117 = cVar4.k(eVar13.j(3));
                        n.g gVarK11118 = cVar4.k(eVar13.j(4));
                        n.g gVarK11119 = cVar4.k(eVar13.j(5));
                        n.b bVarL19 = cVar4.l();
                        double d15 = radians5;
                        double dSin5 = Math.sin(d15);
                        double d16 = iE5;
                        bVarL19.d.g(gVarK11117, 0.5f);
                        bVarL19.d.g(gVarK11119, 0.5f);
                        bVarL19.d.g(gVarK11113, -0.5f);
                        bVarL19.d.g(gVarK11115, -0.5f);
                        bVarL19.f7174b = -((float) (dSin5 * d16));
                        cVar4.c(bVarL19);
                        n.b bVarL110 = cVar4.l();
                        float fCos5 = (float) (Math.cos(d15) * d16);
                        bVarL110.d.g(gVarK11116, 0.5f);
                        bVarL110.d.g(gVarK11118, 0.5f);
                        bVarL110.d.g(gVarK11112, -0.5f);
                        bVarL110.d.g(gVarK11114, -0.5f);
                        bVarL110.f7174b = -fCos5;
                        cVar4.c(bVarL110);
                    }
                    this.f8038k = false;
                    this.f8040l = false;
                }
                i25 = -1;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (this.U[0] == dVar5) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i16 = 0;
                }
                cVar3 = this.Q;
                z19 = !cVar3.h();
                boolean z218 = zArr3[0];
                boolean z219 = zArr3[1];
                if (this.f8046o != 2) {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                } else {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                }
                if (z10) {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                } else {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                }
                if (this.f8048p == 2) {
                    i31 = i27;
                } else {
                    i31 = i30;
                }
                if (i31 == 0) {
                }
                if (z16) {
                    if (this.A == 1) {
                        float f110 = this.B;
                        n.b bVarL111 = cVar4.l();
                        bVarL111.d.g(gVar6, -1.0f);
                        bVarL111.d.g(gVar5, 1.0f);
                        bVarL111.d.g(gVar4, f110);
                        bVarL111.d.g(gVar3, -f110);
                        cVar4.c(bVarL111);
                    } else {
                        n.g gVar13 = gVar5;
                        float f111 = this.B;
                        n.b bVarL112 = cVar4.l();
                        bVarL112.d.g(gVar4, -1.0f);
                        bVarL112.d.g(gVar3, 1.0f);
                        bVarL112.d.g(gVar6, f111);
                        bVarL112.d.g(gVar13, -f111);
                        cVar4.c(bVarL112);
                    }
                }
                if (cVar3.h()) {
                    e eVar14 = cVar3.f8013f.d;
                    float radians6 = (float) Math.toRadians(this.D + 90.0f);
                    int iE6 = cVar3.e();
                    n.g gVarK111110 = cVar4.k(j(2));
                    n.g gVarK111111 = cVar4.k(j(3));
                    n.g gVarK111112 = cVar4.k(j(4));
                    n.g gVarK111113 = cVar4.k(j(5));
                    n.g gVarK111114 = cVar4.k(eVar14.j(2));
                    n.g gVarK111115 = cVar4.k(eVar14.j(3));
                    n.g gVarK111116 = cVar4.k(eVar14.j(4));
                    n.g gVarK111117 = cVar4.k(eVar14.j(5));
                    n.b bVarL113 = cVar4.l();
                    double d17 = radians6;
                    double dSin6 = Math.sin(d17);
                    double d18 = iE6;
                    bVarL113.d.g(gVarK111115, 0.5f);
                    bVarL113.d.g(gVarK111117, 0.5f);
                    bVarL113.d.g(gVarK111111, -0.5f);
                    bVarL113.d.g(gVarK111113, -0.5f);
                    bVarL113.f7174b = -((float) (dSin6 * d18));
                    cVar4.c(bVarL113);
                    n.b bVarL114 = cVar4.l();
                    float fCos6 = (float) (Math.cos(d17) * d18);
                    bVarL114.d.g(gVarK111114, 0.5f);
                    bVarL114.d.g(gVarK111116, 0.5f);
                    bVarL114.d.g(gVarK111110, -0.5f);
                    bVarL114.d.g(gVarK111112, -0.5f);
                    bVarL114.f7174b = -fCos6;
                    cVar4.c(bVarL114);
                }
                this.f8038k = false;
                this.f8040l = false;
            }
            gVar = gVarK4;
            gVar2 = gVarK5;
            i23 = i21;
            i24 = i22;
            z16 = false;
            int[] iArr4 = this.f8056t;
            iArr4[0] = i23;
            iArr4[1] = i24;
            if (z16) {
                int i49 = this.A;
                i25 = -1;
                if (i49 != 0) {
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (this.U[0] == dVar5) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i16 = 0;
                }
                cVar3 = this.Q;
                z19 = !cVar3.h();
                boolean z2110 = zArr3[0];
                boolean z2111 = zArr3[1];
                if (this.f8046o != 2) {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                } else {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                }
                if (z10) {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                } else {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                }
                if (this.f8048p == 2) {
                    i31 = i27;
                } else {
                    i31 = i30;
                }
                if (i31 == 0) {
                }
                if (z16) {
                    if (this.A == 1) {
                        float f112 = this.B;
                        n.b bVarL115 = cVar4.l();
                        bVarL115.d.g(gVar6, -1.0f);
                        bVarL115.d.g(gVar5, 1.0f);
                        bVarL115.d.g(gVar4, f112);
                        bVarL115.d.g(gVar3, -f112);
                        cVar4.c(bVarL115);
                    } else {
                        n.g gVar14 = gVar5;
                        float f113 = this.B;
                        n.b bVarL116 = cVar4.l();
                        bVarL116.d.g(gVar4, -1.0f);
                        bVarL116.d.g(gVar3, 1.0f);
                        bVarL116.d.g(gVar6, f113);
                        bVarL116.d.g(gVar14, -f113);
                        cVar4.c(bVarL116);
                    }
                }
                if (cVar3.h()) {
                    e eVar15 = cVar3.f8013f.d;
                    float radians7 = (float) Math.toRadians(this.D + 90.0f);
                    int iE7 = cVar3.e();
                    n.g gVarK111118 = cVar4.k(j(2));
                    n.g gVarK111119 = cVar4.k(j(3));
                    n.g gVarK1111110 = cVar4.k(j(4));
                    n.g gVarK1111111 = cVar4.k(j(5));
                    n.g gVarK1111112 = cVar4.k(eVar15.j(2));
                    n.g gVarK1111113 = cVar4.k(eVar15.j(3));
                    n.g gVarK1111114 = cVar4.k(eVar15.j(4));
                    n.g gVarK1111115 = cVar4.k(eVar15.j(5));
                    n.b bVarL117 = cVar4.l();
                    double d19 = radians7;
                    double dSin7 = Math.sin(d19);
                    double d110 = iE7;
                    bVarL117.d.g(gVarK1111113, 0.5f);
                    bVarL117.d.g(gVarK1111115, 0.5f);
                    bVarL117.d.g(gVarK111119, -0.5f);
                    bVarL117.d.g(gVarK1111111, -0.5f);
                    bVarL117.f7174b = -((float) (dSin7 * d110));
                    cVar4.c(bVarL117);
                    n.b bVarL118 = cVar4.l();
                    float fCos7 = (float) (Math.cos(d19) * d110);
                    bVarL118.d.g(gVarK1111112, 0.5f);
                    bVarL118.d.g(gVarK1111114, 0.5f);
                    bVarL118.d.g(gVarK111118, -0.5f);
                    bVarL118.d.g(gVarK1111110, -0.5f);
                    bVarL118.f7174b = -fCos7;
                    cVar4.c(bVarL118);
                }
                this.f8038k = false;
                this.f8040l = false;
            }
            i25 = -1;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (this.U[0] == dVar5) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (z18) {
                i16 = 0;
            }
            cVar3 = this.Q;
            z19 = !cVar3.h();
            boolean z2112 = zArr3[0];
            boolean z2113 = zArr3[1];
            if (this.f8046o != 2) {
                gVar3 = gVarK;
                gVar4 = gVarK2;
                i26 = i23;
                r20 = r12;
                dVar4 = dVar5;
                z20 = z13;
                r5 = i14;
                z21 = z19;
                r110 = r19;
            } else {
                gVar3 = gVarK;
                gVar4 = gVarK2;
                i26 = i23;
                r20 = r12;
                dVar4 = dVar5;
                z20 = z13;
                r5 = i14;
                z21 = z19;
                r110 = r19;
            }
            if (z10) {
                gVar5 = r33;
                gVar6 = gVar;
                gVar7 = gVar2;
                i27 = 0;
                i28 = 8;
                i29 = 1;
                i30 = 1;
            } else {
                gVar5 = r33;
                gVar6 = gVar;
                gVar7 = gVar2;
                i27 = 0;
                i28 = 8;
                i29 = 1;
                i30 = 1;
            }
            if (this.f8048p == 2) {
                i31 = i27;
            } else {
                i31 = i30;
            }
            if (i31 == 0) {
            }
            if (z16) {
                if (this.A == 1) {
                    float f114 = this.B;
                    n.b bVarL119 = cVar4.l();
                    bVarL119.d.g(gVar6, -1.0f);
                    bVarL119.d.g(gVar5, 1.0f);
                    bVarL119.d.g(gVar4, f114);
                    bVarL119.d.g(gVar3, -f114);
                    cVar4.c(bVarL119);
                } else {
                    n.g gVar15 = gVar5;
                    float f115 = this.B;
                    n.b bVarL1110 = cVar4.l();
                    bVarL1110.d.g(gVar4, -1.0f);
                    bVarL1110.d.g(gVar3, 1.0f);
                    bVarL1110.d.g(gVar6, f115);
                    bVarL1110.d.g(gVar15, -f115);
                    cVar4.c(bVarL1110);
                }
            }
            if (cVar3.h()) {
                e eVar16 = cVar3.f8013f.d;
                float radians8 = (float) Math.toRadians(this.D + 90.0f);
                int iE8 = cVar3.e();
                n.g gVarK1111116 = cVar4.k(j(2));
                n.g gVarK1111117 = cVar4.k(j(3));
                n.g gVarK1111118 = cVar4.k(j(4));
                n.g gVarK1111119 = cVar4.k(j(5));
                n.g gVarK11111110 = cVar4.k(eVar16.j(2));
                n.g gVarK11111111 = cVar4.k(eVar16.j(3));
                n.g gVarK11111112 = cVar4.k(eVar16.j(4));
                n.g gVarK11111113 = cVar4.k(eVar16.j(5));
                n.b bVarL1111 = cVar4.l();
                double d111 = radians8;
                double dSin8 = Math.sin(d111);
                double d112 = iE8;
                bVarL1111.d.g(gVarK11111111, 0.5f);
                bVarL1111.d.g(gVarK11111113, 0.5f);
                bVarL1111.d.g(gVarK1111117, -0.5f);
                bVarL1111.d.g(gVarK1111119, -0.5f);
                bVarL1111.f7174b = -((float) (dSin8 * d112));
                cVar4.c(bVarL1111);
                n.b bVarL1112 = cVar4.l();
                float fCos8 = (float) (Math.cos(d111) * d112);
                bVarL1112.d.g(gVarK11111110, 0.5f);
                bVarL1112.d.g(gVarK11111112, 0.5f);
                bVarL1112.d.g(gVarK1111116, -0.5f);
                bVarL1112.d.g(gVarK1111118, -0.5f);
                bVarL1112.f7174b = -fCos8;
                cVar4.c(bVarL1112);
            }
            this.f8038k = false;
            this.f8040l = false;
        }
        i7 = 1;
        i10 = 0;
        i11 = i10;
        i12 = i11;
        i13 = this.f8036i0;
        r19 = i11;
        boolean[] zArr4 = this.T;
        if (i13 != 8) {
            i14 = i12;
        } else {
            i14 = i12;
        }
        z11 = this.f8038k;
        if (z11) {
            if (z11) {
                cVar4.d(gVarK, this.f8022a0);
                cVar4.d(gVarK2, this.f8022a0 + this.W);
                if (i14 != 0) {
                    fVar2 = (f) eVar2;
                    weakReference3 = fVar2.L0;
                    if (weakReference3 != null) {
                        fVar2.L0 = new WeakReference(cVar5);
                    } else {
                        fVar2.L0 = new WeakReference(cVar5);
                    }
                    weakReference4 = fVar2.N0;
                    if (weakReference4 != null) {
                        fVar2.N0 = new WeakReference(cVar6);
                    } else {
                        fVar2.N0 = new WeakReference(cVar6);
                    }
                }
            }
            if (this.f8040l) {
                cVar4.d(gVarK3, this.f8024b0);
                cVar4.d(gVarK4, this.f8024b0 + this.X);
                hashSet = cVar9.f8009a;
                if (hashSet != null) {
                    cVar4.d(gVarK5, this.f8024b0 + this.f8026c0);
                }
                if (r19 != 0) {
                    fVar = (f) eVar;
                    weakReference = fVar.K0;
                    if (weakReference != null) {
                        fVar.K0 = new WeakReference(cVar7);
                    } else {
                        fVar.K0 = new WeakReference(cVar7);
                    }
                    weakReference2 = fVar.M0;
                    if (weakReference2 != null) {
                        fVar.M0 = new WeakReference(cVar8);
                    } else {
                        fVar.M0 = new WeakReference(cVar8);
                    }
                }
            }
            if (this.f8038k) {
                ?? r14 = i10;
                this.f8038k = r14;
                this.f8040l = r14;
                return;
            }
        } else {
            if (z11) {
                cVar4.d(gVarK, this.f8022a0);
                cVar4.d(gVarK2, this.f8022a0 + this.W);
                if (i14 != 0) {
                    fVar2 = (f) eVar2;
                    weakReference3 = fVar2.L0;
                    if (weakReference3 != null) {
                        fVar2.L0 = new WeakReference(cVar5);
                    } else {
                        fVar2.L0 = new WeakReference(cVar5);
                    }
                    weakReference4 = fVar2.N0;
                    if (weakReference4 != null) {
                        fVar2.N0 = new WeakReference(cVar6);
                    } else {
                        fVar2.N0 = new WeakReference(cVar6);
                    }
                }
            }
            if (this.f8040l) {
                cVar4.d(gVarK3, this.f8024b0);
                cVar4.d(gVarK4, this.f8024b0 + this.X);
                hashSet = cVar9.f8009a;
                if (hashSet != null) {
                    cVar4.d(gVarK5, this.f8024b0 + this.f8026c0);
                }
                if (r19 != 0) {
                    fVar = (f) eVar;
                    weakReference = fVar.K0;
                    if (weakReference != null) {
                        fVar.K0 = new WeakReference(cVar7);
                    } else {
                        fVar.K0 = new WeakReference(cVar7);
                    }
                    weakReference2 = fVar.M0;
                    if (weakReference2 != null) {
                        fVar.M0 = new WeakReference(cVar8);
                    } else {
                        fVar.M0 = new WeakReference(cVar8);
                    }
                }
            }
            if (this.f8038k) {
                ?? r15 = i10;
                this.f8038k = r15;
                this.f8040l = r15;
                return;
            }
        }
        zArr = this.f8029f;
        if (z10) {
            cVar2 = cVar9;
            zArr2 = zArr;
        } else {
            cVar2 = cVar9;
            zArr2 = zArr;
        }
        if (this.V != null) {
            if (x(0)) {
                ((f) this.V).S(this, 0);
                int i310 = i7;
                i34 = i310 == true ? 1 : 0;
                Y = i310;
            } else {
                i34 = i7;
                Y = y();
            }
            if (x(i34)) {
                ((f) this.V).S(this, i34);
                z22 = true;
            } else {
                z22 = z();
            }
            if (Y != 0) {
            }
            if (!z22) {
                cVar4.f(cVar4.k(this.V.M), gVarK4, 0, 1);
            }
            z12 = z22;
            r12 = Y;
        } else {
            cVar5 = cVar5;
            z12 = false;
            r12 = 0;
        }
        i15 = this.W;
        i16 = this.d0;
        if (i15 >= i16) {
            i16 = i15;
        }
        i17 = this.X;
        z13 = z12;
        i18 = this.f8028e0;
        if (i17 < i18) {
            i19 = i18;
        } else {
            i19 = i17;
        }
        d[] dVarArr5 = this.U;
        dVar = dVarArr5[0];
        dVar2 = d.f8019c;
        if (dVar != dVar2) {
            z14 = true;
        } else {
            z14 = false;
        }
        dVar3 = dVarArr5[1];
        if (dVar3 != dVar2) {
            z15 = true;
        } else {
            z15 = false;
        }
        i20 = this.Z;
        this.A = i20;
        f2 = this.Y;
        this.B = f2;
        i21 = this.f8052r;
        i22 = this.f8054s;
        if (f2 > 0.0f) {
            gVar = gVarK4;
            if (this.f8036i0 != 8) {
                if (dVar == dVar2) {
                    i23 = i21;
                } else {
                    i23 = i21;
                }
                if (dVar3 == dVar2) {
                    i33 = i22;
                } else {
                    i33 = i22;
                }
                if (dVar != dVar2) {
                    gVar2 = gVarK5;
                    if (dVar == dVar2) {
                    }
                    if (dVar3 == dVar2) {
                        if (i33 == 3) {
                            this.A = 1;
                            if (i20 == -1) {
                                this.B = 1.0f / f2;
                            }
                            i19 = (int) (this.B * i15);
                            if (dVar != dVar2) {
                                i24 = 4;
                            }
                        }
                    }
                    i14 = i14;
                    z16 = true;
                    i24 = i33;
                    int[] iArr5 = this.f8056t;
                    iArr5[0] = i23;
                    iArr5[1] = i24;
                    if (z16) {
                        int i410 = this.A;
                        i25 = -1;
                        if (i410 != 0) {
                        }
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (this.U[0] == dVar5) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            i16 = 0;
                        }
                        cVar3 = this.Q;
                        z19 = !cVar3.h();
                        boolean z2114 = zArr4[0];
                        boolean z2115 = zArr4[1];
                        if (this.f8046o != 2) {
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            i26 = i23;
                            r20 = r12;
                            dVar4 = dVar5;
                            z20 = z13;
                            r5 = i14;
                            z21 = z19;
                            r110 = r19;
                        } else {
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            i26 = i23;
                            r20 = r12;
                            dVar4 = dVar5;
                            z20 = z13;
                            r5 = i14;
                            z21 = z19;
                            r110 = r19;
                        }
                        if (z10) {
                            gVar5 = r33;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i27 = 0;
                            i28 = 8;
                            i29 = 1;
                            i30 = 1;
                        } else {
                            gVar5 = r33;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i27 = 0;
                            i28 = 8;
                            i29 = 1;
                            i30 = 1;
                        }
                        if (this.f8048p == 2) {
                            i31 = i27;
                        } else {
                            i31 = i30;
                        }
                        if (i31 == 0) {
                        }
                        if (z16) {
                            if (this.A == 1) {
                                float f116 = this.B;
                                n.b bVarL1113 = cVar4.l();
                                bVarL1113.d.g(gVar6, -1.0f);
                                bVarL1113.d.g(gVar5, 1.0f);
                                bVarL1113.d.g(gVar4, f116);
                                bVarL1113.d.g(gVar3, -f116);
                                cVar4.c(bVarL1113);
                            } else {
                                n.g gVar16 = gVar5;
                                float f117 = this.B;
                                n.b bVarL1114 = cVar4.l();
                                bVarL1114.d.g(gVar4, -1.0f);
                                bVarL1114.d.g(gVar3, 1.0f);
                                bVarL1114.d.g(gVar6, f117);
                                bVarL1114.d.g(gVar16, -f117);
                                cVar4.c(bVarL1114);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar17 = cVar3.f8013f.d;
                            float radians9 = (float) Math.toRadians(this.D + 90.0f);
                            int iE9 = cVar3.e();
                            n.g gVarK11111114 = cVar4.k(j(2));
                            n.g gVarK11111115 = cVar4.k(j(3));
                            n.g gVarK11111116 = cVar4.k(j(4));
                            n.g gVarK11111117 = cVar4.k(j(5));
                            n.g gVarK11111118 = cVar4.k(eVar17.j(2));
                            n.g gVarK11111119 = cVar4.k(eVar17.j(3));
                            n.g gVarK111111110 = cVar4.k(eVar17.j(4));
                            n.g gVarK111111111 = cVar4.k(eVar17.j(5));
                            n.b bVarL1115 = cVar4.l();
                            double d113 = radians9;
                            double dSin9 = Math.sin(d113);
                            double d114 = iE9;
                            bVarL1115.d.g(gVarK11111119, 0.5f);
                            bVarL1115.d.g(gVarK111111111, 0.5f);
                            bVarL1115.d.g(gVarK11111115, -0.5f);
                            bVarL1115.d.g(gVarK11111117, -0.5f);
                            bVarL1115.f7174b = -((float) (dSin9 * d114));
                            cVar4.c(bVarL1115);
                            n.b bVarL1116 = cVar4.l();
                            float fCos9 = (float) (Math.cos(d113) * d114);
                            bVarL1116.d.g(gVarK11111118, 0.5f);
                            bVarL1116.d.g(gVarK111111110, 0.5f);
                            bVarL1116.d.g(gVarK11111114, -0.5f);
                            bVarL1116.d.g(gVarK11111116, -0.5f);
                            bVarL1116.f7174b = -fCos9;
                            cVar4.c(bVarL1116);
                        }
                        this.f8038k = false;
                        this.f8040l = false;
                    }
                    i25 = -1;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (this.U[0] == dVar5) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i16 = 0;
                    }
                    cVar3 = this.Q;
                    z19 = !cVar3.h();
                    boolean z2116 = zArr4[0];
                    boolean z2117 = zArr4[1];
                    if (this.f8046o != 2) {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    } else {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    }
                    if (z10) {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    } else {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    }
                    if (this.f8048p == 2) {
                        i31 = i27;
                    } else {
                        i31 = i30;
                    }
                    if (i31 == 0) {
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f118 = this.B;
                            n.b bVarL1117 = cVar4.l();
                            bVarL1117.d.g(gVar6, -1.0f);
                            bVarL1117.d.g(gVar5, 1.0f);
                            bVarL1117.d.g(gVar4, f118);
                            bVarL1117.d.g(gVar3, -f118);
                            cVar4.c(bVarL1117);
                        } else {
                            n.g gVar17 = gVar5;
                            float f119 = this.B;
                            n.b bVarL1118 = cVar4.l();
                            bVarL1118.d.g(gVar4, -1.0f);
                            bVarL1118.d.g(gVar3, 1.0f);
                            bVarL1118.d.g(gVar6, f119);
                            bVarL1118.d.g(gVar17, -f119);
                            cVar4.c(bVarL1118);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar18 = cVar3.f8013f.d;
                        float radians10 = (float) Math.toRadians(this.D + 90.0f);
                        int iE10 = cVar3.e();
                        n.g gVarK111111112 = cVar4.k(j(2));
                        n.g gVarK111111113 = cVar4.k(j(3));
                        n.g gVarK111111114 = cVar4.k(j(4));
                        n.g gVarK111111115 = cVar4.k(j(5));
                        n.g gVarK111111116 = cVar4.k(eVar18.j(2));
                        n.g gVarK111111117 = cVar4.k(eVar18.j(3));
                        n.g gVarK111111118 = cVar4.k(eVar18.j(4));
                        n.g gVarK111111119 = cVar4.k(eVar18.j(5));
                        n.b bVarL1119 = cVar4.l();
                        double d115 = radians10;
                        double dSin10 = Math.sin(d115);
                        double d116 = iE10;
                        bVarL1119.d.g(gVarK111111117, 0.5f);
                        bVarL1119.d.g(gVarK111111119, 0.5f);
                        bVarL1119.d.g(gVarK111111113, -0.5f);
                        bVarL1119.d.g(gVarK111111115, -0.5f);
                        bVarL1119.f7174b = -((float) (dSin10 * d116));
                        cVar4.c(bVarL1119);
                        n.b bVarL11110 = cVar4.l();
                        float fCos10 = (float) (Math.cos(d115) * d116);
                        bVarL11110.d.g(gVarK111111116, 0.5f);
                        bVarL11110.d.g(gVarK111111118, 0.5f);
                        bVarL11110.d.g(gVarK111111112, -0.5f);
                        bVarL11110.d.g(gVarK111111114, -0.5f);
                        bVarL11110.f7174b = -fCos10;
                        cVar4.c(bVarL11110);
                    }
                    this.f8038k = false;
                    this.f8040l = false;
                }
                gVar2 = gVarK5;
                if (dVar == dVar2) {
                }
                if (dVar3 == dVar2) {
                    if (i33 == 3) {
                        this.A = 1;
                        if (i20 == -1) {
                            this.B = 1.0f / f2;
                        }
                        i19 = (int) (this.B * i15);
                        if (dVar != dVar2) {
                            i24 = 4;
                        }
                    }
                }
                i14 = i14;
                z16 = true;
                i24 = i33;
                int[] iArr6 = this.f8056t;
                iArr6[0] = i23;
                iArr6[1] = i24;
                if (z16) {
                    int i411 = this.A;
                    i25 = -1;
                    if (i411 != 0) {
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (this.U[0] == dVar5) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i16 = 0;
                    }
                    cVar3 = this.Q;
                    z19 = !cVar3.h();
                    boolean z2118 = zArr4[0];
                    boolean z2119 = zArr4[1];
                    if (this.f8046o != 2) {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    } else {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    }
                    if (z10) {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    } else {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    }
                    if (this.f8048p == 2) {
                        i31 = i27;
                    } else {
                        i31 = i30;
                    }
                    if (i31 == 0) {
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f1110 = this.B;
                            n.b bVarL11111 = cVar4.l();
                            bVarL11111.d.g(gVar6, -1.0f);
                            bVarL11111.d.g(gVar5, 1.0f);
                            bVarL11111.d.g(gVar4, f1110);
                            bVarL11111.d.g(gVar3, -f1110);
                            cVar4.c(bVarL11111);
                        } else {
                            n.g gVar18 = gVar5;
                            float f1111 = this.B;
                            n.b bVarL11112 = cVar4.l();
                            bVarL11112.d.g(gVar4, -1.0f);
                            bVarL11112.d.g(gVar3, 1.0f);
                            bVarL11112.d.g(gVar6, f1111);
                            bVarL11112.d.g(gVar18, -f1111);
                            cVar4.c(bVarL11112);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar19 = cVar3.f8013f.d;
                        float radians11 = (float) Math.toRadians(this.D + 90.0f);
                        int iE11 = cVar3.e();
                        n.g gVarK1111111110 = cVar4.k(j(2));
                        n.g gVarK1111111111 = cVar4.k(j(3));
                        n.g gVarK1111111112 = cVar4.k(j(4));
                        n.g gVarK1111111113 = cVar4.k(j(5));
                        n.g gVarK1111111114 = cVar4.k(eVar19.j(2));
                        n.g gVarK1111111115 = cVar4.k(eVar19.j(3));
                        n.g gVarK1111111116 = cVar4.k(eVar19.j(4));
                        n.g gVarK1111111117 = cVar4.k(eVar19.j(5));
                        n.b bVarL11113 = cVar4.l();
                        double d117 = radians11;
                        double dSin11 = Math.sin(d117);
                        double d118 = iE11;
                        bVarL11113.d.g(gVarK1111111115, 0.5f);
                        bVarL11113.d.g(gVarK1111111117, 0.5f);
                        bVarL11113.d.g(gVarK1111111111, -0.5f);
                        bVarL11113.d.g(gVarK1111111113, -0.5f);
                        bVarL11113.f7174b = -((float) (dSin11 * d118));
                        cVar4.c(bVarL11113);
                        n.b bVarL11114 = cVar4.l();
                        float fCos11 = (float) (Math.cos(d117) * d118);
                        bVarL11114.d.g(gVarK1111111114, 0.5f);
                        bVarL11114.d.g(gVarK1111111116, 0.5f);
                        bVarL11114.d.g(gVarK1111111110, -0.5f);
                        bVarL11114.d.g(gVarK1111111112, -0.5f);
                        bVarL11114.f7174b = -fCos11;
                        cVar4.c(bVarL11114);
                    }
                    this.f8038k = false;
                    this.f8040l = false;
                }
                i25 = -1;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (this.U[0] == dVar5) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i16 = 0;
                }
                cVar3 = this.Q;
                z19 = !cVar3.h();
                boolean z21110 = zArr4[0];
                boolean z21111 = zArr4[1];
                if (this.f8046o != 2) {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                } else {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                }
                if (z10) {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                } else {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                }
                if (this.f8048p == 2) {
                    i31 = i27;
                } else {
                    i31 = i30;
                }
                if (i31 == 0) {
                }
                if (z16) {
                    if (this.A == 1) {
                        float f1112 = this.B;
                        n.b bVarL11115 = cVar4.l();
                        bVarL11115.d.g(gVar6, -1.0f);
                        bVarL11115.d.g(gVar5, 1.0f);
                        bVarL11115.d.g(gVar4, f1112);
                        bVarL11115.d.g(gVar3, -f1112);
                        cVar4.c(bVarL11115);
                    } else {
                        n.g gVar19 = gVar5;
                        float f1113 = this.B;
                        n.b bVarL11116 = cVar4.l();
                        bVarL11116.d.g(gVar4, -1.0f);
                        bVarL11116.d.g(gVar3, 1.0f);
                        bVarL11116.d.g(gVar6, f1113);
                        bVarL11116.d.g(gVar19, -f1113);
                        cVar4.c(bVarL11116);
                    }
                }
                if (cVar3.h()) {
                    e eVar110 = cVar3.f8013f.d;
                    float radians12 = (float) Math.toRadians(this.D + 90.0f);
                    int iE12 = cVar3.e();
                    n.g gVarK1111111118 = cVar4.k(j(2));
                    n.g gVarK1111111119 = cVar4.k(j(3));
                    n.g gVarK11111111110 = cVar4.k(j(4));
                    n.g gVarK11111111111 = cVar4.k(j(5));
                    n.g gVarK11111111112 = cVar4.k(eVar110.j(2));
                    n.g gVarK11111111113 = cVar4.k(eVar110.j(3));
                    n.g gVarK11111111114 = cVar4.k(eVar110.j(4));
                    n.g gVarK11111111115 = cVar4.k(eVar110.j(5));
                    n.b bVarL11117 = cVar4.l();
                    double d119 = radians12;
                    double dSin12 = Math.sin(d119);
                    double d1110 = iE12;
                    bVarL11117.d.g(gVarK11111111113, 0.5f);
                    bVarL11117.d.g(gVarK11111111115, 0.5f);
                    bVarL11117.d.g(gVarK1111111119, -0.5f);
                    bVarL11117.d.g(gVarK11111111111, -0.5f);
                    bVarL11117.f7174b = -((float) (dSin12 * d1110));
                    cVar4.c(bVarL11117);
                    n.b bVarL11118 = cVar4.l();
                    float fCos12 = (float) (Math.cos(d119) * d1110);
                    bVarL11118.d.g(gVarK11111111112, 0.5f);
                    bVarL11118.d.g(gVarK11111111114, 0.5f);
                    bVarL11118.d.g(gVarK1111111118, -0.5f);
                    bVarL11118.d.g(gVarK11111111110, -0.5f);
                    bVarL11118.f7174b = -fCos12;
                    cVar4.c(bVarL11118);
                }
                this.f8038k = false;
                this.f8040l = false;
                i14 = i14;
                z16 = true;
                i24 = i33;
                int[] iArr7 = this.f8056t;
                iArr7[0] = i23;
                iArr7[1] = i24;
                if (z16) {
                    int i412 = this.A;
                    i25 = -1;
                    if (i412 != 0) {
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (this.U[0] == dVar5) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i16 = 0;
                    }
                    cVar3 = this.Q;
                    z19 = !cVar3.h();
                    boolean z21112 = zArr4[0];
                    boolean z21113 = zArr4[1];
                    if (this.f8046o != 2) {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    } else {
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        i26 = i23;
                        r20 = r12;
                        dVar4 = dVar5;
                        z20 = z13;
                        r5 = i14;
                        z21 = z19;
                        r110 = r19;
                    }
                    if (z10) {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    } else {
                        gVar5 = r33;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i27 = 0;
                        i28 = 8;
                        i29 = 1;
                        i30 = 1;
                    }
                    if (this.f8048p == 2) {
                        i31 = i27;
                    } else {
                        i31 = i30;
                    }
                    if (i31 == 0) {
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f1114 = this.B;
                            n.b bVarL11119 = cVar4.l();
                            bVarL11119.d.g(gVar6, -1.0f);
                            bVarL11119.d.g(gVar5, 1.0f);
                            bVarL11119.d.g(gVar4, f1114);
                            bVarL11119.d.g(gVar3, -f1114);
                            cVar4.c(bVarL11119);
                        } else {
                            n.g gVar110 = gVar5;
                            float f1115 = this.B;
                            n.b bVarL111110 = cVar4.l();
                            bVarL111110.d.g(gVar4, -1.0f);
                            bVarL111110.d.g(gVar3, 1.0f);
                            bVarL111110.d.g(gVar6, f1115);
                            bVarL111110.d.g(gVar110, -f1115);
                            cVar4.c(bVarL111110);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar111 = cVar3.f8013f.d;
                        float radians13 = (float) Math.toRadians(this.D + 90.0f);
                        int iE13 = cVar3.e();
                        n.g gVarK11111111116 = cVar4.k(j(2));
                        n.g gVarK11111111117 = cVar4.k(j(3));
                        n.g gVarK11111111118 = cVar4.k(j(4));
                        n.g gVarK11111111119 = cVar4.k(j(5));
                        n.g gVarK111111111110 = cVar4.k(eVar111.j(2));
                        n.g gVarK111111111111 = cVar4.k(eVar111.j(3));
                        n.g gVarK111111111112 = cVar4.k(eVar111.j(4));
                        n.g gVarK111111111113 = cVar4.k(eVar111.j(5));
                        n.b bVarL111111 = cVar4.l();
                        double d1111 = radians13;
                        double dSin13 = Math.sin(d1111);
                        double d1112 = iE13;
                        bVarL111111.d.g(gVarK111111111111, 0.5f);
                        bVarL111111.d.g(gVarK111111111113, 0.5f);
                        bVarL111111.d.g(gVarK11111111117, -0.5f);
                        bVarL111111.d.g(gVarK11111111119, -0.5f);
                        bVarL111111.f7174b = -((float) (dSin13 * d1112));
                        cVar4.c(bVarL111111);
                        n.b bVarL111112 = cVar4.l();
                        float fCos13 = (float) (Math.cos(d1111) * d1112);
                        bVarL111112.d.g(gVarK111111111110, 0.5f);
                        bVarL111112.d.g(gVarK111111111112, 0.5f);
                        bVarL111112.d.g(gVarK11111111116, -0.5f);
                        bVarL111112.d.g(gVarK11111111118, -0.5f);
                        bVarL111112.f7174b = -fCos13;
                        cVar4.c(bVarL111112);
                    }
                    this.f8038k = false;
                    this.f8040l = false;
                }
                i25 = -1;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (this.U[0] == dVar5) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i16 = 0;
                }
                cVar3 = this.Q;
                z19 = !cVar3.h();
                boolean z21114 = zArr4[0];
                boolean z21115 = zArr4[1];
                if (this.f8046o != 2) {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                } else {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                }
                if (z10) {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                } else {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                }
                if (this.f8048p == 2) {
                    i31 = i27;
                } else {
                    i31 = i30;
                }
                if (i31 == 0) {
                }
                if (z16) {
                    if (this.A == 1) {
                        float f1116 = this.B;
                        n.b bVarL111113 = cVar4.l();
                        bVarL111113.d.g(gVar6, -1.0f);
                        bVarL111113.d.g(gVar5, 1.0f);
                        bVarL111113.d.g(gVar4, f1116);
                        bVarL111113.d.g(gVar3, -f1116);
                        cVar4.c(bVarL111113);
                    } else {
                        n.g gVar111 = gVar5;
                        float f1117 = this.B;
                        n.b bVarL111114 = cVar4.l();
                        bVarL111114.d.g(gVar4, -1.0f);
                        bVarL111114.d.g(gVar3, 1.0f);
                        bVarL111114.d.g(gVar6, f1117);
                        bVarL111114.d.g(gVar111, -f1117);
                        cVar4.c(bVarL111114);
                    }
                }
                if (cVar3.h()) {
                    e eVar112 = cVar3.f8013f.d;
                    float radians14 = (float) Math.toRadians(this.D + 90.0f);
                    int iE14 = cVar3.e();
                    n.g gVarK111111111114 = cVar4.k(j(2));
                    n.g gVarK111111111115 = cVar4.k(j(3));
                    n.g gVarK111111111116 = cVar4.k(j(4));
                    n.g gVarK111111111117 = cVar4.k(j(5));
                    n.g gVarK111111111118 = cVar4.k(eVar112.j(2));
                    n.g gVarK111111111119 = cVar4.k(eVar112.j(3));
                    n.g gVarK1111111111110 = cVar4.k(eVar112.j(4));
                    n.g gVarK1111111111111 = cVar4.k(eVar112.j(5));
                    n.b bVarL111115 = cVar4.l();
                    double d1113 = radians14;
                    double dSin14 = Math.sin(d1113);
                    double d1114 = iE14;
                    bVarL111115.d.g(gVarK111111111119, 0.5f);
                    bVarL111115.d.g(gVarK1111111111111, 0.5f);
                    bVarL111115.d.g(gVarK111111111115, -0.5f);
                    bVarL111115.d.g(gVarK111111111117, -0.5f);
                    bVarL111115.f7174b = -((float) (dSin14 * d1114));
                    cVar4.c(bVarL111115);
                    n.b bVarL111116 = cVar4.l();
                    float fCos14 = (float) (Math.cos(d1113) * d1114);
                    bVarL111116.d.g(gVarK111111111118, 0.5f);
                    bVarL111116.d.g(gVarK1111111111110, 0.5f);
                    bVarL111116.d.g(gVarK111111111114, -0.5f);
                    bVarL111116.d.g(gVarK111111111116, -0.5f);
                    bVarL111116.f7174b = -fCos14;
                    cVar4.c(bVarL111116);
                }
                this.f8038k = false;
                this.f8040l = false;
            }
            z16 = false;
            int[] iArr8 = this.f8056t;
            iArr8[0] = i23;
            iArr8[1] = i24;
            if (z16) {
                int i413 = this.A;
                i25 = -1;
                if (i413 != 0) {
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (this.U[0] == dVar5) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i16 = 0;
                }
                cVar3 = this.Q;
                z19 = !cVar3.h();
                boolean z21116 = zArr4[0];
                boolean z21117 = zArr4[1];
                if (this.f8046o != 2) {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                } else {
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    i26 = i23;
                    r20 = r12;
                    dVar4 = dVar5;
                    z20 = z13;
                    r5 = i14;
                    z21 = z19;
                    r110 = r19;
                }
                if (z10) {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                } else {
                    gVar5 = r33;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i27 = 0;
                    i28 = 8;
                    i29 = 1;
                    i30 = 1;
                }
                if (this.f8048p == 2) {
                    i31 = i27;
                } else {
                    i31 = i30;
                }
                if (i31 == 0) {
                }
                if (z16) {
                    if (this.A == 1) {
                        float f1118 = this.B;
                        n.b bVarL111117 = cVar4.l();
                        bVarL111117.d.g(gVar6, -1.0f);
                        bVarL111117.d.g(gVar5, 1.0f);
                        bVarL111117.d.g(gVar4, f1118);
                        bVarL111117.d.g(gVar3, -f1118);
                        cVar4.c(bVarL111117);
                    } else {
                        n.g gVar112 = gVar5;
                        float f1119 = this.B;
                        n.b bVarL111118 = cVar4.l();
                        bVarL111118.d.g(gVar4, -1.0f);
                        bVarL111118.d.g(gVar3, 1.0f);
                        bVarL111118.d.g(gVar6, f1119);
                        bVarL111118.d.g(gVar112, -f1119);
                        cVar4.c(bVarL111118);
                    }
                }
                if (cVar3.h()) {
                    e eVar113 = cVar3.f8013f.d;
                    float radians15 = (float) Math.toRadians(this.D + 90.0f);
                    int iE15 = cVar3.e();
                    n.g gVarK1111111111112 = cVar4.k(j(2));
                    n.g gVarK1111111111113 = cVar4.k(j(3));
                    n.g gVarK1111111111114 = cVar4.k(j(4));
                    n.g gVarK1111111111115 = cVar4.k(j(5));
                    n.g gVarK1111111111116 = cVar4.k(eVar113.j(2));
                    n.g gVarK1111111111117 = cVar4.k(eVar113.j(3));
                    n.g gVarK1111111111118 = cVar4.k(eVar113.j(4));
                    n.g gVarK1111111111119 = cVar4.k(eVar113.j(5));
                    n.b bVarL111119 = cVar4.l();
                    double d1115 = radians15;
                    double dSin15 = Math.sin(d1115);
                    double d1116 = iE15;
                    bVarL111119.d.g(gVarK1111111111117, 0.5f);
                    bVarL111119.d.g(gVarK1111111111119, 0.5f);
                    bVarL111119.d.g(gVarK1111111111113, -0.5f);
                    bVarL111119.d.g(gVarK1111111111115, -0.5f);
                    bVarL111119.f7174b = -((float) (dSin15 * d1116));
                    cVar4.c(bVarL111119);
                    n.b bVarL1111110 = cVar4.l();
                    float fCos15 = (float) (Math.cos(d1115) * d1116);
                    bVarL1111110.d.g(gVarK1111111111116, 0.5f);
                    bVarL1111110.d.g(gVarK1111111111118, 0.5f);
                    bVarL1111110.d.g(gVarK1111111111112, -0.5f);
                    bVarL1111110.d.g(gVarK1111111111114, -0.5f);
                    bVarL1111110.f7174b = -fCos15;
                    cVar4.c(bVarL1111110);
                }
                this.f8038k = false;
                this.f8040l = false;
            }
            i25 = -1;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (this.U[0] == dVar5) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (z18) {
                i16 = 0;
            }
            cVar3 = this.Q;
            z19 = !cVar3.h();
            boolean z21118 = zArr4[0];
            boolean z21119 = zArr4[1];
            if (this.f8046o != 2) {
                gVar3 = gVarK;
                gVar4 = gVarK2;
                i26 = i23;
                r20 = r12;
                dVar4 = dVar5;
                z20 = z13;
                r5 = i14;
                z21 = z19;
                r110 = r19;
            } else {
                gVar3 = gVarK;
                gVar4 = gVarK2;
                i26 = i23;
                r20 = r12;
                dVar4 = dVar5;
                z20 = z13;
                r5 = i14;
                z21 = z19;
                r110 = r19;
            }
            if (z10) {
                gVar5 = r33;
                gVar6 = gVar;
                gVar7 = gVar2;
                i27 = 0;
                i28 = 8;
                i29 = 1;
                i30 = 1;
            } else {
                gVar5 = r33;
                gVar6 = gVar;
                gVar7 = gVar2;
                i27 = 0;
                i28 = 8;
                i29 = 1;
                i30 = 1;
            }
            if (this.f8048p == 2) {
                i31 = i27;
            } else {
                i31 = i30;
            }
            if (i31 == 0) {
            }
            if (z16) {
                if (this.A == 1) {
                    float f11110 = this.B;
                    n.b bVarL1111111 = cVar4.l();
                    bVarL1111111.d.g(gVar6, -1.0f);
                    bVarL1111111.d.g(gVar5, 1.0f);
                    bVarL1111111.d.g(gVar4, f11110);
                    bVarL1111111.d.g(gVar3, -f11110);
                    cVar4.c(bVarL1111111);
                } else {
                    n.g gVar113 = gVar5;
                    float f11111 = this.B;
                    n.b bVarL1111112 = cVar4.l();
                    bVarL1111112.d.g(gVar4, -1.0f);
                    bVarL1111112.d.g(gVar3, 1.0f);
                    bVarL1111112.d.g(gVar6, f11111);
                    bVarL1111112.d.g(gVar113, -f11111);
                    cVar4.c(bVarL1111112);
                }
            }
            if (cVar3.h()) {
                e eVar114 = cVar3.f8013f.d;
                float radians16 = (float) Math.toRadians(this.D + 90.0f);
                int iE16 = cVar3.e();
                n.g gVarK11111111111110 = cVar4.k(j(2));
                n.g gVarK11111111111111 = cVar4.k(j(3));
                n.g gVarK11111111111112 = cVar4.k(j(4));
                n.g gVarK11111111111113 = cVar4.k(j(5));
                n.g gVarK11111111111114 = cVar4.k(eVar114.j(2));
                n.g gVarK11111111111115 = cVar4.k(eVar114.j(3));
                n.g gVarK11111111111116 = cVar4.k(eVar114.j(4));
                n.g gVarK11111111111117 = cVar4.k(eVar114.j(5));
                n.b bVarL1111113 = cVar4.l();
                double d1117 = radians16;
                double dSin16 = Math.sin(d1117);
                double d1118 = iE16;
                bVarL1111113.d.g(gVarK11111111111115, 0.5f);
                bVarL1111113.d.g(gVarK11111111111117, 0.5f);
                bVarL1111113.d.g(gVarK11111111111111, -0.5f);
                bVarL1111113.d.g(gVarK11111111111113, -0.5f);
                bVarL1111113.f7174b = -((float) (dSin16 * d1118));
                cVar4.c(bVarL1111113);
                n.b bVarL1111114 = cVar4.l();
                float fCos16 = (float) (Math.cos(d1117) * d1118);
                bVarL1111114.d.g(gVarK11111111111114, 0.5f);
                bVarL1111114.d.g(gVarK11111111111116, 0.5f);
                bVarL1111114.d.g(gVarK11111111111110, -0.5f);
                bVarL1111114.d.g(gVarK11111111111112, -0.5f);
                bVarL1111114.f7174b = -fCos16;
                cVar4.c(bVarL1111114);
            }
            this.f8038k = false;
            this.f8040l = false;
        }
        gVar = gVarK4;
        gVar2 = gVarK5;
        i23 = i21;
        i24 = i22;
        z16 = false;
        int[] iArr9 = this.f8056t;
        iArr9[0] = i23;
        iArr9[1] = i24;
        if (z16) {
            int i414 = this.A;
            i25 = -1;
            if (i414 != 0) {
            }
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (this.U[0] == dVar5) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (z18) {
                i16 = 0;
            }
            cVar3 = this.Q;
            z19 = !cVar3.h();
            boolean z211110 = zArr4[0];
            boolean z211111 = zArr4[1];
            if (this.f8046o != 2) {
                gVar3 = gVarK;
                gVar4 = gVarK2;
                i26 = i23;
                r20 = r12;
                dVar4 = dVar5;
                z20 = z13;
                r5 = i14;
                z21 = z19;
                r110 = r19;
            } else {
                gVar3 = gVarK;
                gVar4 = gVarK2;
                i26 = i23;
                r20 = r12;
                dVar4 = dVar5;
                z20 = z13;
                r5 = i14;
                z21 = z19;
                r110 = r19;
            }
            if (z10) {
                gVar5 = r33;
                gVar6 = gVar;
                gVar7 = gVar2;
                i27 = 0;
                i28 = 8;
                i29 = 1;
                i30 = 1;
            } else {
                gVar5 = r33;
                gVar6 = gVar;
                gVar7 = gVar2;
                i27 = 0;
                i28 = 8;
                i29 = 1;
                i30 = 1;
            }
            if (this.f8048p == 2) {
                i31 = i27;
            } else {
                i31 = i30;
            }
            if (i31 == 0) {
            }
            if (z16) {
                if (this.A == 1) {
                    float f11112 = this.B;
                    n.b bVarL1111115 = cVar4.l();
                    bVarL1111115.d.g(gVar6, -1.0f);
                    bVarL1111115.d.g(gVar5, 1.0f);
                    bVarL1111115.d.g(gVar4, f11112);
                    bVarL1111115.d.g(gVar3, -f11112);
                    cVar4.c(bVarL1111115);
                } else {
                    n.g gVar114 = gVar5;
                    float f11113 = this.B;
                    n.b bVarL1111116 = cVar4.l();
                    bVarL1111116.d.g(gVar4, -1.0f);
                    bVarL1111116.d.g(gVar3, 1.0f);
                    bVarL1111116.d.g(gVar6, f11113);
                    bVarL1111116.d.g(gVar114, -f11113);
                    cVar4.c(bVarL1111116);
                }
            }
            if (cVar3.h()) {
                e eVar115 = cVar3.f8013f.d;
                float radians17 = (float) Math.toRadians(this.D + 90.0f);
                int iE17 = cVar3.e();
                n.g gVarK11111111111118 = cVar4.k(j(2));
                n.g gVarK11111111111119 = cVar4.k(j(3));
                n.g gVarK111111111111110 = cVar4.k(j(4));
                n.g gVarK111111111111111 = cVar4.k(j(5));
                n.g gVarK111111111111112 = cVar4.k(eVar115.j(2));
                n.g gVarK111111111111113 = cVar4.k(eVar115.j(3));
                n.g gVarK111111111111114 = cVar4.k(eVar115.j(4));
                n.g gVarK111111111111115 = cVar4.k(eVar115.j(5));
                n.b bVarL1111117 = cVar4.l();
                double d1119 = radians17;
                double dSin17 = Math.sin(d1119);
                double d11110 = iE17;
                bVarL1111117.d.g(gVarK111111111111113, 0.5f);
                bVarL1111117.d.g(gVarK111111111111115, 0.5f);
                bVarL1111117.d.g(gVarK11111111111119, -0.5f);
                bVarL1111117.d.g(gVarK111111111111111, -0.5f);
                bVarL1111117.f7174b = -((float) (dSin17 * d11110));
                cVar4.c(bVarL1111117);
                n.b bVarL1111118 = cVar4.l();
                float fCos17 = (float) (Math.cos(d1119) * d11110);
                bVarL1111118.d.g(gVarK111111111111112, 0.5f);
                bVarL1111118.d.g(gVarK111111111111114, 0.5f);
                bVarL1111118.d.g(gVarK11111111111118, -0.5f);
                bVarL1111118.d.g(gVarK111111111111110, -0.5f);
                bVarL1111118.f7174b = -fCos17;
                cVar4.c(bVarL1111118);
            }
            this.f8038k = false;
            this.f8040l = false;
        }
        i25 = -1;
        if (z16) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (this.U[0] == dVar5) {
            z18 = false;
        } else {
            z18 = false;
        }
        if (z18) {
            i16 = 0;
        }
        cVar3 = this.Q;
        z19 = !cVar3.h();
        boolean z211112 = zArr4[0];
        boolean z211113 = zArr4[1];
        if (this.f8046o != 2) {
            gVar3 = gVarK;
            gVar4 = gVarK2;
            i26 = i23;
            r20 = r12;
            dVar4 = dVar5;
            z20 = z13;
            r5 = i14;
            z21 = z19;
            r110 = r19;
        } else {
            gVar3 = gVarK;
            gVar4 = gVarK2;
            i26 = i23;
            r20 = r12;
            dVar4 = dVar5;
            z20 = z13;
            r5 = i14;
            z21 = z19;
            r110 = r19;
        }
        if (z10) {
            gVar5 = r33;
            gVar6 = gVar;
            gVar7 = gVar2;
            i27 = 0;
            i28 = 8;
            i29 = 1;
            i30 = 1;
        } else {
            gVar5 = r33;
            gVar6 = gVar;
            gVar7 = gVar2;
            i27 = 0;
            i28 = 8;
            i29 = 1;
            i30 = 1;
        }
        if (this.f8048p == 2) {
            i31 = i27;
        } else {
            i31 = i30;
        }
        if (i31 == 0) {
        }
        if (z16) {
            if (this.A == 1) {
                float f11114 = this.B;
                n.b bVarL1111119 = cVar4.l();
                bVarL1111119.d.g(gVar6, -1.0f);
                bVarL1111119.d.g(gVar5, 1.0f);
                bVarL1111119.d.g(gVar4, f11114);
                bVarL1111119.d.g(gVar3, -f11114);
                cVar4.c(bVarL1111119);
            } else {
                n.g gVar115 = gVar5;
                float f11115 = this.B;
                n.b bVarL11111110 = cVar4.l();
                bVarL11111110.d.g(gVar4, -1.0f);
                bVarL11111110.d.g(gVar3, 1.0f);
                bVarL11111110.d.g(gVar6, f11115);
                bVarL11111110.d.g(gVar115, -f11115);
                cVar4.c(bVarL11111110);
            }
        }
        if (cVar3.h()) {
            e eVar116 = cVar3.f8013f.d;
            float radians18 = (float) Math.toRadians(this.D + 90.0f);
            int iE18 = cVar3.e();
            n.g gVarK111111111111116 = cVar4.k(j(2));
            n.g gVarK111111111111117 = cVar4.k(j(3));
            n.g gVarK111111111111118 = cVar4.k(j(4));
            n.g gVarK111111111111119 = cVar4.k(j(5));
            n.g gVarK1111111111111110 = cVar4.k(eVar116.j(2));
            n.g gVarK1111111111111111 = cVar4.k(eVar116.j(3));
            n.g gVarK1111111111111112 = cVar4.k(eVar116.j(4));
            n.g gVarK1111111111111113 = cVar4.k(eVar116.j(5));
            n.b bVarL11111111 = cVar4.l();
            double d11111 = radians18;
            double dSin18 = Math.sin(d11111);
            double d11112 = iE18;
            bVarL11111111.d.g(gVarK1111111111111111, 0.5f);
            bVarL11111111.d.g(gVarK1111111111111113, 0.5f);
            bVarL11111111.d.g(gVarK111111111111117, -0.5f);
            bVarL11111111.d.g(gVarK111111111111119, -0.5f);
            bVarL11111111.f7174b = -((float) (dSin18 * d11112));
            cVar4.c(bVarL11111111);
            n.b bVarL11111112 = cVar4.l();
            float fCos18 = (float) (Math.cos(d11111) * d11112);
            bVarL11111112.d.g(gVarK1111111111111110, 0.5f);
            bVarL11111112.d.g(gVarK1111111111111112, 0.5f);
            bVarL11111112.d.g(gVarK111111111111116, -0.5f);
            bVarL11111112.d.g(gVarK111111111111118, -0.5f);
            bVarL11111112.f7174b = -fCos18;
            cVar4.c(bVarL11111112);
        }
        this.f8038k = false;
        this.f8040l = false;
    }

    public boolean c() {
        return this.f8036i0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:222:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:229:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:231:0x0401  */
    /* JADX WARN: Code duplicated, block: B:240:0x041e  */
    /* JADX WARN: Code duplicated, block: B:257:0x0451  */
    /* JADX WARN: Code duplicated, block: B:259:0x0457  */
    /* JADX WARN: Code duplicated, block: B:270:0x046c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0476  */
    /* JADX WARN: Code duplicated, block: B:277:0x047a  */
    /* JADX WARN: Code duplicated, block: B:278:0x047c  */
    /* JADX WARN: Code duplicated, block: B:281:0x0484  */
    /* JADX WARN: Code duplicated, block: B:287:0x0492 A[PHI: r0
      0x0492: PHI (r0v15 int) = (r0v14 int), (r0v19 int), (r0v19 int), (r0v19 int) binds: [B:280:0x0482, B:282:0x0488, B:283:0x048a, B:285:0x048e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:290:0x04a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:292:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:294:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:303:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:337:0x0522  */
    public final void d(n.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, n.g gVar, n.g gVar2, d dVar, boolean z14, c cVar2, c cVar3, int i7, int i10, int i11, int i12, float f2, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i13, int i14, int i15, int i16, float f10, boolean z20) {
        boolean z21;
        boolean z22;
        int iMin;
        boolean z23;
        int i17;
        int i18;
        boolean z24;
        n.g gVarK;
        n.g gVarK2;
        c cVar4;
        n.g gVar3;
        int i19;
        int i20;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        e eVar;
        boolean z29;
        int iMin2;
        boolean z30;
        int i21;
        int iE;
        int i22;
        int i23;
        HashSet hashSet;
        boolean z31;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z32;
        boolean z33;
        int i29;
        cVar = cVar;
        int i30 = i15;
        int i31 = i16;
        n.g gVarK3 = cVar.k(cVar2);
        n.g gVarK4 = cVar.k(cVar3);
        n.g gVarK5 = cVar.k(cVar2.f8013f);
        n.g gVarK6 = cVar.k(cVar3.f8013f);
        boolean zH = cVar2.h();
        boolean zH2 = cVar3.h();
        boolean zH3 = this.Q.h();
        int i32 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i32++;
        }
        int i33 = i32;
        int i34 = z15 ? 3 : i13;
        int iOrdinal = dVar.ordinal();
        boolean z34 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i34 == 4) ? false : true;
        int i35 = this.f8033h;
        if (i35 == -1 || !z10) {
            i35 = i10;
            z21 = z34;
        } else {
            this.f8033h = -1;
            z21 = false;
        }
        int i36 = this.f8035i;
        if (i36 == -1 || z10) {
            z22 = z21;
        } else {
            this.f8035i = -1;
            i35 = i36;
            z22 = false;
        }
        boolean z35 = z22;
        if (this.f8036i0 == 8) {
            z23 = false;
            iMin = 0;
        } else {
            iMin = i35;
            z23 = z35;
        }
        if (z20) {
            if (!zH && !zH2 && !zH3) {
                cVar.d(gVarK3, i7);
            } else if (zH && !zH2) {
                i17 = 8;
                cVar.e(gVarK3, gVarK5, cVar2.e(), 8);
            }
            i17 = 8;
        } else {
            i17 = 8;
        }
        if (z23 != 0) {
            if (i33 == 2 || z15 || !(i34 == 1 || i34 == 0)) {
                if (i30 == -2) {
                    i30 = iMin;
                }
                if (i31 == -2) {
                    i31 = iMin;
                }
                if (iMin > 0 && i34 != 1) {
                    iMin = 0;
                }
                if (i30 > 0) {
                    cVar.f(gVarK4, gVarK3, i30, 8);
                    iMin = Math.max(iMin, i30);
                }
                if (i31 > 0) {
                    if (!z11 || i34 != 1) {
                        cVar.g(gVarK4, gVarK3, i31, 8);
                    }
                    iMin = Math.min(iMin, i31);
                }
                if (i34 == 1) {
                    if (z11) {
                        cVar.e(gVarK4, gVarK3, iMin, 8);
                    } else if (z17) {
                        cVar.e(gVarK4, gVarK3, iMin, 5);
                        cVar.g(gVarK4, gVarK3, iMin, 8);
                    } else {
                        cVar.e(gVarK4, gVarK3, iMin, 5);
                        cVar.g(gVarK4, gVarK3, iMin, 8);
                    }
                } else if (i34 == 2) {
                    int i37 = cVar2.f8012e;
                    if (i37 == 3 || i37 == 5) {
                        gVarK = cVar.k(this.V.j(3));
                        gVarK2 = cVar.k(this.V.j(5));
                    } else {
                        gVarK = cVar.k(this.V.j(2));
                        gVarK2 = cVar.k(this.V.j(4));
                    }
                    n.b bVarL = cVar.l();
                    int i38 = i30;
                    bVarL.d.g(gVarK4, -1.0f);
                    bVarL.d.g(gVarK3, 1.0f);
                    bVarL.d.g(gVarK2, f10);
                    bVarL.d.g(gVarK, -f10);
                    cVar.c(bVarL);
                    if (z11) {
                        z23 = false;
                    }
                    z24 = z13;
                    i18 = i38;
                } else {
                    i18 = i30;
                    z24 = true;
                }
            } else {
                int iMax = Math.max(i30, iMin);
                if (i31 > 0) {
                    iMax = Math.min(i31, iMax);
                }
                cVar.e(gVarK4, gVarK3, iMax, 8);
                z24 = z13;
                i18 = i30;
                z23 = false;
            }
            if (z20 || z17) {
                boolean z36 = z24;
                if (i33 >= 2 && z11 && z36) {
                    cVar.f(gVarK3, gVar, 0, 8);
                    c cVar5 = this.N;
                    boolean z37 = z10 || cVar5.f8013f == null;
                    if (!z10 && (cVar4 = cVar5.f8013f) != null) {
                        e eVar2 = cVar4.d;
                        if (eVar2.Y != 0.0f) {
                            d[] dVarArr = eVar2.U;
                            d dVar2 = dVarArr[0];
                            d dVar3 = d.f8019c;
                            if (dVar2 == dVar3 && dVarArr[1] == dVar3) {
                                z37 = true;
                            } else {
                                z37 = false;
                            }
                        } else {
                            z37 = false;
                        }
                    }
                    if (z37) {
                        cVar.f(gVar2, gVarK4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (zH || zH2 || zH3) {
                if (zH && !zH2) {
                    cVar3 = cVar3;
                    gVarK4 = gVarK4;
                    z24 = z24;
                    gVar3 = gVarK6;
                    z29 = z11;
                    i29 = (z11 && (cVar2.f8013f.d instanceof a)) ? 8 : 5;
                } else if (zH || !zH2) {
                    gVar3 = gVarK6;
                    if (zH && zH2) {
                        e eVar3 = cVar2.f8013f.d;
                        e eVar4 = cVar3.f8013f.d;
                        z24 = z24;
                        e eVar5 = this.V;
                        int i39 = 6;
                        if (z23) {
                            if (i34 == 0) {
                                if (i31 != 0 || i18 != 0) {
                                    i27 = 5;
                                    i28 = 5;
                                    z32 = true;
                                    z33 = false;
                                    z26 = true;
                                } else if (gVarK5.f7201f && gVar3.f7201f) {
                                    cVar.e(gVarK3, gVarK5, cVar2.e(), 8);
                                    cVar.e(gVarK4, gVar3, -cVar3.e(), 8);
                                    return;
                                } else {
                                    i27 = 8;
                                    i28 = 8;
                                    z32 = false;
                                    z33 = true;
                                    z26 = false;
                                }
                                if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                    cVar = cVar;
                                    i34 = i34;
                                    gVarK3 = gVarK3;
                                    gVarK4 = gVarK4;
                                    z27 = z33;
                                    gVar2 = gVar2;
                                    i19 = i27;
                                    gVarK5 = gVarK5;
                                    i39 = 6;
                                    z25 = z32;
                                    i20 = 4;
                                } else {
                                    cVar = cVar;
                                    gVarK3 = gVarK3;
                                    gVarK4 = gVarK4;
                                    z27 = z33;
                                    i19 = i27;
                                    gVarK5 = gVarK5;
                                    i39 = 6;
                                    z25 = z32;
                                    i20 = i28;
                                    i34 = i34;
                                    gVar2 = gVar2;
                                }
                            } else {
                                if (i34 == 2) {
                                    if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                        i19 = 5;
                                    } else {
                                        cVar = cVar;
                                        i34 = i34;
                                        gVarK3 = gVarK3;
                                        gVarK4 = gVarK4;
                                        gVarK5 = gVarK5;
                                        i39 = 6;
                                        i19 = 5;
                                        i20 = 5;
                                    }
                                    z25 = true;
                                    z26 = true;
                                    z27 = false;
                                    gVar2 = gVar2;
                                } else if (i34 == 1) {
                                    i19 = 8;
                                } else if (i34 == 3) {
                                    i34 = i34;
                                    if (this.A != -1) {
                                        if (z15) {
                                            if (i14 == 2 || i14 == 1) {
                                                i25 = 5;
                                                i26 = 4;
                                            } else {
                                                i25 = 8;
                                                i26 = 5;
                                            }
                                            i20 = i26;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                        } else {
                                            if (i31 > 0) {
                                                cVar = cVar;
                                                gVar2 = gVar2;
                                                gVarK3 = gVarK3;
                                                gVarK4 = gVarK4;
                                                gVarK5 = gVarK5;
                                                i39 = 6;
                                                i19 = 5;
                                            } else if (i31 != 0 || i18 != 0) {
                                                cVar = cVar;
                                                gVar2 = gVar2;
                                                gVarK3 = gVarK3;
                                                gVarK4 = gVarK4;
                                                gVarK5 = gVarK5;
                                                i39 = 6;
                                                i19 = 5;
                                                i20 = 4;
                                            } else if (z18) {
                                                i25 = (eVar3 == eVar5 || eVar4 == eVar5) ? 5 : 4;
                                                i20 = 4;
                                                z25 = true;
                                                z26 = true;
                                                z27 = true;
                                            } else {
                                                cVar = cVar;
                                                gVar2 = gVar2;
                                                gVarK3 = gVarK3;
                                                gVarK4 = gVarK4;
                                                gVarK5 = gVarK5;
                                                i39 = 6;
                                                i19 = 5;
                                                i20 = 8;
                                            }
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                        }
                                        i19 = i25;
                                        cVar = cVar;
                                    } else if (z18) {
                                        cVar = cVar;
                                        gVar2 = gVar2;
                                        gVarK3 = gVarK3;
                                        gVarK4 = gVarK4;
                                        gVarK5 = gVarK5;
                                        i19 = 8;
                                        i39 = z11 ? 5 : 4;
                                    } else {
                                        cVar = cVar;
                                        gVar2 = gVar2;
                                        gVarK3 = gVarK3;
                                        gVarK4 = gVarK4;
                                        gVarK5 = gVarK5;
                                        i19 = 8;
                                        i39 = 8;
                                    }
                                    i20 = 5;
                                    z25 = true;
                                    z26 = true;
                                    z27 = true;
                                } else {
                                    i19 = 5;
                                    i20 = 4;
                                    z25 = false;
                                    z26 = false;
                                }
                                i20 = 4;
                                z25 = true;
                                z26 = true;
                                z27 = false;
                                gVar2 = gVar2;
                            }
                            if (z26 || gVarK5 != gVar3 || eVar3 == eVar5) {
                                z28 = true;
                            } else {
                                z26 = false;
                                z28 = false;
                            }
                            if (z25) {
                                if (z23 && !z16 && !z18 && gVarK5 == gVar && gVar3 == gVar2) {
                                    i39 = 8;
                                    z29 = false;
                                    i24 = 8;
                                    z31 = false;
                                } else {
                                    z29 = z11;
                                    z31 = z28;
                                    i24 = i19;
                                }
                                n.g gVar4 = gVarK5;
                                eVar = eVar4;
                                cVar.b(gVarK3, gVar4, cVar2.e(), f2, gVar3, gVarK4, cVar3.e(), i39);
                                gVarK5 = gVar4;
                                i19 = i24;
                                z28 = z31;
                            } else {
                                eVar = eVar4;
                                z29 = z11;
                            }
                            if (this.f8036i0 != 8 && ((hashSet = cVar3.f8009a) == null || hashSet.size() <= 0)) {
                                return;
                            }
                            if (z26) {
                                if (z29 && gVarK5 != gVar3 && !z23 && ((eVar3 instanceof a) || (eVar instanceof a))) {
                                    i19 = 6;
                                }
                                cVar.f(gVarK3, gVarK5, cVar2.e(), i19);
                                cVar.g(gVarK4, gVar3, -cVar3.e(), i19);
                            }
                            if (z29 || !z19 || (eVar3 instanceof a) || (eVar instanceof a) || eVar == eVar5) {
                                iMin2 = i20;
                                z30 = z28;
                            } else {
                                iMin2 = 6;
                                i19 = 6;
                                z30 = true;
                            }
                            if (z30) {
                                if (z27 && (!z18 || z12)) {
                                    if (eVar3 != eVar5 && eVar != eVar5) {
                                        i39 = iMin2;
                                    }
                                    if ((eVar3 instanceof i) || (eVar instanceof i)) {
                                        i39 = 5;
                                    }
                                    if ((eVar3 instanceof a) || (eVar instanceof a)) {
                                        i39 = 5;
                                    }
                                    if (z18) {
                                        i23 = 5;
                                    } else {
                                        i23 = i39;
                                    }
                                    iMin2 = Math.max(i23, iMin2);
                                }
                                if (z29) {
                                    iMin2 = Math.min(i19, iMin2);
                                    if (z15 || z18 || !(eVar3 == eVar5 || eVar == eVar5)) {
                                        i22 = iMin2;
                                    } else {
                                        i22 = 4;
                                    }
                                } else {
                                    i22 = iMin2;
                                }
                                cVar.e(gVarK3, gVarK5, cVar2.e(), i22);
                                cVar.e(gVarK4, gVar3, -cVar3.e(), i22);
                            }
                            if (z29) {
                                if (gVar == gVarK5) {
                                    iE = cVar2.e();
                                } else {
                                    iE = 0;
                                }
                                if (gVarK5 != gVar) {
                                    cVar.f(gVarK3, gVar, iE, 5);
                                }
                            }
                            if (z29 || !z23 || i11 != 0 || i18 != 0) {
                                i21 = 5;
                            } else if (z23 && i34 == 3) {
                                cVar.f(gVarK4, gVarK3, 0, 8);
                                i21 = 5;
                            } else {
                                i21 = 5;
                                cVar.f(gVarK4, gVarK3, 0, 5);
                            }
                        } else {
                            if (gVarK5.f7201f && gVar3.f7201f) {
                                cVar.b(gVarK3, gVarK5, cVar2.e(), f2, gVar3, gVarK4, cVar3.e(), 8);
                                if (z11 && z24) {
                                    int iE2 = cVar3.f8013f != null ? cVar3.e() : 0;
                                    if (gVar3 != gVar2) {
                                        cVar.f(gVar2, gVarK4, iE2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i19 = 5;
                            i20 = 4;
                            z25 = true;
                            z26 = true;
                        }
                        z27 = false;
                        if (z26) {
                            z28 = true;
                        } else {
                            z28 = true;
                        }
                        if (z25) {
                            if (z23) {
                                z29 = z11;
                                z31 = z28;
                                i24 = i19;
                            } else {
                                z29 = z11;
                                z31 = z28;
                                i24 = i19;
                            }
                            n.g gVar5 = gVarK5;
                            eVar = eVar4;
                            cVar.b(gVarK3, gVar5, cVar2.e(), f2, gVar3, gVarK4, cVar3.e(), i39);
                            gVarK5 = gVar5;
                            i19 = i24;
                            z28 = z31;
                        } else {
                            eVar = eVar4;
                            z29 = z11;
                        }
                        if (this.f8036i0 != 8) {
                        }
                        if (z26) {
                            if (z29) {
                                i19 = 6;
                            }
                            cVar.f(gVarK3, gVarK5, cVar2.e(), i19);
                            cVar.g(gVarK4, gVar3, -cVar3.e(), i19);
                        }
                        if (z29) {
                            iMin2 = i20;
                            z30 = z28;
                        } else {
                            iMin2 = i20;
                            z30 = z28;
                        }
                        if (z30) {
                            if (z27) {
                                if (eVar3 != eVar5) {
                                    i39 = iMin2;
                                }
                                if (eVar3 instanceof i) {
                                    i39 = 5;
                                } else {
                                    i39 = 5;
                                }
                                if (eVar3 instanceof a) {
                                    i39 = 5;
                                } else {
                                    i39 = 5;
                                }
                                if (z18) {
                                    i23 = 5;
                                } else {
                                    i23 = i39;
                                }
                                iMin2 = Math.max(i23, iMin2);
                            }
                            if (z29) {
                                iMin2 = Math.min(i19, iMin2);
                                if (z15) {
                                    i22 = iMin2;
                                } else {
                                    i22 = iMin2;
                                }
                            } else {
                                i22 = iMin2;
                            }
                            cVar.e(gVarK3, gVarK5, cVar2.e(), i22);
                            cVar.e(gVarK4, gVar3, -cVar3.e(), i22);
                        }
                        if (z29) {
                            if (gVar == gVarK5) {
                                iE = cVar2.e();
                            } else {
                                iE = 0;
                            }
                            if (gVarK5 != gVar) {
                                cVar.f(gVarK3, gVar, iE, 5);
                            }
                        }
                        if (z29) {
                            i21 = 5;
                        } else {
                            i21 = 5;
                        }
                    }
                    i29 = i21;
                } else {
                    gVar3 = gVarK6;
                    cVar.e(gVarK4, gVar3, -cVar3.e(), 8);
                    if (z11) {
                        cVar.f(gVarK3, gVar, 0, 5);
                        cVar3 = cVar3;
                        i21 = 5;
                        gVarK4 = gVarK4;
                        z24 = z24;
                    }
                    z29 = z11;
                    i29 = i21;
                }
                if (z29 || !z24) {
                    return;
                }
                int iE3 = cVar3.f8013f != null ? cVar3.e() : 0;
                if (gVar3 != gVar2) {
                    cVar.f(gVar2, gVarK4, iE3, i29);
                    return;
                }
                return;
            }
            gVar3 = gVarK6;
            i21 = 5;
            z29 = z11;
            i29 = i21;
            if (z29) {
                return;
            } else {
                return;
            }
        }
        if (z14) {
            cVar.e(gVarK4, gVarK3, 0, 3);
            if (i11 > 0) {
                cVar.f(gVarK4, gVarK3, i11, i17);
            }
            if (i12 < Integer.MAX_VALUE) {
                cVar.g(gVarK4, gVarK3, i12, i17);
            }
        } else {
            cVar.e(gVarK4, gVarK3, iMin, i17);
        }
        z24 = z13;
        i18 = i30;
        if (z20) {
        }
        boolean z38 = z24;
        if (i33 >= 2) {
        }
    }

    public final void e(int i7, e eVar, int i10, int i11) {
        boolean z10;
        if (i7 == 7) {
            if (i10 != 7) {
                if (i10 == 2 || i10 == 4) {
                    e(2, eVar, i10, 0);
                    e(4, eVar, i10, 0);
                    j(7).a(eVar.j(i10), 0);
                    return;
                } else {
                    if (i10 == 3 || i10 == 5) {
                        e(3, eVar, i10, 0);
                        e(5, eVar, i10, 0);
                        j(7).a(eVar.j(i10), 0);
                        return;
                    }
                    return;
                }
            }
            c cVarJ = j(2);
            c cVarJ2 = j(4);
            c cVarJ3 = j(3);
            c cVarJ4 = j(5);
            boolean z11 = true;
            if ((cVarJ == null || !cVarJ.h()) && (cVarJ2 == null || !cVarJ2.h())) {
                e(2, eVar, 2, 0);
                e(4, eVar, 4, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((cVarJ3 == null || !cVarJ3.h()) && (cVarJ4 == null || !cVarJ4.h())) {
                e(3, eVar, 3, 0);
                e(5, eVar, 5, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                j(7).a(eVar.j(7), 0);
                return;
            } else if (z10) {
                j(8).a(eVar.j(8), 0);
                return;
            } else {
                if (z11) {
                    j(9).a(eVar.j(9), 0);
                    return;
                }
                return;
            }
        }
        if (i7 == 8 && (i10 == 2 || i10 == 4)) {
            c cVarJ5 = j(2);
            c cVarJ6 = eVar.j(i10);
            c cVarJ7 = j(4);
            cVarJ5.a(cVarJ6, 0);
            cVarJ7.a(cVarJ6, 0);
            j(8).a(cVarJ6, 0);
            return;
        }
        if (i7 == 9 && (i10 == 3 || i10 == 5)) {
            c cVarJ8 = eVar.j(i10);
            j(3).a(cVarJ8, 0);
            j(5).a(cVarJ8, 0);
            j(9).a(cVarJ8, 0);
            return;
        }
        if (i7 == 8 && i10 == 8) {
            j(2).a(eVar.j(2), 0);
            j(4).a(eVar.j(4), 0);
            j(8).a(eVar.j(i10), 0);
            return;
        }
        if (i7 == 9 && i10 == 9) {
            j(3).a(eVar.j(3), 0);
            j(5).a(eVar.j(5), 0);
            j(9).a(eVar.j(i10), 0);
            return;
        }
        c cVarJ9 = j(i7);
        c cVarJ10 = eVar.j(i10);
        if (cVarJ9.i(cVarJ10)) {
            if (i7 == 6) {
                c cVarJ11 = j(3);
                c cVarJ12 = j(5);
                if (cVarJ11 != null) {
                    cVarJ11.j();
                }
                if (cVarJ12 != null) {
                    cVarJ12.j();
                }
            } else if (i7 == 3 || i7 == 5) {
                c cVarJ13 = j(6);
                if (cVarJ13 != null) {
                    cVarJ13.j();
                }
                c cVarJ14 = j(7);
                if (cVarJ14.f8013f != cVarJ10) {
                    cVarJ14.j();
                }
                c cVarF = j(i7).f();
                c cVarJ15 = j(9);
                if (cVarJ15.h()) {
                    cVarF.j();
                    cVarJ15.j();
                }
            } else if (i7 == 2 || i7 == 4) {
                c cVarJ16 = j(7);
                if (cVarJ16.f8013f != cVarJ10) {
                    cVarJ16.j();
                }
                c cVarF2 = j(i7).f();
                c cVarJ17 = j(8);
                if (cVarJ17.h()) {
                    cVarF2.j();
                    cVarJ17.j();
                }
            }
            cVarJ9.a(cVarJ10, i11);
        }
    }

    public final void f(c cVar, c cVar2, int i7) {
        if (cVar.d == this) {
            e(cVar.f8012e, cVar2.d, cVar2.f8012e, i7);
        }
    }

    public void g(e eVar, HashMap map) {
        this.f8046o = eVar.f8046o;
        this.f8048p = eVar.f8048p;
        this.f8052r = eVar.f8052r;
        this.f8054s = eVar.f8054s;
        int[] iArr = eVar.f8056t;
        int i7 = iArr[0];
        int[] iArr2 = this.f8056t;
        iArr2[0] = i7;
        iArr2[1] = iArr[1];
        this.f8058u = eVar.f8058u;
        this.f8059v = eVar.f8059v;
        this.f8061x = eVar.f8061x;
        this.f8062y = eVar.f8062y;
        this.f8063z = eVar.f8063z;
        this.A = eVar.A;
        this.B = eVar.B;
        int[] iArr3 = eVar.C;
        this.C = Arrays.copyOf(iArr3, iArr3.length);
        this.D = eVar.D;
        this.E = eVar.E;
        this.F = eVar.F;
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.U = (d[]) Arrays.copyOf(this.U, 2);
        this.V = this.V == null ? null : (e) map.get(eVar.V);
        this.W = eVar.W;
        this.X = eVar.X;
        this.Y = eVar.Y;
        this.Z = eVar.Z;
        this.f8022a0 = eVar.f8022a0;
        this.f8024b0 = eVar.f8024b0;
        this.f8026c0 = eVar.f8026c0;
        this.d0 = eVar.d0;
        this.f8028e0 = eVar.f8028e0;
        this.f8030f0 = eVar.f8030f0;
        this.f8032g0 = eVar.f8032g0;
        this.f8034h0 = eVar.f8034h0;
        this.f8036i0 = eVar.f8036i0;
        this.f8037j0 = eVar.f8037j0;
        this.f8039k0 = eVar.f8039k0;
        this.f8041l0 = eVar.f8041l0;
        this.f8043m0 = eVar.f8043m0;
        float[] fArr = eVar.f8045n0;
        float f2 = fArr[0];
        float[] fArr2 = this.f8045n0;
        fArr2[0] = f2;
        fArr2[1] = fArr[1];
        e[] eVarArr = eVar.f8047o0;
        e eVar2 = eVarArr[0];
        e[] eVarArr2 = this.f8047o0;
        eVarArr2[0] = eVar2;
        eVarArr2[1] = eVarArr[1];
        e[] eVarArr3 = eVar.f8049p0;
        e eVar3 = eVarArr3[0];
        e[] eVarArr4 = this.f8049p0;
        eVarArr4[0] = eVar3;
        eVarArr4[1] = eVarArr3[1];
        e eVar4 = eVar.f8051q0;
        this.f8051q0 = eVar4 == null ? null : (e) map.get(eVar4);
        e eVar5 = eVar.f8053r0;
        this.f8053r0 = eVar5 != null ? (e) map.get(eVar5) : null;
    }

    public final void h(n.c cVar) {
        cVar.k(this.J);
        cVar.k(this.K);
        cVar.k(this.L);
        cVar.k(this.M);
        if (this.f8026c0 > 0) {
            cVar.k(this.N);
        }
    }

    public final void i() {
        if (this.d == null) {
            q.k kVar = new q.k(this);
            kVar.f8356h.f8331e = 4;
            kVar.f8357i.f8331e = 5;
            kVar.f8354f = 0;
            this.d = kVar;
        }
        if (this.f8027e == null) {
            q.m mVar = new q.m(this);
            q.f fVar = new q.f(mVar);
            mVar.f8343k = fVar;
            mVar.f8344l = null;
            mVar.f8356h.f8331e = 6;
            mVar.f8357i.f8331e = 7;
            fVar.f8331e = 8;
            mVar.f8354f = 1;
            this.f8027e = mVar;
        }
    }

    public c j(int i7) {
        switch (n.f.c(i7)) {
            case 0:
                return null;
            case 1:
                return this.J;
            case 2:
                return this.K;
            case 3:
                return this.L;
            case 4:
                return this.M;
            case 5:
                return this.N;
            case 6:
                return this.Q;
            case 7:
                return this.O;
            case 8:
                return this.P;
            default:
                throw new AssertionError(okio.a.u(i7));
        }
    }

    public final d k(int i7) {
        if (i7 == 0) {
            return this.U[0];
        }
        if (i7 == 1) {
            return this.U[1];
        }
        return null;
    }

    public final int l() {
        if (this.f8036i0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final e m(int i7) {
        c cVar;
        c cVar2;
        if (i7 != 0) {
            if (i7 == 1 && (cVar2 = (cVar = this.M).f8013f) != null && cVar2.f8013f == cVar) {
                return cVar2.d;
            }
            return null;
        }
        c cVar3 = this.L;
        c cVar4 = cVar3.f8013f;
        if (cVar4 == null || cVar4.f8013f != cVar3) {
            return null;
        }
        return cVar4.d;
    }

    public final e n(int i7) {
        c cVar;
        c cVar2;
        if (i7 != 0) {
            if (i7 == 1 && (cVar2 = (cVar = this.K).f8013f) != null && cVar2.f8013f == cVar) {
                return cVar2.d;
            }
            return null;
        }
        c cVar3 = this.J;
        c cVar4 = cVar3.f8013f;
        if (cVar4 == null || cVar4.f8013f != cVar3) {
            return null;
        }
        return cVar4.d;
    }

    public void o(StringBuilder sb) {
        StringBuilder sbO = okio.a.o(new StringBuilder("  "), this.j, ":{\n", sb, "    actualWidth:");
        sbO.append(this.W);
        sb.append(sbO.toString());
        sb.append(StringUtils.LF);
        sb.append("    actualHeight:" + this.X);
        sb.append(StringUtils.LF);
        sb.append("    actualLeft:" + this.f8022a0);
        sb.append(StringUtils.LF);
        sb.append("    actualTop:" + this.f8024b0);
        sb.append(StringUtils.LF);
        q(sb, "left", this.J);
        q(sb, "top", this.K);
        q(sb, "right", this.L);
        q(sb, "bottom", this.M);
        q(sb, "baseline", this.N);
        q(sb, "centerX", this.O);
        q(sb, "centerY", this.P);
        int i7 = this.W;
        int i10 = this.d0;
        int i11 = this.C[0];
        int i12 = this.f8058u;
        int i13 = this.f8052r;
        float f2 = this.f8060w;
        float[] fArr = this.f8045n0;
        float f10 = fArr[0];
        p(sb, "    width", i7, i10, i11, i12, i13, f2);
        int i14 = this.X;
        int i15 = this.f8028e0;
        int i16 = this.C[1];
        int i17 = this.f8061x;
        int i18 = this.f8054s;
        float f11 = this.f8063z;
        float f12 = fArr[1];
        p(sb, "    height", i14, i15, i16, i17, i18, f11);
        float f13 = this.Y;
        int i19 = this.Z;
        if (f13 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f13);
            sb.append(",");
            sb.append(i19);
            sb.append("");
            sb.append("],\n");
        }
        I(sb, "    horizontalBias", this.f8030f0, 0.5f);
        I(sb, "    verticalBias", this.f8032g0, 0.5f);
        H(sb, this.f8041l0, 0, "    horizontalChainStyle");
        H(sb, this.f8043m0, 0, "    verticalChainStyle");
        sb.append("  }");
    }

    public final int r() {
        if (this.f8036i0 == 8) {
            return 0;
        }
        return this.W;
    }

    public final int s() {
        e eVar = this.V;
        return (eVar == null || !(eVar instanceof f)) ? this.f8022a0 : ((f) eVar).B0 + this.f8022a0;
    }

    public final int t() {
        e eVar = this.V;
        return (eVar == null || !(eVar instanceof f)) ? this.f8024b0 : ((f) eVar).C0 + this.f8024b0;
    }

    public String toString() {
        StringBuilder sbA = n.f.a("");
        sbA.append(this.f8039k0 != null ? a0.c.q(new StringBuilder("id: "), this.f8039k0, StringUtils.SPACE) : "");
        sbA.append("(");
        sbA.append(this.f8022a0);
        sbA.append(", ");
        sbA.append(this.f8024b0);
        sbA.append(") - (");
        sbA.append(this.W);
        sbA.append(" x ");
        return okio.a.l(sbA, this.X, ")");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
    public final boolean u(int i7) {
        if (i7 == 0) {
            if ((this.J.f8013f != null ? 1 : 0) + (this.L.f8013f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.K.f8013f != null ? 1 : 0) + (this.M.f8013f != null ? 1 : 0) + (this.N.f8013f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public final boolean v(int i7, int i10) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        if (i7 == 0) {
            c cVar5 = this.J;
            c cVar6 = cVar5.f8013f;
            if (cVar6 == null || !cVar6.f8011c || (cVar4 = (cVar3 = this.L).f8013f) == null || !cVar4.f8011c) {
                return false;
            }
            return (cVar4.d() - cVar3.e()) - (cVar5.e() + cVar5.f8013f.d()) >= i10;
        }
        c cVar7 = this.K;
        c cVar8 = cVar7.f8013f;
        if (cVar8 == null || !cVar8.f8011c || (cVar2 = (cVar = this.M).f8013f) == null || !cVar2.f8011c) {
            return false;
        }
        return (cVar2.d() - cVar.e()) - (cVar7.e() + cVar7.f8013f.d()) >= i10;
    }

    public final void w(int i7, e eVar, int i10, int i11, int i12) {
        j(i7).b(eVar.j(i10), i11, i12, true);
    }

    public final boolean x(int i7) {
        c cVar;
        c cVar2;
        int i10 = i7 * 2;
        c[] cVarArr = this.R;
        c cVar3 = cVarArr[i10];
        c cVar4 = cVar3.f8013f;
        return (cVar4 == null || cVar4.f8013f == cVar3 || (cVar2 = (cVar = cVarArr[i10 + 1]).f8013f) == null || cVar2.f8013f != cVar) ? false : true;
    }

    public final boolean y() {
        c cVar = this.J;
        c cVar2 = cVar.f8013f;
        if (cVar2 != null && cVar2.f8013f == cVar) {
            return true;
        }
        c cVar3 = this.L;
        c cVar4 = cVar3.f8013f;
        return cVar4 != null && cVar4.f8013f == cVar3;
    }

    public final boolean z() {
        c cVar = this.K;
        c cVar2 = cVar.f8013f;
        if (cVar2 != null && cVar2.f8013f == cVar) {
            return true;
        }
        c cVar3 = this.M;
        c cVar4 = cVar3.f8013f;
        return cVar4 != null && cVar4.f8013f == cVar3;
    }
}
