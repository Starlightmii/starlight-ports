package u7;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.SystemProperties;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final na.b f9683a = new na.b(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final na.b f9684b = new na.b(6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final na.b f9685c = new na.b(7);
    public static final na.b d = new na.b(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f9686e = (float) (Math.sqrt(2.0d) / 2.0d);

    public static void a(Path path, float f2, float f10, float f11) {
        PathMeasure pathMeasure = (PathMeasure) f9683a.get();
        Path path2 = (Path) f9684b.get();
        Path path3 = (Path) f9685c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f2 == 1.0f && f10 == 0.0f) {
            pa.d.e();
            return;
        }
        if (length < 1.0f || Math.abs((f10 - f2) - 1.0f) < 0.01d) {
            pa.d.e();
            return;
        }
        float f12 = f2 * length;
        float f13 = f10 * length;
        float f14 = f11 * length;
        float fMin = Math.min(f12, f13) + f14;
        float fMax = Math.max(f12, f13) + f14;
        if (fMin >= length && fMax >= length) {
            fMin = e.c(fMin, length);
            fMax = e.c(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = e.c(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = e.c(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            pa.d.e();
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
        pa.d.e();
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static float c() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static String d() {
        try {
            return SystemProperties.getBoolean("debug.sys.animtrace.enable", false) ? Debug.getCallers(20) : "";
        } catch (Error | Exception unused) {
            return "";
        }
    }

    public static float e(Matrix matrix) {
        float[] fArr = (float[]) d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f2 = f9686e;
        fArr[2] = f2;
        fArr[3] = f2;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static boolean f(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.endsWith(str2);
    }

    public static void g(Canvas canvas, RectF rectF, Paint paint) {
        canvas.saveLayer(rectF, paint);
        pa.d.e();
    }
}
