package b5;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import pa.d;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static void a(Path path, RectF rectF, float f2) {
        b(path, rectF, f2, true, true, true, true);
    }

    public static void b(Path path, RectF rectF, float f2, boolean z10, boolean z11, boolean z12, boolean z13) {
        float f10;
        float f11;
        float f12;
        Path path2 = path;
        float f13 = f2 < 0.0f ? 0.0f : f2;
        path2.reset();
        float f14 = rectF.left;
        float f15 = rectF.right;
        float f16 = rectF.bottom;
        float f17 = rectF.top;
        float f18 = f15 - f14;
        float f19 = f16 - f17;
        float f20 = f18 / 2.0f;
        float f21 = f19 / 2.0f;
        float fMin = ((double) (f13 / Math.min(f20, f21))) > 0.5d ? 1.0f - (Math.min(1.0f, ((f13 / Math.min(f20, f21)) - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
        float fMin2 = f13 / Math.min(f20, f21) > 0.6f ? 1.0f + (Math.min(1.0f, ((f13 / Math.min(f20, f21)) - 0.6f) / 0.3f) * 0.042454004f) : 1.0f;
        path2.moveTo(f14 + f20, f17);
        if (z11) {
            float f22 = f13 / 100.0f;
            float f23 = f22 * 128.19f * fMin;
            path2.lineTo(Math.max(f20, f18 - f23) + f14, f17);
            float f24 = f14 + f18;
            float f25 = f22 * 83.62f * fMin2;
            float f26 = f22 * 67.45f;
            float f27 = f22 * 4.64f;
            float f28 = f22 * 51.16f;
            float f29 = f22 * 13.36f;
            f10 = 22.07f;
            path2.cubicTo(f24 - f25, f17, f24 - f26, f17 + f27, f24 - f28, f17 + f29);
            float f30 = f22 * 34.86f;
            float f31 = f22 * 22.07f;
            f11 = f17;
            path.cubicTo(f24 - f30, f17 + f31, f24 - f31, f30 + f17, f24 - f29, f17 + f28);
            path2 = path;
            path2.cubicTo(f24 - f27, f11 + f26, f24, f11 + f25, f24, Math.min(f21, f23) + f11);
        } else {
            path2.lineTo(f14 + f18, f17);
            f10 = 22.07f;
            f11 = f17;
        }
        if (z13) {
            float f32 = f14 + f18;
            float f33 = f13 / 100.0f;
            float f34 = f33 * 128.19f * fMin;
            path2.lineTo(f32, Math.max(f21, f19 - f34) + f11);
            float f35 = f11 + f19;
            float f36 = f33 * 83.62f * fMin2;
            float f37 = f33 * 4.64f;
            float f38 = f33 * 67.45f;
            float f39 = f33 * 13.36f;
            float f40 = f33 * 51.16f;
            path2.cubicTo(f32, f35 - f36, f32 - f37, f35 - f38, f32 - f39, f35 - f40);
            float f41 = f33 * f10;
            float f42 = f33 * 34.86f;
            path.cubicTo(f32 - f41, f35 - f42, f32 - f42, f35 - f41, f32 - f40, f35 - f39);
            path2 = path;
            path2.cubicTo(f32 - f38, f35 - f37, f32 - f36, f35, Math.max(f20, f18 - f34) + f14, f35);
        } else {
            path2.lineTo(f18 + f14, f11 + f19);
        }
        if (z12) {
            float f43 = f13 / 100.0f;
            float f44 = f43 * 128.19f * fMin;
            float f45 = f11 + f19;
            path2.lineTo(Math.min(f20, f44) + f14, f45);
            float f46 = f43 * 83.62f * fMin2;
            float f47 = f43 * 67.45f;
            float f48 = f43 * 4.64f;
            float f49 = f43 * 51.16f;
            float f50 = f43 * 13.36f;
            path2.cubicTo(f14 + f46, f45, f14 + f47, f45 - f48, f14 + f49, f45 - f50);
            float f51 = f43 * 34.86f;
            float f52 = f43 * f10;
            path.cubicTo(f14 + f51, f45 - f52, f14 + f52, f45 - f51, f14 + f50, f45 - f49);
            path2 = path;
            path2.cubicTo(f14 + f48, f45 - f47, f14, f45 - f46, f14, Math.max(f21, f19 - f44) + f11);
            f12 = f14;
        } else {
            path2.lineTo(f14, f11 + f19);
            f12 = f14;
        }
        if (z10) {
            float f53 = f13 / 100.0f;
            float f54 = 128.19f * f53 * fMin;
            path2.lineTo(f12, Math.min(f21, f54) + f11);
            float f55 = 83.62f * f53 * fMin2;
            float f56 = 4.64f * f53;
            float f57 = 67.45f * f53;
            float f58 = 13.36f * f53;
            float f59 = 51.16f * f53;
            path2.cubicTo(f12, f11 + f55, f12 + f56, f11 + f57, f12 + f58, f11 + f59);
            float f60 = f12;
            float f61 = f53 * f10;
            float f62 = f53 * 34.86f;
            path.cubicTo(f60 + f61, f11 + f62, f60 + f62, f11 + f61, f60 + f59, f11 + f58);
            path.cubicTo(f60 + f57, f11 + f56, f60 + f55, f11, Math.min(f20, f54) + f60, f11);
        } else {
            path2.lineTo(f12, f11);
        }
        path.close();
    }

    public static Path c(Path path, RectF rectF, float f2, float f10, boolean z10, boolean z11) {
        if (path != null && rectF != null) {
            float[] fArr = new float[8];
            path.reset();
            float f11 = z10 ? f2 : 0.0f;
            float f12 = z11 ? f2 : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            fArr[3] = f2;
            fArr[2] = f2;
            fArr[5] = f11;
            fArr[4] = f11;
            fArr[7] = f12;
            fArr[6] = f12;
            if (i.g() && i.h()) {
                if (i.b() != 1) {
                    new OplusPath(path).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f10);
                    return path;
                }
                if (d.l() > 37) {
                    new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f10);
                    return path;
                }
                new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW);
                return path;
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        return path;
    }
}
