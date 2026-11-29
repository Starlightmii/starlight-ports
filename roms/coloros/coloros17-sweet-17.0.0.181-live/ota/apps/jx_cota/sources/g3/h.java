package g3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6017b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(x2.f.f10408a);

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f6017b);
    }

    @Override // g3.e
    public final Bitmap c(a3.b bVar, Bitmap bitmap, int i7, int i10) {
        float width;
        float height;
        Paint paint = z.f6052a;
        if (bitmap.getWidth() == i7 && bitmap.getHeight() == i10) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i10 > bitmap.getHeight() * i7) {
            width = i10 / bitmap.getHeight();
            width2 = (i7 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i7 / bitmap.getWidth();
            height = (i10 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapH = bVar.h(i7, i10, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapH.setHasAlpha(bitmap.hasAlpha());
        z.a(bitmap, bitmapH, matrix);
        return bitmapH;
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // x2.f
    public final int hashCode() {
        return -599754482;
    }
}
