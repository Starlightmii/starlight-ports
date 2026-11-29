package com.allawn.cryptography.security.keystore;

import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.security.keystore.entity.KeyPairContainer;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Util {
    private static final String ALG_TAG = "alg";
    private static final String ALIAS_TAG = "alias";
    private static final String CIPHER_TAG = "cipher";
    private static final String EXPIRE_DATE = "expire_date";
    private static final String IV_TAG = "iv";
    private static final String PRIV_KEY_TAG = "priv_key";
    private static final String PUB_KEY_TAG = "pub_key";
    private static final String TAG = "Util";

    public static String cipherToJsonString(byte[] bArr, byte[] bArr2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", Base64Utils.encodeToString(bArr));
        jSONObject.put("iv", Base64Utils.encodeToString(bArr2));
        return jSONObject.toString();
    }

    public static CipherContainer jsonToCipherContainer(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("cipher");
        String strOptString2 = jSONObject.optString("iv");
        if (strOptString.isEmpty() || strOptString2.isEmpty()) {
            return null;
        }
        return new CipherContainer(Base64Utils.decodeFromString(strOptString), Base64Utils.decodeFromString(strOptString2));
    }

    public static KeyPairContainer jsonToKeyPair(String str) throws JSONException, InvalidKeySpecException, NoSuchAlgorithmException {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("alias");
        String strOptString2 = jSONObject.optString(ALG_TAG);
        String strOptString3 = jSONObject.optString(PUB_KEY_TAG);
        String strOptString4 = jSONObject.optString(PRIV_KEY_TAG);
        if (strOptString.isEmpty() || strOptString2.isEmpty() || strOptString3.isEmpty() || strOptString4.isEmpty()) {
            LogUtil.w(TAG, "jsonToKeyPair the key pair content is corrupted.");
            return null;
        }
        KeyPair keyPair = new KeyPair(KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(strOptString3), strOptString2), KeyUtil.bytesToPrivateKey(Base64Utils.decodeFromString(strOptString4), strOptString2));
        String strOptString5 = jSONObject.optString(EXPIRE_DATE);
        return new KeyPairContainer(strOptString, keyPair, !strOptString5.isEmpty() ? Long.parseLong(strOptString5) : -1L);
    }

    public static String keyPairToJson(String str, KeyPair keyPair, long j2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alias", str);
        jSONObject.put(PUB_KEY_TAG, Base64Utils.encodeToString(keyPair.getPublic().getEncoded()));
        jSONObject.put(PRIV_KEY_TAG, Base64Utils.encodeToString(keyPair.getPrivate().getEncoded()));
        jSONObject.put(ALG_TAG, keyPair.getPublic().getAlgorithm());
        if (j2 != -1) {
            jSONObject.put(EXPIRE_DATE, String.valueOf(j2));
        }
        return jSONObject.toString();
    }
}
