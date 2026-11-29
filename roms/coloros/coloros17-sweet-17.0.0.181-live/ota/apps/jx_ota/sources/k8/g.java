package k8;

import android.graphics.Path;
import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.model.content.MergePaths$MergePathsMode;
import com.oplus.anim.model.content.PolystarShape$Type;
import com.oplus.anim.model.content.ShapeStroke$LineCapType;
import com.oplus.anim.model.content.ShapeStroke$LineJoinType;
import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10717a = a8.d.v("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    public static h8.b a(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) {
        g8.a aVarS;
        String strJ;
        h8.b aVar2;
        g8.a aVarS2;
        String strJ2;
        h8.b mVar;
        String strJ3;
        String strJ4;
        boolean zG = false;
        bVar.b();
        int i9 = 2;
        while (true) {
            aVarS = null;
            aVar2 = null;
            strJ4 = null;
            aVar2 = null;
            strJ3 = null;
            strJ2 = null;
            aVarS2 = null;
            if (!bVar.f()) {
                strJ = null;
                break;
            }
            int iM = bVar.m(f10717a);
            if (iM == 0) {
                strJ = bVar.j();
                break;
            }
            if (iM != 1) {
                bVar.n();
                bVar.o();
            } else {
                i9 = bVar.i();
            }
        }
        if (strJ == null) {
            return null;
        }
        switch (strJ) {
            case "el":
                a8.d dVar = e.f10710a;
                boolean z10 = i9 == 3;
                boolean zG2 = false;
                String strJ5 = null;
                g8.e eVarB = null;
                g8.a aVarT = null;
                while (bVar.f()) {
                    int iM2 = bVar.m(e.f10710a);
                    if (iM2 == 0) {
                        strJ5 = bVar.j();
                    } else if (iM2 == 1) {
                        eVarB = a.b(bVar, aVar);
                    } else if (iM2 == 2) {
                        aVarT = e9.a.T(bVar, aVar);
                    } else if (iM2 == 3) {
                        zG2 = bVar.g();
                    } else if (iM2 != 4) {
                        bVar.n();
                        bVar.o();
                    } else {
                        z10 = bVar.i() == 3;
                    }
                }
                aVar2 = new h8.a(strJ5, eVarB, aVarT, z10, zG2);
                break;
            case "fl":
                a8.d dVar2 = a0.f10699a;
                boolean zG3 = false;
                boolean zG4 = false;
                int i10 = 1;
                String strJ6 = null;
                g8.a aVarP = null;
                while (bVar.f()) {
                    int iM3 = bVar.m(a0.f10699a);
                    if (iM3 == 0) {
                        strJ6 = bVar.j();
                    } else if (iM3 == 1) {
                        aVarP = e9.a.P(bVar, aVar);
                    } else if (iM3 == 2) {
                        aVarS = e9.a.S(bVar, aVar);
                    } else if (iM3 == 3) {
                        zG3 = bVar.g();
                    } else if (iM3 == 4) {
                        i10 = bVar.i();
                    } else if (iM3 != 5) {
                        bVar.n();
                        bVar.o();
                    } else {
                        zG4 = bVar.g();
                    }
                }
                aVar2 = new h8.l(strJ6, zG3, i10 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarP, aVarS == null ? new g8.a(Collections.singletonList(new m8.b(100)), 2) : aVarS, zG4);
                break;
            case "gf":
                a8.d dVar3 = m.f10730a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zG5 = false;
                String strJ7 = null;
                GradientType gradientType = null;
                g8.a aVarR = null;
                g8.a aVarT2 = null;
                g8.a aVarT3 = null;
                while (bVar.f()) {
                    switch (bVar.m(m.f10730a)) {
                        case 0:
                            strJ7 = bVar.j();
                            break;
                        case 1:
                            bVar.b();
                            int i11 = -1;
                            while (bVar.f()) {
                                int iM4 = bVar.m(m.f10731b);
                                if (iM4 == 0) {
                                    i11 = bVar.i();
                                } else if (iM4 != 1) {
                                    bVar.n();
                                    bVar.o();
                                } else {
                                    aVarR = e9.a.R(bVar, aVar, i11);
                                }
                            }
                            bVar.d();
                            break;
                        case 2:
                            aVarS2 = e9.a.S(bVar, aVar);
                            break;
                        case 3:
                            gradientType = bVar.i() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            aVarT2 = e9.a.T(bVar, aVar);
                            break;
                        case 5:
                            aVarT3 = e9.a.T(bVar, aVar);
                            break;
                        case 6:
                            fillType = bVar.i() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zG5 = bVar.g();
                            break;
                        default:
                            bVar.n();
                            bVar.o();
                            break;
                    }
                }
                aVar2 = new h8.d(strJ7, gradientType, fillType, aVarR, aVarS2 == null ? new g8.a(Collections.singletonList(new m8.b(100)), 2) : aVarS2, aVarT2, aVarT3, zG5);
                break;
            case "gr":
                a8.d dVar4 = b0.f10702a;
                ArrayList arrayList = new ArrayList();
                while (bVar.f()) {
                    int iM5 = bVar.m(b0.f10702a);
                    if (iM5 == 0) {
                        strJ2 = bVar.j();
                    } else if (iM5 == 1) {
                        zG = bVar.g();
                    } else if (iM5 != 2) {
                        bVar.o();
                    } else {
                        bVar.a();
                        while (bVar.f()) {
                            h8.b bVarA = a(bVar, aVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        bVar.c();
                    }
                }
                mVar = new h8.m(strJ2, arrayList, zG);
                aVar2 = mVar;
                break;
            case "gs":
                a8.d dVar5 = n.f10732a;
                ArrayList arrayList2 = new ArrayList();
                boolean zG6 = false;
                g8.a aVarS3 = null;
                String strJ8 = null;
                GradientType gradientType2 = null;
                g8.a aVarR2 = null;
                g8.a aVarT4 = null;
                g8.a aVarT5 = null;
                g8.b bVarQ = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType = null;
                g8.b bVar2 = null;
                float fH = 0.0f;
                while (bVar.f()) {
                    switch (bVar.m(n.f10732a)) {
                        case 0:
                            strJ8 = bVar.j();
                            break;
                        case 1:
                            bVar.b();
                            int i12 = -1;
                            while (bVar.f()) {
                                int iM6 = bVar.m(n.f10733b);
                                if (iM6 == 0) {
                                    i12 = bVar.i();
                                } else if (iM6 != 1) {
                                    bVar.n();
                                    bVar.o();
                                } else {
                                    aVarR2 = e9.a.R(bVar, aVar, i12);
                                }
                            }
                            bVar.d();
                            break;
                        case 2:
                            aVarS3 = e9.a.S(bVar, aVar);
                            break;
                        case 3:
                            gradientType2 = bVar.i() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            aVarT4 = e9.a.T(bVar, aVar);
                            break;
                        case 5:
                            aVarT5 = e9.a.T(bVar, aVar);
                            break;
                        case 6:
                            bVarQ = e9.a.Q(bVar, aVar, true);
                            break;
                        case 7:
                            shapeStroke$LineCapType = ShapeStroke$LineCapType.values()[bVar.i() - 1];
                            break;
                        case 8:
                            shapeStroke$LineJoinType = ShapeStroke$LineJoinType.values()[bVar.i() - 1];
                            break;
                        case 9:
                            fH = (float) bVar.h();
                            break;
                        case 10:
                            zG6 = bVar.g();
                            break;
                        case 11:
                            bVar.a();
                            while (bVar.f()) {
                                bVar.b();
                                String strJ9 = null;
                                g8.b bVarQ2 = null;
                                while (bVar.f()) {
                                    int iM7 = bVar.m(n.c);
                                    if (iM7 == 0) {
                                        strJ9 = bVar.j();
                                    } else if (iM7 != 1) {
                                        bVar.n();
                                        bVar.o();
                                    } else {
                                        bVarQ2 = e9.a.Q(bVar, aVar, true);
                                    }
                                }
                                bVar.d();
                                if (strJ9.equals("o")) {
                                    bVar2 = bVarQ2;
                                } else if (strJ9.equals("d") || strJ9.equals("g")) {
                                    aVar.f7248n = true;
                                    arrayList2.add(bVarQ2);
                                }
                            }
                            bVar.c();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((g8.b) arrayList2.get(0));
                            }
                            break;
                        default:
                            bVar.n();
                            bVar.o();
                            break;
                    }
                }
                aVar2 = new h8.e(strJ8, gradientType2, aVarR2, aVarS3 == null ? new g8.a(Collections.singletonList(new m8.b(100)), 2) : aVarS3, aVarT4, aVarT5, bVarQ, shapeStroke$LineCapType, shapeStroke$LineJoinType, fH, arrayList2, bVar2, zG6);
                break;
            case "mm":
                a8.d dVar6 = u.f10742a;
                MergePaths$MergePathsMode mergePaths$MergePathsModeForId = null;
                while (bVar.f()) {
                    int iM8 = bVar.m(u.f10742a);
                    if (iM8 == 0) {
                        strJ3 = bVar.j();
                    } else if (iM8 == 1) {
                        mergePaths$MergePathsModeForId = MergePaths$MergePathsMode.forId(bVar.i());
                    } else if (iM8 != 2) {
                        bVar.n();
                        bVar.o();
                    } else {
                        zG = bVar.g();
                    }
                }
                h8.g gVar = new h8.g(strJ3, mergePaths$MergePathsModeForId, zG);
                aVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                aVar2 = gVar;
                break;
            case "rc":
                a8.d dVar7 = w.f10744a;
                boolean zG7 = false;
                String strJ10 = null;
                g8.e eVarB2 = null;
                g8.a aVarT6 = null;
                g8.b bVarQ3 = null;
                while (bVar.f()) {
                    int iM9 = bVar.m(w.f10744a);
                    if (iM9 == 0) {
                        strJ10 = bVar.j();
                    } else if (iM9 == 1) {
                        eVarB2 = a.b(bVar, aVar);
                    } else if (iM9 == 2) {
                        aVarT6 = e9.a.T(bVar, aVar);
                    } else if (iM9 == 3) {
                        bVarQ3 = e9.a.Q(bVar, aVar, true);
                    } else if (iM9 != 4) {
                        bVar.o();
                    } else {
                        zG7 = bVar.g();
                    }
                }
                aVar2 = new h8.i(strJ10, eVarB2, aVarT6, bVarQ3, zG7);
                break;
            case "rd":
                a8.d dVar8 = y.f10746a;
                String strJ11 = null;
                g8.b bVarQ4 = null;
                while (bVar.f()) {
                    int iM10 = bVar.m(y.f10746a);
                    if (iM10 == 0) {
                        strJ11 = bVar.j();
                    } else if (iM10 == 1) {
                        bVarQ4 = e9.a.Q(bVar, aVar, true);
                    } else if (iM10 != 2) {
                        bVar.o();
                    } else {
                        zG = bVar.g();
                    }
                }
                if (!zG) {
                    aVar2 = new h8.j(strJ11, bVarQ4);
                    break;
                }
                break;
            case "rp":
                a8.d dVar9 = x.f10745a;
                boolean zG8 = false;
                String strJ12 = null;
                g8.b bVarQ5 = null;
                g8.b bVarQ6 = null;
                g8.d dVarA = null;
                while (bVar.f()) {
                    int iM11 = bVar.m(x.f10745a);
                    if (iM11 == 0) {
                        strJ12 = bVar.j();
                    } else if (iM11 == 1) {
                        bVarQ5 = e9.a.Q(bVar, aVar, false);
                    } else if (iM11 == 2) {
                        bVarQ6 = e9.a.Q(bVar, aVar, false);
                    } else if (iM11 == 3) {
                        dVarA = c.a(bVar, aVar);
                    } else if (iM11 != 4) {
                        bVar.o();
                    } else {
                        zG8 = bVar.g();
                    }
                }
                aVar2 = new h8.i(strJ12, bVarQ5, bVarQ6, dVarA, zG8);
                break;
            case "sh":
                a8.d dVar10 = c0.f10705a;
                int i13 = 0;
                boolean zG9 = false;
                g8.a aVar3 = null;
                while (bVar.f()) {
                    int iM12 = bVar.m(c0.f10705a);
                    if (iM12 == 0) {
                        strJ4 = bVar.j();
                    } else if (iM12 == 1) {
                        i13 = bVar.i();
                    } else if (iM12 == 2) {
                        aVar3 = new g8.a(r.a(bVar, aVar, l8.f.c(), z.f10747a, false), 5);
                    } else if (iM12 != 3) {
                        bVar.o();
                    } else {
                        zG9 = bVar.g();
                    }
                }
                mVar = new h8.n(strJ4, i13, aVar3, zG9);
                aVar2 = mVar;
                break;
            case "sr":
                a8.d dVar11 = v.f10743a;
                boolean z11 = i9 == 3;
                boolean zG10 = false;
                String strJ13 = null;
                PolystarShape$Type polystarShape$TypeForValue = null;
                g8.b bVarQ7 = null;
                g8.e eVarB3 = null;
                g8.b bVarQ8 = null;
                g8.b bVarQ9 = null;
                g8.b bVarQ10 = null;
                g8.b bVarQ11 = null;
                g8.b bVarQ12 = null;
                while (bVar.f()) {
                    switch (bVar.m(v.f10743a)) {
                        case 0:
                            strJ13 = bVar.j();
                            break;
                        case 1:
                            polystarShape$TypeForValue = PolystarShape$Type.forValue(bVar.i());
                            break;
                        case 2:
                            bVarQ7 = e9.a.Q(bVar, aVar, false);
                            break;
                        case 3:
                            eVarB3 = a.b(bVar, aVar);
                            break;
                        case 4:
                            bVarQ8 = e9.a.Q(bVar, aVar, false);
                            break;
                        case 5:
                            bVarQ10 = e9.a.Q(bVar, aVar, true);
                            break;
                        case 6:
                            bVarQ12 = e9.a.Q(bVar, aVar, false);
                            break;
                        case 7:
                            bVarQ9 = e9.a.Q(bVar, aVar, true);
                            break;
                        case 8:
                            bVarQ11 = e9.a.Q(bVar, aVar, false);
                            break;
                        case 9:
                            zG10 = bVar.g();
                            break;
                        case 10:
                            z11 = bVar.i() == 3;
                            break;
                        default:
                            bVar.n();
                            bVar.o();
                            break;
                    }
                }
                aVar2 = new h8.h(strJ13, polystarShape$TypeForValue, bVarQ7, eVarB3, bVarQ8, bVarQ9, bVarQ10, bVarQ11, bVarQ12, zG10, z11);
                break;
            case "st":
                a8.d dVar12 = d0.f10708a;
                ArrayList arrayList3 = new ArrayList();
                boolean zG11 = false;
                g8.a aVarS4 = null;
                String strJ14 = null;
                g8.b bVar3 = null;
                g8.a aVarP2 = null;
                g8.b bVarQ13 = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType2 = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = null;
                float fH2 = 0.0f;
                while (bVar.f()) {
                    switch (bVar.m(d0.f10708a)) {
                        case 0:
                            strJ14 = bVar.j();
                            break;
                        case 1:
                            aVarP2 = e9.a.P(bVar, aVar);
                            break;
                        case 2:
                            bVarQ13 = e9.a.Q(bVar, aVar, true);
                            break;
                        case 3:
                            aVarS4 = e9.a.S(bVar, aVar);
                            break;
                        case 4:
                            shapeStroke$LineCapType2 = ShapeStroke$LineCapType.values()[bVar.i() - 1];
                            break;
                        case 5:
                            shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.values()[bVar.i() - 1];
                            break;
                        case 6:
                            fH2 = (float) bVar.h();
                            break;
                        case 7:
                            zG11 = bVar.g();
                            break;
                        case 8:
                            bVar.a();
                            while (bVar.f()) {
                                bVar.b();
                                String strJ15 = null;
                                g8.b bVarQ14 = null;
                                while (bVar.f()) {
                                    int iM13 = bVar.m(d0.f10709b);
                                    if (iM13 == 0) {
                                        strJ15 = bVar.j();
                                    } else if (iM13 != 1) {
                                        bVar.n();
                                        bVar.o();
                                    } else {
                                        bVarQ14 = e9.a.Q(bVar, aVar, true);
                                    }
                                }
                                bVar.d();
                                strJ15.getClass();
                                switch (strJ15) {
                                    case "d":
                                    case "g":
                                        aVar.f7248n = true;
                                        arrayList3.add(bVarQ14);
                                        break;
                                    case "o":
                                        bVar3 = bVarQ14;
                                        break;
                                }
                            }
                            bVar.c();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((g8.b) arrayList3.get(0));
                            }
                            break;
                        default:
                            bVar.o();
                            break;
                    }
                }
                aVar2 = new h8.p(strJ14, bVar3, arrayList3, aVarP2, aVarS4 == null ? new g8.a(Collections.singletonList(new m8.b(100)), 2) : aVarS4, bVarQ13, shapeStroke$LineCapType2, shapeStroke$LineJoinType2, fH2, zG11);
                break;
            case "tm":
                a8.d dVar13 = e0.f10711a;
                boolean zG12 = false;
                String strJ16 = null;
                ShapeTrimPath$Type shapeTrimPath$TypeForId = null;
                g8.b bVarQ15 = null;
                g8.b bVarQ16 = null;
                g8.b bVarQ17 = null;
                while (bVar.f()) {
                    int iM14 = bVar.m(e0.f10711a);
                    if (iM14 == 0) {
                        bVarQ15 = e9.a.Q(bVar, aVar, false);
                    } else if (iM14 == 1) {
                        bVarQ16 = e9.a.Q(bVar, aVar, false);
                    } else if (iM14 == 2) {
                        bVarQ17 = e9.a.Q(bVar, aVar, false);
                    } else if (iM14 == 3) {
                        strJ16 = bVar.j();
                    } else if (iM14 == 4) {
                        shapeTrimPath$TypeForId = ShapeTrimPath$Type.forId(bVar.i());
                    } else if (iM14 != 5) {
                        bVar.o();
                    } else {
                        zG12 = bVar.g();
                    }
                }
                aVar2 = new h8.i(strJ16, shapeTrimPath$TypeForId, bVarQ15, bVarQ16, bVarQ17, zG12);
                break;
            case "tr":
                aVar2 = c.a(bVar, aVar);
                break;
            default:
                l8.c.b("Unknown shape type ".concat(strJ));
                break;
        }
        while (bVar.f()) {
            bVar.o();
        }
        bVar.d();
        return aVar2;
    }
}
