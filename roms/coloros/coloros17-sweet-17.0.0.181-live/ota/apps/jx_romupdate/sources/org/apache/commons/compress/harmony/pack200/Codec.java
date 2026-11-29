package org.apache.commons.compress.harmony.pack200;

import defpackage.k4;
import java.io.InputStream;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class Codec {
    public static final BHSDCodec BCI5 = new BHSDCodec(5, 4);
    public static final BHSDCodec BRANCH5 = new BHSDCodec(5, 4, 2);
    public static final BHSDCodec BYTE1 = new BHSDCodec(1, CpioConstants.C_IRUSR);
    public static final BHSDCodec CHAR3 = new BHSDCodec(3, CpioConstants.C_IWUSR);
    public static final BHSDCodec DELTA5 = new BHSDCodec(5, 64, 1, 1);
    public static final BHSDCodec MDELTA5 = new BHSDCodec(5, 64, 2, 1);
    public static final BHSDCodec SIGNED5 = new BHSDCodec(5, 64, 1);
    public static final BHSDCodec UDELTA5 = new BHSDCodec(5, 64, 0, 1);
    public static final BHSDCodec UNSIGNED5 = new BHSDCodec(5, 64);
    public int lastBandLength;

    public int check(int i, InputStream inputStream) throws Pack200Exception {
        if (inputStream instanceof k4) {
            k4 k4Var = (k4) inputStream;
            long count = k4Var.getCount();
            long maxLength = k4Var.getMaxLength();
            if (maxLength > -1) {
                long j = maxLength - count;
                if (count < -1) {
                    throw new Pack200Exception(String.format("Can't read beyond end of stream (n = %,d, count = %,d, maxLength = %,d, remaining = %,d)", Integer.valueOf(i), Long.valueOf(count), Long.valueOf(maxLength), Long.valueOf(j)));
                }
                if (i > j) {
                    throw new Pack200Exception(String.format("Can't read beyond end of stream (n = %,d, count = %,d, maxLength = %,d, remaining = %,d)", Integer.valueOf(i), Long.valueOf(count), Long.valueOf(maxLength), Long.valueOf(j)));
                }
            }
        }
        return i;
    }

    public abstract int decode(InputStream inputStream);

    public abstract int decode(InputStream inputStream, long j);

    public int[] decodeInts(int i, InputStream inputStream, int i2) {
        int[] iArr = new int[check(i, inputStream) + 1];
        iArr[0] = i2;
        for (int i3 = 1; i3 < i + 1; i3++) {
            i2 = decode(inputStream, i2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public abstract byte[] encode(int i);

    public abstract byte[] encode(int i, int i2);

    public byte[] encode(int[] iArr) {
        int length = iArr.length;
        byte[][] bArr = new byte[length][];
        int i = 0;
        int length2 = 0;
        while (i < iArr.length) {
            byte[] bArrEncode = encode(iArr[i], i > 0 ? iArr[i - 1] : 0);
            bArr[i] = bArrEncode;
            length2 += bArrEncode.length;
            i++;
        }
        byte[] bArr2 = new byte[length2];
        int length3 = 0;
        for (int i2 = 0; i2 < length; i2++) {
            byte[] bArr3 = bArr[i2];
            System.arraycopy(bArr3, 0, bArr2, length3, bArr3.length);
            length3 += bArr3.length;
        }
        return bArr2;
    }

    public int[] decodeInts(int i, InputStream inputStream) {
        this.lastBandLength = 0;
        int[] iArr = new int[check(i, inputStream)];
        int iDecode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iDecode = decode(inputStream, iDecode);
            iArr[i2] = iDecode;
        }
        return iArr;
    }
}
