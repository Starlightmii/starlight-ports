package com.oplus.systemui.plugins.r8;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0405ni implements InterfaceC0099ci, R2, Wd {
    public final String e;
    public final com.airbnb.lottie.b f;
    public final PolystarShape$Type g;
    public final boolean h;
    public final boolean i;
    public final Ma j;
    public final V2 k;
    public final Ma l;
    public final Ma m;
    public final Ma n;
    public final Ma o;
    public final Ma p;
    public boolean r;
    public final Path a = new Path();
    public final Path b = new Path();
    public final PathMeasure c = new PathMeasure();
    public final float[] d = new float[2];
    public final Vg q = new Vg(8);

    public C0405ni(com.airbnb.lottie.b bVar, X2 x2, C0433oi c0433oi) {
        this.f = bVar;
        this.e = c0433oi.a;
        PolystarShape$Type polystarShape$Type = c0433oi.b;
        this.g = polystarShape$Type;
        this.h = c0433oi.j;
        this.i = c0433oi.k;
        V2 v2A = c0433oi.c.a();
        this.j = (Ma) v2A;
        V2 v2A2 = c0433oi.d.a();
        this.k = v2A2;
        V2 v2A3 = c0433oi.e.a();
        this.l = (Ma) v2A3;
        V2 v2A4 = c0433oi.g.a();
        this.n = (Ma) v2A4;
        V2 v2A5 = c0433oi.i.a();
        this.p = (Ma) v2A5;
        PolystarShape$Type polystarShape$Type2 = PolystarShape$Type.STAR;
        if (polystarShape$Type == polystarShape$Type2) {
            this.m = (Ma) c0433oi.f.a();
            this.o = (Ma) c0433oi.h.a();
        } else {
            this.m = null;
            this.o = null;
        }
        x2.e(v2A);
        x2.e(v2A2);
        x2.e(v2A3);
        x2.e(v2A4);
        x2.e(v2A5);
        if (polystarShape$Type == polystarShape$Type2) {
            x2.e(this.m);
            x2.e(this.o);
        }
        v2A.a(this);
        v2A2.a(this);
        v2A3.a(this);
        v2A4.a(this);
        v2A5.a(this);
        if (polystarShape$Type == polystarShape$Type2) {
            this.m.a(this);
            this.o.a(this);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.r = false;
        this.f.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            I7 i7 = (I7) arrayList.get(i);
            if (i7 instanceof C0662wo) {
                C0662wo c0662wo = (C0662wo) i7;
                if (c0662wo.c == ShapeTrimPath$Type.b) {
                    ((ArrayList) this.q.c).add(c0662wo);
                    c0662wo.d(this);
                }
            }
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        Ma ma;
        Ma ma2;
        if (colorFilter == Ef.r) {
            this.j.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.s) {
            this.l.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.i) {
            this.k.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.t && (ma2 = this.m) != null) {
            ma2.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.u) {
            this.n.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.v && (ma = this.o) != null) {
            ma.j(c0667x1);
        } else if (colorFilter == Ef.w) {
            this.p.j(c0667x1);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        Fg.f(ud, i, arrayList, ud2, this);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0099ci
    public final Path h() {
        boolean z;
        float f;
        double d;
        float fCos;
        float fSin;
        float f2;
        float f3;
        int i;
        int i2;
        double d2;
        boolean z2 = this.r;
        Path path = this.a;
        if (z2) {
            return path;
        }
        path.reset();
        if (this.h) {
            this.r = true;
            return path;
        }
        int iOrdinal = this.g.ordinal();
        V2 v2 = this.k;
        float f4 = 0.0f;
        Ma ma = this.n;
        Ma ma2 = this.p;
        Ma ma3 = this.l;
        Ma ma4 = this.j;
        if (iOrdinal == 0) {
            z = true;
            float fFloatValue = ((Float) ma4.e()).floatValue();
            double radians = Math.toRadians((ma3 != null ? ((Float) ma3.e()).floatValue() : 0.0d) - 90.0d);
            double d3 = fFloatValue;
            float f5 = (float) (6.283185307179586d / d3);
            if (this.i) {
                f5 *= -1.0f;
            }
            float f6 = f5;
            float f7 = f6 / 2.0f;
            float f8 = fFloatValue - ((int) fFloatValue);
            if (f8 != 0.0f) {
                radians += (double) ((1.0f - f8) * f7);
            }
            float fFloatValue2 = ((Float) ma.e()).floatValue();
            float fFloatValue3 = ((Float) this.m.e()).floatValue();
            Ma ma5 = this.o;
            float fFloatValue4 = ma5 != null ? ((Float) ma5.e()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = ma2 != null ? ((Float) ma2.e()).floatValue() / 100.0f : 0.0f;
            if (f8 != 0.0f) {
                float fA = com.heytap.log.a.a(fFloatValue2, fFloatValue3, f8, fFloatValue3);
                double d4 = fA;
                fCos = (float) (Math.cos(radians) * d4);
                fSin = (float) (Math.sin(radians) * d4);
                path.moveTo(fCos, fSin);
                d = radians + ((double) ((f6 * f8) / 2.0f));
                f2 = fA;
                f = f7;
            } else {
                double d5 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d5);
                float fSin2 = (float) (Math.sin(radians) * d5);
                path.moveTo(fCos2, fSin2);
                f = f7;
                d = radians + ((double) f);
                fCos = fCos2;
                fSin = fSin2;
                f2 = 0.0f;
            }
            double dCeil = Math.ceil(d3) * 2.0d;
            double d6 = d;
            int i3 = 0;
            boolean z3 = false;
            while (true) {
                double d7 = i3;
                if (d7 >= dCeil) {
                    break;
                }
                float f9 = z3 ? fFloatValue2 : fFloatValue3;
                float f10 = (f2 == f4 || d7 != dCeil - 2.0d) ? f : (f6 * f8) / 2.0f;
                if (f2 != f4 && d7 == dCeil - 1.0d) {
                    f9 = f2;
                }
                double d8 = f9;
                float fCos3 = (float) (Math.cos(d6) * d8);
                float f11 = f6;
                float fSin3 = (float) (Math.sin(d6) * d8);
                if (fFloatValue4 == f4 && fFloatValue5 == f4) {
                    path.lineTo(fCos3, fSin3);
                    f3 = f8;
                    i = i3;
                } else {
                    f3 = f8;
                    Path path2 = path;
                    float f12 = fSin;
                    double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    i = i3;
                    float f13 = fCos;
                    double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan3);
                    float fSin5 = (float) Math.sin(dAtan3);
                    float f14 = z3 ? fFloatValue4 : fFloatValue5;
                    float f15 = z3 ? fFloatValue5 : fFloatValue4;
                    float f16 = (z3 ? fFloatValue3 : fFloatValue2) * f14 * 0.47829f;
                    float f17 = fCos4 * f16;
                    float f18 = f16 * fSin4;
                    float f19 = (z3 ? fFloatValue2 : fFloatValue3) * f15 * 0.47829f;
                    float f20 = fCos5 * f19;
                    float f21 = f19 * fSin5;
                    if (f8 != 0.0f) {
                        if (i == 0) {
                            f17 *= f3;
                            f18 *= f3;
                        } else if (d7 == dCeil - 1.0d) {
                            f20 *= f3;
                            f21 *= f3;
                        }
                    }
                    path = path2;
                    path.cubicTo(f13 - f17, f12 - f18, f20 + fCos3, fSin3 + f21, fCos3, fSin3);
                }
                d6 += (double) f10;
                z3 = !z3;
                i3 = i + 1;
                fCos = fCos3;
                fSin = fSin3;
                f8 = f3;
                f6 = f11;
                f4 = f4;
            }
            PointF pointF = (PointF) v2.e();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (iOrdinal != 1) {
            z = true;
        } else {
            int iFloor = (int) Math.floor(((Float) ma4.e()).floatValue());
            double radians2 = Math.toRadians((ma3 != null ? ((Float) ma3.e()).floatValue() : 0.0d) - 90.0d);
            double d9 = iFloor;
            float fFloatValue6 = ((Float) ma2.e()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) ma.e()).floatValue();
            double d10 = fFloatValue7;
            z = true;
            float fCos6 = (float) (Math.cos(radians2) * d10);
            float fSin6 = (float) (Math.sin(radians2) * d10);
            path.moveTo(fCos6, fSin6);
            double d11 = (float) (6.283185307179586d / d9);
            double dCeil2 = Math.ceil(d9);
            double d12 = radians2 + d11;
            int i4 = 0;
            while (true) {
                double d13 = i4;
                if (d13 >= dCeil2) {
                    break;
                }
                double d14 = dCeil2;
                float fCos7 = (float) (Math.cos(d12) * d10);
                float fSin7 = (float) (Math.sin(d12) * d10);
                if (fFloatValue6 != 0.0f) {
                    i2 = i4;
                    Path path3 = path;
                    d2 = d11;
                    double dAtan4 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan4);
                    float fSin8 = (float) Math.sin(dAtan4);
                    float f22 = fCos6;
                    double dAtan5 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f23 = fFloatValue7 * fFloatValue6 * 0.25f;
                    float f24 = fCos8 * f23;
                    float f25 = f23 * fSin8;
                    float fCos9 = ((float) Math.cos(dAtan5)) * f23;
                    float fSin9 = f23 * ((float) Math.sin(dAtan5));
                    if (d13 == d14 - 1.0d) {
                        Path path4 = this.b;
                        path4.reset();
                        path4.moveTo(f22, fSin6);
                        float f26 = f22 - f24;
                        float f27 = fSin6 - f25;
                        float f28 = fCos7 + fCos9;
                        float f29 = fSin7 + fSin9;
                        path4.cubicTo(f26, f27, f28, f29, fCos7, fSin7);
                        PathMeasure pathMeasure = this.c;
                        pathMeasure.setPath(path4, false);
                        float length = pathMeasure.getLength() * 0.9999f;
                        float[] fArr = this.d;
                        pathMeasure.getPosTan(length, fArr, null);
                        path = path3;
                        path.cubicTo(f26, f27, f28, f29, fArr[0], fArr[1]);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    } else {
                        float f30 = fSin7 + fSin9;
                        path = path3;
                        path.cubicTo(f22 - f24, fSin6 - f25, fCos7 + fCos9, f30, fCos7, fSin7);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    }
                } else {
                    i2 = i4;
                    d2 = d11;
                    fCos6 = fCos7;
                    fSin6 = fSin7;
                    if (d13 != d14 - 1.0d) {
                        path.lineTo(fCos6, fSin6);
                    }
                    i4 = i2 + 1;
                    d11 = d2;
                    dCeil2 = d14;
                }
                d12 += d2;
                i4 = i2 + 1;
                d11 = d2;
                dCeil2 = d14;
            }
            PointF pointF2 = (PointF) v2.e();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.q.e(path);
        this.r = z;
        return path;
    }
}
