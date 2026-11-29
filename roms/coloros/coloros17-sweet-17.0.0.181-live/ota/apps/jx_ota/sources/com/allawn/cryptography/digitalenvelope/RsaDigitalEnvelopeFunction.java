package com.allawn.cryptography.digitalenvelope;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.data.source.SessionSceneDataRepository;
import com.allawn.cryptography.digitalenvelope.entity.RsaCryptoConfig;
import com.allawn.cryptography.digitalenvelope.entity.RsaSceneData;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoConfig;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.Function;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.keymanager.entity.BizPublicKeys;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class RsaDigitalEnvelopeFunction extends Function {
    private static final String TAG = "RsaDigitalEnvelopeFunction";
    private final Map<String, CryptoConfig> mCryptoConfigMap;
    private final CryptoCore mCryptoCore;
    private final SessionSceneDataRepository mSessionSceneDataRepository;
    private final Object mSceneDataLock = new Object();
    private final Object mCryptoConfigLock = new Object();

    public RsaDigitalEnvelopeFunction(CryptoCore cryptoCore, SessionSceneDataRepository sessionSceneDataRepository, Map<String, CryptoConfig> map) {
        this.mCryptoCore = cryptoCore;
        this.mSessionSceneDataRepository = sessionSceneDataRepository;
        this.mCryptoConfigMap = map;
    }

    private RsaSceneData createAndSaveSceneData(String str, String str2) throws NoSuchAlgorithmException, SceneNotFoundException {
        RsaSceneData rsaSceneDataCreateAndSaveSceneData = RsaDigitalEnvelopeUtil.createAndSaveSceneData(this.mCryptoCore, str, this.mCryptoCore.getSceneConfig(str2));
        synchronized (this.mSceneDataLock) {
            try {
                SceneData sceneData = this.mSessionSceneDataRepository.getSceneData(str, str2);
                if (sceneData instanceof RsaSceneData) {
                    rsaSceneDataCreateAndSaveSceneData = (RsaSceneData) sceneData;
                } else {
                    LogUtil.d(TAG, "createAndSaveSceneData adopt and save to session");
                    this.mSessionSceneDataRepository.addSceneData(str, rsaSceneDataCreateAndSaveSceneData);
                    this.mCryptoConfigMap.remove(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rsaSceneDataCreateAndSaveSceneData;
    }

    private RsaCryptoConfig createRsaCryptoConfig(String str, RsaSceneData rsaSceneData) throws EncryptException, InvalidKeyException {
        PublicKey public4Enc;
        long version;
        ExceptionResponse exceptionResponse = new ExceptionResponse();
        BizPublicKeys bizPublicKeys = this.mCryptoCore.getBizPublicKeys(str, true, KeyUtil.RSA, exceptionResponse);
        if (bizPublicKeys != null) {
            public4Enc = bizPublicKeys.getPublic4Enc();
            version = bizPublicKeys.getVersion();
        } else {
            public4Enc = null;
            version = 0;
        }
        long j2 = version;
        if (public4Enc == null) {
            throw new InvalidKeyException("Missing biz public key. " + exceptionResponse.getException());
        }
        if (public4Enc.getAlgorithm().equals(KeyUtil.RSA)) {
            return new RsaCryptoConfig(Base64Utils.encodeToString(RsaDigitalEnvelopeUtil.generateProtectedKey(rsaSceneData.getEncryptKey(), public4Enc)), rsaSceneData.getVersion(), j2);
        }
        throw new InvalidKeyException("Current scene only supports rsa key, not " + public4Enc.getAlgorithm() + ". Please specify the correct biz or biz public Key.");
    }

    private SceneData getSceneData(String str, String str2) throws SceneNotFoundException {
        SceneConfig sceneConfig = this.mCryptoCore.getSceneConfig(str2);
        SceneData sceneData = this.mSessionSceneDataRepository.getSceneData(str, str2);
        if (sceneData != null || !sceneConfig.isNeedReuse()) {
            return sceneData;
        }
        SceneData sceneData2 = this.mCryptoCore.getSceneData(str, str2);
        if (sceneData2 == null || sceneData2.isExpired()) {
            return null;
        }
        this.mSessionSceneDataRepository.addSceneData(str, sceneData2);
        return sceneData2;
    }

    @Override // com.allawn.cryptography.entity.Function
    public byte[] decrypt(String str, String str2, String str3) throws EncryptException {
        try {
            CipherContainer cipherContainerUnwrap = CipherUtil.unwrap(str);
            byte[] cipher = cipherContainerUnwrap.getCipher();
            byte[] iv = cipherContainerUnwrap.getIv();
            SceneData sceneData = getSceneData(str2, str3);
            if (sceneData == null) {
                throw new InvalidKeySpecException("The key is not generated or the key has expired in scene(" + str3 + ")");
            }
            SecretKey encryptKey = ((RsaSceneData) sceneData).getEncryptKey();
            EncryptAlgorithmEnum encryptAlgorithm = sceneData.getEncryptAlgorithm();
            if (EncryptEnum.AES == encryptAlgorithm.getAlgorithm()) {
                return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithm.getMethod())).setCryptoText(cipher).setKey(encryptKey).setIV(iv).build());
            }
            throw new InvalidAlgorithmException(encryptAlgorithm.getAlgorithm().name());
        } catch (EncryptException | InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public String encrypt(byte[] bArr, String str, String str2) throws EncryptException {
        try {
            SceneData sceneData = getSceneData(str, str2);
            if (!(sceneData instanceof RsaSceneData)) {
                sceneData = createAndSaveSceneData(str, str2);
            }
            if (!this.mCryptoConfigMap.containsKey(str2)) {
                synchronized (this.mCryptoConfigLock) {
                    try {
                        if (!this.mCryptoConfigMap.containsKey(str2)) {
                            RsaCryptoConfig rsaCryptoConfigCreateRsaCryptoConfig = createRsaCryptoConfig(str, (RsaSceneData) sceneData);
                            LogUtil.d(TAG, "encrypt start packing digital envelopes, using server public key version " + rsaCryptoConfigCreateRsaCryptoConfig.getNegotiationVersion());
                            this.mCryptoConfigMap.put(str2, rsaCryptoConfigCreateRsaCryptoConfig);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SecretKey encryptKey = ((RsaSceneData) sceneData).getEncryptKey();
            EncryptAlgorithmEnum encryptAlgorithm = sceneData.getEncryptAlgorithm();
            if (EncryptEnum.AES == encryptAlgorithm.getAlgorithm()) {
                return CipherUtil.wrap(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithm.getMethod())).setCryptoText(bArr).setKey(encryptKey).build()));
            }
            throw new IllegalArgumentException(encryptAlgorithm.getAlgorithm().name());
        } catch (InvalidArgumentException | SceneNotFoundException | InvalidKeyException | NoSuchAlgorithmException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public CryptoConfig getCryptoConfig(String str, String str2) throws EncryptException {
        try {
            if (!this.mCryptoConfigMap.containsKey(str2)) {
                SceneData sceneData = getSceneData(str, str2);
                if (!(sceneData instanceof RsaSceneData)) {
                    sceneData = createAndSaveSceneData(str, str2);
                }
                synchronized (this.mCryptoConfigLock) {
                    try {
                        if (!this.mCryptoConfigMap.containsKey(str2)) {
                            RsaCryptoConfig rsaCryptoConfigCreateRsaCryptoConfig = createRsaCryptoConfig(str, (RsaSceneData) sceneData);
                            LogUtil.d(TAG, "getCryptoConfig start packing digital envelopes, using server public key version " + rsaCryptoConfigCreateRsaCryptoConfig.getNegotiationVersion());
                            this.mCryptoConfigMap.put(str2, rsaCryptoConfigCreateRsaCryptoConfig);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.mCryptoConfigMap.get(str2);
        } catch (SceneNotFoundException | InvalidKeyException | NoSuchAlgorithmException e3) {
            throw new EncryptException(e3);
        }
    }
}
