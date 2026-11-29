package com.allawn.cryptography.authentication;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.algorithm.MACUtil;
import com.allawn.cryptography.algorithm.RsaUtil;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.groupkey.GukManager;
import com.allawn.cryptography.groupkey.entity.GukConfig;
import com.allawn.cryptography.groupkey.entity.GukSignatureData;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.ThreadUtil;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AuthenticationSignatureMethod {
    private static final String DATA_DIGEST_TAG = "dataDgst";
    private static final String HASH_TAG = "hash";
    private static final String INFO_TAG = "info";
    private static final String KEY_LEN_TAG = "l";
    private static final String LABEL_TAG = "label";
    private static final String MAC = "mac";
    private static final String PSK_PARAMS = "authPskParams";
    private static final String RANDOM_TAG = "random";
    private static final String SALT_TAG = "salt";
    private static final String SIGN_TAG = "sign";
    private static final String TAG = "AuthenticationSignatureMethod";
    public static final int TYPE_DEVICE = 1;
    public static final int TYPE_GROUP_DEVICE = 5;
    public static final int TYPE_NULL = 0;
    public static final int TYPE_PSK = 2;
    public static final int TYPE_REGISTER_PUB = 4;
    public static final int TYPE_SIMPLE = 3;
    private static final String VERSION_TAG = "version";

    public static boolean defaultVerify(String str, String str2, PublicKey publicKey) throws EncryptException {
        try {
            if (publicKey == null) {
                throw new InvalidArgumentException("The public key used for verification is null");
            }
            String algorithm = publicKey.getAlgorithm();
            if (algorithm.equals(KeyUtil.RSA)) {
                return RsaUtil.rsaPssVerifyWithSha256(str.getBytes(StandardCharsets.UTF_8), Base64Utils.decodeFromString(str2), publicKey);
            }
            if (algorithm.equals(KeyUtil.EC)) {
                return EccUtil.ecdsaVerifyWithSha256(str.getBytes(StandardCharsets.UTF_8), Base64Utils.decodeFromString(str2), publicKey);
            }
            throw new InvalidKeyException("Current function only supports rsa/ec key, not ".concat(algorithm));
        } catch (InvalidArgumentException | InvalidKeyException e3) {
            throw new EncryptException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String gukSignatureDataToJsonString(GukSignatureData gukSignatureData) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(LABEL_TAG, gukSignatureData.getKeyLabel());
        jSONObject.put("version", gukSignatureData.getKeyVersion());
        GukConfig gukConfig = new GukConfig();
        if (!Arrays.equals(gukSignatureData.getInfo(), gukConfig.getInfo())) {
            jSONObject.put("info", Base64Utils.encodeToString(gukSignatureData.getInfo()));
        }
        if (!Arrays.equals(gukSignatureData.getSalt(), gukConfig.getSalt())) {
            jSONObject.put("salt", Base64Utils.encodeToString(gukSignatureData.getSalt()));
        }
        if (gukSignatureData.getKeyLen() != gukConfig.getKeyLen()) {
            jSONObject.put(KEY_LEN_TAG, gukSignatureData.getKeyLen());
        }
        if (!gukSignatureData.getHash().equals(gukConfig.getHash())) {
            jSONObject.put(HASH_TAG, gukSignatureData.getHash());
        }
        jSONObject.put(DATA_DIGEST_TAG, Base64Utils.encodeToString(gukSignatureData.getDigest()));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(PSK_PARAMS, jSONObject);
        jSONObject2.put(MAC, Base64Utils.encodeToString(gukSignatureData.getSignature()));
        return jSONObject2.toString();
    }

    public static String pskSign(final String str, final GukConfig gukConfig) throws ExecutionException, InterruptedException, TimeoutException {
        return (String) ThreadUtil.postOnBackgroundThread(new Callable<String>() { // from class: com.allawn.cryptography.authentication.AuthenticationSignatureMethod.1
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                GukManager gukManager = new GukManager();
                gukManager.setConfig(gukConfig);
                return AuthenticationSignatureMethod.gukSignatureDataToJsonString(gukManager.sign(str.getBytes(StandardCharsets.UTF_8)));
            }
        }).get(1L, TimeUnit.SECONDS);
    }

    public static String simpleSign(String str, String str2) throws EncryptException {
        try {
            if (str2 == null) {
                throw new InvalidArgumentException("secret is null");
            }
            int iNextInt = new SecureRandom().nextInt(CborTagType.MAX_VALUE);
            Charset charset = StandardCharsets.UTF_8;
            String strEncodeToString = Base64Utils.encodeToString(MACUtil.hmacSha256(str.getBytes(charset), HashUtil.sha256((str2 + iNextInt).getBytes(charset))));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(RANDOM_TAG, iNextInt);
            jSONObject.put(SIGN_TAG, strEncodeToString);
            return jSONObject.toString();
        } catch (InvalidArgumentException | NoSuchAlgorithmException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
