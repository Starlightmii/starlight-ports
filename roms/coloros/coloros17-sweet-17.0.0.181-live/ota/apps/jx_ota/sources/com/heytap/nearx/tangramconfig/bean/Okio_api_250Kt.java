package com.heytap.nearx.tangramconfig.bean;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.GzipSink;
import okio.GzipSource;
import okio.Okio;
import okio.Okio__JvmOkioKt;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\u0005\u001a\u00020\b*\u00020\t\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\u0007\u001a\n\u0010\n\u001a\u00020\f*\u00020\t\u001a\n\u0010\r\u001a\u00020\u0007*\u00020\u000e\u001a\n\u0010\u000f\u001a\u00020\u0007*\u00020\u0010\u001a\n\u0010\u0011\u001a\u00020\t*\u00020\u000e\u001a\n\u0010\u0011\u001a\u00020\t*\u00020\u0012\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0014"}, d2 = {"gzip", "", "sizes", "", "Lokio/ByteString;", "toBuffer", "Lokio/BufferedSink;", "Lokio/Sink;", "Lokio/BufferedSource;", "Lokio/Source;", "toGzip", "Lokio/GzipSink;", "Lokio/GzipSource;", "toSink", "Ljava/io/File;", "toSkin", "Ljava/io/OutputStream;", "toSource", "Ljava/io/InputStream;", "unGzip", "cloudconfig-proto"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class Okio_api_250Kt {
    public static final byte[] gzip(byte[] bArr) throws Throwable {
        j.g(bArr, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            BufferedSink buffer = toBuffer(toGzip(toSkin(byteArrayOutputStream)));
            try {
                buffer.write(bArr);
                buffer.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                j.f(byteArray, "byteOutputStream.toByteArray()");
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                buffer.close();
                throw th;
            }
        } catch (Throwable th2) {
            byteArrayOutputStream.close();
            throw th2;
        }
    }

    public static final int sizes(ByteString byteString) {
        j.g(byteString, "<this>");
        return byteString.size();
    }

    public static final BufferedSink toBuffer(Sink sink) {
        j.g(sink, "<this>");
        return Okio.buffer(sink);
    }

    public static final GzipSource toGzip(Source source) {
        j.g(source, "<this>");
        return new GzipSource(source);
    }

    public static final Sink toSink(File file) {
        j.g(file, "<this>");
        return Okio__JvmOkioKt.sink$default(file, false, 1, null);
    }

    public static final Sink toSkin(OutputStream outputStream) {
        j.g(outputStream, "<this>");
        return Okio.sink(outputStream);
    }

    public static final Source toSource(File file) {
        j.g(file, "<this>");
        return Okio.source(file);
    }

    public static final byte[] unGzip(byte[] bArr) throws Throwable {
        j.g(bArr, "<this>");
        BufferedSource bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(new ByteArrayInputStream(bArr))));
        byte[] byteArray = bufferedSourceBuffer.readByteArray();
        bufferedSourceBuffer.close();
        return byteArray;
    }

    public static final BufferedSource toBuffer(Source source) {
        j.g(source, "<this>");
        return Okio.buffer(source);
    }

    public static final GzipSink toGzip(Sink sink) {
        j.g(sink, "<this>");
        return new GzipSink(sink);
    }

    public static final Source toSource(InputStream inputStream) {
        j.g(inputStream, "<this>");
        return Okio.source(inputStream);
    }
}
