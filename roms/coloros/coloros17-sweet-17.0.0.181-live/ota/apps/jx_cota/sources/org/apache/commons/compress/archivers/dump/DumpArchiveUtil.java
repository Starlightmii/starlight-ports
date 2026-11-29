package org.apache.commons.compress.archivers.dump;

import java.io.IOException;
import java.util.Arrays;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: loaded from: classes.dex */
final class DumpArchiveUtil {
    private DumpArchiveUtil() {
    }

    public static int calculateChecksum(byte[] bArr) {
        int iConvert32 = 0;
        for (int i7 = 0; i7 < 256; i7++) {
            iConvert32 += convert32(bArr, i7 * 4);
        }
        return DumpArchiveConstants.CHECKSUM - (iConvert32 - convert32(bArr, 28));
    }

    public static int convert16(byte[] bArr, int i7) {
        return (int) ByteUtils.fromLittleEndian(bArr, i7, 2);
    }

    public static int convert32(byte[] bArr, int i7) {
        return (int) ByteUtils.fromLittleEndian(bArr, i7, 4);
    }

    public static long convert64(byte[] bArr, int i7) {
        return ByteUtils.fromLittleEndian(bArr, i7, 8);
    }

    public static String decode(ZipEncoding zipEncoding, byte[] bArr, int i7, int i10) throws IOException {
        int i11 = i10 + i7;
        if (i7 <= i11) {
            return zipEncoding.decode(Arrays.copyOfRange(bArr, i7, i11));
        }
        throw new IOException("Invalid offset/length combination");
    }

    public static int getIno(byte[] bArr) {
        return convert32(bArr, 20);
    }

    public static boolean verify(byte[] bArr) {
        return bArr != null && convert32(bArr, 24) == 60012 && convert32(bArr, 28) == calculateChecksum(bArr);
    }
}
