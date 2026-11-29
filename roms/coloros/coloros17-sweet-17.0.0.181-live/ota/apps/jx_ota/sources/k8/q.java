package k8;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static k.k f10737b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f10736a = new LinearInterpolator();
    public static final a8.d c = a8.d.v("t", "s", "e", "o", "i", "h", "to", "ti");
    public static final a8.d d = a8.d.v("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator interpolatorB;
        pointF.x = l8.e.b(pointF.x, -1.0f, 1.0f);
        pointF.y = l8.e.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = l8.e.b(pointF2.x, -1.0f, 1.0f);
        float fB = l8.e.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f3 = pointF.x;
        float f10 = pointF.y;
        float f11 = pointF2.x;
        a8.b bVar = l8.f.f11410a;
        int i9 = f3 != 0.0f ? (int) (527 * f3) : 17;
        if (f10 != 0.0f) {
            i9 = (int) (i9 * 31 * f10);
        }
        if (f11 != 0.0f) {
            i9 = (int) (i9 * 31 * f11);
        }
        if (fB != 0.0f) {
            i9 = (int) (i9 * 31 * fB);
        }
        synchronized (q.class) {
            if (f10737b == null) {
                f10737b = new k.k();
            }
            weakReference = (WeakReference) f10737b.c(i9, null);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference == null || interpolator == null) {
            try {
                interpolatorB = b0.a.b(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e3) {
                interpolatorB = "The Path cannot loop back on itself.".equals(e3.getMessage()) ? b0.a.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorB;
            try {
                WeakReference weakReference2 = new WeakReference(interpolator);
                synchronized (q.class) {
                    f10737b.d(i9, weakReference2);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x021b  */
    public static m8.b b(com.oplus.anim.parser.moshi.a aVar, com.oplus.anim.a aVar2, float f3, f0 f0Var, boolean z10, boolean z11) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        m8.b bVar;
        LinearInterpolator linearInterpolator;
        a8.d dVar;
        PointF pointF;
        PointF pointF2;
        Object obj3;
        PointF pointF3;
        LinearInterpolator linearInterpolator2 = f10736a;
        a8.d dVar2 = c;
        if (!z10 || !z11) {
            a8.d dVar3 = dVar2;
            if (!z10) {
                return new m8.b(f0Var.a(aVar, f3));
            }
            aVar.b();
            Object objA = null;
            PointF pointFB = null;
            boolean z12 = false;
            float fH = 0.0f;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            Object objA2 = null;
            while (aVar.f()) {
                a8.d dVar4 = dVar3;
                switch (aVar.m(dVar4)) {
                    case 0:
                        fH = (float) aVar.h();
                        break;
                    case 1:
                        objA = f0Var.a(aVar, f3);
                        break;
                    case 2:
                        objA2 = f0Var.a(aVar, f3);
                        break;
                    case 3:
                        pointFB2 = p.b(aVar, 1.0f);
                        break;
                    case 4:
                        pointFB = p.b(aVar, 1.0f);
                        break;
                    case 5:
                        z12 = aVar.i() == 1;
                        break;
                    case 6:
                        pointFB3 = p.b(aVar, f3);
                        break;
                    case 7:
                        pointFB4 = p.b(aVar, f3);
                        break;
                    default:
                        aVar.o();
                        break;
                }
                dVar3 = dVar4;
            }
            aVar.d();
            if (!z12) {
                if (pointFB2 == null || pointFB == null) {
                    obj = objA2;
                } else {
                    interpolatorA = a(pointFB2, pointFB);
                    obj = objA2;
                }
                m8.b bVar2 = new m8.b(aVar2, objA, obj, interpolatorA, fH, (Float) null);
                bVar2.f11556o = pointFB3;
                bVar2.f11557p = pointFB4;
                return bVar2;
            }
            obj = objA;
            interpolatorA = linearInterpolator2;
            m8.b bVar3 = new m8.b(aVar2, objA, obj, interpolatorA, fH, (Float) null);
            bVar3.f11556o = pointFB3;
            bVar3.f11557p = pointFB4;
            return bVar3;
        }
        aVar.b();
        PointF pointF4 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z13 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF5 = null;
        Object objA3 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        float fH2 = 0.0f;
        Object objA4 = null;
        while (aVar.f()) {
            int iM = aVar.m(dVar2);
            a8.d dVar5 = d;
            switch (iM) {
                case 0:
                    linearInterpolator = linearInterpolator2;
                    dVar = dVar2;
                    pointF = pointFB6;
                    fH2 = (float) aVar.h();
                    linearInterpolator2 = linearInterpolator;
                    dVar2 = dVar;
                    pointFB6 = pointF;
                    break;
                case 1:
                    pointF = pointFB6;
                    objA3 = f0Var.a(aVar, f3);
                    pointFB6 = pointF;
                    break;
                case 2:
                    pointF = pointFB6;
                    objA4 = f0Var.a(aVar, f3);
                    pointFB6 = pointF;
                    break;
                case 3:
                    linearInterpolator = linearInterpolator2;
                    dVar = dVar2;
                    PointF pointF8 = pointFB5;
                    pointF = pointFB6;
                    Object obj4 = objA3;
                    PointF pointF9 = pointF6;
                    if (aVar.k() == JsonReader$Token.BEGIN_OBJECT) {
                        aVar.b();
                        float fH3 = 0.0f;
                        float fH4 = 0.0f;
                        float fH5 = 0.0f;
                        float fH6 = 0.0f;
                        while (aVar.f()) {
                            int iM2 = aVar.m(dVar5);
                            if (iM2 == 0) {
                                JsonReader$Token jsonReader$TokenK = aVar.k();
                                JsonReader$Token jsonReader$Token = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenK == jsonReader$Token) {
                                    fH5 = (float) aVar.h();
                                    fH3 = fH5;
                                } else {
                                    aVar.a();
                                    fH3 = (float) aVar.h();
                                    fH5 = aVar.k() == jsonReader$Token ? (float) aVar.h() : fH3;
                                    aVar.c();
                                }
                            } else if (iM2 != 1) {
                                aVar.o();
                            } else {
                                JsonReader$Token jsonReader$TokenK2 = aVar.k();
                                JsonReader$Token jsonReader$Token2 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenK2 == jsonReader$Token2) {
                                    fH6 = (float) aVar.h();
                                    fH4 = fH6;
                                } else {
                                    aVar.a();
                                    fH4 = (float) aVar.h();
                                    fH6 = aVar.k() == jsonReader$Token2 ? (float) aVar.h() : fH4;
                                    aVar.c();
                                }
                            }
                        }
                        pointF5 = new PointF(fH3, fH4);
                        pointF6 = new PointF(fH5, fH6);
                        aVar.d();
                        pointFB5 = pointF8;
                        objA3 = obj4;
                    } else {
                        pointFB7 = p.b(aVar, f3);
                        pointFB5 = pointF8;
                        objA3 = obj4;
                        pointF6 = pointF9;
                    }
                    linearInterpolator2 = linearInterpolator;
                    dVar2 = dVar;
                    pointFB6 = pointF;
                    break;
                case 4:
                    linearInterpolator = linearInterpolator2;
                    dVar = dVar2;
                    if (aVar.k() == JsonReader$Token.BEGIN_OBJECT) {
                        aVar.b();
                        float fH7 = 0.0f;
                        float fH8 = 0.0f;
                        float fH9 = 0.0f;
                        float fH10 = 0.0f;
                        while (aVar.f()) {
                            PointF pointF10 = pointFB6;
                            int iM3 = aVar.m(dVar5);
                            if (iM3 != 0) {
                                pointF2 = pointFB5;
                                if (iM3 != 1) {
                                    aVar.o();
                                    pointFB5 = pointF2;
                                } else {
                                    JsonReader$Token jsonReader$TokenK3 = aVar.k();
                                    JsonReader$Token jsonReader$Token3 = JsonReader$Token.NUMBER;
                                    if (jsonReader$TokenK3 == jsonReader$Token3) {
                                        fH10 = (float) aVar.h();
                                        pointFB5 = pointF2;
                                        fH8 = fH10;
                                    } else {
                                        aVar.a();
                                        obj3 = objA3;
                                        pointF3 = pointF6;
                                        fH8 = (float) aVar.h();
                                        fH10 = aVar.k() == jsonReader$Token3 ? (float) aVar.h() : fH8;
                                        aVar.c();
                                    }
                                }
                                pointFB6 = pointF10;
                            } else {
                                pointF2 = pointFB5;
                                obj3 = objA3;
                                pointF3 = pointF6;
                                JsonReader$Token jsonReader$TokenK4 = aVar.k();
                                JsonReader$Token jsonReader$Token4 = JsonReader$Token.NUMBER;
                                if (jsonReader$TokenK4 == jsonReader$Token4) {
                                    fH9 = (float) aVar.h();
                                    pointFB5 = pointF2;
                                    objA3 = obj3;
                                    fH7 = fH9;
                                } else {
                                    aVar.a();
                                    fH7 = (float) aVar.h();
                                    fH9 = aVar.k() == jsonReader$Token4 ? (float) aVar.h() : fH7;
                                    aVar.c();
                                }
                                pointF6 = pointF3;
                                pointFB6 = pointF10;
                            }
                            pointFB5 = pointF2;
                            objA3 = obj3;
                            pointF6 = pointF3;
                            pointFB6 = pointF10;
                        }
                        pointF = pointFB6;
                        PointF pointF11 = new PointF(fH7, fH8);
                        PointF pointF12 = new PointF(fH9, fH10);
                        aVar.d();
                        pointF4 = pointF12;
                        pointF7 = pointF11;
                    } else {
                        pointF = pointFB6;
                        pointFB8 = p.b(aVar, f3);
                    }
                    linearInterpolator2 = linearInterpolator;
                    dVar2 = dVar;
                    pointFB6 = pointF;
                    break;
                case 5:
                    z13 = aVar.i() == 1;
                    break;
                case 6:
                    pointFB5 = p.b(aVar, f3);
                    break;
                case 7:
                    pointFB6 = p.b(aVar, f3);
                    break;
                default:
                    aVar.o();
                    break;
            }
        }
        Interpolator interpolatorA4 = linearInterpolator2;
        PointF pointF13 = pointFB5;
        PointF pointF14 = pointFB6;
        Object obj5 = objA3;
        PointF pointF15 = pointF6;
        aVar.d();
        if (z13) {
            obj2 = obj5;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF5 != null && pointF15 != null && pointF7 != null && pointF4 != null) {
                    interpolatorA2 = a(pointF5, pointF7);
                    interpolatorA3 = a(pointF15, pointF4);
                    obj2 = objA4;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    bVar = new m8.b(aVar2, obj5, obj2, interpolatorA4, fH2, (Float) null);
                } else {
                    bVar = new m8.b(aVar2, obj5, obj2, interpolatorA2, interpolatorA3, fH2);
                }
                bVar.f11556o = pointF13;
                bVar.f11557p = pointF14;
                return bVar;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objA4;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            bVar = new m8.b(aVar2, obj5, obj2, interpolatorA4, fH2, (Float) null);
        } else {
            bVar = new m8.b(aVar2, obj5, obj2, interpolatorA4, fH2, (Float) null);
        }
        bVar.f11556o = pointF13;
        bVar.f11557p = pointF14;
        return bVar;
    }
}
