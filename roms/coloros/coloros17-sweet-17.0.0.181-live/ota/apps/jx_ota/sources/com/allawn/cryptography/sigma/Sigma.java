package com.allawn.cryptography.sigma;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.algorithm.KDFUtil;
import com.allawn.cryptography.algorithm.MACUtil;
import com.allawn.cryptography.ec.EllipticCurveOverFpHelper;
import com.allawn.cryptography.ec.EllipticCurvePoint;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.cbor.CborArray;
import com.allawn.cryptography.util.cbor.CborByteString;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborUnsignedInteger;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Sigma {
    private static final String CIPHER_ALGORITHM = "AES/GCM/NoPadding";
    static final String CIPHER_TEXT = "cipherText";
    static final String E_PUBLIC_KEY = "ePublicKey";
    private static final int GCM_AUTH_TAG_LENGTH = 128;
    static final String IV = "iv";
    private static final int IV_LENGTH = 12;
    private static final String KDF_INFO_ENC = "sigma encrypt key";
    private static final String KDF_INFO_KS = "sigma session key";
    private static final String KDF_INFO_MAC = "sigma mac key";
    private static final int KDF_KEY_LENGTH = 32;
    private static final String KDF_MSG4_ACK = "ack";
    static final String NA = "na";
    static final String NB = "nb";
    static final String OTHER_DATA = "otherData";
    private static final int RANDOM_N_SIZE = 16;
    private static final byte[] SALT_0 = new byte[32];
    static final String SIGNATURE = "signature";
    private static final String S_CERTIFICATE = "certificate";
    private static final String S_ID = "id";
    private static final String S_PUBLIC_KEY = "sPublicKey";
    private static final String TAG = "Sigma";
    private static final String TEMP_KEY_ALGORITHM = "secp256r1";
    private PrivateKey mEPrivateKey;
    private byte[] mEPubCompressed;
    private byte[] mKe;
    private byte[] mKey;
    private byte[] mKm;
    private final SigmaParameters mParameters;
    private byte[] mRandomNa;
    private byte[] mRandomNb;
    private byte[] mRecvEPubCompressed;
    private byte[] mRecvOtherData;
    private final SecureRandom mSecureRandom = new SecureRandom();
    private ECParameterSpec mTempECParameterSpec;
    private byte[] mZ;

    public interface PeerPublicKeyChecker {
        void checkCertificate(X509Certificate x509Certificate) throws KeyException;

        void checkPublicKey(PublicKey publicKey) throws KeyException;

        PublicKey checkPublicKeyID(String str) throws KeyException;
    }

    public Sigma(SigmaParameters sigmaParameters) {
        this.mParameters = sigmaParameters;
    }

    private static byte[] cipher(int i9, byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
        cipher.init(i9, new SecretKeySpec(bArr, KeyUtil.AES), new GCMParameterSpec(GCM_AUTH_TAG_LENGTH, bArr3));
        return cipher.doFinal(bArr2);
    }

    private void packLocalPublicKey(CborArray cborArray) throws InvalidArgumentException, CertificateEncodingException {
        if (this.mParameters.getLocalPublicKeyFormat() == LocalPublicKeyFormatEnum.PUB_FORMAT_ID) {
            if (this.mParameters.getID() == null) {
                throw new InvalidArgumentException("ID is null");
            }
            cborArray.add(new CborByteString(this.mParameters.getID().getBytes(StandardCharsets.UTF_8)));
        } else if (this.mParameters.getLocalPublicKeyFormat() == LocalPublicKeyFormatEnum.PUB_FORMAT_CERT) {
            if (this.mParameters.getLocalCertificate() == null) {
                throw new InvalidArgumentException("Local certificate is null");
            }
            cborArray.add(new CborByteString(this.mParameters.getLocalCertificate().getEncoded()));
        } else {
            if (this.mParameters.getLocalPublicKey() == null) {
                throw new InvalidArgumentException("Local public key is null");
            }
            ECPublicKey eCPublicKey = (ECPublicKey) this.mParameters.getLocalPublicKey();
            cborArray.add(new CborByteString(EllipticCurveOverFpHelper.encodePoint1(eCPublicKey.getParams().getCurve(), eCPublicKey.getW(), true)));
        }
    }

    private PublicKey receiveSPublicKey(JSONObject jSONObject, CborArray cborArray) throws KeyException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidArgumentException, InvalidParameterSpecException, IOException, CertificateException {
        PublicKey publicKeyCheckPublicKeyID;
        PeerPublicKeyChecker peerPublicKeyChecker = this.mParameters.getPeerPublicKeyChecker();
        if (!jSONObject.optString(S_CERTIFICATE).isEmpty()) {
            X509Certificate certificate = CertUtils.readCertificate(Base64Utils.decodeFromString(jSONObject.optString(S_CERTIFICATE)));
            if (peerPublicKeyChecker != null) {
                peerPublicKeyChecker.checkCertificate(certificate);
            }
            publicKeyCheckPublicKeyID = certificate.getPublicKey();
            cborArray.add(new CborByteString(certificate.getEncoded()));
        } else if (!jSONObject.optString(S_PUBLIC_KEY).isEmpty()) {
            byte[] bArrDecodeFromString = Base64Utils.decodeFromString(jSONObject.optString(S_PUBLIC_KEY));
            String peerPublicKeyAlgorithm = this.mParameters.getPeerPublicKeyAlgorithm();
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
            algorithmParameters.init(new ECGenParameterSpec(peerPublicKeyAlgorithm));
            ECPublicKey publicKey = EllipticCurvePoint.createFromEncodedPoint((ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class), bArrDecodeFromString).getPublicKey();
            if (peerPublicKeyChecker != null) {
                peerPublicKeyChecker.checkPublicKey(publicKey);
            }
            cborArray.add(new CborByteString(bArrDecodeFromString));
            publicKeyCheckPublicKeyID = publicKey;
        } else {
            if (jSONObject.optString("id").isEmpty()) {
                throw new InvalidArgumentException("The transmitted data lacks the static public key information of the peer");
            }
            String strOptString = jSONObject.optString("id");
            if (peerPublicKeyChecker == null) {
                throw new InvalidArgumentException("Missing method to map to public key based on id");
            }
            publicKeyCheckPublicKeyID = peerPublicKeyChecker.checkPublicKeyID(strOptString);
            cborArray.add(new CborByteString(strOptString.getBytes(StandardCharsets.UTF_8)));
        }
        if (publicKeyCheckPublicKeyID != null) {
            return publicKeyCheckPublicKeyID;
        }
        throw new InvalidArgumentException("Peer static public key is null after parsing");
    }

    public void clear() {
        this.mTempECParameterSpec = null;
        this.mEPrivateKey = null;
        byte[] bArr = this.mEPubCompressed;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            this.mEPubCompressed = null;
        }
        byte[] bArr2 = this.mRecvEPubCompressed;
        if (bArr2 != null) {
            Arrays.fill(bArr2, (byte) 0);
            this.mRecvEPubCompressed = null;
        }
        byte[] bArr3 = this.mRecvOtherData;
        if (bArr3 != null) {
            Arrays.fill(bArr3, (byte) 0);
            this.mRecvOtherData = null;
        }
        byte[] bArr4 = this.mRandomNa;
        if (bArr4 != null) {
            Arrays.fill(bArr4, (byte) 0);
            this.mRandomNa = null;
        }
        byte[] bArr5 = this.mRandomNb;
        if (bArr5 != null) {
            Arrays.fill(bArr5, (byte) 0);
            this.mRandomNb = null;
        }
        byte[] bArr6 = this.mZ;
        if (bArr6 != null) {
            Arrays.fill(bArr6, (byte) 0);
            this.mZ = null;
        }
        byte[] bArr7 = this.mKe;
        if (bArr7 != null) {
            Arrays.fill(bArr7, (byte) 0);
            this.mKe = null;
        }
        byte[] bArr8 = this.mKm;
        if (bArr8 != null) {
            Arrays.fill(bArr8, (byte) 0);
            this.mKm = null;
        }
        byte[] bArr9 = this.mKey;
        if (bArr9 != null) {
            Arrays.fill(bArr9, (byte) 0);
            this.mKey = null;
        }
    }

    public byte[] getISK() throws EncryptException {
        if (this.mKey == null) {
            byte[] bArr = new byte[32];
            byte[] bArr2 = this.mRandomNa;
            if (bArr2 != null) {
                System.arraycopy(bArr2, 0, bArr, 0, 16);
            }
            byte[] bArr3 = this.mRandomNb;
            if (bArr3 != null) {
                System.arraycopy(bArr3, 0, bArr, 16, bArr3.length);
            }
            this.mKey = KDFUtil.hkdfWithSha256(this.mZ, bArr, (this.mParameters.getKsKdfInfo() == null ? KDF_INFO_KS : this.mParameters.getKsKdfInfo()).getBytes(StandardCharsets.UTF_8), this.mParameters.getKeyLength());
        }
        return this.mKey;
    }

    public String getMsg1() throws EncryptException {
        try {
            KeyPair keyPairGenerateEcKeyPair = KeyUtil.generateEcKeyPair(TEMP_KEY_ALGORITHM);
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateEcKeyPair.getPublic();
            ECParameterSpec params = eCPublicKey.getParams();
            this.mTempECParameterSpec = params;
            this.mEPubCompressed = EllipticCurveOverFpHelper.encodePoint1(params.getCurve(), eCPublicKey.getW(), true);
            this.mEPrivateKey = keyPairGenerateEcKeyPair.getPrivate();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(E_PUBLIC_KEY, Base64Utils.encodeToString(this.mEPubCompressed));
            if (this.mParameters.isUseRandomN()) {
                byte[] bArr = new byte[16];
                this.mRandomNa = bArr;
                this.mSecureRandom.nextBytes(bArr);
                jSONObject.put(NA, Base64Utils.encodeToString(this.mRandomNa));
            }
            if (this.mParameters.getOtherData() != null) {
                jSONObject.put(OTHER_DATA, Base64Utils.encodeToString(this.mParameters.getOtherData()));
            }
            return jSONObject.toString();
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException | JSONException e3) {
            LogUtil.e(TAG, "getMsg1 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public String getMsg3() throws EncryptException {
        try {
            CborArray cborArray = new CborArray();
            cborArray.add(new CborArray(4L).add(new CborUnsignedInteger(0L)).add(new CborUnsignedInteger(0L)));
            byte[] bArr = this.mRandomNb;
            if (bArr != null) {
                cborArray.add(new CborByteString(bArr));
            } else {
                cborArray.add(new CborByteString(new byte[16]));
            }
            packLocalPublicKey(cborArray);
            cborArray.add(new CborByteString(this.mEPubCompressed));
            byte[] bArr2 = this.mRecvOtherData;
            if (bArr2 != null) {
                cborArray.add(new CborByteString(bArr2));
            }
            if (this.mParameters.getOtherData() != null) {
                cborArray.add(new CborByteString(this.mParameters.getOtherData()));
            }
            byte[] bArrEcdsaSign = EccUtil.ecdsaSign(MACUtil.hmacSha256(cborArray.toCborByteArray(), this.mKm), this.mParameters.getLocalPrivateKey());
            JSONObject jSONObject = new JSONObject();
            packLocalPublicKey(jSONObject);
            jSONObject.put(SIGNATURE, Base64Utils.encodeToString(bArrEcdsaSign));
            byte[] bArr3 = new byte[12];
            this.mSecureRandom.nextBytes(bArr3);
            byte[] bArrCipher = cipher(1, this.mKe, jSONObject.toString().getBytes(StandardCharsets.UTF_8), bArr3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(CIPHER_TEXT, Base64Utils.encodeToString(bArrCipher));
            jSONObject2.put("iv", Base64Utils.encodeToString(bArr3));
            return jSONObject2.toString();
        } catch (EncryptException | InvalidArgumentException | CborException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | CertificateEncodingException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "getMsg3 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public String getMsg4() throws EncryptException {
        try {
            CborArray cborArray = new CborArray();
            cborArray.add(new CborArray(4L).add(new CborUnsignedInteger(0L)).add(new CborUnsignedInteger(2L)));
            byte[] bArr = this.mRandomNa;
            if (bArr != null) {
                cborArray.add(new CborByteString(bArr));
            } else {
                cborArray.add(new CborByteString(new byte[16]));
            }
            byte[] bArr2 = this.mRecvOtherData;
            if (bArr2 != null) {
                cborArray.add(new CborByteString(bArr2));
            }
            cborArray.add(new CborByteString((this.mParameters.getMsg4KdfAck() == null ? KDF_MSG4_ACK : this.mParameters.getMsg4KdfAck()).getBytes(StandardCharsets.UTF_8)));
            return Base64Utils.encodeToString(MACUtil.hmacSha256(cborArray.toCborByteArray(), this.mKm));
        } catch (EncryptException | CborException e3) {
            LogUtil.e(TAG, "getMsg4 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public byte[] getReceivedOtherData() {
        return this.mRecvOtherData;
    }

    public String readMsg1AndGetMsg2(String str) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.mRecvEPubCompressed = Base64Utils.decodeFromString(jSONObject.getString(E_PUBLIC_KEY));
            if (!jSONObject.optString(NA).isEmpty()) {
                this.mRandomNa = Base64Utils.decodeFromString(jSONObject.getString(NA));
            }
            if (!jSONObject.optString(OTHER_DATA).isEmpty()) {
                this.mRecvOtherData = Base64Utils.decodeFromString(jSONObject.getString(OTHER_DATA));
            }
            KeyPair keyPairGenerateEcKeyPair = KeyUtil.generateEcKeyPair(TEMP_KEY_ALGORITHM);
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateEcKeyPair.getPublic();
            ECParameterSpec params = eCPublicKey.getParams();
            this.mTempECParameterSpec = params;
            this.mEPubCompressed = EllipticCurveOverFpHelper.encodePoint1(params.getCurve(), eCPublicKey.getW(), true);
            this.mEPrivateKey = keyPairGenerateEcKeyPair.getPrivate();
            ECPublicKey publicKey = EllipticCurvePoint.createFromEncodedPoint(this.mTempECParameterSpec, this.mRecvEPubCompressed).getPublicKey();
            String encKdfInfo = this.mParameters.getEncKdfInfo() == null ? KDF_INFO_ENC : this.mParameters.getEncKdfInfo();
            String encKdfInfo2 = this.mParameters.getMacKdfInfo() == null ? KDF_INFO_MAC : this.mParameters.getEncKdfInfo();
            byte[] bArrEcdh = EccUtil.ecdh(this.mEPrivateKey, publicKey);
            this.mZ = bArrEcdh;
            byte[] bArr = SALT_0;
            Charset charset = StandardCharsets.UTF_8;
            this.mKe = KDFUtil.hkdfWithSha256(bArrEcdh, bArr, encKdfInfo.getBytes(charset), 32);
            this.mKm = KDFUtil.hkdfWithSha256(this.mZ, bArr, encKdfInfo2.getBytes(charset), 32);
            CborArray cborArray = new CborArray();
            cborArray.add(new CborArray(4L).add(new CborUnsignedInteger(0L)).add(new CborUnsignedInteger(1L)));
            byte[] bArr2 = this.mRandomNa;
            if (bArr2 != null) {
                cborArray.add(new CborByteString(bArr2));
            } else {
                cborArray.add(new CborByteString(new byte[16]));
            }
            packLocalPublicKey(cborArray);
            cborArray.add(new CborByteString(this.mEPubCompressed));
            byte[] bArr3 = this.mRecvOtherData;
            if (bArr3 != null) {
                cborArray.add(new CborByteString(bArr3));
            }
            if (this.mParameters.getOtherData() != null) {
                cborArray.add(new CborByteString(this.mParameters.getOtherData()));
            }
            byte[] bArrEcdsaSign = EccUtil.ecdsaSign(MACUtil.hmacSha256(cborArray.toCborByteArray(), this.mKm), this.mParameters.getLocalPrivateKey());
            JSONObject jSONObject2 = new JSONObject();
            packLocalPublicKey(jSONObject2);
            if (this.mParameters.getOtherData() != null) {
                jSONObject2.put(OTHER_DATA, Base64Utils.encodeToString(this.mParameters.getOtherData()));
            }
            jSONObject2.put(SIGNATURE, Base64Utils.encodeToString(bArrEcdsaSign));
            byte[] bArr4 = new byte[12];
            this.mSecureRandom.nextBytes(bArr4);
            byte[] bArrCipher = cipher(1, this.mKe, jSONObject2.toString().getBytes(charset), bArr4);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(E_PUBLIC_KEY, Base64Utils.encodeToString(this.mEPubCompressed));
            if (this.mParameters.isUseRandomN()) {
                byte[] bArr5 = new byte[16];
                this.mRandomNb = bArr5;
                this.mSecureRandom.nextBytes(bArr5);
                jSONObject3.put(NB, Base64Utils.encodeToString(this.mRandomNb));
            }
            jSONObject3.put(CIPHER_TEXT, Base64Utils.encodeToString(bArrCipher));
            jSONObject3.put("iv", Base64Utils.encodeToString(bArr4));
            return jSONObject3.toString();
        } catch (EncryptException | InvalidArgumentException | CborException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | CertificateEncodingException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "readMsg1AndGetMsg2 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public void readMsg2(String str) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.mRecvEPubCompressed = Base64Utils.decodeFromString(jSONObject.getString(E_PUBLIC_KEY));
            if (!jSONObject.optString(NB).isEmpty()) {
                this.mRandomNb = Base64Utils.decodeFromString(jSONObject.getString(NB));
            }
            byte[] bArrDecodeFromString = Base64Utils.decodeFromString(jSONObject.getString(CIPHER_TEXT));
            byte[] bArrDecodeFromString2 = Base64Utils.decodeFromString(jSONObject.getString("iv"));
            ECPublicKey publicKey = EllipticCurvePoint.createFromEncodedPoint(this.mTempECParameterSpec, this.mRecvEPubCompressed).getPublicKey();
            String encKdfInfo = this.mParameters.getEncKdfInfo() == null ? KDF_INFO_ENC : this.mParameters.getEncKdfInfo();
            String encKdfInfo2 = this.mParameters.getMacKdfInfo() == null ? KDF_INFO_MAC : this.mParameters.getEncKdfInfo();
            byte[] bArrEcdh = EccUtil.ecdh(this.mEPrivateKey, publicKey);
            this.mZ = bArrEcdh;
            byte[] bArr = SALT_0;
            Charset charset = StandardCharsets.UTF_8;
            this.mKe = KDFUtil.hkdfWithSha256(bArrEcdh, bArr, encKdfInfo.getBytes(charset), 32);
            this.mKm = KDFUtil.hkdfWithSha256(this.mZ, bArr, encKdfInfo2.getBytes(charset), 32);
            JSONObject jSONObject2 = new JSONObject(new String(cipher(2, this.mKe, bArrDecodeFromString, bArrDecodeFromString2), charset));
            if (!jSONObject2.optString(OTHER_DATA).isEmpty()) {
                this.mRecvOtherData = Base64Utils.decodeFromString(jSONObject2.getString(OTHER_DATA));
            }
            byte[] bArrDecodeFromString3 = Base64Utils.decodeFromString(jSONObject2.getString(SIGNATURE));
            CborArray cborArray = new CborArray();
            cborArray.add(new CborArray(4L).add(new CborUnsignedInteger(0L)).add(new CborUnsignedInteger(1L)));
            byte[] bArr2 = this.mRandomNa;
            if (bArr2 != null) {
                cborArray.add(new CborByteString(bArr2));
            } else {
                cborArray.add(new CborByteString(new byte[16]));
            }
            PublicKey publicKeyReceiveSPublicKey = receiveSPublicKey(jSONObject2, cborArray);
            cborArray.add(new CborByteString(this.mRecvEPubCompressed));
            if (this.mParameters.getOtherData() != null) {
                cborArray.add(new CborByteString(this.mParameters.getOtherData()));
            }
            byte[] bArr3 = this.mRecvOtherData;
            if (bArr3 != null) {
                cborArray.add(new CborByteString(bArr3));
            }
            if (EccUtil.ecdsaVerify(MACUtil.hmacSha256(cborArray.toCborByteArray(), this.mKm), bArrDecodeFromString3, publicKeyReceiveSPublicKey)) {
            } else {
                throw new SignatureException("Message two verification failed");
            }
        } catch (InvalidArgumentException | CborException | IOException | InvalidAlgorithmParameterException | KeyException | NoSuchAlgorithmException | SignatureException | CertificateException | InvalidKeySpecException | InvalidParameterSpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "readMsg2 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public void readMsg3(String str) throws EncryptException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(new String(cipher(2, this.mKe, Base64Utils.decodeFromString(jSONObject.getString(CIPHER_TEXT)), Base64Utils.decodeFromString(jSONObject.getString("iv"))), StandardCharsets.UTF_8));
            byte[] bArrDecodeFromString = Base64Utils.decodeFromString(jSONObject2.getString(SIGNATURE));
            CborArray cborArray = new CborArray();
            cborArray.add(new CborArray(4L).add(new CborUnsignedInteger(0L)).add(new CborUnsignedInteger(0L)));
            byte[] bArr = this.mRandomNb;
            if (bArr != null) {
                cborArray.add(new CborByteString(bArr));
            } else {
                cborArray.add(new CborByteString(new byte[16]));
            }
            PublicKey publicKeyReceiveSPublicKey = receiveSPublicKey(jSONObject2, cborArray);
            cborArray.add(new CborByteString(this.mRecvEPubCompressed));
            if (this.mParameters.getOtherData() != null) {
                cborArray.add(new CborByteString(this.mParameters.getOtherData()));
            }
            byte[] bArr2 = this.mRecvOtherData;
            if (bArr2 != null) {
                cborArray.add(new CborByteString(bArr2));
            }
            if (EccUtil.ecdsaVerify(MACUtil.hmacSha256(cborArray.toCborByteArray(), this.mKm), bArrDecodeFromString, publicKeyReceiveSPublicKey)) {
            } else {
                throw new SignatureException("Message three verification failed");
            }
        } catch (EncryptException | InvalidArgumentException | CborException | IOException | InvalidAlgorithmParameterException | KeyException | NoSuchAlgorithmException | SignatureException | CertificateException | InvalidKeySpecException | InvalidParameterSpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "readMsg3 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public void readMsg4(String str) throws EncryptException {
        try {
            CborArray cborArray = new CborArray();
            cborArray.add(new CborArray(4L).add(new CborUnsignedInteger(0L)).add(new CborUnsignedInteger(2L)));
            byte[] bArr = this.mRandomNa;
            if (bArr != null) {
                cborArray.add(new CborByteString(bArr));
            } else {
                cborArray.add(new CborByteString(new byte[16]));
            }
            if (this.mParameters.getOtherData() != null) {
                cborArray.add(new CborByteString(this.mParameters.getOtherData()));
            }
            cborArray.add(new CborByteString((this.mParameters.getMsg4KdfAck() == null ? KDF_MSG4_ACK : this.mParameters.getMsg4KdfAck()).getBytes(StandardCharsets.UTF_8)));
            if (Arrays.equals(MACUtil.hmacSha256(cborArray.toCborByteArray(), this.mKm), Base64Utils.decodeFromString(str))) {
            } else {
                throw new SignatureException("Message four verification failed");
            }
        } catch (EncryptException | CborException | SignatureException e3) {
            LogUtil.e(TAG, "readMsg4 error. " + e3);
            throw new EncryptException(e3);
        }
    }

    private void packLocalPublicKey(JSONObject jSONObject) throws JSONException, InvalidArgumentException, CertificateEncodingException {
        if (this.mParameters.getLocalPublicKeyFormat() == LocalPublicKeyFormatEnum.PUB_FORMAT_ID) {
            if (this.mParameters.getID() != null) {
                jSONObject.put("id", this.mParameters.getID());
                return;
            }
            throw new InvalidArgumentException("ID is null");
        }
        if (this.mParameters.getLocalPublicKeyFormat() == LocalPublicKeyFormatEnum.PUB_FORMAT_CERT) {
            if (this.mParameters.getLocalCertificate() != null) {
                jSONObject.put(S_CERTIFICATE, Base64Utils.encodeToString(this.mParameters.getLocalCertificate().getEncoded()));
                return;
            }
            throw new InvalidArgumentException("Local certificate is null");
        }
        if (this.mParameters.getLocalPublicKey() != null) {
            ECPublicKey eCPublicKey = (ECPublicKey) this.mParameters.getLocalPublicKey();
            jSONObject.put(S_PUBLIC_KEY, Base64Utils.encodeToString(EllipticCurveOverFpHelper.encodePoint1(eCPublicKey.getParams().getCurve(), eCPublicKey.getW(), true)));
            return;
        }
        throw new InvalidArgumentException("Local public key is null");
    }
}
