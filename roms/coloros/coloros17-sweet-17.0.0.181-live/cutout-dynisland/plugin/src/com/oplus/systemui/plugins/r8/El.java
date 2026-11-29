package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class El implements InterfaceC0747zp {
    public static final El b = new El();
    public static final C0667x1 c = C0667x1.s("c", "v", "i", "o");

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0747zp
    public final Object b(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        if (aVar.G() == JsonReader$Token.b) {
            aVar.a();
        }
        aVar.b();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zC = false;
        while (aVar.B()) {
            int I = aVar.I(c);
            if (I == 0) {
                zC = aVar.C();
            } else if (I == 1) {
                arrayListC = AbstractC0539sd.c(aVar, f);
            } else if (I == 2) {
                arrayListC2 = AbstractC0539sd.c(aVar, f);
            } else if (I != 3) {
                aVar.J();
                aVar.K();
            } else {
                arrayListC3 = AbstractC0539sd.c(aVar, f);
            }
        }
        aVar.p();
        if (aVar.G() == JsonReader$Token.c) {
            aVar.m();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new Dl(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListC.get(i);
            int i2 = i - 1;
            arrayList.add(new C0256i8(Fg.a((PointF) arrayListC.get(i2), (PointF) arrayListC3.get(i2)), Fg.a(pointF2, (PointF) arrayListC2.get(i)), pointF2));
        }
        if (zC) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i3 = size - 1;
            arrayList.add(new C0256i8(Fg.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), Fg.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new Dl(pointF, zC, arrayList);
    }
}
