package a2;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Interpolator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f112b = {0.0f, -1.0f, 0.5f, -0.5f, 0.0f};
    public static final int[] c;
    public static final float[] d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.coui.appcompat.animation.b f113a = new com.coui.appcompat.animation.b(0);

    static {
        int[] iArr = {83, 133, 117, 117};
        c = iArr;
        d = new float[iArr.length + 1];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr2 = c;
            if (i9 >= iArr2.length) {
                return;
            }
            i10 += iArr2[i9];
            i9++;
            d[i9] = i10 / 450.0f;
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        int i9 = 1;
        while (true) {
            float[] fArr = d;
            if (i9 >= fArr.length) {
                return 0.0f;
            }
            float f10 = fArr[i9];
            if (f3 <= f10) {
                int i10 = i9 - 1;
                float f11 = fArr[i10];
                float interpolation = this.f113a.getInterpolation((f3 - f11) / (f10 - f11));
                float[] fArr2 = f112b;
                return (fArr2[i9] * interpolation) + ((1.0f - interpolation) * fArr2[i10]);
            }
            i9++;
        }
    }
}
