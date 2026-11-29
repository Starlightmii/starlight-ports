package com.allawn.cryptography.algorithm;

import android.content.Context;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CertParameters;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.teesdk.CryptoEngCmd;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.util.LogUtil;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class CertUtil {
    private static final String AUTH_TYPE = "RSA";
    public static final int DNS_FAILED = 2;
    private static final int DNS_NAME = 2;
    public static final int EMPTY_CHECK = 5;
    public static final int ISSUER_FAILED = 4;
    public static final int SUBJECT_FAILED = 3;
    public static final int SUCCESS = 1;
    private static final String TAG = "CertUtil";
    private static final String TRUST_MANAGEMENT_ALGORITHM = "X509";

    @Deprecated
    public static boolean checkCertChain(CertParameters certParameters) throws EncryptException {
        X509Certificate[] x509CertificateArr;
        try {
            if (certParameters == null) {
                throw new InvalidArgumentException("certParameters is null");
            }
            CertParameters.TrustCAListEnum trustCAMode = certParameters.getTrustCAMode();
            if (trustCAMode == CertParameters.TrustCAListEnum.OPLUS_LIST) {
                return checkOplusCert(certParameters.getContext(), certParameters.getEndCertificate());
            }
            X509Certificate[] intermediateCAs = certParameters.getIntermediateCAs();
            if (intermediateCAs != null) {
                x509CertificateArr = new X509Certificate[intermediateCAs.length + 1];
                System.arraycopy(intermediateCAs, 0, x509CertificateArr, 1, intermediateCAs.length);
            } else {
                x509CertificateArr = new X509Certificate[1];
            }
            x509CertificateArr[0] = certParameters.getEndCertificate();
            if (trustCAMode == CertParameters.TrustCAListEnum.SYSTEM_LIST) {
                return verityCert((KeyStore) null, x509CertificateArr);
            }
            if (trustCAMode != CertParameters.TrustCAListEnum.THIRD_PARTY_LIST) {
                return false;
            }
            if (certParameters.getRootCAs() != null) {
                return verityCert(certParameters.getRootCAs(), x509CertificateArr);
            }
            throw new InvalidArgumentException("No third-party root certificate is set");
        } catch (InvalidArgumentException | IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            throw new EncryptException(e3);
        }
    }

    @Deprecated
    public static int checkCertContent(CertParameters certParameters) throws EncryptException {
        boolean z10;
        try {
            if (certParameters == null) {
                throw new InvalidArgumentException("certParameters is null");
            }
            if (certParameters.getTargetDns() == null) {
                z10 = false;
            } else {
                if (!verityHostName(certParameters.getEndCertificate(), certParameters.getTargetDns())) {
                    return 2;
                }
                z10 = true;
            }
            String name = certParameters.getEndCertificate().getIssuerX500Principal().getName();
            for (Map.Entry<String, String> entry : certParameters.getTargetIssuer().entrySet()) {
                if (entry.getValue() != null) {
                    if (!verityValue(name, entry.getKey(), entry.getValue())) {
                        return 4;
                    }
                    z10 = true;
                }
            }
            String name2 = certParameters.getEndCertificate().getSubjectX500Principal().getName();
            for (Map.Entry<String, String> entry2 : certParameters.getTargetSubject().entrySet()) {
                if (entry2.getValue() != null) {
                    if (!verityValue(name2, entry2.getKey(), entry2.getValue())) {
                        return 3;
                    }
                    z10 = true;
                }
            }
            return !z10 ? 5 : 1;
        } catch (InvalidArgumentException | CertificateParsingException e3) {
            throw new EncryptException(e3);
        }
    }

    @Deprecated
    public static boolean checkCertValidity(X509Certificate x509Certificate) throws EncryptException {
        try {
            if (x509Certificate == null) {
                throw new InvalidArgumentException("certificate is null");
            }
            try {
                x509Certificate.checkValidity();
                return true;
            } catch (CertificateExpiredException | CertificateNotYetValidException e3) {
                e3.printStackTrace();
                return false;
            }
        } catch (InvalidArgumentException e10) {
            throw new EncryptException(e10);
        }
    }

    private static boolean checkOplusCert(Context context, X509Certificate x509Certificate) throws EncryptException, NoSuchAlgorithmException, InvalidArgumentException, IOException, CertificateException, KeyStoreException {
        try {
            return CryptoEngCmd.pkiCertVerify(x509Certificate) && checkCertValidity(x509Certificate);
        } catch (TAInterfaceException unused) {
            LogUtil.d(TAG, "checkOplusCert unable to request ta to verify the certificate chain.");
            if (context != null) {
                return verityCert(new X509Certificate[]{CertUtils.getRootCA(context)}, new X509Certificate[]{x509Certificate, CertUtils.getDeviceCA(context), CertUtils.getServiceCA(context)});
            }
            throw new InvalidArgumentException("context is null");
        }
    }

    private static List<String> getSubjectAltNames(X509Certificate x509Certificate, int i9) throws CertificateParsingException, InvalidArgumentException {
        if (i9 > 8) {
            throw new InvalidArgumentException("altNameType must be 0 to 8");
        }
        ArrayList arrayList = new ArrayList();
        Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (i9 == ((Integer) list.get(0)).intValue()) {
                    arrayList.add((String) list.get(1));
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    @Deprecated
    public static String subjectCN(X509Certificate x509Certificate) {
        if (x509Certificate == null) {
            throw new NullPointerException("the cert parameter must be non-null");
        }
        Matcher matcher = Pattern.compile("(?:^|,\\s?)(?:CN=(?<val>\"(?:[^\"]|\"\")+\"|[^,]+))").matcher(x509Certificate.getSubjectX500Principal().getName());
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private static boolean verityCert(KeyStore keyStore, X509Certificate[] x509CertificateArr) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TRUST_MANAGEMENT_ALGORITHM);
        trustManagerFactory.init(keyStore);
        try {
            ((X509TrustManager) trustManagerFactory.getTrustManagers()[0]).checkServerTrusted(x509CertificateArr, "RSA");
            return true;
        } catch (CertificateException e3) {
            LogUtil.d(TAG, "verityCert e = " + e3.toString());
            e3.printStackTrace();
            return false;
        }
    }

    private static boolean verityHostName(X509Certificate x509Certificate, String str) throws CertificateParsingException, InvalidArgumentException {
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 2);
        if (subjectAltNames == null) {
            return false;
        }
        for (String str2 : subjectAltNames) {
            if (str2.startsWith("*")) {
                if (str.endsWith(str2.substring(1))) {
                    return true;
                }
            } else if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean verityValue(String str, String str2, String str3) {
        int iIndexOf = str.indexOf(str2 + "=");
        while (iIndexOf != -1) {
            String[] strArrSplit = str.substring(str2.length() + iIndexOf + 1).split("=");
            String strReplace = strArrSplit[0].replace("\\", "");
            if (strArrSplit.length > 1) {
                strReplace = strReplace.substring(0, strReplace.lastIndexOf(","));
            }
            if (strReplace.equals(str3)) {
                return true;
            }
            iIndexOf = str.indexOf(str2.concat("="), iIndexOf + 1);
        }
        return false;
    }

    private static boolean verityCert(X509Certificate[] x509CertificateArr, X509Certificate[] x509CertificateArr2) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null);
        int i9 = 1;
        for (X509Certificate x509Certificate : x509CertificateArr) {
            keyStore.setCertificateEntry("user:" + i9, x509Certificate);
            i9++;
        }
        return verityCert(keyStore, x509CertificateArr2);
    }
}
