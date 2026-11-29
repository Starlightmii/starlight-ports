package k8;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.oplus.anim.model.content.Mask$MaskMode;
import com.oplus.anim.model.layer.Layer$LayerType;
import com.oplus.anim.model.layer.Layer$MatteType;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10740a = a8.d.v("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.d f10741b = a8.d.v("d", "a");
    public static final a8.d c = a8.d.v("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:183:0x0388  */
    /* JADX WARN: Code duplicated, block: B:205:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v7, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r9v8, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static i8.g a(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) throws IOException {
        boolean z10;
        long j2;
        g8.b bVar2;
        g8.b bVar3;
        g8.b bVar4;
        g8.b bVar5;
        ?? r14;
        int i9 = 3;
        Layer$MatteType layer$MatteType = Layer$MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bVar.b();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        String strJ = "UNSET";
        long jI = 0;
        boolean z11 = false;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zG = false;
        Layer$MatteType layer$MatteType2 = layer$MatteType;
        float fH = 1.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        float fH4 = 0.0f;
        float fH5 = 0.0f;
        long jI2 = -1;
        String strJ2 = null;
        Layer$LayerType layer$LayerType = null;
        String strJ3 = null;
        g8.d dVarA = null;
        g8.a aVar2 = null;
        jc.i iVar = null;
        g8.b bVarQ = null;
        j8.b bVar6 = null;
        sc.b bVar7 = null;
        float fH6 = 0.0f;
        while (bVar.f()) {
            switch (bVar.m(f10740a)) {
                case 0:
                    strJ = bVar.j();
                    i9 = 3;
                    break;
                case 1:
                    jI = bVar.i();
                    z11 = z11;
                    i9 = 3;
                    break;
                case 2:
                    strJ3 = bVar.j();
                    i9 = 3;
                    break;
                case 3:
                    z10 = z11;
                    j2 = jI;
                    int i10 = bVar.i();
                    layer$LayerType = Layer$LayerType.UNKNOWN;
                    if (i10 < layer$LayerType.ordinal()) {
                        layer$LayerType = Layer$LayerType.values()[i10];
                    }
                    z11 = z10;
                    jI = j2;
                    i9 = 3;
                    break;
                case 4:
                    jI2 = bVar.i();
                    z11 = z11;
                    i9 = 3;
                    break;
                case 5:
                    iC = (int) (l8.f.c() * bVar.i());
                    z11 = z11;
                    i9 = 3;
                    break;
                case 6:
                    iC2 = (int) (l8.f.c() * bVar.i());
                    z11 = z11;
                    i9 = 3;
                    break;
                case 7:
                    color = Color.parseColor(bVar.j());
                    z11 = z11;
                    i9 = 3;
                    break;
                case 8:
                    dVarA = c.a(bVar, aVar);
                    i9 = 3;
                    break;
                case 9:
                    z10 = z11;
                    j2 = jI;
                    int i11 = bVar.i();
                    if (i11 >= Layer$MatteType.values().length) {
                        aVar.a("Unsupported matte type: " + i11);
                    } else {
                        layer$MatteType2 = Layer$MatteType.values()[i11];
                        int i12 = s.f10739a[layer$MatteType2.ordinal()];
                        if (i12 == 1) {
                            aVar.a("Unsupported matte type: Luma");
                        } else if (i12 == 2) {
                            aVar.a("Unsupported matte type: Luma Inverted");
                        }
                        aVar.f7249o++;
                    }
                    z11 = z10;
                    jI = j2;
                    i9 = 3;
                    break;
                case 10:
                    ArrayList arrayList3 = arrayList;
                    j2 = jI;
                    Mask$MaskMode mask$MaskMode = null;
                    bVar.a();
                    while (bVar.f()) {
                        bVar.b();
                        Mask$MaskMode mask$MaskMode2 = mask$MaskMode;
                        Mask$MaskMode mask$MaskMode3 = mask$MaskMode2;
                        ?? S = mask$MaskMode3;
                        boolean zG2 = false;
                        ?? aVar3 = mask$MaskMode3;
                        while (bVar.f()) {
                            String strU = bVar.u();
                            strU.getClass();
                            switch (strU) {
                                case "o":
                                    S = e9.a.S(bVar, aVar);
                                    break;
                                case "pt":
                                    aVar3 = new g8.a(r.a(bVar, aVar, l8.f.c(), z.f10747a, false), 5);
                                    break;
                                case "inv":
                                    zG2 = bVar.g();
                                    break;
                                case "mode":
                                    String strJ4 = bVar.j();
                                    strJ4.getClass();
                                    switch (strJ4) {
                                        case "a":
                                            mask$MaskMode2 = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                        case "i":
                                            aVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            mask$MaskMode2 = Mask$MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case "n":
                                            mask$MaskMode2 = Mask$MaskMode.MASK_MODE_NONE;
                                            break;
                                        case "s":
                                            mask$MaskMode2 = Mask$MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            l8.c.b("Unknown mask mode " + strU + ". Defaulting to Add.");
                                            mask$MaskMode2 = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                    }
                                    break;
                                default:
                                    bVar.o();
                                    break;
                            }
                            aVar3 = aVar3;
                            S = S;
                        }
                        bVar.d();
                        h8.f fVar = new h8.f(mask$MaskMode2, aVar3, S, zG2);
                        ArrayList arrayList4 = arrayList3;
                        arrayList4.add(fVar);
                        arrayList3 = arrayList4;
                        mask$MaskMode = null;
                    }
                    arrayList = arrayList3;
                    z10 = false;
                    aVar.f7249o += arrayList.size();
                    bVar.c();
                    z11 = z10;
                    jI = j2;
                    i9 = 3;
                    break;
                case 11:
                    ArrayList arrayList5 = arrayList;
                    j2 = jI;
                    bVar.a();
                    while (bVar.f()) {
                        h8.b bVarA = g.a(bVar, aVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    bVar.c();
                    arrayList = arrayList5;
                    z10 = false;
                    z11 = z10;
                    jI = j2;
                    i9 = 3;
                    break;
                case 12:
                    bVar.b();
                    while (bVar.f()) {
                        int iM = bVar.m(f10741b);
                        if (iM == 0) {
                            aVar2 = new g8.a(r.a(bVar, aVar, l8.f.c(), h.f10718a, false), 6);
                        } else if (iM != 1) {
                            bVar.n();
                            bVar.o();
                        } else {
                            bVar.a();
                            if (bVar.f()) {
                                a8.d dVar = b.f10700a;
                                bVar.b();
                                jc.i iVar2 = null;
                                while (bVar.f()) {
                                    if (bVar.m(b.f10700a) != 0) {
                                        bVar.n();
                                        bVar.o();
                                    } else {
                                        bVar.b();
                                        g8.a aVarP = null;
                                        g8.a aVarP2 = null;
                                        g8.b bVarQ2 = null;
                                        g8.b bVarQ3 = null;
                                        while (bVar.f()) {
                                            int iM2 = bVar.m(b.f10701b);
                                            if (iM2 == 0) {
                                                aVarP = e9.a.P(bVar, aVar);
                                            } else if (iM2 == 1) {
                                                aVarP2 = e9.a.P(bVar, aVar);
                                            } else if (iM2 == 2) {
                                                bVarQ2 = e9.a.Q(bVar, aVar, true);
                                            } else if (iM2 != i9) {
                                                bVar.n();
                                                bVar.o();
                                            } else {
                                                bVarQ3 = e9.a.Q(bVar, aVar, true);
                                            }
                                        }
                                        bVar.d();
                                        iVar2 = new jc.i(aVarP, aVarP2, bVarQ2, bVarQ3);
                                    }
                                }
                                bVar.d();
                                if (iVar2 == null) {
                                    iVar2 = new jc.i(null, null, null, null);
                                }
                                iVar = iVar2;
                            }
                            while (bVar.f()) {
                                bVar.o();
                            }
                            bVar.c();
                        }
                    }
                    bVar.d();
                    arrayList = arrayList;
                    jI = jI;
                    z11 = false;
                    break;
                case 13:
                    bVar.a();
                    ArrayList arrayList6 = new ArrayList();
                    while (bVar.f()) {
                        bVar.b();
                        while (bVar.f()) {
                            int iM3 = bVar.m(c);
                            if (iM3 == 0) {
                                int i13 = bVar.i();
                                if (i13 == 29) {
                                    a8.d dVar2 = d.f10706a;
                                    bVar6 = null;
                                    while (bVar.f()) {
                                        if (bVar.m(d.f10706a) != 0) {
                                            bVar.n();
                                            bVar.o();
                                        } else {
                                            bVar.a();
                                            while (bVar.f()) {
                                                bVar.b();
                                                boolean z12 = z11;
                                                j8.b bVar8 = null;
                                                while (bVar.f()) {
                                                    int iM4 = bVar.m(d.f10707b);
                                                    if (iM4 == 0) {
                                                        z12 = bVar.i() == 0 ? true : z11;
                                                    } else if (iM4 != 1) {
                                                        bVar.n();
                                                        bVar.o();
                                                    } else if (z12) {
                                                        bVar8 = new j8.b(e9.a.Q(bVar, aVar, true), 9);
                                                    } else {
                                                        bVar.o();
                                                    }
                                                }
                                                bVar.d();
                                                if (bVar8 != null) {
                                                    bVar6 = bVar8;
                                                }
                                            }
                                            bVar.c();
                                        }
                                    }
                                } else if (i13 == 25) {
                                    i iVar3 = new i();
                                    while (bVar.f()) {
                                        if (bVar.m(i.f10720f) != 0) {
                                            bVar.n();
                                            bVar.o();
                                        } else {
                                            bVar.a();
                                            while (bVar.f()) {
                                                bVar.b();
                                                String strJ5 = "";
                                                while (bVar.f()) {
                                                    int iM5 = bVar.m(i.f10721g);
                                                    if (iM5 == 0) {
                                                        strJ5 = bVar.j();
                                                    } else if (iM5 == 1) {
                                                        strJ5.getClass();
                                                        switch (strJ5.hashCode()) {
                                                            case 353103893:
                                                                if (!strJ5.equals("Distance")) {
                                                                    r14 = -1;
                                                                } else {
                                                                    r14 = z11;
                                                                }
                                                                break;
                                                            case 397447147:
                                                                if (!strJ5.equals("Opacity")) {
                                                                    r14 = -1;
                                                                } else {
                                                                    r14 = 1;
                                                                }
                                                                break;
                                                            case 1041377119:
                                                                if (!strJ5.equals("Direction")) {
                                                                    r14 = -1;
                                                                } else {
                                                                    r14 = 2;
                                                                }
                                                                break;
                                                            case 1379387491:
                                                                if (!strJ5.equals("Shadow Color")) {
                                                                    r14 = -1;
                                                                } else {
                                                                    r14 = i9;
                                                                }
                                                                break;
                                                            case 1383710113:
                                                                if (!strJ5.equals("Softness")) {
                                                                    r14 = -1;
                                                                } else {
                                                                    r14 = 4;
                                                                }
                                                                break;
                                                            default:
                                                                r14 = -1;
                                                                break;
                                                        }
                                                        switch (r14) {
                                                            case 0:
                                                                iVar3.d = e9.a.Q(bVar, aVar, true);
                                                                break;
                                                            case 1:
                                                                iVar3.f10723b = e9.a.Q(bVar, aVar, z11);
                                                                break;
                                                            case 2:
                                                                iVar3.c = e9.a.Q(bVar, aVar, z11);
                                                                break;
                                                            case 3:
                                                                iVar3.f10722a = e9.a.P(bVar, aVar);
                                                                break;
                                                            case 4:
                                                                iVar3.f10724e = e9.a.Q(bVar, aVar, true);
                                                                break;
                                                            default:
                                                                bVar.o();
                                                                break;
                                                        }
                                                    } else {
                                                        bVar.n();
                                                        bVar.o();
                                                    }
                                                }
                                                bVar.d();
                                            }
                                            bVar.c();
                                        }
                                    }
                                    g8.a aVar4 = iVar3.f10722a;
                                    bVar7 = (aVar4 == null || (bVar2 = iVar3.f10723b) == null || (bVar3 = iVar3.c) == null || (bVar4 = iVar3.d) == null || (bVar5 = iVar3.f10724e) == null) ? null : new sc.b(aVar4, bVar2, bVar3, bVar4, bVar5);
                                }
                            } else if (iM3 != 1) {
                                bVar.n();
                                bVar.o();
                            } else {
                                arrayList6.add(bVar.j());
                            }
                            z11 = false;
                        }
                        bVar.d();
                        z11 = false;
                    }
                    bVar.c();
                    aVar.a("Effective doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList6);
                    arrayList = arrayList;
                    jI = jI;
                    z11 = false;
                    break;
                case 14:
                    fH = (float) bVar.h();
                    arrayList = arrayList;
                    break;
                case 15:
                    fH2 = (float) bVar.h();
                    arrayList = arrayList;
                    break;
                case 16:
                    fH3 = (float) (bVar.h() * ((double) l8.f.c()));
                    arrayList = arrayList;
                    jI = jI;
                    break;
                case 17:
                    fH4 = (float) (bVar.h() * ((double) l8.f.c()));
                    arrayList = arrayList;
                    jI = jI;
                    break;
                case 18:
                    fH6 = (float) bVar.h();
                    arrayList = arrayList;
                    break;
                case 19:
                    fH5 = (float) bVar.h();
                    arrayList = arrayList;
                    break;
                case 20:
                    bVarQ = e9.a.Q(bVar, aVar, z11);
                    break;
                case 21:
                    strJ2 = bVar.j();
                    break;
                case 22:
                    zG = bVar.g();
                    break;
                default:
                    bVar.n();
                    bVar.o();
                    z10 = z11;
                    j2 = jI;
                    z11 = z10;
                    jI = j2;
                    i9 = 3;
                    break;
            }
        }
        long j3 = jI;
        bVar.d();
        ArrayList arrayList7 = new ArrayList();
        if (fH6 > 0.0f) {
            arrayList7.add(new m8.b(aVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(fH6)));
        }
        if (fH5 <= 0.0f) {
            fH5 = aVar.f7246l;
        }
        arrayList7.add(new m8.b(aVar, fValueOf2, fValueOf2, (Interpolator) null, fH6, Float.valueOf(fH5)));
        arrayList7.add(new m8.b(aVar, fValueOf, fValueOf, (Interpolator) null, fH5, Float.valueOf(Float.MAX_VALUE)));
        if (l8.f.f(strJ, ".ai") || "ai".equals(strJ2)) {
            aVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new i8.g(arrayList2, aVar, strJ, j3, layer$LayerType, jI2, strJ3, arrayList, dVarA, iC, iC2, color, fH, fH2, fH3, fH4, aVar2, iVar, arrayList7, layer$MatteType2, bVarQ, zG, bVar6, bVar7);
    }
}
