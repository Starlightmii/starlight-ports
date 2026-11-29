package s4;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Interpolator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f8940b = {0.0f, -1.0f, 0.5f, -0.5f, 0.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f8941c;
    public static final float[] d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x3.b f8942a = new x3.b(0);

    static {
        int[] iArr = {83, 133, 117, 117};
        f8941c = iArr;
        d = new float[iArr.length + 1];
        int i7 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr2 = f8941c;
            if (i7 >= iArr2.length) {
                return;
            }
            i10 += iArr2[i7];
            i7++;
            d[i7] = i10 / 450.0f;
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        int i7 = 1;
        while (true) {
            float[] fArr = d;
            if (i7 >= fArr.length) {
                return 0.0f;
            }
            float f10 = fArr[i7];
            if (f2 <= f10) {
                int i10 = i7 - 1;
                float f11 = fArr[i10];
                float interpolation = this.f8942a.getInterpolation((f2 - f11) / (f10 - f11));
                float[] fArr2 = f8940b;
                return (fArr2[i7] * interpolation) + ((1.0f - interpolation) * fArr2[i10]);
            }
            i7++;
        }
    }
}
