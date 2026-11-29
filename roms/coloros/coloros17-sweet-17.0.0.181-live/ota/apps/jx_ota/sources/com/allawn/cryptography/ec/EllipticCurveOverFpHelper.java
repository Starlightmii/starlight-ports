package com.allawn.cryptography.ec;

import com.allawn.cryptography.util.PackUtil;
import java.math.BigInteger;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: classes.dex */
public class EllipticCurveOverFpHelper {
    public static ECPoint add(EllipticCurve ellipticCurve, ECPoint eCPoint, ECPoint eCPoint2) throws InvalidKeySpecException {
        if (!isOnCurve(ellipticCurve, eCPoint)) {
            throw new InvalidKeySpecException("Point A not on curve");
        }
        if (isOnCurve(ellipticCurve, eCPoint2)) {
            return add1(ellipticCurve, eCPoint, eCPoint2);
        }
        throw new InvalidKeySpecException("Point B not on curve");
    }

    public static ECPoint add1(EllipticCurve ellipticCurve, ECPoint eCPoint, ECPoint eCPoint2) {
        if (eCPoint.equals(eCPoint2)) {
            return dbl1(ellipticCurve, eCPoint);
        }
        if (isInfinity(eCPoint)) {
            return eCPoint2;
        }
        if (isInfinity(eCPoint2)) {
            return eCPoint;
        }
        BigInteger p6 = ((ECFieldFp) ellipticCurve.getField()).getP();
        if (eCPoint.getAffineX().equals(eCPoint2.getAffineX()) && eCPoint.getAffineY().equals(negate(p6, eCPoint2.getAffineY()))) {
            return ECPoint.POINT_INFINITY;
        }
        BigInteger bigIntegerMultiply = eCPoint2.getAffineY().subtract(eCPoint.getAffineY()).multiply(eCPoint2.getAffineX().subtract(eCPoint.getAffineX()).modInverse(p6));
        BigInteger bigIntegerSubtract = bigIntegerMultiply.pow(2).subtract(eCPoint.getAffineX()).subtract(eCPoint2.getAffineX());
        return new ECPoint(bigIntegerSubtract.mod(p6), bigIntegerMultiply.multiply(eCPoint.getAffineX().subtract(bigIntegerSubtract)).subtract(eCPoint.getAffineY()).mod(p6));
    }

    public static ECPoint dbl(EllipticCurve ellipticCurve, ECPoint eCPoint) throws InvalidKeySpecException {
        if (isOnCurve(ellipticCurve, eCPoint)) {
            return dbl1(ellipticCurve, eCPoint);
        }
        throw new InvalidKeySpecException("Point not on curve");
    }

    public static ECPoint dbl1(EllipticCurve ellipticCurve, ECPoint eCPoint) {
        if (isInfinity(eCPoint)) {
            return ECPoint.POINT_INFINITY;
        }
        BigInteger p6 = ((ECFieldFp) ellipticCurve.getField()).getP();
        BigInteger bigIntegerMultiply = eCPoint.getAffineX().pow(2).multiply(BigInteger.valueOf(3L)).add(ellipticCurve.getA()).multiply(eCPoint.getAffineY().multiply(BigInteger.valueOf(2L)).modInverse(p6));
        BigInteger bigIntegerSubtract = bigIntegerMultiply.pow(2).subtract(eCPoint.getAffineX()).subtract(eCPoint.getAffineX());
        return new ECPoint(bigIntegerSubtract.mod(p6), bigIntegerMultiply.multiply(eCPoint.getAffineX().subtract(bigIntegerSubtract)).subtract(eCPoint.getAffineY()).mod(p6));
    }

