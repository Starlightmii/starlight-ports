package w6;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w[] f10110a = new w[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f10111b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f10112c = new Matrix[4];
    public final PointF d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f10113e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f10114f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f10115g = new w();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f10116h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f10117i = new float[2];
    public final Path j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f10118k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10119l = true;

    public o() {
        for (int i7 = 0; i7 < 4; i7++) {
            this.f10110a[i7] = new w();
            this.f10111b[i7] = new Matrix();
            this.f10112c[i7] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(m mVar, float f2, RectF rectF, n1.c cVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        w[] wVarArr;
        int i7;
        char c5;
        float[] fArr;
        e eVar;
        char c10;
        c cVar2;
        pa.e eVar2;
        path.rewind();
        Path path2 = this.f10113e;
        path2.rewind();
        Path path3 = this.f10114f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i10 = 0;
        while (true) {
            matrixArr = this.f10112c;
            matrixArr2 = this.f10111b;
            wVarArr = this.f10110a;
            c5 = 0;
            fArr = this.f10116h;
            if (i10 >= 4) {
                break;
            }
            if (i10 == 1) {
                cVar2 = mVar.f10104g;
            } else if (i10 != 2) {
                cVar2 = i10 != 3 ? mVar.f10103f : mVar.f10102e;
            } else {
                cVar2 = mVar.f10105h;
            }
            if (i10 == 1) {
                eVar2 = mVar.f10101c;
            } else if (i10 != 2) {
                eVar2 = i10 != 3 ? mVar.f10100b : mVar.f10099a;
            } else {
                eVar2 = mVar.d;
            }
            w wVar = wVarArr[i10];
            eVar2.getClass();
            eVar2.l(wVar, f2, cVar2.a(rectF));
            int i11 = i10 + 1;
            float f10 = i11 * 90;
            matrixArr2[i10].reset();
            PointF pointF = this.d;
            if (i10 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i10 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i10 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i10].setTranslate(pointF.x, pointF.y);
            matrixArr2[i10].preRotate(f10);
            w wVar2 = wVarArr[i10];
            fArr[0] = wVar2.f10137c;
            fArr[1] = wVar2.d;
            matrixArr2[i10].mapPoints(fArr);
            matrixArr[i10].reset();
            matrixArr[i10].setTranslate(fArr[0], fArr[1]);
            matrixArr[i10].preRotate(f10);
            i10 = i11;
        }
        int i12 = 0;
        for (i7 = 4; i12 < i7; i7 = 4) {
            w wVar3 = wVarArr[i12];
            fArr[c5] = wVar3.f10135a;
            fArr[1] = wVar3.f10136b;
            matrixArr2[i12].mapPoints(fArr);
            if (i12 == 0) {
                path.moveTo(fArr[c5], fArr[1]);
            } else {
                path.lineTo(fArr[c5], fArr[1]);
            }
            wVarArr[i12].c(matrixArr2[i12], path);
            if (cVar != null) {
                w wVar4 = wVarArr[i12];
                Matrix matrix = matrixArr2[i12];
                h hVar = (h) cVar.f7222b;
                BitSet bitSet = hVar.d;
                wVar4.getClass();
                bitSet.set(i12, (boolean) c5);
                wVar4.b(wVar4.f10139f);
                hVar.f10066b[i12] = new p(new ArrayList(wVar4.f10141h), new Matrix(matrix));
            }
            int i13 = i12 + 1;
            int i14 = i13 % 4;
            w wVar5 = wVarArr[i12];
            fArr[0] = wVar5.f10137c;
            fArr[1] = wVar5.d;
            matrixArr2[i12].mapPoints(fArr);
            w wVar6 = wVarArr[i14];
            float f11 = wVar6.f10135a;
            float[] fArr2 = this.f10117i;
            fArr2[0] = f11;
            fArr2[1] = wVar6.f10136b;
            matrixArr2[i14].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr2;
            w[] wVarArr2 = wVarArr;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            w wVar7 = wVarArr2[i12];
            fArr[0] = wVar7.f10137c;
            fArr[1] = wVar7.d;
            matrixArr3[i12].mapPoints(fArr);
            float fAbs = (i12 == 1 || i12 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            w wVar8 = this.f10115g;
            wVar8.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i12 == 1) {
                eVar = mVar.f10107k;
            } else if (i12 != 2) {
                eVar = i12 != 3 ? mVar.j : mVar.f10106i;
            } else {
                eVar = mVar.f10108l;
            }
            eVar.w(fMax, fAbs, f2, wVar8);
            Path path4 = this.j;
            path4.reset();
            wVar8.c(matrixArr[i12], path4);
            if (this.f10119l && (eVar.t() || b(path4, i12) || b(path4, i14))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = wVar8.f10135a;
                fArr[1] = wVar8.f10136b;
                matrixArr[i12].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                wVar8.c(matrixArr[i12], path2);
            } else {
                wVar8.c(matrixArr[i12], path);
            }
            if (cVar != null) {
                Matrix matrix2 = matrixArr[i12];
                h hVar2 = (h) cVar.f7222b;
                c10 = 0;
                hVar2.d.set(i12 + 4, false);
                wVar8.b(wVar8.f10139f);
                hVar2.f10067c[i12] = new p(new ArrayList(wVar8.f10141h), new Matrix(matrix2));
            } else {
                c10 = 0;
            }
            i12 = i13;
            c5 = c10;
            wVarArr = wVarArr2;
            matrixArr2 = matrixArr3;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i7) {
        Path path2 = this.f10118k;
        path2.reset();
        this.f10110a[i7].c(this.f10111b[i7], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
