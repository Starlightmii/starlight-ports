package defpackage;

import java.util.Arrays;
import org.apache.commons.compress.archivers.dump.DumpArchiveConstants;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class k6 {
    private k6() {
    }

    public static int calculateChecksum(byte[] bArr) {
        int iConvert32 = 0;
        for (int i = 0; i < 256; i++) {
            iConvert32 += convert32(bArr, i * 4);
        }
        return DumpArchiveConstants.CHECKSUM - (iConvert32 - convert32(bArr, 28));
    }

    public static int convert16(byte[] bArr, int i) {
        return (int) ByteUtils.fromLittleEndian(bArr, i, 2);
    }

    public static int convert32(byte[] bArr, int i) {
        return (int) ByteUtils.fromLittleEndian(bArr, i, 4);
    }

    public static long convert64(byte[] bArr, int i) {
        return ByteUtils.fromLittleEndian(bArr, i, 8);
    }

    public static String decode(ZipEncoding zipEncoding, byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        if (i <= i3) {
            return zipEncoding.decode(Arrays.copyOfRange(bArr, i, i3));
        }
        k3.y("Invalid offset/length combination");
        return null;
    }

    public static int getIno(byte[] bArr) {
        return convert32(bArr, 20);
    }

    public static boolean verify(byte[] bArr) {
        return bArr != null && convert32(bArr, 24) == 60012 && convert32(bArr, 28) == calculateChecksum(bArr);
    }
}
