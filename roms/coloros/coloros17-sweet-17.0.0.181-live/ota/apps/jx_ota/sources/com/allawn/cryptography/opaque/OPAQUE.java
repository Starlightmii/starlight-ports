package com.allawn.cryptography.opaque;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.ec.EllipticCurvePoint;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.security.DigestException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class OPAQUE {
    private static final String DEFAULT_ECC_CURVE = "secp256r1";
    private static final String DEFAULT_MAC_ALGORITHM = "HmacSHA256";
    private static final int DEFAULT_NH = 32;
    private static final int NN = 32;
    private static final int NSEED = 32;
    private static final String TAG = "OPAQUE";
    private BigInteger mCPrivKey;
    private byte[] mCPubKey;
    private PrivateKey mClientPrivateKey;
    private PublicKey mClientPublicKey;
    private ECParameterSpec mECParameterSpec;
    private byte[] mExportKey;
    private SecretKey mExportSecretKey;
    private byte[] mSPubKey;
    private PublicKey mServerPublicKey;

    public static class CredentialResponse {
        public byte[] evaluatedMessage;
        public byte[] maskedResponse;
        public byte[] maskingNonce;
    }

    public static class RegistrationResponse {
        public byte[] evaluatedMessage;
        public byte[] serverPublicKey;
    }

    public OPAQUE() {
        init();
    }

    private byte[] createCleartextCredentials(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr3 == null) {
            bArr3 = bArr;
        }
        if (bArr4 != null) {
            bArr2 = bArr4;
        }
        int length = bArr.length + 2 + bArr3.length + 2 + bArr2.length;
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        PackUtil.i2osp(bArr3.length, 2, bArr5, bArr.length);
        System.arraycopy(bArr3, 0, bArr5, bArr.length + 2, bArr3.length);
        PackUtil.i2osp(bArr2.length, 2, bArr5, (length - bArr2.length) - 2);
        System.arraycopy(bArr2, 0, bArr5, length - bArr2.length, bArr2.length);
        return bArr5;
    }

    private byte[] deriveRandomPwd(byte[] bArr, BigInteger bigInteger, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrOprfFinalize = OPRF.oprfFinalize(bArr, bigInteger, bArr2, this.mECParameterSpec);
        return hkdfExtract(new byte[0], bArrOprfFinalize, HashUtil.sha256(bArrOprfFinalize));
    }

    private byte[] hkdfExpand(byte[] bArr, int i9, byte[]... bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr3 = new byte[i9];
        Mac mac = Mac.getInstance(DEFAULT_MAC_ALGORITHM);
        mac.init(new SecretKeySpec(bArr, DEFAULT_MAC_ALGORITHM));
        byte[] bArrDoFinal = new byte[0];
        int i10 = 1;
        int length = 0;
        while (true) {
            mac.update(bArrDoFinal);
            if (bArr2 == null) {
                mac.update(new byte[0]);
            } else {
                for (byte[] bArr4 : bArr2) {
                    mac.update(bArr4);
                }
            }
            mac.update((byte) i10);
            bArrDoFinal = mac.doFinal();
            if (bArrDoFinal.length + length >= i9) {
                System.arraycopy(bArrDoFinal, 0, bArr3, length, i9 - length);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i10++;
        }
    }

    private byte[] hkdfExtract(byte[] bArr, byte[]... bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(DEFAULT_MAC_ALGORITHM);
        if (bArr == null || bArr.length == 0) {
            bArr = new byte[mac.getMacLength()];
        }
        mac.init(new SecretKeySpec(bArr, DEFAULT_MAC_ALGORITHM));
        for (byte[] bArr3 : bArr2) {
            mac.update(bArr3);
        }
        return mac.doFinal();
    }

    private void init() {
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
            algorithmParameters.init(new ECGenParameterSpec(DEFAULT_ECC_CURVE));
            this.mECParameterSpec = (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
        } catch (NoSuchAlgorithmException | InvalidParameterSpecException e3) {
            throw new IllegalStateException("Init error: " + e3.getMessage());
        }
    }

    private byte[] mac(byte[] bArr, byte[]... bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(DEFAULT_MAC_ALGORITHM);
        mac.init(new SecretKeySpec(bArr, DEFAULT_MAC_ALGORITHM));
        for (byte[] bArr3 : bArr2) {
            mac.update(bArr3);
        }
        return mac.doFinal();
    }

    private void recover(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) throws EncryptException, KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrHkdfExpand = hkdfExpand(bArr, 32, bArr3, "AuthKey".getBytes(charset));
        byte[] bArrHkdfExpand2 = hkdfExpand(bArr, 32, bArr3, "ExportKey".getBytes(charset));
        OPRF.DeriveKeyPairRecord deriveKeyPairRecordDeriveKeyPair = OPRF.deriveKeyPair(hkdfExpand(bArr, 32, bArr3, "PrivateKey".getBytes(charset)), "OPAQUE-DeriveAuthKeyPair".getBytes(charset), OPRF.createContextString("OPlus-Mobile-Security-".getBytes(charset), 0, 3), this.mECParameterSpec);
        if (!Arrays.equals(bArr4, mac(bArrHkdfExpand, bArr3, createCleartextCredentials(bArr2, deriveKeyPairRecordDeriveKeyPair.pks, bArr5, bArr6)))) {
            throw new EncryptException("Envelope recovery error");
        }
        setKey(bArrHkdfExpand2, deriveKeyPairRecordDeriveKeyPair.pks, deriveKeyPairRecordDeriveKeyPair.sks, bArr2);
    }

    private void setKey(byte[] bArr, byte[] bArr2, BigInteger bigInteger, byte[] bArr3) {
        this.mExportKey = bArr;
        this.mCPubKey = bArr2;
        this.mCPrivKey = bigInteger;
        this.mSPubKey = bArr3;
        this.mExportSecretKey = null;
        this.mClientPublicKey = null;
        this.mClientPrivateKey = null;
        this.mServerPublicKey = null;
        if (bArr != null) {
            this.mExportSecretKey = KeyUtil.bytesToSecretKey(bArr, KeyUtil.AES);
        }
        byte[] bArr4 = this.mCPubKey;
        if (bArr4 != null) {
            try {
                this.mClientPublicKey = EllipticCurvePoint.createFromEncodedPoint(this.mECParameterSpec, bArr4).getPublicKey();
            } catch (InvalidKeySpecException e3) {
                LogUtil.e(TAG, "setKey compressed point to public key error. " + e3);
            }
        }
        if (this.mCPrivKey != null) {
            try {
                this.mClientPrivateKey = KeyFactory.getInstance(KeyUtil.EC).generatePrivate(new ECPrivateKeySpec(this.mCPrivKey, this.mECParameterSpec));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
                LogUtil.e(TAG, "setKey seed to private key error. " + e10);
            }
        }
        byte[] bArr5 = this.mSPubKey;
        if (bArr5 != null) {
            try {
                this.mServerPublicKey = EllipticCurvePoint.createFromEncodedPoint(this.mECParameterSpec, bArr5).getPublicKey();
            } catch (InvalidKeySpecException e11) {
                LogUtil.e(TAG, "setKey compressed point to public key error. " + e11);
            }
        }
    }

    private FinalizeRegistrationRequestRecord store(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException {
        byte[] bArr5 = new byte[32];
        new SecureRandom().nextBytes(bArr5);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrHkdfExpand = hkdfExpand(bArr, 32, "MaskingKey".getBytes(charset));
        byte[] bArrHkdfExpand2 = hkdfExpand(bArr, 32, bArr5, "AuthKey".getBytes(charset));
        byte[] bArrHkdfExpand3 = hkdfExpand(bArr, 32, bArr5, "ExportKey".getBytes(charset));
        OPRF.DeriveKeyPairRecord deriveKeyPairRecordDeriveKeyPair = OPRF.deriveKeyPair(hkdfExpand(bArr, 32, bArr5, "PrivateKey".getBytes(charset)), "OPAQUE-DeriveAuthKeyPair".getBytes(charset), OPRF.createContextString("OPlus-Mobile-Security-".getBytes(charset), 0, 3), this.mECParameterSpec);
        FinalizeRegistrationRequestRecord finalizeRegistrationRequestRecord = new FinalizeRegistrationRequestRecord(deriveKeyPairRecordDeriveKeyPair.pks, bArrHkdfExpand, bArr5, mac(bArrHkdfExpand2, bArr5, createCleartextCredentials(bArr2, deriveKeyPairRecordDeriveKeyPair.pks, bArr3, bArr4)));
        setKey(bArrHkdfExpand3, deriveKeyPairRecordDeriveKeyPair.pks, deriveKeyPairRecordDeriveKeyPair.sks, bArr2);
        return finalizeRegistrationRequestRecord;
    }

    private static byte[] strXor(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
        }
        return bArr3;
    }

    public void clear() {
        byte[] bArr = this.mExportKey;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            this.mExportKey = null;
        }
        byte[] bArr2 = this.mCPubKey;
        if (bArr2 != null) {
            Arrays.fill(bArr2, (byte) 0);
            this.mCPubKey = null;
        }
        this.mCPrivKey = null;
        this.mExportSecretKey = null;
        this.mClientPublicKey = null;
        this.mClientPrivateKey = null;
    }

    public FirstRequestRecord createCredentialRequest(byte[] bArr) throws EncryptException, InvalidKeySpecException, InvalidParameterSpecException {
        return createRegistrationRequest(bArr);
    }

    public CredentialResponse createCredentialResponse(byte[] bArr, byte[] bArr2, FinalizeRegistrationRequestRecord finalizeRegistrationRequestRecord, byte[] bArr3, byte[] bArr4) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException {
        RegistrationResponse registrationResponseCreateRegistrationResponse = createRegistrationResponse(bArr, bArr2, bArr3, bArr4);
        byte[] bArr5 = new byte[32];
        new SecureRandom().nextBytes(bArr5);
        byte[] envelopeNonce = finalizeRegistrationRequestRecord.getEnvelopeNonce();
        byte[] envelopeAuthTag = finalizeRegistrationRequestRecord.getEnvelopeAuthTag();
        byte[] maskingKey = finalizeRegistrationRequestRecord.getMaskingKey();
        int length = bArr2.length + envelopeNonce.length + envelopeAuthTag.length;
        byte[] bArrHkdfExpand = hkdfExpand(maskingKey, length, bArr5, "CredentialResponsePad".getBytes(StandardCharsets.UTF_8));
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr2, 0, bArr6, 0, bArr2.length);
        System.arraycopy(envelopeNonce, 0, bArr6, bArr2.length, envelopeNonce.length);
        System.arraycopy(envelopeAuthTag, 0, bArr6, length - envelopeAuthTag.length, envelopeAuthTag.length);
        byte[] bArrStrXor = strXor(bArrHkdfExpand, bArr6);
        CredentialResponse credentialResponse = new CredentialResponse();
        credentialResponse.evaluatedMessage = registrationResponseCreateRegistrationResponse.evaluatedMessage;
        credentialResponse.maskingNonce = bArr5;
        credentialResponse.maskedResponse = bArrStrXor;
        return credentialResponse;
    }

    public FirstRequestRecord createRegistrationRequest(byte[] bArr) throws EncryptException, InvalidKeySpecException, InvalidParameterSpecException {
        OPRF.BlindRecord blindRecordBlind = OPRF.blind(bArr, this.mECParameterSpec);
        return new FirstRequestRecord(blindRecordBlind.blind, blindRecordBlind.blindedElement);
    }

    public RegistrationResponse createRegistrationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrBlindEvaluate = OPRF.blindEvaluate(OPRF.deriveKeyPair(hkdfExpand(bArr4, 32, bArr3, "OprfKey".getBytes(charset)), "OPAQUE-DeriveKeyPair".getBytes(charset), OPRF.createContextString("OPlus-Mobile-Security-".getBytes(charset), 0, 3), this.mECParameterSpec).sks, bArr, this.mECParameterSpec);
        RegistrationResponse registrationResponse = new RegistrationResponse();
        registrationResponse.evaluatedMessage = bArrBlindEvaluate;
        registrationResponse.serverPublicKey = bArr2;
        return registrationResponse;
    }

    public FinalizeRegistrationRequestRecord finalizeRegistrationRequest(byte[] bArr, BigInteger bigInteger, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException, InvalidParameterSpecException {
        return store(deriveRandomPwd(bArr, bigInteger, bArr2), bArr3, bArr4, bArr5);
    }

    public BigInteger getCPrivKey() {
        return this.mCPrivKey;
    }

    public byte[] getCPubKey() {
        return this.mCPubKey;
    }

    public PrivateKey getClientPrivateKey() {
        return this.mClientPrivateKey;
    }

    public PublicKey getClientPublicKey() {
        return this.mClientPublicKey;
    }

    public byte[] getExportKey() {
        return this.mExportKey;
    }

    public SecretKey getExportSecretKey() {
        return this.mExportSecretKey;
    }

    public byte[] getSPubKey() {
        return this.mSPubKey;
    }

    public PublicKey getServerPublicKey() {
        return this.mServerPublicKey;
    }

    public void recoverCredentials(byte[] bArr, BigInteger bigInteger, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) throws EncryptException, KeyException, InvalidKeySpecException, NoSuchAlgorithmException, DigestException, InvalidParameterSpecException {
        byte[] bArrDeriveRandomPwd = deriveRandomPwd(bArr, bigInteger, bArr2);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrStrXor = strXor(hkdfExpand(hkdfExpand(bArrDeriveRandomPwd, 32, "MaskingKey".getBytes(charset)), bArr3.length, bArr4, "CredentialResponsePad".getBytes(charset)), bArr3);
        byte[] bArr7 = new byte[33];
        byte[] bArr8 = new byte[32];
        int length = bArrStrXor.length - 65;
        byte[] bArr9 = new byte[length];
        System.arraycopy(bArrStrXor, 0, bArr7, 0, 33);
        System.arraycopy(bArrStrXor, 33, bArr8, 0, 32);
        System.arraycopy(bArrStrXor, bArrStrXor.length - length, bArr9, 0, length);
        recover(bArrDeriveRandomPwd, bArr7, bArr8, bArr9, bArr5, bArr6);
    }
}
