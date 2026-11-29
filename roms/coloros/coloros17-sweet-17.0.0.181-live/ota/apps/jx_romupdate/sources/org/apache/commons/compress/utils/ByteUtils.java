package org.apache.commons.compress.utils;

import defpackage.k3;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ByteUtils {
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public interface ByteConsumer {
        void accept(int i);
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public interface ByteSupplier {
        int getAsByte();
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class OutputStreamByteConsumer implements ByteConsumer {
        private final OutputStream os;

        public OutputStreamByteConsumer(OutputStream outputStream) {
            this.os = outputStream;
        }

        @Override // org.apache.commons.compress.utils.ByteUtils.ByteConsumer
        public void accept(int i) throws IOException {
            this.os.write(i);
        }
    }

    private ByteUtils() {
    }

    private static void checkReadLength(int i) {
        if (i <= 8) {
            return;
        }
        k3.w("Can't read more than eight bytes into a long value");
    }

    public static long fromLittleEndian(ByteSupplier byteSupplier, int i) throws IOException {
        checkReadLength(i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long asByte = byteSupplier.getAsByte();
            if (asByte == -1) {
                k3.y("Premature end of data");
                return 0L;
            }
            j |= asByte << (i2 * 8);
        }
        return j;
    }

    public static void toLittleEndian(byte[] bArr, long j, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i + i3] = (byte) (255 & j);
            j >>= 8;
        }
    }

    public static void toLittleEndian(ByteConsumer byteConsumer, long j, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            byteConsumer.accept((int) (255 & j));
            j >>= 8;
        }
    }

    @Deprecated
    public static void toLittleEndian(DataOutput dataOutput, long j, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            dataOutput.write((int) (255 & j));
            j >>= 8;
        }
    }

    public static void toLittleEndian(OutputStream outputStream, long j, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            outputStream.write((int) (255 & j));
            j >>= 8;
        }
    }

    public static long fromLittleEndian(byte[] bArr, int i, int i2) {
        checkReadLength(i2);
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j |= (((long) bArr[i + i3]) & 255) << (i3 * 8);
        }
        return j;
    }

    public static long fromLittleEndian(byte[] bArr) {
        return fromLittleEndian(bArr, 0, bArr.length);
    }

    public static long fromLittleEndian(DataInput dataInput, int i) {
        checkReadLength(i);
        long unsignedByte = 0;
        for (int i2 = 0; i2 < i; i2++) {
            unsignedByte |= ((long) dataInput.readUnsignedByte()) << (i2 * 8);
        }
        return unsignedByte;
    }

    @Deprecated
    public static long fromLittleEndian(InputStream inputStream, int i) throws IOException {
        checkReadLength(i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long j2 = inputStream.read();
            if (j2 == -1) {
                k3.y("Premature end of data");
                return 0L;
            }
            j |= j2 << (i2 * 8);
        }
        return j;
    }
}
