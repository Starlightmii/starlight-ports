package com.allawn.cryptography.security.attestation;

import com.allawn.cryptography.security.cert.ParseX509Certificate;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborHelper;
import com.allawn.cryptography.util.cbor.CborMap;
import com.allawn.cryptography.util.cbor.CborTextString;
import com.allawn.cryptography.util.cbor.CborUnsignedInteger;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ParsedAttestationRecord {
    private static final String BASIC = "basicAttestation";
    private static final String EXTENSION_OID = "1.3.6.1.4.1.11129.2.1.25";
    private static final String ID = "idAttestation";
    private static final String TAG = "ParsedAttestationRecord";
    private String applicationCustomizeDataDgst;
    private String applicationId;
    private String applicationKeyAlgorithm;
    private String applicationKeyAlias;
    private String applicationKeySecurityLevel;
    private String applicationPublicKey;
    private String attestationIdBrand;
    private String attestationIdDevice;
    private String attestationIdImei;
    private String attestationIdManufacturer;
    private String attestationIdModel;
    private String attestationIdProduct;
    private String attestationIdSerial;
    private String deviceId;
    private String nonce;
    private long notAfter;
    private long notBefore;
    private String osPatchLevel;
    private String osVersion;
    private String rotateDeviceId;
    private String signingKeyAlias;
    private String signingKeySecurityLevel;
    private long timestamp;
    private String vendorPatchLevel;
    private int expireDays = -1;
    private int rootState = -1;
    private int oemLockState = -1;
    private int deviceSecurityLevel = -1;

    public ParsedAttestationRecord(X509Certificate x509Certificate) {
        this.notBefore = x509Certificate.getNotBefore().getTime();
        this.notAfter = x509Certificate.getNotAfter().getTime();
        parseSubject(x509Certificate);
        this.applicationPublicKey = Base64Utils.encodeToString(x509Certificate.getPublicKey().getEncoded());
        parseExtension(x509Certificate);
    }

    private static byte[] getExtensionValueFromAsn1(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            LogUtil.d(TAG, "getExtensionValueFromAsn1 identifier octets missing");
            return null;
        }
        byte b4 = bArr[0];
        if (b4 != 4) {
            LogUtil.d(TAG, "getExtensionValueFromAsn1 identifier type error: " + ((int) b4));
            return null;
        }
        int i9 = 2;
        if (length < 2) {
            LogUtil.d(TAG, "getExtensionValueFromAsn1 length octets missing");
            return null;
        }
        int i10 = bArr[1];
        int i11 = i10 & 127;
        if (((i10 & 128) >> 7) == 1) {
            if (i11 < 1 || i11 > 3) {
                LogUtil.d(TAG, "getExtensionValueFromAsn1 length error: " + i11);
                return null;
            }
            int i12 = i11 + 2;
            if (length < i12) {
                LogUtil.d(TAG, "getExtensionValueFromAsn1 length octets missing");
                return null;
            }
            int i13 = i11 - 1;
            i11 = 0;
            while (i9 < i12) {
                int unsignedInt = Byte.toUnsignedInt(bArr[i9]) + i11;
                i9++;
                i11 = unsignedInt << (i13 * 8);
                i13--;
            }
            i9 = i12;
        }
        if (length < i9 + i11) {
            LogUtil.d(TAG, "getExtensionValueFromAsn1 contents octets missing");
            return null;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i9, bArr2, 0, i11);
        return bArr2;
    }

    private void parseBasicAttestation(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("timestamp");
        if (!strOptString.isEmpty()) {
            try {
                long j2 = Long.parseLong(strOptString);
                this.timestamp = j2;
                this.notBefore = j2;
            } catch (NumberFormatException e3) {
                LogUtil.w(TAG, "parseBasicAttestation timestamp conversion failed: " + e3);
            }
        }
        String strOptString2 = jSONObject.optString("nonce");
        if (!strOptString2.isEmpty()) {
            this.nonce = strOptString2;
        }
        String strOptString3 = jSONObject.optString("appDeviceId");
        if (!strOptString3.isEmpty()) {
            this.deviceId = strOptString3;
        }
        String strOptString4 = jSONObject.optString("appRotateDeviceId");
        if (!strOptString4.isEmpty()) {
            this.rotateDeviceId = strOptString4;
        }
        String strOptString5 = jSONObject.optString("signingKeySecurityLevel");
        if (!strOptString5.isEmpty()) {
            this.signingKeySecurityLevel = strOptString5;
        }
        String strOptString6 = jSONObject.optString("signingKeyAlias");
        if (!strOptString6.isEmpty()) {
            this.signingKeyAlias = strOptString6;
        }
        String strOptString7 = jSONObject.optString("applicationId");
        if (!strOptString7.isEmpty()) {
            this.applicationId = strOptString7;
        }
        String strOptString8 = jSONObject.optString("attestationIdManufacturer");
        if (!strOptString8.isEmpty()) {
            this.attestationIdManufacturer = strOptString8;
        }
        String strOptString9 = jSONObject.optString("attestationIdModel");
        if (!strOptString9.isEmpty()) {
            this.attestationIdModel = strOptString9;
        }
        String strOptString10 = jSONObject.optString("osPatchLevel");
        if (!strOptString10.isEmpty()) {
            this.osPatchLevel = strOptString10;
        }
        this.rootState = jSONObject.optInt("isRoot", -1);
        this.oemLockState = jSONObject.optInt("isOemLock", -1);
        int iOptInt = jSONObject.optInt("expireDays", -1);
        this.expireDays = iOptInt;
        if (iOptInt != -1) {
            this.notAfter = TimeUnit.DAYS.toMillis(iOptInt) + this.notBefore;
        }
        String strOptString11 = jSONObject.optString("applicationKeyAlias");
        if (!strOptString11.isEmpty()) {
            this.applicationKeyAlias = strOptString11;
        }
        String strOptString12 = jSONObject.optString("applicationKeyAlgorithm");
        if (!strOptString12.isEmpty()) {
            this.applicationKeyAlgorithm = strOptString12;
        }
        String strOptString13 = jSONObject.optString("applicationPublicKey");
        if (!strOptString13.isEmpty()) {
            this.applicationPublicKey = KeyUtil.pemToPublicKey(strOptString13);
        }
        String strOptString14 = jSONObject.optString("applicationKeySecurityLevel");
        if (!strOptString14.isEmpty()) {
            this.applicationKeySecurityLevel = strOptString14;
        }
        String strOptString15 = jSONObject.optString("applicationCustomizeDataDgst");
        if (!strOptString15.isEmpty()) {
            this.applicationCustomizeDataDgst = strOptString15;
        }
        int iOptInt2 = jSONObject.optInt("deviceSecurityLevel", -1);
        if (iOptInt2 != -1) {
            this.deviceSecurityLevel = iOptInt2;
        }
    }

    private void parseExtension(X509Certificate x509Certificate) {
        byte[] extensionValue = x509Certificate.getExtensionValue(EXTENSION_OID);
        if (extensionValue == null) {
            LogUtil.d(TAG, "parseExtension extension missing");
            return;
        }
        byte[] extensionValueFromAsn1 = getExtensionValueFromAsn1(extensionValue);
        if (extensionValueFromAsn1 == null) {
            return;
        }
        try {
            CborMap cborMapCreateCborMapFromCborByteArray = CborHelper.createCborMapFromCborByteArray(extensionValueFromAsn1);
            if (cborMapCreateCborMapFromCborByteArray.containsKey("nonce")) {
                this.nonce = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("nonce")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("signingKeySecurityLevel")) {
                this.signingKeySecurityLevel = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("signingKeySecurityLevel")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("timestamp")) {
                try {
                    this.timestamp = Long.parseLong(((CborTextString) cborMapCreateCborMapFromCborByteArray.get("timestamp")).getValue());
                } catch (NumberFormatException e3) {
                    LogUtil.w(TAG, "parseExtension timestamp conversion failed: " + e3);
                }
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdManufacturer")) {
                this.attestationIdManufacturer = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdManufacturer")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdModel")) {
                this.attestationIdModel = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdModel")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("osPatchLevel")) {
                this.osPatchLevel = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("osPatchLevel")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("isRoot")) {
                this.rootState = ((CborUnsignedInteger) cborMapCreateCborMapFromCborByteArray.get("isRoot")).getValue().intValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("isOemLock")) {
                this.oemLockState = ((CborUnsignedInteger) cborMapCreateCborMapFromCborByteArray.get("isOemLock")).getValue().intValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("deviceSecurityLevel")) {
                this.deviceSecurityLevel = ((CborUnsignedInteger) cborMapCreateCborMapFromCborByteArray.get("deviceSecurityLevel")).getValue().intValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("expireDays")) {
                this.expireDays = ((CborUnsignedInteger) cborMapCreateCborMapFromCborByteArray.get("expireDays")).getValue().intValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("applicationCustomizeDataDgst")) {
                this.applicationCustomizeDataDgst = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("applicationCustomizeDataDgst")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("applicationKeyAlgorithm")) {
                this.applicationKeyAlgorithm = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("applicationKeyAlgorithm")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("applicationKeySecurityLevel")) {
                this.applicationKeySecurityLevel = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("applicationKeySecurityLevel")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdBrand")) {
                this.attestationIdBrand = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdBrand")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdProduct")) {
                this.attestationIdProduct = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdProduct")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdDevice")) {
                this.attestationIdDevice = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdDevice")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("vendorPatchLevel")) {
                this.vendorPatchLevel = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("vendorPatchLevel")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("osVersion")) {
                this.osVersion = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("osVersion")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdImei")) {
                this.attestationIdImei = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdImei")).getValue();
            }
            if (cborMapCreateCborMapFromCborByteArray.containsKey("attestationIdSerial")) {
                this.attestationIdSerial = ((CborTextString) cborMapCreateCborMapFromCborByteArray.get("attestationIdSerial")).getValue();
            }
        } catch (CborException e10) {
            LogUtil.d(TAG, "parseExtension to cbor error. " + e10);
        }
    }

    private void parseIdAttestation(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("osVersion");
        if (!strOptString.isEmpty()) {
            this.osVersion = strOptString;
        }
        String strOptString2 = jSONObject.optString("attestationIdBrand");
        if (!strOptString2.isEmpty()) {
            this.attestationIdBrand = strOptString2;
        }
        String strOptString3 = jSONObject.optString("attestationIdDevice");
        if (!strOptString3.isEmpty()) {
            this.attestationIdDevice = strOptString3;
        }
        String strOptString4 = jSONObject.optString("attestationIdProduct");
        if (!strOptString4.isEmpty()) {
            this.attestationIdProduct = strOptString4;
        }
        String strOptString5 = jSONObject.optString("attestationIdSerial");
        if (!strOptString5.isEmpty()) {
            this.attestationIdSerial = strOptString5;
        }
        String strOptString6 = jSONObject.optString("attestationIdImei");
        if (!strOptString6.isEmpty()) {
            this.attestationIdImei = strOptString6;
        }
        String strOptString7 = jSONObject.optString("vendorPatchLevel");
        if (strOptString7.isEmpty()) {
            return;
        }
        this.vendorPatchLevel = strOptString7;
    }

    private void parseSubject(X509Certificate x509Certificate) {
        ParseX509Certificate parseX509Certificate = new ParseX509Certificate(x509Certificate);
        List<String> subjectCommonName = parseX509Certificate.getSubjectCommonName();
        if (subjectCommonName != null && subjectCommonName.size() == 1) {
            this.applicationId = subjectCommonName.get(0);
        }
        this.applicationKeyAlias = parseX509Certificate.getSubjectStateProvinceName();
        this.signingKeyAlias = parseX509Certificate.getSubjectLocalityName();
        this.deviceId = parseX509Certificate.getSubjectOrganizationUnitName();
        this.rotateDeviceId = parseX509Certificate.getSubjectOrganizationName();
    }

    public String getApplicationCustomizeDataDgst() {
        return this.applicationCustomizeDataDgst;
    }

    public String getApplicationId() {
        return this.applicationId;
    }

    public String getApplicationKeyAlgorithm() {
        return this.applicationKeyAlgorithm;
    }

    public String getApplicationKeyAlias() {
        return this.applicationKeyAlias;
    }

    public String getApplicationKeySecurityLevel() {
        return this.applicationKeySecurityLevel;
    }

    public String getApplicationPublicKey() {
        return this.applicationPublicKey;
    }

    public String getAttestationIdBrand() {
        return this.attestationIdBrand;
    }

    public String getAttestationIdDevice() {
        return this.attestationIdDevice;
    }

    public String getAttestationIdImei() {
        return this.attestationIdImei;
    }

    public String getAttestationIdManufacturer() {
        return this.attestationIdManufacturer;
    }

    public String getAttestationIdModel() {
        return this.attestationIdModel;
    }

    public String getAttestationIdProduct() {
        return this.attestationIdProduct;
    }

    public String getAttestationIdSerial() {
        return this.attestationIdSerial;
    }

    public String getDevice() {
        return this.deviceId;
    }

    public int getDeviceSecurityLevel() {
        return this.deviceSecurityLevel;
    }

    public int getExpireDays() {
        return this.expireDays;
    }

    public String getNonce() {
        return this.nonce;
    }

    public long getNotAfter() {
        return this.notAfter;
    }

    public long getNotBefore() {
        return this.notBefore;
    }

    public int getOemLockState() {
        return this.oemLockState;
    }

    public String getOsPatchLevel() {
        return this.osPatchLevel;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public int getRootState() {
        return this.rootState;
    }

    public String getRotateDevice() {
        return this.rotateDeviceId;
    }

    public String getSigningKeyAlias() {
        return this.signingKeyAlias;
    }

    public String getSigningKeySecurityLevel() {
        return this.signingKeySecurityLevel;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getVendorPatchLevel() {
        return this.vendorPatchLevel;
    }

    public ParsedAttestationRecord(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        parseBasicAttestation(jSONObject.getJSONObject(BASIC));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ID);
        if (jSONObjectOptJSONObject != null) {
            parseIdAttestation(jSONObjectOptJSONObject);
        }
    }
}
