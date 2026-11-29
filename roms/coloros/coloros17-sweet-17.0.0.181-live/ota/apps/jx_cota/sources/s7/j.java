package s7;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.i f9071a = x1.i.h("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1.i f9072b = x1.i.h("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x1.i f9073c = x1.i.h("list");
    public static final x1.i d = x1.i.h("cm", "tm", "dr");

    public static com.oplus.anim.a a(t7.b bVar) {
        float f2;
        ArrayList arrayList;
        float f10;
        int i7;
        float f11;
        int i10;
        float fC = u7.f.c();
        l.e eVar = new l.e();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        l.m mVar = new l.m();
        com.oplus.anim.a aVar = new com.oplus.anim.a();
        bVar.j();
        float fG = 0.0f;
        int iH = 0;
        int iH2 = 0;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        while (bVar.E()) {
            switch (bVar.L(f9071a)) {
                case 0:
                    iH = bVar.H();
                    break;
                case 1:
                    iH2 = bVar.H();
                    break;
                case 2:
                    fG2 = (float) bVar.G();
                    fC = fC;
                    break;
                case 3:
                    fG = ((float) bVar.G()) - 0.01f;
                    fC = fC;
                    break;
                case 4:
                    fG3 = (float) bVar.G();
                    fC = fC;
                    break;
                case 5:
                    f2 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    mVar = mVar;
                    f10 = fG;
                    i7 = iH2;
                    f11 = fG2;
                    String[] strArrSplit = bVar.I().split("\\.");
                    int i11 = Integer.parseInt(strArrSplit[0]);
                    int i12 = Integer.parseInt(strArrSplit[1]);
                    int i13 = Integer.parseInt(strArrSplit[2]);
                    if (i11 < 4 || (i11 <= 4 && (i12 < 4 || (i12 <= 4 && i13 < 0)))) {
                        aVar.a("EffectiveAnimation only supports bodymovin >= 4.4.0");
                    }
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
                case 6:
                    f2 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    mVar = mVar;
                    f10 = fG;
                    i7 = iH2;
                    f11 = fG2;
                    bVar.b();
                    int i14 = 0;
                    while (bVar.E()) {
                        q7.e eVarA = r.a(bVar, aVar);
                        if (eVarA.f8451e == 3) {
                            i14++;
                        }
                        arrayList2.add(eVarA);
                        eVar.e(eVarA, eVarA.d);
                        if (i14 > 4) {
                            u7.c.b("You have " + i14 + " images. EffectiveAnimation should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    bVar.n();
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
                case 7:
                    f2 = fC;
                    arrayList = arrayList3;
                    f10 = fG;
                    bVar.b();
                    while (bVar.E()) {
                        ArrayList arrayList4 = new ArrayList();
                        l.e eVar2 = new l.e();
                        bVar.j();
                        HashMap map4 = map3;
                        String strI = null;
                        String strI2 = null;
                        int iH3 = 0;
                        int iH4 = 0;
                        while (bVar.E()) {
                            mVar = mVar;
                            int iL = bVar.L(f9072b);
                            if (iL != 0) {
                                float f12 = fG2;
                                if (iL != 1) {
                                    if (iL == 2) {
                                        iH3 = bVar.H();
                                    } else if (iL == 3) {
                                        iH4 = bVar.H();
                                    } else if (iL == 4) {
                                        strI2 = bVar.I();
                                    } else if (iL != 5) {
                                        bVar.M();
                                        bVar.N();
                                        i10 = iH2;
                                    } else {
                                        bVar.I();
                                    }
                                    fG2 = f12;
                                } else {
                                    bVar.b();
                                    while (bVar.E()) {
                                        q7.e eVarA2 = r.a(bVar, aVar);
                                        eVar2.e(eVarA2, eVarA2.d);
                                        arrayList4.add(eVarA2);
                                        iH2 = iH2;
                                    }
                                    i10 = iH2;
                                    bVar.n();
                                }
                                iH2 = i10;
                                fG2 = f12;
                            } else {
                                strI = bVar.I();
                            }
                        }
                        l.m mVar2 = mVar;
                        int i15 = iH2;
                        float f13 = fG2;
                        bVar.o();
                        if (strI2 != null) {
                            map2.put(strI, new com.oplus.anim.u(strI, iH3, iH4, strI2));
                        } else {
                            map.put(strI, arrayList4);
                        }
                        iH2 = i15;
                        map3 = map4;
                        mVar = mVar2;
                        fG2 = f13;
                    }
                    map3 = map3;
                    mVar = mVar;
                    i7 = iH2;
                    f11 = fG2;
                    bVar.n();
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
                case 8:
                    f2 = fC;
                    f10 = fG;
                    bVar.j();
                    while (bVar.E()) {
                        if (bVar.L(f9073c) != 0) {
                            bVar.M();
                            bVar.N();
                        } else {
                            bVar.b();
                            while (bVar.E()) {
                                x1.i iVar = l.f9076a;
                                bVar.j();
                                String strI3 = null;
                                String strI4 = null;
                                String strI5 = null;
                                while (bVar.E()) {
                                    int iL2 = bVar.L(l.f9076a);
                                    if (iL2 != 0) {
                                        ArrayList arrayList5 = arrayList3;
                                        if (iL2 == 1) {
                                            strI4 = bVar.I();
                                        } else if (iL2 == 2) {
                                            strI5 = bVar.I();
                                        } else if (iL2 != 3) {
                                            bVar.M();
                                            bVar.N();
                                        } else {
                                            bVar.G();
                                        }
                                        arrayList3 = arrayList5;
                                    } else {
                                        strI3 = bVar.I();
                                    }
                                }
                                bVar.o();
                                map3.put(strI4, new n7.d(strI3, strI4, strI5));
                                arrayList3 = arrayList3;
                            }
                            bVar.n();
                        }
                    }
                    arrayList = arrayList3;
                    bVar.o();
                    i7 = iH2;
                    f11 = fG2;
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
                case 9:
                    f2 = fC;
                    f10 = fG;
                    bVar.b();
                    while (bVar.E()) {
                        x1.i iVar2 = k.f9074a;
                        ArrayList arrayList6 = new ArrayList();
                        bVar.j();
                        double dG = 0.0d;
                        String strI6 = null;
                        String strI7 = null;
                        char cCharAt = 0;
                        while (bVar.E()) {
                            int iL3 = bVar.L(k.f9074a);
                            if (iL3 == 0) {
                                cCharAt = bVar.I().charAt(0);
                            } else if (iL3 == 1) {
                                bVar.G();
                            } else if (iL3 == 2) {
                                dG = bVar.G();
                            } else if (iL3 == 3) {
                                strI6 = bVar.I();
                            } else if (iL3 == 4) {
                                strI7 = bVar.I();
                            } else if (iL3 != 5) {
                                bVar.M();
                                bVar.N();
                            } else {
                                bVar.j();
                                while (bVar.E()) {
                                    if (bVar.L(k.f9075b) != 0) {
                                        bVar.M();
                                        bVar.N();
                                    } else {
                                        bVar.b();
                                        while (bVar.E()) {
                                            arrayList6.add((p7.m) g.a(bVar, aVar));
                                        }
                                        bVar.n();
                                    }
                                }
                                bVar.o();
                            }
                        }
                        bVar.o();
                        n7.e eVar3 = new n7.e(arrayList6, cCharAt, dG, strI6, strI7);
                        mVar.c(eVar3.hashCode(), eVar3);
                    }
                    bVar.n();
                    arrayList = arrayList3;
                    i7 = iH2;
                    f11 = fG2;
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
                case 10:
                    bVar.b();
                    while (bVar.E()) {
                        bVar.j();
                        String strI8 = null;
                        float fG4 = 0.0f;
                        float fG5 = 0.0f;
                        while (bVar.E()) {
                            int iL4 = bVar.L(d);
                            if (iL4 != 0) {
                                float f14 = fC;
                                if (iL4 == 1) {
                                    fG4 = (float) bVar.G();
                                } else if (iL4 != 2) {
                                    bVar.M();
                                    bVar.N();
                                } else {
                                    fG5 = (float) bVar.G();
                                }
                                fC = f14;
                            } else {
                                strI8 = bVar.I();
                            }
                        }
                        float f15 = fC;
                        bVar.o();
                        arrayList3.add(new n7.h(strI8, fG4, fG5));
                        fG = fG;
                        fC = f15;
                    }
                    f2 = fC;
                    f10 = fG;
                    bVar.n();
                    arrayList = arrayList3;
                    i7 = iH2;
                    f11 = fG2;
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
                default:
                    bVar.M();
                    bVar.N();
                    f2 = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    f10 = fG;
                    i7 = iH2;
                    f11 = fG2;
                    iH2 = i7;
                    fG = f10;
                    arrayList3 = arrayList;
                    fC = f2;
                    map3 = map3;
                    mVar = mVar;
                    fG2 = f11;
                    break;
            }
        }
        float f16 = fC;
        aVar.j = new Rect(0, 0, (int) (iH * f16), (int) (iH2 * f16));
        aVar.f5140k = fG2;
        aVar.f5141l = fG;
        aVar.f5142m = fG3;
        aVar.f5139i = arrayList2;
        aVar.f5138h = eVar;
        aVar.f5134c = map;
        aVar.d = map2;
        aVar.f5137g = mVar;
        aVar.f5135e = map3;
        aVar.f5136f = arrayList3;
        return aVar;
    }
}
