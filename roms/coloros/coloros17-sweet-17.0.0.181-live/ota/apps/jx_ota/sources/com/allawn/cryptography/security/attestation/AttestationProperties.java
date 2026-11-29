package com.allawn.cryptography.security.attestation;

import com.allawn.cryptography.util.KeyUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public abstract class AttestationProperties {
    public static final String APP = "APP";
    static final String APP_DATA_DGST = "applicationCustomizeDataDgst";
    static final String APP_DEVICE_ID = "appDeviceId";
    static final String APP_ID = "applicationId";
    static final String APP_KEY_ALG = "applicationKeyAlgorithm";
    static final String APP_KEY_ALIAS = "applicationKeyAlias";
    static final String APP_KEY_SEC_LEVEL = "applicationKeySecurityLevel";
    static final String APP_PUB_KEY = "applicationPublicKey";
    static final String APP_ROTATE_DEVICE_ID = "appRotateDeviceId";
    public static final int ATTESTATION_ID_IMEI = 2;
    public static final int ATTESTATION_ID_OS_VERSION = 4;
    public static final int ATTESTATION_ID_SERIAL = 1;
    static final String BRAND = "attestationIdBrand";
    public static final String DEDICATED_CHIP = "Dedicated Chip";
    public static final int DEFAULT_SIGNING_DEVICE = 0;
    static final String DEVICE_SECURITY_LEVEL = "deviceSecurityLevel";
    static final String EXPIRE_DAYS = "expireDays";
    static final String IMEI = "attestationIdImei";
    static final String IS_OEM_LOCK = "isOemLock";
    static final String IS_ROOT = "isRoot";
    static final String MANUFACTURER = "attestationIdManufacturer";
    static final String MODEL = "attestationIdModel";
    static final String NONCE = "nonce";
    static final String NOT_AFTER = "notAfter";
    static final String NOT_BEFORE = "notBefore";
    static final String OS_PATCH_LEVEL = "osPatchLevel";
    static final String OS_VERSION = "osVersion";
    static final String PRODUCT = "attestationIdProduct";
    static final String PRODUCT_DEVICE = "attestationIdDevice";
    public static final String SE = "SE";
    static final String SERIAL = "attestationIdSerial";
    public static final String SIGNING_CERT_CHAIN = "chain";
    public static final String SIGNING_CERT_ENTITY = "entity";
    public static final int SIGNING_G_DEVICE = 2;
    static final String SIGNING_KEY_ALIAS = "signingKeyAlias";
    static final String SIGNING_KEY_SEC_LEVEL = "signingKeySecurityLevel";
    public static final int SIGNING_U_DEVICE = 1;
    public static final int TARGET_RAW = 1;
    public static final int TARGET_X509 = 2;
    public static final String TEE = "TEE";
    static final String TIMESTAMP = "timestamp";
    public static final String UNIVERSAL_AUTHORIZATION = "AUTH";
    public static final String UNIVERSAL_ENCRYPTION = "ENC";
    static final String VENDOR_PATCH_LEVEL = "vendorPatchLevel";

    public enum ApplicationKeyAlgorithmEnum {
        RSA(KeyUtil.RSA, KeyUtil.RSA),
        P_224("P-224", "secp224r1"),
        P_256("P-256", "secp256r1"),
        P_384("P-384", "secp384r1"),
        P_521("P-521", "secp521r1");

        private final String mAlgorithm;
        private final String mName;

        ApplicationKeyAlgorithmEnum(String str, String str2) {
            this.mName = str;
            this.mAlgorithm = str2;
        }

        public static ApplicationKeyAlgorithmEnum fromName(String str) throws NoSuchAlgorithmException {
            str.getClass();
            switch (str) {
                case "RSA":
                    return RSA;
                case "P-224":
                    return P_224;
                case "P-256":
                    return P_256;
                case "P-384":
                    return P_384;
                case "P-521":
                    return P_521;
                default:
                    throw new NoSuchAlgorithmException("No such name: ".concat(str));
            }
        }

        public String getAlgorithm() {
            return this.mAlgorithm;
        }

        public String getName() {
            return this.mName;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ApplicationKeySecurityLevelEnum {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SigningCertChainLevelEnum {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SigningKeyAliasEnum {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TargetFormatEnum {
    }

    private AttestationProperties() {
    }
}
