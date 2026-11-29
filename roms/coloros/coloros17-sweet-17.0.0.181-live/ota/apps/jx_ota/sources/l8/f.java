package l8;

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
    public static final a8.b f11410a = new a8.b(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.b f11411b = new a8.b(13);
    public static final a8.b c = new a8.b(14);
    public static final a8.b d = new a8.b(15);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f11412e = (float) (Math.sqrt(2.0d) / 2.0d);

    public static void a(Path path, float f3, float f10, float f11) {
        PathMeasure pathMeasure = (PathMeasure) f11410a.get();
        Path path2 = (Path) f11411b.get();
        Path path3 = (Path) c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f3 == 1.0f && f10 == 0.0f) {
            re.c.x();
            return;
        }
        if (length < 1.0f || Math.abs((f10 - f3) - 1.0f) < 0.01d) {
            re.c.x();
            return;
        }
        float f12 = f3 * length;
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
            re.c.x();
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
        re.c.x();
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e3) {
                throw e3;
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
        float f3 = f11412e;
        fArr[2] = f3;
        fArr[3] = f3;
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
        re.c.x();
    }
}
