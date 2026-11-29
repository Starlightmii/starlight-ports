package org.apache.commons.compress.utils;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class IOUtils {
    private static final int COPY_BUF_SIZE = 8024;
    public static final LinkOption[] EMPTY_LINK_OPTIONS = new LinkOption[0];

    private IOUtils() {
    }

    @Deprecated
    public static void closeQuietly(Closeable closeable) {
        org.apache.commons.io.IOUtils.closeQuietly(closeable);
    }

    @Deprecated
    public static void copy(File file, OutputStream outputStream) throws IOException {
        FileUtils.copyFile(file, outputStream);
    }

    @Deprecated
    public static long copyRange(InputStream inputStream, long j, OutputStream outputStream) {
        return org.apache.commons.io.IOUtils.copyLarge(inputStream, outputStream, 0L, j);
    }

    @Deprecated
    public static int read(File file, byte[] bArr) throws IOException {
        InputStream inputStreamNewInputStream = Files.newInputStream(file.toPath(), new OpenOption[0]);
        try {
            int fully = readFully(inputStreamNewInputStream, bArr, 0, bArr.length);
            if (inputStreamNewInputStream != null) {
                inputStreamNewInputStream.close();
            }
            return fully;
        } catch (Throwable th) {
            if (inputStreamNewInputStream != null) {
                try {
                    inputStreamNewInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static int readFully(InputStream inputStream, byte[] bArr) {
        return readFully(inputStream, bArr, 0, bArr.length);
    }

    public static byte[] readRange(InputStream inputStream, int i7) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        org.apache.commons.io.IOUtils.copyLarge(inputStream, byteArrayOutputStream, 0L, i7);
        return byteArrayOutputStream.toByteArray();
    }

    @Deprecated
    public static long skip(InputStream inputStream, long j) {
        return org.apache.commons.io.IOUtils.skip(inputStream, j);
    }

    @Deprecated
    public static byte[] toByteArray(InputStream inputStream) {
        return org.apache.commons.io.IOUtils.toByteArray(inputStream);
    }

    @Deprecated
    public static long copy(InputStream inputStream, OutputStream outputStream) {
        return org.apache.commons.io.IOUtils.copy(inputStream, outputStream);
    }

    @Deprecated
    public static long copyRange(InputStream inputStream, long j, OutputStream outputStream, int i7) throws IOException {
        int i10;
        if (i7 < 1) {
            throw new IllegalArgumentException("bufferSize must be bigger than 0");
        }
        long j3 = 0;
        int iMin = (int) Math.min(i7, Math.max(0L, j));
        byte[] bArr = new byte[iMin];
        while (j3 < j && -1 != (i10 = inputStream.read(bArr, 0, (int) Math.min(j - j3, iMin)))) {
            if (outputStream != null) {
                outputStream.write(bArr, 0, i10);
            }
            j3 += (long) i10;
        }
        return j3;
    }

    public static int readFully(InputStream inputStream, byte[] bArr, int i7, int i10) {
        int i11;
        if (i10 < 0 || i7 < 0 || (i11 = i10 + i7) > bArr.length || i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        return org.apache.commons.io.IOUtils.read(inputStream, bArr, i7, i10);
    }

    @Deprecated
    public static long copy(InputStream inputStream, OutputStream outputStream, int i7) {
        return org.apache.commons.io.IOUtils.copy(inputStream, outputStream, i7);
    }

    public static byte[] readRange(ReadableByteChannel readableByteChannel, int i7) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.min(i7, COPY_BUF_SIZE));
        int i10 = 0;
        while (i10 < i7) {
            byteBufferAllocate.limit(Math.min(i7 - i10, byteBufferAllocate.capacity()));
            int i11 = readableByteChannel.read(byteBufferAllocate);
            if (i11 <= 0) {
                break;
            }
            byteArrayOutputStream.write(byteBufferAllocate.array(), 0, i11);
            byteBufferAllocate.rewind();
            i10 += i11;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void readFully(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        if (org.apache.commons.io.IOUtils.read(readableByteChannel, byteBuffer) < byteBuffer.remaining()) {
            throw new EOFException();
        }
    }
}
