package k8;

import android.graphics.Color;
import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10735a = a8.d.v("x", "y");

    public static int a(com.oplus.anim.parser.moshi.a aVar) {
        aVar.a();
        int iH = (int) (aVar.h() * 255.0d);
        int iH2 = (int) (aVar.h() * 255.0d);
        int iH3 = (int) (aVar.h() * 255.0d);
        while (aVar.f()) {
            aVar.o();
        }
        aVar.c();
        return Color.argb(255, iH, iH2, iH3);
    }

    public static PointF b(com.oplus.anim.parser.moshi.a aVar, float f3) {
        int i9 = o.f10734a[aVar.k().ordinal()];
        if (i9 == 1) {
            float fH = (float) aVar.h();
            float fH2 = (float) aVar.h();
            while (aVar.f()) {
                aVar.o();
            }
            return new PointF(fH * f3, fH2 * f3);
        }
        if (i9 == 2) {
            aVar.a();
            float fH3 = (float) aVar.h();
            float fH4 = (float) aVar.h();
            while (aVar.k() != JsonReader$Token.END_ARRAY) {
                aVar.o();
            }
            aVar.c();
            return new PointF(fH3 * f3, fH4 * f3);
        }
        if (i9 != 3) {
            throw new IllegalArgumentException("Unknown point starts with " + aVar.k());
        }
        aVar.b();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (aVar.f()) {
            int iM = aVar.m(f10735a);
            if (iM == 0) {
                fD = d(aVar);
            } else if (iM != 1) {
                aVar.n();
                aVar.o();
            } else {
                fD2 = d(aVar);
            }
        }
        aVar.d();
        return new PointF(fD * f3, fD2 * f3);
    }

    public static ArrayList c(com.oplus.anim.parser.moshi.a aVar, float f3) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.k() == JsonReader$Token.BEGIN_ARRAY) {
            aVar.a();
            arrayList.add(b(aVar, f3));
            aVar.c();
        }
        aVar.c();
        return arrayList;
    }

    public static float d(com.oplus.anim.parser.moshi.a aVar) {
        JsonReader$Token jsonReader$TokenK = aVar.k();
        int i9 = o.f10734a[jsonReader$TokenK.ordinal()];
        if (i9 == 1) {
            return (float) aVar.h();
        }
        if (i9 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + jsonReader$TokenK);
        }
        aVar.a();
        float fH = (float) aVar.h();
        while (aVar.f()) {
            aVar.o();
        }
        aVar.c();
        return fH;
    }
}
