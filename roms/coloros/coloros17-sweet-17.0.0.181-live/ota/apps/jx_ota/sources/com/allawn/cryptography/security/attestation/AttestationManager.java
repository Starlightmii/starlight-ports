package com.allawn.cryptography.security.attestation;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.teesdk.type.CertType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.allawn.cryptography.teesdk.type.PrivKeyLabelType;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.HexStringUtils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AttestationManager {
    private static final String ATTESTATION_CERT = "attestCert";
    private static final String ATTESTATION_DATA = "attestationData";
    private static final String ATTESTATION_ID_PRIVACY = "privacy";
    private static final int DEFAULT_EXPIRE_DAYS = 30;
    private static final int MAX_APP_PUB_KEY_LEN = 1024;
    private static final int MAX_EXPIRE_DAYS = 90;
    private static final int MAX_SHORT_EXTENSION_DATA_LEN = 16;
    private static final int NONCE_HEX_STRING_LEN = 65;
    private static final int ONE_SECOND = 1000;
    private static final int PRIVACY_NUM = 3;
    private static final String RAW_FORMAT = "raw";
    private static final String SIGNATURE = "signature";
    private static final String SIGNING_CERT = "signingCert";
    private static final String SIMPLE_DATE_FORMAT = "yyyyMMddHHmmss";
    private static final String TAG = "AttestationManager";
    private static final String TARGET_FORMAT = "targetFormat";
    private static final String TIME_ZONE_GMT = "GMT";
    private static final String X509_FORMAT = "x.509v3";
    private X509Certificate mAttestCertificate;
    private String mAttestationData;
    private byte[] mAttestationDataSignature;
    private List<X509Certificate> mSigningCertChain;
    private X509Certificate mSigningCertEntity;

    private void clear() {
        this.mSigningCertEntity = null;
        this.mSigningCertChain = null;
        this.mAttestationData = null;
        this.mAttestationDataSignature = null;
        this.mAttestCertificate = null;
    }

    private void createSigningCertChain() throws CertificateException {
        X509Certificate next;
        X509Certificate x509Certificate = this.mSigningCertEntity;
        if (x509Certificate == null) {
            return;
        }
        this.mSigningCertChain.add(0, x509Certificate);
        try {
            Iterator<X509Certificate> it = CryptoEngCmd.pkiExportCert(CertType.DEVICE_CA_CERT_LABEL).iterator();
            X509Certificate x509Certificate2 = null;
            Throwable e3 = null;
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                try {
                    this.mSigningCertEntity.verify(next.getPublicKey());
                    this.mSigningCertChain.add(1, next);
                    break;
                } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException e10) {
                    e3 = e10;
                }
            }
            if (next != null) {
                for (X509Certificate x509Certificate3 : CryptoEngCmd.pkiExportCert(CertType.ROOT_CA_CERT_LABEL)) {
                    try {
                        next.verify(x509Certificate3.getPublicKey());
                        this.mSigningCertChain.add(2, x509Certificate3);
                        x509Certificate2 = x509Certificate3;
                        break;
                    } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException e11) {
                        e3 = e11;
                    }
                }
            }
            if (next == null || x509Certificate2 == null) {
                throw new CertificateException(e3);
            }
        } catch (TAInterfaceException | IOException | CertificateException e12) {
            this.mSigningCertChain.clear();
            throw new CertificateException(e12);
        }
    }

    private JSONObject generate(String str, AttestationParameters attestationParameters) throws TAInterfaceException, JSONException, InvalidKeySpecException, InvalidArgumentException, KeyStoreException {
        JSONObject jSONObject = new JSONObject();
        CryptoEngCmdType cryptoEngCmdTypePackParametersToCryptoEng = packParametersToCryptoEng(attestationParameters, jSONObject, str);
        jSONObject.put(TARGET_FORMAT, str);
        return new JSONObject(new String(CryptoEngCmd.pkiCommonAsk(jSONObject.toString(), cryptoEngCmdTypePackParametersToCryptoEng), StandardCharsets.UTF_8));
    }

    private static String getApplicationPublicKey(AttestationParameters attestationParameters) throws InvalidKeySpecException, InvalidArgumentException {
        AttestationProperties.ApplicationKeyAlgorithmEnum applicationKeyAlgorithm = attestationParameters.getApplicationKeyAlgorithm();
        PublicKey applicationPublicKey = attestationParameters.getApplicationPublicKey();
        if (applicationKeyAlgorithm != null) {
            if (applicationPublicKey == null) {
                try {
                    applicationPublicKey = KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(KeyUtil.pemToPublicKey(attestationParameters.getApplicationPublicKeyStr())), applicationKeyAlgorithm == AttestationProperties.ApplicationKeyAlgorithmEnum.RSA ? KeyUtil.RSA : KeyUtil.EC);
                } catch (NoSuchAlgorithmException e3) {
                    throw new InvalidKeySpecException(e3);
                }
            }
            try {
                if (KeyUtil.EC.equals(applicationPublicKey.getAlgorithm()) && !KeyUtil.checkECGroup(applicationPublicKey, applicationKeyAlgorithm.getAlgorithm())) {
                    throw new InvalidKeySpecException("The algorithm of the incoming application public key is not " + applicationKeyAlgorithm);
                }
            } catch (NoSuchAlgorithmException | InvalidParameterSpecException e10) {
                throw new InvalidKeySpecException(e10);
            }
        }
        String strPublicKeyToPem = KeyUtil.publicKeyToPem(applicationPublicKey == null ? attestationParameters.getApplicationPublicKeyStr() : Base64Utils.encodeToString(applicationPublicKey.getEncoded()));
        if (strPublicKeyToPem.getBytes(StandardCharsets.UTF_8).length < 1024) {
            return strPublicKeyToPem;
        }
        throw new InvalidArgumentException("ApplicationPublicKey length needs to be less than 1024 bytes");
    }

    private static int getSigningKeyAliasCode(int i9) {
        if (i9 == 1) {
            return PrivKeyLabelType.DEVICE_EE_PRIV_KEY_LABEL.getCode();
        }
        return i9 == 2 ? PrivKeyLabelType.GROUP_DEVICE_EE_PRIV_KEY_LABEL.getCode() : PrivKeyLabelType.DEFAULT_DEVICE_EE_PRIV_KEY_LABEL.getCode();
    }

    private static void packBasicAttestation(AttestationParameters attestationParameters, JSONObject jSONObject, String str) throws JSONException, InvalidKeySpecException, InvalidArgumentException, KeyStoreException {
        packTimeInfo(attestationParameters, jSONObject);
        if (attestationParameters.getNonce() != null) {
            if (attestationParameters.getNonce().getBytes(StandardCharsets.UTF_8).length >= 65) {
                throw new InvalidArgumentException("Nonce length needs to be less than 65 bytes");
            }
            jSONObject.put("nonce", attestationParameters.getNonce());
        }
        if (attestationParameters.getDevice() != null) {
            if (attestationParameters.getDevice().getBytes(StandardCharsets.UTF_8).length >= 65) {
                throw new InvalidArgumentException("DeviceId length needs to be less than 65 bytes");
            }
            jSONObject.put("appDeviceId", attestationParameters.getDevice());
        }
        if (attestationParameters.getRotateDevice() != null) {
            if (attestationParameters.getRotateDevice().getBytes(StandardCharsets.UTF_8).length >= 65) {
                throw new InvalidArgumentException("RotateDeviceId length needs to be less than 65 bytes");
            }
            jSONObject.put("appRotateDeviceId", attestationParameters.getRotateDevice());
        }
        jSONObject.put("signingKeyAlias", getSigningKeyAliasCode(attestationParameters.getSigningKeyAlias()));
        if (attestationParameters.getApplicationKeyAlias() != null) {
            if (attestationParameters.getApplicationKeyAlias().getBytes(StandardCharsets.UTF_8).length >= 16) {
                throw new InvalidArgumentException("ApplicationKeyAlias length needs to be less than 16 bytes");
            }
            jSONObject.put("applicationKeyAlias", attestationParameters.getApplicationKeyAlias());
        }
        if (attestationParameters.getApplicationKeyAlgorithm() != null) {
            jSONObject.put("applicationKeyAlgorithm", attestationParameters.getApplicationKeyAlgorithm().getName());
        }
        packPublicKeyInfo(attestationParameters, jSONObject, str);
        if (attestationParameters.getApplicationCustomizeDataDgst() != null) {
            if (attestationParameters.getApplicationCustomizeDataDgst().getBytes(StandardCharsets.UTF_8).length >= 65) {
                throw new InvalidArgumentException("ApplicationCustomizeDataDgst length needs to be less than 65 bytes");
            }
            jSONObject.put("applicationCustomizeDataDgst", attestationParameters.getApplicationCustomizeDataDgst());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    private static boolean packIdAttestation(AttestationParameters attestationParameters, JSONObject jSONObject) throws JSONException {
        int i9;
        boolean zIsIncludedAttestationIdSerial = attestationParameters.isIncludedAttestationIdSerial();
        ?? r0 = zIsIncludedAttestationIdSerial;
        if (attestationParameters.isIncludedAttestationIdImei()) {
            r0 = (zIsIncludedAttestationIdSerial ? 1 : 0) | 2;
        }
        ?? r1 = r0;
        if (attestationParameters.isIncludedOSVersion()) {
            i9 = (r0 == true ? 1 : 0) | 4;
        }
        if (r1 == 0) {
            r1 = i9;
            return false;
        }
        r1 = i9;
        jSONObject.put(ATTESTATION_ID_PRIVACY, Integer.toBinaryString(r1 | 8).substring(1));
        return true;
    }

    private static CryptoEngCmdType packParametersToCryptoEng(AttestationParameters attestationParameters, JSONObject jSONObject, String str) throws JSONException, InvalidKeySpecException, InvalidArgumentException, KeyStoreException {
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.CE_CMD_RUN_PKI_BASIC_ATTESTATION;
        packBasicAttestation(attestationParameters, jSONObject, str);
        if (attestationParameters.isIdAttestationIncluded()) {
            return packIdAttestation(attestationParameters, jSONObject) ? CryptoEngCmdType.CE_CMD_RUN_PKI_PRIVACY_ID_ATTESTATION : CryptoEngCmdType.CE_CMD_RUN_PKI_COMMON_ID_ATTESTATION;
        }
        return cryptoEngCmdType;
    }

    private static void packPublicKeyInfo(AttestationParameters attestationParameters, JSONObject jSONObject, String str) throws JSONException, InvalidKeySpecException, InvalidArgumentException, KeyStoreException {
        String strCreateApplicationPublicKey;
        if (attestationParameters.getApplicationPublicKeyStr() != null || attestationParameters.getApplicationPublicKey() != null) {
            jSONObject.put("applicationPublicKey", getApplicationPublicKey(attestationParameters));
            jSONObject.put("applicationKeySecurityLevel", AttestationProperties.APP);
            return;
        }
        if (X509_FORMAT.equals(str)) {
            if (attestationParameters.getApplicationKeyAlgorithm() == null) {
                throw new InvalidArgumentException("Missing application key algorithm");
            }
            if (attestationParameters.isUseRandomPublicKey()) {
                LogUtil.d(TAG, "packPublicKeyInfo use the random public key");
                strCreateApplicationPublicKey = AttestationUtil.createRandomPublicKey(attestationParameters.getApplicationKeyAlgorithm());
            } else {
                LogUtil.d(TAG, "packPublicKeyInfo use android keystore public key");
                if (attestationParameters.getApplicationKeyAlias() == null) {
                    throw new InvalidArgumentException("Missing application key alias");
                }
                strCreateApplicationPublicKey = AttestationUtil.createApplicationPublicKey(attestationParameters.getApplicationKeyAlgorithm(), attestationParameters.getApplicationKeyAlias());
            }
            if (strCreateApplicationPublicKey != null) {
                jSONObject.put("applicationPublicKey", strCreateApplicationPublicKey);
                jSONObject.put("applicationKeySecurityLevel", AttestationProperties.APP);
            }
        }
    }

    private static void packTimeInfo(AttestationParameters attestationParameters, JSONObject jSONObject) throws JSONException, InvalidArgumentException {
        long timestamp = attestationParameters.getTimestamp();
        if (timestamp == -1) {
            timestamp = DateUtil.now() - 1000;
        }
        jSONObject.put("timestamp", String.valueOf(timestamp));
        int expireDays = attestationParameters.getExpireDays();
        if (expireDays == 0) {
            LogUtil.d(TAG, "packTimeInfo use default expiration days");
            expireDays = 30;
        }
        if (expireDays < 0 || expireDays > 90) {
            throw new InvalidArgumentException("ExpireDays should not be greater than 90 or less than 0");
        }
        jSONObject.put("expireDays", expireDays);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SIMPLE_DATE_FORMAT, Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TIME_ZONE_GMT));
        String str = simpleDateFormat.format(calendar.getTime());
        calendar.setTimeInMillis(TimeUnit.DAYS.toMillis(expireDays) + timestamp);
        String str2 = simpleDateFormat.format(calendar.getTime());
        jSONObject.put("notBefore", str);
        jSONObject.put("notAfter", str2);
    }

    public void generateRaw(AttestationParameters attestationParameters) throws EncryptException {
        if (attestationParameters == null) {
            throw new NullPointerException("Attestation parameter is null");
        }
        clear();
        try {
            JSONObject jSONObjectGenerate = generate(RAW_FORMAT, attestationParameters);
            this.mAttestationData = jSONObjectGenerate.getString(ATTESTATION_DATA);
            this.mSigningCertEntity = CertUtils.readCertificate(jSONObjectGenerate.getString(SIGNING_CERT).getBytes(StandardCharsets.UTF_8));
            this.mAttestationDataSignature = HexStringUtils.hexStringToByteArray(jSONObjectGenerate.getString(SIGNATURE));
        } catch (InvalidArgumentException | TAInterfaceException | IOException | KeyStoreException | CertificateException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public void generateX509(AttestationParameters attestationParameters) throws EncryptException {
        generateX509V2(attestationParameters);
    }

    public X509Certificate generateX509V2(AttestationParameters attestationParameters) throws EncryptException {
        if (attestationParameters == null) {
            throw new NullPointerException("Attestation parameter is null");
        }
        clear();
        try {
            JSONObject jSONObjectGenerate = generate(X509_FORMAT, attestationParameters);
            String string = jSONObjectGenerate.getString(SIGNING_CERT);
            Charset charset = StandardCharsets.UTF_8;
            this.mSigningCertEntity = CertUtils.readCertificate(string.getBytes(charset));
            X509Certificate certificate = CertUtils.readCertificate(jSONObjectGenerate.getString(ATTESTATION_CERT).getBytes(charset));
            this.mAttestCertificate = certificate;
            if (certificate != null) {
                return certificate;
            }
            throw new EncryptException("Generated attestation certificate is null");
        } catch (InvalidArgumentException | TAInterfaceException | IOException | KeyStoreException | CertificateException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public X509Certificate getAttestCertificate() {
        return this.mAttestCertificate;
    }

    public String getAttestationData() {
        return this.mAttestationData;
    }

    public byte[] getAttestationDataSignature() {
        return this.mAttestationDataSignature;
    }

    public List<X509Certificate> getSigningCertChain() throws CertificateException {
        if (this.mSigningCertChain == null) {
            this.mSigningCertChain = new ArrayList();
        }
        if (this.mSigningCertChain.isEmpty()) {
            createSigningCertChain();
        }
        return this.mSigningCertChain;
    }

    public X509Certificate getSigningCertEntity() {
        return this.mSigningCertEntity;
    }
}
