package q1;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final na.b f8410a = new na.b(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final na.b f8411b = new na.b(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final na.b f8412c = new na.b(3);
    public static final na.b d = new na.b(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f8413e = (float) (Math.sqrt(2.0d) / 2.0d);

    public static void a(Path path, float f2, float f10, float f11) {
        PathMeasure pathMeasure = (PathMeasure) f8410a.get();
        Path path2 = (Path) f8411b.get();
        Path path3 = (Path) f8412c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (!(f2 == 1.0f && f10 == 0.0f) && length >= 1.0f && Math.abs((f10 - f2) - 1.0f) >= 0.01d) {
            float f12 = f2 * length;
            float f13 = f10 * length;
            float f14 = f11 * length;
            float fMin = Math.min(f12, f13) + f14;
            float fMax = Math.max(f12, f13) + f14;
            if (fMin >= length && fMax >= length) {
                fMin = f.c(fMin, length);
                fMax = f.c(fMax, length);
            }
            if (fMin < 0.0f) {
                fMin = f.c(fMin, length);
            }
            if (fMax < 0.0f) {
                fMax = f.c(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(fMin + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
        }
    }

    public static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static float c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float d(Matrix matrix) {
        float[] fArr = (float[]) d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f2 = f8413e;
        fArr[2] = f2;
        fArr[3] = f2;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }
}
