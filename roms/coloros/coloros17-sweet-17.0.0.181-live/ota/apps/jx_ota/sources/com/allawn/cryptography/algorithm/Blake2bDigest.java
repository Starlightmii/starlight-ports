package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.util.PackUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Blake2bDigest {
    private static final int BITS_IN_WORD = 64;
    private static final long[] BLAKE2B_IV = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    private static final byte[][] BLAKE2B_SIGMA = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};
    private static final int BLOCK_BYTES = 128;
    private static final int DEFAULT_DIGEST_LENGTH = 64;
    private static final int R1 = 32;
    private static final int R2 = 24;
    private static final int R3 = 16;
    private static final int R4 = 63;
    private static final int ROUNDS_IN_F = 12;
    private final long[] compressM;
    private final long[] compressV;
    private final byte[] mBuffer;
    private int mBufferPos;
    private final int mDigestLength;
    private final long[] mH;
    private byte[] mKey;
    private final long[] mT;

    public Blake2bDigest() {
        this(64);
    }

    private void G(long[] jArr, int i9, int i10, int i11, int i12, long j2, long j3) {
        long j4 = jArr[i9] + jArr[i10] + j2;
        jArr[i9] = j4;
        long jRotateRight = rotateRight(jArr[i12] ^ j4, 32);
        jArr[i12] = jRotateRight;
        long j10 = jArr[i11] + jRotateRight;
        jArr[i11] = j10;
        long jRotateRight2 = rotateRight(jArr[i10] ^ j10, 24);
        jArr[i10] = jRotateRight2;
        long j11 = jArr[i9] + jRotateRight2 + j3;
        jArr[i9] = j11;
        long jRotateRight3 = rotateRight(jArr[i12] ^ j11, 16);
        jArr[i12] = jRotateRight3;
        long j12 = jArr[i11] + jRotateRight3;
        jArr[i11] = j12;
        jArr[i10] = rotateRight(jArr[i10] ^ j12, 63);
    }

    private void compress(byte[] bArr, int i9, boolean z10) {
        Arrays.fill(this.compressV, 0L);
        Arrays.fill(this.compressM, 0L);
        int i10 = 0;
        System.arraycopy(this.mH, 0, this.compressV, 0, 8);
        System.arraycopy(BLAKE2B_IV, 0, this.compressV, 8, 8);
        long[] jArr = this.compressV;
        long j2 = jArr[12];
        long[] jArr2 = this.mT;
        jArr[12] = j2 ^ jArr2[0];
        jArr[13] = jArr[13] ^ jArr2[1];
        if (z10) {
            jArr[14] = ~jArr[14];
        }
        for (int i11 = 0; i11 < 16; i11++) {
            this.compressM[i11] = PackUtil.littleEndianToLong(bArr, (i11 * 8) + i9);
        }
        int i12 = 0;
        while (i12 < 12) {
            long[] jArr3 = this.compressV;
            long[] jArr4 = this.compressM;
            byte[][] bArr2 = BLAKE2B_SIGMA;
            byte[] bArr3 = bArr2[i12];
            int i13 = i12;
            G(jArr3, 0, 4, 8, 12, jArr4[bArr3[0]], jArr4[bArr3[1]]);
            long[] jArr5 = this.compressV;
            long[] jArr6 = this.compressM;
            byte[] bArr4 = bArr2[i13];
            G(jArr5, 1, 5, 9, 13, jArr6[bArr4[2]], jArr6[bArr4[3]]);
            long[] jArr7 = this.compressV;
            long[] jArr8 = this.compressM;
            byte[] bArr5 = bArr2[i13];
            G(jArr7, 2, 6, 10, 14, jArr8[bArr5[4]], jArr8[bArr5[5]]);
            long[] jArr9 = this.compressV;
            long[] jArr10 = this.compressM;
            byte[] bArr6 = bArr2[i13];
            G(jArr9, 3, 7, 11, 15, jArr10[bArr6[6]], jArr10[bArr6[7]]);
            long[] jArr11 = this.compressV;
            long[] jArr12 = this.compressM;
            byte[] bArr7 = bArr2[i13];
            G(jArr11, 0, 5, 10, 15, jArr12[bArr7[8]], jArr12[bArr7[9]]);
            long[] jArr13 = this.compressV;
            long[] jArr14 = this.compressM;
            byte[] bArr8 = bArr2[i13];
            G(jArr13, 1, 6, 11, 12, jArr14[bArr8[10]], jArr14[bArr8[11]]);
            long[] jArr15 = this.compressV;
            long[] jArr16 = this.compressM;
            byte[] bArr9 = bArr2[i13];
            G(jArr15, 2, 7, 8, 13, jArr16[bArr9[12]], jArr16[bArr9[13]]);
            long[] jArr17 = this.compressV;
            long[] jArr18 = this.compressM;
            byte[] bArr10 = bArr2[i13];
            G(jArr17, 3, 4, 9, 14, jArr18[bArr10[14]], jArr18[bArr10[15]]);
            i12 = i13 + 1;
        }
        while (true) {
            long[] jArr19 = this.mH;
            if (i10 >= jArr19.length) {
                return;
            }
            long j3 = jArr19[i10];
            long[] jArr20 = this.compressV;
            jArr19[i10] = (j3 ^ jArr20[i10]) ^ jArr20[i10 + 8];
            i10++;
        }
    }

    private void engineDigest(byte[] bArr, byte[] bArr2, int i9, int i10) {
        if (bArr == null || bArr.length == 0) {
            long[] jArr = this.mT;
            long j2 = jArr[0];
            int i11 = this.mBufferPos;
            long j3 = j2 + ((long) i11);
            jArr[0] = j3;
            if (j3 == 0 && i11 > 0) {
                jArr[1] = jArr[1] + 1;
            }
            compress(this.mBuffer, 0, true);
        } else {
            engineUpdate(bArr, 0, bArr.length, true);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i9 + i12] = (byte) ((this.mH[i12 >> 3] >> ((i12 & 7) * 8)) & 255);
        }
        reset();
    }

    private void engineUpdate(byte[] bArr, int i9, int i10, boolean z10) {
        int i11;
        int i12 = this.mBufferPos;
        if (i12 != 0) {
            int i13 = 128 - i12;
            if (i13 >= i10) {
                System.arraycopy(bArr, i9, this.mBuffer, i12, i10);
                int i14 = this.mBufferPos + i10;
                this.mBufferPos = i14;
                if (z10) {
                    long[] jArr = this.mT;
                    long j2 = jArr[0] + ((long) i14);
                    jArr[0] = j2;
                    if (j2 == 0) {
                        jArr[1] = jArr[1] + 1;
                    }
                    compress(this.mBuffer, 0, true);
                    this.mBufferPos = 0;
                    Arrays.fill(this.mBuffer, (byte) 0);
                    return;
                }
                return;
            }
            System.arraycopy(bArr, i9, this.mBuffer, i12, i13);
            long[] jArr2 = this.mT;
            long j3 = jArr2[0] + 128;
            jArr2[0] = j3;
            if (j3 == 0) {
                jArr2[1] = jArr2[1] + 1;
            }
            compress(this.mBuffer, 0, false);
            this.mBufferPos = 0;
            Arrays.fill(this.mBuffer, (byte) 0);
            i11 = i10 - i13;
        } else {
            i11 = i10;
        }
        while (i11 > BLOCK_BYTES) {
            long[] jArr3 = this.mT;
            long j4 = jArr3[0] + 128;
            jArr3[0] = j4;
            if (j4 == 0) {
                jArr3[1] = jArr3[1] + 1;
            }
            compress(bArr, (i9 + i10) - i11, false);
            i11 -= 128;
        }
        System.arraycopy(bArr, (i9 + i10) - i11, this.mBuffer, 0, i11);
        this.mBufferPos = i11;
        if (z10) {
            long[] jArr4 = this.mT;
            long j10 = jArr4[0] + ((long) i11);
            jArr4[0] = j10;
            if (j10 == 0) {
                jArr4[1] = jArr4[1] + 1;
            }
            compress(this.mBuffer, 0, true);
        }
    }

    private void init() {
        byte[] bArr = this.mKey;
        int length = bArr != null ? bArr.length : 0;
        System.arraycopy(BLAKE2B_IV, 0, this.mH, 0, 8);
        long[] jArr = this.mH;
        jArr[0] = ((((long) length) << 8) ^ (jArr[0] ^ 16842752)) ^ ((long) this.mDigestLength);
        long[] jArr2 = this.mT;
        jArr2[0] = 0;
        jArr2[1] = 0;
        this.mBufferPos = 0;
        for (int i9 = length; i9 < BLOCK_BYTES; i9++) {
            this.mBuffer[i9] = 0;
        }
        if (length > 0) {
            System.arraycopy(this.mKey, 0, this.mBuffer, 0, length);
            this.mBufferPos = BLOCK_BYTES;
        }
    }

    private static long rotateRight(long j2, int i9) {
        return (j2 << (-i9)) ^ (j2 >>> i9);
    }

    public int digest(byte[] bArr, int i9, int i10) {
        if (bArr == null) {
            throw new IllegalArgumentException("No output buffer given");
        }
        if (bArr.length - i9 < i10) {
            throw new IllegalArgumentException("Output buffer too small for specified offset and length");
        }
        engineDigest(null, bArr, i9, i10);
        return bArr.length;
    }

    public void reset() {
        Arrays.fill(this.mBuffer, (byte) 0);
        Arrays.fill(this.mH, 0L);
        Arrays.fill(this.mT, 0L);
        Arrays.fill(this.compressV, 0L);
        Arrays.fill(this.compressM, 0L);
        init();
    }

    public void update(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        update(bArr, 0, bArr.length);
    }

    public Blake2bDigest(int i9) {
        this(null, i9);
    }

    public void update(byte[] bArr, int i9, int i10) {
        if (bArr == null || i10 == 0) {
            return;
        }
        engineUpdate(bArr, i9, i10, false);
    }

    public Blake2bDigest(byte[] bArr, int i9) {
        if (i9 >= 1 && i9 <= 64) {
            if (bArr != null) {
                if (bArr.length <= 64) {
                    byte[] bArr2 = new byte[bArr.length];
                    this.mKey = bArr2;
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                } else {
                    throw new IllegalArgumentException("Invalid key length, required 0 to 64 bytes");
                }
            }
            this.mBuffer = new byte[BLOCK_BYTES];
            this.mH = new long[8];
            this.mT = new long[2];
            this.mDigestLength = i9;
            this.compressV = new long[16];
            this.compressM = new long[16];
            init();
            return;
        }
        throw new IllegalArgumentException("Invalid digest length, required 1 to 64 bytes");
    }

    public void update(byte b4) {
        update(new byte[]{b4});
    }

    public byte[] digest() {
        return digest(null);
    }

    public byte[] digest(byte[] bArr) {
        int i9 = this.mDigestLength;
        byte[] bArr2 = new byte[i9];
        engineDigest(bArr, bArr2, 0, i9);
        return bArr2;
    }
}
