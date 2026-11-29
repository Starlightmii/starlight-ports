package g1;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o implements n, h1.a, l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f5937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5940i;
    public final h1.h j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1.d f5941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1.h f5942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1.h f5943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h1.h f5944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h1.h f5945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h1.h f5946p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5948r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5933a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f5934b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PathMeasure f5935c = new PathMeasure();
    public final float[] d = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f5947q = new c(0);

    public o(x xVar, m1.b bVar, l1.h hVar) {
        this.f5937f = xVar;
        this.f5936e = hVar.f6905a;
        int i7 = hVar.f6906b;
        this.f5938g = i7;
        this.f5939h = hVar.j;
        this.f5940i = hVar.f6913k;
        h1.d dVarA = hVar.f6907c.a();
        this.j = (h1.h) dVarA;
        h1.d dVarA2 = hVar.d.a();
        this.f5941k = dVarA2;
        h1.d dVarA3 = hVar.f6908e.a();
        this.f5942l = (h1.h) dVarA3;
        h1.d dVarA4 = hVar.f6910g.a();
        this.f5944n = (h1.h) dVarA4;
        h1.d dVarA5 = hVar.f6912i.a();
        this.f5946p = (h1.h) dVarA5;
        if (i7 == 1) {
            this.f5943m = (h1.h) hVar.f6909f.a();
            this.f5945o = (h1.h) hVar.f6911h.a();
        } else {
            this.f5943m = null;
            this.f5945o = null;
        }
        bVar.d(dVarA);
        bVar.d(dVarA2);
        bVar.d(dVarA3);
        bVar.d(dVarA4);
        bVar.d(dVarA5);
        if (i7 == 1) {
            bVar.d(this.f5943m);
            bVar.d(this.f5945o);
        }
        dVarA.a(this);
        dVarA2.a(this);
        dVarA3.a(this);
        dVarA4.a(this);
        dVarA5.a(this);
        if (i7 == 1) {
            this.f5943m.a(this);
            this.f5945o.a(this);
        }
    }

    @Override // h1.a
    public final void b() {
        this.f5948r = false;
        this.f5937f.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i7 >= arrayList.size()) {
                return;
            }
            d dVar = (d) arrayList.get(i7);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.f5982c == 1) {
                    this.f5947q.f5873a.add(uVar);
                    uVar.d(this);
                }
            }
            i7++;
        }
    }

    @Override // g1.n
    public final Path f() {
        boolean z10;
        float f2;
        double d;
        float fCos;
        float fSin;
        float f10;
        float f11;
        int i7;
        int i10;
        double d2;
        boolean z11 = this.f5948r;
        Path path = this.f5933a;
        if (z11) {
            return path;
        }
        path.reset();
        if (this.f5939h) {
            this.f5948r = true;
            return path;
        }
        int iC = n.f.c(this.f5938g);
        h1.d dVar = this.f5941k;
        float f12 = 0.0f;
        h1.h hVar = this.f5944n;
        h1.h hVar2 = this.f5946p;
        h1.h hVar3 = this.f5942l;
        h1.h hVar4 = this.j;
        if (iC == 0) {
            z10 = true;
            float fFloatValue = ((Float) hVar4.e()).floatValue();
            double radians = Math.toRadians((hVar3 != null ? ((Float) hVar3.e()).floatValue() : 0.0d) - 90.0d);
            double d9 = fFloatValue;
            float f13 = (float) (6.283185307179586d / d9);
            if (this.f5940i) {
                f13 *= -1.0f;
            }
            float f14 = f13;
            float f15 = f14 / 2.0f;
            float f16 = fFloatValue - ((int) fFloatValue);
            if (f16 != 0.0f) {
                radians += (double) ((1.0f - f16) * f15);
            }
            float fFloatValue2 = ((Float) hVar.e()).floatValue();
            float fFloatValue3 = ((Float) this.f5943m.e()).floatValue();
            h1.h hVar5 = this.f5945o;
            float fFloatValue4 = hVar5 != null ? ((Float) hVar5.e()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = hVar2 != null ? ((Float) hVar2.e()).floatValue() / 100.0f : 0.0f;
            if (f16 != 0.0f) {
                float fC = okio.a.c(fFloatValue2, fFloatValue3, f16, fFloatValue3);
                double d10 = fC;
                fCos = (float) (Math.cos(radians) * d10);
                fSin = (float) (Math.sin(radians) * d10);
                path.moveTo(fCos, fSin);
                d = radians + ((double) ((f14 * f16) / 2.0f));
                f10 = fC;
                f2 = f15;
            } else {
                double d11 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d11);
                float fSin2 = (float) (Math.sin(radians) * d11);
                path.moveTo(fCos2, fSin2);
                f2 = f15;
                d = radians + ((double) f2);
                fCos = fCos2;
                fSin = fSin2;
                f10 = 0.0f;
            }
            double dCeil = Math.ceil(d9) * 2.0d;
            double d12 = d;
            int i11 = 0;
            boolean z12 = false;
            while (true) {
                double d13 = i11;
                if (d13 >= dCeil) {
                    break;
                }
                float f17 = z12 ? fFloatValue2 : fFloatValue3;
                float f18 = (f10 == f12 || d13 != dCeil - 2.0d) ? f2 : (f14 * f16) / 2.0f;
                if (f10 != f12 && d13 == dCeil - 1.0d) {
                    f17 = f10;
                }
                double d14 = f17;
                float fCos3 = (float) (Math.cos(d12) * d14);
                float f19 = f14;
                float fSin3 = (float) (Math.sin(d12) * d14);
                if (fFloatValue4 == f12 && fFloatValue5 == f12) {
                    path.lineTo(fCos3, fSin3);
                    f11 = f16;
                    i7 = i11;
                } else {
                    f11 = f16;
                    Path path2 = path;
                    float f20 = fSin;
                    double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    i7 = i11;
                    float f21 = fCos;
                    double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan3);
                    float fSin5 = (float) Math.sin(dAtan3);
                    float f22 = z12 ? fFloatValue4 : fFloatValue5;
                    float f23 = z12 ? fFloatValue5 : fFloatValue4;
                    float f24 = (z12 ? fFloatValue3 : fFloatValue2) * f22 * 0.47829f;
                    float f25 = fCos4 * f24;
                    float f26 = f24 * fSin4;
                    float f27 = (z12 ? fFloatValue2 : fFloatValue3) * f23 * 0.47829f;
                    float f28 = fCos5 * f27;
                    float f29 = f27 * fSin5;
                    if (f16 != 0.0f) {
                        if (i7 == 0) {
                            f25 *= f11;
                            f26 *= f11;
                        } else if (d13 == dCeil - 1.0d) {
                            f28 *= f11;
                            f29 *= f11;
                        }
                    }
                    path = path2;
                    path.cubicTo(f21 - f25, f20 - f26, f28 + fCos3, fSin3 + f29, fCos3, fSin3);
                }
                d12 += (double) f18;
                z12 = !z12;
                i11 = i7 + 1;
                fCos = fCos3;
                fSin = fSin3;
                f16 = f11;
                f14 = f19;
                f12 = f12;
            }
            PointF pointF = (PointF) dVar.e();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (iC != 1) {
            z10 = true;
        } else {
            int iFloor = (int) Math.floor(((Float) hVar4.e()).floatValue());
            double radians2 = Math.toRadians((hVar3 != null ? ((Float) hVar3.e()).floatValue() : 0.0d) - 90.0d);
            double d15 = iFloor;
            float fFloatValue6 = ((Float) hVar2.e()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) hVar.e()).floatValue();
            double d16 = fFloatValue7;
            z10 = true;
            float fCos6 = (float) (Math.cos(radians2) * d16);
            float fSin6 = (float) (Math.sin(radians2) * d16);
            path.moveTo(fCos6, fSin6);
            double d17 = (float) (6.283185307179586d / d15);
            double dCeil2 = Math.ceil(d15);
            double d18 = radians2 + d17;
            int i12 = 0;
            while (true) {
                double d19 = i12;
                if (d19 >= dCeil2) {
                    break;
                }
                double d20 = dCeil2;
                float fCos7 = (float) (Math.cos(d18) * d16);
                float fSin7 = (float) (Math.sin(d18) * d16);
                if (fFloatValue6 != 0.0f) {
                    i10 = i12;
                    Path path3 = path;
                    d2 = d17;
                    double dAtan4 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan4);
                    float fSin8 = (float) Math.sin(dAtan4);
                    float f30 = fCos6;
                    double dAtan5 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f31 = fFloatValue7 * fFloatValue6 * 0.25f;
                    float f32 = fCos8 * f31;
                    float f33 = f31 * fSin8;
                    float fCos9 = ((float) Math.cos(dAtan5)) * f31;
                    float fSin9 = f31 * ((float) Math.sin(dAtan5));
                    if (d19 == d20 - 1.0d) {
                        Path path4 = this.f5934b;
                        path4.reset();
                        path4.moveTo(f30, fSin6);
                        float f34 = f30 - f32;
                        float f35 = fSin6 - f33;
                        float f36 = fCos7 + fCos9;
                        float f37 = fSin7 + fSin9;
                        path4.cubicTo(f34, f35, f36, f37, fCos7, fSin7);
                        PathMeasure pathMeasure = this.f5935c;
                        pathMeasure.setPath(path4, false);
                        float length = pathMeasure.getLength() * 0.9999f;
                        float[] fArr = this.d;
                        pathMeasure.getPosTan(length, fArr, null);
                        path = path3;
                        path.cubicTo(f34, f35, f36, f37, fArr[0], fArr[1]);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    } else {
                        float f38 = fSin7 + fSin9;
                        path = path3;
                        path.cubicTo(f30 - f32, fSin6 - f33, fCos7 + fCos9, f38, fCos7, fSin7);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    }
                } else {
                    i10 = i12;
                    d2 = d17;
                    fCos6 = fCos7;
                    fSin6 = fSin7;
                    if (d19 != d20 - 1.0d) {
                        path.lineTo(fCos6, fSin6);
                    }
                    i12 = i10 + 1;
                    d17 = d2;
                    dCeil2 = d20;
                }
                d18 += d2;
                i12 = i10 + 1;
                d17 = d2;
                dCeil2 = d20;
            }
            PointF pointF2 = (PointF) dVar.e();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.f5947q.d(path);
        this.f5948r = z10;
        return path;
    }

    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        h1.h hVar;
        h1.h hVar2;
        if (colorFilter == a0.f2777r) {
            this.j.j(bVar);
            return;
        }
        if (colorFilter == a0.f2778s) {
            this.f5942l.j(bVar);
            return;
        }
        if (colorFilter == a0.f2769i) {
            this.f5941k.j(bVar);
            return;
        }
        if (colorFilter == a0.f2779t && (hVar2 = this.f5943m) != null) {
            hVar2.j(bVar);
            return;
        }
        if (colorFilter == a0.f2780u) {
            this.f5944n.j(bVar);
            return;
        }
        if (colorFilter == a0.f2781v && (hVar = this.f5945o) != null) {
            hVar.j(bVar);
        } else if (colorFilter == a0.f2782w) {
            this.f5946p.j(bVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5936e;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
    }
}
