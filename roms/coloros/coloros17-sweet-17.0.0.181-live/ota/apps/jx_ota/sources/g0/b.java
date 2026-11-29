package g0;

import android.view.animation.Interpolator;
import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f9017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9018b;

    public b(float[] fArr) {
        this.f9017a = fArr;
        this.f9018b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        if (f3 >= 1.0f) {
            return 1.0f;
        }
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f9017a;
        int iMin = Math.min((int) ((fArr.length - 1) * f3), fArr.length - 2);
        float f10 = this.f9018b;
        float f11 = (f3 - (iMin * f10)) / f10;
        float f12 = fArr[iMin];
        return e.a(fArr[iMin + 1], f12, f11, f12);
    }
}
