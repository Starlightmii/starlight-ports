package okhttp3;

import okio.BufferedSink;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {
    public static final i0 create(String str, MediaType mediaType) {
        return te.a.n(str, mediaType);
    }

    public abstract long a();

    public abstract MediaType b();

    public abstract void c(BufferedSink bufferedSink);

    public static final i0 create(MediaType mediaType, String content) {
        kotlin.jvm.internal.j.g(content, "content");
        return te.a.n(content, mediaType);
    }

    public static final i0 create(MediaType mediaType, byte[] content) {
        kotlin.jvm.internal.j.g(content, "content");
        return te.a.m(0, content.length, mediaType, content);
    }

    public static final i0 create(byte[] bArr, MediaType mediaType) {
        kotlin.jvm.internal.j.g(bArr, "<this>");
        return te.a.m(0, bArr.length, mediaType, bArr);
    }
}
