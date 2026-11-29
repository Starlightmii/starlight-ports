package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f1117t = {"position", "x", "y", Fields.WIDTH_FIELD, Fields.HEIGHT_FIELD, "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l.e f1118a;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1123h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1119b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1124i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1125j = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LinkedHashMap f1126p = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public double[] f1127r = new double[18];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double[] f1128s = new double[18];

    public static boolean b(float f3, float f10) {
        if (Float.isNaN(f3) || Float.isNaN(f10)) {
            return Float.isNaN(f3) != Float.isNaN(f10);
        }
        return Math.abs(f3 - f10) > 1.0E-6f;
    }

    public static void d(float f3, float f10, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            float f15 = (float) dArr[i9];
            double d = dArr2[i9];
            int i10 = iArr[i9];
            if (i10 == 1) {
                f11 = f15;
            } else if (i10 == 2) {
                f13 = f15;
            } else if (i10 == 3) {
                f12 = f15;
            } else if (i10 == 4) {
                f14 = f15;
            }
        }
        float f16 = f11 - ((0.0f * f12) / 2.0f);
        float f17 = f13 - ((0.0f * f14) / 2.0f);
        fArr[0] = (((f12 * 1.0f) + f16) * f3) + ((1.0f - f3) * f16) + 0.0f;
        fArr[1] = (((f14 * 1.0f) + f17) * f10) + ((1.0f - f10) * f17) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.j jVar) {
        this.f1118a = l.e.c(jVar.c.c);
        androidx.constraintlayout.widget.l lVar = jVar.c;
        this.f1125j = lVar.d;
        this.f1124i = lVar.f1293g;
        this.f1119b = lVar.f1291e;
        float f3 = jVar.f1252b.f1296e;
        for (String str : jVar.f1254f.keySet()) {
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) jVar.f1254f.get(str);
            if (bVar.f1231b != ConstraintAttribute$AttributeType.STRING_TYPE) {
                this.f1126p.put(str, bVar);
            }
        }
    }

    public final void c(int[] iArr, double[] dArr, float[] fArr, int i9) {
        float f3 = this.f1120e;
        float f10 = this.f1121f;
        float f11 = this.f1122g;
        float f12 = this.f1123h;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f13 = (float) dArr[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f3 = f13;
            } else if (i11 == 2) {
                f10 = f13;
            } else if (i11 == 3) {
                f11 = f13;
            } else if (i11 == 4) {
                f12 = f13;
            }
        }
        fArr[i9] = (f11 / 2.0f) + f3 + 0.0f;
        fArr[i9 + 1] = (f12 / 2.0f) + f10 + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.d, ((z) obj).d);
    }
}
