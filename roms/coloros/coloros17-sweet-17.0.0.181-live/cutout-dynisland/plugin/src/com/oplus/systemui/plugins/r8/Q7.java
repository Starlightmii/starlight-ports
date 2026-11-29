package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q7 {
    public static final C0667x1 a = C0667x1.s("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:424:0x072f A[LOOP:1: B:422:0x0729->B:424:0x072f, LOOP_END] */
    public static P7 a(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) throws JsonEncodingException, EOFException {
        E0 e0;
        String strF;
        P7 c0588u6;
        P7 fl;
        E0 e1;
        P7 hb;
        String strF2;
        P7 hl;
        String strF3;
        String strF4;
        ShapeTrimPath$Type shapeTrimPath$Type;
        boolean zC = false;
        bVar.b();
        int iE = 2;
        while (true) {
            e0 = null;
            fl = null;
            strF4 = null;
            fl = null;
            strF3 = null;
            strF2 = null;
            e1 = null;
            if (!bVar.B()) {
                strF = null;
                break;
            }
            int I = bVar.I(a);
            if (I == 0) {
                strF = bVar.F();
                break;
            }
            if (I != 1) {
                bVar.J();
                bVar.K();
            } else {
                iE = bVar.E();
            }
        }
        if (strF == null) {
            return null;
        }
        GradientType gradientType = GradientType.c;
        GradientType gradientType2 = GradientType.b;
        switch (strF) {
            case "el":
                C0667x1 c0667x1 = AbstractC0616v6.a;
                boolean z = iE == 3;
                boolean zC2 = false;
                String strF5 = null;
                M0 m0B = null;
                E0 e0H = null;
                while (bVar.B()) {
                    int I2 = bVar.I(AbstractC0616v6.a);
                    if (I2 == 0) {
                        strF5 = bVar.F();
                    } else if (I2 == 1) {
                        m0B = H0.b(bVar, c0346lf);
                    } else if (I2 == 2) {
                        e0H = fr.H(bVar, c0346lf);
                    } else if (I2 == 3) {
                        zC2 = bVar.C();
                    } else if (I2 != 4) {
                        bVar.J();
                        bVar.K();
                    } else {
                        z = bVar.E() == 3;
                    }
                }
                c0588u6 = new C0588u6(strF5, m0B, e0H, z, zC2);
                fl = c0588u6;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "fl":
                C0667x1 c0667x2 = Gl.a;
                boolean zC3 = false;
                boolean zC4 = false;
                int iE2 = 1;
                String strF6 = null;
                E0 e0D = null;
                while (bVar.B()) {
                    int I3 = bVar.I(Gl.a);
                    if (I3 == 0) {
                        strF6 = bVar.F();
                    } else if (I3 == 1) {
                        e0D = fr.D(bVar, c0346lf);
                    } else if (I3 == 2) {
                        e0 = fr.G(bVar, c0346lf);
                    } else if (I3 == 3) {
                        zC3 = bVar.C();
                    } else if (I3 == 4) {
                        iE2 = bVar.E();
                    } else if (I3 != 5) {
                        bVar.J();
                        bVar.K();
                    } else {
                        zC4 = bVar.C();
                    }
                }
                if (e0 == null) {
                    e0 = new E0(Collections.singletonList(new Xd(100)), 2);
                }
                fl = new Fl(strF6, zC3, iE2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, e0D, e0, zC4);
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "gf":
                C0667x1 c0667x3 = Jb.a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zC5 = false;
                String strF7 = null;
                GradientType gradientType3 = null;
                E0 e0F = null;
                E0 e0H2 = null;
                E0 e0H3 = null;
                while (bVar.B()) {
                    switch (bVar.I(Jb.a)) {
                        case 0:
                            strF7 = bVar.F();
                            break;
                        case 1:
                            bVar.b();
                            int iE3 = -1;
                            while (bVar.B()) {
                                int I4 = bVar.I(Jb.b);
                                if (I4 == 0) {
                                    iE3 = bVar.E();
                                } else if (I4 != 1) {
                                    bVar.J();
                                    bVar.K();
                                } else {
                                    e0F = fr.F(bVar, c0346lf, iE3);
                                }
                            }
                            bVar.p();
                            break;
                        case 2:
                            e1 = fr.G(bVar, c0346lf);
                            break;
                        case 3:
                            gradientType3 = bVar.E() != 1 ? gradientType : gradientType2;
                            break;
                        case 4:
                            e0H2 = fr.H(bVar, c0346lf);
                            break;
                        case 5:
                            e0H3 = fr.H(bVar, c0346lf);
                            break;
                        case 6:
                            fillType = bVar.E() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zC5 = bVar.C();
                            break;
                        default:
                            bVar.J();
                            bVar.K();
                            break;
                    }
                }
                if (e1 == null) {
                    e1 = new E0(Collections.singletonList(new Xd(100)), 2);
                }
                hb = new Hb(strF7, gradientType3, fillType, e0F, e1, e0H2, e0H3, zC5);
                fl = hb;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "gr":
                C0667x1 c0667x4 = Il.a;
                ArrayList arrayList = new ArrayList();
                while (bVar.B()) {
                    int I5 = bVar.I(Il.a);
                    if (I5 == 0) {
                        strF2 = bVar.F();
                    } else if (I5 == 1) {
                        zC = bVar.C();
                    } else if (I5 != 2) {
                        bVar.K();
                    } else {
                        bVar.a();
                        while (bVar.B()) {
                            P7 p7A = a(bVar, c0346lf);
                            if (p7A != null) {
                                arrayList.add(p7A);
                            }
                        }
                        bVar.m();
                    }
                }
                hl = new Hl(strF2, arrayList, zC);
                fl = hl;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "gs":
                C0667x1 c0667x5 = Mb.a;
                ArrayList arrayList2 = new ArrayList();
                boolean zC6 = false;
                E0 e2 = null;
                String strF8 = null;
                GradientType gradientType4 = null;
                E0 e0F2 = null;
                E0 e0H4 = null;
                E0 e0H5 = null;
                F0 f0E = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType = null;
                F0 f0 = null;
                float fD = 0.0f;
                while (bVar.B()) {
                    switch (bVar.I(Mb.a)) {
                        case 0:
                            strF8 = bVar.F();
                            break;
                        case 1:
                            bVar.b();
                            int iE4 = -1;
                            while (bVar.B()) {
                                int I6 = bVar.I(Mb.b);
                                if (I6 == 0) {
                                    iE4 = bVar.E();
                                } else if (I6 != 1) {
                                    bVar.J();
                                    bVar.K();
                                } else {
                                    e0F2 = fr.F(bVar, c0346lf, iE4);
                                }
                            }
                            bVar.p();
                            break;
                        case 2:
                            e2 = fr.G(bVar, c0346lf);
                            break;
                        case 3:
                            gradientType4 = bVar.E() != 1 ? gradientType : gradientType2;
                            break;
                        case 4:
                            e0H4 = fr.H(bVar, c0346lf);
                            break;
                        case 5:
                            e0H5 = fr.H(bVar, c0346lf);
                            break;
                        case 6:
                            f0E = fr.E(bVar, c0346lf, true);
                            break;
                        case 7:
                            shapeStroke$LineCapType = ShapeStroke$LineCapType.values()[bVar.E() - 1];
                            break;
                        case 8:
                            shapeStroke$LineJoinType = ShapeStroke$LineJoinType.values()[bVar.E() - 1];
                            break;
                        case 9:
                            fD = (float) bVar.D();
                            break;
                        case 10:
                            zC6 = bVar.C();
                            break;
                        case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                            bVar.a();
                            while (bVar.B()) {
                                bVar.b();
                                String strF9 = null;
                                F0 f0E2 = null;
                                while (bVar.B()) {
                                    int I7 = bVar.I(Mb.c);
                                    if (I7 == 0) {
                                        strF9 = bVar.F();
                                    } else if (I7 != 1) {
                                        bVar.J();
                                        bVar.K();
                                    } else {
                                        f0E2 = fr.E(bVar, c0346lf, true);
                                    }
                                }
                                bVar.p();
                                if (strF9.equals("o")) {
                                    f0 = f0E2;
                                } else if (strF9.equals("d") || strF9.equals("g")) {
                                    arrayList2.add(f0E2);
                                }
                            }
                            bVar.m();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((F0) arrayList2.get(0));
                            }
                            break;
                        default:
                            bVar.J();
                            bVar.K();
                            break;
                    }
                }
                if (e2 == null) {
                    e2 = new E0(Collections.singletonList(new Xd(100)), 2);
                }
                hb = new Kb(strF8, gradientType4, e0F2, e2, e0H4, e0H5, f0E, shapeStroke$LineCapType, shapeStroke$LineJoinType, fD, arrayList2, f0, zC6);
                fl = hb;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "mm":
                C0667x1 c0667x6 = Ag.a;
                MergePaths$MergePathsMode mergePaths$MergePathsMode = null;
                while (bVar.B()) {
                    int I8 = bVar.I(Ag.a);
                    if (I8 == 0) {
                        strF3 = bVar.F();
                    } else if (I8 == 1) {
                        int iE5 = bVar.E();
                        MergePaths$MergePathsMode mergePaths$MergePathsMode2 = MergePaths$MergePathsMode.b;
                        if (iE5 != 1) {
                            if (iE5 == 2) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.c;
                            } else if (iE5 == 3) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.d;
                            } else if (iE5 == 4) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.e;
                            } else if (iE5 == 5) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.f;
                            }
                        }
                        mergePaths$MergePathsMode = mergePaths$MergePathsMode2;
                    } else if (I8 != 2) {
                        bVar.J();
                        bVar.K();
                    } else {
                        zC = bVar.C();
                    }
                }
                C0710yg c0710yg = new C0710yg(strF3, mergePaths$MergePathsMode, zC);
                c0346lf.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                fl = c0710yg;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "rc":
                C0667x1 c0667x7 = AbstractC0490qj.a;
                boolean zC7 = false;
                String strF10 = null;
                M0 m0B2 = null;
                E0 e0H6 = null;
                F0 f0E3 = null;
                while (bVar.B()) {
                    int I9 = bVar.I(AbstractC0490qj.a);
                    if (I9 == 0) {
                        strF10 = bVar.F();
                    } else if (I9 == 1) {
                        m0B2 = H0.b(bVar, c0346lf);
                    } else if (I9 == 2) {
                        e0H6 = fr.H(bVar, c0346lf);
                    } else if (I9 == 3) {
                        f0E3 = fr.E(bVar, c0346lf, true);
                    } else if (I9 != 4) {
                        bVar.K();
                    } else {
                        zC7 = bVar.C();
                    }
                }
                c0588u6 = new C0462pj(strF10, m0B2, e0H6, f0E3, zC7);
                fl = c0588u6;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "rd":
                C0667x1 c0667x8 = AbstractC0045ak.a;
                String strF11 = null;
                F0 f0E4 = null;
                while (bVar.B()) {
                    int I10 = bVar.I(AbstractC0045ak.a);
                    if (I10 == 0) {
                        strF11 = bVar.F();
                    } else if (I10 == 1) {
                        f0E4 = fr.E(bVar, c0346lf, true);
                    } else if (I10 != 2) {
                        bVar.K();
                    } else {
                        zC = bVar.C();
                    }
                }
                if (!zC) {
                    fl = new Yj(strF11, f0E4);
                }
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "rp":
                C0667x1 c0667x9 = Dj.a;
                boolean zC8 = false;
                String strF12 = null;
                F0 f0E5 = null;
                F0 f0E6 = null;
                K0 k0A = null;
                while (bVar.B()) {
                    int I11 = bVar.I(Dj.a);
                    if (I11 == 0) {
                        strF12 = bVar.F();
                    } else if (I11 == 1) {
                        f0E5 = fr.E(bVar, c0346lf, false);
                    } else if (I11 == 2) {
                        f0E6 = fr.E(bVar, c0346lf, false);
                    } else if (I11 == 3) {
                        k0A = L0.a(bVar, c0346lf);
                    } else if (I11 != 4) {
                        bVar.K();
                    } else {
                        zC8 = bVar.C();
                    }
                }
                c0588u6 = new C0462pj(strF12, f0E5, f0E6, k0A, zC8);
                fl = c0588u6;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "sh":
                C0667x1 c0667x10 = Ml.a;
                int iE6 = 0;
                boolean zC9 = false;
                E0 e3 = null;
                while (bVar.B()) {
                    int I12 = bVar.I(Ml.a);
                    if (I12 == 0) {
                        strF4 = bVar.F();
                    } else if (I12 == 1) {
                        iE6 = bVar.E();
                    } else if (I12 == 2) {
                        e3 = new E0(AbstractC0039ae.a(bVar, c0346lf, AbstractC0579tp.c(), El.b, false), 5);
                    } else if (I12 != 3) {
                        bVar.K();
                    } else {
                        zC9 = bVar.C();
                    }
                }
                hl = new Ll(strF4, iE6, e3, zC9);
                fl = hl;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "sr":
                C0667x1 c0667x11 = AbstractC0461pi.a;
                boolean z2 = iE == 3;
                boolean zC10 = false;
                String strF13 = null;
                PolystarShape$Type polystarShape$TypeA = null;
                F0 f0E7 = null;
                M0 m0B3 = null;
                F0 f0E8 = null;
                F0 f0E9 = null;
                F0 f0E10 = null;
                F0 f0E11 = null;
                F0 f0E12 = null;
                while (bVar.B()) {
                    switch (bVar.I(AbstractC0461pi.a)) {
                        case 0:
                            strF13 = bVar.F();
                            break;
                        case 1:
                            polystarShape$TypeA = PolystarShape$Type.a(bVar.E());
                            break;
                        case 2:
                            f0E7 = fr.E(bVar, c0346lf, false);
                            break;
                        case 3:
                            m0B3 = H0.b(bVar, c0346lf);
                            break;
                        case 4:
                            f0E8 = fr.E(bVar, c0346lf, false);
                            break;
                        case 5:
                            f0E10 = fr.E(bVar, c0346lf, true);
                            break;
                        case 6:
                            f0E12 = fr.E(bVar, c0346lf, false);
                            break;
                        case 7:
                            f0E9 = fr.E(bVar, c0346lf, true);
                            break;
                        case 8:
                            f0E11 = fr.E(bVar, c0346lf, false);
                            break;
                        case 9:
                            zC10 = bVar.C();
                            break;
                        case 10:
                            z2 = bVar.E() == 3;
                            break;
                        default:
                            bVar.J();
                            bVar.K();
                            break;
                    }
                }
                c0588u6 = new C0433oi(strF13, polystarShape$TypeA, f0E7, m0B3, f0E8, f0E9, f0E10, f0E11, f0E12, zC10, z2);
                fl = c0588u6;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "st":
                C0667x1 c0667x12 = Ol.a;
                ArrayList arrayList3 = new ArrayList();
                boolean zC11 = false;
                E0 e4 = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType2 = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = null;
                String strF14 = null;
                F0 f1 = null;
                E0 e0D2 = null;
                F0 f0E13 = null;
                float fD2 = 0.0f;
                while (bVar.B()) {
                    switch (bVar.I(Ol.a)) {
                        case 0:
                            strF14 = bVar.F();
                            break;
                        case 1:
                            e0D2 = fr.D(bVar, c0346lf);
                            break;
                        case 2:
                            f0E13 = fr.E(bVar, c0346lf, true);
                            break;
                        case 3:
                            e4 = fr.G(bVar, c0346lf);
                            break;
                        case 4:
                            shapeStroke$LineCapType2 = ShapeStroke$LineCapType.values()[bVar.E() - 1];
                            break;
                        case 5:
                            shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.values()[bVar.E() - 1];
                            break;
                        case 6:
                            fD2 = (float) bVar.D();
                            break;
                        case 7:
                            zC11 = bVar.C();
                            break;
                        case 8:
                            bVar.a();
                            while (bVar.B()) {
                                bVar.b();
                                String strF15 = null;
                                F0 f0E14 = null;
                                while (bVar.B()) {
                                    int I13 = bVar.I(Ol.b);
                                    if (I13 == 0) {
                                        strF15 = bVar.F();
                                    } else if (I13 != 1) {
                                        bVar.J();
                                        bVar.K();
                                    } else {
                                        f0E14 = fr.E(bVar, c0346lf, true);
                                    }
                                }
                                bVar.p();
                                strF15.getClass();
                                switch (strF15) {
                                    case "d":
                                    case "g":
                                        arrayList3.add(f0E14);
                                        break;
                                    case "o":
                                        f1 = f0E14;
                                        break;
                                }
                            }
                            bVar.m();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((F0) arrayList3.get(0));
                            }
                            break;
                        default:
                            bVar.K();
                            break;
                    }
                }
                if (e4 == null) {
                    e4 = new E0(Collections.singletonList(new Xd(100)), 2);
                }
                E0 e5 = e4;
                if (shapeStroke$LineCapType2 == null) {
                    shapeStroke$LineCapType2 = ShapeStroke$LineCapType.b;
                }
                ShapeStroke$LineCapType shapeStroke$LineCapType3 = shapeStroke$LineCapType2;
                if (shapeStroke$LineJoinType2 == null) {
                    shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.b;
                }
                hb = new Nl(strF14, f1, arrayList3, e0D2, e5, f0E13, shapeStroke$LineCapType3, shapeStroke$LineJoinType2, fD2, zC11);
                fl = hb;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "tm":
                C0667x1 c0667x13 = Pl.a;
                boolean zC12 = false;
                String strF16 = null;
                ShapeTrimPath$Type shapeTrimPath$Type2 = null;
                F0 f0E15 = null;
                F0 f0E16 = null;
                F0 f0E17 = null;
                while (bVar.B()) {
                    int I14 = bVar.I(Pl.a);
                    if (I14 == 0) {
                        f0E15 = fr.E(bVar, c0346lf, false);
                    } else if (I14 == 1) {
                        f0E16 = fr.E(bVar, c0346lf, false);
                    } else if (I14 == 2) {
                        f0E17 = fr.E(bVar, c0346lf, false);
                    } else if (I14 == 3) {
                        strF16 = bVar.F();
                    } else if (I14 == 4) {
                        int iE7 = bVar.E();
                        if (iE7 == 1) {
                            shapeTrimPath$Type = ShapeTrimPath$Type.b;
                        } else {
                            if (iE7 != 2) {
                                throw new IllegalArgumentException(AbstractC0517rj.h(iE7, "Unknown trim path type "));
                            }
                            shapeTrimPath$Type = ShapeTrimPath$Type.c;
                        }
                        shapeTrimPath$Type2 = shapeTrimPath$Type;
                    } else if (I14 != 5) {
                        bVar.K();
                    } else {
                        zC12 = bVar.C();
                    }
                }
                c0588u6 = new C0462pj(strF16, shapeTrimPath$Type2, f0E15, f0E16, f0E17, zC12);
                fl = c0588u6;
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            case "tr":
                fl = L0.a(bVar, c0346lf);
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
            default:
                AbstractC0068bf.b("Unknown shape type ".concat(strF));
                while (bVar.B()) {
                    bVar.K();
                }
                bVar.p();
                return fl;
        }
    }
}
