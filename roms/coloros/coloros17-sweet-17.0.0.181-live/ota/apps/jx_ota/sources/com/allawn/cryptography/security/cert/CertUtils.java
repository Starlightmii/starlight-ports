package com.allawn.cryptography.security.cert;

import android.content.Context;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public class CertUtils {
    private static final String CERTIFICATE_TYPE = "X.509";
    private static final String DEVICE_CA_FILE = "crypto_android_sdk/oplus_prod_cert_chain/OPlus_Device_CA_E1.pem";
    private static final String ROOT_CA_FILE = "crypto_android_sdk/oplus_prod_cert_chain/OPlus_Global_Root_CA_E1.pem";
    private static final String SERVICE_CA_FILE = "crypto_android_sdk/oplus_prod_cert_chain/OPlus_Service_CA_E1.pem";

    public static X509Certificate getDeviceCA(Context context) throws CertificateException {
        return readCA(context, DEVICE_CA_FILE);
    }

    public static X509Certificate getRootCA(Context context) throws CertificateException {
        return readCA(context, ROOT_CA_FILE);
    }

    public static X509Certificate getServiceCA(Context context) throws CertificateException {
        return readCA(context, SERVICE_CA_FILE);
    }

    private static X509Certificate readCA(Context context, String str) throws CertificateException {
        if (context == null) {
            throw new NullPointerException("the context parameter must be non-null");
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                X509Certificate certificate = readCertificate(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return certificate;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            throw new CertificateException("Read CA error. " + e3);
        }
    }

    public static X509Certificate readCertificate(byte[] bArr) throws IOException, CertificateException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        X509Certificate certificate = readCertificate(byteArrayInputStream);
        byteArrayInputStream.close();
        return certificate;
    }

    public static X509Certificate readCertificate(InputStream inputStream) throws CertificateException {
        return (X509Certificate) CertificateFactory.getInstance(CERTIFICATE_TYPE).generateCertificate(inputStream);
    }
}
