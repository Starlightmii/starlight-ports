package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.util.PackUtil;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class SCrypt {
    private static final int MIN_SALT_LENGTH = 8;

    private static int R(int i9, int i10) {
        return (i9 >>> (-i10)) ^ (i9 << i10);
    }

    private static void check(byte[] bArr, byte[] bArr2, int i9, int i10, int i11, int i12) {
        if (bArr == null) {
            throw new IllegalArgumentException("Passphrase must be provided.");
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Salt must be provided.");
        }
        if (bArr2.length < 8) {
            throw new IllegalArgumentException("Salt must be at least 8 bytes long");
        }
        if (i9 <= 1 || !isPowerOf2(i9)) {
            throw new IllegalArgumentException("Iterations must be larger than 1 and a power of 2");
        }
        if (i10 == 1 && i9 >= 65536) {
            throw new IllegalArgumentException("Iterations must be less than 65536.");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("Block size must be at least 1");
        }
        int i13 = CborTagType.MAX_VALUE / (i10 * Segment.SHARE_MINIMUM);
        if (i11 >= 1 && i11 <= i13) {
            if (i12 < 1) {
                throw new IllegalArgumentException("Generated key length dkLen must be be at least 1.");
            }
            return;
        }
        throw new IllegalArgumentException("Parallelism must be at least 1 and not be greater than " + i13 + " (based on block size of " + i10 + ")");
    }

    public static byte[] generate(byte[] bArr, byte[] bArr2, int i9, int i10, int i11, int i12) throws EncryptException {
        try {
            check(bArr, bArr2, i9, i10, i11, i12);
            byte[] bArr3 = (byte[]) bArr.clone();
            int i13 = i10 * 128;
            PBKDF2 pbkdf2 = new PBKDF2(PBKDF2.PBKDF2Algorithm.PBKDF2_WITH_HMAC_SHA256);
            byte[] bArrGenerate = pbkdf2.generate(bArr3, (byte[]) bArr2.clone(), 1, i11 * i13);
            int[] iArr = new int[bArrGenerate.length >>> 2];
            PackUtil.littleEndianToInts(bArrGenerate, 0, iArr);
            int i14 = i13 >>> 2;
            for (int i15 = 0; i15 < i11; i15++) {
                scryptROMix(iArr, i15 * i14, i9, i10);
            }
            PackUtil.intsToLittleEndian(iArr, bArrGenerate, 0);
            return pbkdf2.generate(bArr3, bArrGenerate, 1, i12);
        } catch (InvalidKeyException | NoSuchAlgorithmException e3) {
            throw new EncryptException(e3);
        }
    }

    private static boolean isPowerOf2(int i9) {
        return (i9 & (i9 + (-1))) == 0;
    }

    private static void salsa20(int[] iArr, int[] iArr2) {
        int i9;
        int[] iArr3 = (int[]) iArr.clone();
        int i10 = 8;
        while (true) {
            if (i10 <= 0) {
                break;
            }
            int iR = iArr3[4] ^ R(iArr3[0] + iArr3[12], 7);
            iArr3[4] = iR;
            int iR2 = R(iR + iArr3[0], 9) ^ iArr3[8];
            iArr3[8] = iR2;
            int iR3 = R(iR2 + iArr3[4], 13) ^ iArr3[12];
            iArr3[12] = iR3;
            iArr3[0] = R(iR3 + iArr3[8], 18) ^ iArr3[0];
            int iR4 = iArr3[9] ^ R(iArr3[5] + iArr3[1], 7);
            iArr3[9] = iR4;
            int iR5 = R(iR4 + iArr3[5], 9) ^ iArr3[13];
            iArr3[13] = iR5;
            int iR6 = R(iR5 + iArr3[9], 13) ^ iArr3[1];
            iArr3[1] = iR6;
            iArr3[5] = R(iR6 + iArr3[13], 18) ^ iArr3[5];
            int iR7 = iArr3[14] ^ R(iArr3[10] + iArr3[6], 7);
            iArr3[14] = iR7;
            int iR8 = iArr3[2] ^ R(iR7 + iArr3[10], 9);
            iArr3[2] = iR8;
            int iR9 = iArr3[6] ^ R(iR8 + iArr3[14], 13);
            iArr3[6] = iR9;
            iArr3[10] = iArr3[10] ^ R(iR9 + iArr3[2], 18);
            int iR10 = iArr3[3] ^ R(iArr3[15] + iArr3[11], 7);
            iArr3[3] = iR10;
            int iR11 = iArr3[7] ^ R(iR10 + iArr3[15], 9);
            iArr3[7] = iR11;
            int iR12 = iArr3[11] ^ R(iR11 + iArr3[3], 13);
            iArr3[11] = iR12;
            iArr3[15] = iArr3[15] ^ R(iR12 + iArr3[7], 18);
            int iR13 = iArr3[1] ^ R(iArr3[0] + iArr3[3], 7);
            iArr3[1] = iR13;
            int iR14 = R(iR13 + iArr3[0], 9) ^ iArr3[2];
            iArr3[2] = iR14;
            int iR15 = R(iR14 + iArr3[1], 13) ^ iArr3[3];
            iArr3[3] = iR15;
            iArr3[0] = R(iR15 + iArr3[2], 18) ^ iArr3[0];
            int iR16 = iArr3[6] ^ R(iArr3[5] + iArr3[4], 7);
            iArr3[6] = iR16;
            int iR17 = R(iR16 + iArr3[5], 9) ^ iArr3[7];
            iArr3[7] = iR17;
            int iR18 = R(iR17 + iArr3[6], 13) ^ iArr3[4];
            iArr3[4] = iR18;
            iArr3[5] = R(iR18 + iArr3[7], 18) ^ iArr3[5];
            int iR19 = iArr3[11] ^ R(iArr3[10] + iArr3[9], 7);
            iArr3[11] = iR19;
            int iR20 = R(iR19 + iArr3[10], 9) ^ iArr3[8];
            iArr3[8] = iR20;
            int iR21 = R(iR20 + iArr3[11], 13) ^ iArr3[9];
            iArr3[9] = iR21;
            iArr3[10] = R(iR21 + iArr3[8], 18) ^ iArr3[10];
            int iR22 = iArr3[12] ^ R(iArr3[15] + iArr3[14], 7);
            iArr3[12] = iR22;
            int iR23 = R(iR22 + iArr3[15], 9) ^ iArr3[13];
            iArr3[13] = iR23;
            int iR24 = R(iR23 + iArr3[12], 13) ^ iArr3[14];
            iArr3[14] = iR24;
            iArr3[15] = R(iR24 + iArr3[13], 18) ^ iArr3[15];
            i10 -= 2;
        }
        for (i9 = 0; i9 < 16; i9++) {
            iArr2[i9] = iArr3[i9] + iArr[i9];
        }
    }

    private static void scryptBlockMix(int[] iArr, int i9, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i10;
        System.arraycopy(iArr, iArr.length - 16, iArr2, 0, iArr2.length);
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9 * 2) {
            xor(iArr2, iArr, i11 * 16, iArr3);
            salsa20(iArr3, iArr2);
            if (i11 % 2 == 0) {
                i10 = i12;
            } else {
                i10 = i12 + 1;
                i12 = i9 + i12;
            }
            System.arraycopy(iArr2, 0, iArr4, i12 * iArr2.length, iArr2.length);
            i11++;
            i12 = i10;
        }
    }

    private static void scryptROMix(int[] iArr, int i9, int i10, int i11) {
        int i12 = i11 * 32;
        int[] iArr2 = new int[i12];
        System.arraycopy(iArr, i9, iArr2, 0, i12);
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int[][] iArr6 = new int[i10][];
        int i13 = 0;
        while (i13 < i10) {
            iArr6[i13] = iArr2;
            int[] iArr7 = new int[i12];
            scryptBlockMix(iArr2, i11, iArr4, iArr5, iArr7);
            i13++;
            iArr2 = iArr7;
        }
        for (int i14 = 0; i14 < i10; i14++) {
            xor(iArr2, iArr6[Math.floorMod(iArr2[i12 - 16], i10)], 0, iArr3);
            scryptBlockMix(iArr3, i11, iArr4, iArr5, iArr2);
        }
        System.arraycopy(iArr2, 0, iArr, i9, i12);
    }

    private static void xor(int[] iArr, int[] iArr2, int i9, int[] iArr3) {
        for (int i10 = 0; i10 < iArr3.length; i10++) {
            iArr3[i10] = iArr[i10] ^ iArr2[i9 + i10];
        }
    }
}
