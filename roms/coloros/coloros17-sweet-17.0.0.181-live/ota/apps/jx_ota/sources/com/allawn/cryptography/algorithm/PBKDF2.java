package com.allawn.cryptography.algorithm;

import java.lang.reflect.Array;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class PBKDF2 {
    private static final int MIN_SALT_LENGTH = 8;
    private final PBKDF2Algorithm mAlgorithm;
    private Mac mMac;

    public enum PBKDF2Algorithm {
        PBKDF2_WITH_HMAC_SHA224("HmacSHA224"),
        PBKDF2_WITH_HMAC_SHA256("HmacSHA256"),
        PBKDF2_WITH_HMAC_SHA384("HmacSHA384"),
        PBKDF2_WITH_HMAC_SHA512("HmacSHA512");

        private final String mValue;

        PBKDF2Algorithm(String str) {
            this.mValue = str;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    public PBKDF2(PBKDF2Algorithm pBKDF2Algorithm) {
        this.mAlgorithm = pBKDF2Algorithm;
    }

    private static byte[] connect(byte[] bArr, byte[] bArr2) {
        return connect(bArr, bArr2, bArr2.length);
    }

    private static byte[] encodeInteger(int i9) {
        return new byte[]{(byte) ((i9 >> 24) & 255), (byte) ((i9 >> 16) & 255), (byte) ((i9 >> 8) & 255), (byte) (i9 & 255)};
    }

    private byte[] f(byte[] bArr, int i9, int i10) throws InvalidKeyException {
        byte[] bArr2 = new byte[this.mMac.getMacLength()];
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 2, this.mMac.getMacLength());
        prf(connect(bArr, encodeInteger(i10)), bArr3[0]);
        byte[] bArr4 = bArr3[0];
        System.arraycopy(bArr4, 0, bArr2, 0, bArr4.length);
        for (int i11 = 1; i11 < i9; i11++) {
            byte[] bArr5 = bArr3[(i11 - 1) % 2];
            byte[] bArr6 = bArr3[i11 % 2];
            prf(bArr5, bArr6);
            xor(bArr2, bArr6, bArr2);
        }
        return bArr2;
    }

    private void prf(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        this.mMac.reset();
        this.mMac.update(bArr);
        try {
            this.mMac.doFinal(bArr2, 0);
        } catch (ShortBufferException e3) {
            throw new InvalidKeyException(e3);
        }
    }

    private static void xor(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
        }
    }

    public byte[] generate(byte[] bArr, byte[] bArr2, int i9, int i10) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr3 = bArr == null ? new byte[0] : (byte[]) bArr.clone();
        if (bArr2 == null) {
            throw new NullPointerException("the salt parameter must be non-null");
        }
        if (bArr2.length < 8) {
            throw new IllegalArgumentException("Salt must be at least 8 bytes long");
        }
        byte[] bArr4 = (byte[]) bArr2.clone();
        if (i9 <= 0) {
            throw new IllegalArgumentException("invalid iterationCount value");
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException("invalid keyLength value");
        }
        if (this.mMac == null) {
            PBKDF2Algorithm pBKDF2Algorithm = this.mAlgorithm;
            if (pBKDF2Algorithm == null) {
                throw new NullPointerException("the PBKDF2 algorithm must be non-null");
            }
            this.mMac = Mac.getInstance(pBKDF2Algorithm.getValue());
        }
        int macLength = this.mMac.getMacLength();
        int iCeil = (int) Math.ceil(((double) i10) / ((double) macLength));
        int i11 = i10 - ((iCeil - 1) * macLength);
        int i12 = 1;
        if (bArr3.length == 0) {
            this.mMac.init(new SecretKeySpec(new byte[1], this.mAlgorithm.getValue()));
        } else {
            this.mMac.init(new SecretKeySpec(bArr3, this.mAlgorithm.getValue()));
        }
        byte[] bArrConnect = new byte[0];
        while (i12 <= iCeil) {
            byte[] bArrF = f(bArr4, i9, i12);
            bArrConnect = i12 == iCeil ? connect(bArrConnect, bArrF, i11) : connect(bArrConnect, bArrF);
            i12++;
        }
        return bArrConnect;
    }

    private static byte[] connect(byte[] bArr, byte[] bArr2, int i9) {
        byte[] bArr3 = new byte[bArr.length + i9];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, i9);
        return bArr3;
    }
}
