package org.apache.commons.compress.archivers.zip;

import defpackage.eb;
import defpackage.j;
import defpackage.v4;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.stream.Stream;
import org.apache.commons.compress.utils.CharsetNames;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZipEncodingHelper {
    static final ZipEncoding ZIP_ENCODING_UTF_8 = getZipEncoding(CharsetNames.UTF_8);

    public static ZipEncoding getZipEncoding(String str) {
        Charset charsetDefaultCharset = Charset.defaultCharset();
        try {
            int i = v4.a;
            charsetDefaultCharset = str == null ? Charset.defaultCharset() : Charset.forName(str);
        } catch (UnsupportedCharsetException unused) {
        }
        return new eb(charsetDefaultCharset, isUTF8(charsetDefaultCharset.name()));
    }

    public static ByteBuffer growBufferBy(ByteBuffer byteBuffer, int i) {
        byteBuffer.limit(byteBuffer.position());
        byteBuffer.rewind();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity() + i);
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    public static boolean isUTF8(Charset charset) {
        int i = v4.a;
        if (charset == null) {
            charset = Charset.defaultCharset();
        }
        return isUTF8Alias(charset.name());
    }

    private static boolean isUTF8Alias(String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (charset.name().equalsIgnoreCase(str)) {
            return true;
        }
        Stream<String> stream = charset.aliases().stream();
        j jVar = new j(2);
        jVar.b = str;
        VarHandle.storeStoreFence();
        return stream.anyMatch(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isUTF8Alias$0(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static boolean isUTF8(String str) {
        if (str == null) {
            str = Charset.defaultCharset().name();
        }
        return isUTF8Alias(str);
    }

    public static ZipEncoding getZipEncoding(Charset charset) {
        int i = v4.a;
        if (charset == null) {
            charset = Charset.defaultCharset();
        }
        return new eb(charset, isUTF8(charset));
    }
}
