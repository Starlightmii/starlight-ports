package o1;

import android.graphics.Rect;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q8.b f7517a = q8.b.n("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q8.b f7518b = q8.b.n("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q8.b f7519c = q8.b.n("list");
    public static final q8.b d = q8.b.n("cm", "tm", "dr");

    public static com.airbnb.lottie.j a(p1.c cVar) throws p1.a, EOFException {
        float f2;
        ArrayList arrayList;
        float f10;
        float fC = q1.g.c();
        l.e eVar = new l.e();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        l.m mVar = new l.m();
        com.airbnb.lottie.j jVar = new com.airbnb.lottie.j();
        cVar.j();
        float fG = 0.0f;
        int iH = 0;
        int iH2 = 0;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        while (cVar.E()) {
            switch (cVar.L(f7517a)) {
                case 0:
                    iH = cVar.H();
                    break;
                case 1:
                    iH2 = cVar.H();
                    break;
                case 2:
                    f2 = fC;
                    fG2 = (float) cVar.G();
                    fC = f2;
                    break;
                case 3:
                    f2 = fC;
                    fG = ((float) cVar.G()) - 0.01f;
                    fC = f2;
                    break;
                case 4:
                    f2 = fC;
                    fG3 = (float) cVar.G();
                    fC = f2;
                    break;
                case 5:
                    f2 = fC;
                    arrayList = arrayList3;
                    f10 = fG;
                    String[] strArrSplit = cVar.I().split("\\.");
                    int i7 = Integer.parseInt(strArrSplit[0]);
                    int i10 = Integer.parseInt(strArrSplit[1]);
                    int i11 = Integer.parseInt(strArrSplit[2]);
                    if (i7 < 4 || (i7 <= 4 && (i10 < 4 || (i10 <= 4 && i11 < 0)))) {
                        jVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
                case 6:
                    f2 = fC;
                    arrayList = arrayList3;
                    f10 = fG;
                    cVar.b();
                    int i12 = 0;
                    while (cVar.E()) {
                        m1.e eVarA = q.a(cVar, jVar);
                        if (eVarA.f7122e == 3) {
                            i12++;
                        }
                        arrayList2.add(eVarA);
                        eVar.e(eVarA, eVarA.d);
                        if (i12 > 4) {
                            q1.b.b("You have " + i12 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    cVar.n();
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
                case 7:
                    f2 = fC;
                    arrayList = arrayList3;
                    f10 = fG;
                    cVar.b();
                    while (cVar.E()) {
                        ArrayList arrayList4 = new ArrayList();
                        l.e eVar2 = new l.e();
                        cVar.j();
                        String strI = null;
                        String strI2 = null;
                        String strI3 = null;
                        int iH3 = 0;
                        int iH4 = 0;
                        while (cVar.E()) {
                            int iL = cVar.L(f7518b);
                            if (iL == 0) {
                                strI = cVar.I();
                            } else if (iL == 1) {
                                cVar.b();
                                while (cVar.E()) {
                                    m1.e eVarA2 = q.a(cVar, jVar);
                                    eVar2.e(eVarA2, eVarA2.d);
                                    arrayList4.add(eVarA2);
                                }
                                cVar.n();
                            } else if (iL == 2) {
                                iH3 = cVar.H();
                            } else if (iL == 3) {
                                iH4 = cVar.H();
                            } else if (iL == 4) {
                                strI2 = cVar.I();
                            } else if (iL != 5) {
                                cVar.M();
                                cVar.N();
                            } else {
                                strI3 = cVar.I();
                            }
                        }
                        cVar.o();
                        if (strI2 != null) {
                            map2.put(strI, new com.airbnb.lottie.y(strI, iH3, iH4, strI2, strI3));
                        } else {
                            map.put(strI, arrayList4);
                        }
                    }
                    cVar.n();
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
                case 8:
                    f2 = fC;
                    f10 = fG;
                    cVar.j();
                    while (cVar.E()) {
                        if (cVar.L(f7519c) != 0) {
                            cVar.M();
                            cVar.N();
                        } else {
                            cVar.b();
                            while (cVar.E()) {
                                q8.b bVar = k.f7503a;
                                cVar.j();
                                String strI4 = null;
                                String strI5 = null;
                                String strI6 = null;
                                while (cVar.E()) {
                                    int iL2 = cVar.L(k.f7503a);
                                    if (iL2 != 0) {
                                        ArrayList arrayList5 = arrayList3;
                                        if (iL2 == 1) {
                                            strI5 = cVar.I();
                                        } else if (iL2 == 2) {
                                            strI6 = cVar.I();
                                        } else if (iL2 != 3) {
                                            cVar.M();
                                            cVar.N();
                                        } else {
                                            cVar.G();
                                        }
                                        arrayList3 = arrayList5;
                                    } else {
                                        strI4 = cVar.I();
                                    }
                                }
                                cVar.o();
                                map3.put(strI5, new j1.c(strI4, strI5, strI6));
                                arrayList3 = arrayList3;
                            }
                            cVar.n();
                        }
                    }
                    arrayList = arrayList3;
                    cVar.o();
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
                case 9:
                    f2 = fC;
                    f10 = fG;
                    cVar.b();
                    while (cVar.E()) {
                        q8.b bVar2 = j.f7501a;
                        ArrayList arrayList6 = new ArrayList();
                        cVar.j();
                        double dG = 0.0d;
                        String strI7 = null;
                        String strI8 = null;
                        char cCharAt = 0;
                        while (cVar.E()) {
                            int iL3 = cVar.L(j.f7501a);
                            if (iL3 == 0) {
                                cCharAt = cVar.I().charAt(0);
                            } else if (iL3 == 1) {
                                cVar.G();
                            } else if (iL3 == 2) {
                                dG = cVar.G();
                            } else if (iL3 == 3) {
                                strI7 = cVar.I();
                            } else if (iL3 == 4) {
                                strI8 = cVar.I();
                            } else if (iL3 != 5) {
                                cVar.M();
                                cVar.N();
                            } else {
                                cVar.j();
                                while (cVar.E()) {
                                    if (cVar.L(j.f7502b) != 0) {
                                        cVar.M();
                                        cVar.N();
                                    } else {
                                        cVar.b();
                                        while (cVar.E()) {
                                            arrayList6.add((l1.m) g.a(cVar, jVar));
                                        }
                                        cVar.n();
                                    }
                                }
                                cVar.o();
                            }
                        }
                        cVar.o();
                        j1.d dVar = new j1.d(arrayList6, cCharAt, dG, strI7, strI8);
                        mVar.c(dVar.hashCode(), dVar);
                    }
                    cVar.n();
                    arrayList = arrayList3;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
                case 10:
                    cVar.b();
                    while (cVar.E()) {
                        cVar.j();
                        String strI9 = null;
                        float fG4 = 0.0f;
                        float fG5 = 0.0f;
                        while (cVar.E()) {
                            int iL4 = cVar.L(d);
                            if (iL4 != 0) {
                                float f11 = fC;
                                if (iL4 == 1) {
                                    fG4 = (float) cVar.G();
                                } else if (iL4 != 2) {
                                    cVar.M();
                                    cVar.N();
                                } else {
                                    fG5 = (float) cVar.G();
                                }
                                fC = f11;
                            } else {
                                strI9 = cVar.I();
                            }
                        }
                        float f12 = fC;
                        cVar.o();
                        arrayList3.add(new j1.h(strI9, fG4, fG5));
                        fG = fG;
                        fC = f12;
                    }
                    f2 = fC;
                    f10 = fG;
                    cVar.n();
                    arrayList = arrayList3;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
                default:
                    cVar.M();
                    cVar.N();
                    f2 = fC;
                    arrayList = arrayList3;
                    f10 = fG;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    break;
            }
        }
        float f13 = fC;
        Rect rect = new Rect(0, 0, (int) (iH * f13), (int) (iH2 * f13));
        float fC2 = q1.g.c();
        jVar.f2822k = rect;
        jVar.f2823l = fG2;
        jVar.f2824m = fG;
        jVar.f2825n = fG3;
        jVar.j = arrayList2;
        jVar.f2821i = eVar;
        jVar.f2816c = map;
        jVar.d = map2;
        jVar.f2817e = fC2;
        jVar.f2820h = mVar;
        jVar.f2818f = map3;
        jVar.f2819g = arrayList3;
        return jVar;
    }
}
