package com.allawn.cryptography.keymanager;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.authentication.AuthenticationSignatureMethod;
import com.allawn.cryptography.authentication.ChallengeClient;
import com.allawn.cryptography.digitalenvelope.EciesDigitalEnvelope;
import com.allawn.cryptography.digitalenvelope.RsaDigitalEnvelope;
import com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationParam;
import com.allawn.cryptography.exception.InvalidAccountException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.InvalidChallengeException;
import com.allawn.cryptography.exception.InvalidTimestampException;
import com.allawn.cryptography.groupkey.entity.GukConfig;
import com.allawn.cryptography.keymanager.entity.KeyRegisterParameters;
import com.allawn.cryptography.keymanager.entity.KeyRegisterResponse;
import com.allawn.cryptography.security.attestation.AttestationManager;
import com.allawn.cryptography.security.attestation.AttestationParameters;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import com.allawn.cryptography.util.ThreadUtil;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class KeyRegisterManager {
    private static final String ACCESS_ID = "accessId";
    private static final String ACCOUNT_AUTH_MSG = "accountAuthMsg";
    private static final int ACCOUNT_EXPIRED_LOGIN_STATE = 3001602;
    private static final int ACCOUNT_EXPIRED_TOKEN = 3001601;
    private static final int ACCOUNT_INVALID_LOGIN_STATE = 3001603;
    private static final String APPLICATION_ID = "applicationId";
    private static final String APPLICATION_KEYS_INFO = "applicationKeysInfo";
    private static final String APPLICATION_KEY_ALIAS_ENC = "ENCRYPT";
    private static final String APPLICATION_KEY_ALIAS_SIGH = "SIGN";
    private static final String ATTESTATION_CIPHER = "attestationCipher";
    private static final String ATTESTATION_DATA = "attestationData";
    private static final String AUTH_MESSAGE = "authMsg";
    private static final String AUTH_TYPE = "authType";
    private static final String BIZ = "bizId";
    private static final String CERT_VERSION = "certVersion";
    public static final int DEFAULT_VALID_DAYS = 180;
    private static final String DEVICE_ID = "deviceId";
    private static final String EXPIRE_TIME = "expireTime";
    private static final String FORCE = "force";
    private static final String FORMAT = "format";
    private static final String FORMAT_RAW = "raw";
    private static final String FORMAT_X509 = "x.509v3";
    private static final String NONCE = "nonce";
    private static final String PACK = "pack";
    private static final String PUBLIC_KEY_FOR_ENCRYPT = "publicKey4Encrypt";
    private static final String PUBLIC_KEY_FOR_SIGN = "publicKey4Sign";
    private static final String REGISTER_COMMIT_PATH = "/crypto/cert/register/commit";
    private static final String REGISTER_PREPARE_PATH = "/crypto/cert/register/prepare";
    private static final int REGISTER_STATUS_INVALID_NONCE = 3001509;
    private static final int REGISTER_STATUS_INVALID_TIMESTAMP = 3001508;
    private static final int REGISTER_STATUS_NO_NEED_RESET = 3001511;
    private static final String SIGNATURE = "sign";
    private static final String SIGNING_CERTIFICATE = "signingCert";
    private static final String TAG = "KeyRegisterManager";
    private static final String TIME_STAMP = "timeStamp";
    private boolean isSignWithTrustRoot = false;
    private int mExpireDays;
    private final String mHostname;
    private final KeyRegisterParameters mParameters;

    public KeyRegisterManager(KeyRegisterParameters keyRegisterParameters) {
        this.mParameters = keyRegisterParameters;
        this.mHostname = keyRegisterParameters.getHostname();
        this.mExpireDays = keyRegisterParameters.getExpireDays();
    }

    private void checkParameter() throws InvalidArgumentException {
        if (this.mParameters == null) {
            throw new InvalidArgumentException("Parameter cannot be empty");
        }
        String str = this.mHostname;
        if (str == null || str.isEmpty()) {
            throw new InvalidArgumentException("Hostname cannot be empty");
        }
        if (this.mParameters.getDevice() == null || this.mParameters.getDevice().isEmpty()) {
            throw new InvalidArgumentException("Device id cannot be empty");
        }
        if (this.mParameters.getBiz() == null || this.mParameters.getBiz().isEmpty()) {
            throw new InvalidArgumentException("Biz name cannot be empty");
        }
    }

    private int createUniProofApplicationKeyInfo(final JSONArray jSONArray, final String str, long j2, final JSONArray jSONArray2) {
        if (this.mParameters.getPeerPublicKey4Encrypt() != null && this.mParameters.getPeerPublicKeyVersion() != 0) {
            if (j2 == -1) {
                j2 = DateUtil.now();
            }
            final long j3 = j2;
            try {
                return ((Integer) ThreadUtil.postOnBackgroundThread(new Callable<Integer>() { // from class: com.allawn.cryptography.keymanager.KeyRegisterManager.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public Integer call() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        KeyRegisterManager.this.createUniProofApplicationKeyInfo(KeyRegisterManager.APPLICATION_KEY_ALIAS_SIGH, str, j3, jSONObject, jSONArray2);
                        KeyRegisterManager.this.createUniProofApplicationKeyInfo(KeyRegisterManager.APPLICATION_KEY_ALIAS_ENC, str, j3, jSONObject2, null);
                        jSONArray.put(jSONObject);
                        jSONArray.put(jSONObject2);
                        return 5;
                    }
                }).get(1L, TimeUnit.SECONDS)).intValue();
            } catch (InterruptedException | ExecutionException | TimeoutException e3) {
                LogUtil.d(TAG, "createUniProofApplicationKeyInfo fail. " + e3);
            }
        }
        return -1;
    }

    private String encryptAttestationData(String str) throws EncryptException, JSONException {
        String strEncrypt;
        PublicKey peerPublicKey4Encrypt = this.mParameters.getPeerPublicKey4Encrypt();
        long peerPublicKeyVersion = this.mParameters.getPeerPublicKeyVersion();
        JSONObject jSONObject = new JSONObject();
        String algorithm = peerPublicKey4Encrypt.getAlgorithm();
        algorithm.getClass();
        if (algorithm.equals(KeyUtil.EC)) {
            EciesDigitalEnvelope eciesDigitalEnvelope = new EciesDigitalEnvelope(DigitalEnvelopeCipherEnum.AES256GCM);
            eciesDigitalEnvelope.setEncryptPublicKey(peerPublicKey4Encrypt);
            EciesNegotiationParam eciesNegotiationParam = new EciesNegotiationParam();
            eciesNegotiationParam.setUseSalt(true);
            eciesDigitalEnvelope.setNegotiationParam(eciesNegotiationParam);
            strEncrypt = eciesDigitalEnvelope.encrypt(str.getBytes(StandardCharsets.UTF_8));
        } else {
            if (!algorithm.equals(KeyUtil.RSA)) {
                throw new IllegalArgumentException("Unsupported " + peerPublicKey4Encrypt.getAlgorithm() + " key type");
            }
            RsaDigitalEnvelope rsaDigitalEnvelope = new RsaDigitalEnvelope(DigitalEnvelopeCipherEnum.AES256GCM);
            rsaDigitalEnvelope.setEncryptPublicKey(peerPublicKey4Encrypt);
            strEncrypt = rsaDigitalEnvelope.encrypt(str.getBytes(StandardCharsets.UTF_8));
        }
        JSONObject jSONObject2 = new JSONObject(strEncrypt);
        jSONObject.put(ATTESTATION_CIPHER, jSONObject2.getJSONObject(CipherUtil.CIPHER_INFO_TAG));
        jSONObject2.remove(CipherUtil.CIPHER_INFO_TAG);
        jSONObject2.put(CERT_VERSION, peerPublicKeyVersion);
        jSONObject.put(PACK, jSONObject2);
        return jSONObject.toString();
    }

    private String getAntiReplayParamInCommit(JSONObject jSONObject) throws EncryptException, JSONException {
        if (!this.mParameters.isNeedAntiReplay()) {
            return "";
        }
        String challenge = getChallenge(REGISTER_COMMIT_PATH);
        jSONObject.put(NONCE, challenge);
        long timestamp = getTimestamp();
        String strConcatWithoutSeparator = PackUtil.concatWithoutSeparator(String.valueOf(timestamp), challenge);
        jSONObject.put(TIME_STAMP, timestamp);
        return strConcatWithoutSeparator;
    }

    private String getChallenge(String str) throws EncryptException {
        return new ChallengeClient(this.mParameters.getBiz(), this.mParameters.getDevice(), this.mHostname).getChallenge(str);
    }

    private String getCommonAttestationData(String str, long j2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put(NONCE, str);
        }
        if (j2 != -1) {
            jSONObject.put(TIME_STAMP, j2);
        } else {
            j2 = DateUtil.now();
        }
        jSONObject.put(APPLICATION_ID, HashUtil.sha256(this.mParameters.getApplicationId()));
        jSONObject.put(DEVICE_ID, this.mParameters.getDevice());
        jSONObject.put(PUBLIC_KEY_FOR_ENCRYPT, this.mParameters.getPublicKey4Encrypt());
        jSONObject.put(PUBLIC_KEY_FOR_SIGN, this.mParameters.getPublicKey4Sign());
        jSONObject.put(EXPIRE_TIME, TimeUnit.DAYS.toMillis(this.mExpireDays) + j2);
        return jSONObject.toString();
    }

    private JSONObject getPskApplicationKeyInfo(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ATTESTATION_DATA, str);
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            GukConfig gukConfig = new GukConfig();
            gukConfig.setInfo(this.mParameters.getBiz().getBytes(StandardCharsets.UTF_8));
            gukConfig.setSalt(bArr);
            jSONObject.put(AUTH_MESSAGE, AuthenticationSignatureMethod.pskSign(str, gukConfig));
            return jSONObject;
        } catch (InterruptedException | ExecutionException | TimeoutException e3) {
            LogUtil.d(TAG, "getPskApplicationKeyInfo pskSign fail. " + e3);
            return null;
        } catch (JSONException e10) {
            LogUtil.w(TAG, "getPskApplicationKeyInfo fail. " + e10);
            return null;
        }
    }

    private JSONObject getSimpleApplicationKeyInfo(String str) throws EncryptException, JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ATTESTATION_DATA, str);
        jSONObject.put(AUTH_MESSAGE, this.mParameters.getCustomSimpleAuthCallback() == null ? AuthenticationSignatureMethod.simpleSign(str, this.mParameters.getBiz()) : this.mParameters.getCustomSimpleAuthCallback().sign(str));
        return jSONObject;
    }

    private int getSimpleAuthType() {
        if (this.mParameters.getCustomSimpleAuthCallback() == null) {
            return 3;
        }
        return this.mParameters.getCustomSimpleAuthCallback().getAuthType();
    }

    private long getTimestamp() {
        long serviceTime = DateUtil.getServiceTime(this.mHostname);
        if (serviceTime == -1 && DateUtil.updateOpenServiceTime(this.mHostname)) {
            serviceTime = DateUtil.getServiceTime(this.mHostname);
        }
        return serviceTime == -1 ? DateUtil.now() : serviceTime;
    }

    private int makeApplicationKeysInfo(JSONObject jSONObject) throws EncryptException, JSONException, SignatureException {
        String challenge;
        long timestamp;
        JSONObject pskApplicationKeyInfo;
        String commonAttestationData = null;
        if (this.mParameters.isNeedAntiReplay()) {
            try {
                challenge = getChallenge(REGISTER_PREPARE_PATH);
            } catch (EncryptException e3) {
                LogUtil.e(TAG, "makeApplicationKeysInfo getChallenge fail: " + e3);
                challenge = null;
            }
            timestamp = getTimestamp();
        } else {
            timestamp = -1;
            challenge = null;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        int iCreateUniProofApplicationKeyInfo = createUniProofApplicationKeyInfo(jSONArray, challenge, timestamp, jSONArray2);
        if (iCreateUniProofApplicationKeyInfo != -1) {
            jSONObject.put(SIGNING_CERTIFICATE, jSONArray2);
            this.isSignWithTrustRoot = true;
            this.mExpireDays = Math.min(this.mExpireDays, 90);
        } else {
            commonAttestationData = getCommonAttestationData(challenge, timestamp);
        }
        if (iCreateUniProofApplicationKeyInfo == -1 && (pskApplicationKeyInfo = getPskApplicationKeyInfo(commonAttestationData)) != null) {
            jSONArray.put(pskApplicationKeyInfo);
            this.isSignWithTrustRoot = true;
            iCreateUniProofApplicationKeyInfo = 2;
        }
        if (iCreateUniProofApplicationKeyInfo == -1) {
            try {
                jSONArray.put(getSimpleApplicationKeyInfo(commonAttestationData));
                iCreateUniProofApplicationKeyInfo = getSimpleAuthType();
            } catch (EncryptException e10) {
                throw new SignatureException("Sign error: " + e10);
            }
        }
        jSONObject.put(APPLICATION_KEYS_INFO, jSONArray);
        jSONObject.put(AUTH_TYPE, iCreateUniProofApplicationKeyInfo);
        return iCreateUniProofApplicationKeyInfo;
    }

    public KeyRegisterResponse commit(String str, PrivateKey privateKey) {
        KeyRegisterResponse keyRegisterResponse = new KeyRegisterResponse();
        try {
            checkParameter();
            if (str == null) {
                throw new InvalidArgumentException("AccessId cannot be empty");
            }
            if (privateKey == null) {
                throw new InvalidArgumentException("Key for sign cannot be empty");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ACCESS_ID, str);
            jSONObject.put(BIZ, this.mParameters.getBiz());
            jSONObject.put(DEVICE_ID, this.mParameters.getDevice());
            jSONObject.put(SIGNATURE, Base64Utils.encodeToString(EccUtil.ecdsaSignWithSha256((str + this.mParameters.getBiz() + this.mParameters.getDevice() + getAntiReplayParamInCommit(jSONObject)).getBytes(StandardCharsets.UTF_8), privateKey)));
            String strOrganizeURL = HttpUtil.organizeURL(this.mParameters.getHostname(), REGISTER_COMMIT_PATH);
            StringBuilder sb2 = new StringBuilder("commit start to send ");
            sb2.append(this.mParameters.getBiz());
            sb2.append(" register commit");
            LogUtil.d(TAG, sb2.toString());
            HttpUtil.HttpResponse httpResponsePostAndGetBody = HttpUtil.postAndGetBody(jSONObject.toString(), strOrganizeURL);
            if (httpResponsePostAndGetBody.isSuccess()) {
                keyRegisterResponse.setSuccess(true);
                LogUtil.d(TAG, "commit " + this.mParameters.getBiz() + " application public key success");
                return keyRegisterResponse;
            }
            int code = httpResponsePostAndGetBody.getCode();
            keyRegisterResponse.setExceptionCode(code);
            if (code == REGISTER_STATUS_INVALID_TIMESTAMP) {
                throw new InvalidTimestampException("Key commit error: " + httpResponsePostAndGetBody.getBody());
            }
            if (code == REGISTER_STATUS_INVALID_NONCE) {
                throw new InvalidChallengeException("Key commit error: " + httpResponsePostAndGetBody.getBody());
            }
            throw new IOException("Key register commit error: " + httpResponsePostAndGetBody.getBody());
        } catch (EncryptException | InvalidArgumentException | InvalidChallengeException | InvalidTimestampException | IOException | JSONException e3) {
            LogUtil.e(TAG, "commit error. " + e3);
            keyRegisterResponse.setException(e3);
        }
    }

    public int getExpireDays() {
        return this.mExpireDays;
    }

    public KeyRegisterParameters getParameters() {
        return this.mParameters;
    }

    public KeyRegisterResponse register(boolean z10) {
        KeyRegisterResponse keyRegisterResponse = new KeyRegisterResponse();
        try {
            this.isSignWithTrustRoot = false;
            checkParameter();
            if (this.mParameters.getPublicKey4Encrypt() == null || this.mParameters.getPublicKey4Sign() == null) {
                throw new InvalidArgumentException("Public key cannot be empty");
            }
            JSONObject jSONObject = new JSONObject();
            String accountAuthMsg = this.mParameters.getAccountAuthMsg();
            String str = "";
            if (accountAuthMsg != null) {
                this.isSignWithTrustRoot = true;
                jSONObject.put(ACCOUNT_AUTH_MSG, accountAuthMsg);
                str = " with account info";
            }
            jSONObject.put(BIZ, this.mParameters.getBiz());
            jSONObject.put(FORCE, z10 ? 1 : 0);
            int iMakeApplicationKeysInfo = makeApplicationKeysInfo(jSONObject);
            keyRegisterResponse.setSignWithTrustRoot(this.isSignWithTrustRoot);
            String strOrganizeURL = HttpUtil.organizeURL(this.mParameters.getHostname(), REGISTER_PREPARE_PATH);
            LogUtil.d(TAG, "register start to register " + this.mParameters.getBiz() + " application public key online" + str + ", auth type is " + iMakeApplicationKeysInfo);
            HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), strOrganizeURL);
            if (httpResponsePost.isSuccess()) {
                keyRegisterResponse.setSuccess(true);
                keyRegisterResponse.setAccessId(httpResponsePost.getData());
                LogUtil.d(TAG, "register prepare " + this.mParameters.getBiz() + " application public key success");
            } else {
                int code = httpResponsePost.getCode();
                if (code != REGISTER_STATUS_NO_NEED_RESET) {
                    keyRegisterResponse.setExceptionCode(code);
                    if (code == ACCOUNT_EXPIRED_TOKEN || code == ACCOUNT_EXPIRED_LOGIN_STATE || code == ACCOUNT_INVALID_LOGIN_STATE) {
                        throw new InvalidAccountException("Key register error: " + httpResponsePost.getBody());
                    }
                    if (code == REGISTER_STATUS_INVALID_TIMESTAMP) {
                        throw new InvalidTimestampException("Key register error: " + httpResponsePost.getBody());
                    }
                    if (code == REGISTER_STATUS_INVALID_NONCE) {
                        throw new InvalidChallengeException("Key register error: " + httpResponsePost.getBody());
                    }
                    throw new IOException("Key register error: " + httpResponsePost.getBody());
                }
                keyRegisterResponse.setSuccess(true);
                keyRegisterResponse.setNoNeedReset(true);
                LogUtil.d(TAG, "register prepare " + this.mParameters.getBiz() + " application public key no need reset");
            }
            return keyRegisterResponse;
        } catch (EncryptException | InvalidAccountException | InvalidArgumentException | InvalidChallengeException | InvalidTimestampException | IOException | SignatureException | JSONException e3) {
            LogUtil.e(TAG, "register error. " + e3);
            keyRegisterResponse.setException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createUniProofApplicationKeyInfo(String str, String str2, long j2, JSONObject jSONObject, JSONArray jSONArray) throws EncryptException, JSONException, NoSuchAlgorithmException, CertificateEncodingException {
        String publicKey4Encrypt;
        X509Certificate signingCertEntity;
        if (APPLICATION_KEY_ALIAS_SIGH.equals(str)) {
            publicKey4Encrypt = this.mParameters.getPublicKey4Sign();
        } else {
            publicKey4Encrypt = this.mParameters.getPublicKey4Encrypt();
        }
        AttestationProperties.ApplicationKeyAlgorithmEnum applicationKeyAlgorithmEnumFromName = AttestationProperties.ApplicationKeyAlgorithmEnum.P_256;
        if (this.mParameters.getPublicKeyAlgorithm() != null) {
            applicationKeyAlgorithmEnumFromName = AttestationProperties.ApplicationKeyAlgorithmEnum.fromName(this.mParameters.getPublicKeyAlgorithm());
        }
        AttestationParameters attestationParametersBuild = new AttestationParameters.Builder().setApplicationCustomizeData(this.mParameters.getApplicationCustomizeData()).setApplicationPublicKey(publicKey4Encrypt).setNonce(str2).setDeviceId(this.mParameters.getDevice()).setExpireDays(Math.min(this.mExpireDays, 90)).setApplicationKeyAlias(str).setApplicationKeyAlgorithm(applicationKeyAlgorithmEnumFromName).setTimestamp(j2).setSigningKeyAlias(2).build();
        AttestationManager attestationManager = new AttestationManager();
        if (this.mParameters.getUniProofTargetFormat() == 2) {
            attestationManager.generateX509(attestationParametersBuild);
            jSONObject.put(ATTESTATION_DATA, encryptAttestationData(Base64Utils.encodeToString(attestationManager.getAttestCertificate().getEncoded())));
            jSONObject.put(FORMAT, FORMAT_X509);
        } else {
            attestationManager.generateRaw(attestationParametersBuild);
            byte[] attestationDataSignature = attestationManager.getAttestationDataSignature();
            String strEncodeToString = attestationDataSignature != null ? Base64Utils.encodeToString(attestationDataSignature) : null;
            jSONObject.put(ATTESTATION_DATA, encryptAttestationData(attestationManager.getAttestationData()));
            jSONObject.put(AUTH_MESSAGE, strEncodeToString);
            jSONObject.put(FORMAT, FORMAT_RAW);
        }
        if (jSONArray == null || (signingCertEntity = attestationManager.getSigningCertEntity()) == null) {
            return;
        }
        jSONArray.put(Base64Utils.encodeToString(signingCertEntity.getEncoded()));
    }
}
