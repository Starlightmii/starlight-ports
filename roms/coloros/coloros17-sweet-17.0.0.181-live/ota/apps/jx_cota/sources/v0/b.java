package v0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f9710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9711b;

    public b(float[] fArr) {
        this.f9710a = fArr;
        this.f9711b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f9710a;
        int iMin = Math.min((int) ((fArr.length - 1) * f2), fArr.length - 2);
        float f10 = this.f9711b;
        float f11 = (f2 - (iMin * f10)) / f10;
        float f12 = fArr[iMin];
        return okio.a.c(fArr[iMin + 1], f12, f11, f12);
    }
}
