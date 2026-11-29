package g3;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s implements x2.e {
    @Override // x2.e
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // x2.e
    public final int b(ByteBuffer byteBuffer, a3.g gVar) {
        AtomicReference atomicReference = s3.b.f8857a;
        return c(new s3.a(byteBuffer), gVar);
    }

    @Override // x2.e
    public final int c(InputStream inputStream, a3.g gVar) throws Throwable {
        int iE;
        t0.g gVar2 = new t0.g(inputStream);
        t0.c cVarC = gVar2.c("Orientation");
        if (cVarC == null) {
            iE = 1;
        } else {
            try {
                iE = cVarC.e(gVar2.f9356f);
            } catch (NumberFormatException unused) {
                iE = 1;
            }
        }
        if (iE == 0) {
            return -1;
        }
        return iE;
    }

    @Override // x2.e
    public final ImageHeaderParser$ImageType d(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }
}
