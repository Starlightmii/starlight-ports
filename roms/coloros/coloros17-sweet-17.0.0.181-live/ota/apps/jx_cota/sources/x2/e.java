package x2;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    ImageHeaderParser$ImageType a(ByteBuffer byteBuffer);

    int b(ByteBuffer byteBuffer, a3.g gVar);

    int c(InputStream inputStream, a3.g gVar);

    ImageHeaderParser$ImageType d(InputStream inputStream);
}
