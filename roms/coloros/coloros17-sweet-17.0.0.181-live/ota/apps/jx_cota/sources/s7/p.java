package s7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static l.m f9084b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f9083a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x1.i f9085c = x1.i.h("t", "s", "e", "o", "i", "h", "to", "ti");
    public static final x1.i d = x1.i.h("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator interpolatorB;
        pointF.x = u7.e.b(pointF.x, -1.0f, 1.0f);
        pointF.y = u7.e.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = u7.e.b(pointF2.x, -1.0f, 1.0f);
        float fB = u7.e.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f2 = pointF.x;
        float f10 = pointF.y;
        float f11 = pointF2.x;
        na.b bVar = u7.f.f9683a;
        int i7 = f2 != 0.0f ? (int) (527 * f2) : 17;
        if (f10 != 0.0f) {
            i7 = (int) (i7 * 31 * f10);
        }
        if (f11 != 0.0f) {
            i7 = (int) (i7 * 31 * f11);
        }
        if (fB != 0.0f) {
            i7 = (int) (i7 * 31 * fB);
        }
        synchronized (p.class) {
            if (f9084b == null) {
                f9084b = new l.m();
            }
            weakReference = (WeakReference) f9084b.b(null, i7);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorB = k0.a.b(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorB = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? k0.a.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            WeakReference weakReference2 = new WeakReference(interpolatorB);
            synchronized (p.class) {
                f9084b.c(i7, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorB;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0200  */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002d. Please report as an issue. */
    public static v7.a b(t7.a aVar, com.oplus.anim.a aVar2, float f2, d0 d0Var, boolean z10, boolean z11) {
        Object obj;
        Interpolator interpolatorA;
        Object obj2;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Interpolator interpolatorA4;
        v7.a aVar3;
        x1.i iVar;
        PointF pointF;
        LinearInterpolator linearInterpolator = f9083a;
        x1.i iVar2 = f9085c;
        if (!z10 || !z11) {
            x1.i iVar3 = iVar2;
            if (!z10) {
                return new v7.a(d0Var.a(aVar, f2));
            }
            aVar.j();
            PointF pointFB = null;
            Object objA = null;
            float fG = 0.0f;
            boolean z12 = false;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            Object objA2 = null;
            while (aVar.E()) {
                x1.i iVar4 = iVar3;
                switch (aVar.L(iVar4)) {
                    case 0:
                        fG = (float) aVar.G();
                        break;
                    case 1:
                        objA2 = d0Var.a(aVar, f2);
                        break;
                    case 2:
                        objA = d0Var.a(aVar, f2);
                        break;
                    case 3:
                        pointFB3 = o.b(aVar, 1.0f);
                        break;
                    case 4:
                        pointFB = o.b(aVar, 1.0f);
                        break;
                    case 5:
                        z12 = aVar.H() == 1;
                        break;
                    case 6:
                        pointFB2 = o.b(aVar, f2);
                        break;
                    case 7:
                        pointFB4 = o.b(aVar, f2);
                        break;
                    default:
                        aVar.N();
                        break;
                }
                iVar3 = iVar4;
            }
            aVar.o();
            if (!z12) {
                if (pointFB3 == null || pointFB == null) {
                    obj = objA;
                } else {
                    Object obj3 = objA;
                    interpolatorA = a(pointFB3, pointFB);
                    obj = obj3;
                }
                v7.a aVar4 = new v7.a(aVar2, objA2, obj, interpolatorA, fG, (Float) null);
                aVar4.f9869o = pointFB2;
                aVar4.f9870p = pointFB4;
                return aVar4;
            }
            obj = objA2;
            interpolatorA = linearInterpolator;
            v7.a aVar5 = new v7.a(aVar2, objA2, obj, interpolatorA, fG, (Float) null);
            aVar5.f9869o = pointFB2;
            aVar5.f9870p = pointFB4;
            return aVar5;
        }
        aVar.j();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z13 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objA3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fG2 = 0.0f;
        Object objA4 = null;
        while (aVar.E()) {
            int iL = aVar.L(iVar2);
            x1.i iVar5 = d;
            linearInterpolator = linearInterpolator;
            switch (iL) {
                case 0:
                    fG2 = (float) aVar.G();
                    pointF4 = pointF4;
                    objA3 = objA3;
                    iVar2 = iVar2;
                    break;
                case 1:
                    iVar2 = iVar2;
                    objA3 = d0Var.a(aVar, f2);
                    iVar2 = iVar2;
                    break;
                case 2:
                    iVar2 = iVar2;
                    objA4 = d0Var.a(aVar, f2);
                    iVar2 = iVar2;
                    break;
                case 3:
                    boolean z14 = z13;
                    PointF pointF6 = pointF4;
                    if (aVar.J() == 3) {
                        aVar.j();
                        float fG3 = 0.0f;
                        float fG4 = 0.0f;
                        float fG5 = 0.0f;
                        float fG6 = 0.0f;
                        while (aVar.E()) {
                            int iL2 = aVar.L(iVar5);
                            if (iL2 != 0) {
                                if (iL2 != 1) {
                                    aVar.N();
                                } else if (aVar.J() == 7) {
                                    fG6 = (float) aVar.G();
                                    fG4 = fG6;
                                } else {
                                    aVar.b();
                                    fG4 = (float) aVar.G();
                                    fG6 = aVar.J() == 7 ? (float) aVar.G() : fG4;
                                    aVar.n();
                                }
                            } else if (aVar.J() == 7) {
                                fG5 = (float) aVar.G();
                                fG3 = fG5;
                            } else {
                                aVar.b();
                                fG3 = (float) aVar.G();
                                fG5 = aVar.J() == 7 ? (float) aVar.G() : fG3;
                                aVar.n();
                            }
                        }
                        PointF pointF7 = new PointF(fG3, fG4);
                        pointF4 = new PointF(fG5, fG6);
                        aVar.o();
                        pointF3 = pointF7;
                    } else {
                        pointFB7 = o.b(aVar, f2);
                        pointF4 = pointF6;
                    }
                    z13 = z14;
                    objA3 = objA3;
                    iVar2 = iVar2;
                    break;
                case 4:
                    boolean z15 = z13;
                    if (aVar.J() == 3) {
                        aVar.j();
                        float fG7 = 0.0f;
                        float fG8 = 0.0f;
                        float fG9 = 0.0f;
                        float fG10 = 0.0f;
                        while (aVar.E()) {
                            Object obj4 = objA3;
                            int iL3 = aVar.L(iVar5);
                            if (iL3 != 0) {
                                iVar = iVar2;
                                if (iL3 != 1) {
                                    aVar.N();
                                } else if (aVar.J() == 7) {
                                    fG10 = (float) aVar.G();
                                    pointF4 = pointF4;
                                    fG8 = fG10;
                                } else {
                                    pointF = pointF4;
                                    aVar.b();
                                    fG8 = (float) aVar.G();
                                    fG10 = aVar.J() == 7 ? (float) aVar.G() : fG8;
                                    aVar.n();
                                    pointF4 = pointF;
                                }
                            } else {
                                iVar = iVar2;
                                pointF = pointF4;
                                if (aVar.J() == 7) {
                                    fG9 = (float) aVar.G();
                                    pointF4 = pointF;
                                    fG7 = fG9;
                                } else {
                                    aVar.b();
                                    fG7 = (float) aVar.G();
                                    fG9 = aVar.J() == 7 ? (float) aVar.G() : fG7;
                                    aVar.n();
                                    pointF4 = pointF;
                                }
                            }
                            objA3 = obj4;
                            iVar2 = iVar;
                        }
                        iVar2 = iVar2;
                        PointF pointF8 = new PointF(fG7, fG8);
                        pointF2 = new PointF(fG9, fG10);
                        aVar.o();
                        pointF5 = pointF8;
                    } else {
                        iVar2 = iVar2;
                        pointFB8 = o.b(aVar, f2);
                    }
                    z13 = z15;
                    iVar2 = iVar2;
                    break;
                case 5:
                    z13 = aVar.H() == 1;
                    linearInterpolator = linearInterpolator;
                    break;
                case 6:
                    pointFB5 = o.b(aVar, f2);
                    linearInterpolator = linearInterpolator;
                    break;
                case 7:
                    pointFB6 = o.b(aVar, f2);
                    linearInterpolator = linearInterpolator;
                    break;
                default:
                    aVar.N();
                    linearInterpolator = linearInterpolator;
                    break;
            }
        }
        LinearInterpolator linearInterpolator2 = linearInterpolator;
        boolean z16 = z13;
        Object obj5 = objA3;
        PointF pointF9 = pointF4;
        aVar.o();
        if (z16) {
            interpolatorA2 = linearInterpolator2;
            obj2 = obj5;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 == null || pointF9 == null || pointF5 == null || pointF2 == null) {
                    obj2 = objA4;
                    interpolatorA2 = linearInterpolator2;
                } else {
                    interpolatorA3 = a(pointF3, pointF5);
                    interpolatorA4 = a(pointF9, pointF2);
                    obj2 = objA4;
                    interpolatorA2 = null;
                }
                if (interpolatorA3 != null || interpolatorA4 == null) {
                    aVar3 = new v7.a(aVar2, obj5, obj2, interpolatorA2, fG2, (Float) null);
                } else {
                    aVar3 = new v7.a(aVar2, obj5, obj2, interpolatorA3, interpolatorA4, fG2);
                }
                aVar3.f9869o = pointFB5;
                aVar3.f9870p = pointFB6;
                return aVar3;
            }
            interpolatorA2 = a(pointFB7, pointFB8);
            obj2 = objA4;
        }
        interpolatorA4 = null;
        interpolatorA3 = null;
        if (interpolatorA3 != null) {
            aVar3 = new v7.a(aVar2, obj5, obj2, interpolatorA2, fG2, (Float) null);
        } else {
            aVar3 = new v7.a(aVar2, obj5, obj2, interpolatorA2, fG2, (Float) null);
        }
        aVar3.f9869o = pointFB5;
        aVar3.f9870p = pointFB6;
        return aVar3;
    }
}
