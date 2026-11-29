package g3;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class x extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f6050c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(x2.f.f10408a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6051b;

    public x(int i7) {
        s3.g.a("roundingRadius must be greater than 0.", i7 > 0);
        this.f6051b = i7;
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f6050c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f6051b).array());
    }

    @Override // g3.e
    public final Bitmap c(a3.b bVar, Bitmap bitmap, int i7, int i10) {
        Bitmap bitmapH;
        Paint paint = z.f6052a;
        int i11 = this.f6051b;
        s3.g.a("roundingRadius must be greater than 0.", i11 > 0);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        Bitmap.Config config2 = config.equals(bitmap.getConfig()) ? config : Bitmap.Config.ARGB_8888;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (config.equals(bitmap.getConfig())) {
            bitmapH = bitmap;
        } else {
            bitmapH = bVar.h(bitmap.getWidth(), bitmap.getHeight(), config);
            new Canvas(bitmapH).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Bitmap bitmapH2 = bVar.h(bitmapH.getWidth(), bitmapH.getHeight(), config2);
        bitmapH2.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapH, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapH2.getWidth(), bitmapH2.getHeight());
        Lock lock = z.f6053b;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapH2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f2 = i11;
            canvas.drawRoundRect(rectF, f2, f2, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapH.equals(bitmap)) {
                bVar.i(bitmapH);
            }
            return bitmapH2;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        return (obj instanceof x) && this.f6051b == ((x) obj).f6051b;
    }

    @Override // x2.f
    public final int hashCode() {
        return s3.o.g(-569625254, s3.o.g(this.f6051b, 17));
    }
}
