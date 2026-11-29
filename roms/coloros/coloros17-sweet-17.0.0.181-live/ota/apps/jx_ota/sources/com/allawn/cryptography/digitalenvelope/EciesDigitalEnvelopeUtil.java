package com.allawn.cryptography.digitalenvelope;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.algorithm.KDFUtil;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.digitalenvelope.entity.EciesCurveEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesKDFEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationInfo;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationParam;
import com.allawn.cryptography.digitalenvelope.entity.EciesSceneData;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.BizPublicKeys;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import com.allawn.cryptography.util.SceneUtil;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EciesDigitalEnvelopeUtil {
    private static final int DEFAULT_KEY_LEN = 32;
    private static final Object EC_SCENE_DATA_LOCK = new Object();
    public static final String INFO_TAG = "info";
    public static final String SALT_TAG = "salt";
    private static final String TAG = "EciesDigitalEnvelopeUtil";
    public static final String TMP_PUBLIC_KEY_TAG = "tmpPublicKey";

    public static EciesSceneData createAndSaveSceneData(CryptoCore cryptoCore, String str, SceneConfig sceneConfig, NegotiationParam negotiationParam) throws EncryptException, NoSuchAlgorithmException, InvalidArgumentException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        PublicKey public4Enc;
        long version;
        ExceptionResponse exceptionResponse = new ExceptionResponse();
        BizPublicKeys bizPublicKeys = cryptoCore.getBizPublicKeys(str, true, KeyUtil.EC, exceptionResponse);
        if (bizPublicKeys != null) {
            public4Enc = bizPublicKeys.getPublic4Enc();
            version = bizPublicKeys.getVersion();
        } else {
            public4Enc = null;
            version = 0;
        }
        if (public4Enc == null) {
            throw new InvalidKeyException("Missing biz public key. " + exceptionResponse.getException());
        }
        if (!public4Enc.getAlgorithm().equals(KeyUtil.EC)) {
            throw new InvalidKeyException("Current scene only supports EC key, not " + public4Enc.getAlgorithm() + ". Please specify the correct biz or biz public key");
        }
        if (negotiationParam != null && !(negotiationParam instanceof EciesNegotiationParam)) {
            throw new InvalidArgumentException("Negotiation parameters only support type EciesNegotiationParam");
        }
        EciesSceneData eciesSceneDataCreateSceneData = createSceneData(sceneConfig, (EciesNegotiationParam) negotiationParam, public4Enc, version);
        LogUtil.d(TAG, "createAndSaveSceneData negotiate a latest secret key");
        if (sceneConfig.isNeedReuse()) {
            synchronized (EC_SCENE_DATA_LOCK) {
                try {
                    SceneData sceneData = cryptoCore.getSceneData(str, sceneConfig.getScene());
                    if (sceneData == null || sceneData.isExpired() || !(sceneData instanceof EciesSceneData)) {
                        cryptoCore.saveSceneData(str, eciesSceneDataCreateSceneData);
                        LogUtil.d(TAG, "createAndSaveSceneData adopt and save to cryptoCore");
                    } else {
                        eciesSceneDataCreateSceneData = (EciesSceneData) sceneData;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return eciesSceneDataCreateSceneData;
    }

    private static EciesSceneData createSceneData(SceneConfig sceneConfig, EciesNegotiationParam eciesNegotiationParam, PublicKey publicKey, long j2) throws EncryptException, NoSuchAlgorithmException, InvalidArgumentException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        EciesSceneData eciesSceneData = new EciesSceneData(sceneConfig.getNegotiationAlgorithm());
        SceneUtil.setSceneData(sceneConfig, eciesSceneData);
        EciesNegotiationInfo eciesNegotiationInfo = new EciesNegotiationInfo();
        eciesSceneData.setEncryptKey(negotiateEncryptKey(EciesCurveEnum.NIST_P, EciesKDFEnum.HKDF256, publicKey, eciesNegotiationParam, sceneConfig.getEncryptAlgorithm() != null ? sceneConfig.getEncryptAlgorithm().getKeyLength() / 8 : 32, eciesNegotiationInfo));
        eciesSceneData.setNegotiationInfo(eciesNegotiationInfo);
        eciesSceneData.setCertVersion(j2);
        return eciesSceneData;
    }

    private static byte[] ecdh(EciesCurveEnum eciesCurveEnum, PrivateKey privateKey, PublicKey publicKey) throws EncryptException, InvalidAlgorithmParameterException {
        if (eciesCurveEnum == EciesCurveEnum.NIST_P) {
            return EccUtil.ecdh(privateKey, publicKey);
        }
        throw new InvalidAlgorithmParameterException("Unsupported " + eciesCurveEnum);
    }

    private static KeyPair generateTempKeyPair(EciesCurveEnum eciesCurveEnum, AlgorithmParameterSpec algorithmParameterSpec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (eciesCurveEnum == EciesCurveEnum.NIST_P) {
            return KeyUtil.generateEcKeyPair(algorithmParameterSpec);
        }
        throw new InvalidAlgorithmParameterException("Unsupported " + eciesCurveEnum);
    }

    public static CipherContainer getCipherContainer(JSONObject jSONObject) throws JSONException {
        return CipherUtil.unwrap(jSONObject.getJSONObject(CipherUtil.CIPHER_INFO_TAG).toString());
    }

    public static SecretKey getDecryptKey(EciesCurveEnum eciesCurveEnum, EciesKDFEnum eciesKDFEnum, PrivateKey privateKey, JSONObject jSONObject, int i9, boolean z10) throws TAInterfaceException, EncryptException, JSONException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        byte[] bArrDecodeFromString = Base64Utils.decodeFromString(jSONObject.getString(TMP_PUBLIC_KEY_TAG));
        if (eciesKDFEnum != EciesKDFEnum.HKDF256) {
            throw new InvalidAlgorithmParameterException("Unsupported " + eciesKDFEnum);
        }
        byte[] bArrDecodeFromString2 = !jSONObject.optString(SALT_TAG).isEmpty() ? Base64Utils.decodeFromString(jSONObject.getString(SALT_TAG)) : null;
        byte[] bArrDecodeFromString3 = jSONObject.optString(INFO_TAG).isEmpty() ? null : Base64Utils.decodeFromString(jSONObject.getString(INFO_TAG));
        if (bArrDecodeFromString2 == null) {
            bArrDecodeFromString2 = new byte[32];
            Arrays.fill(bArrDecodeFromString2, (byte) 0);
        }
        if (bArrDecodeFromString3 == null) {
            bArrDecodeFromString3 = "".getBytes(StandardCharsets.UTF_8);
        }
        return KeyUtil.bytesToSecretKey(z10 ? CryptoEngCmd.pkiEcies(bArrDecodeFromString, bArrDecodeFromString2, bArrDecodeFromString3, i9) : KDFUtil.hkdfWithSha256(ecdh(eciesCurveEnum, privateKey, KeyUtil.bytesToPublicKey(bArrDecodeFromString, KeyUtil.EC)), bArrDecodeFromString2, bArrDecodeFromString3, i9), KeyUtil.AES);
    }

    private static byte[] kdf(byte[] bArr, EciesKDFEnum eciesKDFEnum, EciesNegotiationParam eciesNegotiationParam, int i9, EciesNegotiationInfo eciesNegotiationInfo) throws EncryptException, InvalidAlgorithmParameterException {
        byte[] info;
        boolean useSalt;
        if (eciesKDFEnum != EciesKDFEnum.HKDF256) {
            throw new InvalidAlgorithmParameterException("Unsupported " + eciesKDFEnum);
        }
        if (eciesNegotiationParam != null) {
            info = eciesNegotiationParam.getInfo();
            useSalt = eciesNegotiationParam.getUseSalt();
        } else {
            info = null;
            useSalt = false;
        }
        byte[] bArr2 = new byte[32];
        if (useSalt) {
            new SecureRandom().nextBytes(bArr2);
        } else {
            Arrays.fill(bArr2, (byte) 0);
        }
        if (eciesNegotiationInfo != null) {
            if (useSalt) {
                eciesNegotiationInfo.setSalt(bArr2);
            }
            if (info != null) {
                eciesNegotiationInfo.setInfo(info);
            }
        }
        byte[] bytes = "".getBytes(StandardCharsets.UTF_8);
        if (info == null) {
            info = bytes;
        }
        return KDFUtil.hkdfWithSha256(bArr, bArr2, info, i9);
    }

    public static SecretKey negotiateEncryptKey(EciesCurveEnum eciesCurveEnum, EciesKDFEnum eciesKDFEnum, PublicKey publicKey, EciesNegotiationParam eciesNegotiationParam, int i9, EciesNegotiationInfo eciesNegotiationInfo) throws EncryptException, NoSuchAlgorithmException, InvalidArgumentException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (publicKey == null) {
            throw new InvalidArgumentException("publicKey is null");
        }
        if (!(publicKey instanceof ECPublicKey)) {
            throw new InvalidKeyException("Only supports 'ECPublicKey' type, not '".concat(publicKey.getClass().getName()));
        }
        KeyPair keyPairGenerateTempKeyPair = generateTempKeyPair(eciesCurveEnum, ((ECPublicKey) publicKey).getParams());
        PublicKey publicKey2 = keyPairGenerateTempKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateTempKeyPair.getPrivate();
        if (eciesNegotiationInfo != null) {
            eciesNegotiationInfo.setTmpPublicKey(publicKey2.getEncoded());
        }
        return KeyUtil.bytesToSecretKey(kdf(ecdh(eciesCurveEnum, privateKey, publicKey), eciesKDFEnum, eciesNegotiationParam, i9, eciesNegotiationInfo), KeyUtil.AES);
    }

    public static String packEciesDigitalEnvelopeCipher(EciesKDFEnum eciesKDFEnum, EciesNegotiationInfo eciesNegotiationInfo, CipherContainer cipherContainer) throws JSONException, InvalidAlgorithmParameterException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TMP_PUBLIC_KEY_TAG, Base64Utils.encodeToString(eciesNegotiationInfo.getTmpPublicKey()));
        if (eciesKDFEnum != EciesKDFEnum.HKDF256) {
            throw new InvalidAlgorithmParameterException("Unsupported " + eciesKDFEnum);
        }
        if (eciesNegotiationInfo.getSalt() != null) {
            jSONObject.put(SALT_TAG, Base64Utils.encodeToString(eciesNegotiationInfo.getSalt()));
        }
        if (eciesNegotiationInfo.getInfo() != null) {
            jSONObject.put(INFO_TAG, Base64Utils.encodeToString(eciesNegotiationInfo.getInfo()));
        }
        jSONObject.put(CipherUtil.CIPHER_INFO_TAG, new JSONObject(CipherUtil.wrap(cipherContainer)));
        return jSONObject.toString();
    }

    public static byte[] signSceneData(EciesSceneData eciesSceneData, ApplicationKeyPairs applicationKeyPairs) throws EncryptException, KeyException {
        PrivateKey privateKeyForSign = applicationKeyPairs.getPrivateKeyForSign();
        if (privateKeyForSign == null) {
            LogUtil.w(TAG, "signSceneData missing application key for sign");
            throw new KeyException("Missing application key for sign");
        }
        String accessId = applicationKeyPairs.getAccessId();
        if (accessId != null) {
            return EccUtil.ecdsaSignWithSha256(toSignString(eciesSceneData, accessId).getBytes(StandardCharsets.UTF_8), privateKeyForSign);
        }
        LogUtil.w(TAG, "signSceneData missing application key access id");
        throw new KeyException("Missing application key access id");
    }

    private static String toSignString(EciesSceneData eciesSceneData, String str) {
        EciesNegotiationInfo negotiationInfo = eciesSceneData.getNegotiationInfo();
        return PackUtil.concatWithoutSeparator(str, negotiationInfo.getTmpPublicKey() != null ? Base64Utils.encodeToString(negotiationInfo.getTmpPublicKey()) : null, negotiationInfo.getSalt() != null ? Base64Utils.encodeToString(negotiationInfo.getSalt()) : null, negotiationInfo.getInfo() != null ? Base64Utils.encodeToString(negotiationInfo.getInfo()) : null, String.valueOf(eciesSceneData.getCertVersion()), String.valueOf(eciesSceneData.getVersion()));
    }
}
