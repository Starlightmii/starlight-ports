package com.allawn.cryptography.sigma;

import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.BizPublicKeys;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.SceneUtil;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class SigmaUtil {
    private static final Object SIGMA_SCENE_DATA_LOCK = new Object();
    private static final String TAG = "SigmaUtil";

    public static SceneData createAndSaveSceneData(CryptoCore cryptoCore, String str, String str2, NegotiationParam negotiationParam, ExceptionResponse exceptionResponse) throws EncryptException, JSONException, KeyException, SceneNotFoundException, InvalidArgumentException, IOException {
        final PublicKey public4Sign;
        long version;
        String device = cryptoCore.getDevice();
        if (device == null) {
            throw new InvalidArgumentException("DeviceId is null");
        }
        BizPublicKeys bizPublicKeys = cryptoCore.getBizPublicKeys(str, true, KeyUtil.EC, exceptionResponse);
        if (bizPublicKeys != null) {
            public4Sign = bizPublicKeys.getPublic4Sign();
            version = bizPublicKeys.getVersion();
        } else {
            public4Sign = null;
            version = 0;
        }
        if (public4Sign == null) {
            throw new InvalidKeyException("Missing biz public key. " + exceptionResponse.getException());
        }
        if (!public4Sign.getAlgorithm().equals(KeyUtil.EC)) {
            throw new InvalidKeyException("Current scene only supports EC key, not " + public4Sign.getAlgorithm() + ". Please specify the correct biz or biz public key");
        }
        ApplicationKeyPairs applicationKeyPairs = cryptoCore.getApplicationKeyPairs(str, exceptionResponse);
        if (applicationKeyPairs == null) {
            throw new KeyException("Missing application key pair. " + exceptionResponse.getException());
        }
        final String strValueOf = String.valueOf(version);
        SceneConfig sceneConfig = cryptoCore.getSceneConfig(str2);
        SigmaSceneData sigmaSceneData = new SigmaSceneData(sceneConfig.getNegotiationAlgorithm());
        SceneUtil.setSceneData(sceneConfig, sigmaSceneData);
        SigmaSession sigmaSession = new SigmaSession();
        sigmaSession.setBiz(str);
        sigmaSession.setHostname(cryptoCore.getBizHostname(str));
        sigmaSession.setDevice(device);
        sigmaSession.setScene(str2);
        sigmaSession.setKeyIds(strValueOf, applicationKeyPairs.getAccessId());
        SigmaParameters.Builder peerPublicKeyChecker = new SigmaParameters.Builder().setId(applicationKeyPairs.getAccessId()).setLocalPublicKey(applicationKeyPairs.getPublicKeyForSign()).setLocalPrivateKey(applicationKeyPairs.getPrivateKeyForSign()).setLocalPublicKeyFormat(LocalPublicKeyFormatEnum.PUB_FORMAT_ID).setPeerPublicKeyChecker(new Sigma.PeerPublicKeyChecker() { // from class: com.allawn.cryptography.sigma.SigmaUtil.1
            @Override // com.allawn.cryptography.sigma.Sigma.PeerPublicKeyChecker
            public void checkCertificate(X509Certificate x509Certificate) throws KeyException {
            }

            @Override // com.allawn.cryptography.sigma.Sigma.PeerPublicKeyChecker
            public void checkPublicKey(PublicKey publicKey) throws KeyException {
            }

            @Override // com.allawn.cryptography.sigma.Sigma.PeerPublicKeyChecker
            public PublicKey checkPublicKeyID(String str3) throws KeyException {
                if (strValueOf.equals(str3)) {
                    return public4Sign;
                }
                throw new KeyException(e.D("The server public keys used are inconsistent: certVersion=", str3));
            }
        });
        if (sceneConfig.getEncryptAlgorithm() != null) {
            peerPublicKeyChecker.setKeyLength(sceneConfig.getEncryptAlgorithm().getKeyLength() / 8);
        }
        if (negotiationParam instanceof SigmaNegotiationParam) {
            SigmaNegotiationParam sigmaNegotiationParam = (SigmaNegotiationParam) negotiationParam;
            peerPublicKeyChecker.setUseRandomN(sigmaNegotiationParam.isUseRandomN());
            peerPublicKeyChecker.setOtherData(sigmaNegotiationParam.getOtherData());
            sigmaSession.setNeedBizRandomNumber(sigmaNegotiationParam.isNeedBizRandomNumber());
        }
        sigmaSession.setParameters(peerPublicKeyChecker.build());
        sigmaSession.setNegotiationVersion(sigmaSceneData.getVersion());
        if (sceneConfig.isNeedReuse()) {
            synchronized (SIGMA_SCENE_DATA_LOCK) {
                try {
                    SceneData sceneData = cryptoCore.getSceneData(str, sceneConfig.getScene());
                    if (sceneData == null || sceneData.isExpired() || !(sceneData instanceof SigmaSceneData)) {
                        LogUtil.d(TAG, "createAndSaveSceneData send a sigma message to pki server, biz is " + str);
                        sigmaSceneData.setEncryptKey(KeyUtil.bytesToSecretKey(sigmaSession.handshake(), KeyUtil.AES));
                        cryptoCore.saveSceneData(str, sigmaSceneData);
                        LogUtil.d(TAG, "createAndSaveSceneData adopt and save to cryptoCore");
                    } else {
                        sigmaSceneData = (SigmaSceneData) sceneData;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            LogUtil.d(TAG, "createAndSaveSceneData send a sigma message to pki server, biz is " + str);
            sigmaSceneData.setEncryptKey(KeyUtil.bytesToSecretKey(sigmaSession.handshake(), KeyUtil.AES));
        }
        return sigmaSceneData;
    }
}
