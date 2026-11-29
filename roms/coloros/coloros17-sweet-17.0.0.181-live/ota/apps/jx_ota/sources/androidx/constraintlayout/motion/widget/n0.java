package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s4.a f1028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1029b;
    public final float[] c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1031f;

    public n0() {
        this.c = new float[3];
        this.d = false;
        this.f1031f = Float.NaN;
    }

    public final float a(float f3, long j2, View view, w wVar) {
        float[] fArr = this.c;
        this.f1028a.w(f3, fArr);
        boolean z10 = true;
        float f10 = fArr[1];
        if (f10 == 0.0f) {
            this.d = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f1031f)) {
            String str = this.f1029b;
            HashMap map = (HashMap) wVar.f1113a;
            float f11 = Float.NaN;
            if (map.containsKey(view)) {
                HashMap map2 = (HashMap) map.get(view);
                if (map2.containsKey(str)) {
                    float[] fArr2 = (float[]) map2.get(str);
                    if (fArr2.length > 0) {
                        f11 = fArr2[0];
                    }
                }
            }
            this.f1031f = f11;
            if (Float.isNaN(f11)) {
                this.f1031f = 0.0f;
            }
        }
        float f12 = (float) (((((j2 - this.f1030e) * 1.0E-9d) * ((double) f10)) + ((double) this.f1031f)) % 1.0d);
        this.f1031f = f12;
        String str2 = this.f1029b;
        HashMap map3 = (HashMap) wVar.f1113a;
        if (map3.containsKey(view)) {
            HashMap map4 = (HashMap) map3.get(view);
            if (map4.containsKey(str2)) {
                float[] fArrCopyOf = (float[]) map4.get(str2);
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f12;
                map4.put(str2, fArrCopyOf);
            } else {
                map4.put(str2, new float[]{f12});
                map3.put(view, map4);
            }
        } else {
            HashMap map5 = new HashMap();
            map5.put(str2, new float[]{f12});
            map3.put(view, map5);
        }
        this.f1030e = j2;
        float f13 = fArr[0];
        float fSin = (((float) Math.sin(this.f1031f * 6.2831855f)) * f13) + fArr[2];
        if (f13 == 0.0f && f10 == 0.0f) {
            z10 = false;
        }
        this.d = z10;
        return fSin;
    }

    public abstract boolean b(float f3, long j2, View view, w wVar);

    public void c(int i9) {
        Log.e("SplineSet", "Error no points added to " + this.f1029b);
    }

    public final String toString() {
        String str = this.f1029b;
        new DecimalFormat("##.##");
        return str;
    }
}
