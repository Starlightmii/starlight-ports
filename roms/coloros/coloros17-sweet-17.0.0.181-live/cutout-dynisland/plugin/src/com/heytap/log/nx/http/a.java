package com.heytap.log.nx.http;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.strategy.f;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements X509TrustManager {
    public final X509TrustManager a;
    public final KeyStore b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final Object g = new Object();
    public final ExecutorService h = Executors.newSingleThreadExecutor();

    public a(X509TrustManager x509TrustManager) {
        this.a = x509TrustManager;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            this.b = keyStore;
            keyStore.load(null, null);
        } catch (Throwable th) {
            Log.w("CustomTrustManager", "CustomTrustManager failed : " + th.getMessage());
        }
        new Thread(new com.heytap.log.flush.a(1, this)).start();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    public final boolean a(X509Certificate[] x509CertificateArr) {
        boolean z;
        String[] strArrSplit;
        if (this.f.get()) {
            return !b(x509CertificateArr);
        }
        String strV = f.v(x509CertificateArr[0]);
        ArrayList arrayList = new ArrayList();
        X509Certificate[] x509CertificateArr2 = null;
        if (!TextUtils.isEmpty(strV)) {
            ConcurrentHashMap concurrentHashMap = this.c;
            String str = concurrentHashMap.containsKey(strV) ? (String) concurrentHashMap.get(strV) : null;
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(";")) != null) {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && !arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        KeyStore keyStore = this.b;
        if (keyStore != null && arrayList.size() > 0) {
            try {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Certificate certificate = keyStore.getCertificate((String) obj);
                    if (certificate != null && (certificate instanceof X509Certificate)) {
                        arrayList2.add((X509Certificate) certificate);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        if (arrayList2.size() > 0) {
            x509CertificateArr2 = new X509Certificate[arrayList2.size()];
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                x509CertificateArr2[i2] = (X509Certificate) arrayList2.get(i2);
            }
        }
        if (x509CertificateArr2 != null) {
            try {
                boolean z2 = false;
                for (X509Certificate x509Certificate : x509CertificateArr) {
                    String lowerCase = x509Certificate.getIssuerDN().getName().toLowerCase();
                    for (X509Certificate x509Certificate2 : x509CertificateArr2) {
                        if (lowerCase.equals(x509Certificate2.getSubjectDN().getName().toLowerCase())) {
                            z2 = true;
                            break;
                        }
                    }
                    if (z2) {
                        break;
                    }
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                Log.w("CustomTrustManager", "isAllSysCerts failed : " + th.getMessage());
            }
        } else {
            z = false;
        }
        if (!z) {
            if (!this.f.get()) {
                synchronized (this.g) {
                    if (!this.f.get()) {
                        try {
                            this.g.wait();
                        } catch (InterruptedException e) {
                            Log.w("CustomTrustManager", "waitUntileLocalCertsLoaded failed : " + e.getMessage());
                        }
                    }
                }
            }
            if (b(x509CertificateArr)) {
                return false;
            }
            String strV2 = f.v(x509CertificateArr[0]);
            if (!TextUtils.isEmpty(strV2) && this.f.get()) {
                ConcurrentHashMap concurrentHashMap2 = this.c;
                if (concurrentHashMap2.containsKey(strV2)) {
                    concurrentHashMap2.remove(strV2);
                }
            }
        }
        return true;
    }

    public final boolean b(X509Certificate[] x509CertificateArr) {
        try {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                String lowerCase = x509Certificate.getIssuerDN().getName().toLowerCase();
                ArrayList arrayList = this.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (lowerCase.equals(((X509Certificate) obj).getSubjectDN().getName().toLowerCase())) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("CustomTrustManager", "isUserCerts failed : " + th.getMessage());
        }
        return false;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        X509TrustManager x509TrustManager = this.a;
        if (x509TrustManager != null) {
            x509TrustManager.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final synchronized void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        try {
            try {
                try {
                    X509TrustManager x509TrustManager = this.a;
                    if (x509TrustManager != null) {
                        x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                        if (!a(x509CertificateArr)) {
                            throw new CertificateException("checkServerTrusted Proxy Certificate");
                        }
                        this.h.submit(new com.heytap.log.brd.a(2, this, x509CertificateArr));
                    }
                } catch (CertificateException e) {
                    Log.d("CustomTrustManager", "checkServerTrusted error-1: " + e.getMessage());
                    throw e;
                }
            } catch (Throwable th) {
                Log.d("CustomTrustManager", "checkServerTrusted error-2: " + th.getMessage());
                throw new CertificateException(th);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        X509TrustManager x509TrustManager = this.a;
        return x509TrustManager != null ? x509TrustManager.getAcceptedIssuers() : new X509Certificate[0];
    }
}
