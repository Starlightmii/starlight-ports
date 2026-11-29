package com.allawn.cryptography.noiseprotocol;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.data.source.SessionSceneDataRepository;
import com.allawn.cryptography.entity.CryptoConfig;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.Function;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.noiseprotocol.entity.CipherInfo;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCryptoConfig;
import com.allawn.cryptography.noiseprotocol.entity.NoiseSceneData;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import java.security.KeyException;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class NoiseNegotiationFunction extends Function {
    private static final String TAG = "NoiseNegotiationFunction";
    private final Map<String, CryptoConfig> mCryptoConfigMap;
    private final CryptoCore mCryptoCore;
    private final ExceptionResponse mExceptionResponse;
    private final Map<String, NegotiationParam> mNegotiationParamMap;
    private final SessionSceneDataRepository mSessionSceneDataRepository;
    private final Object mSceneDataLock = new Object();
    private final Object mCryptoConfigLock = new Object();

    public NoiseNegotiationFunction(CryptoCore cryptoCore, Map<String, NegotiationParam> map, SessionSceneDataRepository sessionSceneDataRepository, Map<String, CryptoConfig> map2, ExceptionResponse exceptionResponse) {
        this.mCryptoCore = cryptoCore;
        this.mNegotiationParamMap = map;
        this.mSessionSceneDataRepository = sessionSceneDataRepository;
        this.mCryptoConfigMap = map2;
        this.mExceptionResponse = exceptionResponse;
    }

    private SceneData createAndSaveSceneData(String str, String str2) throws EncryptException, JSONException, KeyException, InvalidArgumentException, SceneNotFoundException, IOException, InvalidAlgorithmException {
        SceneData sceneDataCreateAndSaveSceneData;
        synchronized (this.mSceneDataLock) {
            try {
                SceneData sceneData = this.mSessionSceneDataRepository.getSceneData(str, str2);
                if (sceneData instanceof NoiseSceneData) {
                    sceneDataCreateAndSaveSceneData = (NoiseSceneData) sceneData;
                } else {
                    sceneDataCreateAndSaveSceneData = NoiseUtil.createAndSaveSceneData(this.mCryptoCore, str, str2, this.mNegotiationParamMap.get(str2), this.mExceptionResponse);
                    LogUtil.d(TAG, "createAndSaveSceneData adopt and save to session");
                    this.mSessionSceneDataRepository.addSceneData(str, sceneDataCreateAndSaveSceneData);
                    this.mCryptoConfigMap.remove(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sceneDataCreateAndSaveSceneData;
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
            SceneData sceneData = getSceneData(str2, str3);
            if (sceneData instanceof NoiseSceneData) {
                return ((NoiseSceneData) sceneData).getCipherStatePair().getReceiver().decryptWithAd(null, CipherInfo.createFromJsonString(str));
            }
            throw new InvalidKeySpecException("The key is not generated scene(" + str3 + ")");
        } catch (SceneNotFoundException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public String encrypt(byte[] bArr, String str, String str2) throws EncryptException {
        try {
            SceneData sceneData = getSceneData(str, str2);
            if (!(sceneData instanceof NoiseSceneData)) {
                sceneData = createAndSaveSceneData(str, str2);
            }
            CipherState sender = ((NoiseSceneData) sceneData).getCipherStatePair().getSender();
            if (!this.mCryptoConfigMap.containsKey(str2)) {
                synchronized (this.mCryptoConfigLock) {
                    try {
                        if (!this.mCryptoConfigMap.containsKey(str2)) {
                            this.mCryptoConfigMap.put(str2, new NoiseCryptoConfig(sceneData.getVersion()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return sender.encryptWithAd(null, bArr).toJsonString();
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | IOException | KeyException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public CryptoConfig getCryptoConfig(String str, String str2) throws EncryptException {
        try {
            if (!this.mCryptoConfigMap.containsKey(str2)) {
                SceneData sceneData = getSceneData(str, str2);
                if (!(sceneData instanceof NoiseSceneData)) {
                    sceneData = createAndSaveSceneData(str, str2);
                }
                synchronized (this.mCryptoConfigLock) {
                    try {
                        if (!this.mCryptoConfigMap.containsKey(str2)) {
                            this.mCryptoConfigMap.put(str2, new NoiseCryptoConfig(sceneData.getVersion()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.mCryptoConfigMap.get(str2);
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | IOException | KeyException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
