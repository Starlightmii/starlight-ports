package com.allawn.cryptography.noiseprotocol;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.ec.EllipticCurveOverFpHelper;
import com.allawn.cryptography.ec.EllipticCurvePoint;
import com.allawn.cryptography.noiseprotocol.entity.CipherStatePair;
import com.allawn.cryptography.noiseprotocol.entity.HandshakePattern;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseDHEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHandshakeEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHashEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseModeEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.cbor.CborException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;

/* JADX INFO: loaded from: classes.dex */
public class HandshakeState {
    public static final int CERT = 3;
    public static final int CERT_SN = 4;
    public static final int COMPRESSED_POINT = 5;
    public static final int INITIATOR = 1;
    public static final int PUB_DER = 1;
    public static final int PUB_ID = 2;
    public static final int RESPONDER = 2;
    public static final int STAGE_NEGOTIATION_ERROR = -1;
    public static final int STAGE_NEGOTIATION_FINISH = 100;
    public static final int STAGE_NEGOTIATION_NOT_START = 0;
    private static final String TAG = "HandshakeState";
    public static final int UNCOMPRESSED_POINT = 6;
    private static final byte[] emptyPrologue = new byte[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private KeyPair f3068e;
    private final boolean initiator;
    private boolean isUseDeviceKey;
    private int mCalculateFormat;
    private CipherStatePair mCipherStatePair;
    private final NoiseDHEnum mCurve;
    private int mEphemeralPublicKeyTransFormat;
    private final NoiseHandshakeEnum mHandshakeMode;
    private X509Certificate mLocalStaticCertificate;
    private PrivateKey mLocalStaticPrivateKey;
    private PublicKey mLocalStaticPublicKey;
    private byte[] mLocalStaticPublicKeyID;
    private int mLocalStaticPublicKeyTransFormat;
    private final short[] mMessagePatterns;
    private int mMsgIdx;
    private int mNegotiationStage;
    private byte[] mPrologue;
    private RSChecker mRSChecker;
    private SymmetricState mSymmetricState;
    private byte[] psk;

    /* JADX INFO: renamed from: re, reason: collision with root package name */
    private PublicKey f3069re;
    private PublicKey rs;
    private boolean shouldWrite;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CalFormatEnum {
    }

    public static class DefaultVerifier extends RSChecker {
        private DefaultVerifier() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EphemeralPublicKeyTransFormatEnum {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LocalStaticPublicKeyTransFormatEnum {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RoleEnum {
    }

    public HandshakeState(NoiseModeEnum noiseModeEnum, NonceModeEnum nonceModeEnum, int i9) throws EncryptException {
        this(noiseModeEnum.getHandshakeMode(), noiseModeEnum.getCurve(), noiseModeEnum.getCipherMode(), noiseModeEnum.getHashMode(), nonceModeEnum, i9);
    }

    private byte[] convertCalFormat(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey == null) {
            throw new InvalidKeyException("Missing public key");
        }
        int i9 = this.mCalculateFormat;
        if (i9 != 5 && i9 != 6) {
            return publicKey.getEncoded();
        }
        if (!(publicKey instanceof ECPublicKey)) {
            throw new InvalidKeyException("Only ec public key is supported");
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        return EllipticCurveOverFpHelper.encodePoint1(eCPublicKey.getParams().getCurve(), eCPublicKey.getW(), this.mCalculateFormat == 5);
    }

    private byte[] ecdh(PrivateKey privateKey, PublicKey publicKey) throws EncryptException, NoSuchAlgorithmException {
        if (this.mCurve == NoiseDHEnum.SECP256R1) {
            return EccUtil.ecdh(privateKey, publicKey);
        }
        throw new NoSuchAlgorithmException(this.mCurve + " not found");
    }

    private byte[] getEphemeralPublicKeyForTransmission(PublicKey publicKey) throws InvalidKeyException {
        int i9 = this.mEphemeralPublicKeyTransFormat;
        if (i9 != 5 && i9 != 6) {
            return publicKey.getEncoded();
        }
        if (!(publicKey instanceof ECPublicKey)) {
            throw new InvalidKeyException("Only ec public key is supported");
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        return EllipticCurveOverFpHelper.encodePoint1(eCPublicKey.getParams().getCurve(), eCPublicKey.getW(), this.mEphemeralPublicKeyTransFormat == 5);
    }

    private byte[] getLocalStaticPublicKey() throws InvalidKeyException {
        PublicKey publicKey = this.mLocalStaticPublicKey;
        if (publicKey != null) {
            return convertCalFormat(publicKey);
        }
        throw new InvalidKeyException("Missing local static public key");
    }

    private byte[] getLocalStaticPublicKeyForTransmission() throws NoSuchAlgorithmException, InvalidKeyException, CertificateEncodingException {
        int i9 = this.mLocalStaticPublicKeyTransFormat;
        if (i9 == 2) {
            byte[] bArr = this.mLocalStaticPublicKeyID;
            if (bArr != null) {
                return bArr;
            }
            PublicKey publicKey = this.mLocalStaticPublicKey;
            if (publicKey != null) {
                return HashUtil.sha256(publicKey.getEncoded());
            }
            throw new InvalidKeyException("Missing local static public key");
        }
        if (i9 == 3) {
            X509Certificate x509Certificate = this.mLocalStaticCertificate;
            if (x509Certificate != null) {
                return x509Certificate.getEncoded();
            }
            throw new InvalidKeyException("Missing local static certificate");
        }
        if (i9 == 4) {
            X509Certificate x509Certificate2 = this.mLocalStaticCertificate;
            if (x509Certificate2 != null) {
                return x509Certificate2.getSerialNumber().toByteArray();
            }
            throw new InvalidKeyException("Missing local static certificate");
        }
        if (i9 != 5 && i9 != 6) {
            PublicKey publicKey2 = this.mLocalStaticPublicKey;
            if (publicKey2 != null) {
                return publicKey2.getEncoded();
            }
            throw new InvalidKeyException("Missing local static public key");
        }
        PublicKey publicKey3 = this.mLocalStaticPublicKey;
        if (publicKey3 == null) {
            throw new InvalidKeyException("Missing local static public key");
        }
        if (!(publicKey3 instanceof ECPublicKey)) {
            throw new InvalidKeyException("Only ec public key is supported");
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey3;
        return EllipticCurveOverFpHelper.encodePoint1(eCPublicKey.getParams().getCurve(), eCPublicKey.getW(), i9 == 5);
    }

    private PublicKey parseRemoteEphemeralPublicKey(byte[] bArr, int i9) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidParameterSpecException {
        if (i9 != 5 && i9 != 6) {
            return KeyUtil.bytesToPublicKey(bArr, KeyUtil.EC);
        }
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
        algorithmParameters.init(new ECGenParameterSpec(this.mCurve.getName()));
        return EllipticCurvePoint.createFromEncodedPoint((ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class), bArr).getPublicKey();
    }

    private PublicKey parseRemoteLocalStaticPublicKey(byte[] bArr, int i9) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidParameterSpecException, IOException, CertificateException {
        PublicKey publicKey;
        if (i9 == 3) {
            return this.mRSChecker.verifyCertificate(CertUtils.readCertificate(bArr)).getPublicKey();
        }
        if (i9 == 4) {
            return this.mRSChecker.verifyCertificateSN(bArr).getPublicKey();
        }
        if (i9 == 2) {
            return this.mRSChecker.verifyPublicKeyID(bArr);
        }
        if (i9 == 5 || i9 == 6) {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
            algorithmParameters.init(new ECGenParameterSpec(this.mCurve.getName()));
            publicKey = EllipticCurvePoint.createFromEncodedPoint((ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class), bArr).getPublicKey();
        } else {
            publicKey = KeyUtil.bytesToPublicKey(bArr, KeyUtil.EC);
        }
        return this.mRSChecker.verifyPublicKey(publicKey);
    }

    private CipherStatePair split() throws NoSuchAlgorithmException, InvalidKeyException {
        CipherStatePair cipherStatePairSplit = this.mSymmetricState.split();
        if (!this.initiator) {
            cipherStatePairSplit.swap();
        }
        this.mNegotiationStage = 100;
        return cipherStatePairSplit;
    }

    public void destroy() {
        SymmetricState symmetricState = this.mSymmetricState;
        if (symmetricState != null) {
            symmetricState.destroy();
        }
        byte[] bArr = this.psk;
        if (bArr != null) {
            NoiseUtil.destroy(bArr);
        }
        byte[] bArr2 = this.mPrologue;
        if (bArr2 != null) {
            NoiseUtil.destroy(bArr2);
        }
        CipherStatePair cipherStatePair = this.mCipherStatePair;
        if (cipherStatePair != null) {
            cipherStatePair.destroy();
        }
        this.mNegotiationStage = 0;
    }

    public CipherStatePair getCipherStatePair() {
        return this.mCipherStatePair;
    }

    public NoiseHandshakeEnum getHandshakeMode() {
        return this.mHandshakeMode;
    }

    public int getNegotiationStage() {
        return this.mNegotiationStage;
    }

    public boolean hasCipherStatePair() {
        return this.mCipherStatePair != null;
    }

    public void initialize() throws EncryptException {
        try {
            byte[] bArr = this.mPrologue;
            if (bArr != null) {
                this.mSymmetricState.mixHash(bArr);
            } else {
                this.mSymmetricState.mixHash(emptyPrologue);
            }
            short s3 = this.mMessagePatterns[0];
            if (s3 != 1) {
                if (s3 == 2) {
                    if (this.initiator) {
                        this.mSymmetricState.mixHash(convertCalFormat(this.f3068e.getPublic()));
                    } else {
                        this.mSymmetricState.mixHash(convertCalFormat(this.f3069re));
                    }
                }
            } else if (this.initiator) {
                this.mSymmetricState.mixHash(getLocalStaticPublicKey());
            } else {
                this.mSymmetricState.mixHash(convertCalFormat(this.rs));
            }
            short s9 = this.mMessagePatterns[1];
            if (s9 != 1) {
                if (s9 == 2) {
                    if (this.initiator) {
                        this.mSymmetricState.mixHash(convertCalFormat(this.f3069re));
                    } else {
                        this.mSymmetricState.mixHash(convertCalFormat(this.f3068e.getPublic()));
                    }
                }
            } else if (this.initiator) {
                this.mSymmetricState.mixHash(convertCalFormat(this.rs));
            } else {
                this.mSymmetricState.mixHash(getLocalStaticPublicKey());
            }
            this.mNegotiationStage = 1;
        } catch (InvalidKeyException e3) {
            throw new EncryptException(e3);
        }
    }

    public boolean isShouldWrite() {
        return this.shouldWrite;
    }

    public byte[] readMessage(Message message) throws EncryptException {
        try {
            if (this.shouldWrite || this.mMsgIdx >= this.mMessagePatterns.length) {
                return null;
            }
            while (true) {
                int i9 = this.mMsgIdx;
                short[] sArr = this.mMessagePatterns;
                if (i9 < sArr.length) {
                    this.mMsgIdx = i9 + 1;
                    short s3 = sArr[i9];
                    if (s3 == 255) {
                        this.mNegotiationStage++;
                        this.shouldWrite = true;
                    } else if (s3 != 15) {
                        switch (s3) {
                            case 1:
                                if (message.getSPub() == null) {
                                    throw new IllegalStateException("Pattern definition error");
                                }
                                this.rs = parseRemoteLocalStaticPublicKey(this.mSymmetricState.decryptAndHash(message.getSPub()), message.getSFormat());
                                break;
                                break;
                            case 2:
                                if (message.getEPub() == null) {
                                    throw new IllegalStateException("Pattern definition error");
                                }
                                PublicKey remoteEphemeralPublicKey = parseRemoteEphemeralPublicKey(message.getEPub(), message.getEFormat());
                                this.f3069re = remoteEphemeralPublicKey;
                                this.mSymmetricState.mixHash(convertCalFormat(remoteEphemeralPublicKey));
                                if (HandshakePattern.isPskMode(this.mHandshakeMode)) {
                                    this.mSymmetricState.mixKey(convertCalFormat(this.f3069re));
                                }
                                break;
                                break;
                            case 3:
                                this.mSymmetricState.mixKey(ecdh(this.f3068e.getPrivate(), this.f3069re));
                                break;
                            case 4:
                                if (!this.initiator) {
                                    this.mSymmetricState.mixKey(ecdh(this.mLocalStaticPrivateKey, this.f3069re));
                                } else {
                                    this.mSymmetricState.mixKey(ecdh(this.f3068e.getPrivate(), this.rs));
                                }
                                break;
                            case 5:
                                if (!this.initiator) {
                                    this.mSymmetricState.mixKey(ecdh(this.f3068e.getPrivate(), this.rs));
                                } else {
                                    this.mSymmetricState.mixKey(ecdh(this.mLocalStaticPrivateKey, this.f3069re));
                                }
                                break;
                            case 6:
                                this.mSymmetricState.mixKey(ecdh(this.mLocalStaticPrivateKey, this.rs));
                                break;
                        }
                    } else {
                        this.mSymmetricState.mixKeyAndHash(this.psk);
                    }
                }
            }
            this.shouldWrite = true;
            byte[] bArrDecryptAndHash = message.getPayloadCipher() != null ? this.mSymmetricState.decryptAndHash(message.getPayloadCipher()) : null;
            if (this.mMsgIdx >= this.mMessagePatterns.length) {
                this.mCipherStatePair = split();
            }
            return bArrDecryptAndHash;
        } catch (EncryptException | CborException | IOException | KeyException | NoSuchAlgorithmException | CertificateException | InvalidKeySpecException | InvalidParameterSpecException e3) {
            this.mNegotiationStage = -1;
            throw new EncryptException(e3);
        }
    }

    public void setCalculateFormat(int i9) {
        this.mCalculateFormat = i9;
    }

    public void setLocalStaticPrivateKey(PrivateKey privateKey) {
        this.mLocalStaticPrivateKey = privateKey;
    }

    public void setLocalStaticPublicKey(PublicKey publicKey) {
        setLocalStaticPublicKey(publicKey, null);
    }

    public void setPrologue(byte[] bArr) {
        this.mPrologue = bArr;
    }

    public void setPsk(byte[] bArr) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Psk must be 32 bytes in length");
        }
        this.psk = bArr;
    }

    public void setPublicKeyFormatForTransmission(int i9, int i10) {
        this.mLocalStaticPublicKeyTransFormat = i9;
        this.mEphemeralPublicKeyTransFormat = i10;
    }

    public void setRSChecker(RSChecker rSChecker) {
        this.mRSChecker = rSChecker;
    }

    public void setRs(PublicKey publicKey) {
        this.rs = publicKey;
    }

    public void setS(KeyPair keyPair) {
        if (keyPair == null || keyPair.getPublic() == null || keyPair.getPrivate() == null) {
            return;
        }
        setLocalStaticPublicKey(keyPair.getPublic());
        setLocalStaticPrivateKey(keyPair.getPrivate());
    }

    public Message writeMessage(byte[] bArr) throws EncryptException {
        try {
            if (!this.shouldWrite || this.mMsgIdx >= this.mMessagePatterns.length) {
                return null;
            }
            Message message = new Message();
            while (true) {
                int i9 = this.mMsgIdx;
                short[] sArr = this.mMessagePatterns;
                if (i9 < sArr.length) {
                    this.mMsgIdx = i9 + 1;
                    short s3 = sArr[i9];
                    if (s3 == 255) {
                        this.shouldWrite = false;
                        this.mNegotiationStage++;
                    } else if (s3 != 15) {
                        switch (s3) {
                            case 1:
                                message.setSPub(this.mSymmetricState.encryptAndHash(getLocalStaticPublicKeyForTransmission()), this.mLocalStaticPublicKeyTransFormat);
                                break;
                            case 2:
                                KeyPair keyPairGenerateEcKeyPair = KeyUtil.generateEcKeyPair(this.mCurve.getName());
                                this.f3068e = keyPairGenerateEcKeyPair;
                                this.mSymmetricState.mixHash(convertCalFormat(keyPairGenerateEcKeyPair.getPublic()));
                                if (HandshakePattern.isPskMode(this.mHandshakeMode)) {
                                    this.mSymmetricState.mixKey(convertCalFormat(this.f3068e.getPublic()));
                                }
                                message.setEPub(getEphemeralPublicKeyForTransmission(this.f3068e.getPublic()), this.mEphemeralPublicKeyTransFormat);
                                break;
                            case 3:
                                this.mSymmetricState.mixKey(ecdh(this.f3068e.getPrivate(), this.f3069re));
                                break;
                            case 4:
                                if (!this.initiator) {
                                    this.mSymmetricState.mixKey(ecdh(this.mLocalStaticPrivateKey, this.f3069re));
                                } else {
                                    this.mSymmetricState.mixKey(ecdh(this.f3068e.getPrivate(), this.rs));
                                }
                                break;
                            case 5:
                                if (!this.initiator) {
                                    this.mSymmetricState.mixKey(ecdh(this.f3068e.getPrivate(), this.rs));
                                } else {
                                    this.mSymmetricState.mixKey(ecdh(this.mLocalStaticPrivateKey, this.f3069re));
                                }
                                break;
                            case 6:
                                this.mSymmetricState.mixKey(ecdh(this.mLocalStaticPrivateKey, this.rs));
                                break;
                        }
                    } else {
                        this.mSymmetricState.mixKeyAndHash(this.psk);
                    }
                }
            }
            this.shouldWrite = false;
            if (bArr != null) {
                message.setPayloadCipher(this.mSymmetricState.encryptAndHash(bArr));
            }
            if (this.mMsgIdx >= this.mMessagePatterns.length) {
                this.mCipherStatePair = split();
            }
            return message;
        } catch (EncryptException | CborException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | CertificateEncodingException e3) {
            this.mNegotiationStage = -1;
            throw new EncryptException(e3);
        }
    }

    public HandshakeState(NoiseHandshakeEnum noiseHandshakeEnum, NoiseDHEnum noiseDHEnum, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum, NonceModeEnum nonceModeEnum, int i9) throws EncryptException {
        try {
            this.mHandshakeMode = noiseHandshakeEnum;
            this.mCurve = noiseDHEnum;
            short[] sArrLookup = HandshakePattern.lookup(noiseHandshakeEnum);
            this.mMessagePatterns = sArrLookup;
            if (sArrLookup == null) {
                throw new IllegalArgumentException("Handshake pattern is not recognized");
            }
            this.mSymmetricState = new SymmetricState(NoiseUtil.getProtocolName(noiseHandshakeEnum, noiseDHEnum, noiseCipherEnum, noiseHashEnum), noiseCipherEnum, noiseHashEnum, nonceModeEnum);
            boolean z10 = i9 == 1;
            this.initiator = z10;
            this.shouldWrite = z10;
            this.isUseDeviceKey = false;
            this.mMsgIdx = 2;
            this.mCalculateFormat = 1;
            this.mLocalStaticPublicKeyTransFormat = 1;
            this.mEphemeralPublicKeyTransFormat = 1;
            this.mRSChecker = new DefaultVerifier();
            this.mNegotiationStage = 0;
        } catch (NoSuchAlgorithmException e3) {
            throw new EncryptException(e3);
        }
    }

    public void setLocalStaticPublicKey(PublicKey publicKey, byte[] bArr) {
        this.mLocalStaticPublicKey = publicKey;
        this.mLocalStaticPublicKeyID = bArr;
        this.mLocalStaticCertificate = null;
    }

    public void setLocalStaticPublicKey(X509Certificate x509Certificate) {
        if (x509Certificate != null) {
            this.mLocalStaticCertificate = x509Certificate;
            this.mLocalStaticPublicKey = x509Certificate.getPublicKey();
            this.mLocalStaticPublicKeyID = null;
        }
    }
}
