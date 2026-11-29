package com.allawn.cryptography.security.attestation;

import android.content.Context;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.EccUtil;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.security.cert.CertificateTrustManager;
import com.allawn.cryptography.security.cert.TrustCAListEnum;
import com.allawn.cryptography.util.DateUtil;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AttestationTrustManager {
    private static final String BASIC = "basicAttestation";
    private static final String TAG = "AttestationTrustManager";
    private CertificateTrustManager mAttestationTrust;
    private CertificateTrustManager mCertificateTrustManager;
    private final Context mContext;
    private X509Certificate mDeviceCACert;
    private X509Certificate[] mSigningCertChain;

    public AttestationTrustManager(Context context) {
        this.mContext = context;
    }

    private void addOplusDeviceCA(X509Certificate[] x509CertificateArr) throws CertificateException {
        if (this.mDeviceCACert == null) {
            this.mDeviceCACert = CertUtils.getDeviceCA(this.mContext);
        }
        x509CertificateArr[x509CertificateArr.length - 1] = this.mDeviceCACert;
    }

    private void checkSigningCert() throws CertificateException {
        if (this.mCertificateTrustManager == null) {
            CertificateTrustManager certificateTrustManager = new CertificateTrustManager(TrustCAListEnum.OPLUS_LIST);
            this.mCertificateTrustManager = certificateTrustManager;
            certificateTrustManager.setContext(this.mContext);
        }
        X509Certificate[] x509CertificateArr = this.mSigningCertChain;
        if (x509CertificateArr.length == 1) {
            this.mCertificateTrustManager.check(x509CertificateArr[0]);
        } else {
            this.mCertificateTrustManager.check(x509CertificateArr);
        }
    }

    private void checkValidity(String str) throws CertificateException {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject(BASIC);
            String strOptString = jSONObject.optString("timestamp");
            if (strOptString.isEmpty()) {
                throw new CertificateException("Missing timestamp");
            }
            try {
                long j2 = Long.parseLong(strOptString);
                int iOptInt = jSONObject.optInt("expireDays", -1);
                if (iOptInt == -1) {
                    throw new CertificateException("Missing expireDays");
                }
                long millis = TimeUnit.DAYS.toMillis(iOptInt) + j2;
                long jNow = DateUtil.now();
                if (jNow < j2) {
                    throw new CertificateNotYetValidException("Certificate not valid until " + j2 + " (compared to " + jNow + ")");
                }
                if (jNow <= millis) {
                    return;
                }
                throw new CertificateExpiredException("Certificate expired at " + millis + " (compared to " + jNow + ")");
            } catch (NumberFormatException e3) {
                throw new CertificateException("Parse notBefore error. " + e3);
            }
        } catch (JSONException e10) {
            throw new CertificateException("Parse rawAttestationData error. " + e10);
        }
    }

    @Deprecated
    public void check(String str, byte[] bArr) throws CertificateException {
        X509Certificate[] x509CertificateArr = this.mSigningCertChain;
        if (x509CertificateArr == null || x509CertificateArr.length == 0) {
            throw new CertificateException("Missing signing certificate");
        }
        checkValidity(str);
        try {
            if (!EccUtil.ecdsaVerifyWithSha256(str.getBytes(StandardCharsets.UTF_8), bArr, this.mSigningCertChain[0].getPublicKey())) {
                throw new CertificateException("signature check failed");
            }
            checkSigningCert();
        } catch (EncryptException e3) {
            throw new CertificateException(e3);
        }
    }

    public void checkCertificate(String str, byte[] bArr) throws CertificateException {
        X509Certificate[] x509CertificateArr = this.mSigningCertChain;
        if (x509CertificateArr == null || x509CertificateArr.length == 0) {
            throw new CertificateException("Missing signing certificate");
        }
        checkValidity(str);
        try {
            if (!EccUtil.ecdsaVerifyWithSha256(str.getBytes(StandardCharsets.UTF_8), bArr, this.mSigningCertChain[0].getPublicKey())) {
                throw new CertificateException("signature check failed");
            }
            checkSigningCert(this.mSigningCertChain);
        } catch (EncryptException e3) {
            throw new CertificateException(e3);
        }
    }

    public void setSigningCert(X509Certificate x509Certificate) {
        if (x509Certificate != null) {
            this.mSigningCertChain = new X509Certificate[]{x509Certificate};
        }
    }

    public void setSigningCertChain(X509Certificate[] x509CertificateArr) {
        if (x509CertificateArr != null) {
            this.mSigningCertChain = (X509Certificate[]) x509CertificateArr.clone();
        }
    }

    private void checkSigningCert(X509Certificate[] x509CertificateArr) throws CertificateException {
        if (this.mAttestationTrust == null) {
            CertificateTrustManager certificateTrustManager = new CertificateTrustManager(TrustCAListEnum.SELF_SIGNED_LIST);
            this.mAttestationTrust = certificateTrustManager;
            certificateTrustManager.setRootCA(CertUtils.getRootCA(this.mContext));
        }
        X509Certificate[] x509CertificateArr2 = (X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length + 1);
        addOplusDeviceCA(x509CertificateArr2);
        this.mAttestationTrust.check(x509CertificateArr2);
    }

    @Deprecated
    public void check(X509Certificate x509Certificate) throws CertificateException {
        X509Certificate[] x509CertificateArr = this.mSigningCertChain;
        if (x509CertificateArr != null && x509CertificateArr.length != 0) {
            x509Certificate.checkValidity();
            X509Certificate x509Certificate2 = this.mSigningCertChain[0];
            if (x509Certificate.getIssuerX500Principal().equals(x509Certificate2.getSubjectX500Principal())) {
                try {
                    x509Certificate.verify(x509Certificate2.getPublicKey());
                    checkSigningCert();
                    return;
                } catch (SignatureException unused) {
                    throw new CertificateException("signature check failed");
                } catch (GeneralSecurityException e3) {
                    throw new CertificateException("signature check failed", e3);
                }
            }
            throw new CertificateException("subject/issuer name chaining check failed");
        }
        throw new CertificateException("Missing signing certificate");
    }

    public void checkCertificate(X509Certificate x509Certificate) throws CertificateException {
        X509Certificate[] x509CertificateArr = this.mSigningCertChain;
        if (x509CertificateArr != null && x509CertificateArr.length != 0) {
            x509Certificate.checkValidity();
            X509Certificate x509Certificate2 = this.mSigningCertChain[0];
            if (x509Certificate.getIssuerX500Principal().equals(x509Certificate2.getSubjectX500Principal())) {
                try {
                    x509Certificate.verify(x509Certificate2.getPublicKey());
                    checkSigningCert(this.mSigningCertChain);
                    return;
                } catch (SignatureException unused) {
                    throw new CertificateException("signature check failed");
                } catch (GeneralSecurityException e3) {
                    throw new CertificateException("signature check failed", e3);
                }
            }
            throw new CertificateException("subject/issuer name chaining check failed");
        }
        throw new CertificateException("Missing signing certificate");
    }
}
