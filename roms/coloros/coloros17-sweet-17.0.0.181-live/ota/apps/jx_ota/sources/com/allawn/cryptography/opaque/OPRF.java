package com.allawn.cryptography.opaque;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.ec.EllipticCurvePoint;
import com.allawn.cryptography.ec.HashToCurve;
import com.allawn.cryptography.ec.HashingSuites;
import com.allawn.cryptography.ec.HashingToEllipticCurves;
import com.allawn.cryptography.util.PackUtil;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.DigestException;
import java.security.KeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: classes.dex */
public class OPRF {
    private static final String BLIND_CONTEXT_STR = "OPlus-Mobile-Security-";
    private static final String BLIND_DST_PRE = "HashToGroup-";
    private static final String DERIVE_KEY_PAIR_DST_PRE = "DeriveKeyPair";
    private static final String FINALIZE = "Finalize";
    private static final String TAG = "OPRF";

    public static class BlindRecord {
        public BigInteger blind;
        public byte[] blindedElement;
    }

    public static class DeriveKeyPairRecord {
        public byte[] pks;
        public BigInteger sks;
    }

    public static BlindRecord blind(byte[] bArr, ECParameterSpec eCParameterSpec) throws EncryptException, InvalidKeySpecException {
        BigInteger bigIntegerRandomScalar = randomScalar(eCParameterSpec.getOrder());
        BlindRecord blindRecord = new BlindRecord();
        blindRecord.blind = bigIntegerRandomScalar;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrCreateContextString = createContextString(BLIND_CONTEXT_STR.getBytes(charset), 0, 3);
        byte[] bytes = BLIND_DST_PRE.getBytes(charset);
        byte[] bArr2 = new byte[bytes.length + bArrCreateContextString.length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        System.arraycopy(bArrCreateContextString, 0, bArr2, bytes.length, bArrCreateContextString.length);
        blindRecord.blindedElement = EllipticCurvePoint.create(eCParameterSpec, new HashingToEllipticCurves(HashingSuites.P256XMD_SHA256_SSWU_RO).encodeToPoint(bArr, bArr2, true)).multiply(blindRecord.blind).getEncoded(true);
        return blindRecord;
    }

    public static byte[] blindEvaluate(BigInteger bigInteger, byte[] bArr, ECParameterSpec eCParameterSpec) throws InvalidKeySpecException {
        return EllipticCurvePoint.createFromEncodedPoint(eCParameterSpec, bArr).multiply(bigInteger).getEncoded(true);
    }

    public static byte[] createContextString(byte[] bArr, int i9, int i10) {
        byte[] bArr2 = new byte[bArr.length + 3];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        PackUtil.i2osp(i9, 1, bArr2, bArr.length);
        PackUtil.i2osp(i10, 2, bArr2, bArr.length + 1);
        return bArr2;
    }

    public static DeriveKeyPairRecord deriveKeyPair(byte[] bArr, byte[] bArr2, byte[] bArr3, ECParameterSpec eCParameterSpec) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException {
        byte[] bytes = DERIVE_KEY_PAIR_DST_PRE.getBytes(StandardCharsets.UTF_8);
        byte[] bArr4 = new byte[bytes.length + bArr3.length];
        System.arraycopy(bytes, 0, bArr4, 0, bytes.length);
        System.arraycopy(bArr3, 0, bArr4, bytes.length, bArr3.length);
        int length = bArr.length + 2 + bArr2.length;
        byte[] bArr5 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        PackUtil.i2osp(bArr2.length, 2, bArr5, bArr.length);
        System.arraycopy(bArr2, 0, bArr5, bArr.length + 2, bArr2.length);
        BigInteger bigInteger = BigInteger.ZERO;
        HashingSuites hashingSuitesCreate = HashingSuites.create(HashingSuites.P256XMD_SHA256_SSWU_RO);
        int i9 = 0;
        while (bigInteger.signum() == 0) {
            if (i9 > 255) {
                throw new KeyException("DeriveKeyPairError");
            }
            PackUtil.i2osp(i9, 1, bArr5, length);
            HashToCurve.HashToFieldParameters hashToFieldParameters = hashingSuitesCreate.getHashToFieldParameters();
            hashToFieldParameters.setDST(bArr4);
            hashToFieldParameters.setP(eCParameterSpec.getOrder());
            bigInteger = HashToCurve.hashToField(bArr5, 1, hashToFieldParameters)[0][0];
            i9++;
        }
        EllipticCurvePoint ellipticCurvePointMultiply = EllipticCurvePoint.create(eCParameterSpec, eCParameterSpec.getGenerator()).multiply(bigInteger);
        DeriveKeyPairRecord deriveKeyPairRecord = new DeriveKeyPairRecord();
        deriveKeyPairRecord.sks = bigInteger;
        deriveKeyPairRecord.pks = ellipticCurvePointMultiply.getEncoded(true);
        return deriveKeyPairRecord;
    }

    public static byte[] oprfFinalize(byte[] bArr, BigInteger bigInteger, byte[] bArr2, ECParameterSpec eCParameterSpec) throws InvalidKeySpecException, NoSuchAlgorithmException {
        byte[] encoded = EllipticCurvePoint.createFromEncodedPoint(eCParameterSpec, bArr2).multiply(bigInteger.modInverse(eCParameterSpec.getOrder())).getEncoded(true);
        byte[] bytes = FINALIZE.getBytes(StandardCharsets.UTF_8);
        int length = bArr.length + 4 + encoded.length + bytes.length;
        byte[] bArr3 = new byte[length];
        PackUtil.i2osp(bArr.length, 2, bArr3, 0);
        System.arraycopy(bArr, 0, bArr3, 2, bArr.length);
        PackUtil.i2osp(encoded.length, 2, bArr3, bArr.length + 2);
        System.arraycopy(encoded, 0, bArr3, bArr.length + 4, encoded.length);
        System.arraycopy(bytes, 0, bArr3, length - bytes.length, bytes.length);
        return HashUtil.sha256(bArr3);
    }

    private static BigInteger randomScalar(BigInteger bigInteger) {
        byte[] bArr = new byte[(bigInteger.bitLength() + 7) / 8];
        new SecureRandom().nextBytes(bArr);
        for (int i9 = 0; i9 < 10; i9++) {
            BigInteger bigInteger2 = new BigInteger(1, bArr);
            if (bigInteger2.compareTo(bigInteger) < 0) {
                return bigInteger2;
            }
        }
        throw new SecurityException();
    }
}
