package com.allawn.cryptography.digitalenvelope;

import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.Session;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.data.source.SessionSceneDataRepository;
import com.allawn.cryptography.digitalenvelope.entity.EciesCryptoConfig;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationInfo;
import com.allawn.cryptography.digitalenvelope.entity.EciesSceneData;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoConfig;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.entity.ExceptionCode;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.Function;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.LogUtil;
import dc.a;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class EccDigitalEnvelopeFunction extends Function {
    private static final String TAG = "EccDigitalEnvelopeFunction";
    private final Map<String, CryptoConfig> mCryptoConfigMap;
    private final CryptoCore mCryptoCore;
    private final ExceptionResponse mExceptionResponse;
    private final Map<String, NegotiationParam> mNegotiationParamMap;
    private final Session.SessionAccessId mSessionAccessId;
    private final SessionSceneDataRepository mSessionSceneDataRepository;
    private final Object mSceneDataLock = new Object();
    private final Object mCryptoConfigLock = new Object();

    public EccDigitalEnvelopeFunction(CryptoCore cryptoCore, Map<String, NegotiationParam> map, SessionSceneDataRepository sessionSceneDataRepository, Map<String, CryptoConfig> map2, ExceptionResponse exceptionResponse, Session.SessionAccessId sessionAccessId) {
        this.mCryptoCore = cryptoCore;
        this.mNegotiationParamMap = map;
        this.mSessionSceneDataRepository = sessionSceneDataRepository;
        this.mCryptoConfigMap = map2;
        this.mExceptionResponse = exceptionResponse;
        this.mSessionAccessId = sessionAccessId;
    }

    private EciesSceneData createAndSaveSceneData(String str, String str2) throws EncryptException, NoSuchAlgorithmException, SceneNotFoundException, InvalidArgumentException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        EciesSceneData eciesSceneDataCreateAndSaveSceneData = EciesDigitalEnvelopeUtil.createAndSaveSceneData(this.mCryptoCore, str, this.mCryptoCore.getSceneConfig(str2), this.mNegotiationParamMap.get(str2));
        synchronized (this.mSceneDataLock) {
            try {
                SceneData sceneData = this.mSessionSceneDataRepository.getSceneData(str, str2);
                if (sceneData instanceof EciesSceneData) {
                    eciesSceneDataCreateAndSaveSceneData = (EciesSceneData) sceneData;
                } else {
                    LogUtil.d(TAG, "createAndSaveSceneData adopt and save to session");
                    this.mSessionSceneDataRepository.addSceneData(str, eciesSceneDataCreateAndSaveSceneData);
                    this.mCryptoConfigMap.remove(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eciesSceneDataCreateAndSaveSceneData;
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

    private void setCryptoConfig(String str, String str2, EciesSceneData eciesSceneData, boolean z10) throws EncryptException, KeyException, SceneNotFoundException {
        if (this.mCryptoConfigMap.get(str2) == null) {
            synchronized (this.mCryptoConfigLock) {
                if (this.mCryptoConfigMap.get(str2) == null) {
                    try {
                        EciesNegotiationInfo negotiationInfo = eciesSceneData.getNegotiationInfo();
                        String strEncodeToString = Base64Utils.encodeToString(negotiationInfo.getTmpPublicKey());
                        long version = eciesSceneData.getVersion();
                        long certVersion = eciesSceneData.getCertVersion();
                        byte[] bArrSignCipherInfo = signCipherInfo(str, str2, eciesSceneData);
                        LogUtil.d(TAG, "setCryptoConfig start packing digital envelopes, using server public key version " + certVersion);
                        EciesCryptoConfig eciesCryptoConfig = new EciesCryptoConfig(strEncodeToString, version, certVersion);
                        eciesCryptoConfig.setSalt(negotiationInfo.getSalt());
                        eciesCryptoConfig.setInfo(negotiationInfo.getInfo());
                        eciesCryptoConfig.setSign(bArrSignCipherInfo);
                        this.mCryptoConfigMap.put(str2, eciesCryptoConfig);
                    } catch (KeyException e3) {
                        if (this.mExceptionResponse.getExceptionCode() != 10000 || z10) {
                            throw e3;
                        }
                        LogUtil.d(TAG, "setCryptoConfig accessId inconsistent!");
                    }
                }
            }
        }
    }

    private byte[] signCipherInfo(String str, String str2, EciesSceneData eciesSceneData) throws EncryptException, KeyException, SceneNotFoundException {
        SceneConfig sceneConfig = this.mCryptoCore.getSceneConfig(str2);
        if (!this.mCryptoCore.isNeedRegisterPublicKey(str) || !sceneConfig.isNeedSignNegotiationInfo()) {
            return null;
        }
        ApplicationKeyPairs applicationKeyPairs = this.mCryptoCore.getApplicationKeyPairs(str, this.mExceptionResponse);
        if (applicationKeyPairs == null) {
            throw new KeyException("Missing application key pair. " + this.mExceptionResponse.getException());
        }
        StringBuilder sbL = a.l("signCipherInfo ", str, "(", str2, ") cipherInfo need to sign: ");
        sbL.append(applicationKeyPairs.isRegisterWithTrustRoot());
        LogUtil.d(TAG, sbL.toString());
        if (!applicationKeyPairs.isRegisterWithTrustRoot()) {
            eciesSceneData.clearSignatureInfo();
            return null;
        }
        String accessId = this.mSessionAccessId.getAccessId();
        String accessId2 = applicationKeyPairs.getAccessId();
        if (accessId != null && !accessId.equals(accessId2)) {
            this.mExceptionResponse.clear();
            this.mExceptionResponse.setExceptionCode(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR);
            throw new KeyException("The application key has changed, please re-execute getCipherInfo");
        }
        byte[] signature = eciesSceneData.getSignature();
        if (signature == null || !eciesSceneData.getSignKeyAccessId().equals(accessId2)) {
            LogUtil.d(TAG, e.m("signCipherInfo sign ", str, "(", str2, ") cipherInfo"));
            eciesSceneData.clearSignatureInfo();
            byte[] bArrSignSceneData = EciesDigitalEnvelopeUtil.signSceneData(eciesSceneData, applicationKeyPairs);
            eciesSceneData.setSignatureInfo(bArrSignSceneData, accessId2);
            LogUtil.d(TAG, "signCipherInfo sign " + str + "(" + str2 + ") cipherInfo finish");
            signature = bArrSignSceneData;
        }
        this.mSessionAccessId.setAccessId(accessId2);
        this.mSessionAccessId.addScene(str2);
        return signature;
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
            SecretKey encryptKey = ((EciesSceneData) sceneData).getEncryptKey();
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
            if (!(sceneData instanceof EciesSceneData)) {
                sceneData = createAndSaveSceneData(str, str2);
            }
            EciesSceneData eciesSceneData = (EciesSceneData) sceneData;
            SecretKey encryptKey = eciesSceneData.getEncryptKey();
            EncryptAlgorithmEnum encryptAlgorithm = eciesSceneData.getEncryptAlgorithm();
            if (EncryptEnum.AES != encryptAlgorithm.getAlgorithm()) {
                throw new InvalidAlgorithmException(encryptAlgorithm.getAlgorithm().name());
            }
            String strWrap = CipherUtil.wrap(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithm.getMethod())).setCryptoText(bArr).setKey(encryptKey).build()));
            setCryptoConfig(str, str2, eciesSceneData, false);
            return strWrap;
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidAlgorithmParameterException | KeyException | NoSuchAlgorithmException | NoSuchProviderException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public CryptoConfig getCryptoConfig(String str, String str2) throws EncryptException {
        try {
            if (this.mCryptoConfigMap.get(str2) == null) {
                SceneData sceneData = getSceneData(str, str2);
                if (!(sceneData instanceof EciesSceneData)) {
                    sceneData = createAndSaveSceneData(str, str2);
                }
                setCryptoConfig(str, str2, (EciesSceneData) sceneData, true);
            }
            return this.mCryptoConfigMap.get(str2);
        } catch (InvalidArgumentException | SceneNotFoundException | InvalidAlgorithmParameterException | KeyException | NoSuchAlgorithmException | NoSuchProviderException e3) {
            throw new EncryptException(e3);
        }
    }

    @Override // com.allawn.cryptography.entity.Function
    public String mac(byte[] bArr, String str, String str2) throws EncryptException {
        try {
            SceneData sceneData = getSceneData(str, str2);
            if (!(sceneData instanceof EciesSceneData)) {
                sceneData = createAndSaveSceneData(str, str2);
            }
            SceneConfig sceneConfig = this.mCryptoCore.getSceneConfig(str2);
            EciesSceneData eciesSceneData = (EciesSceneData) sceneData;
            SecretKey encryptKey = eciesSceneData.getEncryptKey();
            Mac mac = Mac.getInstance(sceneConfig.getMacAlgorithm().getAlgorithm());
            mac.init(encryptKey);
            byte[] bArrDoFinal = mac.doFinal(bArr);
            setCryptoConfig(str, str2, eciesSceneData, false);
            return Base64Utils.encodeToString(bArrDoFinal);
        } catch (EncryptException | InvalidArgumentException | SceneNotFoundException | InvalidAlgorithmParameterException | KeyException | NoSuchAlgorithmException | NoSuchProviderException e3) {
            throw new EncryptException(e3);
        }
    }
}
