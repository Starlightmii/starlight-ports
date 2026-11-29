package com.cos.sweetextras;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import org.json.JSONObject;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
public final class KeyboxValidator {
    private static final String GOOGLE_ROOT_URL = "https://android.googleapis.com/attestation/root";
    private static final String GOOGLE_STATUS_URL = "https://android.googleapis.com/attestation/status?encrypted=0&_=";
    private static final Set KNOWN_GOOGLE_ROOT_SHA256 = new HashSet(Arrays.asList("7a6b235837690f748d85595606f873732c2f1b0d84e90218e5e62003d9c56072", "3b12352c4e31e4107b79396d544f05d0217104e23920b9f9f38b4ef7be96e5d0", "9d41490a3241975257254e3c5f83e6372094127a57b249f039c70e5e4e2a7992", "f88e3044f5c79e92b494245a7308d45d05a7d755269254c38108295149129f1a"));

    public static String sanitizeXml(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != 65279 && cCharAt != 8203 && cCharAt != 8204 && cCharAt != 8205 && cCharAt != 8288 && cCharAt != 173) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(string.length());
        while (i < string.length()) {
            int iIndexOf = string.indexOf("<!--", i);
            if (iIndexOf < 0) {
                sb2.append((CharSequence) string, i, string.length());
                break;
            }
            sb2.append((CharSequence) string, i, iIndexOf);
            int iIndexOf2 = string.indexOf("-->", iIndexOf + 4);
            if (iIndexOf2 < 0) {
                break;
            }
            i = iIndexOf2 + 3;
        }
        return sb2.toString().trim();
    }

    public static c parseAndValidate(String str) {
        Date date;
        c cVar = new c();
        cVar.d = new ArrayList();
        cVar.e = "";
        cVar.j = new ArrayList();
        cVar.k = new ArrayList();
        cVar.l = "";
        String strSanitizeXml = sanitizeXml(str);
        cVar.c = strSanitizeXml;
        if (strSanitizeXml.isEmpty()) {
            cVar.b = "Empty keybox XML";
            return cVar;
        }
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(false);
            try {
                documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
                documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            } catch (Throwable unused) {
            }
            NodeList elementsByTagName = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new ByteArrayInputStream(strSanitizeXml.getBytes(StandardCharsets.UTF_8))).getElementsByTagName("Key");
            if (elementsByTagName.getLength() == 0) {
                cVar.b = "No <Key> entries found in XML";
            } else {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                Date date2 = new Date();
                boolean z = true;
                for (int i = 0; i < elementsByTagName.getLength(); i++) {
                    Element element = (Element) elementsByTagName.item(i);
                    String str2 = element.getAttribute("algorithm").trim().toLowerCase(Locale.ROOT).contains("rsa") ? "RSA" : "EC";
                    NodeList elementsByTagName2 = element.getElementsByTagName("PrivateKey");
                    if (elementsByTagName2.getLength() == 0) {
                        cVar.b = "Missing <PrivateKey> in " + str2 + " entry";
                    } else if (parsePrivateKey(elementsByTagName2.item(0).getTextContent(), str2) == null) {
                        cVar.b = "Invalid " + str2 + " private key PEM";
                    } else {
                        NodeList elementsByTagName3 = element.getElementsByTagName("Certificate");
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < elementsByTagName3.getLength(); i2++) {
                            byte[] bArrDecodePem = decodePem(elementsByTagName3.item(i2).getTextContent());
                            if (bArrDecodePem.length > 0) {
                                arrayList.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrDecodePem)));
                            }
                        }
                        if (arrayList.isEmpty()) {
                            cVar.b = "No certificates in " + str2 + " entry";
                        } else {
                            if (!cVar.d.contains(str2)) {
                                cVar.d.add(str2);
                            }
                            if (cVar.e.isEmpty()) {
                                cVar.e = ((X509Certificate) arrayList.get(0)).getSubjectX500Principal().getName();
                            }
                            int i3 = 0;
                            while (i3 < arrayList.size()) {
                                X509Certificate x509Certificate = (X509Certificate) arrayList.get(i3);
                                Date notAfter = x509Certificate.getNotAfter();
                                if (notAfter != null && ((date = cVar.f) == null || notAfter.before(date))) {
                                    cVar.f = notAfter;
                                }
                                if (notAfter != null && notAfter.before(date2)) {
                                    cVar.g = true;
                                }
                                BigInteger serialNumber = x509Certificate.getSerialNumber();
                                if (serialNumber != null) {
                                    String lowerCase = serialNumber.toString(16).toLowerCase(Locale.ROOT);
                                    String string = serialNumber.toString(10);
                                    if (!cVar.j.contains(lowerCase)) {
                                        cVar.j.add(lowerCase);
                                    }
                                    if (!cVar.k.contains(string)) {
                                        cVar.k.add(string);
                                    }
                                }
                                i3++;
                                if (i3 < arrayList.size()) {
                                    try {
                                        x509Certificate.verify(((X509Certificate) arrayList.get(i3)).getPublicKey());
                                    } catch (Throwable unused2) {
                                        z = false;
                                    }
                                }
                            }
                            X509Certificate x509Certificate2 = (X509Certificate) arrayList.get(arrayList.size() - 1);
                            String strSha256Hex = sha256Hex(x509Certificate2.getEncoded());
                            if (cVar.l.isEmpty()) {
                                cVar.l = strSha256Hex;
                            }
                            String lowerCase2 = x509Certificate2.getSubjectX500Principal().getName().toLowerCase(Locale.ROOT);
                            if (KNOWN_GOOGLE_ROOT_SHA256.contains(strSha256Hex) || lowerCase2.contains("o=google") || lowerCase2.contains("cn=android keystore") || lowerCase2.contains("serialnumber=f92009e853b6b045")) {
                                cVar.i = true;
                            }
                        }
                    }
                }
                if (cVar.d.isEmpty()) {
                    cVar.b = "No usable EC/RSA key entries parsed";
                } else {
                    cVar.h = z;
                    cVar.a = true;
                }
            }
            return cVar;
        } catch (Throwable th) {
            cVar.b = th.getClass().getSimpleName() + ": " + th.getMessage();
            return cVar;
        }
    }

    public static b checkGoogleStatus(c cVar) {
        String str;
        b bVar = new b();
        if (cVar == null || !cVar.a) {
            bVar.d = "Keybox invalid; cannot check status";
            return bVar;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(httpGet(GOOGLE_STATUS_URL + System.nanoTime(), 10000)).optJSONObject("entries");
            if (jSONObjectOptJSONObject == null) {
                bVar.d = "Unexpected Google status response";
                return bVar;
            }
            bVar.a = true;
            ArrayList arrayList = cVar.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    str = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                String str2 = (String) obj;
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2);
                if (jSONObjectOptJSONObject2 == null && str2.length() % 2 == 1) {
                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("0" + str2);
                }
                if (jSONObjectOptJSONObject2 != null) {
                    str = jSONObjectOptJSONObject2.optString("status", "REVOKED") + " (" + jSONObjectOptJSONObject2.optString("reason", "unknown") + ") [" + str2 + "]";
                    break;
                }
            }
            if (str == null) {
                ArrayList arrayList2 = cVar.k;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject((String) obj2);
                    if (jSONObjectOptJSONObject3 != null) {
                        str = jSONObjectOptJSONObject3.optString("status", "REVOKED") + " (" + jSONObjectOptJSONObject3.optString("reason", "unknown") + ")";
                        break;
                    }
                }
            }
            try {
                String strHttpGet = httpGet(GOOGLE_ROOT_URL, 8000);
                if (strHttpGet != null && strHttpGet.contains("BEGIN CERTIFICATE")) {
                    CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                    for (String str3 : strHttpGet.split("-----END CERTIFICATE-----")) {
                        int iIndexOf = str3.indexOf("-----BEGIN CERTIFICATE-----");
                        if (iIndexOf >= 0) {
                            byte[] bArrDecodePem = decodePem(str3.substring(iIndexOf));
                            if (bArrDecodePem.length > 0) {
                                if (cVar.l.equalsIgnoreCase(sha256Hex(((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrDecodePem))).getEncoded()))) {
                                    bVar.c = true;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            if (str != null) {
                bVar.b = true;
                bVar.d = "Revoked · " + str;
            } else {
                bVar.d = "Not Revoked · " + ((bVar.c || cVar.i) ? "Google Root" : "Custom Root") + " · " + (cVar.h ? "Chain Valid" : "Chain Mismatch") + " · " + (cVar.g ? "Expired" : "Valid");
            }
            return bVar;
        } catch (Throwable th) {
            bVar.d = "Check failed: " + th.getMessage();
            return bVar;
        }
    }

    public static String httpGet(String str, int i) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("User-Agent", "CosSweetExtras/1.1");
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode < 200 || responseCode >= 300) {
            throw new IllegalStateException("HTTP " + responseCode);
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[4096];
                    int i2 = 0;
                    while (true) {
                        int i3 = bufferedReader.read(cArr);
                        if (i3 <= 0 || (i2 = i2 + i3) > 2097152) {
                            break;
                            break;
                        }
                        sb.append(cArr, 0, i3);
                    }
                    String string = sb.toString();
                    bufferedReader.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    httpURLConnection.disconnect();
                    return string;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Throwable th5) {
            httpURLConnection.disconnect();
            throw th5;
        }
    }

    private static byte[] decodePem(String str) {
        if (str == null) {
            return new byte[0];
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split("\\r?\\n")) {
            String strTrim = str2.trim();
            if (!strTrim.isEmpty() && !strTrim.startsWith("-----")) {
                sb.append(strTrim);
            }
        }
        return sb.length() == 0 ? new byte[0] : Base64.getDecoder().decode(sb.toString());
    }

    private static PrivateKey parsePrivateKey(String str, String str2) throws NoSuchAlgorithmException {
        boolean z = false;
        boolean z2 = str != null && str.contains("EC PRIVATE KEY");
        if (str != null && str.contains("RSA PRIVATE KEY")) {
            z = true;
        }
        byte[] bArrDecodePem = decodePem(str);
        if (bArrDecodePem.length == 0) {
            return null;
        }
        KeyFactory keyFactory = KeyFactory.getInstance(str2);
        if (!z2 && !z) {
            try {
                return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecodePem));
            } catch (Exception unused) {
            }
        }
        if ("EC".equals(str2)) {
            return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(wrapSec1EcInPkcs8(bArrDecodePem)));
        }
        return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(wrapPkcs1RsaInPkcs8(bArrDecodePem)));
    }

    private static byte[] derLen(int i) {
        if (i < 128) {
            return new byte[]{(byte) i};
        }
        if (i < 256) {
            return new byte[]{-127, (byte) i};
        }
        return new byte[]{-126, (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    private static byte[] derSeq(byte[]... bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (byte[] bArr2 : bArr) {
            byteArrayOutputStream.write(bArr2, 0, bArr2.length);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byteArrayOutputStream2.write(48);
        byte[] bArrDerLen = derLen(byteArray.length);
        byteArrayOutputStream2.write(bArrDerLen, 0, bArrDerLen.length);
        byteArrayOutputStream2.write(byteArray, 0, byteArray.length);
        return byteArrayOutputStream2.toByteArray();
    }

    private static byte[] derOctet(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(4);
        byte[] bArrDerLen = derLen(bArr.length);
        byteArrayOutputStream.write(bArrDerLen, 0, bArrDerLen.length);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] wrapSec1EcInPkcs8(byte[] bArr) {
        return derSeq(new byte[]{2, 1, 0}, new byte[]{48, 19, 6, 7, 42, -122, 72, -50, 61, 2, 1, 6, 8, 42, -122, 72, -50, 61, 3, 1, 7}, derOctet(bArr));
    }

    private static byte[] wrapPkcs1RsaInPkcs8(byte[] bArr) {
        return derSeq(new byte[]{2, 1, 0}, new byte[]{48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 1, 5, 0}, derOctet(bArr));
    }

    private static String sha256Hex(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
        for (byte b : bArrDigest) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }
}
