package o1;

import android.graphics.Color;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7514a = q8.b.n("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q8.b f7515b = q8.b.n("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q8.b f7516c = q8.b.n("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:189:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:211:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int[]] */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1 */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v4 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static m1.e a(p1.c cVar, com.airbnb.lottie.j jVar) {
        boolean z10;
        boolean z11;
        ?? r5;
        ?? r10;
        ?? r11;
        k1.b bVar;
        k1.b bVar2;
        k1.b bVar3;
        k1.b bVar4;
        ?? r12;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.j();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        boolean z12 = false;
        boolean z13 = true;
        float fG = 1.0f;
        String strI = "UNSET";
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        float fG5 = 0.0f;
        float fG6 = 0.0f;
        int iC = 0;
        boolean z14 = false;
        int i7 = 0;
        int iC2 = 0;
        int color = 0;
        boolean zF = false;
        int i10 = 1;
        ?? r43 = 1;
        String strI2 = null;
        String strI3 = null;
        k1.d dVar = null;
        n1.d dVar2 = null;
        f0.c cVar2 = null;
        k1.b bVarJ = null;
        long jH = 0;
        long jH2 = -1;
        k1.a aVar = null;
        androidx.emoji2.text.t tVar = null;
        while (cVar.E()) {
            switch (cVar.L(f7514a)) {
                case 0:
                    z10 = z13;
                    strI = cVar.I();
                    z13 = z10;
                    break;
                case 1:
                    z10 = z13;
                    jH = cVar.H();
                    z13 = z10;
                    break;
                case 2:
                    z10 = z13;
                    strI3 = cVar.I();
                    z13 = z10;
                    break;
                case 3:
                    z10 = z13;
                    z11 = z12;
                    int iH = cVar.H();
                    i7 = 7;
                    if (iH < 6) {
                        i7 = n.f.d(7)[iH];
                    }
                    z12 = z11;
                    z13 = z10;
                    break;
                case 4:
                    z10 = z13;
                    jH2 = cVar.H();
                    z13 = z10;
                    break;
                case 5:
                    z10 = z13;
                    iC = (int) (q1.g.c() * cVar.H());
                    z13 = z10;
                    break;
                case 6:
                    z10 = z13;
                    iC2 = (int) (q1.g.c() * cVar.H());
                    z13 = z10;
                    break;
                case 7:
                    z10 = z13;
                    color = Color.parseColor(cVar.I());
                    z13 = z10;
                    break;
                case 8:
                    z10 = z13;
                    dVar = c.a(cVar, jVar);
                    z13 = z10;
                    break;
                case 9:
                    z10 = z13;
                    z11 = z12;
                    int iH2 = cVar.H();
                    if (iH2 >= n.f.d(6).length) {
                        jVar.a("Unsupported matte type: " + iH2);
                    } else {
                        i10 = n.f.d(6)[iH2];
                        int iC3 = n.f.c(i10);
                        if (iC3 == 3) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (iC3 == 4) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.f2826o++;
                    }
                    z12 = z11;
                    z13 = z10;
                    break;
                case 10:
                    cVar.b();
                    while (cVar.E()) {
                        cVar.j();
                        k1.a aVar2 = null;
                        k1.a aVarL = null;
                        boolean zF2 = false;
                        ?? r13 = 0;
                        while (cVar.E()) {
                            String strT = cVar.T();
                            strT.getClass();
                            switch (strT.hashCode()) {
                                case 111:
                                    if (!strT.equals("o")) {
                                        r5 = -1;
                                    } else {
                                        r5 = 0;
                                    }
                                    break;
                                case 3588:
                                    if (!strT.equals("pt")) {
                                        r5 = -1;
                                    } else {
                                        r5 = z13;
                                    }
                                    break;
                                case 104433:
                                    if (!strT.equals("inv")) {
                                        r5 = -1;
                                    } else {
                                        r5 = 2;
                                    }
                                    break;
                                case 3357091:
                                    if (!strT.equals("mode")) {
                                        r5 = -1;
                                    } else {
                                        r5 = 3;
                                    }
                                    break;
                                default:
                                    r5 = -1;
                                    break;
                            }
                            switch (r5) {
                                case 0:
                                    aVarL = v1.h.l(cVar, jVar);
                                    break;
                                case 1:
                                    aVar2 = new k1.a(p.a(cVar, jVar, q1.g.c(), x.f7525a, false), 5);
                                    break;
                                case 2:
                                    zF2 = cVar.F();
                                    r13 = r13;
                                    break;
                                case 3:
                                    String strI4 = cVar.I();
                                    strI4.getClass();
                                    switch (strI4.hashCode()) {
                                        case 97:
                                            if (!strI4.equals("a")) {
                                                r10 = -1;
                                            } else {
                                                r10 = 0;
                                            }
                                            break;
                                        case 105:
                                            if (!strI4.equals("i")) {
                                                r10 = -1;
                                            } else {
                                                r10 = z13;
                                            }
                                            break;
                                        case 110:
                                            if (!strI4.equals("n")) {
                                                r10 = -1;
                                            } else {
                                                r10 = 2;
                                            }
                                            break;
                                        case 115:
                                            if (!strI4.equals("s")) {
                                                r10 = -1;
                                            } else {
                                                r10 = 3;
                                            }
                                            break;
                                        default:
                                            r10 = -1;
                                            break;
                                    }
                                    switch (r10) {
                                        case 0:
                                            r11 = z13;
                                            break;
                                        case 1:
                                            jVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            r11 = 3;
                                            break;
                                        case 2:
                                            r11 = 4;
                                            break;
                                        case 3:
                                            r11 = 2;
                                            break;
                                        default:
                                            q1.b.b("Unknown mask mode " + strT + ". Defaulting to Add.");
                                            r11 = z13;
                                            break;
                                    }
                                    r13 = r11;
                                    break;
                                default:
                                    cVar.N();
                                    r13 = r13;
                                    break;
                            }
                            z13 = z13;
                            r13 = r13;
                        }
                        cVar.o();
                        arrayList.add(new l1.f(r13 == true ? 1 : 0, aVar2, aVarL, zF2));
                        z13 = z13;
                    }
                    z10 = z13;
                    z11 = false;
                    jVar.f2826o += arrayList.size();
                    cVar.n();
                    z12 = z11;
                    z13 = z10;
                    break;
                case 11:
                    cVar.b();
                    while (cVar.E()) {
                        l1.b bVarA = g.a(cVar, jVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    cVar.n();
                    z10 = z13;
                    z11 = false;
                    z12 = z11;
                    z13 = z10;
                    break;
                case 12:
                    cVar.j();
                    k1.a aVar3 = aVar;
                    while (cVar.E()) {
                        int iL = cVar.L(f7515b);
                        if (iL == 0) {
                            aVar3 = new k1.a(p.a(cVar, jVar, q1.g.c(), h.f7493a, false), 6);
                        } else if (iL != z13) {
                            cVar.M();
                            cVar.N();
                        } else {
                            cVar.b();
                            if (cVar.E()) {
                                q8.b bVar5 = b.f7476a;
                                cVar.j();
                                androidx.emoji2.text.t tVar2 = null;
                                while (cVar.E()) {
                                    if (cVar.L(b.f7476a) != 0) {
                                        cVar.M();
                                        cVar.N();
                                    } else {
                                        cVar.j();
                                        k1.a aVarI = null;
                                        k1.a aVarI2 = null;
                                        k1.b bVarJ2 = null;
                                        k1.b bVarJ3 = null;
                                        while (cVar.E()) {
                                            int iL2 = cVar.L(b.f7477b);
                                            if (iL2 == 0) {
                                                aVarI = v1.h.i(cVar, jVar);
                                            } else if (iL2 == z13) {
                                                aVarI2 = v1.h.i(cVar, jVar);
                                            } else if (iL2 == 2) {
                                                bVarJ2 = v1.h.j(cVar, jVar, z13);
                                            } else if (iL2 != 3) {
                                                cVar.M();
                                                cVar.N();
                                            } else {
                                                bVarJ3 = v1.h.j(cVar, jVar, z13);
                                            }
                                        }
                                        cVar.o();
                                        tVar2 = new androidx.emoji2.text.t(aVarI, aVarI2, bVarJ2, bVarJ3, 5);
                                    }
                                }
                                cVar.o();
                                tVar = tVar2 == null ? new androidx.emoji2.text.t(null, null, null, null, 5) : tVar2;
                            }
                            while (cVar.E()) {
                                cVar.N();
                            }
                            cVar.n();
                        }
                    }
                    cVar.o();
                    aVar = aVar3;
                    z12 = false;
                    break;
                case 13:
                    cVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.E()) {
                        cVar.j();
                        while (cVar.E()) {
                            int iL3 = cVar.L(f7516c);
                            if (iL3 == 0) {
                                int iH3 = cVar.H();
                                if (iH3 == 29) {
                                    q8.b bVar6 = d.f7483a;
                                    dVar2 = null;
                                    while (cVar.E()) {
                                        if (cVar.L(d.f7483a) != 0) {
                                            cVar.M();
                                            cVar.N();
                                        } else {
                                            cVar.b();
                                            while (cVar.E()) {
                                                cVar.j();
                                                boolean z15 = z12;
                                                n1.d dVar3 = null;
                                                while (cVar.E()) {
                                                    int iL4 = cVar.L(d.f7484b);
                                                    if (iL4 == 0) {
                                                        z15 = cVar.H() == 0 ? z13 : z12;
                                                    } else if (iL4 != z13) {
                                                        cVar.M();
                                                        cVar.N();
                                                    } else if (z15) {
                                                        dVar3 = new n1.d(10, v1.h.j(cVar, jVar, z13));
                                                    } else {
                                                        cVar.N();
                                                    }
                                                }
                                                cVar.o();
                                                if (dVar3 != null) {
                                                    dVar2 = dVar3;
                                                }
                                            }
                                            cVar.n();
                                        }
                                    }
                                } else if (iH3 == 25) {
                                    i iVar = new i();
                                    while (cVar.E()) {
                                        if (cVar.L(i.f7495f) != 0) {
                                            cVar.M();
                                            cVar.N();
                                        } else {
                                            cVar.b();
                                            while (cVar.E()) {
                                                cVar.j();
                                                String strI5 = "";
                                                while (cVar.E()) {
                                                    int iL5 = cVar.L(i.f7496g);
                                                    if (iL5 == 0) {
                                                        strI5 = cVar.I();
                                                    } else if (iL5 == z13) {
                                                        strI5.getClass();
                                                        switch (strI5.hashCode()) {
                                                            case 353103893:
                                                                if (!strI5.equals("Distance")) {
                                                                    r12 = -1;
                                                                } else {
                                                                    r12 = z12;
                                                                }
                                                                break;
                                                            case 397447147:
                                                                if (!strI5.equals("Opacity")) {
                                                                    r12 = -1;
                                                                } else {
                                                                    r12 = z13;
                                                                }
                                                                break;
                                                            case 1041377119:
                                                                if (!strI5.equals("Direction")) {
                                                                    r12 = -1;
                                                                } else {
                                                                    r12 = 2;
                                                                }
                                                                break;
                                                            case 1379387491:
                                                                if (!strI5.equals("Shadow Color")) {
                                                                    r12 = -1;
                                                                } else {
                                                                    r12 = 3;
                                                                }
                                                                break;
                                                            case 1383710113:
                                                                if (!strI5.equals("Softness")) {
                                                                    r12 = -1;
                                                                } else {
                                                                    r12 = 4;
                                                                }
                                                                break;
                                                            default:
                                                                r12 = -1;
                                                                break;
                                                        }
                                                        switch (r12) {
                                                            case 0:
                                                                iVar.d = v1.h.j(cVar, jVar, z13);
                                                                break;
                                                            case 1:
                                                                iVar.f7498b = v1.h.j(cVar, jVar, z12);
                                                                break;
                                                            case 2:
                                                                iVar.f7499c = v1.h.j(cVar, jVar, z12);
                                                                break;
                                                            case 3:
                                                                iVar.f7497a = v1.h.i(cVar, jVar);
                                                                break;
                                                            case 4:
                                                                iVar.f7500e = v1.h.j(cVar, jVar, z13);
                                                                break;
                                                            default:
                                                                cVar.N();
                                                                break;
                                                        }
                                                    } else {
                                                        cVar.M();
                                                        cVar.N();
                                                    }
                                                }
                                                cVar.o();
                                            }
                                            cVar.n();
                                        }
                                    }
                                    k1.a aVar4 = iVar.f7497a;
                                    cVar2 = (aVar4 == null || (bVar = iVar.f7498b) == null || (bVar2 = iVar.f7499c) == null || (bVar3 = iVar.d) == null || (bVar4 = iVar.f7500e) == null) ? null : new f0.c(aVar4, bVar, bVar2, bVar3, bVar4, 4);
                                }
                            } else if (iL3 != z13) {
                                cVar.M();
                                cVar.N();
                            } else {
                                arrayList3.add(cVar.I());
                            }
                            z12 = false;
                        }
                        cVar.o();
                        z12 = false;
                    }
                    cVar.n();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    z12 = false;
                    break;
                case 14:
                    fG = (float) cVar.G();
                    break;
                case 15:
                    fG6 = (float) cVar.G();
                    break;
                case 16:
                    fG4 = (float) (cVar.G() * ((double) q1.g.c()));
                    break;
                case 17:
                    fG5 = (float) (cVar.G() * ((double) q1.g.c()));
                    break;
                case 18:
                    fG2 = (float) cVar.G();
                    break;
                case 19:
                    fG3 = (float) cVar.G();
                    break;
                case 20:
                    bVarJ = v1.h.j(cVar, jVar, z12);
                    break;
                case 21:
                    strI2 = cVar.I();
                    break;
                case 22:
                    zF = cVar.F();
                    break;
                case 23:
                    z14 = cVar.H() != z13 ? z12 : z13;
                    break;
                case 24:
                    int iH4 = cVar.H();
                    if (iH4 < n.f.d(18).length) {
                        r43 = n.f.d(18)[iH4];
                    } else {
                        jVar.a("Unsupported Blend Mode: " + iH4);
                        r43 = z13;
                    }
                    break;
                default:
                    cVar.M();
                    cVar.N();
                    z10 = z13;
                    z11 = z12;
                    z12 = z11;
                    z13 = z10;
                    break;
            }
        }
        cVar.o();
        ArrayList arrayList4 = new ArrayList();
        if (fG2 > 0.0f) {
            arrayList4.add(new r1.a(jVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(fG2)));
        }
        if (fG3 <= 0.0f) {
            fG3 = jVar.f2824m;
        }
        arrayList4.add(new r1.a(jVar, fValueOf2, fValueOf2, (Interpolator) null, fG2, Float.valueOf(fG3)));
        arrayList4.add(new r1.a(jVar, fValueOf, fValueOf, (Interpolator) null, fG3, Float.valueOf(Float.MAX_VALUE)));
        if (strI.endsWith(".ai") || "ai".equals(strI2)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        boolean z16 = z14;
        if (z16) {
            if (dVar == null) {
                dVar = new k1.d();
            }
            k1.d dVar4 = dVar;
            dVar4.j = z16;
            dVar = dVar4;
        }
        return new m1.e(arrayList2, jVar, strI, jH, i7, jH2, strI3, arrayList, dVar, iC, iC2, color, fG, fG6, fG4, fG5, aVar, tVar, arrayList4, i10, bVarJ, zF, dVar2, cVar2, r43 == true ? 1 : 0);
    }
}
