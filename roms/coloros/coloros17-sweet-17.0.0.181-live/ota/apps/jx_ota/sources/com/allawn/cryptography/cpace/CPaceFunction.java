package com.allawn.cryptography.cpace;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.data.source.SessionSceneDataRepository;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoConfig;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.entity.Function;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class CPaceFunction extends Function {
    private static final String TAG = "CPaceFunction";
    private final Map<String, CryptoConfig> mCryptoConfigMap;
    private final CryptoCore mCryptoCore;
    private final Map<String, NegotiationParam> mNegotiationParamMap;
    private final SessionSceneDataRepository mSessionSceneDataRepository;
    private final Object mSceneDataLock = new Object();
    private final Object mCryptoConfigLock = new Object();

    public CPaceFunction(CryptoCore cryptoCore, Map<String, NegotiationParam> map, SessionSceneDataRepository sessionSceneDataRepository, Map<String, CryptoConfig> map2) {
        this.mCryptoCore = cryptoCore;
        this.mNegotiationParamMap = map;
        this.mSessionSceneDataRepository = sessionSceneDataRepository;
        this.mCryptoConfigMap = map2;
    }

    private SceneData createAndSaveSceneData(String str, String str2) throws ExecutionException, EncryptException, JSONException, InterruptedException, InvalidArgumentException, SceneNotFoundException, TimeoutException, IOException {
        SceneData sceneData;
        synchronized (this.mSceneDataLock) {
            try {
                sceneData = this.mSessionSceneDataRepository.getSceneData(str, str2);
                if (!(sceneData instanceof CPaceSceneData)) {
                    sceneData = CPaceUtil.createAndSaveSceneData(this.mCryptoCore, str, str2, this.mNegotiationParamMap.get(str2));
                    LogUtil.d(TAG, "createAndSaveSceneData adopt and save to session");
                    this.mSessionSceneDataRepository.addSceneData(str, sceneData);
                    this.mCryptoConfigMap.remove(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sceneData;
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

    private void setCryptoConfig(String str, CPaceSceneData cPaceSceneData) throws SceneNotFoundException {
        if (this.mCryptoConfigMap.containsKey(str)) {
            return;
        }
        synchronized (this.mCryptoConfigLock) {
            try {
                if (!this.mCryptoConfigMap.containsKey(str)) {
                    this.mCryptoConfigMap.put(str, new CPaceCryptoConfig(cPaceSceneData.getVersion()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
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
            SecretKey encryptKey = ((CPaceSceneData) sceneData).getEncryptKey();
            EncryptAlgorithmEnum encryptAlgorithm = sceneData.getEncryptAlgorithm();
            if (EncryptEnum.AES == encryptAlgorithm.getAlgorithm()) {
                return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithm.getMethod())).setCryptoText(cipher).setKey(encryptKey).setIV(iv).build());
            }
            throw new InvalidAlgorithmException(encryptAlgorithm.getAlgorithm().name());
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public String encrypt(byte[] bArr, String str, String str2) throws EncryptException {
        try {
            SceneData sceneData = getSceneData(str, str2);
            if (!(sceneData instanceof CPaceSceneData)) {
                sceneData = createAndSaveSceneData(str, str2);
            }
            CPaceSceneData cPaceSceneData = (CPaceSceneData) sceneData;
            SecretKey encryptKey = cPaceSceneData.getEncryptKey();
            EncryptAlgorithmEnum encryptAlgorithm = cPaceSceneData.getEncryptAlgorithm();
            if (EncryptEnum.AES != encryptAlgorithm.getAlgorithm()) {
                throw new InvalidAlgorithmException(encryptAlgorithm.getAlgorithm().name());
            }
            String strWrap = CipherUtil.wrap(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithm.getMethod())).setCryptoText(bArr).setKey(encryptKey).build()));
            setCryptoConfig(str2, cPaceSceneData);
            return strWrap;
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | IOException | InterruptedException | ExecutionException | TimeoutException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public CryptoConfig getCryptoConfig(String str, String str2) throws EncryptException {
        try {
            if (!this.mCryptoConfigMap.containsKey(str2)) {
                SceneData sceneData = getSceneData(str, str2);
                if (!(sceneData instanceof CPaceSceneData)) {
                    sceneData = createAndSaveSceneData(str, str2);
                }
                setCryptoConfig(str2, (CPaceSceneData) sceneData);
            }
            return this.mCryptoConfigMap.get(str2);
        } catch (InvalidArgumentException | SceneNotFoundException | IOException | InterruptedException | ExecutionException | TimeoutException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public String mac(byte[] bArr, String str, String str2) throws EncryptException {
        try {
            SceneData sceneData = getSceneData(str, str2);
            if (!(sceneData instanceof CPaceSceneData)) {
                sceneData = createAndSaveSceneData(str, str2);
            }
            SceneConfig sceneConfig = this.mCryptoCore.getSceneConfig(str2);
            CPaceSceneData cPaceSceneData = (CPaceSceneData) sceneData;
            SecretKey macKey = cPaceSceneData.getMacKey();
            Mac mac = Mac.getInstance(sceneConfig.getMacAlgorithm().getAlgorithm());
            mac.init(macKey);
            byte[] bArrDoFinal = mac.doFinal(bArr);
            setCryptoConfig(str2, cPaceSceneData);
            return Base64Utils.encodeToString(bArrDoFinal);
        } catch (InvalidArgumentException | SceneNotFoundException | IOException | InterruptedException | InvalidKeyException | NoSuchAlgorithmException | ExecutionException | TimeoutException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
