package g3;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class t extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6040b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(x2.f.f10408a);

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f6040b);
    }

    @Override // g3.e
    public final Bitmap c(a3.b bVar, Bitmap bitmap, int i7, int i10) {
        return z.b(bVar, bitmap, i7, i10);
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        return obj instanceof t;
    }

    @Override // x2.f
    public final int hashCode() {
        return 1572326941;
    }
}
