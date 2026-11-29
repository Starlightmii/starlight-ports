package androidx.constraintlayout.motion.widget;

import android.view.View;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f1018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1019b;
    public final ArrayList c = new ArrayList();

    public final float a(float f3) {
        g gVar = this.f1018a;
        s4.a aVar = (s4.a) gVar.f1013h;
        if (aVar != null) {
            aVar.v(f3, (double[]) gVar.f1011f);
        } else {
            double[] dArr = (double[]) gVar.f1011f;
            dArr[0] = ((float[]) gVar.d)[0];
            dArr[1] = ((float[]) gVar.f1009b)[0];
        }
        return (float) ((((ta.d) gVar.f1008a).h(f3) * ((double[]) gVar.f1011f)[1]) + ((double[]) gVar.f1011f)[0]);
    }

    public final float b(float f3) {
        double d;
        g gVar = this.f1018a;
        s4.a aVar = (s4.a) gVar.f1013h;
        if (aVar != null) {
            double d10 = f3;
            aVar.y(d10, (double[]) gVar.f1012g);
            ((s4.a) gVar.f1013h).v(d10, (double[]) gVar.f1011f);
        } else {
            double[] dArr = (double[]) gVar.f1012g;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d11 = f3;
        ta.d dVar = (ta.d) gVar.f1008a;
        double dH = dVar.h(d11);
        dVar.getClass();
        double d12 = 0.0d;
        if (d11 <= 0.0d) {
            d = 1.0E-5d;
        } else {
            d = d11 >= 1.0d ? 0.999999d : d11;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) dVar.c, d);
        if (iBinarySearch <= 0 && iBinarySearch != 0) {
            int i9 = -iBinarySearch;
            int i10 = i9 - 1;
            float[] fArr = (float[]) dVar.f13188b;
            float f10 = fArr[i10];
            int i11 = i9 - 2;
            float f11 = fArr[i11];
            double[] dArr2 = (double[]) dVar.c;
            double d13 = dArr2[i10];
            double d14 = dArr2[i11];
            double d15 = ((double) (f10 - f11)) / (d13 - d14);
            d12 = (((double) f11) - (d15 * d14)) + (d * d15);
        }
        double dCos = Math.cos(dVar.f(d11) * 6.283185307179586d);
        double[] dArr3 = (double[]) gVar.f1012g;
        return (float) ((dCos * d12 * 6.283185307179586d * ((double[]) gVar.f1011f)[1]) + (dH * dArr3[1]) + dArr3[0]);
    }

    public abstract void c(View view, float f3);

    public final String toString() {
        String str = this.f1019b;
        new DecimalFormat("##.##");
        Iterator it = this.c.iterator();
        if (!it.hasNext()) {
            return str;
        }
        androidx.view.e.y(it.next());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("[0 , ");
        throw null;
    }
}
