package org.apache.commons.compress.harmony.pack200;

import java.io.InputStream;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.io.input.BoundedInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class Codec {
    public static final BHSDCodec BCI5 = new BHSDCodec(5, 4);
    public static final BHSDCodec BRANCH5 = new BHSDCodec(5, 4, 2);
    public static final BHSDCodec BYTE1 = new BHSDCodec(1, CpioConstants.C_IRUSR);
    public static final BHSDCodec CHAR3 = new BHSDCodec(3, 128);
    public static final BHSDCodec DELTA5 = new BHSDCodec(5, 64, 1, 1);
    public static final BHSDCodec MDELTA5 = new BHSDCodec(5, 64, 2, 1);
    public static final BHSDCodec SIGNED5 = new BHSDCodec(5, 64, 1);
    public static final BHSDCodec UDELTA5 = new BHSDCodec(5, 64, 0, 1);
    public static final BHSDCodec UNSIGNED5 = new BHSDCodec(5, 64);
    public int lastBandLength;

    public int check(int i7, InputStream inputStream) throws Pack200Exception {
        if (inputStream instanceof BoundedInputStream) {
            BoundedInputStream boundedInputStream = (BoundedInputStream) inputStream;
            long count = boundedInputStream.getCount();
            long maxLength = boundedInputStream.getMaxLength();
            if (maxLength > -1) {
                long j = maxLength - count;
                if (count < -1) {
                    throw new Pack200Exception(String.format("Can't read beyond end of stream (n = %,d, count = %,d, maxLength = %,d, remaining = %,d)", Integer.valueOf(i7), Long.valueOf(count), Long.valueOf(maxLength), Long.valueOf(j)));
                }
                if (i7 > j) {
                    throw new Pack200Exception(String.format("Can't read beyond end of stream (n = %,d, count = %,d, maxLength = %,d, remaining = %,d)", Integer.valueOf(i7), Long.valueOf(count), Long.valueOf(maxLength), Long.valueOf(j)));
                }
            }
        }
        return i7;
    }

    public abstract int decode(InputStream inputStream);

    public abstract int decode(InputStream inputStream, long j);

    public int[] decodeInts(int i7, InputStream inputStream) {
        this.lastBandLength = 0;
        int[] iArr = new int[check(i7, inputStream)];
        int iDecode = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            iDecode = decode(inputStream, iDecode);
            iArr[i10] = iDecode;
        }
        return iArr;
    }

    public abstract byte[] encode(int i7);

    public abstract byte[] encode(int i7, int i10);

    public byte[] encode(int[] iArr) {
        int length = iArr.length;
        byte[][] bArr = new byte[length][];
        int i7 = 0;
        int length2 = 0;
        while (i7 < iArr.length) {
            byte[] bArrEncode = encode(iArr[i7], i7 > 0 ? iArr[i7 - 1] : 0);
            bArr[i7] = bArrEncode;
            length2 += bArrEncode.length;
            i7++;
        }
        byte[] bArr2 = new byte[length2];
        int length3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            byte[] bArr3 = bArr[i10];
            System.arraycopy(bArr3, 0, bArr2, length3, bArr3.length);
            length3 += bArr3.length;
        }
        return bArr2;
    }

    public int[] decodeInts(int i7, InputStream inputStream, int i10) {
        int[] iArr = new int[check(i7, inputStream) + 1];
        iArr[0] = i10;
        for (int i11 = 1; i11 < i7 + 1; i11++) {
            i10 = decode(inputStream, i10);
            iArr[i11] = i10;
        }
        return iArr;
    }
}
