package com.allawn.cryptography.ec;

import androidx.view.e;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.util.PackUtil;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class HashToCurve {

    public static class HashToFieldParameters {
        private byte[] DST;
        private String expandMessageFunc;
        private String expandMessageInternalFunc;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f3049l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f3050m;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private BigInteger f3051p;

        public void clearDST() {
            byte[] bArr = this.DST;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
        }

        public void setDST(byte[] bArr) {
            this.DST = bArr;
        }

        public void setExpandMessageFunc(String str) {
            this.expandMessageFunc = str;
        }

        public void setExpandMessageInternalFunc(String str) {
            this.expandMessageInternalFunc = str;
        }

        public void setL(int i9) {
            this.f3049l = i9;
        }

        public void setM(int i9) {
            this.f3050m = i9;
        }

        public void setP(BigInteger bigInteger) {
            this.f3051p = bigInteger;
        }
    }

    public static class MapToCurveParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BigInteger f3052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f3053b;

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        private BigInteger f3054c1;

        /* JADX INFO: renamed from: c2, reason: collision with root package name */
        private BigInteger f3055c2;
        private String mapToCurveFunc;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private BigInteger f3056p;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private BigInteger f3057z;

        public void setA(BigInteger bigInteger) {
            this.f3052a = bigInteger;
        }

        public void setB(BigInteger bigInteger) {
            this.f3053b = bigInteger;
        }

        public void setC1(BigInteger bigInteger) {
            this.f3054c1 = bigInteger;
        }

        public void setC2(BigInteger bigInteger) {
            this.f3055c2 = bigInteger;
        }

        public void setMapToCurveFunc(String str) {
            this.mapToCurveFunc = str;
        }

        public void setP(BigInteger bigInteger) {
            this.f3056p = bigInteger;
        }

        public void setZ(BigInteger bigInteger) {
            this.f3057z = bigInteger;
        }
    }

    public static ECPoint clearCofactor(EllipticCurve ellipticCurve, BigInteger bigInteger, ECPoint eCPoint) {
        return EllipticCurveOverFpHelper.multiply1(ellipticCurve, bigInteger, eCPoint);
    }

    public static BigInteger cmov(BigInteger bigInteger, BigInteger bigInteger2, boolean z10) {
        return z10 ? bigInteger2 : bigInteger;
    }

    public static byte[] expandMessage(byte[] bArr, byte[] bArr2, int i9, String str, String str2) throws NoSuchAlgorithmException, DigestException {
        if (HashingToEllipticCurves.EXPAND_MESSAGE_XMD.equals(str)) {
            return expandMessageXmd(bArr, bArr2, i9, str2);
        }
        throw new NoSuchAlgorithmException(e.l(str, " not available"));
    }

    public static byte[] expandMessageXmd(byte[] bArr, byte[] bArr2, int i9, String str) throws NoSuchAlgorithmException, DigestException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int digestLength = messageDigest.getDigestLength();
        int sHABlockSize = HashUtil.getSHABlockSize(str);
        byte[] bArr3 = new byte[bArr.length + sHABlockSize + 3 + bArr2.length + 1];
        System.arraycopy(bArr, 0, bArr3, sHABlockSize, bArr.length);
        int length = sHABlockSize + bArr.length;
        int iCeil = (int) Math.ceil(((double) i9) / ((double) digestLength));
        if (iCeil > 255 || i9 > 65535 || bArr2.length > 255) {
            StringBuilder sbT = e.t("Argument too large. ell=", iCeil, ", lenInBytes=", i9, ", DST.length=");
            sbT.append(bArr2.length);
            throw new IllegalArgumentException(sbT.toString());
        }
        PackUtil.i2osp(i9, 2, bArr3, length);
        int i10 = length + 3;
        System.arraycopy(bArr2, 0, bArr3, i10, bArr2.length);
        int length2 = i10 + bArr2.length;
        byte[] bArr4 = new byte[1];
        PackUtil.i2osp(bArr2.length, 1, bArr4, 0);
        System.arraycopy(bArr4, 0, bArr3, length2, 1);
        byte[] bArrHash = hash(messageDigest, bArr3);
        byte[] bArrHash2 = hash(messageDigest, bArrHash, new byte[]{1}, bArr2, bArr4);
        byte[] bArr5 = new byte[i9];
        System.arraycopy(bArrHash2, 0, bArr5, 0, bArrHash2.length);
        byte[] bArr6 = new byte[1];
        for (int i11 = 2; i11 <= iCeil; i11++) {
            PackUtil.i2osp(i11, 1, bArr6, 0);
            hash(messageDigest, bArrHash2, 0, strXor(bArrHash, bArrHash2), bArr6, bArr2, bArr4);
            int length3 = (i11 - 1) * bArrHash2.length;
            System.arraycopy(bArrHash2, 0, bArr5, length3, Math.min(bArrHash2.length, i9 - length3));
        }
        return bArr5;
    }

    public static ECPoint genericSswu(BigInteger bigInteger, MapToCurveParameters mapToCurveParameters) {
        BigInteger bigInteger2 = mapToCurveParameters.f3052a;
        BigInteger bigInteger3 = mapToCurveParameters.f3053b;
        BigInteger bigInteger4 = mapToCurveParameters.f3056p;
        BigInteger bigInteger5 = mapToCurveParameters.f3057z;
        BigInteger bigIntegerMod = mapToCurveParameters.f3054c1;
        BigInteger bigIntegerDivide = mapToCurveParameters.f3055c2;
        if (bigIntegerMod == null) {
            bigIntegerMod = EllipticCurveOverFpHelper.negate(bigInteger4, bigInteger3).divide(bigInteger2).mod(bigInteger4);
        }
        if (bigIntegerDivide == null) {
            bigIntegerDivide = EllipticCurveOverFpHelper.negate(bigInteger4, BigInteger.ONE).divide(bigInteger5);
        }
        BigInteger bigIntegerMultiply = bigInteger5.multiply(bigInteger.pow(2));
        BigInteger bigIntegerPow = bigIntegerMultiply.pow(2);
        BigInteger bigIntegerInverse = EllipticCurveOverFpHelper.inverse(bigInteger4, bigIntegerMultiply.add(bigIntegerPow));
        BigInteger bigIntegerMod2 = cmov(bigIntegerInverse.add(BigInteger.ONE), bigIntegerDivide, bigIntegerInverse.signum() == 0).multiply(bigIntegerMod).mod(bigInteger4);
        BigInteger bigIntegerAdd = bigIntegerMod2.pow(2).add(bigInteger2).multiply(bigIntegerMod2).add(bigInteger3);
        BigInteger bigIntegerMod3 = bigIntegerMultiply.multiply(bigIntegerMod2).mod(bigInteger4);
        BigInteger bigIntegerMultiply2 = bigIntegerAdd.multiply(bigIntegerMultiply.multiply(bigIntegerPow));
        boolean zIsSquare = isSquare(bigInteger4, bigIntegerAdd);
        BigInteger bigIntegerCmov = cmov(bigIntegerMod3, bigIntegerMod2, zIsSquare);
        BigInteger bigIntegerSqrt = EllipticCurveOverFpHelper.sqrt(cmov(bigIntegerMultiply2, bigIntegerAdd, zIsSquare), bigInteger4);
        return new ECPoint(bigIntegerCmov, cmov(EllipticCurveOverFpHelper.negate(bigInteger4, bigIntegerSqrt), bigIntegerSqrt, sgn0MEq1(bigInteger).compareTo(sgn0MEq1(bigIntegerSqrt)) == 0));
    }

    private static byte[] hash(MessageDigest messageDigest, byte[]... bArr) throws DigestException {
        byte[] bArr2 = new byte[messageDigest.getDigestLength()];
        hash(messageDigest, bArr2, 0, bArr);
        return bArr2;
    }

    public static BigInteger[][] hashToField(byte[] bArr, int i9, HashToFieldParameters hashToFieldParameters) throws NoSuchAlgorithmException, DigestException {
        int i10 = hashToFieldParameters.f3050m;
        int i11 = hashToFieldParameters.f3049l;
        BigInteger bigInteger = hashToFieldParameters.f3051p;
        byte[] bArrExpandMessage = expandMessage(bArr, hashToFieldParameters.DST, i9 * i10 * i11, hashToFieldParameters.expandMessageFunc, hashToFieldParameters.expandMessageInternalFunc);
        BigInteger[][] bigIntegerArr = (BigInteger[][]) Array.newInstance((Class<?>) BigInteger.class, i9, i10);
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 < i9; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                subStr(bArrExpandMessage, ((i12 * i10) + i13) * i11, i11, bArr2);
                bigIntegerArr[i12][i13] = os2ip(bArr2).mod(bigInteger);
            }
        }
        return bigIntegerArr;
    }

    private static boolean isSquare(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerLegendre = legendre(bigInteger, bigInteger2);
        return bigIntegerLegendre.signum() == 0 || bigIntegerLegendre.compareTo(BigInteger.ONE) == 0;
    }

    private static BigInteger legendre(BigInteger bigInteger, BigInteger bigInteger2) {
        return EllipticCurveOverFpHelper.pow(mod(bigInteger2, bigInteger), bigInteger.subtract(BigInteger.ONE).divide(BigInteger.valueOf(2L)), bigInteger);
    }

    public static ECPoint mapToCurve(BigInteger bigInteger, MapToCurveParameters mapToCurveParameters) throws NoSuchAlgorithmException {
        if (HashingToEllipticCurves.METHOD_SIMPLIFIED_SWU.equals(mapToCurveParameters.mapToCurveFunc)) {
            return genericSswu(bigInteger, mapToCurveParameters);
        }
        throw new NoSuchAlgorithmException(mapToCurveParameters.mapToCurveFunc + " not available");
    }

    private static BigInteger mod(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger.mod(bigInteger2).add(bigInteger2).mod(bigInteger2);
    }

    private static BigInteger os2ip(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static BigInteger sgn0MEq1(BigInteger bigInteger) {
        return bigInteger.mod(BigInteger.valueOf(2L));
    }

    private static byte[] strXor(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
        }
        return bArr3;
    }

    private static void subStr(byte[] bArr, int i9, int i10, byte[] bArr2) {
        if (i9 + i10 > bArr.length || i10 < bArr2.length) {
            throw new RuntimeException();
        }
        System.arraycopy(bArr, i9, bArr2, 0, i10);
    }

    private static void hash(MessageDigest messageDigest, byte[] bArr, int i9, byte[]... bArr2) throws DigestException {
        messageDigest.reset();
        for (byte[] bArr3 : bArr2) {
            messageDigest.update(bArr3);
        }
        messageDigest.digest(bArr, i9, messageDigest.getDigestLength());
    }
}
