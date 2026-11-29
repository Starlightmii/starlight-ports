package com.oplus.systemui.plugins.r8;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0513rf {
    public static final C0667x1 a = C0667x1.s("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final C0667x1 b = C0667x1.s("id", "layers", "w", "h", "p", "u");
    public static final C0667x1 c = C0667x1.s("list");
    public static final C0667x1 d = C0667x1.s("cm", "tm", "dr");

    public static C0346lf a(com.airbnb.lottie.parser.moshi.b bVar) throws JsonEncodingException, EOFException {
        float f;
        ArrayList arrayList;
        float f2;
        float fC = AbstractC0579tp.c();
        C0179ff c0179ff = new C0179ff();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        C0269im c0269im = new C0269im();
        C0346lf c0346lf = new C0346lf();
        bVar.b();
        float fD = 0.0f;
        int iE = 0;
        int iE2 = 0;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        while (bVar.B()) {
            switch (bVar.I(a)) {
                case 0:
                    iE = bVar.E();
                    break;
                case 1:
                    iE2 = bVar.E();
                    break;
                case 2:
                    f = fC;
                    fD2 = (float) bVar.D();
                    fC = f;
                    break;
                case 3:
                    f = fC;
                    fD = ((float) bVar.D()) - 0.01f;
                    fC = f;
                    break;
                case 4:
                    f = fC;
                    fD3 = (float) bVar.D();
                    fC = f;
                    break;
                case 5:
                    f = fC;
                    arrayList = arrayList3;
                    f2 = fD;
                    String[] strArrSplit = bVar.F().split("\\.");
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    int i3 = Integer.parseInt(strArrSplit[2]);
                    if (i < 4 || (i <= 4 && (i2 < 4 || (i2 <= 4 && i3 < 0)))) {
                        c0346lf.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
                case 6:
                    f = fC;
                    arrayList = arrayList3;
                    f2 = fD;
                    bVar.a();
                    int i4 = 0;
                    while (bVar.B()) {
                        C0150ee c0150eeA = AbstractC0178fe.a(bVar, c0346lf);
                        if (c0150eeA.e == Layer$LayerType.c) {
                            i4++;
                        }
                        arrayList2.add(c0150eeA);
                        c0179ff.e(c0150eeA.d, c0150eeA);
                        if (i4 > 4) {
                            AbstractC0068bf.b("You have " + i4 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    bVar.m();
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
                case 7:
                    f = fC;
                    arrayList = arrayList3;
                    f2 = fD;
                    bVar.a();
                    while (bVar.B()) {
                        ArrayList arrayList4 = new ArrayList();
                        C0179ff c0179ff2 = new C0179ff();
                        bVar.b();
                        String strF = null;
                        String strF2 = null;
                        String strF3 = null;
                        int iE3 = 0;
                        int iE4 = 0;
                        while (bVar.B()) {
                            int I = bVar.I(b);
                            if (I == 0) {
                                strF = bVar.F();
                            } else if (I == 1) {
                                bVar.a();
                                while (bVar.B()) {
                                    C0150ee c0150eeA2 = AbstractC0178fe.a(bVar, c0346lf);
                                    c0179ff2.e(c0150eeA2.d, c0150eeA2);
                                    arrayList4.add(c0150eeA2);
                                }
                                bVar.m();
                            } else if (I == 2) {
                                iE3 = bVar.E();
                            } else if (I == 3) {
                                iE4 = bVar.E();
                            } else if (I == 4) {
                                strF2 = bVar.F();
                            } else if (I != 5) {
                                bVar.J();
                                bVar.K();
                            } else {
                                strF3 = bVar.F();
                            }
                        }
                        bVar.p();
                        if (strF2 != null) {
                            map2.put(strF, new Bf(strF, iE3, iE4, strF2, strF3));
                        } else {
                            map.put(strF, arrayList4);
                        }
                    }
                    bVar.m();
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
                case 8:
                    f = fC;
                    f2 = fD;
                    bVar.b();
                    while (bVar.B()) {
                        if (bVar.I(c) != 0) {
                            bVar.J();
                            bVar.K();
                        } else {
                            bVar.a();
                            while (bVar.B()) {
                                C0667x1 c0667x1 = Ya.a;
                                bVar.b();
                                String strF4 = null;
                                String strF5 = null;
                                String strF6 = null;
                                while (bVar.B()) {
                                    int I2 = bVar.I(Ya.a);
                                    if (I2 != 0) {
                                        ArrayList arrayList5 = arrayList3;
                                        if (I2 == 1) {
                                            strF5 = bVar.F();
                                        } else if (I2 == 2) {
                                            strF6 = bVar.F();
                                        } else if (I2 != 3) {
                                            bVar.J();
                                            bVar.K();
                                        } else {
                                            bVar.D();
                                        }
                                        arrayList3 = arrayList5;
                                    } else {
                                        strF4 = bVar.F();
                                    }
                                }
                                bVar.p();
                                map3.put(strF5, new Ua(strF4, strF5, strF6));
                                arrayList3 = arrayList3;
                            }
                            bVar.m();
                        }
                    }
                    arrayList = arrayList3;
                    bVar.p();
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
                case 9:
                    f = fC;
                    f2 = fD;
                    bVar.a();
                    while (bVar.B()) {
                        C0667x1 c0667x2 = Xa.a;
                        ArrayList arrayList6 = new ArrayList();
                        bVar.b();
                        double D = 0.0d;
                        String strF7 = null;
                        String strF8 = null;
                        char cCharAt = 0;
                        while (bVar.B()) {
                            int I3 = bVar.I(Xa.a);
                            if (I3 == 0) {
                                cCharAt = bVar.F().charAt(0);
                            } else if (I3 == 1) {
                                bVar.D();
                            } else if (I3 == 2) {
                                D = bVar.D();
                            } else if (I3 == 3) {
                                strF7 = bVar.F();
                            } else if (I3 == 4) {
                                strF8 = bVar.F();
                            } else if (I3 != 5) {
                                bVar.J();
                                bVar.K();
                            } else {
                                bVar.b();
                                while (bVar.B()) {
                                    if (bVar.I(Xa.b) != 0) {
                                        bVar.J();
                                        bVar.K();
                                    } else {
                                        bVar.a();
                                        while (bVar.B()) {
                                            arrayList6.add((Hl) Q7.a(bVar, c0346lf));
                                        }
                                        bVar.m();
                                    }
                                }
                                bVar.p();
                            }
                        }
                        bVar.p();
                        Wa wa = new Wa(arrayList6, cCharAt, D, strF7, strF8);
                        c0269im.c(wa.hashCode(), wa);
                    }
                    bVar.m();
                    arrayList = arrayList3;
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
                case 10:
                    bVar.a();
                    while (bVar.B()) {
                        bVar.b();
                        String strF9 = null;
                        float fD4 = 0.0f;
                        float fD5 = 0.0f;
                        while (bVar.B()) {
                            int I4 = bVar.I(d);
                            if (I4 != 0) {
                                float f3 = fC;
                                if (I4 == 1) {
                                    fD4 = (float) bVar.D();
                                } else if (I4 != 2) {
                                    bVar.J();
                                    bVar.K();
                                } else {
                                    fD5 = (float) bVar.D();
                                }
                                fC = f3;
                            } else {
                                strF9 = bVar.F();
                            }
                        }
                        float f4 = fC;
                        bVar.p();
                        arrayList3.add(new Vf(strF9, fD4, fD5));
                        fD = fD;
                        fC = f4;
                    }
                    f = fC;
                    f2 = fD;
                    bVar.m();
                    arrayList = arrayList3;
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
                default:
                    bVar.J();
                    bVar.K();
                    f = fC;
                    arrayList = arrayList3;
                    f2 = fD;
                    fD = f2;
                    arrayList3 = arrayList;
                    fC = f;
                    break;
            }
        }
        float f5 = fC;
        Rect rect = new Rect(0, 0, (int) (iE * f5), (int) (iE2 * f5));
        float fC2 = AbstractC0579tp.c();
        c0346lf.k = rect;
        c0346lf.l = fD2;
        c0346lf.m = fD;
        c0346lf.n = fD3;
        c0346lf.j = arrayList2;
        c0346lf.i = c0179ff;
        c0346lf.c = map;
        c0346lf.d = map2;
        c0346lf.e = fC2;
        c0346lf.h = c0269im;
        c0346lf.f = map3;
        c0346lf.g = arrayList3;
        return c0346lf;
    }
}
