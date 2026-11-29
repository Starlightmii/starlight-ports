package com.allawn.cryptography.ec;

import com.allawn.cryptography.util.HexStringUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.math.BigInteger;
import java.security.spec.ECFieldFp;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes.dex */
public class HashingSuites {
    public static final String P256XMD_SHA256_SSWU_NU = "P256_XMD:SHA-256_SSWU_NU_";
    public static final String P256XMD_SHA256_SSWU_RO = "P256_XMD:SHA-256_SSWU_RO_";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f3058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f3059b;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private BigInteger f3060c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private BigInteger f3061c2;
    private EllipticCurve curve;
    private int digestLength;
    private String ellipticCurveName;
    private String encodingType;
    private String expandMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3062f;
    private BigInteger hEff;
    private int hashBlockSize;
    private String hashName;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3063k;
    private int keyLength;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3065m;
    private HashToCurve.HashToFieldParameters mHashToFieldParameters;
    private HashToCurve.MapToCurveParameters mMapToCurveParameters;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f3066p;
    private String suitesName;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BigInteger f3067z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HashingSuitesEnum {
    }

    private static void copyToParameters(HashingSuites hashingSuites) {
        hashingSuites.mHashToFieldParameters.setP(hashingSuites.f3066p);
        hashingSuites.mHashToFieldParameters.setM(hashingSuites.f3065m);
        hashingSuites.mHashToFieldParameters.setL(hashingSuites.f3064l);
        hashingSuites.mHashToFieldParameters.setExpandMessageFunc(hashingSuites.expandMessage);
        hashingSuites.mHashToFieldParameters.setExpandMessageInternalFunc(hashingSuites.hashName);
        hashingSuites.mMapToCurveParameters.setP(hashingSuites.f3066p);
        hashingSuites.mMapToCurveParameters.setA(hashingSuites.f3058a);
        hashingSuites.mMapToCurveParameters.setB(hashingSuites.f3059b);
        hashingSuites.mMapToCurveParameters.setZ(hashingSuites.f3067z);
        hashingSuites.mMapToCurveParameters.setC1(hashingSuites.f3060c1);
        hashingSuites.mMapToCurveParameters.setC2(hashingSuites.f3061c2);
        hashingSuites.mMapToCurveParameters.setMapToCurveFunc(hashingSuites.f3062f);
    }

    public static HashingSuites create(String str) {
        HashingSuites hashingSuites = new HashingSuites();
        hashingSuites.suitesName = str;
        if (!str.equals(P256XMD_SHA256_SSWU_RO) && !str.equals(P256XMD_SHA256_SSWU_NU)) {
            throw new IllegalArgumentException("Invalid hash suite type : ".concat(str));
        }
        hashingSuites.f3058a = new BigInteger(1, HexStringUtils.hexStringToByteArray("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC"));
        hashingSuites.f3059b = new BigInteger(1, HexStringUtils.hexStringToByteArray("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B"));
        hashingSuites.f3066p = new BigInteger(1, HexStringUtils.hexStringToByteArray("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));
        hashingSuites.curve = new EllipticCurve(new ECFieldFp(hashingSuites.f3066p), hashingSuites.f3058a, hashingSuites.f3059b);
        hashingSuites.ellipticCurveName = "secp256r1";
        hashingSuites.keyLength = 32;
        hashingSuites.f3065m = 1;
        hashingSuites.f3063k = 128;
        hashingSuites.expandMessage = HashingToEllipticCurves.EXPAND_MESSAGE_XMD;
        hashingSuites.hashName = "SHA-256";
        hashingSuites.digestLength = 32;
        hashingSuites.hashBlockSize = 64;
        hashingSuites.f3064l = 48;
        hashingSuites.f3062f = HashingToEllipticCurves.METHOD_SIMPLIFIED_SWU;
        hashingSuites.f3067z = BigInteger.valueOf(-10L);
        hashingSuites.hEff = BigInteger.ONE;
        hashingSuites.f3060c1 = new BigInteger(-1, HexStringUtils.hexStringToByteArray("8C6898B71C972408C406C0E383227DC133A0FDC5BBE41A5896BB41409D648A91"));
        hashingSuites.f3061c2 = new BigInteger(-1, HexStringUtils.hexStringToByteArray("1999999980000000199999999999999999999999B33333333333333333333333"));
        if (str.endsWith("_RO_")) {
            hashingSuites.encodingType = "hash_to_curve";
        } else {
            hashingSuites.encodingType = "encode_to_curve";
        }
        hashingSuites.mHashToFieldParameters = new HashToCurve.HashToFieldParameters();
        hashingSuites.mMapToCurveParameters = new HashToCurve.MapToCurveParameters();
        copyToParameters(hashingSuites);
        return hashingSuites;
    }

    public BigInteger getA() {
        return this.f3058a;
    }

    public BigInteger getB() {
        return this.f3059b;
    }

    public BigInteger getC1() {
        return this.f3060c1;
    }

    public BigInteger getC2() {
        return this.f3061c2;
    }

    public int getDigestLength() {
        return this.digestLength;
    }

    public EllipticCurve getEllipticCurve() {
        return this.curve;
    }

    public String getEllipticCurveName() {
        return this.ellipticCurveName;
    }

    public String getEncodingType() {
        return this.encodingType;
    }

    public String getExpandMessage() {
        return this.expandMessage;
    }

    public String getF() {
        return this.f3062f;
    }

    public BigInteger getHEff() {
        return this.hEff;
    }

    public int getHashBlockSize() {
        return this.hashBlockSize;
    }

    public String getHashName() {
        return this.hashName;
    }

    public HashToCurve.HashToFieldParameters getHashToFieldParameters() {
        return this.mHashToFieldParameters;
    }

    public int getK() {
        return this.f3063k;
    }

    public int getKeyLength() {
        return this.keyLength;
    }

    public int getL() {
        return this.f3064l;
    }

    public int getM() {
        return this.f3065m;
    }

    public HashToCurve.MapToCurveParameters getMapToCurveParameters() {
        return this.mMapToCurveParameters;
    }

    public BigInteger getP() {
        return this.f3066p;
    }

    public String getSuitesName() {
        return this.suitesName;
    }

    public BigInteger getZ() {
        return this.f3067z;
    }
}
