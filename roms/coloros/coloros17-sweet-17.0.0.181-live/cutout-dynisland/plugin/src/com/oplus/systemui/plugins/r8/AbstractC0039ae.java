package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0039ae {
    public static final C0667x1 a = C0667x1.s("k");

    public static ArrayList a(com.airbnb.lottie.parser.moshi.a aVar, C0346lf c0346lf, float f, InterfaceC0747zp interfaceC0747zp, boolean z) {
        com.airbnb.lottie.parser.moshi.a aVar2;
        C0346lf c0346lf2;
        float f2;
        InterfaceC0747zp interfaceC0747zp2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (aVar.G() == JsonReader$Token.g) {
            c0346lf.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        aVar.b();
        while (aVar.B()) {
            if (aVar.I(a) != 0) {
                aVar.K();
            } else if (aVar.G() == JsonReader$Token.b) {
                aVar.a();
                if (aVar.G() == JsonReader$Token.h) {
                    com.airbnb.lottie.parser.moshi.a aVar3 = aVar;
                    C0346lf c0346lf3 = c0346lf;
                    float f3 = f;
                    InterfaceC0747zp interfaceC0747zp3 = interfaceC0747zp;
                    boolean z3 = z;
                    Xd xdB = Zd.b(aVar3, c0346lf3, f3, interfaceC0747zp3, false, z3);
                    aVar2 = aVar3;
                    c0346lf2 = c0346lf3;
                    f2 = f3;
                    interfaceC0747zp2 = interfaceC0747zp3;
                    z2 = z3;
                    arrayList.add(xdB);
                } else {
                    aVar2 = aVar;
                    c0346lf2 = c0346lf;
                    f2 = f;
                    interfaceC0747zp2 = interfaceC0747zp;
                    z2 = z;
                    while (aVar2.B()) {
                        arrayList.add(Zd.b(aVar2, c0346lf2, f2, interfaceC0747zp2, true, z2));
                    }
                }
                aVar2.m();
                aVar = aVar2;
                c0346lf = c0346lf2;
                f = f2;
                interfaceC0747zp = interfaceC0747zp2;
                z = z2;
            } else {
                com.airbnb.lottie.parser.moshi.a aVar4 = aVar;
                arrayList.add(Zd.b(aVar4, c0346lf, f, interfaceC0747zp, false, z));
                aVar = aVar4;
            }
        }
        aVar.p();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            Xd xd = (Xd) arrayList.get(i2);
            i2++;
            Xd xd2 = (Xd) arrayList.get(i2);
            xd.h = Float.valueOf(xd2.g);
            if (xd.c == null && (obj = xd2.b) != null) {
                xd.c = obj;
                if (xd instanceof C0154ei) {
                    ((C0154ei) xd).d();
                }
            }
        }
        Xd xd3 = (Xd) arrayList.get(i);
        if ((xd3.b == null || xd3.c == null) && arrayList.size() > 1) {
            arrayList.remove(xd3);
        }
    }
}
