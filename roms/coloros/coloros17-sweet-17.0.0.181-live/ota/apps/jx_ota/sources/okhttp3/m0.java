package okhttp3;

import java.io.Closeable;
import java.nio.charset.Charset;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f12233a;

    public static final eg.g c(String content, MediaType mediaType) {
        kotlin.jvm.internal.j.g(content, "content");
        Charset charset = kotlin.text.c.f10965a;
        if (mediaType != null) {
            Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
            if (charsetCharset$default == null) {
                MediaType.Companion.getClass();
                mediaType = a0.b(mediaType + "; charset=utf-8");
            } else {
                charset = charsetCharset$default;
            }
        }
        Buffer bufferWriteString = new Buffer().writeString(content, charset);
        return new eg.g(mediaType, bufferWriteString.size(), bufferWriteString);
    }

    public abstract long a();

    public abstract MediaType b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        cg.b.d(d());
    }

    public abstract BufferedSource d();

    public final String e() {
        Charset charset;
        BufferedSource bufferedSourceD = d();
        try {
            MediaType mediaTypeB = b();
            if (mediaTypeB == null || (charset = mediaTypeB.charset(kotlin.text.c.f10965a)) == null) {
                charset = kotlin.text.c.f10965a;
            }
            String string = bufferedSourceD.readString(cg.b.t(bufferedSourceD, charset));
            kotlin.io.b.a(bufferedSourceD, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(bufferedSourceD, th);
                throw th2;
            }
        }
    }
}
