package org.apache.commons.compress.utils;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class ByteUtils {
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    public interface ByteConsumer {
        void accept(int i7);
    }

    public interface ByteSupplier {
        int getAsByte();
    }

    @Deprecated
    public static class InputStreamByteSupplier implements ByteSupplier {
        private final InputStream is;

        public InputStreamByteSupplier(InputStream inputStream) {
            this.is = inputStream;
        }

        @Override // org.apache.commons.compress.utils.ByteUtils.ByteSupplier
        public int getAsByte() {
            return this.is.read();
        }
    }

    public static class OutputStreamByteConsumer implements ByteConsumer {
        private final OutputStream os;

        public OutputStreamByteConsumer(OutputStream outputStream) {
            this.os = outputStream;
        }

        @Override // org.apache.commons.compress.utils.ByteUtils.ByteConsumer
        public void accept(int i7) throws IOException {
            this.os.write(i7);
        }
    }

    private ByteUtils() {
    }

    private static void checkReadLength(int i7) {
        if (i7 > 8) {
            throw new IllegalArgumentException("Can't read more than eight bytes into a long value");
        }
    }

    public static long fromLittleEndian(byte[] bArr) {
        return fromLittleEndian(bArr, 0, bArr.length);
    }

    public static void toLittleEndian(byte[] bArr, long j, int i7, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i7 + i11] = (byte) (255 & j);
            j >>= 8;
        }
    }

    public static long fromLittleEndian(byte[] bArr, int i7, int i10) {
        checkReadLength(i10);
        long j = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j |= (((long) bArr[i7 + i11]) & 255) << (i11 * 8);
        }
        return j;
    }

    public static void toLittleEndian(ByteConsumer byteConsumer, long j, int i7) {
        for (int i10 = 0; i10 < i7; i10++) {
            byteConsumer.accept((int) (255 & j));
            j >>= 8;
        }
    }

    @Deprecated
    public static void toLittleEndian(DataOutput dataOutput, long j, int i7) throws IOException {
        for (int i10 = 0; i10 < i7; i10++) {
            dataOutput.write((int) (255 & j));
            j >>= 8;
        }
    }

    public static long fromLittleEndian(ByteSupplier byteSupplier, int i7) throws IOException {
        checkReadLength(i7);
        long j = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            long asByte = byteSupplier.getAsByte();
            if (asByte == -1) {
                throw new IOException("Premature end of data");
            }
            j |= asByte << (i10 * 8);
        }
        return j;
    }

    public static void toLittleEndian(OutputStream outputStream, long j, int i7) throws IOException {
        for (int i10 = 0; i10 < i7; i10++) {
            outputStream.write((int) (255 & j));
            j >>= 8;
        }
    }

    public static long fromLittleEndian(DataInput dataInput, int i7) {
        checkReadLength(i7);
        long unsignedByte = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            unsignedByte |= ((long) dataInput.readUnsignedByte()) << (i10 * 8);
        }
        return unsignedByte;
    }

    @Deprecated
    public static long fromLittleEndian(InputStream inputStream, int i7) throws IOException {
        checkReadLength(i7);
        long j = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            long j3 = inputStream.read();
            if (j3 == -1) {
                throw new IOException("Premature end of data");
            }
            j |= j3 << (i10 * 8);
        }
        return j;
    }
}
