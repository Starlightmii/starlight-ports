package com.google.crypto.tink.subtle;

import com.allawn.cryptography.util.KeyUtil;
import com.heytap.backup.sdk.common.utils.ModuleType;
import e9.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import l7.g;
import l7.l;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RSA_PSS_2048_SHA256' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class PemKeyType {
    public static final PemKeyType ECDSA_P256_SHA256;
    public static final PemKeyType ECDSA_P384_SHA384;
    public static final PemKeyType ECDSA_P521_SHA512;
    public static final PemKeyType RSA_PSS_2048_SHA256;
    public static final PemKeyType RSA_PSS_3072_SHA256;
    public static final PemKeyType RSA_PSS_4096_SHA256;
    public static final PemKeyType RSA_PSS_4096_SHA512;
    public static final PemKeyType RSA_SIGN_PKCS1_2048_SHA256;
    public static final PemKeyType RSA_SIGN_PKCS1_3072_SHA256;
    public static final PemKeyType RSA_SIGN_PKCS1_4096_SHA256;
    public static final PemKeyType RSA_SIGN_PKCS1_4096_SHA512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PemKeyType[] f6922a;
    public final String algorithm;
    public final Enums$HashType hash;
    public final int keySizeInBits;
    public final String keyType;

    static {
        Enums$HashType enums$HashType = Enums$HashType.SHA256;
        PemKeyType pemKeyType = new PemKeyType("RSA_PSS_2048_SHA256", 0, KeyUtil.RSA, "RSASSA-PSS", 2048, enums$HashType);
        RSA_PSS_2048_SHA256 = pemKeyType;
        PemKeyType pemKeyType2 = new PemKeyType("RSA_PSS_3072_SHA256", 1, KeyUtil.RSA, "RSASSA-PSS", 3072, enums$HashType);
        RSA_PSS_3072_SHA256 = pemKeyType2;
        PemKeyType pemKeyType3 = new PemKeyType("RSA_PSS_4096_SHA256", 2, KeyUtil.RSA, "RSASSA-PSS", 4096, enums$HashType);
        RSA_PSS_4096_SHA256 = pemKeyType3;
        Enums$HashType enums$HashType2 = Enums$HashType.SHA512;
        PemKeyType pemKeyType4 = new PemKeyType("RSA_PSS_4096_SHA512", 3, KeyUtil.RSA, "RSASSA-PSS", 4096, enums$HashType2);
        RSA_PSS_4096_SHA512 = pemKeyType4;
        PemKeyType pemKeyType5 = new PemKeyType("RSA_SIGN_PKCS1_2048_SHA256", 4, KeyUtil.RSA, "RSASSA-PKCS1-v1_5", 2048, enums$HashType);
        RSA_SIGN_PKCS1_2048_SHA256 = pemKeyType5;
        PemKeyType pemKeyType6 = new PemKeyType("RSA_SIGN_PKCS1_3072_SHA256", 5, KeyUtil.RSA, "RSASSA-PKCS1-v1_5", 3072, enums$HashType);
        RSA_SIGN_PKCS1_3072_SHA256 = pemKeyType6;
        PemKeyType pemKeyType7 = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA256", 6, KeyUtil.RSA, "RSASSA-PKCS1-v1_5", 4096, enums$HashType);
        RSA_SIGN_PKCS1_4096_SHA256 = pemKeyType7;
        PemKeyType pemKeyType8 = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA512", 7, KeyUtil.RSA, "RSASSA-PKCS1-v1_5", 4096, enums$HashType2);
        RSA_SIGN_PKCS1_4096_SHA512 = pemKeyType8;
        PemKeyType pemKeyType9 = new PemKeyType("ECDSA_P256_SHA256", 8, KeyUtil.EC, "ECDSA", 256, enums$HashType);
        ECDSA_P256_SHA256 = pemKeyType9;
        PemKeyType pemKeyType10 = new PemKeyType("ECDSA_P384_SHA384", 9, KeyUtil.EC, "ECDSA", ModuleType.TYPE_SYSTEM_SETTING, Enums$HashType.SHA384);
        ECDSA_P384_SHA384 = pemKeyType10;
        PemKeyType pemKeyType11 = new PemKeyType("ECDSA_P521_SHA512", 10, KeyUtil.EC, "ECDSA", 521, enums$HashType2);
        ECDSA_P521_SHA512 = pemKeyType11;
        f6922a = new PemKeyType[]{pemKeyType, pemKeyType2, pemKeyType3, pemKeyType4, pemKeyType5, pemKeyType6, pemKeyType7, pemKeyType8, pemKeyType9, pemKeyType10, pemKeyType11};
    }

    public PemKeyType(String str, int i9, String str2, String str3, int i10, Enums$HashType enums$HashType) {
        super(str, i9);
        this.keyType = str2;
        this.algorithm = str3;
        this.keySizeInBits = i10;
        this.hash = enums$HashType;
    }

    public static PemKeyType valueOf(String str) {
        return (PemKeyType) Enum.valueOf(PemKeyType.class, str);
    }

    public static PemKeyType[] values() {
        return (PemKeyType[]) f6922a.clone();
    }

    public final PrivateKey a(byte[] bArr) throws GeneralSecurityException {
        PrivateKey privateKeyGeneratePrivate = ((KeyFactory) l.f11383g.a(this.keyType)).generatePrivate(new PKCS8EncodedKeySpec(bArr));
        c(privateKeyGeneratePrivate);
        return privateKeyGeneratePrivate;
    }

    public final PublicKey b(byte[] bArr) throws GeneralSecurityException {
        PublicKey publicKeyGeneratePublic = ((KeyFactory) l.f11383g.a(this.keyType)).generatePublic(new X509EncodedKeySpec(bArr));
        c(publicKeyGeneratePublic);
        return publicKeyGeneratePublic;
    }

    public final void c(Key key) throws GeneralSecurityException {
        if (this.keyType.equals(KeyUtil.RSA)) {
            int iBitLength = ((RSAKey) key).getModulus().bitLength();
            if (iBitLength != this.keySizeInBits) {
                throw new GeneralSecurityException(String.format("invalid RSA key size, want %d got %d", Integer.valueOf(this.keySizeInBits), Integer.valueOf(iBitLength)));
            }
            return;
        }
        ECParameterSpec params = ((ECKey) key).getParams();
        if (!a.K(params, a.z("115792089210356248762697446949407573530086143415290314195533631308867097853951", "115792089210356248762697446949407573529996955224135760342422259061068512044369", "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b", "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5")) && !a.K(params, a.z("39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319", "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643", "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef", "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f")) && !a.K(params, a.z("6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151", "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449", "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00", "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650"))) {
            throw new GeneralSecurityException("unsupport EC spec: " + params.toString());
        }
        ECField field = params.getCurve().getField();
        if (!(field instanceof ECFieldFp)) {
            throw new GeneralSecurityException("Only curves over prime order fields are supported");
        }
        int iBitLength2 = ((ECFieldFp) field).getP().subtract(BigInteger.ONE).bitLength();
        if (iBitLength2 != this.keySizeInBits) {
            throw new GeneralSecurityException(String.format("invalid EC key size, want %d got %d", Integer.valueOf(this.keySizeInBits), Integer.valueOf(iBitLength2)));
        }
    }

    public Key readKey(BufferedReader bufferedReader) throws IOException {
        String strSubstring;
        int iIndexOf;
        String line = bufferedReader.readLine();
        while (line != null && !line.startsWith("-----BEGIN ")) {
            line = bufferedReader.readLine();
        }
        if (line == null || (iIndexOf = (strSubstring = line.trim().substring(11)).indexOf("-----")) < 0) {
            return null;
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strU = dc.a.u("-----END ", strSubstring2, "-----");
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line2 = bufferedReader.readLine();
            if (line2 == null) {
                break;
            }
            if (line2.indexOf(":") <= 0) {
                if (line2.contains(strU)) {
                    break;
                }
                sb2.append(line2);
            }
        }
        try {
            byte[] bArrA = g.a(sb2.toString());
            if (strSubstring2.contains("PUBLIC KEY")) {
                return b(bArrA);
            }
            if (strSubstring2.contains("PRIVATE KEY")) {
                return a(bArrA);
            }
            return null;
        } catch (IllegalArgumentException | GeneralSecurityException unused) {
        }
    }
}
