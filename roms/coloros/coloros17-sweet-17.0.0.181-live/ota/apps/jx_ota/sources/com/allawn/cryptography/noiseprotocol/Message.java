package com.allawn.cryptography.noiseprotocol;

import com.allawn.cryptography.noiseprotocol.entity.NoiseMessage;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.cbor.CborByteString;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborHelper;
import com.allawn.cryptography.util.cbor.CborMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Message implements NoiseMessage {
    private static final String CERT_FLAG = "_cert";
    private static final String CERT_SN_FLAG = "_sn";
    private static final String COMPRESSED_POINT_FLAG = "_comp";
    private static final String E = "e";
    private static final String PAYLOAD = "payload";
    private static final String PUB_ID_FLAG = "_id";
    private static final String S = "s";
    private static final String UNCOMPRESSED_POINT_FLAG = "_uncomp";
    private byte[] ePub;
    private byte[] payloadCipher;
    private byte[] sPub;
    private int eFormat = 1;
    private int sFormat = 1;

    public static Message createFromCborByteArray(byte[] bArr) throws CborException {
        Message message = new Message();
        CborMap cborMapCreateCborMapFromCborByteArray = CborHelper.createCborMapFromCborByteArray(bArr);
        parseE(message, cborMapCreateCborMapFromCborByteArray);
        parseS(message, cborMapCreateCborMapFromCborByteArray);
        if (cborMapCreateCborMapFromCborByteArray.containsKey(PAYLOAD)) {
            message.setPayloadCipher(((CborByteString) cborMapCreateCborMapFromCborByteArray.get(PAYLOAD)).toJavaObject());
        }
        return message;
    }

    public static Message createFromJsonString(String str) throws JSONException {
        Message message = new Message();
        JSONObject jSONObject = new JSONObject(str);
        try {
            parseE(message, jSONObject);
        } catch (CborException e3) {
            e3.printStackTrace();
        }
        try {
            parseS(message, jSONObject);
        } catch (CborException e10) {
            e10.printStackTrace();
        }
        String strOptString = jSONObject.optString(PAYLOAD);
        if (!strOptString.isEmpty()) {
            message.setPayloadCipher(Base64Utils.decodeFromString(strOptString));
        }
        return message;
    }

    private String getETag() {
        int i9 = this.eFormat;
        if (i9 == 5) {
            return "e_comp";
        }
        return i9 == 6 ? "e_uncomp" : E;
    }

    private String getSTag() {
        int i9 = this.sFormat;
        if (i9 == 3) {
            return "s_cert";
        }
        if (i9 == 4) {
            return "s_sn";
        }
        if (i9 == 2) {
            return "s_id";
        }
        if (i9 == 5) {
            return "s_comp";
        }
        return i9 == 6 ? "s_uncomp" : S;
    }

    private static void parseE(Message message, Object obj) throws CborException {
        if (obj instanceof CborMap) {
            CborMap cborMap = (CborMap) obj;
            if (cborMap.containsKey(E)) {
                message.setEPub(((CborByteString) cborMap.get(E)).toJavaObject(), 1);
                return;
            } else if (cborMap.containsKey("e_comp")) {
                message.setEPub(((CborByteString) cborMap.get("e_comp")).toJavaObject(), 5);
                return;
            } else if (cborMap.containsKey("e_uncomp")) {
                message.setEPub(((CborByteString) cborMap.get("e_uncomp")).toJavaObject(), 6);
                return;
            }
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString = jSONObject.optString(E);
            if (!strOptString.isEmpty()) {
                message.setEPub(Base64Utils.decodeFromString(strOptString), 1);
                return;
            }
            String strOptString2 = jSONObject.optString("e_comp");
            if (!strOptString2.isEmpty()) {
                message.setEPub(Base64Utils.decodeFromString(strOptString2), 5);
                return;
            }
            String strOptString3 = jSONObject.optString("e_uncomp");
            if (strOptString3.isEmpty()) {
                return;
            }
            message.setEPub(Base64Utils.decodeFromString(strOptString3), 6);
        }
    }

    private static void parseS(Message message, Object obj) throws CborException {
        if (obj instanceof CborMap) {
            CborMap cborMap = (CborMap) obj;
            if (cborMap.containsKey(S)) {
                message.setSPub(((CborByteString) cborMap.get(S)).toJavaObject(), 1);
                return;
            }
            if (cborMap.containsKey("s_cert")) {
                message.setSPub(((CborByteString) cborMap.get("s_cert")).toJavaObject(), 3);
                return;
            }
            if (cborMap.containsKey("s_comp")) {
                message.setSPub(((CborByteString) cborMap.get("s_comp")).toJavaObject(), 5);
                return;
            }
            if (cborMap.containsKey("s_uncomp")) {
                message.setSPub(((CborByteString) cborMap.get("s_uncomp")).toJavaObject(), 6);
                return;
            } else if (cborMap.containsKey("s_sn")) {
                message.setSPub(((CborByteString) cborMap.get("s_sn")).toJavaObject(), 4);
                return;
            } else if (cborMap.containsKey("s_id")) {
                message.setSPub(((CborByteString) cborMap.get("s_id")).toJavaObject(), 2);
                return;
            }
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString = jSONObject.optString(S);
            if (!strOptString.isEmpty()) {
                message.setSPub(Base64Utils.decodeFromString(strOptString), 1);
                return;
            }
            String strOptString2 = jSONObject.optString("s_cert");
            if (!strOptString2.isEmpty()) {
                message.setSPub(Base64Utils.decodeFromString(strOptString2), 3);
                return;
            }
            String strOptString3 = jSONObject.optString("s_comp");
            if (!strOptString3.isEmpty()) {
                message.setSPub(Base64Utils.decodeFromString(strOptString3), 5);
                return;
            }
            String strOptString4 = jSONObject.optString("s_uncomp");
            if (!strOptString4.isEmpty()) {
                message.setSPub(Base64Utils.decodeFromString(strOptString4), 6);
                return;
            }
            String strOptString5 = jSONObject.optString("s_sn");
            if (!strOptString5.isEmpty()) {
                message.setSPub(Base64Utils.decodeFromString(strOptString5), 4);
                return;
            }
            String strOptString6 = jSONObject.optString("s_id");
            if (strOptString6.isEmpty()) {
                return;
            }
            message.setSPub(Base64Utils.decodeFromString(strOptString6), 2);
        }
    }

    public int getEFormat() {
        return this.eFormat;
    }

    public byte[] getEPub() {
        return this.ePub;
    }

    public byte[] getPayloadCipher() {
        return this.payloadCipher;
    }

    public int getSFormat() {
        return this.sFormat;
    }

    public byte[] getSPub() {
        return this.sPub;
    }

    public void setEPub(byte[] bArr) {
        setEPub(bArr, 1);
    }

    public void setPayloadCipher(byte[] bArr) {
        this.payloadCipher = bArr;
    }

    public void setSPub(byte[] bArr) {
        setSPub(bArr, 1);
    }

    @Override // com.allawn.cryptography.noiseprotocol.entity.NoiseMessage
    public byte[] toCborByteArray() throws CborException {
        CborMap cborMap = new CborMap();
        if (this.ePub != null) {
            cborMap.put(getETag(), new CborByteString(this.ePub));
        }
        if (this.sPub != null) {
            cborMap.put(getSTag(), new CborByteString(this.sPub));
        }
        byte[] bArr = this.payloadCipher;
        if (bArr != null) {
            cborMap.put(PAYLOAD, new CborByteString(bArr));
        }
        return cborMap.toCborByteArray();
    }

    @Override // com.allawn.cryptography.noiseprotocol.entity.NoiseMessage
    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.ePub != null) {
            jSONObject.put(getETag(), Base64Utils.encodeToString(this.ePub));
        }
        if (this.sPub != null) {
            jSONObject.put(getSTag(), Base64Utils.encodeToString(this.sPub));
        }
        byte[] bArr = this.payloadCipher;
        if (bArr != null) {
            jSONObject.put(PAYLOAD, Base64Utils.encodeToString(bArr));
        }
        return jSONObject.toString();
    }

    public void setEPub(byte[] bArr, int i9) {
        this.ePub = bArr;
        this.eFormat = i9;
    }

    public void setSPub(byte[] bArr, int i9) {
        this.sPub = bArr;
        this.sFormat = i9;
    }
}
