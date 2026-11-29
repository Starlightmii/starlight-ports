package c2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.nio.file.FileSystemException;
import java.util.ArrayList;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2716b;
    public final ArrayList c;
    public Iterable d;

    public f(int i9, int i10) {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f2715a = i9;
        this.f2716b = i10;
    }

    public void a(float f3, float f10, int i9, float f11, Path path) {
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f11);
        paint.setShadowLayer(f3, 0.0f, f10, i9);
        this.c.add(paint);
        ((ArrayList) this.d).add(path);
    }

    public void b(Exception exc) {
        this.f2716b++;
        ArrayList arrayList = this.c;
        if (arrayList.size() < this.f2715a) {
            if (((java.nio.file.Path) this.d) != null) {
                Throwable thInitCause = new FileSystemException(String.valueOf((java.nio.file.Path) this.d)).initCause(exc);
                j.e(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exc = (FileSystemException) thInitCause;
            }
            arrayList.add(exc);
        }
    }

    public Bitmap c() {
        int i9;
        int i10 = this.f2715a;
        if (i10 <= 0 || (i9 = this.f2716b) <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i9, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i11 = 0;
        canvas.drawColor(0);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        while (true) {
            ArrayList arrayList = (ArrayList) this.d;
            if (i11 >= arrayList.size()) {
                canvas.restoreToCount(iSaveLayer);
                return bitmapCreateBitmap;
            }
            if (arrayList.get(i11) != null) {
                ArrayList arrayList2 = this.c;
                if (arrayList2.get(i11) != null) {
                    canvas.clipPath((Path) arrayList.get(i11));
                    canvas.drawPath((Path) arrayList.get(i11), (Paint) arrayList2.get(i11));
                }
            }
            i11++;
        }
    }

    public f() {
        this.f2715a = 64;
        this.c = new ArrayList();
    }
}
