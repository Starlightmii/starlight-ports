package com.allawn.cryptography.security.cert;

import android.content.Context;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.ThreadUtil;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class CertificateTrustManager {
    private static final String TAG = "CertificateTrustManager";
    private Context mContext;
    private X509Certificate mDeviceCACert;
    private X509Certificate[] mRootCAs;
    private X509Certificate mServiceCACert;
    private final TrustCAListEnum mTrustCAMode;
    private X509TrustManager mX509TrustManager;

    public CertificateTrustManager(TrustCAListEnum trustCAListEnum) {
        this.mTrustCAMode = trustCAListEnum;
    }

    private void addOplusIntermediateCAs(X509Certificate[] x509CertificateArr) throws CertificateException {
        if (this.mDeviceCACert == null) {
            this.mDeviceCACert = CertUtils.getDeviceCA(this.mContext);
        }
        if (this.mServiceCACert == null) {
            this.mServiceCACert = CertUtils.getServiceCA(this.mContext);
        }
        x509CertificateArr[x509CertificateArr.length - 2] = this.mDeviceCACert;
        x509CertificateArr[x509CertificateArr.length - 1] = this.mServiceCACert;
    }

    private void initTrustManager() throws CertificateException {
        X509Certificate[] x509CertificateArr;
        if (this.mX509TrustManager != null) {
            return;
        }
        TrustCAListEnum trustCAListEnum = this.mTrustCAMode;
        KeyStore keyStore = null;
        if (trustCAListEnum != TrustCAListEnum.SYSTEM_LIST) {
            int i9 = 1;
            if (trustCAListEnum == TrustCAListEnum.OPLUS_LIST) {
                x509CertificateArr = new X509Certificate[]{CertUtils.getRootCA(this.mContext)};
            } else {
                if (trustCAListEnum != TrustCAListEnum.SELF_SIGNED_LIST) {
                    throw new IllegalArgumentException("Invalid CA mode");
                }
                X509Certificate[] x509CertificateArr2 = this.mRootCAs;
                if (x509CertificateArr2 == null) {
                    throw new NullPointerException("the root ca parameter must be non-null");
                }
                x509CertificateArr = (X509Certificate[]) x509CertificateArr2.clone();
            }
            try {
                KeyStore keyStore2 = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore2.load(null);
                for (X509Certificate x509Certificate : x509CertificateArr) {
                    keyStore2.setCertificateEntry("rootCA" + i9, x509Certificate);
                    i9++;
                }
                keyStore = keyStore2;
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException e3) {
                throw new CertificateException("Init root ca error,", e3);
            }
        }
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init(keyStore);
            this.mX509TrustManager = (X509TrustManager) trustManagerFactory.getTrustManagers()[0];
        } catch (KeyStoreException | NoSuchAlgorithmException e10) {
            throw new CertificateException("Init X509TrustManager error,", e10);
        }
    }

    public void check(final X509Certificate x509Certificate) throws CertificateException {
        X509Certificate[] x509CertificateArr;
        if (x509Certificate == null) {
            throw new NullPointerException("the unTrustCertificate parameter must be non-null");
        }
        if (this.mTrustCAMode == TrustCAListEnum.OPLUS_LIST) {
            if (this.mX509TrustManager == null) {
                x509Certificate.checkValidity();
                try {
                    if (((Boolean) ThreadUtil.postOnBackgroundThread(new Callable<Boolean>() { // from class: com.allawn.cryptography.security.cert.CertificateTrustManager.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public Boolean call() throws Exception {
                            return Boolean.valueOf(CryptoEngCmd.pkiCertVerify(x509Certificate));
                        }
                    }).get(1L, TimeUnit.SECONDS)).booleanValue()) {
                        return;
                    } else {
                        throw new CertificateException("signature check failed");
                    }
                } catch (InterruptedException | ExecutionException | TimeoutException e3) {
                    LogUtil.d(TAG, "check unable to request ta to verify the certificate chain. " + e3.getMessage());
                }
            }
            x509CertificateArr = new X509Certificate[3];
            x509CertificateArr[0] = x509Certificate;
            addOplusIntermediateCAs(x509CertificateArr);
        } else {
            x509CertificateArr = new X509Certificate[]{x509Certificate};
        }
        initTrustManager();
        this.mX509TrustManager.checkServerTrusted(x509CertificateArr, KeyUtil.EC);
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setRootCA(X509Certificate x509Certificate) {
        this.mX509TrustManager = null;
        if (x509Certificate != null) {
            this.mRootCAs = new X509Certificate[]{x509Certificate};
        }
    }

    public void setRootCAs(X509Certificate[] x509CertificateArr) {
        this.mX509TrustManager = null;
        this.mRootCAs = x509CertificateArr;
    }

    public void check(X509Certificate[] x509CertificateArr) throws CertificateException {
        if (x509CertificateArr != null) {
            if (this.mTrustCAMode == TrustCAListEnum.OPLUS_LIST) {
                x509CertificateArr = (X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length + 2);
                addOplusIntermediateCAs(x509CertificateArr);
            }
            initTrustManager();
            this.mX509TrustManager.checkServerTrusted(x509CertificateArr, KeyUtil.EC);
            return;
        }
        throw new NullPointerException("the unTrustCertificate parameter must be non-null");
    }
}
