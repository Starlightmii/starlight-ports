package com.oplus.systemui.plugins.r8;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.util.ArrayList;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0178fe {
    public static final C0667x1 a = C0667x1.s("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final C0667x1 b = C0667x1.s("d", "a");
    public static final C0667x1 c = C0667x1.s("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static C0150ee a(com.airbnb.lottie.parser.moshi.b bVar, C0346lf c0346lf) {
        int i;
        boolean z;
        int i2;
        F0 f0;
        F0 f1;
        F0 f2;
        F0 f3;
        int i3;
        int i4 = 4;
        int i5 = 2;
        Layer$MatteType layer$MatteType = Layer$MatteType.b;
        LBlendMode lBlendMode = LBlendMode.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bVar.b();
        Float fValueOf = Float.valueOf(0.0f);
        float fD = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        long jE = 0;
        boolean z2 = false;
        LBlendMode lBlendMode2 = lBlendMode;
        boolean z3 = false;
        int iC = 0;
        int color = 0;
        boolean zC = false;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        float fD4 = 0.0f;
        long jE2 = -1;
        String strF = null;
        K0 k0 = null;
        Layer$LayerType layer$LayerType = null;
        String strF2 = null;
        Vg vg = null;
        N6 n6 = null;
        E0 e0 = null;
        F0 f0E = null;
        Layer$MatteType layer$MatteType2 = layer$MatteType;
        int iC2 = 0;
        String strF3 = "UNSET";
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        R7 r7 = null;
        while (bVar.B()) {
            switch (bVar.I(a)) {
                case 0:
                    i = iC2;
                    strF3 = bVar.F();
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case 1:
                    i = iC2;
                    jE = bVar.E();
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case 2:
                    i = iC2;
                    strF = bVar.F();
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case 3:
                    i = iC2;
                    z = z2;
                    int iE = bVar.E();
                    layer$LayerType = iE < 6 ? Layer$LayerType.values()[iE] : Layer$LayerType.d;
                    z2 = z;
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case 4:
                    i = iC2;
                    jE2 = bVar.E();
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case 5:
                    i = iC2;
                    iC = (int) (AbstractC0579tp.c() * bVar.E());
                    iC2 = i;
                    i5 = 2;
                    break;
                case 6:
                    i5 = 2;
                    iC2 = (int) (AbstractC0579tp.c() * bVar.E());
                    break;
                case 7:
                    i = iC2;
                    color = Color.parseColor(bVar.F());
                    iC2 = i;
                    i5 = 2;
                    break;
                case 8:
                    i = iC2;
                    k0 = L0.a(bVar, c0346lf);
                    iC2 = i;
                    i5 = 2;
                    break;
                case 9:
                    i = iC2;
                    z = z2;
                    int iE2 = bVar.E();
                    if (iE2 < Layer$MatteType.values().length) {
                        layer$MatteType2 = Layer$MatteType.values()[iE2];
                        int iOrdinal = layer$MatteType2.ordinal();
                        if (iOrdinal != 3) {
                            i4 = 4;
                            if (iOrdinal == 4) {
                                c0346lf.a("Unsupported matte type: Luma Inverted");
                            }
                        } else {
                            i4 = 4;
                            c0346lf.a("Unsupported matte type: Luma");
                        }
                        c0346lf.o++;
                        z2 = z;
                        iC2 = i;
                        i5 = 2;
                    } else {
                        c0346lf.a("Unsupported matte type: " + iE2);
                        z2 = z;
                        iC2 = i;
                        i4 = 4;
                        i5 = 2;
                    }
                    break;
                case 10:
                    i = iC2;
                    Mask$MaskMode mask$MaskMode = null;
                    bVar.a();
                    while (bVar.B()) {
                        bVar.b();
                        Mask$MaskMode mask$MaskMode2 = mask$MaskMode;
                        Mask$MaskMode mask$MaskMode3 = mask$MaskMode2;
                        E0 e0G = mask$MaskMode3;
                        boolean zC2 = false;
                        E0 e1 = mask$MaskMode3;
                        while (bVar.B()) {
                            String strQ = bVar.Q();
                            strQ.getClass();
                            switch (strQ.hashCode()) {
                                case 111:
                                    i2 = !strQ.equals("o") ? -1 : 0;
                                    break;
                                case 3588:
                                    i2 = !strQ.equals("pt") ? -1 : 1;
                                    break;
                                case 104433:
                                    i2 = !strQ.equals("inv") ? -1 : i5;
                                    break;
                                case 3357091:
                                    i2 = !strQ.equals("mode") ? -1 : 3;
                                    break;
                                default:
                                    i2 = -1;
                                    break;
                            }
                            switch (i2) {
                                case 0:
                                    e0G = fr.G(bVar, c0346lf);
                                    break;
                                case 1:
                                    e1 = new E0(AbstractC0039ae.a(bVar, c0346lf, AbstractC0579tp.c(), El.b, false), 5);
                                    break;
                                case 2:
                                    zC2 = bVar.C();
                                    break;
                                case 3:
                                    String strF4 = bVar.F();
                                    strF4.getClass();
                                    Mask$MaskMode mask$MaskMode4 = Mask$MaskMode.b;
                                    switch (strF4) {
                                        case "a":
                                            mask$MaskMode2 = mask$MaskMode4;
                                            break;
                                        case "i":
                                            c0346lf.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            mask$MaskMode2 = Mask$MaskMode.d;
                                            break;
                                        case "n":
                                            mask$MaskMode2 = Mask$MaskMode.e;
                                            break;
                                        case "s":
                                            mask$MaskMode2 = Mask$MaskMode.c;
                                            break;
                                        default:
                                            AbstractC0068bf.b("Unknown mask mode " + strQ + ". Defaulting to Add.");
                                            mask$MaskMode2 = mask$MaskMode4;
                                            break;
                                    }
                                    break;
                                default:
                                    bVar.K();
                                    break;
                            }
                            i5 = 2;
                            e1 = e1;
                            e0G = e0G;
                        }
                        bVar.p();
                        arrayList.add(new Wf(mask$MaskMode2, e1, e0G, zC2));
                        mask$MaskMode = null;
                        i5 = 2;
                    }
                    z = false;
                    c0346lf.o += arrayList.size();
                    bVar.m();
                    z2 = z;
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                    i = iC2;
                    bVar.a();
                    while (bVar.B()) {
                        P7 p7A = Q7.a(bVar, c0346lf);
                        if (p7A != null) {
                            arrayList2.add(p7A);
                        }
                    }
                    bVar.m();
                    z = false;
                    z2 = z;
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                    bVar.b();
                    while (bVar.B()) {
                        int I = bVar.I(b);
                        if (I == 0) {
                            e0 = new E0(AbstractC0039ae.a(bVar, c0346lf, AbstractC0579tp.c(), Z8.b, false), 6);
                        } else if (I != 1) {
                            bVar.J();
                            bVar.K();
                        } else {
                            bVar.a();
                            if (bVar.B()) {
                                C0667x1 c0667x1 = J0.a;
                                bVar.b();
                                R7 r8 = null;
                                while (bVar.B()) {
                                    if (bVar.I(J0.a) != 0) {
                                        bVar.J();
                                        bVar.K();
                                    } else {
                                        bVar.b();
                                        E0 e0D = null;
                                        E0 e0D2 = null;
                                        F0 f0E2 = null;
                                        F0 f0E3 = null;
                                        while (bVar.B()) {
                                            int I2 = bVar.I(J0.b);
                                            if (I2 == 0) {
                                                e0D = fr.D(bVar, c0346lf);
                                            } else if (I2 == 1) {
                                                e0D2 = fr.D(bVar, c0346lf);
                                            } else if (I2 == i5) {
                                                f0E2 = fr.E(bVar, c0346lf, true);
                                            } else if (I2 != 3) {
                                                bVar.J();
                                                bVar.K();
                                            } else {
                                                f0E3 = fr.E(bVar, c0346lf, true);
                                            }
                                        }
                                        bVar.p();
                                        r8 = new R7(e0D, e0D2, f0E2, f0E3);
                                    }
                                }
                                bVar.p();
                                if (r8 == null) {
                                    r8 = new R7(null, null, null, null);
                                }
                                r7 = r8;
                            }
                            while (bVar.B()) {
                                bVar.K();
                            }
                            bVar.m();
                        }
                    }
                    bVar.p();
                    iC2 = iC2;
                    i4 = 4;
                    z2 = false;
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                    bVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (bVar.B()) {
                        bVar.b();
                        while (bVar.B()) {
                            int I3 = bVar.I(c);
                            if (I3 == 0) {
                                int iE3 = bVar.E();
                                if (iE3 == 29) {
                                    C0667x1 c0667x2 = AbstractC0362m3.a;
                                    vg = null;
                                    while (bVar.B()) {
                                        if (bVar.I(AbstractC0362m3.a) != 0) {
                                            bVar.J();
                                            bVar.K();
                                        } else {
                                            bVar.a();
                                            while (bVar.B()) {
                                                bVar.b();
                                                boolean z4 = false;
                                                Vg vg2 = null;
                                                while (bVar.B()) {
                                                    int I4 = bVar.I(AbstractC0362m3.b);
                                                    if (I4 == 0) {
                                                        z4 = bVar.E() == 0;
                                                    } else if (I4 != 1) {
                                                        bVar.J();
                                                        bVar.K();
                                                    } else if (z4) {
                                                        vg2 = new Vg(i4, fr.E(bVar, c0346lf, true));
                                                    } else {
                                                        bVar.K();
                                                    }
                                                }
                                                bVar.p();
                                                if (vg2 != null) {
                                                    vg = vg2;
                                                }
                                            }
                                            bVar.m();
                                        }
                                    }
                                } else if (iE3 == 25) {
                                    C0368m9 c0368m9 = new C0368m9();
                                    while (bVar.B()) {
                                        if (bVar.I(C0368m9.f) != 0) {
                                            bVar.J();
                                            bVar.K();
                                        } else {
                                            bVar.a();
                                            while (bVar.B()) {
                                                bVar.b();
                                                String strF5 = "";
                                                while (bVar.B()) {
                                                    int I5 = bVar.I(C0368m9.g);
                                                    if (I5 == 0) {
                                                        strF5 = bVar.F();
                                                    } else if (I5 == 1) {
                                                        strF5.getClass();
                                                        switch (strF5.hashCode()) {
                                                            case 353103893:
                                                                i3 = !strF5.equals("Distance") ? -1 : 0;
                                                                break;
                                                            case 397447147:
                                                                i3 = !strF5.equals("Opacity") ? -1 : 1;
                                                                break;
                                                            case 1041377119:
                                                                i3 = !strF5.equals("Direction") ? -1 : i5;
                                                                break;
                                                            case 1379387491:
                                                                i3 = !strF5.equals("Shadow Color") ? -1 : 3;
                                                                break;
                                                            case 1383710113:
                                                                i3 = !strF5.equals("Softness") ? -1 : i4;
                                                                break;
                                                            default:
                                                                i3 = -1;
                                                                break;
                                                        }
                                                        switch (i3) {
                                                            case 0:
                                                                c0368m9.d = fr.E(bVar, c0346lf, true);
                                                                break;
                                                            case 1:
                                                                c0368m9.b = fr.E(bVar, c0346lf, false);
                                                                break;
                                                            case 2:
                                                                c0368m9.c = fr.E(bVar, c0346lf, false);
                                                                break;
                                                            case 3:
                                                                c0368m9.a = fr.D(bVar, c0346lf);
                                                                break;
                                                            case 4:
                                                                c0368m9.e = fr.E(bVar, c0346lf, true);
                                                                break;
                                                            default:
                                                                bVar.K();
                                                                break;
                                                        }
                                                    } else {
                                                        bVar.J();
                                                        bVar.K();
                                                    }
                                                }
                                                bVar.p();
                                            }
                                            bVar.m();
                                        }
                                    }
                                    E0 e2 = c0368m9.a;
                                    n6 = (e2 == null || (f0 = c0368m9.b) == null || (f1 = c0368m9.c) == null || (f2 = c0368m9.d) == null || (f3 = c0368m9.e) == null) ? null : new N6(e2, f0, f1, f2, f3);
                                }
                            } else if (I3 != 1) {
                                bVar.J();
                                bVar.K();
                            } else {
                                arrayList3.add(bVar.F());
                            }
                            i4 = 4;
                        }
                        bVar.p();
                        i4 = 4;
                    }
                    bVar.m();
                    c0346lf.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    iC2 = iC2;
                    i4 = 4;
                    z2 = false;
                    break;
                case 14:
                    fD = (float) bVar.D();
                    z2 = false;
                    break;
                case 15:
                    fD4 = (float) bVar.D();
                    z2 = false;
                    break;
                case 16:
                    fD2 = (float) (bVar.D() * ((double) AbstractC0579tp.c()));
                    iC2 = iC2;
                    z2 = false;
                    break;
                case 17:
                    fD3 = (float) (bVar.D() * ((double) AbstractC0579tp.c()));
                    iC2 = iC2;
                    z2 = false;
                    break;
                case 18:
                    fD5 = (float) bVar.D();
                    break;
                case 19:
                    fD6 = (float) bVar.D();
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                    f0E = fr.E(bVar, c0346lf, z2);
                    break;
                case 21:
                    strF2 = bVar.F();
                    break;
                case 22:
                    zC = bVar.C();
                    break;
                case 23:
                    z3 = bVar.E() != 1 ? z2 : true;
                    break;
                case 24:
                    int iE4 = bVar.E();
                    if (iE4 < LBlendMode.values().length) {
                        lBlendMode2 = LBlendMode.values()[iE4];
                    } else {
                        c0346lf.a("Unsupported Blend Mode: " + iE4);
                        lBlendMode2 = lBlendMode;
                    }
                    break;
                default:
                    bVar.J();
                    bVar.K();
                    i = iC2;
                    z = z2;
                    z2 = z;
                    iC2 = i;
                    i4 = 4;
                    i5 = 2;
                    break;
            }
        }
        int i6 = iC2;
        bVar.p();
        ArrayList arrayList4 = new ArrayList();
        if (fD5 > 0.0f) {
            arrayList4.add(new Xd(c0346lf, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(fD5)));
        }
        if (fD6 <= 0.0f) {
            fD6 = c0346lf.m;
        }
        arrayList4.add(new Xd(c0346lf, fValueOf2, fValueOf2, (Interpolator) null, fD5, Float.valueOf(fD6)));
        arrayList4.add(new Xd(c0346lf, fValueOf, fValueOf, (Interpolator) null, fD6, Float.valueOf(Float.MAX_VALUE)));
        if (strF3.endsWith(".ai") || "ai".equals(strF2)) {
            c0346lf.a("Convert your Illustrator layers to shape layers.");
        }
        boolean z5 = z3;
        if (z5) {
            if (k0 == null) {
                k0 = new K0();
            }
            K0 k1 = k0;
            k1.j = z5;
            k0 = k1;
        }
        return new C0150ee(arrayList2, c0346lf, strF3, jE, layer$LayerType, jE2, strF, arrayList, k0, iC, i6, color, fD, fD4, fD2, fD3, e0, r7, arrayList4, layer$MatteType2, f0E, zC, vg, n6, lBlendMode2);
    }
}
