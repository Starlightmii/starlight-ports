package o;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f11926a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorMatrix f11927b = new ColorMatrix();
    public final ColorMatrix c = new ColorMatrix();
    public float d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11928e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11929f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11930g = 1.0f;

    public final void a(ImageView imageView) {
        boolean z10;
        float[] fArr;
        float fLog;
        float fPow;
        float fLog2;
        ColorMatrix colorMatrix = this.f11927b;
        colorMatrix.reset();
        float f3 = this.f11928e;
        float f10 = 1.0f;
        float[] fArr2 = this.f11926a;
        boolean z11 = true;
        if (f3 != 1.0f) {
            float f11 = 1.0f - f3;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            fArr2[0] = f12 + f3;
            fArr2[1] = f13;
            fArr2[2] = f14;
            fArr2[3] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[5] = f12;
            fArr2[6] = f13 + f3;
            fArr2[7] = f14;
            fArr2[8] = 0.0f;
            fArr2[9] = 0.0f;
            fArr2[10] = f12;
            fArr2[11] = f13;
            fArr2[12] = f14 + f3;
            fArr2[13] = 0.0f;
            fArr2[14] = 0.0f;
            fArr2[15] = 0.0f;
            fArr2[16] = 0.0f;
            fArr2[17] = 0.0f;
            fArr2[18] = 1.0f;
            fArr2[19] = 0.0f;
            colorMatrix.set(fArr2);
            z10 = true;
        } else {
            z10 = false;
        }
        float f15 = this.f11929f;
        ColorMatrix colorMatrix2 = this.c;
        if (f15 != 1.0f) {
            colorMatrix2.setScale(f15, f15, f15, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            z10 = true;
        }
        float f16 = this.f11930g;
        if (f16 != 1.0f) {
            if (f16 <= 0.0f) {
                f16 = 0.01f;
            }
            float f17 = (5000.0f / f16) / 100.0f;
            if (f17 > 66.0f) {
                double d = f17 - 60.0f;
                fPow = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f17)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f17 < 66.0f) {
                fLog2 = f17 > 19.0f ? (((float) Math.log(f17 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            fArr2[0] = fMin / fMin4;
            fArr2[1] = 0.0f;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[5] = 0.0f;
            fArr2[6] = fMin2 / fMin5;
            fArr2[7] = 0.0f;
            fArr2[8] = 0.0f;
            fArr2[9] = 0.0f;
            fArr2[10] = 0.0f;
            fArr2[11] = 0.0f;
            fArr2[12] = fMin6;
            fArr2[13] = 0.0f;
            fArr2[14] = 0.0f;
            fArr2[15] = 0.0f;
            fArr2[16] = 0.0f;
            fArr2[17] = 0.0f;
            f10 = 1.0f;
            fArr2[18] = 1.0f;
            fArr2[19] = 0.0f;
            fArr = fArr2;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
            z10 = true;
        } else {
            fArr = fArr2;
        }
        float f18 = this.d;
        if (f18 != f10) {
            fArr[0] = f18;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f18;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f18;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
        } else {
            z11 = z10;
        }
        if (z11) {
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        } else {
            imageView.clearColorFilter();
        }
    }
}
