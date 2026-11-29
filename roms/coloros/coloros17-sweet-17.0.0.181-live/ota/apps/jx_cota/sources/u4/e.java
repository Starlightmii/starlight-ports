package u4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9648a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9649b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9650c;
    public final int d;

    public e(int i7, int i10) {
        this.f9650c = i7;
        this.d = i10;
    }

    public final void a(float f2, float f10, int i7, float f11, Path path) {
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f11);
        paint.setShadowLayer(f2, 0.0f, f10, i7);
        this.f9648a.add(paint);
        this.f9649b.add(path);
    }

    public final Bitmap b() {
        int i7;
        int i10 = this.f9650c;
        if (i10 <= 0 || (i7 = this.d) <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i7, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i11 = 0;
        canvas.drawColor(0);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        while (true) {
            ArrayList arrayList = this.f9649b;
            if (i11 >= arrayList.size()) {
                canvas.restoreToCount(iSaveLayer);
                return bitmapCreateBitmap;
            }
            if (arrayList.get(i11) != null) {
                ArrayList arrayList2 = this.f9648a;
                if (arrayList2.get(i11) != null) {
                    canvas.clipPath((Path) arrayList.get(i11));
                    canvas.drawPath((Path) arrayList.get(i11), (Paint) arrayList2.get(i11));
                }
            }
            i11++;
        }
    }
}
