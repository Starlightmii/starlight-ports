package com.allawn.cryptography.noiseprotocol;

import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.BizPublicKeys;
import com.allawn.cryptography.noiseprotocol.entity.CipherStatePair;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseDHEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHandshakeEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHashEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseNegotiationParam;
import com.allawn.cryptography.noiseprotocol.entity.NoiseSceneData;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.security.keystore.entity.EcKeyGenParameterSpec;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.SceneUtil;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NoiseUtil {
    private static final String BIZ = "biz";
    private static final String BUFFER = "buffer";
    private static final String CERT_VERSION = "certVersion";
    private static final String DEFAULT_LOCAL_KEY_ENCRYPT_ALIAS = "pki_sdk_noise_local_key4Encrypt&";
    private static final String DEVICE_ID = "deviceId";
    private static final String KEY_VERSION = "negotiationVersion";
    private static final String PATTERN = "pattern";
    private static final String SCENE = "scene";
    private static final String TAG = "NoiseUtil";
    private static final String URL_PATH = "/crypto/agreement/noise";
    private static final Object NOISE_SCENE_DATA_LOCK = new Object();
    private static final Object LOCAL_KEY_LOCK = new Object();

    /* JADX INFO: renamed from: com.allawn.cryptography.noiseprotocol.NoiseUtil$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum;

        static {
            int[] iArr = new int[NegotiationAlgorithmEnum.values().length];
            $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum = iArr;
            try {
                iArr[NegotiationAlgorithmEnum.NOISE_KK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_IK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_IX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static byte[] bitwiseXOR(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr.length > bArr2.length ? bArr : bArr2;
        if (bArr.length > bArr2.length) {
            bArr = bArr2;
        }
        byte[] bArr4 = new byte[bArr3.length];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr4[i9] = (byte) (bArr3[i9] ^ bArr[i9]);
        }
        return bArr4;
    }

    private static void checkLocalKeyPairs(KeyPair keyPair) throws InvalidKeyException {
        if (keyPair == null) {
            throw new InvalidKeyException("Missing application key");
        }
        if (keyPair.getPublic().getAlgorithm().equals(KeyUtil.EC)) {
            return;
        }
        throw new InvalidKeyException("Current scene only supports EC key, not " + keyPair.getPublic().getAlgorithm());
    }

    public static SceneData createAndSaveSceneData(CryptoCore cryptoCore, String str, String str2, NegotiationParam negotiationParam, ExceptionResponse exceptionResponse) throws EncryptException, JSONException, KeyException, SceneNotFoundException, InvalidArgumentException, IOException, InvalidAlgorithmException {
        long version;
        PublicKey public4Enc;
        PublicKey publicKey;
        KeyPair keyPair;
        String device = cryptoCore.getDevice();
        if (device == null) {
            throw new InvalidArgumentException("DeviceId is null");
        }
        SceneConfig sceneConfig = cryptoCore.getSceneConfig(str2);
        NoiseSceneData noiseSceneDataCreateSceneData = createSceneData(sceneConfig);
        if (noiseSceneDataCreateSceneData.isRelatedCertificate()) {
            BizPublicKeys bizPublicKeys = cryptoCore.getBizPublicKeys(str, true, KeyUtil.EC, exceptionResponse);
            if (bizPublicKeys != null) {
                public4Enc = bizPublicKeys.getPublic4Enc();
                version = bizPublicKeys.getVersion();
            } else {
                version = 0;
                public4Enc = null;
            }
            if (public4Enc == null) {
                throw new InvalidKeyException("Missing biz public key. " + exceptionResponse.getException());
            }
            if (!public4Enc.getAlgorithm().equals(KeyUtil.EC)) {
                throw new InvalidKeyException("Current scene only supports EC key, not " + public4Enc.getAlgorithm() + ". Please specify the correct biz or biz public key");
            }
        } else {
            version = 0;
            public4Enc = null;
        }
        if (noiseSceneDataCreateSceneData.isRelatedPublicKey()) {
            ApplicationKeyPairs applicationKeyPairs = cryptoCore.getApplicationKeyPairs(str, exceptionResponse);
            if (applicationKeyPairs == null) {
                throw new KeyException("Missing application key pair. " + exceptionResponse.getException());
            }
            keyPair = new KeyPair(applicationKeyPairs.getPublicKeyForEncrypt(), applicationKeyPairs.getPrivateKeyForEncrypt());
            checkLocalKeyPairs(keyPair);
            publicKey = public4Enc;
        } else if (isNeedLocalKey(sceneConfig.getNegotiationAlgorithm())) {
            String strD = e.D(DEFAULT_LOCAL_KEY_ENCRYPT_ALIAS, str);
            KeyPair ecKeyPair = CryptoKeyStore.getEcKeyPair(cryptoCore.getContext(), strD);
            if (ecKeyPair == null) {
                synchronized (LOCAL_KEY_LOCK) {
                    try {
                        ecKeyPair = CryptoKeyStore.getEcKeyPair(cryptoCore.getContext(), strD);
                        if (ecKeyPair == null) {
                            ecKeyPair = CryptoKeyStore.generateEcKeyPair(cryptoCore.getContext(), new EcKeyGenParameterSpec.Builder(strD, 64).setExpireTimeInMillis(DateUtil.now() + TimeUnit.DAYS.toMillis(180L)).build());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                public4Enc = public4Enc;
            }
            keyPair = ecKeyPair;
            checkLocalKeyPairs(keyPair);
            publicKey = public4Enc;
        } else {
            publicKey = public4Enc;
            keyPair = null;
        }
        HandshakeState handshakeStateCreateHandshakeState = createHandshakeState(sceneConfig, keyPair, publicKey, negotiationParam);
        String strName = handshakeStateCreateHandshakeState.getHandshakeMode().name();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DEVICE_ID, device);
        jSONObject.put(BIZ, str);
        jSONObject.put(CERT_VERSION, version);
        jSONObject.put(KEY_VERSION, noiseSceneDataCreateSceneData.getVersion());
        jSONObject.put(SCENE, str2);
        jSONObject.put(PATTERN, strName);
        if (sceneConfig.isNeedReuse()) {
            synchronized (NOISE_SCENE_DATA_LOCK) {
                try {
                    SceneData sceneData = cryptoCore.getSceneData(str, sceneConfig.getScene());
                    if (sceneData == null || sceneData.isExpired() || !(sceneData instanceof NoiseSceneData)) {
                        LogUtil.d(TAG, "createAndSaveSceneData send a handshake(" + strName + ") message to pki server, using server public key version " + version + ", biz is " + str);
                        handshake(handshakeStateCreateHandshakeState, null, jSONObject, cryptoCore.getBizHostname(str), noiseSceneDataCreateSceneData);
                        cryptoCore.saveSceneData(str, noiseSceneDataCreateSceneData);
                        LogUtil.d(TAG, "createAndSaveSceneData adopt and save to cryptoCore");
                    } else {
                        noiseSceneDataCreateSceneData = (NoiseSceneData) sceneData;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            LogUtil.d(TAG, "createAndSaveSceneData send a handshake(" + strName + ") message to pki server, using server public key version " + version + ", biz is " + str);
            handshake(handshakeStateCreateHandshakeState, null, jSONObject, cryptoCore.getBizHostname(str), noiseSceneDataCreateSceneData);
        }
        return noiseSceneDataCreateSceneData;
    }

    private static HandshakeState createHandshakeState(SceneConfig sceneConfig, KeyPair keyPair, PublicKey publicKey, NegotiationParam negotiationParam) throws EncryptException, InvalidAlgorithmException {
        NoiseHandshakeEnum noiseHandshakeEnum;
        NoiseDHEnum noiseDHEnum = NoiseDHEnum.SECP256R1;
        NoiseHashEnum noiseHashEnum = NoiseHashEnum.SHA256;
        NegotiationAlgorithmEnum negotiationAlgorithm = sceneConfig.getNegotiationAlgorithm();
        if (negotiationAlgorithm == NegotiationAlgorithmEnum.NOISE_NN) {
            noiseHandshakeEnum = NoiseHandshakeEnum.NN;
        } else if (negotiationAlgorithm == NegotiationAlgorithmEnum.NOISE_NK) {
            noiseHandshakeEnum = NoiseHandshakeEnum.NK;
        } else if (negotiationAlgorithm == NegotiationAlgorithmEnum.NOISE_KK) {
            noiseHandshakeEnum = NoiseHandshakeEnum.KK;
        } else if (negotiationAlgorithm == NegotiationAlgorithmEnum.NOISE_IK) {
            noiseHandshakeEnum = NoiseHandshakeEnum.IK;
        } else {
            if (negotiationAlgorithm != NegotiationAlgorithmEnum.NOISE_IX) {
                throw new InvalidAlgorithmException(negotiationAlgorithm.name());
            }
            noiseHandshakeEnum = NoiseHandshakeEnum.IX;
        }
        HandshakeState handshakeState = new HandshakeState(noiseHandshakeEnum, noiseDHEnum, NoiseCipherEnum.AESGCM, noiseHashEnum, NonceModeEnum.DEFAULT, 1);
        handshakeState.setS(keyPair);
        handshakeState.setRs(publicKey);
        if (negotiationParam instanceof NoiseNegotiationParam) {
            NoiseNegotiationParam noiseNegotiationParam = (NoiseNegotiationParam) negotiationParam;
            handshakeState.setPrologue(noiseNegotiationParam.getPrologue());
            handshakeState.setPsk(noiseNegotiationParam.getPsk());
        }
        handshakeState.initialize();
        return handshakeState;
    }

    public static MessageDigest createHash(NoiseHashEnum noiseHashEnum) throws NoSuchAlgorithmException {
        if (noiseHashEnum == NoiseHashEnum.SHA256) {
            return MessageDigest.getInstance("SHA-256");
        }
        throw new NoSuchAlgorithmException("Unknown Noise hash algorithm name: " + noiseHashEnum.name());
    }

    private static NoiseSceneData createSceneData(SceneConfig sceneConfig) {
        NoiseSceneData noiseSceneData = new NoiseSceneData(sceneConfig.getNegotiationAlgorithm());
        SceneUtil.setSceneData(sceneConfig, noiseSceneData);
        return noiseSceneData;
    }

    public static void destroy(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public static String getProtocolName(NoiseHandshakeEnum noiseHandshakeEnum, NoiseDHEnum noiseDHEnum, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum) {
        return "Noise_" + noiseHandshakeEnum.toString() + "_" + noiseDHEnum.getName() + "_" + noiseCipherEnum.toString() + "_" + noiseHashEnum.toString();
    }

    private static void handshake(HandshakeState handshakeState, byte[] bArr, JSONObject jSONObject, String str, NoiseSceneData noiseSceneData) throws EncryptException, JSONException, IOException {
        Message messageWriteMessage = handshakeState.writeMessage(bArr);
        if (messageWriteMessage == null) {
            LogUtil.e(TAG, "handshake writeMessage fail, message is null");
            return;
        }
        jSONObject.put(BUFFER, messageWriteMessage.toJsonString());
        HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), HttpUtil.organizeURL(str, URL_PATH));
        if (!httpResponsePost.isSuccess()) {
            throw new IOException("Noise post error: " + httpResponsePost.getBody());
        }
        handshakeState.readMessage(Message.createFromJsonString(httpResponsePost.getData()));
        if (!handshakeState.hasCipherStatePair()) {
            throw new EncryptException("Abnormal handshake status");
        }
        CipherStatePair cipherStatePair = handshakeState.getCipherStatePair();
        resetNonceMode(cipherStatePair, NonceModeEnum.RANDOM_IV);
        noiseSceneData.setCipherStatePair(cipherStatePair);
    }

    public static void intToBytes(int i9, byte[] bArr, int i10) {
        if (bArr.length - i10 < 4) {
            return;
        }
        int i11 = 0;
        while (i11 < 4) {
            int i12 = i11 + 1;
            bArr[i11 + i10] = (byte) ((i9 >> (32 - (i12 * 8))) & 255);
            i11 = i12;
        }
    }

    private static boolean isNeedLocalKey(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        int i9 = AnonymousClass1.$SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[negotiationAlgorithmEnum.ordinal()];
        return i9 == 1 || i9 == 2 || i9 == 3;
    }

    public static void longToBytes(long j2, byte[] bArr, int i9) {
        if (bArr.length - i9 < 8) {
            return;
        }
        int i10 = 0;
        while (i10 < 8) {
            int i11 = i10 + 1;
            bArr[i10 + i9] = (byte) ((j2 >> (64 - (i11 * 8))) & 255);
            i10 = i11;
        }
    }

    public static void resetNonceMode(CipherStatePair cipherStatePair, NonceModeEnum nonceModeEnum) {
        cipherStatePair.getSender().resetNonceMode(nonceModeEnum);
        cipherStatePair.getReceiver().resetNonceMode(nonceModeEnum);
    }
}
