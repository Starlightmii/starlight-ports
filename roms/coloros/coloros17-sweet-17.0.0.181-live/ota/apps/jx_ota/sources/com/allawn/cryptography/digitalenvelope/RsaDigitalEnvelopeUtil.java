package com.allawn.cryptography.digitalenvelope;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.RsaUtil;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.digitalenvelope.entity.RsaSceneData;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.SceneUtil;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public class RsaDigitalEnvelopeUtil {
    public static final String PROTECTED_KEY_TAG = "protectedKey";
    private static final Object RSA_SCENE_DATA_LOCK = new Object();
    private static final String TAG = "RsaDigitalEnvelopeUtil";

    public static RsaSceneData createAndSaveSceneData(CryptoCore cryptoCore, String str, SceneConfig sceneConfig) throws NoSuchAlgorithmException {
        RsaSceneData rsaSceneData = new RsaSceneData(sceneConfig.getNegotiationAlgorithm());
        SceneUtil.setSceneData(sceneConfig, rsaSceneData);
        EncryptAlgorithmEnum encryptAlgorithm = sceneConfig.getEncryptAlgorithm();
        rsaSceneData.setEncryptKey(generateEncryptKey(encryptAlgorithm.getAlgorithm(), encryptAlgorithm.getKeyLength()));
        LogUtil.d(TAG, "createAndSaveSceneData generate a latest secret key.");
        if (sceneConfig.isNeedReuse()) {
            synchronized (RSA_SCENE_DATA_LOCK) {
                try {
                    SceneData sceneData = cryptoCore.getSceneData(str, sceneConfig.getScene());
                    if (sceneData == null || sceneData.isExpired() || !(sceneData instanceof RsaSceneData)) {
                        LogUtil.d(TAG, "createAndSaveSceneData adopt and save to cryptoCore");
                        cryptoCore.saveSceneData(str, rsaSceneData);
                    } else {
                        rsaSceneData = (RsaSceneData) sceneData;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return rsaSceneData;
    }

    public static SecretKey generateEncryptKey(EncryptEnum encryptEnum, int i9) throws NoSuchAlgorithmException {
        if (EncryptEnum.AES == encryptEnum) {
            return KeyUtil.generateAesKey(i9);
        }
        throw new IllegalArgumentException(encryptEnum.name());
    }

    public static byte[] generateProtectedKey(SecretKey secretKey, PublicKey publicKey) throws EncryptException, InvalidKeyException {
        return RsaUtil.encrypt(secretKey.getEncoded(), publicKey);
    }

    public static SecretKey getDecryptKey(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return KeyUtil.bytesToSecretKey(RsaUtil.decrypt(bArr, privateKey), KeyUtil.AES);
    }
}
