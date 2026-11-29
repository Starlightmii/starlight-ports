package com.allawn.cryptography.ec;

import com.allawn.cryptography.util.HexStringUtils;
import com.allawn.cryptography.util.KeyUtil;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class EllipticCurvePoint {
    private static final String INFINITY = "INF";
    private final ECParameterSpec mECParameterSpec;
    private final ECPoint mECPoint;

    private EllipticCurvePoint(ECParameterSpec eCParameterSpec, ECPoint eCPoint) {
        this.mECPoint = eCPoint;
        this.mECParameterSpec = eCParameterSpec;
    }

    public static EllipticCurvePoint create(ECPublicKey eCPublicKey) {
        return new EllipticCurvePoint(eCPublicKey.getParams(), eCPublicKey.getW());
    }

    public static EllipticCurvePoint createFromEncodedPoint(ECParameterSpec eCParameterSpec, byte[] bArr) throws InvalidKeySpecException {
        return new EllipticCurvePoint(eCParameterSpec, EllipticCurveOverFpHelper.decodePoint(eCParameterSpec.getCurve(), bArr));
    }

    public static EllipticCurvePoint createFromPrivateValue(ECParameterSpec eCParameterSpec, BigInteger bigInteger) {
        return new EllipticCurvePoint(eCParameterSpec, EllipticCurveOverFpHelper.multiply1(eCParameterSpec.getCurve(), bigInteger, eCParameterSpec.getGenerator()));
    }

    private boolean equalsECParameterSpec(ECParameterSpec eCParameterSpec) {
        return this.mECParameterSpec.getGenerator().equals(eCParameterSpec.getGenerator()) && this.mECParameterSpec.getOrder().equals(eCParameterSpec.getOrder()) && this.mECParameterSpec.getCofactor() == eCParameterSpec.getCofactor() && this.mECParameterSpec.getCurve().equals(eCParameterSpec.getCurve());
    }

    private byte[] toUnsignedByteArray(BigInteger bigInteger, int i9) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i9) {
            return byteArray;
        }
        byte[] bArr = new byte[i9];
        int length = byteArray.length - i9;
        System.arraycopy(byteArray, Math.max(length, 0), bArr, length <= 0 ? -length : 0, Math.min(byteArray.length, i9));
        return bArr;
    }

    public EllipticCurvePoint add(EllipticCurvePoint ellipticCurvePoint) throws InvalidKeySpecException {
        if (!equalsECParameterSpec(ellipticCurvePoint.mECParameterSpec)) {
            throw new InvalidKeySpecException("Points on different curves cannot be added");
        }
        return new EllipticCurvePoint(this.mECParameterSpec, EllipticCurveOverFpHelper.add1(this.mECParameterSpec.getCurve(), this.mECPoint, ellipticCurvePoint.getECPoint()));
    }

    public EllipticCurvePoint dbl() {
        return new EllipticCurvePoint(this.mECParameterSpec, EllipticCurveOverFpHelper.dbl1(this.mECParameterSpec.getCurve(), this.mECPoint));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EllipticCurvePoint)) {
            return false;
        }
        EllipticCurvePoint ellipticCurvePoint = (EllipticCurvePoint) obj;
        return equalsECParameterSpec(ellipticCurvePoint.mECParameterSpec) && this.mECPoint.equals(ellipticCurvePoint.mECPoint);
    }

    public byte[] getAffineX() {
        return toUnsignedByteArray(this.mECPoint.getAffineX(), (this.mECParameterSpec.getCurve().getField().getFieldSize() + 7) / 8);
    }

    public byte[] getAffineY() {
        return toUnsignedByteArray(this.mECPoint.getAffineY(), (this.mECParameterSpec.getCurve().getField().getFieldSize() + 7) / 8);
    }

    public ECPoint getECPoint() {
        return this.mECPoint;
    }

    public byte[] getEncoded(boolean z10) {
        return isInfinity() ? new byte[1] : EllipticCurveOverFpHelper.encodePoint1(this.mECParameterSpec.getCurve(), this.mECPoint, z10);
    }

    public EllipticCurvePoint getGenerator() {
        ECParameterSpec eCParameterSpec = this.mECParameterSpec;
        return new EllipticCurvePoint(eCParameterSpec, eCParameterSpec.getGenerator());
    }

    public ECParameterSpec getParams() {
        return this.mECParameterSpec;
    }

    public ECPublicKey getPublicKey() throws InvalidKeySpecException {
        try {
            return (ECPublicKey) KeyFactory.getInstance(KeyUtil.EC).generatePublic(new ECPublicKeySpec(this.mECPoint, this.mECParameterSpec));
        } catch (NoSuchAlgorithmException e3) {
            throw new InvalidKeySpecException(e3);
        }
    }

    public int hashCode() {
        return Objects.hash(this.mECPoint, this.mECParameterSpec);
    }

    public boolean isGenerator() {
        return this.mECPoint.equals(this.mECParameterSpec.getGenerator());
    }

    public boolean isInfinity() {
        return this.mECPoint == ECPoint.POINT_INFINITY;
    }

    public EllipticCurvePoint multiply(BigInteger bigInteger) {
        return new EllipticCurvePoint(this.mECParameterSpec, EllipticCurveOverFpHelper.multiply1(this.mECParameterSpec.getCurve(), bigInteger, this.mECPoint));
    }

    public ECPoint negateECPoint() {
        return EllipticCurveOverFpHelper.negateECPoint(((ECFieldFp) this.mECParameterSpec.getCurve().getField()).getP(), this.mECPoint);
    }

    public String toString() {
        if (isInfinity()) {
            return INFINITY;
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(HexStringUtils.bytesToHexString(getAffineX()));
        stringBuffer.append(',');
        stringBuffer.append(HexStringUtils.bytesToHexString(getAffineY()));
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public static EllipticCurvePoint create(ECParameterSpec eCParameterSpec, ECPoint eCPoint) throws InvalidKeySpecException {
        if (EllipticCurveOverFpHelper.isOnCurve(eCParameterSpec.getCurve(), eCPoint)) {
            return new EllipticCurvePoint(eCParameterSpec, eCPoint);
        }
        throw new InvalidKeySpecException("Point is not on curve");
    }
}
