package com.oplus.systemui.plugins.r8;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import com.coui.appcompat.indicator.COUIPageIndicator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class C4 {
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final COUIPageIndicator o;
    public int p;
    public int q;
    public float r;
    public final float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public final /* synthetic */ COUIPageIndicator y;
    public final LinkedList a = new LinkedList();
    public final Path b = new Path();
    public final RectF c = new RectF();
    public final float[] d = new float[2];
    public final Path h = new Path();
    public final Path i = new Path();
    public final Path j = new Path();
    public final Path k = new Path();
    public final Path l = new Path();
    public final Matrix m = new Matrix();
    public final Matrix n = new Matrix();

    public C4(COUIPageIndicator cOUIPageIndicator, COUIPageIndicator cOUIPageIndicator2) {
        this.y = cOUIPageIndicator;
        new B4("currentPosition", 0);
        this.p = 0;
        this.t = 0.0f;
        this.u = 0.0f;
        this.w = false;
        this.o = cOUIPageIndicator2;
        this.e = new float[]{0.0f, f, f, f - ((9.0f - fArr[2]) / 2.0f)};
        float[] fArr = {3.0f, 5.0f, 7.0f, 9.0f};
        this.f = fArr;
        this.g = new float[]{cOUIPageIndicator.f / 2.0f, cOUIPageIndicator.g / 2.0f, cOUIPageIndicator.h / 2.0f, 0.0f};
        float f = 0.0f - ((5.0f - fArr[0]) / 2.0f);
        float f2 = f - ((7.0f - fArr[1]) / 2.0f);
        this.v = 0.0f;
        this.s = cOUIPageIndicator.i * 2.0f;
        Math.sqrt(1500.0d);
        Math.sqrt(1500.0f);
        new ArrayList();
        new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x03df A[PHI: r14
      0x03df: PHI (r14v19 float) = (r14v5 float), (r14v6 float) binds: [B:112:0x03dd, B:115:0x03e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:119:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:120:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:123:0x0404  */
    /* JADX WARN: Code duplicated, block: B:124:0x040a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    public final void a(float f, int i) {
        int i2;
        float f2;
        float f3;
        float interpolation;
        float f4;
        float f5;
        float f6;
        float f7;
        float[] fArr;
        float fMax;
        float f8 = i + f;
        boolean z = true;
        if (f8 > this.p - 1 || i < 0) {
            Log.e("COUIPageIndicator", "Illegal current position");
            return;
        }
        float f9 = this.q + this.r;
        this.q = i;
        this.r = f;
        float[] fArr2 = this.e;
        float f10 = fArr2[0];
        float[] fArr3 = this.f;
        float f11 = fArr3[0] + f10;
        float f12 = this.v;
        float f13 = f11 + f12;
        if (f8 > f13) {
            this.w = true;
        } else if (f8 < f10 + f12) {
            this.w = false;
        }
        if (f8 <= f13) {
            double d = f8;
            if (d <= Math.floor(f12) + ((double) f11) || f8 >= fArr2[0] + fArr3[0] + this.v) {
                float f14 = fArr2[0];
                float f15 = this.v;
                float f16 = f14 + f15;
                if (f8 < f16) {
                    float f17 = f8 - fArr2[0];
                    float f18 = this.v;
                    this.v = (f17 - f18) + f18;
                } else if (f8 > f16) {
                    if (d < Math.ceil(f15) + ((double) f14)) {
                        float f19 = f8 - fArr2[0];
                        float f110 = this.v;
                        this.v = (f19 - f110) + f110;
                    }
                }
            } else {
                float f20 = (f8 - fArr2[0]) - fArr3[0];
                float f21 = this.v;
                this.v = (f20 - f21) + f21;
            }
        } else {
            float f22 = (f8 - fArr2[0]) - fArr3[0];
            float f23 = this.v;
            this.v = (f22 - f23) + f23;
        }
        if (f9 > f8) {
            if (f9 >= Math.floor(this.v) + ((double) (fArr2[0] + fArr3[0]))) {
                if (f8 <= Math.floor(this.v) + ((double) (fArr2[0] + fArr3[0]))) {
                    this.v = (float) Math.floor(this.v);
                } else if (f9 < f8) {
                    if (f9 <= Math.ceil(this.v) + ((double) fArr2[0])) {
                        if (f8 >= Math.ceil(this.v) + ((double) fArr2[0])) {
                            this.v = (float) Math.ceil(this.v);
                        }
                    }
                }
            } else if (f9 < f8) {
                if (f9 <= Math.ceil(this.v) + ((double) fArr2[0])) {
                    if (f8 >= Math.ceil(this.v) + ((double) fArr2[0])) {
                        this.v = (float) Math.ceil(this.v);
                    }
                }
            }
        } else if (f9 < f8) {
            if (f9 <= Math.ceil(this.v) + ((double) fArr2[0])) {
                if (f8 >= Math.ceil(this.v) + ((double) fArr2[0])) {
                    this.v = (float) Math.ceil(this.v);
                }
            }
        }
        float f24 = 1.0f;
        this.u = Math.min(this.p - 6, Math.max(0.0f, this.v - 1.0f));
        int i3 = this.p;
        if (i3 < 6) {
            this.u = 0.0f;
        }
        float f25 = this.u;
        float f26 = this.s;
        float f27 = f25 * f26;
        float[] fArr4 = this.d;
        fArr4[0] = f27;
        COUIPageIndicator cOUIPageIndicator = this.y;
        float[] fArr5 = this.g;
        float f28 = 2.0f;
        if (i3 < 6) {
            fArr4[1] = ((cOUIPageIndicator.f + f26) * i3) + f27;
            i2 = 0;
        } else {
            if (f25 >= 1.0f && f25 <= i3 - 6) {
                fArr4[1] = (fArr5[1] * 2.0f * 2.0f) + (fArr5[0] * 2.0f * 4.0f) + (f26 * 6.0f) + f27;
                i2 = 0;
            } else if (f25 < 1.0f) {
                float f29 = (fArr5[0] * 4.0f * 2.0f) + (f26 * 6.0f);
                float f30 = fArr5[1] * 2.0f;
                i2 = 0;
                float f31 = (fArr5[2] * 2.0f) + f30 + f29;
                fArr4[1] = com.heytap.log.a.a((f30 * 2.0f) + f29, f31, f25, f27 + f31);
            } else {
                i2 = 0;
                if (f25 > i3 - 6) {
                    float f32 = (fArr5[0] * 4.0f * 2.0f) + (f26 * 6.0f);
                    float f33 = fArr5[1] * 2.0f;
                    float f34 = (fArr5[2] * 2.0f) + f33 + f32;
                    float f35 = (f33 * 2.0f) + f32;
                    fArr4[1] = (((f25 - i3) + 6.0f) * (f34 - f35)) + f27 + f35;
                }
            }
            this.t = (((cOUIPageIndicator.f + f26) * 6.0f) - (((fArr5[1] * 2.0f) * 2.0f) + (((fArr5[i2] * 4.0f) * 2.0f) + (6.0f * f26)))) / 2.0f;
        }
        AbstractC0586u4.b("setCurrentPosition: mVisibleRectOffset = " + this.u, COUIPageIndicator.p);
        float f36 = f26 / 2.0f;
        LinkedList linkedList = this.a;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            A4 a4 = (A4) it.next();
            int iIndexOf = linkedList.indexOf(a4);
            boolean z2 = z;
            float f37 = f24;
            float f38 = iIndexOf - this.v;
            int i4 = i2;
            float f39 = f28;
            while (true) {
                if (i4 >= fArr2.length) {
                    fArr = fArr2;
                    f36 = f36;
                    it = it;
                    fMax = 0.0f;
                    break;
                }
                float f40 = fArr2[i4];
                if (f38 >= f40) {
                    float f41 = f40 + fArr3[i4];
                    if (f38 <= f41) {
                        if (i4 != 0) {
                            float f42 = fArr2[i2];
                            if (f38 >= f42) {
                                fArr = fArr2;
                                if (f38 <= f42 + fArr3[i2]) {
                                    f36 = f36;
                                    fMax = 0.0f;
                                } else if (this.w) {
                                    int i5 = i4 - 1;
                                    float f43 = fArr5[i5];
                                    float f44 = fArr5[i4];
                                    fMax = Math.min(f43, ((COUIPageIndicator.q.getInterpolation(f41 - f38) * ((f43 - f44) * f39)) / (((fArr[i4] + fArr3[i4]) - fArr[i5]) - fArr3[i5])) + f44);
                                } else {
                                    f36 = f36;
                                    float f45 = fArr5[i4];
                                    int i6 = i4 - 1;
                                    float f46 = fArr5[i6];
                                    fMax = Math.max(f45, f46 - ((f37 - (COUIPageIndicator.q.getInterpolation(f41 - f38) / (((fArr[i4] + fArr3[i4]) - fArr[i6]) - fArr3[i6]))) * ((f46 - f45) * f39)));
                                }
                            } else if (this.w) {
                                float f47 = fArr5[i4];
                                int i7 = i4 - 1;
                                float f48 = fArr5[i7];
                                fArr = fArr2;
                                fMax = Math.max(f47, f48 - ((f37 - (COUIPageIndicator.q.getInterpolation(f38 - f40) / (fArr[i7] - fArr[i4]))) * ((f48 - f47) * f39)));
                            } else {
                                fArr = fArr2;
                                int i8 = i4 - 1;
                                float f49 = fArr5[i8];
                                float f50 = fArr5[i4];
                                fMax = Math.min(f49, ((COUIPageIndicator.q.getInterpolation(f38 - f40) * ((f49 - f50) * f39)) / (fArr[i8] - fArr[i4])) + f50);
                            }
                            boolean z3 = COUIPageIndicator.p;
                            StringBuilder sbL = AbstractC0517rj.l(iIndexOf, "index, mMaskOffset = ", " ");
                            sbL.append(this.v);
                            sbL.append(" level = ");
                            sbL.append(i4);
                            sbL.append(" dot position = ");
                            com.heytap.log.a.w(sbL, f38, " size = ", fMax, " moving to end = ");
                            sbL.append(this.w);
                            AbstractC0586u4.b(sbL.toString(), z3);
                            break;
                        }
                        fMax = fArr5[i4];
                        fArr = fArr2;
                        boolean z4 = COUIPageIndicator.p;
                        StringBuilder sbL2 = AbstractC0517rj.l(iIndexOf, "index, mMaskOffset = ", " ");
                        sbL2.append(this.v);
                        sbL2.append(" level = ");
                        sbL2.append(i4);
                        sbL2.append(" dot position = ");
                        com.heytap.log.a.w(sbL2, f38, " size = ", fMax, " moving to end = ");
                        sbL2.append(this.w);
                        AbstractC0586u4.b(sbL2.toString(), z4);
                        break;
                        break;
                    }
                }
                i4++;
                it = it;
                fArr2 = fArr2;
                f36 = f36;
            }
            a4.c = fMax;
            a4.d = f36 + fMax;
            a4.b();
            f36 = (a4.c * f39) + f26 + f36;
            a4.f = (-fArr4[i2]) + this.t;
            a4.b();
            a4.a();
            f24 = f37;
            z = z2;
            f28 = f39;
            it = it;
            fArr2 = fArr;
        }
        float f51 = f24;
        float f52 = f28;
        if (this.q < linkedList.size() - 1) {
            boolean z5 = COUIPageIndicator.p;
            AbstractC0586u4.b("updatePath: mCurrentOffset = " + this.r + " dots size = " + linkedList.size(), z5);
            A4 a5 = (A4) linkedList.get(this.q);
            A4 a6 = (A4) linkedList.get(this.q + 1);
            float f53 = a5.d;
            float f54 = a5.e;
            float f55 = a5.c;
            float f56 = a6.d;
            float f57 = a6.e;
            float f58 = a6.c;
            float f59 = this.r;
            if (f59 <= 0.05f) {
                f2 = f59 / 0.05f;
            } else {
                f2 = f59 >= 0.95f ? (f51 - f59) / 0.05f : f51;
            }
            if (f59 <= 0.05f || f59 > 0.5f) {
                if (f59 <= 0.5f || f59 >= 0.95f) {
                    f3 = 0.0f;
                } else {
                    interpolation = COUIPageIndicator.q.getInterpolation(((f51 - f59) - 0.05f) / 0.45f);
                }
                f4 = cOUIPageIndicator.j;
                if (f3 < f4) {
                    f3 = f4;
                } else {
                    f4 = 0.5f - f4;
                    if (f3 > f4) {
                        f3 = f4;
                    }
                }
                f5 = this.r;
                if (f5 <= 0.5f) {
                    f6 = f3 * f52 * (f26 + f58 + f55);
                } else {
                    f6 = 0.0f;
                }
                if (f5 > 0.5f) {
                    f7 = (f26 + f58 + f55) * f3 * f52;
                } else {
                    f7 = 0.0f;
                }
                float f60 = f53 + f6;
                float f61 = 0.5f - f3;
                float f62 = (f55 * f61 * f52) + f60;
                float f63 = f55 * f55;
                float fSqrt = (float) (((double) f54) - Math.sqrt(f63 - (((((f55 * f52) * f61) * f52) * f55) * f61)));
                float f64 = f56 - f7;
                float f65 = f64 - ((f58 * f61) * f52);
                float fSqrt2 = (float) (((double) f57) - Math.sqrt((f58 * f58) - (((((f58 * f52) * f61) * f52) * f58) * f61)));
                float f66 = (f62 + f65) / f52;
                float f67 = ((f63 - (((f62 - f53) - f6) * ((f66 - f53) - f6))) / (fSqrt - f54)) + f54;
                float fAsin = (float) ((Math.asin(f61 * f52) * 180.0d) / 3.141592653589793d);
                StringBuilder sb = new StringBuilder("updatePath: mCurrentOffset = ");
                sb.append(this.r);
                sb.append(" dots size = ");
                sb.append(linkedList.size());
                sb.append(" startDot = (");
                com.heytap.log.a.w(sb, f53, ", ", f54, ", ");
                com.heytap.log.a.w(sb, f55, ") endDot = (", f56, ", ");
                com.heytap.log.a.w(sb, f57, ", ", f58, ") colorFactor = ");
                com.heytap.log.a.w(sb, f2, " moveFactor = ", f3, " mDepartOffset = ");
                com.heytap.log.a.w(sb, f6, " mPortOffset = ", f7, ") control1 = (");
                com.heytap.log.a.w(sb, f62, ", ", fSqrt, ") control2 = (");
                com.heytap.log.a.w(sb, f66, ", ", f67, ") control3 = (");
                float f68 = f6;
                com.heytap.log.a.w(sb, f65, ", ", fSqrt2, ") snapAngle = ");
                sb.append(fAsin);
                AbstractC0586u4.b(sb.toString(), z5);
                Path path = this.h;
                path.reset();
                float f69 = f53 - f55;
                float f70 = f56 + f58;
                Path.Direction direction = Path.Direction.CW;
                path.addRect(f69, 0.0f, f70, cOUIPageIndicator.f, direction);
                float f71 = f7;
                Path path2 = this.b;
                path2.reset();
                path2.moveTo(f69, 0.0f);
                path2.lineTo(f70, 0.0f);
                float f72 = cOUIPageIndicator.f;
                path2.lineTo(f70, f72);
                path2.lineTo(f69, f72);
                path2.close();
                Path path3 = this.k;
                path3.reset();
                path3.moveTo(f69, f54);
                float f73 = f54 - f55;
                float f74 = f53 + f55;
                float f75 = f54 + f55;
                path3.arcTo(f69, f73, f74, f75, 180.0f, 90.0f, false);
                path3.lineTo(f60, f73);
                float f76 = f69 + f68;
                float f77 = f74 + f68;
                path3.arcTo(f76, f73, f77, f75, 270.0f, fAsin, false);
                path3.quadTo(f66, f67, f65, fSqrt2);
                float f78 = f56 - f58;
                float f79 = f78 - f71;
                float f80 = f57 - f58;
                float f81 = f70 - f71;
                float f82 = f57 + f58;
                path3.arcTo(f79, f80, f81, f82, 270.0f - fAsin, fAsin, false);
                path3.lineTo(f56, f80);
                path3.arcTo(f78, f80, f70, f82, 270.0f, 90.0f, false);
                path3.lineTo(f70, 0.0f);
                path3.lineTo(f69, 0.0f);
                path3.close();
                Path path4 = this.l;
                path4.reset();
                path4.moveTo(f70, f57);
                path4.arcTo(f78, f80, f70, f82, 0.0f, 90.0f, false);
                path4.lineTo(f64, f82);
                path4.arcTo(f79, f80, f81, f82, 90.0f, fAsin, false);
                path4.quadTo(f66, (f57 * f52) - f67, f62, (f54 * f52) - fSqrt);
                path4.arcTo(f76, f73, f77, f75, 90.0f - fAsin, fAsin, false);
                path4.lineTo(f53, f75);
                path4.arcTo(f69, f73, f74, f75, 90.0f, 90.0f, false);
                path4.lineTo(f69, f72);
                path4.lineTo(f70, f72);
                path4.close();
                Path.Op op = Path.Op.DIFFERENCE;
                path.op(path3, op);
                path.op(path4, op);
                Path path5 = this.i;
                path5.reset();
                Path path6 = this.j;
                path6.reset();
                path5.addRect(f69, 0.0f, f66 + 0.5f, cOUIPageIndicator.f, direction);
                path6.addRect(f66, 0.0f, f70, cOUIPageIndicator.f, direction);
                Path.Op op2 = Path.Op.INTERSECT;
                path5.op(path, op2);
                path6.op(path, op2);
            } else {
                interpolation = COUIPageIndicator.q.getInterpolation((f59 - 0.05f) / 0.45f);
            }
            f3 = interpolation / f52;
            f4 = cOUIPageIndicator.j;
            if (f3 < f4) {
                f3 = f4;
            } else {
                f4 = 0.5f - f4;
                if (f3 > f4) {
                    f3 = f4;
                }
            }
            f5 = this.r;
            if (f5 <= 0.5f) {
                f6 = f3 * f52 * (f26 + f58 + f55);
            } else {
                f6 = 0.0f;
            }
            if (f5 > 0.5f) {
                f7 = (f26 + f58 + f55) * f3 * f52;
            } else {
                f7 = 0.0f;
            }
            float f610 = f53 + f6;
            float f611 = 0.5f - f3;
            float f612 = (f55 * f611 * f52) + f610;
            float f613 = f55 * f55;
            float fSqrt3 = (float) (((double) f54) - Math.sqrt(f613 - (((((f55 * f52) * f611) * f52) * f55) * f611)));
            float f614 = f56 - f7;
            float f615 = f614 - ((f58 * f611) * f52);
            float fSqrt4 = (float) (((double) f57) - Math.sqrt((f58 * f58) - (((((f58 * f52) * f611) * f52) * f58) * f611)));
            float f616 = (f612 + f615) / f52;
            float f617 = ((f613 - (((f612 - f53) - f6) * ((f616 - f53) - f6))) / (fSqrt3 - f54)) + f54;
            float fAsin2 = (float) ((Math.asin(f611 * f52) * 180.0d) / 3.141592653589793d);
            StringBuilder sb2 = new StringBuilder("updatePath: mCurrentOffset = ");
            sb2.append(this.r);
            sb2.append(" dots size = ");
            sb2.append(linkedList.size());
            sb2.append(" startDot = (");
            com.heytap.log.a.w(sb2, f53, ", ", f54, ", ");
            com.heytap.log.a.w(sb2, f55, ") endDot = (", f56, ", ");
            com.heytap.log.a.w(sb2, f57, ", ", f58, ") colorFactor = ");
            com.heytap.log.a.w(sb2, f2, " moveFactor = ", f3, " mDepartOffset = ");
            com.heytap.log.a.w(sb2, f6, " mPortOffset = ", f7, ") control1 = (");
            com.heytap.log.a.w(sb2, f612, ", ", fSqrt3, ") control2 = (");
            com.heytap.log.a.w(sb2, f616, ", ", f617, ") control3 = (");
            float f618 = f6;
            com.heytap.log.a.w(sb2, f615, ", ", fSqrt4, ") snapAngle = ");
            sb2.append(fAsin2);
            AbstractC0586u4.b(sb2.toString(), z5);
            Path path7 = this.h;
            path7.reset();
            float f619 = f53 - f55;
            float f710 = f56 + f58;
            Path.Direction direction2 = Path.Direction.CW;
            path7.addRect(f619, 0.0f, f710, cOUIPageIndicator.f, direction2);
            float f711 = f7;
            Path path8 = this.b;
            path8.reset();
            path8.moveTo(f619, 0.0f);
            path8.lineTo(f710, 0.0f);
            float f712 = cOUIPageIndicator.f;
            path8.lineTo(f710, f712);
            path8.lineTo(f619, f712);
            path8.close();
            Path path9 = this.k;
            path9.reset();
            path9.moveTo(f619, f54);
            float f713 = f54 - f55;
            float f714 = f53 + f55;
            float f715 = f54 + f55;
            path9.arcTo(f619, f713, f714, f715, 180.0f, 90.0f, false);
            path9.lineTo(f610, f713);
            float f716 = f619 + f618;
            float f717 = f714 + f618;
            path9.arcTo(f716, f713, f717, f715, 270.0f, fAsin2, false);
            path9.quadTo(f616, f617, f615, fSqrt4);
            float f718 = f56 - f58;
            float f719 = f718 - f711;
            float f83 = f57 - f58;
            float f84 = f710 - f711;
            float f85 = f57 + f58;
            path9.arcTo(f719, f83, f84, f85, 270.0f - fAsin2, fAsin2, false);
            path9.lineTo(f56, f83);
            path9.arcTo(f718, f83, f710, f85, 270.0f, 90.0f, false);
            path9.lineTo(f710, 0.0f);
            path9.lineTo(f619, 0.0f);
            path9.close();
            Path path10 = this.l;
            path10.reset();
            path10.moveTo(f710, f57);
            path10.arcTo(f718, f83, f710, f85, 0.0f, 90.0f, false);
            path10.lineTo(f614, f85);
            path10.arcTo(f719, f83, f84, f85, 90.0f, fAsin2, false);
            path10.quadTo(f616, (f57 * f52) - f617, f612, (f54 * f52) - fSqrt3);
            path10.arcTo(f716, f713, f717, f715, 90.0f - fAsin2, fAsin2, false);
            path10.lineTo(f53, f715);
            path10.arcTo(f619, f713, f714, f715, 90.0f, 90.0f, false);
            path10.lineTo(f619, f712);
            path10.lineTo(f710, f712);
            path10.close();
            Path.Op op3 = Path.Op.DIFFERENCE;
            path7.op(path9, op3);
            path7.op(path10, op3);
            Path path11 = this.i;
            path11.reset();
            Path path12 = this.j;
            path12.reset();
            path11.addRect(f619, 0.0f, f616 + 0.5f, cOUIPageIndicator.f, direction2);
            path12.addRect(f616, 0.0f, f710, cOUIPageIndicator.f, direction2);
            Path.Op op4 = Path.Op.INTERSECT;
            path11.op(path7, op4);
            path12.op(path7, op4);
        }
        this.o.invalidate();
    }

    public final void b(boolean z) {
        if (z) {
            if (this.p >= 6) {
                this.v = Math.max(0.0f, this.v - 1.0f);
            } else {
                this.v = 0.0f;
            }
        }
        int i = this.p;
        float[] fArr = this.f;
        if (i < 6) {
            fArr[0] = 5.0f;
        } else {
            fArr[0] = 3.0f;
        }
    }
}
