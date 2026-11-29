package com.oplus.ota.downloader.util;

import android.content.Context;
import android.os.SystemProperties;
import android.security.keystore.KeyGenParameterSpec;
import com.allawn.cryptography.security.attestation.AttestationManager;
import com.allawn.cryptography.security.attestation.AttestationParameters;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.allawn.cryptography.util.KeyUtil;
import com.android.id.impl.IdProviderImpl;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.msp.okipc.Constants;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o8.d;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static volatile b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7976b;

    public static void a(HttpURLConnection httpURLConnection, Context context, String str, int i9) {
        String strJ;
        String strC;
        try {
            String strM = m(k(context));
            String strValueOf = String.valueOf(p(context));
            String path = new URI(str).getPath();
            String query = new URI(str).getQuery();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(path);
            sb2.append(query != null ? "?".concat(query) : "");
            sd.a aVar = new sd.a(strM, strValueOf, sb2.toString().replaceFirst("/", "").replace("=", ":"));
            b bVarL = l(i9);
            if (i9 == 2) {
                strJ = bVarL.o();
                strC = d(aVar);
            } else {
                if (i9 != 1) {
                    s4.a.h("SignVerifyUtils", "not attestation download type:" + i9);
                    return;
                }
                strJ = bVarL.j();
                strC = c(aVar);
            }
            httpURLConnection.addRequestProperty(Constants.ID, strM);
            httpURLConnection.addRequestProperty("ts", strValueOf);
            httpURLConnection.addRequestProperty("ac", strJ);
            httpURLConnection.addRequestProperty("as", strC);
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "generate attestation header exception:" + e3.getMessage());
        }
    }

    public static void b(HttpURLConnection httpURLConnection, lc.a aVar, Context context) {
        if (aVar == null) {
            s4.a.k("SignVerifyUtils", "config header param not initialize");
            return;
        }
        httpURLConnection.addRequestProperty("language", aVar.f11442a);
        httpURLConnection.addRequestProperty("androidVersion", aVar.f11443b);
        httpURLConnection.addRequestProperty("colorOSVersion", aVar.c);
        httpURLConnection.addRequestProperty("otaVersion", aVar.d);
        httpURLConnection.addRequestProperty("model", aVar.f11444e);
        httpURLConnection.addRequestProperty("mode", String.valueOf(aVar.f11445f));
        httpURLConnection.addRequestProperty("nvCarrier", aVar.f11446g);
        httpURLConnection.addRequestProperty(RequestData.TYPE_BRAND, aVar.f11447h);
        httpURLConnection.addRequestProperty("osType", aVar.f11448i);
        httpURLConnection.addRequestProperty("operator", aVar.f11449j);
        httpURLConnection.addRequestProperty("prjNum", aVar.f11450k);
        httpURLConnection.addRequestProperty(Constants.ID, aVar.f11451l);
        httpURLConnection.addRequestProperty("ts", String.valueOf(p(context)));
    }

    public static String c(sd.a aVar) {
        try {
            String strD = aVar.d();
            s4.a.h("SignVerifyUtils", "ecdsaSign sign data:" + strD);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            PrivateKey privateKey = (PrivateKey) keyStore.getKey("intelligent-brain", null);
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initSign(privateKey);
            signature.update(strD.getBytes());
            return Base64.getEncoder().encodeToString(signature.sign());
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "ecdsaSign exception:" + e3.getMessage());
            return "";
        }
    }

    public static String d(sd.a aVar) {
        try {
            String strD = aVar.d();
            s4.a.h("SignVerifyUtils", "ecdsaSignPki sign data:" + strD);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            PrivateKey privateKey = (PrivateKey) keyStore.getKey("ota_pki_attest", null);
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initSign(privateKey);
            signature.update(strD.getBytes());
            return Base64.getEncoder().encodeToString(signature.sign());
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "ecdsaSignPki exception:" + e3.getMessage());
            return "";
        }
    }

    public static String e() {
        try {
            s4.a.k("SignVerifyUtils", "First attempt generate Google Attestation key");
            return f(true);
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "First attempt failed, retrying with device properties attestation disabled: " + e3.getMessage());
            try {
                return f(false);
            } catch (Exception e10) {
                s4.a.k("SignVerifyUtils", "Retry failed: " + e10.getMessage());
                return "";
            }
        }
    }

    public static String f(boolean z10) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(KeyUtil.EC, "AndroidKeyStore");
        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("intelligent-brain", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256", "SHA-384", "SHA-512").setUserAuthenticationValidityDurationSeconds(300).setAttestationChallenge("intelligent-brain".getBytes(StandardCharsets.UTF_8)).setDevicePropertiesAttestationIncluded(z10).build());
        keyPairGenerator.generateKeyPair();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Certificate[] certificateChain = keyStore.getCertificateChain("intelligent-brain");
        StringBuilder sb2 = new StringBuilder();
        for (Certificate certificate : certificateChain) {
            sb2.append("-----BEGIN CERTIFICATE-----\n");
            sb2.append(Base64.getEncoder().encodeToString(certificate.getEncoded()) + "\n");
            sb2.append("-----END CERTIFICATE-----\n");
        }
        return Base64.getEncoder().encodeToString(sb2.toString().getBytes("UTF-8"));
    }

    public static String g() {
        try {
            s4.a.h("SignVerifyUtils", "generate OPLUS PKI attestation");
            AttestationParameters attestationParametersBuild = new AttestationParameters.Builder().setApplicationKeyAlgorithm(AttestationProperties.ApplicationKeyAlgorithmEnum.P_256).setApplicationKeyAlias("ota_pki_attest").setSigningKeyAlias(0).setIdAttestationIncluded(true).build();
            AttestationManager attestationManager = new AttestationManager();
            attestationManager.generateX509(attestationParametersBuild);
            X509Certificate attestCertificate = attestationManager.getAttestCertificate();
            X509Certificate signingCertEntity = attestationManager.getSigningCertEntity();
            if (attestCertificate != null && signingCertEntity != null) {
                return Base64.getEncoder().encodeToString(("-----BEGIN CERTIFICATE-----\n" + Base64.getEncoder().encodeToString(attestCertificate.getEncoded()) + "\n-----END CERTIFICATE-----\n-----BEGIN CERTIFICATE-----\n" + Base64.getEncoder().encodeToString(signingCertEntity.getEncoded()) + "\n-----END CERTIFICATE-----\n").getBytes("UTF-8"));
            }
            s4.a.k("SignVerifyUtils", "generate OPLUS PKI attestation failed, cert is null");
            return "";
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "generateOplusPkiAttestation exception:" + e3.getMessage());
            return "";
        }
    }

    public static Certificate[] h(String str) {
        String str2 = new String(Base64.getDecoder().decode(str));
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList();
            Matcher matcher = Pattern.compile("-----BEGIN CERTIFICATE-----[^-]*-----END CERTIFICATE-----").matcher(str2);
            while (matcher.find()) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(matcher.group().getBytes(StandardCharsets.UTF_8));
                arrayList.add((X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream));
                byteArrayInputStream.close();
            }
            return (Certificate[]) arrayList.toArray(new Certificate[arrayList.size()]);
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "getCertificates exception:" + e3.getMessage());
            return null;
        }
    }

    public static int i(Context context) {
        if (context == null) {
            s4.a.k("SignVerifyUtils", "getGkaReqDownloadType and the context is null, return gakReqSpValue 0");
            return 0;
        }
        int i9 = context.getSharedPreferences("state_info", 0).getInt("gka_req_download", 0);
        s4.a.k("SignVerifyUtils", "getGkaReqDownloadType and the gakReqSpValue is: " + i9);
        return i9;
    }

    public static String k(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return new IdProviderImpl().getOpenid(context, OpenIDHelper.GUID);
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "getGuid exception:" + e3.getMessage());
            return "";
        }
    }

    public static b l(int i9) {
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        b bVar = new b();
                        if (i9 == 2) {
                            bVar.f7976b = g();
                        } else if (i9 == 1) {
                            bVar.f7975a = e();
                        }
                        c = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static String m(String str) {
        if (str == null) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b4 : bArrDigest) {
                sb2.append(String.format("%02x", Integer.valueOf(b4 & 255)));
            }
            return sb2.toString();
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "getMD5 exception:" + e3.getMessage());
            return "";
        }
    }

    public static String n() {
        return Base64.getEncoder().encodeToString(SystemProperties.get("ro.vendor.oplus.market.name", "").getBytes(StandardCharsets.UTF_8));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static long p(Context context) throws Throwable {
        Exception e3;
        HttpURLConnection httpURLConnection;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (context == null) {
            return jCurrentTimeMillis;
        }
        String strConcat = d.d(context.getContentResolver(), "com.oplus.ota.component_update_url").concat("/ts");
        ?? r6 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(strConcat).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(2000);
                    httpURLConnection.setRequestMethod("GET");
                    if (200 == httpURLConnection.getResponseCode()) {
                        try {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                                StringBuilder sb2 = new StringBuilder();
                                while (true) {
                                    int i9 = inputStream.read(bArr);
                                    if (i9 <= 0) {
                                        break;
                                    }
                                    sb2.append(new String(bArr, 0, i9));
                                }
                                String string = sb2.toString();
                                s4.a.h("SignVerifyUtils", "get data form server:" + string);
                                if (!string.isEmpty()) {
                                    jCurrentTimeMillis = Long.parseLong(string);
                                }
                                inputStream.close();
                            } catch (Throwable th) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e10) {
                            s4.a.k("SignVerifyUtils", "getInputStream exception:" + e10.getMessage());
                        }
                    }
                } catch (Exception e11) {
                    e3 = e11;
                    s4.a.k("SignVerifyUtils", "getTimestampFromServer exception:" + e3.getMessage());
                    if (httpURLConnection != null) {
                    }
                    return jCurrentTimeMillis;
                }
            } catch (Throwable th3) {
                th = th3;
                r6 = strConcat;
                if (r6 != 0) {
                    r6.disconnect();
                }
                throw th;
            }
        } catch (Exception e12) {
            e3 = e12;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            if (r6 != 0) {
                r6.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
        return jCurrentTimeMillis;
    }

    public final String j() {
        String str = this.f7975a;
        Certificate[] certificateArrH = (str == null || str.isEmpty()) ? null : h(this.f7975a);
        if (certificateArrH != null) {
            try {
                for (Certificate certificate : certificateArrH) {
                    ((X509Certificate) certificate).checkValidity();
                }
                s4.a.h("SignVerifyUtils", "cert is Valid");
                return this.f7975a;
            } catch (Exception e3) {
                s4.a.k("SignVerifyUtils", "cert is inValid:" + e3.getMessage());
            }
        }
        String strE = e();
        this.f7975a = strE;
        return strE;
    }

    public final synchronized String o() {
        String str = this.f7976b;
        Certificate[] certificateArrH = (str == null || str.isEmpty()) ? null : h(this.f7976b);
        if (certificateArrH != null) {
            try {
                for (Certificate certificate : certificateArrH) {
                    ((X509Certificate) certificate).checkValidity();
                }
                s4.a.h("SignVerifyUtils", "oplus pki cert is valid");
                return this.f7976b;
            } catch (Exception e3) {
                s4.a.k("SignVerifyUtils", "oplus pki cert is invalid:" + e3.getMessage());
            }
        }
        String strG = g();
        this.f7976b = strG;
        return strG;
    }
}
