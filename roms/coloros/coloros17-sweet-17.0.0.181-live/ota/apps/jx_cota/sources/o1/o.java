package o1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f7510a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q8.b f7511b = q8.b.n("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q8.b f7512c = q8.b.n("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        pointF.x = q1.f.b(pointF.x, -1.0f, 1.0f);
        pointF.y = q1.f.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = q1.f.b(pointF2.x, -1.0f, 1.0f);
        float fB = q1.f.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        na.b bVar = q1.g.f8410a;
        try {
            return k0.a.b(pointF.x, pointF.y, pointF2.x, fB);
        } catch (IllegalArgumentException e10) {
            return "The Path cannot loop back on itself.".equals(e10.getMessage()) ? k0.a.b(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0200  */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002d. Please report as an issue. */
    public static r1.a b(p1.b bVar, com.airbnb.lottie.j jVar, float f2, d0 d0Var, boolean z10, boolean z11) {
        Object obj;
        Interpolator interpolatorA;
        Object obj2;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Interpolator interpolatorA4;
        r1.a aVar;
        q8.b bVar2;
        PointF pointF;
        LinearInterpolator linearInterpolator = f7510a;
        q8.b bVar3 = f7511b;
        if (!z10 || !z11) {
            q8.b bVar4 = bVar3;
            if (!z10) {
                return new r1.a(d0Var.b(bVar, f2));
            }
            bVar.j();
            PointF pointFB = null;
            Object objB = null;
            float fG = 0.0f;
            boolean z12 = false;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            Object objB2 = null;
            while (bVar.E()) {
                q8.b bVar5 = bVar4;
                switch (bVar.L(bVar5)) {
                    case 0:
                        fG = (float) bVar.G();
                        break;
                    case 1:
                        objB2 = d0Var.b(bVar, f2);
                        break;
                    case 2:
                        objB = d0Var.b(bVar, f2);
                        break;
                    case 3:
                        pointFB3 = n.b(bVar, 1.0f);
                        break;
                    case 4:
                        pointFB = n.b(bVar, 1.0f);
                        break;
                    case 5:
                        z12 = bVar.H() == 1;
                        break;
                    case 6:
                        pointFB2 = n.b(bVar, f2);
                        break;
                    case 7:
                        pointFB4 = n.b(bVar, f2);
                        break;
                    default:
                        bVar.N();
                        break;
                }
                bVar4 = bVar5;
            }
            bVar.o();
            if (!z12) {
                if (pointFB3 == null || pointFB == null) {
                    obj = objB;
                } else {
                    Object obj3 = objB;
                    interpolatorA = a(pointFB3, pointFB);
                    obj = obj3;
                }
                r1.a aVar2 = new r1.a(jVar, objB2, obj, interpolatorA, fG, (Float) null);
                aVar2.f8489o = pointFB2;
                aVar2.f8490p = pointFB4;
                return aVar2;
            }
            obj = objB2;
            interpolatorA = linearInterpolator;
            r1.a aVar3 = new r1.a(jVar, objB2, obj, interpolatorA, fG, (Float) null);
            aVar3.f8489o = pointFB2;
            aVar3.f8490p = pointFB4;
            return aVar3;
        }
        bVar.j();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z13 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objB3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fG2 = 0.0f;
        Object objB4 = null;
        while (bVar.E()) {
            int iL = bVar.L(bVar3);
            q8.b bVar6 = f7512c;
            linearInterpolator = linearInterpolator;
            switch (iL) {
                case 0:
                    fG2 = (float) bVar.G();
                    pointF4 = pointF4;
                    objB3 = objB3;
                    bVar3 = bVar3;
                    break;
                case 1:
                    bVar3 = bVar3;
                    objB3 = d0Var.b(bVar, f2);
                    bVar3 = bVar3;
                    break;
                case 2:
                    bVar3 = bVar3;
                    objB4 = d0Var.b(bVar, f2);
                    bVar3 = bVar3;
                    break;
                case 3:
                    boolean z14 = z13;
                    PointF pointF6 = pointF4;
                    if (bVar.J() == 3) {
                        bVar.j();
                        float fG3 = 0.0f;
                        float fG4 = 0.0f;
                        float fG5 = 0.0f;
                        float fG6 = 0.0f;
                        while (bVar.E()) {
                            int iL2 = bVar.L(bVar6);
                            if (iL2 != 0) {
                                if (iL2 != 1) {
                                    bVar.N();
                                } else if (bVar.J() == 7) {
                                    fG6 = (float) bVar.G();
                                    fG4 = fG6;
                                } else {
                                    bVar.b();
                                    fG4 = (float) bVar.G();
                                    fG6 = bVar.J() == 7 ? (float) bVar.G() : fG4;
                                    bVar.n();
                                }
                            } else if (bVar.J() == 7) {
                                fG5 = (float) bVar.G();
                                fG3 = fG5;
                            } else {
                                bVar.b();
                                fG3 = (float) bVar.G();
                                fG5 = bVar.J() == 7 ? (float) bVar.G() : fG3;
                                bVar.n();
                            }
                        }
                        PointF pointF7 = new PointF(fG3, fG4);
                        pointF4 = new PointF(fG5, fG6);
                        bVar.o();
                        pointF3 = pointF7;
                    } else {
                        pointFB7 = n.b(bVar, f2);
                        pointF4 = pointF6;
                    }
                    z13 = z14;
                    objB3 = objB3;
                    bVar3 = bVar3;
                    break;
                case 4:
                    boolean z15 = z13;
                    if (bVar.J() == 3) {
                        bVar.j();
                        float fG7 = 0.0f;
                        float fG8 = 0.0f;
                        float fG9 = 0.0f;
                        float fG10 = 0.0f;
                        while (bVar.E()) {
                            Object obj4 = objB3;
                            int iL3 = bVar.L(bVar6);
                            if (iL3 != 0) {
                                bVar2 = bVar3;
                                if (iL3 != 1) {
                                    bVar.N();
                                } else if (bVar.J() == 7) {
                                    fG10 = (float) bVar.G();
                                    pointF4 = pointF4;
                                    fG8 = fG10;
                                } else {
                                    pointF = pointF4;
                                    bVar.b();
                                    fG8 = (float) bVar.G();
                                    fG10 = bVar.J() == 7 ? (float) bVar.G() : fG8;
                                    bVar.n();
                                    pointF4 = pointF;
                                }
                            } else {
                                bVar2 = bVar3;
                                pointF = pointF4;
                                if (bVar.J() == 7) {
                                    fG9 = (float) bVar.G();
                                    pointF4 = pointF;
                                    fG7 = fG9;
                                } else {
                                    bVar.b();
                                    fG7 = (float) bVar.G();
                                    fG9 = bVar.J() == 7 ? (float) bVar.G() : fG7;
                                    bVar.n();
                                    pointF4 = pointF;
                                }
                            }
                            objB3 = obj4;
                            bVar3 = bVar2;
                        }
                        bVar3 = bVar3;
                        PointF pointF8 = new PointF(fG7, fG8);
                        pointF2 = new PointF(fG9, fG10);
                        bVar.o();
                        pointF5 = pointF8;
                    } else {
                        bVar3 = bVar3;
                        pointFB8 = n.b(bVar, f2);
                    }
                    z13 = z15;
                    bVar3 = bVar3;
                    break;
                case 5:
                    z13 = bVar.H() == 1;
                    linearInterpolator = linearInterpolator;
                    break;
                case 6:
                    pointFB5 = n.b(bVar, f2);
                    linearInterpolator = linearInterpolator;
                    break;
                case 7:
                    pointFB6 = n.b(bVar, f2);
                    linearInterpolator = linearInterpolator;
                    break;
                default:
                    bVar.N();
                    linearInterpolator = linearInterpolator;
                    break;
            }
        }
        LinearInterpolator linearInterpolator2 = linearInterpolator;
        boolean z16 = z13;
        Object obj5 = objB3;
        PointF pointF9 = pointF4;
        bVar.o();
        if (z16) {
            interpolatorA2 = linearInterpolator2;
            obj2 = obj5;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 == null || pointF9 == null || pointF5 == null || pointF2 == null) {
                    obj2 = objB4;
                    interpolatorA2 = linearInterpolator2;
                } else {
                    interpolatorA3 = a(pointF3, pointF5);
                    interpolatorA4 = a(pointF9, pointF2);
                    obj2 = objB4;
                    interpolatorA2 = null;
                }
                if (interpolatorA3 != null || interpolatorA4 == null) {
                    aVar = new r1.a(jVar, obj5, obj2, interpolatorA2, fG2, (Float) null);
                } else {
                    aVar = new r1.a(jVar, obj5, obj2, interpolatorA3, interpolatorA4, fG2);
                }
                aVar.f8489o = pointFB5;
                aVar.f8490p = pointFB6;
                return aVar;
            }
            interpolatorA2 = a(pointFB7, pointFB8);
            obj2 = objB4;
        }
        interpolatorA4 = null;
        interpolatorA3 = null;
        if (interpolatorA3 != null) {
            aVar = new r1.a(jVar, obj5, obj2, interpolatorA2, fG2, (Float) null);
        } else {
            aVar = new r1.a(jVar, obj5, obj2, interpolatorA2, fG2, (Float) null);
        }
        aVar.f8489o = pointFB5;
        aVar.f8490p = pointFB6;
        return aVar;
    }
}
