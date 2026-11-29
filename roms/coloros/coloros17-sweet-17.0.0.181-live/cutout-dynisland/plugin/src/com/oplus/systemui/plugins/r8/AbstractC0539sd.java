package com.oplus.systemui.plugins.r8;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0539sd {
    public static final C0667x1 a = C0667x1.s("x", "y");

    public static int a(com.airbnb.lottie.parser.moshi.a aVar) {
        aVar.a();
        int iD = (int) (aVar.D() * 255.0d);
        int iD2 = (int) (aVar.D() * 255.0d);
        int iD3 = (int) (aVar.D() * 255.0d);
        while (aVar.B()) {
            aVar.K();
        }
        aVar.m();
        return Color.argb(255, iD, iD2, iD3);
    }

    public static PointF b(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        int iOrdinal = aVar.G().ordinal();
        if (iOrdinal == 0) {
            aVar.a();
            float fD = (float) aVar.D();
            float fD2 = (float) aVar.D();
            while (aVar.G() != JsonReader$Token.c) {
                aVar.K();
            }
            aVar.m();
            return new PointF(fD * f, fD2 * f);
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 6) {
                throw new IllegalArgumentException("Unknown point starts with " + aVar.G());
            }
            float fD3 = (float) aVar.D();
            float fD4 = (float) aVar.D();
            while (aVar.B()) {
                aVar.K();
            }
            return new PointF(fD3 * f, fD4 * f);
        }
        aVar.b();
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        while (aVar.B()) {
            int I = aVar.I(a);
            if (I == 0) {
                fD5 = d(aVar);
            } else if (I != 1) {
                aVar.J();
                aVar.K();
            } else {
                fD6 = d(aVar);
            }
        }
        aVar.p();
        return new PointF(fD5 * f, fD6 * f);
    }

    public static ArrayList c(com.airbnb.lottie.parser.moshi.a aVar, float f) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.G() == JsonReader$Token.b) {
            aVar.a();
            arrayList.add(b(aVar, f));
            aVar.m();
        }
        aVar.m();
        return arrayList;
    }

    public static float d(com.airbnb.lottie.parser.moshi.a aVar) {
        JsonReader$Token jsonReader$TokenG = aVar.G();
        int iOrdinal = jsonReader$TokenG.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 6) {
                return (float) aVar.D();
            }
            throw new IllegalArgumentException("Unknown value for token of type " + jsonReader$TokenG);
        }
        aVar.a();
        float fD = (float) aVar.D();
        while (aVar.B()) {
            aVar.K();
        }
        aVar.m();
        return fD;
    }
}
