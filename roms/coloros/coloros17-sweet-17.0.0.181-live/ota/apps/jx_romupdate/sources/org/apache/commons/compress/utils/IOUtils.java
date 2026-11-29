package org.apache.commons.compress.utils;

import defpackage.a9;
import defpackage.c8;
import defpackage.k3;
import defpackage.z6;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.util.Objects;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class IOUtils {
    private static final int COPY_BUF_SIZE = 8024;
    public static final LinkOption[] EMPTY_LINK_OPTIONS = new LinkOption[0];

    private IOUtils() {
    }

    @Deprecated
    public static void closeQuietly(Closeable closeable) {
        c8.a(closeable);
    }

    @Deprecated
    public static void copy(File file, OutputStream outputStream) throws IOException {
        int i = z6.a;
        InputStream inputStreamNewInputStream = Files.newInputStream(file.toPath(), new OpenOption[0]);
        try {
            c8.c(inputStreamNewInputStream, outputStream, CpioConstants.C_ISCHR);
            inputStreamNewInputStream.close();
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

    @Deprecated
    public static long copyRange(InputStream inputStream, long j, OutputStream outputStream, int i) throws IOException {
        int i2;
        long j2 = 0;
        if (i < 1) {
            k3.w("bufferSize must be bigger than 0");
            return 0L;
        }
        int iMin = (int) Math.min(i, Math.max(0L, j));
        byte[] bArr = new byte[iMin];
        while (j2 < j && -1 != (i2 = inputStream.read(bArr, 0, (int) Math.min(j - j2, iMin)))) {
            if (outputStream != null) {
                outputStream.write(bArr, 0, i2);
            }
            j2 += (long) i2;
        }
        return j2;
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

    public static int readFully(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i2 < 0 || i < 0 || (i3 = i2 + i) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr2 = c8.a;
        if (i2 == 0) {
            return 0;
        }
        Objects.requireNonNull(inputStream);
        if (i2 < 0) {
            k3.w(a9.a(i2, "Length must not be negative: "));
            return 0;
        }
        int i4 = i2;
        while (i4 > 0) {
            int i5 = inputStream.read(bArr, (i2 - i4) + i, i4);
            if (-1 == i5) {
                break;
            }
            i4 -= i5;
        }
        return i2 - i4;
    }

    public static byte[] readRange(ReadableByteChannel readableByteChannel, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.min(i, COPY_BUF_SIZE));
        int i2 = 0;
        while (i2 < i) {
            byteBufferAllocate.limit(Math.min(i - i2, byteBufferAllocate.capacity()));
            int i3 = readableByteChannel.read(byteBufferAllocate);
            if (i3 <= 0) {
                break;
            }
            byteArrayOutputStream.write(byteBufferAllocate.array(), 0, i3);
            byteBufferAllocate.rewind();
            i2 += i3;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Deprecated
    public static long skip(InputStream inputStream, long j) {
        return c8.f(inputStream, j);
    }

    @Deprecated
    public static byte[] toByteArray(InputStream inputStream) {
        return c8.g(inputStream);
    }

    @Deprecated
    public static long copy(InputStream inputStream, OutputStream outputStream) {
        return c8.b(inputStream, outputStream);
    }

    @Deprecated
    public static long copy(InputStream inputStream, OutputStream outputStream, int i) {
        return c8.c(inputStream, outputStream, i);
    }

    @Deprecated
    public static long copyRange(InputStream inputStream, long j, OutputStream outputStream) {
        return c8.e(inputStream, j, outputStream);
    }

    public static int readFully(InputStream inputStream, byte[] bArr) {
        return readFully(inputStream, bArr, 0, bArr.length);
    }

    public static byte[] readRange(InputStream inputStream, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        c8.e(inputStream, i, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void readFully(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = c8.a;
        int iRemaining2 = byteBuffer.remaining();
        while (byteBuffer.remaining() > 0 && -1 != readableByteChannel.read(byteBuffer)) {
        }
        if (iRemaining2 - byteBuffer.remaining() >= iRemaining) {
            return;
        }
        k3.d();
    }
}
