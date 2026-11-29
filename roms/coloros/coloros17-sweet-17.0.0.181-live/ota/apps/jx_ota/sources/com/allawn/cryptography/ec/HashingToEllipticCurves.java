package com.allawn.cryptography.ec;

import com.allawn.cryptography.EncryptException;
import java.math.BigInteger;
import java.security.DigestException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class HashingToEllipticCurves {
    static final String ENCODE_TO_CURVE = "encode_to_curve";
    public static final String EXPAND_MESSAGE_XMD = "expand_message_xmd";
    static final String HASH_TO_CURVE = "hash_to_curve";
    public static final String METHOD_SIMPLIFIED_SWU = "Simplified SWU Method";
    private final HashToCurve.HashToFieldParameters mHashToFieldParameters;
    private final HashingSuites mHashingSuites;
    private final HashToCurve.MapToCurveParameters mMapToCurveParameters;

    public HashingToEllipticCurves(String str) {
        this(HashingSuites.create(str));
    }

    private static void check(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("the DST parameter must be non-null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("the DST parameter must be non-null");
        }
        if (bArr2.length == 0) {
            throw new IllegalArgumentException("the DST parameter must not be empty");
        }
    }

    private byte[] encodePoint(ECPoint eCPoint, boolean z10) throws InvalidKeySpecException {
        EllipticCurve ellipticCurve = this.mHashingSuites.getEllipticCurve();
        if (ellipticCurve.getField() instanceof ECFieldFp) {
            return EllipticCurveOverFpHelper.encodePoint(ellipticCurve, eCPoint, z10);
        }
        throw new IllegalArgumentException("Invalid elliptic curve type : ".concat(ellipticCurve.getField().getClass().getName()));
    }

    private ECPoint encodeToCurve(byte[] bArr, byte[] bArr2, boolean z10) throws NoSuchAlgorithmException, DigestException {
        this.mHashToFieldParameters.setDST((byte[]) bArr2.clone());
        ECPoint eCPointMapToCurve = HashToCurve.mapToCurve(HashToCurve.hashToField(bArr, 1, this.mHashToFieldParameters)[0][0], this.mMapToCurveParameters);
        this.mHashToFieldParameters.clearDST();
        Arrays.fill(bArr, (byte) 0);
        return z10 ? HashToCurve.clearCofactor(this.mHashingSuites.getEllipticCurve(), this.mHashingSuites.getHEff(), eCPointMapToCurve) : eCPointMapToCurve;
    }

    private ECPoint hashToCurve(byte[] bArr, byte[] bArr2, boolean z10) throws NoSuchAlgorithmException, DigestException {
        this.mHashToFieldParameters.setDST((byte[]) bArr2.clone());
        BigInteger[][] bigIntegerArrHashToField = HashToCurve.hashToField(bArr, 2, this.mHashToFieldParameters);
        ECPoint eCPointAdd1 = EllipticCurveOverFpHelper.add1(this.mHashingSuites.getEllipticCurve(), HashToCurve.mapToCurve(bigIntegerArrHashToField[0][0], this.mMapToCurveParameters), HashToCurve.mapToCurve(bigIntegerArrHashToField[1][0], this.mMapToCurveParameters));
        this.mHashToFieldParameters.clearDST();
        Arrays.fill(bArr, (byte) 0);
        return z10 ? HashToCurve.clearCofactor(this.mHashingSuites.getEllipticCurve(), this.mHashingSuites.getHEff(), eCPointAdd1) : eCPointAdd1;
    }

    public byte[] encode(byte[] bArr, byte[] bArr2, boolean z10, boolean z11) throws EncryptException {
        try {
            return encodePoint(encodeToPoint(bArr, bArr2, z10), z11);
        } catch (EncryptException | InvalidKeySpecException e3) {
            throw new EncryptException(e3);
        }
    }

    public ECPoint encodeToPoint(byte[] bArr, byte[] bArr2, boolean z10) throws EncryptException {
        check(bArr, bArr2);
        try {
            if (this.mHashingSuites.getEncodingType().equals(HASH_TO_CURVE)) {
                return hashToCurve((byte[]) bArr.clone(), bArr2, z10);
            }
            if (this.mHashingSuites.getEncodingType().equals(ENCODE_TO_CURVE)) {
                return encodeToCurve((byte[]) bArr.clone(), bArr2, z10);
            }
            throw new NoSuchAlgorithmException(this.mHashingSuites.getSuitesName() + " not available");
        } catch (DigestException | NoSuchAlgorithmException e3) {
            throw new EncryptException(e3);
        }
    }

    public String getHashName() {
        return this.mHashingSuites.getHashName();
    }

    public HashingToEllipticCurves(HashingSuites hashingSuites) {
        this.mHashingSuites = hashingSuites;
        this.mHashToFieldParameters = hashingSuites.getHashToFieldParameters();
        this.mMapToCurveParameters = hashingSuites.getMapToCurveParameters();
    }
}
