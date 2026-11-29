package s;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o.f f8727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8729c = new ArrayList();

    public final float a(float f2) {
        o.f fVar = this.f8727a;
        pa.e eVar = fVar.f7401g;
        if (eVar != null) {
            eVar.r(fVar.f7402h, f2);
        } else {
            double[] dArr = fVar.f7402h;
            dArr[0] = fVar.f7399e[0];
            dArr[1] = fVar.f7400f[0];
            dArr[2] = fVar.f7397b[0];
        }
        double[] dArr2 = fVar.f7402h;
        return (float) ((fVar.f7396a.p(f2, dArr2[1]) * fVar.f7402h[2]) + dArr2[0]);
    }

    public final float b(float f2) {
        o.f fVar = this.f8727a;
        pa.e eVar = fVar.f7401g;
        double d = 0.0d;
        if (eVar != null) {
            double d2 = f2;
            eVar.u(fVar.f7403i, d2);
            fVar.f7401g.r(fVar.f7402h, d2);
        } else {
            double[] dArr = fVar.f7403i;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
        }
        double d9 = f2;
        double d10 = fVar.f7402h[1];
        t8.a aVar = fVar.f7396a;
        double dP = aVar.p(d9, d10);
        double d11 = fVar.f7402h[1];
        double d12 = fVar.f7403i[1];
        double dN = aVar.n(d9) + d11;
        if (d9 <= 0.0d) {
            d9 = 1.0E-5d;
        } else if (d9 >= 1.0d) {
            d9 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) aVar.f9425c, d9);
        if (iBinarySearch <= 0 && iBinarySearch != 0) {
            int i7 = -iBinarySearch;
            int i10 = i7 - 1;
            float[] fArr = (float[]) aVar.f9424b;
            float f10 = fArr[i10];
            int i11 = i7 - 2;
            float f11 = fArr[i11];
            double[] dArr2 = (double[]) aVar.f9425c;
            double d13 = dArr2[i10];
            double d14 = dArr2[i11];
            double d15 = ((double) (f10 - f11)) / (d13 - d14);
            d = (((double) f11) - (d15 * d14)) + (d9 * d15);
        }
        double dCos = Math.cos(6.283185307179586d * dN) * (d + d12) * 6.283185307179586d;
        double[] dArr3 = fVar.f7403i;
        return (float) ((dCos * fVar.f7402h[2]) + (dP * dArr3[2]) + dArr3[0]);
    }

    public abstract void c(View view, float f2);

    public final void d() {
        int i7;
        ArrayList arrayList = this.f8729c;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new androidx.viewpager2.widget.a(5));
        double[] dArr = new double[size];
        int i10 = 0;
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        o.f fVar = new o.f();
        t8.a aVar = new t8.a(16);
        aVar.f9424b = new float[0];
        aVar.f9425c = new double[0];
        fVar.f7396a = aVar;
        fVar.f7397b = new float[size];
        fVar.f7398c = new double[size];
        fVar.d = new float[size];
        fVar.f7399e = new float[size];
        fVar.f7400f = new float[size];
        float[] fArr = new float[size];
        this.f8727a = fVar;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw okio.a.e(it);
        }
        o.f fVar2 = this.f8727a;
        double[] dArr3 = fVar2.f7398c;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, dArr3.length, 3);
        float[] fArr2 = fVar2.f7397b;
        fVar2.f7402h = new double[fArr2.length + 2];
        fVar2.f7403i = new double[fArr2.length + 2];
        double d = dArr3[0];
        float[] fArr3 = fVar2.d;
        t8.a aVar2 = fVar2.f7396a;
        if (d > 0.0d) {
            aVar2.e(0.0d, fArr3[0]);
        }
        int length = dArr3.length - 1;
        if (dArr3[length] < 1.0d) {
            aVar2.e(1.0d, fArr3[length]);
        }
        for (int i11 = 0; i11 < dArr4.length; i11++) {
            double[] dArr5 = dArr4[i11];
            dArr5[0] = fVar2.f7399e[i11];
            dArr5[1] = fVar2.f7400f[i11];
            dArr5[2] = fArr2[i11];
            aVar2.e(dArr3[i11], fArr3[i11]);
        }
        int i12 = 0;
        double d2 = 0.0d;
        while (true) {
            float[] fArr4 = (float[]) aVar2.f9424b;
            if (i12 >= fArr4.length) {
                break;
            }
            d2 += (double) fArr4[i12];
            i12++;
        }
        int i13 = 1;
        double d9 = 0.0d;
        while (true) {
            float[] fArr5 = (float[]) aVar2.f9424b;
            if (i13 >= fArr5.length) {
                break;
            }
            int i14 = i13 - 1;
            float f2 = (fArr5[i14] + fArr5[i13]) / 2.0f;
            double[] dArr6 = (double[]) aVar2.f9425c;
            d9 = ((dArr6[i13] - dArr6[i14]) * ((double) f2)) + d9;
            i13++;
        }
        int i15 = 0;
        while (true) {
            float[] fArr6 = (float[]) aVar2.f9424b;
            if (i15 >= fArr6.length) {
                break;
            }
            double d10 = d2;
            fArr6[i15] = (float) (((double) fArr6[i15]) * (d10 / d9));
            i15++;
            i10 = i10;
            d2 = d10;
        }
        int i16 = i10;
        ((double[]) aVar2.d)[i16] = 0.0d;
        int i17 = 1;
        while (true) {
            float[] fArr7 = (float[]) aVar2.f9424b;
            if (i17 >= fArr7.length) {
                break;
            }
            int i18 = i17 - 1;
            float f10 = (fArr7[i18] + fArr7[i17]) / 2.0f;
            double[] dArr7 = (double[]) aVar2.f9425c;
            double d11 = dArr7[i17] - dArr7[i18];
            double[] dArr8 = (double[]) aVar2.d;
            dArr8[i17] = (d11 * ((double) f10)) + dArr8[i18];
            i17++;
        }
        if (dArr3.length > 1) {
            i7 = i16;
            fVar2.f7401g = pa.e.i(i7, dArr3, dArr4);
        } else {
            i7 = i16;
            fVar2.f7401g = null;
        }
        pa.e.i(i7, dArr, dArr2);
    }

    public final String toString() {
        String str = this.f8728b;
        new DecimalFormat("##.##");
        Iterator it = this.f8729c.iterator();
        if (it.hasNext()) {
            throw okio.a.e(it);
        }
        return str;
    }
}
