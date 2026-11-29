package s;

import android.view.View;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pa.e f8744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f8746c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8748f;

    public p() {
        this.f8746c = new float[3];
        this.d = false;
        this.f8748f = Float.NaN;
    }

    public final float a(float f2, long j, View view, o.e eVar) {
        float[] fArr = this.f8746c;
        this.f8744a.q(f2, fArr);
        boolean z10 = true;
        float f10 = fArr[1];
        if (f10 == 0.0f) {
            this.d = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f8748f)) {
            float fC = eVar.c(view, this.f8745b);
            this.f8748f = fC;
            if (Float.isNaN(fC)) {
                this.f8748f = 0.0f;
            }
        }
        float f11 = (float) (((((j - this.f8747e) * 1.0E-9d) * ((double) f10)) + ((double) this.f8748f)) % 1.0d);
        this.f8748f = f11;
        String str = this.f8745b;
        HashMap map = (HashMap) eVar.f7395b;
        if (map.containsKey(view)) {
            HashMap map2 = (HashMap) map.get(view);
            if (map2 == null) {
                map2 = new HashMap();
            }
            if (map2.containsKey(str)) {
                float[] fArrCopyOf = (float[]) map2.get(str);
                if (fArrCopyOf == null) {
                    fArrCopyOf = new float[0];
                }
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f11;
                map2.put(str, fArrCopyOf);
            } else {
                map2.put(str, new float[]{f11});
                map.put(view, map2);
            }
        } else {
            HashMap map3 = new HashMap();
            map3.put(str, new float[]{f11});
            map.put(view, map3);
        }
        this.f8747e = j;
        float f12 = fArr[0];
        float fSin = (((float) Math.sin(this.f8748f * 6.2831855f)) * f12) + fArr[2];
        if (f12 == 0.0f && f10 == 0.0f) {
            z10 = false;
        }
        this.d = z10;
        return fSin;
    }

    public abstract boolean b(float f2, long j, View view, o.e eVar);

    public void c(int i7) {
        System.err.println("Error no points added to " + this.f8745b);
    }

    public final String toString() {
        String str = this.f8745b;
        new DecimalFormat("##.##");
        return str;
    }
}
