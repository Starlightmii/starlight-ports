package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class Zd {
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final C0667x1 b = C0667x1.s("t", "s", "e", "o", "i", "h", "to", "ti");
    public static final C0667x1 c = C0667x1.s("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        pointF.x = Fg.b(pointF.x, -1.0f, 1.0f);
        pointF.y = Fg.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = Fg.b(pointF2.x, -1.0f, 1.0f);
        float fB = Fg.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        com.heytap.log.core.a aVar = AbstractC0579tp.a;
        try {
            return AbstractC0127di.b(pointF.x, pointF.y, pointF2.x, fB);
        } catch (IllegalArgumentException e) {
            return "The Path cannot loop back on itself.".equals(e.getMessage()) ? AbstractC0127di.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020a  */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0033. Please report as an issue. */
    public static Xd b(com.airbnb.lottie.parser.moshi.a aVar, C0346lf c0346lf, float f, InterfaceC0747zp interfaceC0747zp, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Object obj2;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Interpolator interpolatorA4;
        Xd xd;
        PointF pointF;
        PointF pointF2;
        C0667x1 c0667x1;
        PointF pointF3;
        PointF pointF4;
        LinearInterpolator linearInterpolator = a;
        C0667x1 c0667x2 = b;
        if (!z || !z2) {
            C0667x1 c0667x3 = c0667x2;
            if (!z) {
                return new Xd(interfaceC0747zp.b(aVar, f));
            }
            aVar.b();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            boolean z3 = false;
            PointF pointFB4 = null;
            Object objB = null;
            float fD = 0.0f;
            Object objB2 = null;
            while (aVar.B()) {
                c0667x3 = c0667x3;
                switch (aVar.I(c0667x3)) {
                    case 0:
                        fD = (float) aVar.D();
                        continue;
                    case 1:
                        objB = interfaceC0747zp.b(aVar, f);
                        break;
                    case 2:
                        objB2 = interfaceC0747zp.b(aVar, f);
                        break;
                    case 3:
                        pointFB4 = AbstractC0539sd.b(aVar, 1.0f);
                        break;
                    case 4:
                        pointFB = AbstractC0539sd.b(aVar, 1.0f);
                        break;
                    case 5:
                        z3 = aVar.E() == 1;
                        break;
                    case 6:
                        pointFB2 = AbstractC0539sd.b(aVar, f);
                        break;
                    case 7:
                        pointFB3 = AbstractC0539sd.b(aVar, f);
                        break;
                    default:
                        aVar.K();
                        break;
                }
            }
            aVar.p();
            if (!z3) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objB2;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objB2;
                }
                Xd xd2 = new Xd(c0346lf, objB, obj, interpolatorA, fD, (Float) null);
                xd2.o = pointFB2;
                xd2.p = pointFB3;
                return xd2;
            }
            obj = objB;
            interpolatorA = linearInterpolator;
            Xd xd3 = new Xd(c0346lf, objB, obj, interpolatorA, fD, (Float) null);
            xd3.o = pointFB2;
            xd3.p = pointFB3;
            return xd3;
        }
        aVar.b();
        PointF pointF5 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF6 = null;
        Object objB3 = null;
        PointF pointF7 = null;
        PointF pointF8 = null;
        float fD2 = 0.0f;
        Object objB4 = null;
        while (aVar.B()) {
            int I = aVar.I(c0667x2);
            JsonReader$Token jsonReader$Token = JsonReader$Token.d;
            linearInterpolator = linearInterpolator;
            JsonReader$Token jsonReader$Token2 = JsonReader$Token.h;
            z4 = z4;
            C0667x1 c0667x4 = c;
            switch (I) {
                case 0:
                    c0667x1 = c0667x2;
                    pointF3 = pointFB5;
                    pointF4 = pointFB6;
                    fD2 = (float) aVar.D();
                    pointFB5 = pointF3;
                    c0667x2 = c0667x1;
                    pointFB6 = pointF4;
                    break;
                case 1:
                    objB3 = interfaceC0747zp.b(aVar, f);
                    c0667x2 = c0667x2;
                    break;
                case 2:
                    objB4 = interfaceC0747zp.b(aVar, f);
                    c0667x2 = c0667x2;
                    break;
                case 3:
                    c0667x1 = c0667x2;
                    pointF3 = pointFB5;
                    pointF4 = pointFB6;
                    Object obj3 = objB3;
                    if (aVar.G() == jsonReader$Token) {
                        aVar.b();
                        float fD3 = 0.0f;
                        float fD4 = 0.0f;
                        float fD5 = 0.0f;
                        float fD6 = 0.0f;
                        while (aVar.B()) {
                            int I2 = aVar.I(c0667x4);
                            if (I2 != 0) {
                                if (I2 != 1) {
                                    aVar.K();
                                } else if (aVar.G() == jsonReader$Token2) {
                                    fD6 = (float) aVar.D();
                                    fD4 = fD6;
                                } else {
                                    aVar.a();
                                    fD4 = (float) aVar.D();
                                    fD6 = aVar.G() == jsonReader$Token2 ? (float) aVar.D() : fD4;
                                    aVar.m();
                                }
                            } else if (aVar.G() == jsonReader$Token2) {
                                fD5 = (float) aVar.D();
                                fD3 = fD5;
                            } else {
                                aVar.a();
                                fD3 = (float) aVar.D();
                                fD5 = aVar.G() == jsonReader$Token2 ? (float) aVar.D() : fD3;
                                aVar.m();
                            }
                        }
                        PointF pointF9 = new PointF(fD3, fD4);
                        pointF7 = new PointF(fD5, fD6);
                        aVar.p();
                        objB3 = obj3;
                        pointF6 = pointF9;
                    } else {
                        pointFB7 = AbstractC0539sd.b(aVar, f);
                        objB3 = obj3;
                    }
                    pointFB5 = pointF3;
                    c0667x2 = c0667x1;
                    pointFB6 = pointF4;
                    break;
                case 4:
                    Object obj4 = objB3;
                    if (aVar.G() == jsonReader$Token) {
                        aVar.b();
                        float fD7 = 0.0f;
                        float fD8 = 0.0f;
                        float fD9 = 0.0f;
                        float fD10 = 0.0f;
                        while (aVar.B()) {
                            C0667x1 c0667x5 = c0667x2;
                            int I3 = aVar.I(c0667x4);
                            if (I3 != 0) {
                                pointF2 = pointFB6;
                                if (I3 != 1) {
                                    aVar.K();
                                } else if (aVar.G() == jsonReader$Token2) {
                                    fD10 = (float) aVar.D();
                                    pointFB5 = pointFB5;
                                    fD8 = fD10;
                                } else {
                                    pointF = pointFB5;
                                    aVar.a();
                                    fD8 = (float) aVar.D();
                                    fD10 = aVar.G() == jsonReader$Token2 ? (float) aVar.D() : fD8;
                                    aVar.m();
                                    pointFB5 = pointF;
                                }
                            } else {
                                pointF = pointFB5;
                                pointF2 = pointFB6;
                                if (aVar.G() == jsonReader$Token2) {
                                    fD9 = (float) aVar.D();
                                    pointFB5 = pointF;
                                    fD7 = fD9;
                                } else {
                                    aVar.a();
                                    fD7 = (float) aVar.D();
                                    fD9 = aVar.G() == jsonReader$Token2 ? (float) aVar.D() : fD7;
                                    aVar.m();
                                    pointFB5 = pointF;
                                }
                            }
                            c0667x2 = c0667x5;
                            pointFB6 = pointF2;
                        }
                        c0667x2 = c0667x2;
                        PointF pointF10 = new PointF(fD7, fD8);
                        pointF5 = new PointF(fD9, fD10);
                        aVar.p();
                        objB3 = obj4;
                        pointF8 = pointF10;
                    } else {
                        c0667x2 = c0667x2;
                        pointFB8 = AbstractC0539sd.b(aVar, f);
                        objB3 = obj4;
                    }
                    c0667x2 = c0667x2;
                    break;
                case 5:
                    z4 = aVar.E() == 1;
                    break;
                case 6:
                    pointFB5 = AbstractC0539sd.b(aVar, f);
                    z4 = z4;
                    break;
                case 7:
                    pointFB6 = AbstractC0539sd.b(aVar, f);
                    z4 = z4;
                    break;
                default:
                    aVar.K();
                    z4 = z4;
                    break;
            }
        }
        LinearInterpolator linearInterpolator2 = linearInterpolator;
        PointF pointF11 = pointFB5;
        PointF pointF12 = pointFB6;
        boolean z5 = z4;
        Object obj5 = objB3;
        aVar.p();
        if (!z5) {
            if (pointFB7 != null && pointFB8 != null) {
                interpolatorA4 = a(pointFB7, pointFB8);
                obj2 = objB4;
                interpolatorA2 = null;
                interpolatorA3 = null;
            } else if (pointF6 == null || pointF7 == null || pointF8 == null || pointF5 == null) {
                obj2 = objB4;
            } else {
                interpolatorA2 = a(pointF6, pointF8);
                interpolatorA3 = a(pointF7, pointF5);
                obj2 = objB4;
                interpolatorA4 = null;
            }
            if (interpolatorA2 != null || interpolatorA3 == null) {
                xd = new Xd(c0346lf, obj5, obj2, interpolatorA4, fD2, (Float) null);
            } else {
                xd = new Xd(c0346lf, obj5, obj2, interpolatorA2, interpolatorA3, fD2);
            }
            xd.o = pointF11;
            xd.p = pointF12;
            return xd;
        }
        obj2 = obj5;
        interpolatorA4 = linearInterpolator2;
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            xd = new Xd(c0346lf, obj5, obj2, interpolatorA4, fD2, (Float) null);
        } else {
            xd = new Xd(c0346lf, obj5, obj2, interpolatorA4, fD2, (Float) null);
        }
        xd.o = pointF11;
        xd.p = pointF12;
        return xd;
    }
}
