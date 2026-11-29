package c8;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import com.oplus.anim.model.content.PolystarShape$Type;
import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p implements n, d8.a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2837b;
    public final com.oplus.anim.i c;
    public final PolystarShape$Type d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d8.i f2840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d8.e f2841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d8.i f2842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d8.i f2843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d8.i f2844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d8.i f2845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d8.i f2846m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2848o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2836a = new Path();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j8.c f2847n = new j8.c();

    public p(com.oplus.anim.i iVar, i8.c cVar, h8.h hVar) {
        this.c = iVar;
        this.f2837b = hVar.f9534a;
        PolystarShape$Type polystarShape$Type = hVar.f9535b;
        this.d = polystarShape$Type;
        this.f2838e = hVar.f9541j;
        this.f2839f = hVar.f9542k;
        d8.e eVarC = hVar.c.c();
        this.f2840g = (d8.i) eVarC;
        d8.e eVarC2 = hVar.d.c();
        this.f2841h = eVarC2;
        d8.e eVarC3 = hVar.f9536e.c();
        this.f2842i = (d8.i) eVarC3;
        d8.e eVarC4 = hVar.f9538g.c();
        this.f2844k = (d8.i) eVarC4;
        d8.e eVarC5 = hVar.f9540i.c();
        this.f2846m = (d8.i) eVarC5;
        PolystarShape$Type polystarShape$Type2 = PolystarShape$Type.STAR;
        if (polystarShape$Type == polystarShape$Type2) {
            this.f2843j = (d8.i) hVar.f9537f.c();
            this.f2845l = (d8.i) hVar.f9539h.c();
        } else {
            this.f2843j = null;
            this.f2845l = null;
        }
        cVar.d(eVarC);
        cVar.d(eVarC2);
        cVar.d(eVarC3);
        cVar.d(eVarC4);
        cVar.d(eVarC5);
        if (polystarShape$Type == polystarShape$Type2) {
            cVar.d(this.f2843j);
            cVar.d(this.f2845l);
        }
        eVarC.a(this);
        eVarC2.a(this);
        eVarC3.a(this);
        eVarC4.a(this);
        eVarC5.a(this);
        if (polystarShape$Type == polystarShape$Type2) {
            this.f2843j.a(this);
            this.f2845l.a(this);
        }
    }

    @Override // d8.a
    public final void b() {
        this.f2848o = false;
        this.c.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i9 >= arrayList.size()) {
                return;
            }
            c cVar = (c) arrayList.get(i9);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    ((ArrayList) this.f2847n.f10402a).add(vVar);
                    vVar.d(this);
                }
            }
            i9++;
        }
    }

    @Override // c8.n
    public final Path f() {
        float fCos;
        double d;
        float f3;
        float f10;
        Path path;
        Path path2;
        float f11;
        float f12;
        boolean z10 = this.f2848o;
        Path path3 = this.f2836a;
        if (z10) {
            return path3;
        }
        path3.reset();
        if (this.f2838e) {
            this.f2848o = true;
            return path3;
        }
        int i9 = o.f2835a[this.d.ordinal()];
        d8.e eVar = this.f2841h;
        d8.i iVar = this.f2844k;
        d8.i iVar2 = this.f2846m;
        d8.i iVar3 = this.f2842i;
        d8.i iVar4 = this.f2840g;
        if (i9 != 1) {
            if (i9 == 2) {
                int iFloor = (int) Math.floor(((Float) iVar4.f()).floatValue());
                double radians = Math.toRadians((iVar3 != null ? ((Float) iVar3.f()).floatValue() : 0.0d) - 90.0d);
                double d10 = iFloor;
                float fFloatValue = ((Float) iVar2.f()).floatValue() / 100.0f;
                float fFloatValue2 = ((Float) iVar.f()).floatValue();
                double d11 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d11);
                float fSin = (float) (Math.sin(radians) * d11);
                path3.moveTo(fCos2, fSin);
                double d12 = (float) (6.283185307179586d / d10);
                double d13 = radians + d12;
                double dCeil = Math.ceil(d10);
                int i10 = 0;
                while (i10 < dCeil) {
                    float fCos3 = (float) (Math.cos(d13) * d11);
                    double d14 = d12;
                    float fSin2 = (float) (Math.sin(d13) * d11);
                    if (fFloatValue != 0.0f) {
                        double dAtan2 = (float) (Math.atan2(fSin, fCos2) - 1.5707963267948966d);
                        float fCos4 = (float) Math.cos(dAtan2);
                        float fSin3 = (float) Math.sin(dAtan2);
                        double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                        float f13 = fFloatValue2 * fFloatValue * 0.25f;
                        path3.cubicTo(fCos2 - (fCos4 * f13), fSin - (fSin3 * f13), fCos3 + (((float) Math.cos(dAtan3)) * f13), fSin2 + (f13 * ((float) Math.sin(dAtan3))), fCos3, fSin2);
                    } else {
                        path3.lineTo(fCos3, fSin2);
                    }
                    d13 += d14;
                    d12 = d14;
                    i10++;
                    fCos2 = fCos3;
                    fSin = fSin2;
                    d11 = d11;
                }
                PointF pointF = (PointF) eVar.f();
                path3.offset(pointF.x, pointF.y);
                path3.close();
            }
            path = path3;
        } else {
            float fFloatValue3 = ((Float) iVar4.f()).floatValue();
            double radians2 = Math.toRadians((iVar3 != null ? ((Float) iVar3.f()).floatValue() : 0.0d) - 90.0d);
            double d15 = fFloatValue3;
            float f14 = (float) (6.283185307179586d / d15);
            if (this.f2839f) {
                f14 *= -1.0f;
            }
            float f15 = f14;
            float f16 = 2.0f;
            float f17 = f15 / 2.0f;
            float f18 = fFloatValue3 - ((int) fFloatValue3);
            if (f18 != 0.0f) {
                radians2 += (double) ((1.0f - f18) * f17);
            }
            float fFloatValue4 = ((Float) iVar.f()).floatValue();
            float fFloatValue5 = ((Float) this.f2843j.f()).floatValue();
            d8.i iVar5 = this.f2845l;
            float fFloatValue6 = iVar5 != null ? ((Float) iVar5.f()).floatValue() / 100.0f : 0.0f;
            float fFloatValue7 = iVar2 != null ? ((Float) iVar2.f()).floatValue() / 100.0f : 0.0f;
            if (f18 != 0.0f) {
                float fA = androidx.view.e.a(fFloatValue4, fFloatValue5, f18, fFloatValue5);
                double d16 = fA;
                fCos = (float) (Math.cos(radians2) * d16);
                float fSin4 = (float) (d16 * Math.sin(radians2));
                path3.moveTo(fCos, fSin4);
                f10 = fA;
                d = radians2 + ((double) ((f15 * f18) / 2.0f));
                f3 = fSin4;
            } else {
                double d17 = fFloatValue4;
                fCos = (float) (Math.cos(radians2) * d17);
                float fSin5 = (float) (d17 * Math.sin(radians2));
                path3.moveTo(fCos, fSin5);
                d = radians2 + ((double) f17);
                f3 = fSin5;
                f10 = 0.0f;
            }
            double dCeil2 = Math.ceil(d15) * 2.0d;
            double d18 = d;
            int i11 = 0;
            boolean z11 = false;
            while (true) {
                double d19 = i11;
                if (d19 >= dCeil2) {
                    break;
                }
                float f19 = z11 ? fFloatValue4 : fFloatValue5;
                float f20 = (f10 == 0.0f || d19 != dCeil2 - 2.0d) ? f17 : (f15 * f18) / f16;
                double d20 = (f10 == 0.0f || d19 != dCeil2 - 1.0d) ? f19 : f10;
                float f21 = fFloatValue4;
                float f22 = f17;
                float fCos5 = (float) (Math.cos(d18) * d20);
                float fSin6 = (float) (d20 * Math.sin(d18));
                if (fFloatValue6 == 0.0f && fFloatValue7 == 0.0f) {
                    path3.lineTo(fCos5, fSin6);
                    f12 = f22;
                    f11 = fSin6;
                    path2 = path3;
                } else {
                    double dAtan4 = (float) (Math.atan2(f3, fCos) - 1.5707963267948966d);
                    float fCos6 = (float) Math.cos(dAtan4);
                    float fSin7 = (float) Math.sin(dAtan4);
                    path2 = path3;
                    float f23 = fCos;
                    double dAtan5 = (float) (Math.atan2(fSin6, fCos5) - 1.5707963267948966d);
                    float fCos7 = (float) Math.cos(dAtan5);
                    float fSin8 = (float) Math.sin(dAtan5);
                    float f24 = z11 ? fFloatValue6 : fFloatValue7;
                    float f25 = z11 ? fFloatValue7 : fFloatValue6;
                    float f26 = (z11 ? fFloatValue5 : f21) * f24 * 0.47829f;
                    float f27 = fCos6 * f26;
                    float f28 = f26 * fSin7;
                    float f29 = (z11 ? f21 : fFloatValue5) * f25 * 0.47829f;
                    float f30 = fCos7 * f29;
                    float f31 = f29 * fSin8;
                    if (f18 != 0.0f) {
                        if (i11 == 0) {
                            f27 *= f18;
                            f28 *= f18;
                        } else if (d19 == dCeil2 - 1.0d) {
                            f30 *= f18;
                            f31 *= f18;
                        }
                    }
                    f11 = fSin6;
                    f12 = f22;
                    path2.cubicTo(f23 - f27, f3 - f28, fCos5 + f30, fSin6 + f31, fCos5, f11);
                }
                d18 += (double) f20;
                z11 = !z11;
                i11++;
                fFloatValue5 = fFloatValue5;
                fFloatValue4 = f21;
                path3 = path2;
                f3 = f11;
                f17 = f12;
                fCos = fCos5;
                f15 = f15;
                f16 = 2.0f;
            }
            PointF pointF2 = (PointF) eVar.f();
            path = path3;
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.f2847n.c(path);
        this.f2848o = true;
        return path;
    }

    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        d8.i iVar;
        d8.i iVar2;
        if (colorFilter == com.oplus.anim.k.f7297r) {
            this.f2840g.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7298s) {
            this.f2842i.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7288i) {
            this.f2841h.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7299t && (iVar2 = this.f2843j) != null) {
            iVar2.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7300u) {
            this.f2844k.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7301v && (iVar = this.f2845l) != null) {
            iVar.k(cVar);
        } else if (colorFilter == com.oplus.anim.k.f7302w) {
            this.f2846m.k(cVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.f2837b;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
    }
}
