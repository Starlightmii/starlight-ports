package org.apache.commons.compress.archivers.zip;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.io.Charsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZipEncodingHelper {
    static final ZipEncoding ZIP_ENCODING_UTF_8 = getZipEncoding(CharsetNames.UTF_8);

    public static ZipEncoding getZipEncoding(Charset charset) {
        Charset charset2 = Charsets.toCharset(charset);
        return new NioZipEncoding(charset2, isUTF8(charset2));
    }

    public static ByteBuffer growBufferBy(ByteBuffer byteBuffer, int i7) {
        byteBuffer.limit(byteBuffer.position());
        byteBuffer.rewind();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity() + i7);
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    public static boolean isUTF8(Charset charset) {
        return isUTF8Alias(Charsets.toCharset(charset).name());
    }

    private static boolean isUTF8Alias(String str) {
        Charset charset = StandardCharsets.UTF_8;
        return charset.name().equalsIgnoreCase(str) || charset.aliases().stream().anyMatch(new d(str, 0));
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

    public static ZipEncoding getZipEncoding(String str) {
        Charset charsetDefaultCharset = Charset.defaultCharset();
        try {
            charsetDefaultCharset = Charsets.toCharset(str);
        } catch (UnsupportedCharsetException unused) {
        }
        return new NioZipEncoding(charsetDefaultCharset, isUTF8(charsetDefaultCharset.name()));
    }
}
