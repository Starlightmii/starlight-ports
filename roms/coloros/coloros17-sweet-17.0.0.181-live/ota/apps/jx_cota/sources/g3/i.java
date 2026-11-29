package g3;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6018b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(x2.f.f10408a);

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f6018b);
    }

    @Override // g3.e
    public final Bitmap c(a3.b bVar, Bitmap bitmap, int i7, int i10) {
        Paint paint = z.f6052a;
        if (bitmap.getWidth() > i7 || bitmap.getHeight() > i10) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return z.b(bVar, bitmap, i7, i10);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // x2.f
    public final int hashCode() {
        return -670243078;
    }
}
