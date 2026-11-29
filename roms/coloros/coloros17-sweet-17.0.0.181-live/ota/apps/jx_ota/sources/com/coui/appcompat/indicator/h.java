package com.coui.appcompat.indicator;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f3710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f3711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3712g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final COUIPageIndicator2 f3720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f3724s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3725t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3728w;
    public final /* synthetic */ COUIPageIndicator2 x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f3708a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3709b = new Path();
    public final RectF c = new RectF();
    public final float[] d = new float[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f3713h = new Path();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f3714i = new Path();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f3715j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f3716k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Path f3717l = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f3718m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f3719n = new Matrix();

    public h(COUIPageIndicator2 cOUIPageIndicator2, COUIPageIndicator2 cOUIPageIndicator3) {
        this.x = cOUIPageIndicator2;
        new androidx.recyclerview.widget.g("currentPosition", 2);
        this.f3721p = 0;
        this.f3725t = 0.0f;
        this.f3726u = 0.0f;
        this.f3728w = false;
        this.f3720o = cOUIPageIndicator3;
        this.f3710e = new float[]{0.0f, f, f, f - ((9.0f - fArr[2]) / 2.0f)};
        float[] fArr = {3.0f, 5.0f, 7.0f, 9.0f};
        this.f3711f = fArr;
        this.f3712g = new float[]{cOUIPageIndicator2.f3664e / 2.0f, cOUIPageIndicator2.f3665f / 2.0f, cOUIPageIndicator2.f3666g / 2.0f, 0.0f};
        float f3 = 0.0f - ((5.0f - fArr[0]) / 2.0f);
        float f10 = f3 - ((7.0f - fArr[1]) / 2.0f);
        this.f3727v = 0.0f;
        this.f3724s = cOUIPageIndicator2.f3667h * 2.0f;
        Math.sqrt(1500.0d);
        if (1500.0f <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        Math.sqrt(1500.0f);
        new ArrayList();
        new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0401 A[PHI: r15
      0x0401: PHI (r15v15 float) = (r15v4 float), (r15v5 float) binds: [B:111:0x03ff, B:114:0x0407] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x0403  */
    /* JADX WARN: Code duplicated, block: B:118:0x0410  */
    /* JADX WARN: Code duplicated, block: B:119:0x041d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0424  */
    /* JADX WARN: Code duplicated, block: B:123:0x042f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    public final void a(float f3, int i9) {
        float f10;
        float f11;
        float interpolation;
        float f12;
        float f13;
        float f14;
        float f15;
        Iterator it;
        float fMax;
        h hVar = this;
        float f16 = i9 + f3;
        if (f16 > hVar.f3721p - 1 || i9 < 0) {
            Log.e("COUIPageIndicator2", "Illegal current position");
            return;
        }
        float f17 = hVar.f3722q + hVar.f3723r;
        hVar.f3722q = i9;
        hVar.f3723r = f3;
        float[] fArr = hVar.f3710e;
        int i10 = 0;
        float f18 = fArr[0];
        float[] fArr2 = hVar.f3711f;
        float f19 = fArr2[0] + f18;
        float f20 = hVar.f3727v;
        float f21 = f19 + f20;
        if (f16 > f21) {
            hVar.f3728w = true;
        } else if (f16 < f18 + f20) {
            hVar.f3728w = false;
        }
        if (f16 <= f21) {
            double d = f16;
            if (d <= Math.floor(f20) + ((double) f19) || f16 >= fArr[0] + fArr2[0] + hVar.f3727v) {
                float f22 = fArr[0];
                float f23 = hVar.f3727v;
                float f24 = f22 + f23;
                if (f16 < f24) {
                    float f25 = f16 - fArr[0];
                    float f26 = hVar.f3727v;
                    hVar.f3727v = (f25 - f26) + f26;
                } else if (f16 > f24) {
                    if (d < Math.ceil(f23) + ((double) f22)) {
                        float f27 = f16 - fArr[0];
                        float f28 = hVar.f3727v;
                        hVar.f3727v = (f27 - f28) + f28;
                    }
                }
            } else {
                float f29 = (f16 - fArr[0]) - fArr2[0];
                float f30 = hVar.f3727v;
                hVar.f3727v = (f29 - f30) + f30;
            }
        } else {
            float f210 = (f16 - fArr[0]) - fArr2[0];
            float f31 = hVar.f3727v;
            hVar.f3727v = (f210 - f31) + f31;
        }
        if (f17 > f16) {
            if (f17 >= Math.floor(hVar.f3727v) + ((double) (fArr[0] + fArr2[0]))) {
                if (f16 <= Math.floor(hVar.f3727v) + ((double) (fArr[0] + fArr2[0]))) {
                    hVar.f3727v = (float) Math.floor(hVar.f3727v);
                } else if (f17 < f16) {
                    if (f17 <= Math.ceil(hVar.f3727v) + ((double) fArr[0])) {
                        if (f16 >= Math.ceil(hVar.f3727v) + ((double) fArr[0])) {
                            hVar.f3727v = (float) Math.ceil(hVar.f3727v);
                        }
                    }
                }
            } else if (f17 < f16) {
                if (f17 <= Math.ceil(hVar.f3727v) + ((double) fArr[0])) {
                    if (f16 >= Math.ceil(hVar.f3727v) + ((double) fArr[0])) {
                        hVar.f3727v = (float) Math.ceil(hVar.f3727v);
                    }
                }
            }
        } else if (f17 < f16) {
            if (f17 <= Math.ceil(hVar.f3727v) + ((double) fArr[0])) {
                if (f16 >= Math.ceil(hVar.f3727v) + ((double) fArr[0])) {
                    hVar.f3727v = (float) Math.ceil(hVar.f3727v);
                }
            }
        }
        hVar.f3726u = Math.min(hVar.f3721p - 6, Math.max(0.0f, hVar.f3727v - 1.0f));
        int i11 = hVar.f3721p;
        if (i11 < 6) {
            hVar.f3726u = 0.0f;
        }
        float f32 = hVar.f3726u;
        float f33 = hVar.f3724s;
        float f34 = f32 * f33;
        float[] fArr3 = hVar.d;
        fArr3[0] = f34;
        COUIPageIndicator2 cOUIPageIndicator2 = hVar.x;
        float[] fArr4 = hVar.f3712g;
        if (i11 < 6) {
            fArr3[1] = ((cOUIPageIndicator2.f3664e + f33) * i11) + f34;
        } else {
            if (f32 >= 1.0f && f32 <= i11 - 6) {
                fArr3[1] = (fArr4[1] * 2.0f * 2.0f) + (fArr4[0] * 2.0f * 4.0f) + (f33 * 6.0f) + f34;
            } else if (f32 < 1.0f) {
                float f35 = (fArr4[0] * 4.0f * 2.0f) + (f33 * 6.0f);
                float f36 = fArr4[1] * 2.0f;
                float f37 = (fArr4[2] * 2.0f) + f36 + f35;
                fArr3[1] = androidx.view.e.a((f36 * 2.0f) + f35, f37, f32, f34 + f37);
            } else if (f32 > i11 - 6) {
                float f38 = (fArr4[0] * 4.0f * 2.0f) + (f33 * 6.0f);
                float f39 = fArr4[1] * 2.0f;
                float f40 = (fArr4[2] * 2.0f) + f39 + f38;
                float f41 = (f39 * 2.0f) + f38;
                fArr3[1] = (((f32 - i11) + 6.0f) * (f40 - f41)) + f34 + f41;
            }
            hVar.f3725t = (((cOUIPageIndicator2.f3664e + f33) * 6.0f) - (((fArr4[1] * 2.0f) * 2.0f) + (((fArr4[0] * 4.0f) * 2.0f) + (6.0f * f33)))) / 2.0f;
        }
        e2.a.b("COUIPageIndicator2", "setCurrentPosition: mVisibleRectOffset = " + hVar.f3726u, COUIPageIndicator2.f3659u);
        float f42 = f33 / 2.0f;
        LinkedList linkedList = hVar.f3708a;
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            g gVar = (g) it2.next();
            int iIndexOf = linkedList.indexOf(gVar);
            float f43 = iIndexOf - hVar.f3727v;
            int i12 = i10;
            while (true) {
                if (i12 >= fArr.length) {
                    linkedList = linkedList;
                    it = it2;
                    f33 = f33;
                    fArr3 = fArr3;
                    cOUIPageIndicator2 = cOUIPageIndicator2;
                    fMax = 0.0f;
                    break;
                }
                float f44 = fArr[i12];
                if (f43 >= f44) {
                    float f45 = f44 + fArr2[i12];
                    if (f43 <= f45) {
                        if (i12 == 0) {
                            fMax = fArr4[i12];
                            linkedList = linkedList;
                            it = it2;
                            cOUIPageIndicator2 = cOUIPageIndicator2;
                        } else {
                            float f46 = fArr[0];
                            if (f43 < f46) {
                                it = it2;
                                if (hVar.f3728w) {
                                    float f47 = fArr4[i12];
                                    int i13 = i12 - 1;
                                    float f48 = fArr4[i13];
                                    fMax = Math.max(f47, f48 - ((1.0f - (COUIPageIndicator2.f3660v.getInterpolation(f43 - f44) / (fArr[i13] - fArr[i12]))) * ((f48 - f47) * 2.0f)));
                                } else {
                                    int i14 = i12 - 1;
                                    float f49 = fArr4[i14];
                                    float f50 = fArr4[i12];
                                    fMax = Math.min(f49, ((COUIPageIndicator2.f3660v.getInterpolation(f43 - f44) * ((f49 - f50) * 2.0f)) / (fArr[i14] - fArr[i12])) + f50);
                                }
                            } else {
                                linkedList = linkedList;
                                it = it2;
                                cOUIPageIndicator2 = cOUIPageIndicator2;
                                if (f43 <= f46 + fArr2[0]) {
                                    fMax = 0.0f;
                                } else if (hVar.f3728w) {
                                    int i15 = i12 - 1;
                                    float f51 = fArr4[i15];
                                    float f52 = fArr4[i12];
                                    fMax = Math.min(f51, ((COUIPageIndicator2.f3660v.getInterpolation(f45 - f43) * ((f51 - f52) * 2.0f)) / (((fArr[i12] + fArr2[i12]) - fArr[i15]) - fArr2[i15])) + f52);
                                } else {
                                    float f53 = fArr4[i12];
                                    int i16 = i12 - 1;
                                    float f54 = fArr4[i16];
                                    fMax = Math.max(f53, f54 - ((1.0f - (COUIPageIndicator2.f3660v.getInterpolation(f45 - f43) / (((fArr[i12] + fArr2[i12]) - fArr[i16]) - fArr2[i16]))) * ((f54 - f53) * 2.0f)));
                                }
                            }
                        }
                        boolean z10 = COUIPageIndicator2.f3659u;
                        StringBuilder sbR = androidx.view.e.r(iIndexOf, "index, mMaskOffset = ", " ");
                        sbR.append(hVar.f3727v);
                        sbR.append(" level = ");
                        sbR.append(i12);
                        sbR.append(" dot position = ");
                        androidx.view.e.z(sbR, f43, " size = ", fMax, " moving to end = ");
                        sbR.append(hVar.f3728w);
                        e2.a.b("COUIPageIndicator2", sbR.toString(), z10);
                        break;
                    }
                }
                i12++;
                fArr3 = fArr3;
                it2 = it2;
                linkedList = linkedList;
                cOUIPageIndicator2 = cOUIPageIndicator2;
                f33 = f33;
            }
            gVar.c = fMax;
            gVar.d = fMax + f42;
            gVar.b();
            f42 += (gVar.c * 2.0f) + f33;
            i10 = 0;
            gVar.f3706f = (-fArr3[0]) + hVar.f3725t;
            gVar.b();
            gVar.a();
            fArr3 = fArr3;
            it2 = it;
            linkedList = linkedList;
            cOUIPageIndicator2 = cOUIPageIndicator2;
            f33 = f33;
        }
        LinkedList linkedList2 = linkedList;
        float f55 = f33;
        COUIPageIndicator2 cOUIPageIndicator3 = cOUIPageIndicator2;
        if (hVar.f3722q < linkedList2.size() - 1) {
            boolean z11 = COUIPageIndicator2.f3659u;
            e2.a.b("COUIPageIndicator2", "updatePath: mCurrentOffset = " + hVar.f3723r + " dots size = " + linkedList2.size(), z11);
            g gVar2 = (g) linkedList2.get(hVar.f3722q);
            g gVar3 = (g) linkedList2.get(hVar.f3722q + 1);
            float f56 = gVar2.d;
            float f57 = gVar2.f3705e;
            float f58 = gVar2.c;
            float f59 = gVar3.d;
            float f60 = gVar3.f3705e;
            float f61 = gVar3.c;
            float f62 = hVar.f3723r;
            if (f62 <= 0.05f) {
                f10 = f62 / 0.05f;
            } else {
                f10 = f62 >= 0.95f ? (1.0f - f62) / 0.05f : 1.0f;
            }
            if (f62 <= 0.05f || f62 > 0.5f) {
                if (f62 <= 0.5f || f62 >= 0.95f) {
                    f11 = 0.0f;
                } else {
                    interpolation = COUIPageIndicator2.f3660v.getInterpolation(((1.0f - f62) - 0.05f) / 0.45f);
                }
                f12 = cOUIPageIndicator3.f3668i;
                if (f11 < f12) {
                    f11 = f12;
                } else {
                    f12 = 0.5f - f12;
                    if (f11 > f12) {
                        f11 = f12;
                    }
                }
                f13 = hVar.f3723r;
                if (f13 <= 0.5f) {
                    f14 = f11 * 2.0f * (f55 + f61 + f58);
                } else {
                    f14 = 0.0f;
                }
                if (f13 > 0.5f) {
                    f15 = f11 * 2.0f * (f55 + f61 + f58);
                } else {
                    f15 = 0.0f;
                }
                float f63 = f56 + f14;
                float f64 = 0.5f - f11;
                float f65 = (f58 * f64 * 2.0f) + f63;
                float f66 = f58 * f58;
                float fSqrt = (float) (((double) f57) - Math.sqrt(f66 - (((((f58 * 2.0f) * f64) * 2.0f) * f58) * f64)));
                float f67 = f59 - f15;
                float f68 = f67 - ((f61 * f64) * 2.0f);
                float f69 = f10;
                float f70 = f15;
                float f71 = f11;
                float fSqrt2 = (float) (((double) f60) - Math.sqrt((f61 * f61) - (((((f61 * 2.0f) * f64) * 2.0f) * f61) * f64)));
                float f72 = (f65 + f68) / 2.0f;
                float f73 = ((f66 - (((f65 - f56) - f14) * ((f72 - f56) - f14))) / (fSqrt - f57)) + f57;
                float fAsin = (float) ((Math.asin(f64 * 2.0f) * 180.0d) / 3.141592653589793d);
                StringBuilder sb2 = new StringBuilder("updatePath: mCurrentOffset = ");
                sb2.append(hVar.f3723r);
                sb2.append(" dots size = ");
                sb2.append(linkedList2.size());
                sb2.append(" startDot = (");
                androidx.view.e.z(sb2, f56, ", ", f57, ", ");
                androidx.view.e.z(sb2, f58, ") endDot = (", f59, ", ");
                androidx.view.e.z(sb2, f60, ", ", f61, ") colorFactor = ");
                androidx.view.e.z(sb2, f69, " moveFactor = ", f71, " mDepartOffset = ");
                androidx.view.e.z(sb2, f14, " mPortOffset = ", f70, ") control1 = (");
                androidx.view.e.z(sb2, f65, ", ", fSqrt, ") control2 = (");
                androidx.view.e.z(sb2, f72, ", ", f73, ") control3 = (");
                androidx.view.e.z(sb2, f68, ", ", fSqrt2, ") snapAngle = ");
                sb2.append(fAsin);
                e2.a.b("COUIPageIndicator2", sb2.toString(), z11);
                Path path = hVar.f3713h;
                path.reset();
                float f74 = f56 - f58;
                float f75 = f59 + f61;
                Path.Direction direction = Path.Direction.CW;
                path.addRect(f74, 0.0f, f75, cOUIPageIndicator3.f3664e, direction);
                Path path2 = hVar.f3709b;
                path2.reset();
                path2.moveTo(f74, 0.0f);
                path2.lineTo(f75, 0.0f);
                float f76 = cOUIPageIndicator3.f3664e;
                path2.lineTo(f75, f76);
                path2.lineTo(f74, f76);
                path2.close();
                Path path3 = hVar.f3716k;
                path3.reset();
                path3.moveTo(f74, f57);
                float f77 = f57 - f58;
                float f78 = f56 + f58;
                float f79 = f58 + f57;
                path3.arcTo(f74, f77, f78, f79, 180.0f, 90.0f, false);
                path3.lineTo(f63, f77);
                float f80 = f74 + f14;
                float f81 = f78 + f14;
                path3.arcTo(f80, f77, f81, f79, 270.0f, fAsin, false);
                path3.quadTo(f72, f73, f68, fSqrt2);
                float f82 = f59 - f61;
                float f83 = f82 - f70;
                float f84 = f60 - f61;
                float f85 = f75 - f70;
                float f86 = f60 + f61;
                path3.arcTo(f83, f84, f85, f86, 270.0f - fAsin, fAsin, false);
                path3.lineTo(f59, f84);
                path3.arcTo(f82, f84, f75, f86, 270.0f, 90.0f, false);
                path3.lineTo(f75, 0.0f);
                path3.lineTo(f74, 0.0f);
                path3.close();
                Path path4 = hVar.f3717l;
                path4.reset();
                path4.moveTo(f75, f60);
                path4.arcTo(f82, f84, f75, f86, 0.0f, 90.0f, false);
                path4.lineTo(f67, f86);
                path4.arcTo(f83, f84, f85, f86, 90.0f, fAsin, false);
                path4.quadTo(f72, (f60 * 2.0f) - f73, f65, (f57 * 2.0f) - fSqrt);
                path4.arcTo(f80, f77, f81, f79, 90.0f - fAsin, fAsin, false);
                path4.lineTo(f56, f79);
                path4.arcTo(f74, f77, f78, f79, 90.0f, 90.0f, false);
                path4.lineTo(f74, f76);
                path4.lineTo(f75, f76);
                path4.close();
                Path.Op op = Path.Op.DIFFERENCE;
                path.op(path3, op);
                path.op(path4, op);
                hVar = this;
                Path path5 = hVar.f3714i;
                path5.reset();
                Path path6 = hVar.f3715j;
                path6.reset();
                path5.addRect(f74, 0.0f, f72 + 0.5f, cOUIPageIndicator3.f3664e, direction);
                path6.addRect(f72, 0.0f, f75, cOUIPageIndicator3.f3664e, direction);
                Path.Op op2 = Path.Op.INTERSECT;
                path5.op(path, op2);
                path6.op(path, op2);
            } else {
                interpolation = COUIPageIndicator2.f3660v.getInterpolation((f62 - 0.05f) / 0.45f);
            }
            f11 = interpolation / 2.0f;
            f12 = cOUIPageIndicator3.f3668i;
            if (f11 < f12) {
                f11 = f12;
            } else {
                f12 = 0.5f - f12;
                if (f11 > f12) {
                    f11 = f12;
                }
            }
            f13 = hVar.f3723r;
            if (f13 <= 0.5f) {
                f14 = f11 * 2.0f * (f55 + f61 + f58);
            } else {
                f14 = 0.0f;
            }
            if (f13 > 0.5f) {
                f15 = f11 * 2.0f * (f55 + f61 + f58);
            } else {
                f15 = 0.0f;
            }
            float f610 = f56 + f14;
            float f611 = 0.5f - f11;
            float f612 = (f58 * f611 * 2.0f) + f610;
            float f613 = f58 * f58;
            float fSqrt3 = (float) (((double) f57) - Math.sqrt(f613 - (((((f58 * 2.0f) * f611) * 2.0f) * f58) * f611)));
            float f614 = f59 - f15;
            float f615 = f614 - ((f61 * f611) * 2.0f);
            float f616 = f10;
            float f710 = f15;
            float f711 = f11;
            float fSqrt4 = (float) (((double) f60) - Math.sqrt((f61 * f61) - (((((f61 * 2.0f) * f611) * 2.0f) * f61) * f611)));
            float f712 = (f612 + f615) / 2.0f;
            float f713 = ((f613 - (((f612 - f56) - f14) * ((f712 - f56) - f14))) / (fSqrt3 - f57)) + f57;
            float fAsin2 = (float) ((Math.asin(f611 * 2.0f) * 180.0d) / 3.141592653589793d);
            StringBuilder sb3 = new StringBuilder("updatePath: mCurrentOffset = ");
            sb3.append(hVar.f3723r);
            sb3.append(" dots size = ");
            sb3.append(linkedList2.size());
            sb3.append(" startDot = (");
            androidx.view.e.z(sb3, f56, ", ", f57, ", ");
            androidx.view.e.z(sb3, f58, ") endDot = (", f59, ", ");
            androidx.view.e.z(sb3, f60, ", ", f61, ") colorFactor = ");
            androidx.view.e.z(sb3, f616, " moveFactor = ", f711, " mDepartOffset = ");
            androidx.view.e.z(sb3, f14, " mPortOffset = ", f710, ") control1 = (");
            androidx.view.e.z(sb3, f612, ", ", fSqrt3, ") control2 = (");
            androidx.view.e.z(sb3, f712, ", ", f713, ") control3 = (");
            androidx.view.e.z(sb3, f615, ", ", fSqrt4, ") snapAngle = ");
            sb3.append(fAsin2);
            e2.a.b("COUIPageIndicator2", sb3.toString(), z11);
            Path path7 = hVar.f3713h;
            path7.reset();
            float f714 = f56 - f58;
            float f715 = f59 + f61;
            Path.Direction direction2 = Path.Direction.CW;
            path7.addRect(f714, 0.0f, f715, cOUIPageIndicator3.f3664e, direction2);
            Path path8 = hVar.f3709b;
            path8.reset();
            path8.moveTo(f714, 0.0f);
            path8.lineTo(f715, 0.0f);
            float f716 = cOUIPageIndicator3.f3664e;
            path8.lineTo(f715, f716);
            path8.lineTo(f714, f716);
            path8.close();
            Path path9 = hVar.f3716k;
            path9.reset();
            path9.moveTo(f714, f57);
            float f717 = f57 - f58;
            float f718 = f56 + f58;
            float f719 = f58 + f57;
            path9.arcTo(f714, f717, f718, f719, 180.0f, 90.0f, false);
            path9.lineTo(f610, f717);
            float f87 = f714 + f14;
            float f88 = f718 + f14;
            path9.arcTo(f87, f717, f88, f719, 270.0f, fAsin2, false);
            path9.quadTo(f712, f713, f615, fSqrt4);
            float f89 = f59 - f61;
            float f810 = f89 - f710;
            float f811 = f60 - f61;
            float f812 = f715 - f710;
            float f813 = f60 + f61;
            path9.arcTo(f810, f811, f812, f813, 270.0f - fAsin2, fAsin2, false);
            path9.lineTo(f59, f811);
            path9.arcTo(f89, f811, f715, f813, 270.0f, 90.0f, false);
            path9.lineTo(f715, 0.0f);
            path9.lineTo(f714, 0.0f);
            path9.close();
            Path path10 = hVar.f3717l;
            path10.reset();
            path10.moveTo(f715, f60);
            path10.arcTo(f89, f811, f715, f813, 0.0f, 90.0f, false);
            path10.lineTo(f614, f813);
            path10.arcTo(f810, f811, f812, f813, 90.0f, fAsin2, false);
            path10.quadTo(f712, (f60 * 2.0f) - f713, f612, (f57 * 2.0f) - fSqrt3);
            path10.arcTo(f87, f717, f88, f719, 90.0f - fAsin2, fAsin2, false);
            path10.lineTo(f56, f719);
            path10.arcTo(f714, f717, f718, f719, 90.0f, 90.0f, false);
            path10.lineTo(f714, f716);
            path10.lineTo(f715, f716);
            path10.close();
            Path.Op op3 = Path.Op.DIFFERENCE;
            path7.op(path9, op3);
            path7.op(path10, op3);
            hVar = this;
            Path path11 = hVar.f3714i;
            path11.reset();
            Path path12 = hVar.f3715j;
            path12.reset();
            path11.addRect(f714, 0.0f, f712 + 0.5f, cOUIPageIndicator3.f3664e, direction2);
            path12.addRect(f712, 0.0f, f715, cOUIPageIndicator3.f3664e, direction2);
            Path.Op op4 = Path.Op.INTERSECT;
            path11.op(path7, op4);
            path12.op(path7, op4);
        }
        hVar.f3720o.invalidate();
    }

    public final void b(boolean z10) {
        if (z10) {
            if (this.f3721p >= 6) {
                this.f3727v = Math.max(0.0f, this.f3727v - 1.0f);
            } else {
                this.f3727v = 0.0f;
            }
        }
        int i9 = this.f3721p;
        float[] fArr = this.f3711f;
        if (i9 < 6) {
            fArr[0] = 5.0f;
        } else {
            fArr[0] = 3.0f;
        }
    }
}
