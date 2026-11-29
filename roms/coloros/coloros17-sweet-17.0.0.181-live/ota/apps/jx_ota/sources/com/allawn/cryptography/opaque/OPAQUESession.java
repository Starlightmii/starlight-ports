package com.allawn.cryptography.opaque;

import android.content.Context;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.authentication.AuthenticationSignatureMethod;
import com.allawn.cryptography.ec.EllipticCurvePoint;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.groupkey.entity.GukConfig;
import com.allawn.cryptography.keymanager.entity.CustomSimpleAuthCallback;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.FileUtil;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyFactory;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReadWriteLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OPAQUESession {
    private static final String AES_ALGORITHM = "AES/GCM/NoPadding";
    private static final String AUTH_MESSAGE = "authMsg";
    private static final String AUTH_TYPE = "authType";
    private static final String BLINDED_MESSAGE = "blindedMessage";
    private static final String CLIENT_PUBLIC_KEY = "clientPublicKey";
    private static final String C_ID = "clientId";
    private static final String ENVELOPE_AUTH_TAG = "envelopeAuthTag";
    private static final String ENVELOPE_NONCE = "envelopeNonce";
    private static final String EVALUATED_MESSAGE = "evaluatedMessage";
    private static final String FILE_FOLDER = "opauqeresponse";
    private static final int INVALID_TIMESTAMP = 3004608;
    private static final String KEY_ALIAS = "pki_sdk_opauqe_key_alias";
    private static final String MASKED_RESPONSE = "maskedResponse";
    private static final String MASKING_KEY = "maskingKey";
    private static final String MASKING_NONCE = "maskingNonce";
    private static final int NO_DATA = 3004805;
    private static final String PATH_QUERY_RELATED_DATA = "/crypto/keysuit/negotiation/opaque/queryRelatedData";
    private static final String PATH_RECOVER = "/crypto/keysuit/negotiation/opaque/recover";
    private static final String PATH_REGISTER1 = "/crypto/keysuit/negotiation/opaque/registration";
    private static final String PATH_REGISTER2 = "/crypto/keysuit/negotiation/opaque/setCredential";
    private static final String PATH_SET_RELATED_DATA = "/crypto/keysuit/negotiation/opaque/setRelatedData";
    private static final String RELATED_DATA_CIPHER = "relatedDataCipherInfo";
    private static final String SERVER_PUBLIC_KEY = "serverPublicKey";
    private static final String SIGN = "sign";
    private static final String SP_C_PRIVATE_CIPHER = "cPrivCipher";
    private static final String SP_C_PRIVATE_IV = "cPrivIV";
    private static final String SP_C_PUBLIC = "cPub";
    private static final String SP_EXPOER_CIPHER = "expCipher";
    private static final String SP_EXPOER_IV = "expIV";
    private static final String SP_S_PUBILC = "sPub";
    private static final String TAG = "OPAQUESession";
    private static final String TIMESTAMP = "timestamp";
    private static final String USER_RELATED_DATA_CIPHER = "userRelatedDataCipher";
    private final String mClientIdentity;
    private final Context mContext;
    private CustomSimpleAuthCallback mCustomSimpleAuthCallback;
    private String mHostname;

    public static class CredentialResponse {
        private byte[] evaluatedMessage;
        private byte[] maskedResponse;
        private byte[] maskingNonce;
        private String relatedDataCipherInfo;

        private CredentialResponse() {
        }
    }

    public static class RegistrationResponse {
        private byte[] evaluatedMessage;
        private byte[] serverPublicKey;

        private RegistrationResponse() {
        }
    }

    public OPAQUESession(String str, Context context) {
        this.mClientIdentity = str;
        this.mContext = context;
    }

    private void check() {
        if (this.mClientIdentity == null) {
            throw new IllegalArgumentException("Missing required parameter: clientIdentity");
        }
        if (this.mHostname == null) {
            throw new IllegalArgumentException("Missing required parameter: hostname");
        }
    }

    private byte[] dec(String str, SecretKey secretKey) throws JSONException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        CipherContainer cipherContainerUnwrap = CipherUtil.unwrap(str);
        Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
        cipher.init(2, secretKey, new IvParameterSpec(cipherContainerUnwrap.getIv()));
        return cipher.doFinal(cipherContainerUnwrap.getCipher());
    }

    private String enc(byte[] bArr, SecretKey secretKey) throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
        cipher.init(1, secretKey);
        return CipherUtil.wrap(cipher.doFinal(bArr), cipher.getIV());
    }

    private boolean extractResponse(Response response) {
        try {
            SecretKey secretKeyCreateOrGetSecretKey = CryptoKeyStore.createOrGetSecretKey(KEY_ALIAS, new a(this, 1));
            List<String> file = FileUtil.readFile(FileUtil.getFile(FileUtil.concat(FILE_FOLDER, this.mClientIdentity), this.mContext), null);
            if (file != null && file.size() == 1) {
                JSONObject jSONObject = new JSONObject(file.get(0));
                byte[] bArrDecodeFromString = Base64Utils.decodeFromString(jSONObject.getString(SP_EXPOER_CIPHER));
                byte[] bArrDecodeFromString2 = Base64Utils.decodeFromString(jSONObject.getString(SP_EXPOER_IV));
                byte[] bArrDecodeFromString3 = Base64Utils.decodeFromString(jSONObject.getString(SP_C_PRIVATE_CIPHER));
                byte[] bArrDecodeFromString4 = Base64Utils.decodeFromString(jSONObject.getString(SP_C_PRIVATE_IV));
                byte[] bArrDecodeFromString5 = Base64Utils.decodeFromString(jSONObject.getString(SP_C_PUBLIC));
                byte[] bArrDecodeFromString6 = Base64Utils.decodeFromString(jSONObject.getString(SP_S_PUBILC));
                Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
                cipher.init(2, secretKeyCreateOrGetSecretKey, new GCMParameterSpec(128, bArrDecodeFromString2));
                byte[] bArrDoFinal = cipher.doFinal(bArrDecodeFromString);
                cipher.init(2, secretKeyCreateOrGetSecretKey, new GCMParameterSpec(128, bArrDecodeFromString4));
                BigInteger bigInteger = new BigInteger(cipher.doFinal(bArrDecodeFromString3));
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
                algorithmParameters.init(new ECGenParameterSpec("secp256r1"));
                ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
                SecretKey secretKeyBytesToSecretKey = KeyUtil.bytesToSecretKey(bArrDoFinal, KeyUtil.AES);
                ECPublicKey publicKey = EllipticCurvePoint.createFromEncodedPoint(eCParameterSpec, bArrDecodeFromString5).getPublicKey();
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance(KeyUtil.EC).generatePrivate(new ECPrivateKeySpec(bigInteger, eCParameterSpec));
                ECPublicKey publicKey2 = EllipticCurvePoint.createFromEncodedPoint(eCParameterSpec, bArrDecodeFromString6).getPublicKey();
                response.setExportKey(bArrDoFinal);
                response.setCPrivKey(bigInteger);
                response.setCPubKey(bArrDecodeFromString5);
                response.setSPubKey(bArrDecodeFromString6);
                response.setExportSecretKey(secretKeyBytesToSecretKey);
                response.setClientPrivateKey(privateKeyGeneratePrivate);
                response.setClientPublicKey(publicKey);
                response.setServerPublicKey(publicKey2);
                return true;
            }
            return false;
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | InvalidKeySpecException | InvalidParameterSpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "extractResponse error. " + e3);
            return false;
        }
    }

    private long getTimestamp() {
        long serviceTime = DateUtil.getServiceTime(this.mHostname);
        if (serviceTime == -1 && DateUtil.updateOpenServiceTime(this.mHostname)) {
            serviceTime = DateUtil.getServiceTime(this.mHostname);
        }
        return serviceTime == -1 ? DateUtil.now() : serviceTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extractResponse$1() {
        FileUtil.delFileOrDir(FileUtil.getFile(FILE_FOLDER, this.mContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveResponse$0() {
        FileUtil.delFileOrDir(FileUtil.getFile(FILE_FOLDER, this.mContext));
    }

    private CredentialResponse recoverPost(byte[] bArr) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(C_ID, this.mClientIdentity);
        jSONObject.put(BLINDED_MESSAGE, Base64Utils.encodeToString(bArr));
        HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), HttpUtil.organizeURL(this.mHostname, PATH_RECOVER));
        if (!httpResponsePost.isSuccess()) {
            throw new IOException("OPAQUE recover post error: " + httpResponsePost.getBody());
        }
        JSONObject jSONObject2 = new JSONObject(httpResponsePost.getData());
        String string = jSONObject2.getString(EVALUATED_MESSAGE);
        String string2 = jSONObject2.getString(MASKED_RESPONSE);
        String string3 = jSONObject2.getString(MASKING_NONCE);
        Object objOpt = jSONObject2.opt(USER_RELATED_DATA_CIPHER);
        CredentialResponse credentialResponse = new CredentialResponse();
        credentialResponse.evaluatedMessage = Base64Utils.decodeFromString(string);
        credentialResponse.maskedResponse = Base64Utils.decodeFromString(string2);
        credentialResponse.maskingNonce = Base64Utils.decodeFromString(string3);
        if (objOpt instanceof String) {
            credentialResponse.relatedDataCipherInfo = (String) objOpt;
        }
        return credentialResponse;
    }

    private RegistrationResponse registerPost(byte[] bArr) throws EncryptException, JSONException, SignatureException, IOException {
        String strEncodeToString = Base64Utils.encodeToString(bArr);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(C_ID, this.mClientIdentity);
        jSONObject.put(BLINDED_MESSAGE, strEncodeToString);
        int iSign = sign(jSONObject, PackUtil.concatWithoutSeparator(this.mClientIdentity, strEncodeToString));
        String strOrganizeURL = HttpUtil.organizeURL(this.mHostname, PATH_REGISTER1);
        LogUtil.d(TAG, "registerPost start to register online, auth type is " + iSign);
        HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), strOrganizeURL);
        if (!httpResponsePost.isSuccess()) {
            throw new IOException("OPAQUE register post error: " + httpResponsePost.getBody());
        }
        JSONObject jSONObject2 = new JSONObject(httpResponsePost.getData());
        String string = jSONObject2.getString(EVALUATED_MESSAGE);
        String string2 = jSONObject2.getString(SERVER_PUBLIC_KEY);
        RegistrationResponse registrationResponse = new RegistrationResponse();
        registrationResponse.evaluatedMessage = Base64Utils.decodeFromString(string);
        registrationResponse.serverPublicKey = Base64Utils.decodeFromString(string2);
        return registrationResponse;
    }

    private long retrieveTimestamp() {
        long serviceTime = DateUtil.updateOpenServiceTime(this.mHostname) ? DateUtil.getServiceTime(this.mHostname) : -1L;
        return serviceTime == -1 ? DateUtil.now() : serviceTime;
    }

    private void saveResponse(Response response) {
        try {
            SecretKey secretKeyCreateOrGetSecretKey = CryptoKeyStore.createOrGetSecretKey(KEY_ALIAS, new a(this, 0));
            Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
            cipher.init(1, secretKeyCreateOrGetSecretKey);
            byte[] bArrDoFinal = cipher.doFinal(response.getExportKey());
            byte[] iv = cipher.getIV();
            cipher.init(1, secretKeyCreateOrGetSecretKey);
            byte[] bArrDoFinal2 = cipher.doFinal(response.getCPrivKey().toByteArray());
            byte[] iv2 = cipher.getIV();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SP_EXPOER_CIPHER, Base64Utils.encodeToString(bArrDoFinal));
            jSONObject.put(SP_EXPOER_IV, Base64Utils.encodeToString(iv));
            jSONObject.put(SP_C_PRIVATE_CIPHER, Base64Utils.encodeToString(bArrDoFinal2));
            jSONObject.put(SP_C_PRIVATE_IV, Base64Utils.encodeToString(iv2));
            jSONObject.put(SP_C_PUBLIC, Base64Utils.encodeToString(response.getCPubKey()));
            jSONObject.put(SP_S_PUBILC, Base64Utils.encodeToString(response.getSPubKey()));
            FileUtil.writeFile(jSONObject.toString(), FileUtil.concat(FILE_FOLDER, this.mClientIdentity), false, this.mContext, (ReadWriteLock) null);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "saveResponse error. " + e3);
        }
    }

    private void setCredentialPost(FinalizeRegistrationRequestRecord finalizeRegistrationRequestRecord, String str) throws EncryptException, JSONException, SignatureException, IOException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(C_ID, this.mClientIdentity);
        if (str != null) {
            jSONObject.put(RELATED_DATA_CIPHER, str);
        }
        String strEncodeToString = Base64Utils.encodeToString(finalizeRegistrationRequestRecord.getCPubCompress());
        String strEncodeToString2 = Base64Utils.encodeToString(finalizeRegistrationRequestRecord.getMaskingKey());
        String strEncodeToString3 = Base64Utils.encodeToString(finalizeRegistrationRequestRecord.getEnvelopeAuthTag());
        String strEncodeToString4 = Base64Utils.encodeToString(finalizeRegistrationRequestRecord.getEnvelopeNonce());
        jSONObject.put(CLIENT_PUBLIC_KEY, strEncodeToString);
        jSONObject.put(MASKING_KEY, strEncodeToString2);
        jSONObject.put(ENVELOPE_AUTH_TAG, strEncodeToString3);
        jSONObject.put(ENVELOPE_NONCE, strEncodeToString4);
        LogUtil.d(TAG, "setCredentialPost start to set credential online, auth type is " + sign(jSONObject, PackUtil.concatWithoutSeparator(this.mClientIdentity, str, strEncodeToString, strEncodeToString2, strEncodeToString3, strEncodeToString4)));
        HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), HttpUtil.organizeURL(this.mHostname, PATH_REGISTER2));
        if (httpResponsePost.isSuccess()) {
            return;
        }
        throw new IOException("OPAQUE set credential post error: " + httpResponsePost.getBody());
    }

    private int sign(JSONObject jSONObject, String str) throws EncryptException, JSONException, SignatureException {
        String strSimpleSign;
        int authType;
        try {
            byte[] bArr = new byte[32];
            new SecureRandom().nextBytes(bArr);
            GukConfig gukConfig = new GukConfig();
            gukConfig.setInfo(this.mClientIdentity.getBytes(StandardCharsets.UTF_8));
            gukConfig.setSalt(bArr);
            strSimpleSign = AuthenticationSignatureMethod.pskSign(str, gukConfig);
            authType = 2;
        } catch (InterruptedException | ExecutionException | TimeoutException e3) {
            LogUtil.d(TAG, "sign attempt to sign with the group key, but failed. " + e3);
            strSimpleSign = null;
            authType = 0;
        }
        if (strSimpleSign == null) {
            try {
                CustomSimpleAuthCallback customSimpleAuthCallback = this.mCustomSimpleAuthCallback;
                if (customSimpleAuthCallback != null) {
                    strSimpleSign = customSimpleAuthCallback.sign(str);
                    authType = this.mCustomSimpleAuthCallback.getAuthType();
                } else {
                    strSimpleSign = AuthenticationSignatureMethod.simpleSign(str, this.mClientIdentity);
                    authType = 3;
                }
            } catch (EncryptException e10) {
                LogUtil.e(TAG, "sign sign error using simple scheme. " + e10);
            }
        }
        if (strSimpleSign == null) {
            throw new SignatureException("Sign error, local key info sign failed");
        }
        jSONObject.put(AUTH_TYPE, authType);
        jSONObject.put(AUTH_MESSAGE, strSimpleSign);
        return authType;
    }

    public void deleteResponse() {
        FileUtil.getFile(FileUtil.concat(FILE_FOLDER, this.mClientIdentity), this.mContext).delete();
    }

    public Response getResponse() {
        Response response = new Response();
        if (extractResponse(response)) {
            return response;
        }
        return null;
    }

    public byte[] queryRelatedData(PrivateKey privateKey, SecretKey secretKey) throws EncryptException {
        check();
        if (privateKey == null) {
            throw new IllegalArgumentException("the privateKey parameter must be non-null");
        }
        if (secretKey == null) {
            throw new IllegalArgumentException("the exportKey parameter must be non-null");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C_ID, this.mClientIdentity);
            jSONObject.put(SIGN, Base64Utils.encodeToString(EccUtil.ecdsaSignWithSha256(this.mClientIdentity.getBytes(StandardCharsets.UTF_8), privateKey)));
            HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), HttpUtil.organizeURL(this.mHostname, PATH_QUERY_RELATED_DATA));
            if (httpResponsePost.isSuccess()) {
                return dec(httpResponsePost.getData(), secretKey);
            }
            if (httpResponsePost.getCode() == NO_DATA) {
                return null;
            }
            throw new IOException("OPAQUE query related data post error: " + httpResponsePost.getBody());
        } catch (EncryptException | IOException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "queryRelatedData error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public Response recoveryCredentials(byte[] bArr) throws EncryptException {
        check();
        if (bArr == null) {
            throw new IllegalArgumentException("the pwd parameter must be non-null");
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("the pwd parameter must not be empty");
        }
        OPAQUE opaque = new OPAQUE();
        try {
            try {
                FirstRequestRecord firstRequestRecordCreateCredentialRequest = opaque.createCredentialRequest(bArr);
                CredentialResponse credentialResponseRecoverPost = recoverPost(firstRequestRecordCreateCredentialRequest.getBlindedMessage());
                opaque.recoverCredentials(bArr, firstRequestRecordCreateCredentialRequest.getBlind(), credentialResponseRecoverPost.evaluatedMessage, credentialResponseRecoverPost.maskedResponse, credentialResponseRecoverPost.maskingNonce, null, this.mClientIdentity.getBytes(StandardCharsets.UTF_8));
                Response response = new Response();
                response.setExportKey(opaque.getExportKey());
                response.setCPubKey(opaque.getCPubKey());
                response.setCPrivKey(opaque.getCPrivKey());
                response.setSPubKey(opaque.getSPubKey());
                response.setExportSecretKey(opaque.getExportSecretKey());
                response.setClientPublicKey(opaque.getClientPublicKey());
                response.setClientPrivateKey(opaque.getClientPrivateKey());
                response.setServerPublicKey(opaque.getServerPublicKey());
                if (credentialResponseRecoverPost.relatedDataCipherInfo != null) {
                    response.setRelatedData(dec(credentialResponseRecoverPost.relatedDataCipherInfo, opaque.getExportSecretKey()));
                }
                saveResponse(response);
                opaque.clear();
                return response;
            } catch (EncryptException | IOException | DigestException | InvalidAlgorithmParameterException | KeyException | NoSuchAlgorithmException | InvalidKeySpecException | InvalidParameterSpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
                LogUtil.e(TAG, "recoveryCredentials error. " + e3);
                throw new EncryptException(e3);
            }
        } catch (Throwable th) {
            opaque.clear();
            throw th;
        }
    }

    public Response registerRecord(byte[] bArr) throws EncryptException {
        return registerRecord(bArr, null);
    }

    public void setCustomSimpleAuthCallback(CustomSimpleAuthCallback customSimpleAuthCallback) {
        this.mCustomSimpleAuthCallback = customSimpleAuthCallback;
    }

    public void setHostname(String str) {
        this.mHostname = str;
    }

    public void uploadRelatedData(byte[] bArr, PrivateKey privateKey, SecretKey secretKey) throws EncryptException {
        check();
        if (bArr == null) {
            throw new IllegalArgumentException("the relatedData parameter must be non-null");
        }
        if (privateKey == null) {
            throw new IllegalArgumentException("the privateKey parameter must be non-null");
        }
        if (secretKey == null) {
            throw new IllegalArgumentException("the exportKey parameter must be non-null");
        }
        try {
            long timestamp = getTimestamp();
            String strEnc = enc((byte[]) bArr.clone(), secretKey);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C_ID, this.mClientIdentity);
            jSONObject.put(RELATED_DATA_CIPHER, strEnc);
            jSONObject.put(TIMESTAMP, timestamp);
            byte[] bytes = (this.mClientIdentity + strEnc).getBytes(StandardCharsets.UTF_8);
            byte[] bArr2 = new byte[bytes.length + 8];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            ByteBuffer.wrap(bArr2, bytes.length, 8).putLong(timestamp).array();
            jSONObject.put(SIGN, Base64Utils.encodeToString(EccUtil.ecdsaSignWithSha256(bArr2, privateKey)));
            String strOrganizeURL = HttpUtil.organizeURL(this.mHostname, PATH_SET_RELATED_DATA);
            HttpUtil.HttpResponse httpResponsePost = HttpUtil.post(jSONObject.toString(), strOrganizeURL);
            if (!httpResponsePost.isSuccess() && httpResponsePost.getCode() == INVALID_TIMESTAMP) {
                long jRetrieveTimestamp = retrieveTimestamp();
                jSONObject.put(TIMESTAMP, jRetrieveTimestamp);
                ByteBuffer.wrap(bArr2, bytes.length, 8).putLong(jRetrieveTimestamp).array();
                jSONObject.put(SIGN, Base64Utils.encodeToString(EccUtil.ecdsaSignWithSha256(bArr2, privateKey)));
                httpResponsePost = HttpUtil.post(jSONObject.toString(), strOrganizeURL);
            }
            if (httpResponsePost.isSuccess()) {
                return;
            }
            throw new IOException("OPAQUE set related data post error: " + httpResponsePost.getBody());
        } catch (EncryptException | IOException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            LogUtil.e(TAG, "uploadRelatedData error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public Response registerRecord(byte[] bArr, byte[] bArr2) throws EncryptException {
        check();
        if (bArr == null) {
            throw new IllegalArgumentException("the pwd parameter must be non-null");
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("the pwd parameter must not be empty");
        }
        OPAQUE opaque = new OPAQUE();
        try {
            try {
                FirstRequestRecord firstRequestRecordCreateRegistrationRequest = opaque.createRegistrationRequest(bArr);
                RegistrationResponse registrationResponseRegisterPost = registerPost(firstRequestRecordCreateRegistrationRequest.getBlindedMessage());
                FinalizeRegistrationRequestRecord finalizeRegistrationRequestRecordFinalizeRegistrationRequest = opaque.finalizeRegistrationRequest(bArr, firstRequestRecordCreateRegistrationRequest.getBlind(), registrationResponseRegisterPost.evaluatedMessage, registrationResponseRegisterPost.serverPublicKey, null, this.mClientIdentity.getBytes(StandardCharsets.UTF_8));
                Response response = new Response();
                response.setExportKey(opaque.getExportKey());
                response.setCPubKey(opaque.getCPubKey());
                response.setCPrivKey(opaque.getCPrivKey());
                response.setSPubKey(opaque.getSPubKey());
                response.setExportSecretKey(opaque.getExportSecretKey());
                response.setClientPublicKey(opaque.getClientPublicKey());
                response.setClientPrivateKey(opaque.getClientPrivateKey());
                response.setServerPublicKey(opaque.getServerPublicKey());
                setCredentialPost(finalizeRegistrationRequestRecordFinalizeRegistrationRequest, bArr2 != null ? enc(bArr2, opaque.getExportSecretKey()) : null);
                saveResponse(response);
                opaque.clear();
                return response;
            } catch (EncryptException | IOException | DigestException | KeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException | InvalidParameterSpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
                LogUtil.e(TAG, "registerRecord error. " + e3);
                throw new EncryptException(e3);
            }
        } catch (Throwable th) {
            opaque.clear();
            throw th;
        }
    }
}
