package k8;

import android.graphics.Rect;
import com.heytap.msp.okipc.Constants;
import com.oplus.anim.model.layer.Layer$LayerType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10725a = a8.d.v("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.d f10726b = a8.d.v(Constants.ID, "layers", "w", "h", "p", "u");
    public static final a8.d c = a8.d.v("list");
    public static final a8.d d = a8.d.v("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0045. Please report as an issue. */
    public static com.oplus.anim.a a(com.oplus.anim.parser.moshi.b bVar) throws IOException {
        ArrayList arrayList;
        k.k kVar;
        float f3;
        int i9;
        float f10;
        float f11;
        int i10;
        float f12;
        float fC = l8.f.c();
        k.e eVar = new k.e();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        k.k kVar2 = new k.k();
        com.oplus.anim.a aVar = new com.oplus.anim.a();
        bVar.b();
        float fH = 0.0f;
        int i11 = 0;
        int i12 = 0;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        while (bVar.f()) {
            switch (bVar.m(f10725a)) {
                case 0:
                    map3 = map3;
                    i11 = bVar.i();
                    map3 = map3;
                    break;
                case 1:
                    map3 = map3;
                    i12 = bVar.i();
                    map3 = map3;
                    break;
                case 2:
                    fH2 = (float) bVar.h();
                    fC = fC;
                    map3 = map3;
                    break;
                case 3:
                    fH = ((float) bVar.h()) - 0.01f;
                    fC = fC;
                    map3 = map3;
                    break;
                case 4:
                    fH3 = (float) bVar.h();
                    fC = fC;
                    map3 = map3;
                    break;
                case 5:
                    fC = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    kVar = kVar2;
                    f3 = fH;
                    i9 = i12;
                    f10 = fH2;
                    String[] strArrSplit = bVar.j().split("\\.");
                    int i13 = Integer.parseInt(strArrSplit[0]);
                    int i14 = Integer.parseInt(strArrSplit[1]);
                    int i15 = Integer.parseInt(strArrSplit[2]);
                    if (i13 < 4 || (i13 <= 4 && (i14 < 4 || (i14 <= 4 && i15 < 0)))) {
                        aVar.a("EffectiveAnimation only supports bodymovin >= 4.4.0");
                    }
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
                case 6:
                    fC = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    kVar = kVar2;
                    f3 = fH;
                    i9 = i12;
                    f10 = fH2;
                    bVar.a();
                    int i16 = 0;
                    while (bVar.f()) {
                        i8.g gVarA = t.a(bVar, aVar);
                        if (gVarA.f9896e == Layer$LayerType.IMAGE) {
                            i16++;
                        }
                        arrayList2.add(gVarA);
                        eVar.e(gVarA, gVarA.d);
                        if (i16 > 4) {
                            l8.c.b("You have " + i16 + " images. EffectiveAnimation should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    bVar.c();
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
                case 7:
                    arrayList = arrayList3;
                    f3 = fH;
                    int i17 = i12;
                    f10 = fH2;
                    bVar.a();
                    while (bVar.f()) {
                        ArrayList arrayList4 = new ArrayList();
                        k.e eVar2 = new k.e();
                        bVar.b();
                        HashMap map4 = map3;
                        String strJ = null;
                        String strJ2 = null;
                        int i18 = 0;
                        int i19 = 0;
                        while (bVar.f()) {
                            kVar2 = kVar2;
                            int iM = bVar.m(f10726b);
                            if (iM != 0) {
                                int i20 = i17;
                                if (iM != 1) {
                                    if (iM == 2) {
                                        i18 = bVar.i();
                                    } else if (iM == 3) {
                                        i19 = bVar.i();
                                    } else if (iM == 4) {
                                        strJ2 = bVar.j();
                                    } else if (iM != 5) {
                                        bVar.n();
                                        bVar.o();
                                        f11 = fC;
                                    } else {
                                        bVar.j();
                                    }
                                    i17 = i20;
                                } else {
                                    bVar.a();
                                    while (bVar.f()) {
                                        i8.g gVarA2 = t.a(bVar, aVar);
                                        eVar2.e(gVarA2, gVarA2.d);
                                        arrayList4.add(gVarA2);
                                        fC = fC;
                                    }
                                    f11 = fC;
                                    bVar.c();
                                }
                                fC = f11;
                                i17 = i20;
                            } else {
                                strJ = bVar.j();
                            }
                        }
                        int i21 = i17;
                        float f13 = fC;
                        k.k kVar3 = kVar2;
                        bVar.d();
                        if (strJ2 != null) {
                            map2.put(strJ, new com.oplus.anim.y(i18, strJ, i19, strJ2));
                        } else {
                            map.put(strJ, arrayList4);
                        }
                        fC = f13;
                        map3 = map4;
                        kVar2 = kVar3;
                        i17 = i21;
                    }
                    i9 = i17;
                    fC = fC;
                    map3 = map3;
                    kVar = kVar2;
                    bVar.c();
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
                case 8:
                    f3 = fH;
                    int i22 = i12;
                    f10 = fH2;
                    bVar.b();
                    while (bVar.f()) {
                        if (bVar.m(c) != 0) {
                            bVar.n();
                            bVar.o();
                        } else {
                            bVar.a();
                            while (bVar.f()) {
                                a8.d dVar = l.f10729a;
                                bVar.b();
                                String strJ3 = null;
                                String strJ4 = null;
                                String strJ5 = null;
                                while (bVar.f()) {
                                    int iM2 = bVar.m(l.f10729a);
                                    if (iM2 != 0) {
                                        ArrayList arrayList5 = arrayList3;
                                        if (iM2 == 1) {
                                            strJ4 = bVar.j();
                                        } else if (iM2 == 2) {
                                            strJ5 = bVar.j();
                                        } else if (iM2 != 3) {
                                            bVar.n();
                                            bVar.o();
                                        } else {
                                            bVar.h();
                                        }
                                        arrayList3 = arrayList5;
                                    } else {
                                        strJ3 = bVar.j();
                                    }
                                }
                                bVar.d();
                                map3.put(strJ4, new f8.d(strJ3, strJ4, strJ5));
                                arrayList3 = arrayList3;
                            }
                            bVar.c();
                        }
                    }
                    arrayList = arrayList3;
                    bVar.d();
                    i9 = i22;
                    kVar = kVar2;
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
                case 9:
                    f3 = fH;
                    i10 = i12;
                    f10 = fH2;
                    bVar.a();
                    while (bVar.f()) {
                        a8.d dVar2 = k.f10727a;
                        ArrayList arrayList6 = new ArrayList();
                        bVar.b();
                        double dH = 0.0d;
                        String strJ6 = null;
                        String strJ7 = null;
                        char cCharAt = 0;
                        while (bVar.f()) {
                            int iM3 = bVar.m(k.f10727a);
                            if (iM3 == 0) {
                                cCharAt = bVar.j().charAt(0);
                            } else if (iM3 == 1) {
                                bVar.h();
                            } else if (iM3 == 2) {
                                dH = bVar.h();
                            } else if (iM3 == 3) {
                                strJ6 = bVar.j();
                            } else if (iM3 == 4) {
                                strJ7 = bVar.j();
                            } else if (iM3 != 5) {
                                bVar.n();
                                bVar.o();
                            } else {
                                bVar.b();
                                while (bVar.f()) {
                                    if (bVar.m(k.f10728b) != 0) {
                                        bVar.n();
                                        bVar.o();
                                    } else {
                                        bVar.a();
                                        while (bVar.f()) {
                                            arrayList6.add((h8.m) g.a(bVar, aVar));
                                        }
                                        bVar.c();
                                    }
                                }
                                bVar.d();
                            }
                        }
                        bVar.d();
                        f8.e eVar3 = new f8.e(arrayList6, cCharAt, dH, strJ6, strJ7);
                        kVar2.d(eVar3.hashCode(), eVar3);
                    }
                    bVar.c();
                    i9 = i10;
                    arrayList = arrayList3;
                    kVar = kVar2;
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
                case 10:
                    bVar.a();
                    while (bVar.f()) {
                        bVar.b();
                        String strJ8 = null;
                        float fH4 = 0.0f;
                        float fH5 = 0.0f;
                        while (bVar.f()) {
                            int iM4 = bVar.m(d);
                            if (iM4 != 0) {
                                f12 = fH;
                                if (iM4 == 1) {
                                    fH2 = fH2;
                                    fH4 = (float) bVar.h();
                                } else if (iM4 != 2) {
                                    bVar.n();
                                    bVar.o();
                                } else {
                                    fH2 = fH2;
                                    fH5 = (float) bVar.h();
                                }
                                fH = f12;
                                i12 = i12;
                            } else {
                                f12 = fH;
                                strJ8 = bVar.j();
                            }
                            fH = f12;
                        }
                        bVar.d();
                        arrayList3.add(new f8.h(strJ8, fH4, fH5));
                        i12 = i12;
                        fH2 = fH2;
                        fH = fH;
                    }
                    f3 = fH;
                    i10 = i12;
                    f10 = fH2;
                    bVar.c();
                    i9 = i10;
                    arrayList = arrayList3;
                    kVar = kVar2;
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
                default:
                    bVar.n();
                    bVar.o();
                    fC = fC;
                    map3 = map3;
                    arrayList = arrayList3;
                    kVar = kVar2;
                    f3 = fH;
                    i9 = i12;
                    f10 = fH2;
                    fC = fC;
                    fH2 = f10;
                    arrayList3 = arrayList;
                    fH = f3;
                    map3 = map3;
                    kVar2 = kVar;
                    i12 = i9;
                    break;
            }
        }
        float f14 = fC;
        aVar.f7244j = new Rect(0, 0, (int) (i11 * f14), (int) (i12 * f14));
        aVar.f7245k = fH2;
        aVar.f7246l = fH;
        aVar.f7247m = fH3;
        aVar.f7243i = arrayList2;
        aVar.f7242h = eVar;
        aVar.c = map;
        aVar.d = map2;
        aVar.f7241g = kVar2;
        aVar.f7239e = map3;
        aVar.f7240f = arrayList3;
        return aVar;
    }
}
