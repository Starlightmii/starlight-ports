package u;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f9495a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorMatrix f9496b = new ColorMatrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorMatrix f9497c = new ColorMatrix();
    public float d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9498e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9499f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9500g = 1.0f;

    public final void a(ImageView imageView) {
        boolean z10;
        float f2;
        char c5;
        float fLog;
        float fPow;
        float f10;
        float fLog2;
        ColorMatrix colorMatrix = this.f9496b;
        colorMatrix.reset();
        float f11 = this.f9498e;
        float[] fArr = this.f9495a;
        char c10 = 17;
        char c11 = 16;
        char c12 = 15;
        char c13 = 14;
        char c14 = '\f';
        boolean z11 = true;
        if (f11 != 1.0f) {
            float f12 = 1.0f - f11;
            float f13 = 0.2999f * f12;
            float f14 = 0.587f * f12;
            float f15 = f12 * 0.114f;
            fArr[0] = f13 + f11;
            fArr[1] = f14;
            fArr[2] = f15;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f13;
            fArr[6] = f14 + f11;
            fArr[7] = f15;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f13;
            fArr[11] = f14;
            fArr[12] = f15 + f11;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            z10 = true;
        } else {
            z10 = false;
        }
        float f16 = this.f9499f;
        ColorMatrix colorMatrix2 = this.f9497c;
        if (f16 != 1.0f) {
            colorMatrix2.setScale(f16, f16, f16, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            z10 = true;
        }
        float f17 = this.f9500g;
        if (f17 != 1.0f) {
            if (f17 <= 0.0f) {
                f17 = 0.01f;
            }
            float f18 = (5000.0f / f17) / 100.0f;
            f2 = 1.0f;
            if (f18 > 66.0f) {
                double d = f18 - 60.0f;
                fPow = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f18)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f18 >= 1115947008) {
                f10 = 305.0448f;
                fLog2 = 255.0f;
            } else if (f18 > 19.0f) {
                f10 = 305.0448f;
                fLog2 = (((float) Math.log(f18 - 10.0f)) * 138.51773f) - 305.0448f;
            } else {
                f10 = 305.0448f;
                fLog2 = 0.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            c5 = '\r';
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - f10;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[c14] = fMin6;
            fArr[13] = 0.0f;
            fArr[c13] = 0.0f;
            fArr[c12] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c10] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
            z10 = true;
        } else {
            f2 = 1.0f;
            c10 = 17;
            c11 = 16;
            c12 = 15;
            c13 = 14;
            c5 = '\r';
            c14 = '\f';
        }
        float f19 = this.d;
        if (f19 != f2) {
            fArr[0] = f19;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f19;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[c14] = f19;
            fArr[c5] = 0.0f;
            fArr[c13] = 0.0f;
            fArr[c12] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c10] = 0.0f;
            fArr[18] = f2;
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
