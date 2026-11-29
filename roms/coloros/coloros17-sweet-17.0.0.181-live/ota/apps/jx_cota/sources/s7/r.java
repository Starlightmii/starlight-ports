package s7;

import android.graphics.Color;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9087a = x1.i.h("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1.i f9088b = x1.i.h("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x1.i f9089c = x1.i.h("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:181:0x0379  */
    /* JADX WARN: Code duplicated, block: B:203:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static q7.e a(t7.b bVar, com.oplus.anim.a aVar) {
        boolean z10;
        boolean z11;
        ?? r5;
        ?? r10;
        ?? r11;
        o7.b bVar2;
        o7.b bVar3;
        o7.b bVar4;
        o7.b bVar5;
        ?? r12;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bVar.j();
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
        int i7 = 0;
        int iC2 = 0;
        int color = 0;
        boolean zF = false;
        int i10 = 1;
        String strI2 = null;
        String strI3 = null;
        r7.c cVar = null;
        f0.c cVar2 = null;
        o7.d dVarA = null;
        o7.b bVarG = null;
        long jH = 0;
        long jH2 = -1;
        o7.a aVar2 = null;
        androidx.emoji2.text.t tVar = null;
        while (bVar.E()) {
            switch (bVar.L(f9087a)) {
                case 0:
                    z10 = z13;
                    strI = bVar.I();
                    z13 = z10;
                    break;
                case 1:
                    z10 = z13;
                    jH = bVar.H();
                    z13 = z10;
                    break;
                case 2:
                    z10 = z13;
                    strI3 = bVar.I();
                    z13 = z10;
                    break;
                case 3:
                    z10 = z13;
                    z11 = z12;
                    int iH = bVar.H();
                    i7 = 7;
                    if (iH < 6) {
                        i7 = n.f.d(7)[iH];
                    }
                    z12 = z11;
                    z13 = z10;
                    break;
                case 4:
                    z10 = z13;
                    jH2 = bVar.H();
                    z13 = z10;
                    break;
                case 5:
                    z10 = z13;
                    iC = (int) (u7.f.c() * bVar.H());
                    z13 = z10;
                    break;
                case 6:
                    z10 = z13;
                    iC2 = (int) (u7.f.c() * bVar.H());
                    z13 = z10;
                    break;
                case 7:
                    z10 = z13;
                    color = Color.parseColor(bVar.I());
                    z13 = z10;
                    break;
                case 8:
                    z10 = z13;
                    dVarA = c.a(bVar, aVar);
                    z13 = z10;
                    break;
                case 9:
                    z10 = z13;
                    z11 = z12;
                    int iH2 = bVar.H();
                    if (iH2 >= n.f.d(6).length) {
                        aVar.a("Unsupported matte type: " + iH2);
                    } else {
                        i10 = n.f.d(6)[iH2];
                        int iC3 = n.f.c(i10);
                        if (iC3 == 3) {
                            aVar.a("Unsupported matte type: Luma");
                        } else if (iC3 == 4) {
                            aVar.a("Unsupported matte type: Luma Inverted");
                        }
                        aVar.f5143n++;
                    }
                    z12 = z11;
                    z13 = z10;
                    break;
                case 10:
                    bVar.b();
                    while (bVar.E()) {
                        bVar.j();
                        o7.a aVar3 = null;
                        o7.a aVarI = null;
                        boolean zF2 = false;
                        ?? r13 = 0;
                        while (bVar.E()) {
                            String strT = bVar.T();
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
                                    aVarI = androidx.appcompat.app.b.i(bVar, aVar);
                                    break;
                                case 1:
                                    aVar3 = new o7.a(q.a(bVar, aVar, u7.f.c(), x.f9095a, false), 5);
                                    break;
                                case 2:
                                    zF2 = bVar.F();
                                    r13 = r13;
                                    break;
                                case 3:
                                    String strI4 = bVar.I();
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
                                            aVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            r11 = 3;
                                            break;
                                        case 2:
                                            r11 = 4;
                                            break;
                                        case 3:
                                            r11 = 2;
                                            break;
                                        default:
                                            u7.c.b("Unknown mask mode " + strT + ". Defaulting to Add.");
                                            r11 = z13;
                                            break;
                                    }
                                    r13 = r11;
                                    break;
                                default:
                                    bVar.N();
                                    r13 = r13;
                                    break;
                            }
                            z13 = z13;
                            r13 = r13;
                        }
                        bVar.o();
                        arrayList.add(new p7.f(r13 == true ? 1 : 0, aVar3, aVarI, zF2));
                        z13 = z13;
                    }
                    z10 = z13;
                    z11 = false;
                    aVar.f5143n += arrayList.size();
                    bVar.n();
                    z12 = z11;
                    z13 = z10;
                    break;
                case 11:
                    bVar.b();
                    while (bVar.E()) {
                        p7.b bVarA = g.a(bVar, aVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    bVar.n();
                    z10 = z13;
                    z11 = false;
                    z12 = z11;
                    z13 = z10;
                    break;
                case 12:
                    bVar.j();
                    o7.a aVar4 = aVar2;
                    while (bVar.E()) {
                        int iL = bVar.L(f9088b);
                        if (iL == 0) {
                            aVar4 = new o7.a(q.a(bVar, aVar, u7.f.c(), h.f9063a, false), 6);
                        } else if (iL != z13) {
                            bVar.M();
                            bVar.N();
                        } else {
                            bVar.b();
                            if (bVar.E()) {
                                x1.i iVar = b.f9046a;
                                bVar.j();
                                androidx.emoji2.text.t tVar2 = null;
                                while (bVar.E()) {
                                    if (bVar.L(b.f9046a) != 0) {
                                        bVar.M();
                                        bVar.N();
                                    } else {
                                        bVar.j();
                                        o7.a aVarF = null;
                                        o7.a aVarF2 = null;
                                        o7.b bVarG2 = null;
                                        o7.b bVarG3 = null;
                                        while (bVar.E()) {
                                            int iL2 = bVar.L(b.f9047b);
                                            if (iL2 == 0) {
                                                aVarF = androidx.appcompat.app.b.f(bVar, aVar);
                                            } else if (iL2 == z13) {
                                                aVarF2 = androidx.appcompat.app.b.f(bVar, aVar);
                                            } else if (iL2 == 2) {
                                                bVarG2 = androidx.appcompat.app.b.g(bVar, aVar, z13);
                                            } else if (iL2 != 3) {
                                                bVar.M();
                                                bVar.N();
                                            } else {
                                                bVarG3 = androidx.appcompat.app.b.g(bVar, aVar, z13);
                                            }
                                        }
                                        bVar.o();
                                        tVar2 = new androidx.emoji2.text.t(aVarF, aVarF2, bVarG2, bVarG3, 6);
                                    }
                                }
                                bVar.o();
                                tVar = tVar2 == null ? new androidx.emoji2.text.t(null, null, null, null, 6) : tVar2;
                            }
                            while (bVar.E()) {
                                bVar.N();
                            }
                            bVar.n();
                        }
                    }
                    bVar.o();
                    aVar2 = aVar4;
                    z12 = false;
                    break;
                case 13:
                    bVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (bVar.E()) {
                        bVar.j();
                        while (bVar.E()) {
                            int iL3 = bVar.L(f9089c);
                            if (iL3 == 0) {
                                int iH3 = bVar.H();
                                if (iH3 == 29) {
                                    x1.i iVar2 = d.f9053a;
                                    cVar = null;
                                    while (bVar.E()) {
                                        if (bVar.L(d.f9053a) != 0) {
                                            bVar.M();
                                            bVar.N();
                                        } else {
                                            bVar.b();
                                            while (bVar.E()) {
                                                bVar.j();
                                                boolean z14 = z12;
                                                r7.c cVar3 = null;
                                                while (bVar.E()) {
                                                    int iL4 = bVar.L(d.f9054b);
                                                    if (iL4 == 0) {
                                                        z14 = bVar.H() == 0 ? z13 : z12;
                                                    } else if (iL4 != z13) {
                                                        bVar.M();
                                                        bVar.N();
                                                    } else if (z14) {
                                                        cVar3 = new r7.c(androidx.appcompat.app.b.g(bVar, aVar, z13));
                                                    } else {
                                                        bVar.N();
                                                    }
                                                }
                                                bVar.o();
                                                if (cVar3 != null) {
                                                    cVar = cVar3;
                                                }
                                            }
                                            bVar.n();
                                        }
                                    }
                                } else if (iH3 == 25) {
                                    i iVar3 = new i();
                                    while (bVar.E()) {
                                        if (bVar.L(i.f9065f) != 0) {
                                            bVar.M();
                                            bVar.N();
                                        } else {
                                            bVar.b();
                                            while (bVar.E()) {
                                                bVar.j();
                                                String strI5 = "";
                                                while (bVar.E()) {
                                                    int iL5 = bVar.L(i.f9066g);
                                                    if (iL5 == 0) {
                                                        strI5 = bVar.I();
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
                                                                iVar3.d = androidx.appcompat.app.b.g(bVar, aVar, z13);
                                                                break;
                                                            case 1:
                                                                iVar3.f9068b = androidx.appcompat.app.b.g(bVar, aVar, z12);
                                                                break;
                                                            case 2:
                                                                iVar3.f9069c = androidx.appcompat.app.b.g(bVar, aVar, z12);
                                                                break;
                                                            case 3:
                                                                iVar3.f9067a = androidx.appcompat.app.b.f(bVar, aVar);
                                                                break;
                                                            case 4:
                                                                iVar3.f9070e = androidx.appcompat.app.b.g(bVar, aVar, z13);
                                                                break;
                                                            default:
                                                                bVar.N();
                                                                break;
                                                        }
                                                    } else {
                                                        bVar.M();
                                                        bVar.N();
                                                    }
                                                }
                                                bVar.o();
                                            }
                                            bVar.n();
                                        }
                                    }
                                    o7.a aVar5 = iVar3.f9067a;
                                    cVar2 = (aVar5 == null || (bVar2 = iVar3.f9068b) == null || (bVar3 = iVar3.f9069c) == null || (bVar4 = iVar3.d) == null || (bVar5 = iVar3.f9070e) == null) ? null : new f0.c(aVar5, bVar2, bVar3, bVar4, bVar5, 7);
                                }
                            } else if (iL3 != z13) {
                                bVar.M();
                                bVar.N();
                            } else {
                                arrayList3.add(bVar.I());
                            }
                            z12 = false;
                        }
                        bVar.o();
                        z12 = false;
                    }
                    bVar.n();
                    aVar.a("Effective doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    z12 = false;
                    break;
                case 14:
                    fG = (float) bVar.G();
                    break;
                case 15:
                    fG6 = (float) bVar.G();
                    break;
                case 16:
                    fG4 = (float) (bVar.G() * ((double) u7.f.c()));
                    break;
                case 17:
                    fG5 = (float) (bVar.G() * ((double) u7.f.c()));
                    break;
                case 18:
                    fG2 = (float) bVar.G();
                    break;
                case 19:
                    fG3 = (float) bVar.G();
                    break;
                case 20:
                    bVarG = androidx.appcompat.app.b.g(bVar, aVar, z12);
                    break;
                case 21:
                    strI2 = bVar.I();
                    break;
                case 22:
                    zF = bVar.F();
                    break;
                default:
                    bVar.M();
                    bVar.N();
                    z10 = z13;
                    z11 = z12;
                    z12 = z11;
                    z13 = z10;
                    break;
            }
        }
        bVar.o();
        ArrayList arrayList4 = new ArrayList();
        if (fG2 > 0.0f) {
            arrayList4.add(new v7.a(aVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(fG2)));
        }
        if (fG3 <= 0.0f) {
            fG3 = aVar.f5141l;
        }
        arrayList4.add(new v7.a(aVar, fValueOf2, fValueOf2, (Interpolator) null, fG2, Float.valueOf(fG3)));
        arrayList4.add(new v7.a(aVar, fValueOf, fValueOf, (Interpolator) null, fG3, Float.valueOf(Float.MAX_VALUE)));
        if (u7.f.f(strI, ".ai") || "ai".equals(strI2)) {
            aVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new q7.e(arrayList2, aVar, strI, jH, i7, jH2, strI3, arrayList, dVarA, iC, iC2, color, fG, fG6, fG4, fG5, aVar2, tVar, arrayList4, i10, bVarG, zF, cVar, cVar2);
    }
}
