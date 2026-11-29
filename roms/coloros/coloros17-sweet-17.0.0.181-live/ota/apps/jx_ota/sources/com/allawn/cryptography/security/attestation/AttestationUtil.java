package com.allawn.cryptography.security.attestation;

import android.security.keystore.KeyGenParameterSpec;
import androidx.view.e;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public class AttestationUtil {
    private static final int RSA_KEY_SIZE = 2048;
    private static final String TAG = "AttestationUtil";

    private AttestationUtil() {
    }

    public static String createApplicationPublicKey(AttestationProperties.ApplicationKeyAlgorithmEnum applicationKeyAlgorithmEnum, String str) throws KeyStoreException {
        KeyGenParameterSpec.Builder digests;
        KeyPairGenerator keyPairGenerator;
        deleteKeyIfExists(str);
        try {
            if (applicationKeyAlgorithmEnum == AttestationProperties.ApplicationKeyAlgorithmEnum.RSA) {
                keyPairGenerator = KeyPairGenerator.getInstance(KeyUtil.RSA, "AndroidKeyStore");
                digests = new KeyGenParameterSpec.Builder(str, 15).setKeySize(RSA_KEY_SIZE).setSignaturePaddings("PSS").setEncryptionPaddings("OAEPPadding").setDigests("SHA-1", "SHA-224", "SHA-256", "SHA-384", "SHA-512");
            } else {
                KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance(KeyUtil.EC, "AndroidKeyStore");
                digests = new KeyGenParameterSpec.Builder(str, 76).setAlgorithmParameterSpec(new ECGenParameterSpec(applicationKeyAlgorithmEnum.getAlgorithm())).setDigests("NONE", "SHA-224", "SHA-256", "SHA-384", "SHA-512");
                keyPairGenerator = keyPairGenerator2;
            }
            if (digests == null) {
                LogUtil.e(TAG, "createApplicationPublicKey builder is null");
                return null;
            }
            keyPairGenerator.initialize(digests.build());
            return KeyUtil.publicKeyToPem(Base64Utils.encodeToString(keyPairGenerator.generateKeyPair().getPublic().getEncoded()));
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e3) {
            throw new KeyStoreException("Failed to generate application key pair through AndroidKeyStore: " + e3);
        }
    }

    public static String createRandomPublicKey(AttestationProperties.ApplicationKeyAlgorithmEnum applicationKeyAlgorithmEnum) throws KeyStoreException {
        try {
            return KeyUtil.publicKeyToPem(Base64Utils.encodeToString((applicationKeyAlgorithmEnum == AttestationProperties.ApplicationKeyAlgorithmEnum.RSA ? KeyUtil.generateRsaKeyPair(RSA_KEY_SIZE).getPublic() : KeyUtil.generateEcKeyPair(applicationKeyAlgorithmEnum.getAlgorithm()).getPublic()).getEncoded()));
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e3) {
            throw new KeyStoreException("Failed to generate random key pair: " + e3);
        }
    }

    private static void deleteKeyIfExists(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                keyStore.deleteEntry(str);
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            LogUtil.w(TAG, "Failed to delete existing key: " + e3.getMessage());
        }
    }

    public static String encodeToString(X509Certificate x509Certificate) throws CertificateEncodingException {
        return Base64Utils.encodeToString(x509Certificate.getEncoded());
    }

    public static boolean isSupportAttestation() {
        return isSupportAttestation(2);
    }

    public static PKICertResult isSupportAttestationV2() {
        return isSupportAttestationV2(2);
    }

    public static boolean isSupportAttestation(int i9) {
        try {
            boolean z10 = CryptoEngCmd.getPKIGroupCertStatus() == 0;
            if (i9 == 1) {
                return z10 && (CryptoEngCmd.getPKICertStatus() == 0);
            }
            return z10;
        } catch (TAInterfaceException e3) {
            LogUtil.e(TAG, "isSupportAttestation error: " + e3);
            return false;
        }
    }

    public static PKICertResult isSupportAttestationV2(int i9) {
        PKICertResult pKICertResult = new PKICertResult();
        try {
            int pKIGroupCertStatus = CryptoEngCmd.getPKIGroupCertStatus();
            if (i9 == 1) {
                int pKICertStatus = CryptoEngCmd.getPKICertStatus();
                if (pKICertStatus == 0 && pKIGroupCertStatus == 0) {
                    pKICertResult.setSupport(true);
                    return pKICertResult;
                }
                pKICertResult.setErrorStatus(pKICertStatus, pKIGroupCertStatus);
            } else {
                if (pKIGroupCertStatus == 0) {
                    pKICertResult.setSupport(true);
                    return pKICertResult;
                }
                pKICertResult.setErrorStatus(pKIGroupCertStatus);
            }
        } catch (TAInterfaceException e3) {
            pKICertResult.setErrorMsg(e3.getMessage());
        }
        return pKICertResult;
    }

    public static class PKICertResult {
        private boolean mIsSupport = false;
        private String mErrorMsg = null;

        public String getErrorMsg() {
            return this.mErrorMsg;
        }

        public boolean isSupport() {
            return this.mIsSupport;
        }

        public void setErrorMsg(String str) {
            this.mErrorMsg = str;
        }

        public void setErrorStatus(int i9) {
            this.mErrorMsg = e.f(i9, "Error status: gStatus=");
        }

        public void setSupport(boolean z10) {
            this.mIsSupport = z10;
        }

        public void setErrorStatus(int i9, int i10) {
            this.mErrorMsg = e.g(i9, "Error status: uStatus=", i10, ",gStatus=");
        }
    }
}