    public static ECPoint decodePoint(EllipticCurve ellipticCurve, byte[] bArr) throws InvalidKeySpecException {
        int fieldSize = (ellipticCurve.getField().getFieldSize() + 7) / 8;
        BigInteger p6 = ((ECFieldFp) ellipticCurve.getField()).getP();
        byte b4 = bArr[0];
        if (b4 == 2 || b4 == 3) {
            if (bArr.length != fieldSize + 1) {
                throw new InvalidKeySpecException("Incorrect length for compressed encoding");
            }
            BigInteger bigIntegerFromUnsignedByteArray = PackUtil.fromUnsignedByteArray(bArr, 1, fieldSize);
            if (bigIntegerFromUnsignedByteArray.signum() < 0 || bigIntegerFromUnsignedByteArray.compareTo(p6) >= 0) {
                throw new InvalidKeySpecException("x value invalid for current curve field element");
            }
            BigInteger bigIntegerSqrt = sqrt(bigIntegerFromUnsignedByteArray.pow(3).add(ellipticCurve.getA().multiply(bigIntegerFromUnsignedByteArray)).add(ellipticCurve.getB()).mod(p6), p6);
            if (bigIntegerSqrt.testBit(0) == (b4 == 2)) {
                bigIntegerSqrt = negate(p6, bigIntegerSqrt);
            }
            return new ECPoint(bigIntegerFromUnsignedByteArray, bigIntegerSqrt);
        }
        if (b4 != 4) {
            throw new InvalidKeySpecException("Invalid point encoding 0x" + Integer.toString(b4, 16));
        }
        if (bArr.length != (fieldSize * 2) + 1) {
            throw new InvalidKeySpecException("Incorrect length for compressed encoding");
        }
        BigInteger bigIntegerFromUnsignedByteArray2 = PackUtil.fromUnsignedByteArray(bArr, 1, fieldSize);
        if (bigIntegerFromUnsignedByteArray2.signum() < 0 || bigIntegerFromUnsignedByteArray2.compareTo(p6) >= 0) {
            throw new InvalidKeySpecException("x value invalid for current curve field element");
        }
        ECPoint eCPoint = new ECPoint(bigIntegerFromUnsignedByteArray2, PackUtil.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize));
        if (isOnCurve(ellipticCurve, eCPoint)) {
            return eCPoint;
        }
        throw new InvalidKeySpecException("Invalid point coordinates");
    }

    public static byte[] encodePoint(EllipticCurve ellipticCurve, ECPoint eCPoint, boolean z10) throws InvalidKeySpecException {
        if (isOnCurve(ellipticCurve, eCPoint)) {
            return encodePoint1(ellipticCurve, eCPoint, z10);
        }
        throw new InvalidKeySpecException("Point not on curve");
    }

    public static byte[] encodePoint1(EllipticCurve ellipticCurve, ECPoint eCPoint, boolean z10) {
        byte[] bArr;
        if (isInfinity(eCPoint)) {
            return new byte[1];
        }
        int fieldSize = (ellipticCurve.getField().getFieldSize() + 7) / 8;
        BigInteger affineX = eCPoint.getAffineX();
        BigInteger affineY = eCPoint.getAffineY();
        if (z10) {
            bArr = new byte[fieldSize + 1];
            if (affineY.testBit(0)) {
                bArr[0] = 3;
            } else {
                bArr[0] = 2;
            }
            byte[] byteArray = affineX.toByteArray();
            System.arraycopy(byteArray, byteArray.length > fieldSize ? byteArray.length - fieldSize : 0, bArr, (byteArray.length < fieldSize ? fieldSize - byteArray.length : 0) + 1, Math.min(byteArray.length, fieldSize));
        } else {
            bArr = new byte[(fieldSize * 2) + 1];
            bArr[0] = 4;
            byte[] byteArray2 = affineX.toByteArray();
            byte[] byteArray3 = affineY.toByteArray();
            System.arraycopy(byteArray2, byteArray2.length > fieldSize ? byteArray2.length - fieldSize : 0, bArr, (byteArray2.length < fieldSize ? fieldSize - byteArray2.length : 0) + 1, Math.min(byteArray2.length, fieldSize));
            System.arraycopy(byteArray3, byteArray3.length > fieldSize ? byteArray3.length - fieldSize : 0, bArr, (byteArray3.length < fieldSize ? fieldSize - byteArray3.length : 0) + 1 + fieldSize, Math.min(byteArray3.length, fieldSize));
        }
        return bArr;
    }

    public static BigInteger inverse(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.signum() == 0 ? bigInteger2 : bigInteger2.modInverse(bigInteger);
    }

    public static boolean isInfinity(ECPoint eCPoint) {
        return eCPoint == ECPoint.POINT_INFINITY;
    }

    public static boolean isOnCurve(EllipticCurve ellipticCurve, ECPoint eCPoint) {
        if (isInfinity(eCPoint)) {
            return true;
        }
        BigInteger affineX = eCPoint.getAffineX();
        BigInteger affineY = eCPoint.getAffineY();
        BigInteger p6 = ((ECFieldFp) ellipticCurve.getField()).getP();
        if (affineX.signum() < 0 || affineY.signum() < 0 || affineX.compareTo(p6) >= 0 || affineY.compareTo(p6) >= 0) {
            return false;
        }
        return affineX.pow(3).add(ellipticCurve.getA().multiply(affineX)).add(ellipticCurve.getB()).mod(p6).compareTo(affineY.pow(2).mod(p6)) == 0;
    }

    public static ECPoint multiply(EllipticCurve ellipticCurve, BigInteger bigInteger, ECPoint eCPoint) throws InvalidKeySpecException {
        if (isOnCurve(ellipticCurve, eCPoint)) {
            return multiply1(ellipticCurve, bigInteger, eCPoint);
        }
        throw new InvalidKeySpecException("Point not on curve");
    }

    public static ECPoint multiply1(EllipticCurve ellipticCurve, BigInteger bigInteger, ECPoint eCPoint) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || isInfinity(eCPoint)) {
            return ECPoint.POINT_INFINITY;
        }
        if (iSignum < 0) {
            BigInteger p6 = ((ECFieldFp) ellipticCurve.getField()).getP();
            bigInteger = bigInteger.negate();
            eCPoint = negateECPoint(p6, eCPoint);
        }
        ECPoint eCPointAdd1 = null;
        while (bigInteger.signum() != 0) {
            if (bigInteger.and(BigInteger.ONE).signum() != 0) {
                eCPointAdd1 = eCPointAdd1 == null ? eCPoint : add1(ellipticCurve, eCPointAdd1, eCPoint);
            }
            eCPoint = dbl1(ellipticCurve, eCPoint);
            bigInteger = bigInteger.shiftRight(1);
        }
        return eCPointAdd1;
    }

    public static BigInteger negate(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() == 0) {
            return bigInteger2;
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
        return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(bigInteger) : bigIntegerSubtract;
    }

    public static ECPoint negateECPoint(BigInteger bigInteger, ECPoint eCPoint) {
        return new ECPoint(eCPoint.getAffineX(), negate(bigInteger, eCPoint.getAffineY()));
    }

    public static BigInteger pow(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        BigInteger bigIntegerMod = BigInteger.ONE;
        BigInteger bigIntegerMod2 = bigInteger.mod(bigInteger3);
        while (true) {
            BigInteger bigInteger4 = BigInteger.ZERO;
            if (bigInteger2.compareTo(bigInteger4) == 0) {
                return bigIntegerMod;
            }
            if (bigInteger2.and(BigInteger.ONE).compareTo(bigInteger4) != 0) {
                bigIntegerMod = bigIntegerMod.multiply(bigIntegerMod2).mod(bigInteger3);
            }
            bigIntegerMod2 = bigIntegerMod2.multiply(bigIntegerMod2).mod(bigInteger3);
            bigInteger2 = bigInteger2.shiftRight(1);
        }
    }

    public static BigInteger sqrt(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.mod(BigInteger.valueOf(4L)).intValue() == 3 ? bigInteger.modPow(bigInteger2.add(BigInteger.ONE).shiftRight(2), bigInteger2) : new QuadraticResidue().cul(bigInteger, bigInteger2);
    }
}
