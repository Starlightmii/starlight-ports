package k;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TreeMap;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static volatile String a = null;
    public static volatile long b = -1;
    public static volatile c c;

    public static File p() {
        File file = new File("/data/misc/oplus_hal/keybox.xml");
        if (file.isFile() && file.canRead()) {
            return file;
        }
        File file2 = new File("/system/etc/security/cos_attest.xml");
        if (file2.isFile() && file2.canRead()) {
            return file2;
        }
        return null;
    }

    public static c j() {
        File fileP = p();
        if (fileP == null) {
            return null;
        }
        String absolutePath = fileP.getAbsolutePath();
        long jLastModified = fileP.lastModified();
        c cVar = c;
        if (cVar != null && absolutePath.equals(a) && jLastModified == b) {
            return cVar;
        }
        synchronized (d.class) {
            try {
                c cVar2 = c;
                if (cVar2 != null && absolutePath.equals(a) && jLastModified == b) {
                    return cVar2;
                }
                c cVarL = l(fileP);
                c = null;
                a = absolutePath;
                b = jLastModified;
                c = cVarL;
                return cVarL;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0348  */
    /* JADX WARN: Code duplicated, block: B:110:0x034e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0359  */
    /* JADX WARN: Code duplicated, block: B:117:0x036d A[LOOP:3: B:115:0x036a->B:117:0x036d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x03a3 A[LOOP:4: B:119:0x03a1->B:120:0x03a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:125:0x03de  */
    /* JADX WARN: Code duplicated, block: B:127:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:132:0x0413  */
    /* JADX WARN: Code duplicated, block: B:136:0x041b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0440  */
    /* JADX WARN: Code duplicated, block: B:143:0x0444  */
    /* JADX WARN: Code duplicated, block: B:145:0x044c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0458 A[Catch: all -> 0x04d6, TryCatch #8 {all -> 0x04d6, blocks: (B:146:0x0452, B:148:0x0458, B:152:0x0463, B:153:0x046b, B:158:0x0478), top: B:338:0x0452 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x045d  */
    /* JADX WARN: Code duplicated, block: B:183:0x04df  */
    /* JADX WARN: Code duplicated, block: B:186:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:191:0x0515 A[Catch: all -> 0x0562, TryCatch #1 {all -> 0x0562, blocks: (B:189:0x04f8, B:191:0x0515, B:195:0x0524), top: B:324:0x04f8 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x051d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:212:0x056b  */
    /* JADX WARN: Code duplicated, block: B:213:0x056e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0575  */
    /* JADX WARN: Code duplicated, block: B:218:0x0585  */
    /* JADX WARN: Code duplicated, block: B:219:0x0587  */
    /* JADX WARN: Code duplicated, block: B:222:0x05af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:230:0x05f0 A[Catch: all -> 0x05f3, TRY_LEAVE, TryCatch #6 {all -> 0x05f3, blocks: (B:228:0x05e8, B:230:0x05f0), top: B:334:0x05e8 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x05f3 A[PHI: r9
      0x05f3: PHI (r9v15 java.lang.String) = (r9v14 java.lang.String), (r9v19 java.lang.String), (r9v19 java.lang.String) binds: [B:233:0x05f5, B:318:0x05f3, B:229:0x05ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:236:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:240:0x0611  */
    /* JADX WARN: Code duplicated, block: B:245:0x0621  */
    /* JADX WARN: Code duplicated, block: B:269:0x0660  */
    /* JADX WARN: Code duplicated, block: B:272:0x0667  */
    /* JADX WARN: Code duplicated, block: B:274:0x066c  */
    /* JADX WARN: Code duplicated, block: B:278:0x06f6 A[LOOP:9: B:276:0x06f0->B:278:0x06f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:98:0x0325  */
    public static Certificate[] o(Certificate[] certificateArr, c cVar) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, CertificateEncodingException {
        b bVar;
        byte[] bArrG;
        String str;
        int i;
        String str2;
        int i2;
        X509Certificate x509Certificate;
        PrivateKey privateKey;
        ArrayList arrayList;
        String str3;
        ArrayList arrayList2;
        byte[] bArr;
        byte[] bArr2;
        ArrayList arrayList3;
        String str4;
        int i3;
        byte[] bArrC;
        X509Certificate x509Certificate2;
        String str5;
        int i4;
        String str6;
        int i5;
        int i6;
        int iIntValue;
        int i7;
        ArrayList arrayList4;
        byte[] bArrC2;
        int i8;
        TreeMap treeMap;
        ArrayList arrayListA;
        int size;
        int i9;
        byte[] bArrB;
        a aVar;
        byte[] bArrDigest;
        byte[] bArr3;
        byte[] bArr4;
        String str7;
        byte[] bArr5;
        byte[] bArrDigest2;
        byte[] bytes;
        ArrayList arrayList5;
        String str8;
        String str9;
        int i10;
        int i11;
        byte[] bArrG2;
        String strReplace;
        int i12;
        int i13;
        Object obj;
        String str10;
        byte[] encoded;
        byte[] extensionValue;
        a aVarD;
        ArrayList arrayListA2;
        ArrayList arrayListA3;
        int i14;
        byte[] bArrB2;
        byte[] bArrB3;
        int iIntValue2;
        if (certificateArr.length != 0) {
            Certificate certificate = certificateArr[0];
            if (certificate instanceof X509Certificate) {
                X509Certificate x509Certificate3 = (X509Certificate) certificate;
                String str11 = "1.3.6.1.4.1.11129.2.1.17";
                if (x509Certificate3.getExtensionValue("1.3.6.1.4.1.11129.2.1.17") != null) {
                    String algorithm = x509Certificate3.getPublicKey().getAlgorithm();
                    if (algorithm != null) {
                        String upperCase = algorithm.toUpperCase(Locale.ROOT);
                        if (upperCase.contains("EC")) {
                            upperCase = "EC";
                        } else if (upperCase.contains("RSA")) {
                            upperCase = "RSA";
                        }
                        bVar = (b) cVar.a.get(upperCase);
                        if (bVar == null) {
                            bVar = cVar.b;
                        }
                    } else {
                        bVar = cVar.b;
                    }
                    if (bVar != null) {
                        PrivateKey privateKey2 = bVar.b;
                        ArrayList arrayList6 = bVar.c;
                        if (!arrayList6.isEmpty()) {
                            X509Certificate x509Certificate4 = (X509Certificate) arrayList6.get(0);
                            if (privateKey2.getAlgorithm().toUpperCase(Locale.ROOT).contains("EC")) {
                                bArrG = g(Arrays.asList(f("1.2.840.10045.4.3.2")));
                                str = "SHA256withECDSA";
                            } else {
                                bArrG = g(Arrays.asList(f("1.2.840.113549.1.1.11"), new byte[]{5, 0}));
                                str = "SHA256withRSA";
                            }
                            ArrayList arrayListA4 = a.d(0, x509Certificate3.getEncoded()).a();
                            if (arrayListA4.isEmpty()) {
                                throw new IllegalArgumentException("Invalid X.509 certificate");
                            }
                            ArrayList arrayListA5 = ((a) arrayListA4.get(0)).a();
                            if (arrayListA5.size() < 6) {
                                throw new IllegalArgumentException("Invalid TBSCertificate");
                            }
                            ArrayList arrayList7 = new ArrayList();
                            a aVar2 = (a) arrayListA5.get(0);
                            int i15 = 1;
                            if (aVar2.e == 2 && aVar2.f == 0) {
                                arrayList7.add(aVar2.c());
                                i = 1;
                            } else {
                                arrayList7.add(c(0, d(2L)));
                                i = 0;
                            }
                            byte[] bArr6 = new byte[16];
                            new SecureRandom().nextBytes(bArr6);
                            byte b2 = (byte) (bArr6[0] & 127);
                            bArr6[0] = b2;
                            if (b2 == 0) {
                                bArr6[0] = 1;
                            }
                            arrayList7.add(h(new byte[]{2}, bArr6));
                            arrayList7.add(bArrG);
                            arrayList7.add(x509Certificate4.getSubjectX500Principal().getEncoded());
                            int i16 = i + 4;
                            Date notBefore = x509Certificate4.getNotBefore();
                            int i17 = 6;
                            Date date = new Date();
                            if (date.after(notBefore) && date.before(x509Certificate4.getNotAfter())) {
                                str2 = str;
                                notBefore = new Date(date.getTime() - 60000);
                                if (notBefore.before(x509Certificate4.getNotBefore())) {
                                    notBefore = x509Certificate4.getNotBefore();
                                }
                            } else {
                                str2 = str;
                            }
                            arrayList7.add(g(Arrays.asList(i(notBefore), i(x509Certificate4.getNotAfter()))));
                            int i18 = i + 5;
                            arrayList7.add(((a) arrayListA5.get(i16)).c());
                            int i19 = i + 6;
                            arrayList7.add(((a) arrayListA5.get(i18)).c());
                            byte[] extensionValue2 = x509Certificate4.getExtensionValue("2.5.29.14");
                            byte[] bArrB4 = extensionValue2 != null ? a.d(0, a.d(0, extensionValue2).b()).b() : null;
                            if (bArrB4 == null || bArrB4.length == 0) {
                                byte[] bArrB5 = ((a) a.d(0, x509Certificate4.getPublicKey().getEncoded()).a().get(1)).b();
                                bArrB4 = MessageDigest.getInstance("SHA-1").digest(Arrays.copyOfRange(bArrB5, 1, bArrB5.length));
                            }
                            byte[] bArrG3 = g(Arrays.asList(h(new byte[]{-128}, bArrB4)));
                            boolean z = false;
                            while (i19 < arrayListA5.size()) {
                                int i20 = i19 + 1;
                                a aVar3 = (a) arrayListA5.get(i19);
                                int i21 = i15;
                                if (aVar3.e != 2 || aVar3.f != 3) {
                                    i2 = i17;
                                    x509Certificate = x509Certificate4;
                                    privateKey = privateKey2;
                                    arrayList = arrayListA5;
                                    str3 = str11;
                                    arrayList2 = arrayList6;
                                    bArr = bArrG;
                                    bArr2 = bArrG3;
                                    arrayList3 = arrayList7;
                                    str4 = str2;
                                    i3 = i20;
                                    arrayList3.add(aVar3.c());
                                } else {
                                    ArrayList arrayListA6 = aVar3.a();
                                    if (arrayListA6.isEmpty()) {
                                        bArrC = aVar3.c();
                                        i2 = i17;
                                        x509Certificate = x509Certificate4;
                                        privateKey = privateKey2;
                                        arrayList = arrayListA5;
                                        str3 = str11;
                                        arrayList2 = arrayList6;
                                        bArr = bArrG;
                                        bArr2 = bArrG3;
                                        arrayList3 = arrayList7;
                                        str4 = str2;
                                        i3 = i20;
                                    } else {
                                        ArrayList arrayListA7 = ((a) arrayListA6.get(0)).a();
                                        ArrayList arrayList8 = new ArrayList();
                                        int size2 = arrayListA7.size();
                                        int i22 = 0;
                                        boolean z2 = false;
                                        while (i22 < size2) {
                                            Object obj2 = arrayListA7.get(i22);
                                            i22++;
                                            a aVar4 = (a) obj2;
                                            arrayListA7 = arrayListA7;
                                            ArrayList arrayListA8 = aVar4.a();
                                            arrayListA5 = arrayListA5;
                                            bArrG3 = bArrG3;
                                            if (arrayListA8.size() < 2) {
                                                arrayList8.add(aVar4.c());
                                            } else {
                                                String strA = a(((a) arrayListA8.get(0)).b());
                                                if (str11.equals(strA)) {
                                                    int size3 = arrayListA8.size() - 1;
                                                    str5 = str11;
                                                    byte[] bArrB6 = ((a) arrayListA8.get(size3)).b();
                                                    ArrayList arrayListA9 = a.d(0, bArrB6).a();
                                                    i4 = i22;
                                                    if (arrayListA9.size() < 8) {
                                                        x509Certificate2 = x509Certificate4;
                                                        arrayList7 = arrayList7;
                                                        str6 = str2;
                                                        i5 = i20;
                                                        bArrG2 = bArrB6;
                                                        i6 = i17;
                                                    } else {
                                                        byte[] bArrB7 = ((a) arrayListA9.get(0)).b();
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (bArrB7 == null || bArrB7.length == 0) {
                                                                            str6 = str2;
                                                                        } else {
                                                                            str6 = str2;
                                                                            if (bArrB7.length <= 4) {
                                                                                iIntValue = new BigInteger(bArrB7).intValue();
                                                                            }
                                                                            if (x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30") != null) {
                                                                                i7 = i21;
                                                                            } else {
                                                                                i7 = 0;
                                                                            }
                                                                            if (i7 != 0 && iIntValue < 200) {
                                                                                iIntValue = 300;
                                                                            }
                                                                            arrayList4 = new ArrayList(arrayListA9.size());
                                                                            arrayList4.add(d(iIntValue));
                                                                            arrayList4.add(((a) arrayListA9.get(i21)).c());
                                                                            if (i7 != 0) {
                                                                                bArrB3 = ((a) arrayListA9.get(2)).b();
                                                                                if (bArrB3 != null || bArrB3.length == 0) {
                                                                                    i5 = i20;
                                                                                } else {
                                                                                    i5 = i20;
                                                                                    if (bArrB3.length <= 4) {
                                                                                        iIntValue2 = new BigInteger(bArrB3).intValue();
                                                                                    }
                                                                                    if (iIntValue2 < 200) {
                                                                                        bArrC2 = d(300L);
                                                                                    }
                                                                                    arrayList4.add(bArrC2);
                                                                                    for (i8 = 3; i8 < 7; i8++) {
                                                                                        arrayList4.add(((a) arrayListA9.get(i8)).c());
                                                                                    }
                                                                                    a aVar5 = (a) arrayListA9.get(7);
                                                                                    treeMap = new TreeMap();
                                                                                    arrayListA = aVar5.a();
                                                                                    size = arrayListA.size();
                                                                                    i9 = 0;
                                                                                    while (i9 < size) {
                                                                                        Object obj3 = arrayListA.get(i9);
                                                                                        int i23 = i9 + 1;
                                                                                        a aVar6 = (a) obj3;
                                                                                        treeMap.put(Integer.valueOf(aVar6.f), aVar6.c());
                                                                                        arrayListA = arrayListA;
                                                                                        i9 = i23;
                                                                                    }
                                                                                    if (treeMap.containsKey(704)) {
                                                                                        aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                        arrayListA2 = aVarD.a();
                                                                                        if (arrayListA2.isEmpty()) {
                                                                                            aVar = aVarD;
                                                                                            bArrB = null;
                                                                                        } else {
                                                                                            arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                            aVar = aVarD;
                                                                                            arrayList7 = arrayList7;
                                                                                            if (arrayListA3.size() >= 1 || ((a) arrayListA3.get(0)).e != 0) {
                                                                                                i14 = 4;
                                                                                            } else {
                                                                                                i14 = 4;
                                                                                                bArrB2 = ((a) arrayListA3.get(0)).f == 4 ? ((a) arrayListA3.get(0)).b() : null;
                                                                                                if (arrayListA3.size() >= i14 || ((a) arrayListA3.get(3)).e != 0) {
                                                                                                    bArrDigest = bArrB2;
                                                                                                } else {
                                                                                                    bArrDigest = bArrB2;
                                                                                                    if (((a) arrayListA3.get(3)).f == 4) {
                                                                                                        bArrB = ((a) arrayListA3.get(3)).b();
                                                                                                    }
                                                                                                }
                                                                                                bArrB = null;
                                                                                            }
                                                                                            if (arrayListA3.size() >= i14) {
                                                                                                bArrDigest = bArrB2;
                                                                                                bArrB = null;
                                                                                            } else {
                                                                                                bArrDigest = bArrB2;
                                                                                                bArrB = null;
                                                                                            }
                                                                                        }
                                                                                        extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                        if (extensionValue != null || extensionValue.length < 68) {
                                                                                            x509Certificate2 = x509Certificate4;
                                                                                        } else {
                                                                                            String str12 = new String(extensionValue, StandardCharsets.US_ASCII);
                                                                                            int i24 = 0;
                                                                                            while (true) {
                                                                                                if (i24 + 64 <= str12.length()) {
                                                                                                    int i25 = 0;
                                                                                                    while (i25 < 64) {
                                                                                                        char cCharAt = str12.charAt(i24 + i25);
                                                                                                        X509Certificate x509Certificate5 = x509Certificate4;
                                                                                                        if ((cCharAt < '0' || cCharAt > '9') && (cCharAt < 'a' || cCharAt > 'f')) {
                                                                                                            i24++;
                                                                                                            x509Certificate4 = x509Certificate5;
                                                                                                        } else {
                                                                                                            i25++;
                                                                                                            x509Certificate4 = x509Certificate5;
                                                                                                        }
                                                                                                    }
                                                                                                    x509Certificate2 = x509Certificate4;
                                                                                                    try {
                                                                                                        bArr4 = new byte[32];
                                                                                                        int i26 = 0;
                                                                                                        for (int i27 = 32; i26 < i27; i27 = 32) {
                                                                                                            int i28 = (i26 * 2) + i24;
                                                                                                            bArr3 = bArrB;
                                                                                                            try {
                                                                                                                bArr4[i26] = (byte) ((Character.digit(str12.charAt(i28), 16) << 4) | Character.digit(str12.charAt(i28 + 1), 16));
                                                                                                                i26++;
                                                                                                                bArrB = bArr3;
                                                                                                            } catch (Throwable unused) {
                                                                                                            }
                                                                                                        }
                                                                                                        bArr3 = bArrB;
                                                                                                    } catch (Throwable unused2) {
                                                                                                        bArr3 = bArrB;
                                                                                                    }
                                                                                                } else {
                                                                                                    x509Certificate2 = x509Certificate4;
                                                                                                }
                                                                                                String str13 = "SHA-256";
                                                                                                if (bArr4 == null) {
                                                                                                    encoded = x509Certificate2.getEncoded();
                                                                                                    if (!k(bArrDigest)) {
                                                                                                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                                    }
                                                                                                    bArr4 = bArrDigest;
                                                                                                }
                                                                                                str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                                if (str10 != null || str10.length() != 64) {
                                                                                                    str7 = "SHA-256";
                                                                                                } else {
                                                                                                    int i29 = 32;
                                                                                                    bArrDigest2 = new byte[32];
                                                                                                    int i30 = 0;
                                                                                                    while (true) {
                                                                                                        if (i30 >= i29) {
                                                                                                            str7 = str13;
                                                                                                            bArr5 = bArr4;
                                                                                                            break;
                                                                                                        }
                                                                                                        int i31 = i30 * 2;
                                                                                                        str7 = str13;
                                                                                                        try {
                                                                                                            bArr5 = bArr4;
                                                                                                            try {
                                                                                                                int iDigit = Character.digit(str10.charAt(i31), 16);
                                                                                                                int iDigit2 = Character.digit(str10.charAt(i31 + 1), 16);
                                                                                                                if (iDigit >= 0 && iDigit2 >= 0) {
                                                                                                                    bArrDigest2[i30] = (byte) ((iDigit << 4) | iDigit2);
                                                                                                                    i30++;
                                                                                                                    str13 = str7;
                                                                                                                    bArr4 = bArr5;
                                                                                                                    i29 = 32;
                                                                                                                }
                                                                                                            } catch (Throwable unused3) {
                                                                                                            }
                                                                                                        } catch (Throwable unused4) {
                                                                                                            bArr5 = bArr4;
                                                                                                        }
                                                                                                        bArrDigest2 = null;
                                                                                                        break;
                                                                                                    }
                                                                                                    if (k(bArr3)) {
                                                                                                        bArrDigest2 = bArr3;
                                                                                                    } else if (!k(bArrDigest2)) {
                                                                                                        bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                                        if (k(null)) {
                                                                                                            bArrDigest2 = null;
                                                                                                        } else {
                                                                                                            bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                                        }
                                                                                                    }
                                                                                                    arrayList5 = new ArrayList(4);
                                                                                                    arrayList5.add(e(bArr5));
                                                                                                    arrayList5.add(new byte[]{1, 1, -1});
                                                                                                    arrayList5.add(new byte[]{10, 1, 0});
                                                                                                    if (iIntValue < 3 || bArr3 != null || aVar == null) {
                                                                                                        arrayList5.add(e(bArrDigest2));
                                                                                                    }
                                                                                                    treeMap.put(704, c(704, g(arrayList5)));
                                                                                                    treeMap.put(705, c(705, d(170000L)));
                                                                                                    str8 = null;
                                                                                                    obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                                    if (obj instanceof String) {
                                                                                                        str9 = (String) obj;
                                                                                                    } else {
                                                                                                        str9 = str8;
                                                                                                    }
                                                                                                    int i32 = 20261105;
                                                                                                    int i33 = 202611;
                                                                                                    if (str9 != null) {
                                                                                                        strReplace = str9.trim().replace("-", "");
                                                                                                        try {
                                                                                                            i12 = i17;
                                                                                                            if (strReplace.length() >= i12) {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                                                        int i34 = i13 % 100;
                                                                                                                        if (i13 < 200001 && i34 >= 1 && i34 <= 12) {
                                                                                                                            try {
                                                                                                                                if (strReplace.length() >= 8) {
                                                                                                                                    try {
                                                                                                                                        i10 = Integer.parseInt(strReplace.substring(0, 8));
                                                                                                                                        int i35 = i10 % 100;
                                                                                                                                        if (i35 < 1 || i35 > 31) {
                                                                                                                                            i10 = 20261105;
                                                                                                                                        } else {
                                                                                                                                            i32 = i10;
                                                                                                                                        }
                                                                                                                                        i33 = i13;
                                                                                                                                        i6 = 6;
                                                                                                                                    } catch (NumberFormatException unused5) {
                                                                                                                                        i33 = i13;
                                                                                                                                        i6 = 6;
                                                                                                                                        i10 = 20261105;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    try {
                                                                                                                                        i6 = 6;
                                                                                                                                        i32 = strReplace.length() == 6 ? (i13 * 100) + 1 : 20261105;
                                                                                                                                        i10 = i32;
                                                                                                                                        i33 = i13;
                                                                                                                                    } catch (NumberFormatException unused6) {
                                                                                                                                        i6 = 6;
                                                                                                                                        i33 = i13;
                                                                                                                                        i10 = 20261105;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (NumberFormatException unused7) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } catch (NumberFormatException unused8) {
                                                                                                                    }
                                                                                                                    i6 = 6;
                                                                                                                } catch (NumberFormatException unused9) {
                                                                                                                    i6 = i12;
                                                                                                                }
                                                                                                                i10 = 20261105;
                                                                                                            } else {
                                                                                                                i6 = i12;
                                                                                                                i10 = 20261105;
                                                                                                            }
                                                                                                        } catch (NumberFormatException unused10) {
                                                                                                            i6 = i17;
                                                                                                        }
                                                                                                    } else {
                                                                                                        i6 = i17;
                                                                                                        i10 = 20261105;
                                                                                                    }
                                                                                                    treeMap.put(706, c(706, d(i33)));
                                                                                                    treeMap.put(718, c(718, d(i32)));
                                                                                                    treeMap.put(719, c(719, d(i10)));
                                                                                                    m(treeMap, 710, n("BRAND"));
                                                                                                    m(treeMap, 711, n("DEVICE"));
                                                                                                    m(treeMap, 712, n("PRODUCT"));
                                                                                                    m(treeMap, 716, n("MANUFACTURER"));
                                                                                                    m(treeMap, 717, n("MODEL"));
                                                                                                    arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                                    for (i11 = 8; i11 < arrayListA9.size(); i11++) {
                                                                                                        arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                                    }
                                                                                                    bArrG2 = g(arrayList4);
                                                                                                }
                                                                                                bArr5 = bArr4;
                                                                                                bArrDigest2 = null;
                                                                                                if (k(bArr3)) {
                                                                                                    bArrDigest2 = bArr3;
                                                                                                } else if (!k(bArrDigest2)) {
                                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                                    if (k(null)) {
                                                                                                        bArrDigest2 = null;
                                                                                                    } else {
                                                                                                        bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                                    }
                                                                                                }
                                                                                                arrayList5 = new ArrayList(4);
                                                                                                arrayList5.add(e(bArr5));
                                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                                if (iIntValue < 3) {
                                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                                } else {
                                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                                }
                                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                                treeMap.put(705, c(705, d(170000L)));
                                                                                                str8 = null;
                                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                                if (obj instanceof String) {
                                                                                                    str9 = (String) obj;
                                                                                                } else {
                                                                                                    str9 = str8;
                                                                                                }
                                                                                                int i36 = 20261105;
                                                                                                int i37 = 202611;
                                                                                                if (str9 != null) {
                                                                                                    strReplace = str9.trim().replace("-", "");
                                                                                                    i12 = i17;
                                                                                                    if (strReplace.length() >= i12) {
                                                                                                        i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                                        int i38 = i13 % 100;
                                                                                                        if (i13 < 200001) {
                                                                                                            i6 = 6;
                                                                                                            i10 = 20261105;
                                                                                                        } else {
                                                                                                            i6 = 6;
                                                                                                            i10 = 20261105;
                                                                                                        }
                                                                                                    } else {
                                                                                                        i6 = i12;
                                                                                                        i10 = 20261105;
                                                                                                    }
                                                                                                } else {
                                                                                                    i6 = i17;
                                                                                                    i10 = 20261105;
                                                                                                }
                                                                                                treeMap.put(706, c(706, d(i37)));
                                                                                                treeMap.put(718, c(718, d(i36)));
                                                                                                treeMap.put(719, c(719, d(i10)));
                                                                                                m(treeMap, 710, n("BRAND"));
                                                                                                m(treeMap, 711, n("DEVICE"));
                                                                                                m(treeMap, 712, n("PRODUCT"));
                                                                                                m(treeMap, 716, n("MANUFACTURER"));
                                                                                                m(treeMap, 717, n("MODEL"));
                                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                                while (i11 < arrayListA9.size()) {
                                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                                }
                                                                                                bArrG2 = g(arrayList4);
                                                                                            }
                                                                                        }
                                                                                        bArr3 = bArrB;
                                                                                        bArr4 = null;
                                                                                        String str14 = "SHA-256";
                                                                                        if (bArr4 == null) {
                                                                                            encoded = x509Certificate2.getEncoded();
                                                                                            if (!k(bArrDigest)) {
                                                                                                bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                            }
                                                                                            bArr4 = bArrDigest;
                                                                                        }
                                                                                        str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                        if (str10 != null) {
                                                                                            str7 = "SHA-256";
                                                                                            bArr5 = bArr4;
                                                                                            bArrDigest2 = null;
                                                                                            break;
                                                                                        }
                                                                                        str7 = "SHA-256";
                                                                                        bArr5 = bArr4;
                                                                                        bArrDigest2 = null;
                                                                                        break;
                                                                                        if (k(bArr3)) {
                                                                                            bArrDigest2 = bArr3;
                                                                                        } else if (!k(bArrDigest2)) {
                                                                                            bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                            if (k(null)) {
                                                                                                bArrDigest2 = null;
                                                                                            } else {
                                                                                                bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                            }
                                                                                        }
                                                                                        arrayList5 = new ArrayList(4);
                                                                                        arrayList5.add(e(bArr5));
                                                                                        arrayList5.add(new byte[]{1, 1, -1});
                                                                                        arrayList5.add(new byte[]{10, 1, 0});
                                                                                        if (iIntValue < 3) {
                                                                                            arrayList5.add(e(bArrDigest2));
                                                                                        } else {
                                                                                            arrayList5.add(e(bArrDigest2));
                                                                                        }
                                                                                        treeMap.put(704, c(704, g(arrayList5)));
                                                                                        treeMap.put(705, c(705, d(170000L)));
                                                                                        str8 = null;
                                                                                        obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                        if (obj instanceof String) {
                                                                                            str9 = (String) obj;
                                                                                        } else {
                                                                                            str9 = str8;
                                                                                        }
                                                                                        int i39 = 20261105;
                                                                                        int i310 = 202611;
                                                                                        if (str9 != null) {
                                                                                            strReplace = str9.trim().replace("-", "");
                                                                                            i12 = i17;
                                                                                            if (strReplace.length() >= i12) {
                                                                                                i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                                int i311 = i13 % 100;
                                                                                                if (i13 < 200001) {
                                                                                                    i6 = 6;
                                                                                                    i10 = 20261105;
                                                                                                } else {
                                                                                                    i6 = 6;
                                                                                                    i10 = 20261105;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = i12;
                                                                                                i10 = 20261105;
                                                                                            }
                                                                                        } else {
                                                                                            i6 = i17;
                                                                                            i10 = 20261105;
                                                                                        }
                                                                                        treeMap.put(706, c(706, d(i310)));
                                                                                        treeMap.put(718, c(718, d(i39)));
                                                                                        treeMap.put(719, c(719, d(i10)));
                                                                                        m(treeMap, 710, n("BRAND"));
                                                                                        m(treeMap, 711, n("DEVICE"));
                                                                                        m(treeMap, 712, n("PRODUCT"));
                                                                                        m(treeMap, 716, n("MANUFACTURER"));
                                                                                        m(treeMap, 717, n("MODEL"));
                                                                                        arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                        while (i11 < arrayListA9.size()) {
                                                                                            arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                        }
                                                                                        bArrG2 = g(arrayList4);
                                                                                    } else {
                                                                                        bArrB = null;
                                                                                        aVar = null;
                                                                                    }
                                                                                    bArrDigest = null;
                                                                                    extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                    if (extensionValue != null) {
                                                                                        x509Certificate2 = x509Certificate4;
                                                                                        bArr3 = bArrB;
                                                                                        bArr4 = null;
                                                                                    } else {
                                                                                        x509Certificate2 = x509Certificate4;
                                                                                        bArr3 = bArrB;
                                                                                        bArr4 = null;
                                                                                    }
                                                                                    String str15 = "SHA-256";
                                                                                    if (bArr4 == null) {
                                                                                        encoded = x509Certificate2.getEncoded();
                                                                                        if (!k(bArrDigest)) {
                                                                                            bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                        }
                                                                                        bArr4 = bArrDigest;
                                                                                    }
                                                                                    str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                    if (str10 != null) {
                                                                                        str7 = "SHA-256";
                                                                                        bArr5 = bArr4;
                                                                                        bArrDigest2 = null;
                                                                                        break;
                                                                                    }
                                                                                    str7 = "SHA-256";
                                                                                    bArr5 = bArr4;
                                                                                    bArrDigest2 = null;
                                                                                    break;
                                                                                    if (k(bArr3)) {
                                                                                        bArrDigest2 = bArr3;
                                                                                    } else if (!k(bArrDigest2)) {
                                                                                        bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                        if (k(null)) {
                                                                                            bArrDigest2 = null;
                                                                                        } else {
                                                                                            bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                        }
                                                                                    }
                                                                                    arrayList5 = new ArrayList(4);
                                                                                    arrayList5.add(e(bArr5));
                                                                                    arrayList5.add(new byte[]{1, 1, -1});
                                                                                    arrayList5.add(new byte[]{10, 1, 0});
                                                                                    if (iIntValue < 3) {
                                                                                        arrayList5.add(e(bArrDigest2));
                                                                                    } else {
                                                                                        arrayList5.add(e(bArrDigest2));
                                                                                    }
                                                                                    treeMap.put(704, c(704, g(arrayList5)));
                                                                                    treeMap.put(705, c(705, d(170000L)));
                                                                                    str8 = null;
                                                                                    obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                    if (obj instanceof String) {
                                                                                        str9 = (String) obj;
                                                                                    } else {
                                                                                        str9 = str8;
                                                                                    }
                                                                                    int i312 = 20261105;
                                                                                    int i313 = 202611;
                                                                                    if (str9 != null) {
                                                                                        strReplace = str9.trim().replace("-", "");
                                                                                        i12 = i17;
                                                                                        if (strReplace.length() >= i12) {
                                                                                            i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                            int i314 = i13 % 100;
                                                                                            if (i13 < 200001) {
                                                                                                i6 = 6;
                                                                                                i10 = 20261105;
                                                                                            } else {
                                                                                                i6 = 6;
                                                                                                i10 = 20261105;
                                                                                            }
                                                                                        } else {
                                                                                            i6 = i12;
                                                                                            i10 = 20261105;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = i17;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                    treeMap.put(706, c(706, d(i313)));
                                                                                    treeMap.put(718, c(718, d(i312)));
                                                                                    treeMap.put(719, c(719, d(i10)));
                                                                                    m(treeMap, 710, n("BRAND"));
                                                                                    m(treeMap, 711, n("DEVICE"));
                                                                                    m(treeMap, 712, n("PRODUCT"));
                                                                                    m(treeMap, 716, n("MANUFACTURER"));
                                                                                    m(treeMap, 717, n("MODEL"));
                                                                                    arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                    while (i11 < arrayListA9.size()) {
                                                                                        arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                    }
                                                                                    bArrG2 = g(arrayList4);
                                                                                }
                                                                                iIntValue2 = 4;
                                                                                if (iIntValue2 < 200) {
                                                                                    bArrC2 = d(300L);
                                                                                }
                                                                                arrayList4.add(bArrC2);
                                                                                while (i8 < 7) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i8)).c());
                                                                                }
                                                                                a aVar7 = (a) arrayListA9.get(7);
                                                                                treeMap = new TreeMap();
                                                                                arrayListA = aVar7.a();
                                                                                size = arrayListA.size();
                                                                                i9 = 0;
                                                                                while (i9 < size) {
                                                                                    Object obj4 = arrayListA.get(i9);
                                                                                    int i210 = i9 + 1;
                                                                                    a aVar8 = (a) obj4;
                                                                                    treeMap.put(Integer.valueOf(aVar8.f), aVar8.c());
                                                                                    arrayListA = arrayListA;
                                                                                    i9 = i210;
                                                                                }
                                                                                if (treeMap.containsKey(704)) {
                                                                                    aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                    arrayListA2 = aVarD.a();
                                                                                    if (arrayListA2.isEmpty()) {
                                                                                        arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                        aVar = aVarD;
                                                                                        arrayList7 = arrayList7;
                                                                                        if (arrayListA3.size() >= 1) {
                                                                                            i14 = 4;
                                                                                        } else {
                                                                                            i14 = 4;
                                                                                        }
                                                                                        if (arrayListA3.size() >= i14) {
                                                                                            bArrDigest = bArrB2;
                                                                                            bArrB = null;
                                                                                        } else {
                                                                                            bArrDigest = bArrB2;
                                                                                            bArrB = null;
                                                                                        }
                                                                                    } else {
                                                                                        aVar = aVarD;
                                                                                        bArrB = null;
                                                                                    }
                                                                                    extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                    if (extensionValue != null) {
                                                                                        x509Certificate2 = x509Certificate4;
                                                                                        bArr3 = bArrB;
                                                                                        bArr4 = null;
                                                                                    } else {
                                                                                        x509Certificate2 = x509Certificate4;
                                                                                        bArr3 = bArrB;
                                                                                        bArr4 = null;
                                                                                    }
                                                                                    String str16 = "SHA-256";
                                                                                    if (bArr4 == null) {
                                                                                        encoded = x509Certificate2.getEncoded();
                                                                                        if (!k(bArrDigest)) {
                                                                                            bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                        }
                                                                                        bArr4 = bArrDigest;
                                                                                    }
                                                                                    str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                    if (str10 != null) {
                                                                                        str7 = "SHA-256";
                                                                                        bArr5 = bArr4;
                                                                                        bArrDigest2 = null;
                                                                                        break;
                                                                                    }
                                                                                    str7 = "SHA-256";
                                                                                    bArr5 = bArr4;
                                                                                    bArrDigest2 = null;
                                                                                    break;
                                                                                    if (k(bArr3)) {
                                                                                        bArrDigest2 = bArr3;
                                                                                    } else if (!k(bArrDigest2)) {
                                                                                        bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                        if (k(null)) {
                                                                                            bArrDigest2 = null;
                                                                                        } else {
                                                                                            bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                        }
                                                                                    }
                                                                                    arrayList5 = new ArrayList(4);
                                                                                    arrayList5.add(e(bArr5));
                                                                                    arrayList5.add(new byte[]{1, 1, -1});
                                                                                    arrayList5.add(new byte[]{10, 1, 0});
                                                                                    if (iIntValue < 3) {
                                                                                        arrayList5.add(e(bArrDigest2));
                                                                                    } else {
                                                                                        arrayList5.add(e(bArrDigest2));
                                                                                    }
                                                                                    treeMap.put(704, c(704, g(arrayList5)));
                                                                                    treeMap.put(705, c(705, d(170000L)));
                                                                                    str8 = null;
                                                                                    obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                    if (obj instanceof String) {
                                                                                        str9 = (String) obj;
                                                                                    } else {
                                                                                        str9 = str8;
                                                                                    }
                                                                                    int i315 = 20261105;
                                                                                    int i316 = 202611;
                                                                                    if (str9 != null) {
                                                                                        strReplace = str9.trim().replace("-", "");
                                                                                        i12 = i17;
                                                                                        if (strReplace.length() >= i12) {
                                                                                            i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                            int i317 = i13 % 100;
                                                                                            if (i13 < 200001) {
                                                                                                i6 = 6;
                                                                                                i10 = 20261105;
                                                                                            } else {
                                                                                                i6 = 6;
                                                                                                i10 = 20261105;
                                                                                            }
                                                                                        } else {
                                                                                            i6 = i12;
                                                                                            i10 = 20261105;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = i17;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                    treeMap.put(706, c(706, d(i316)));
                                                                                    treeMap.put(718, c(718, d(i315)));
                                                                                    treeMap.put(719, c(719, d(i10)));
                                                                                    m(treeMap, 710, n("BRAND"));
                                                                                    m(treeMap, 711, n("DEVICE"));
                                                                                    m(treeMap, 712, n("PRODUCT"));
                                                                                    m(treeMap, 716, n("MANUFACTURER"));
                                                                                    m(treeMap, 717, n("MODEL"));
                                                                                    arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                    while (i11 < arrayListA9.size()) {
                                                                                        arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                    }
                                                                                    bArrG2 = g(arrayList4);
                                                                                } else {
                                                                                    bArrB = null;
                                                                                    aVar = null;
                                                                                }
                                                                                bArrDigest = null;
                                                                                extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                if (extensionValue != null) {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr3 = bArrB;
                                                                                    bArr4 = null;
                                                                                } else {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr3 = bArrB;
                                                                                    bArr4 = null;
                                                                                }
                                                                                String str17 = "SHA-256";
                                                                                if (bArr4 == null) {
                                                                                    encoded = x509Certificate2.getEncoded();
                                                                                    if (!k(bArrDigest)) {
                                                                                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                    }
                                                                                    bArr4 = bArrDigest;
                                                                                }
                                                                                str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                if (str10 != null) {
                                                                                    str7 = "SHA-256";
                                                                                    bArr5 = bArr4;
                                                                                    bArrDigest2 = null;
                                                                                    break;
                                                                                }
                                                                                str7 = "SHA-256";
                                                                                bArr5 = bArr4;
                                                                                bArrDigest2 = null;
                                                                                break;
                                                                                if (k(bArr3)) {
                                                                                    bArrDigest2 = bArr3;
                                                                                } else if (!k(bArrDigest2)) {
                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                    if (k(null)) {
                                                                                        bArrDigest2 = null;
                                                                                    } else {
                                                                                        bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                    }
                                                                                }
                                                                                arrayList5 = new ArrayList(4);
                                                                                arrayList5.add(e(bArr5));
                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                if (iIntValue < 3) {
                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                } else {
                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                }
                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                treeMap.put(705, c(705, d(170000L)));
                                                                                str8 = null;
                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                if (obj instanceof String) {
                                                                                    str9 = (String) obj;
                                                                                } else {
                                                                                    str9 = str8;
                                                                                }
                                                                                int i318 = 20261105;
                                                                                int i319 = 202611;
                                                                                if (str9 != null) {
                                                                                    strReplace = str9.trim().replace("-", "");
                                                                                    i12 = i17;
                                                                                    if (strReplace.length() >= i12) {
                                                                                        i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                        int i3110 = i13 % 100;
                                                                                        if (i13 < 200001) {
                                                                                            i6 = 6;
                                                                                            i10 = 20261105;
                                                                                        } else {
                                                                                            i6 = 6;
                                                                                            i10 = 20261105;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = i12;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                } else {
                                                                                    i6 = i17;
                                                                                    i10 = 20261105;
                                                                                }
                                                                                treeMap.put(706, c(706, d(i319)));
                                                                                treeMap.put(718, c(718, d(i318)));
                                                                                treeMap.put(719, c(719, d(i10)));
                                                                                m(treeMap, 710, n("BRAND"));
                                                                                m(treeMap, 711, n("DEVICE"));
                                                                                m(treeMap, 712, n("PRODUCT"));
                                                                                m(treeMap, 716, n("MANUFACTURER"));
                                                                                m(treeMap, 717, n("MODEL"));
                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                while (i11 < arrayListA9.size()) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                }
                                                                                bArrG2 = g(arrayList4);
                                                                            } else {
                                                                                i5 = i20;
                                                                            }
                                                                            bArrC2 = ((a) arrayListA9.get(2)).c();
                                                                            arrayList4.add(bArrC2);
                                                                            while (i8 < 7) {
                                                                                arrayList4.add(((a) arrayListA9.get(i8)).c());
                                                                            }
                                                                            a aVar9 = (a) arrayListA9.get(7);
                                                                            treeMap = new TreeMap();
                                                                            arrayListA = aVar9.a();
                                                                            size = arrayListA.size();
                                                                            i9 = 0;
                                                                            while (i9 < size) {
                                                                                Object obj5 = arrayListA.get(i9);
                                                                                int i211 = i9 + 1;
                                                                                a aVar10 = (a) obj5;
                                                                                treeMap.put(Integer.valueOf(aVar10.f), aVar10.c());
                                                                                arrayListA = arrayListA;
                                                                                i9 = i211;
                                                                            }
                                                                            if (treeMap.containsKey(704)) {
                                                                                aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                arrayListA2 = aVarD.a();
                                                                                if (arrayListA2.isEmpty()) {
                                                                                    arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                    aVar = aVarD;
                                                                                    arrayList7 = arrayList7;
                                                                                    if (arrayListA3.size() >= 1) {
                                                                                        i14 = 4;
                                                                                    } else {
                                                                                        i14 = 4;
                                                                                    }
                                                                                    if (arrayListA3.size() >= i14) {
                                                                                        bArrDigest = bArrB2;
                                                                                        bArrB = null;
                                                                                    } else {
                                                                                        bArrDigest = bArrB2;
                                                                                        bArrB = null;
                                                                                    }
                                                                                } else {
                                                                                    aVar = aVarD;
                                                                                    bArrB = null;
                                                                                }
                                                                                extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                if (extensionValue != null) {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr3 = bArrB;
                                                                                    bArr4 = null;
                                                                                } else {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr3 = bArrB;
                                                                                    bArr4 = null;
                                                                                }
                                                                                String str18 = "SHA-256";
                                                                                if (bArr4 == null) {
                                                                                    encoded = x509Certificate2.getEncoded();
                                                                                    if (!k(bArrDigest)) {
                                                                                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                    }
                                                                                    bArr4 = bArrDigest;
                                                                                }
                                                                                str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                if (str10 != null) {
                                                                                    str7 = "SHA-256";
                                                                                    bArr5 = bArr4;
                                                                                    bArrDigest2 = null;
                                                                                    break;
                                                                                }
                                                                                str7 = "SHA-256";
                                                                                bArr5 = bArr4;
                                                                                bArrDigest2 = null;
                                                                                break;
                                                                                if (k(bArr3)) {
                                                                                    bArrDigest2 = bArr3;
                                                                                } else if (!k(bArrDigest2)) {
                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                    if (k(null)) {
                                                                                        bArrDigest2 = null;
                                                                                    } else {
                                                                                        bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                    }
                                                                                }
                                                                                arrayList5 = new ArrayList(4);
                                                                                arrayList5.add(e(bArr5));
                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                if (iIntValue < 3) {
                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                } else {
                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                }
                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                treeMap.put(705, c(705, d(170000L)));
                                                                                str8 = null;
                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                if (obj instanceof String) {
                                                                                    str9 = (String) obj;
                                                                                } else {
                                                                                    str9 = str8;
                                                                                }
                                                                                int i3111 = 20261105;
                                                                                int i3112 = 202611;
                                                                                if (str9 != null) {
                                                                                    strReplace = str9.trim().replace("-", "");
                                                                                    i12 = i17;
                                                                                    if (strReplace.length() >= i12) {
                                                                                        i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                        int i3113 = i13 % 100;
                                                                                        if (i13 < 200001) {
                                                                                            i6 = 6;
                                                                                            i10 = 20261105;
                                                                                        } else {
                                                                                            i6 = 6;
                                                                                            i10 = 20261105;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = i12;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                } else {
                                                                                    i6 = i17;
                                                                                    i10 = 20261105;
                                                                                }
                                                                                treeMap.put(706, c(706, d(i3112)));
                                                                                treeMap.put(718, c(718, d(i3111)));
                                                                                treeMap.put(719, c(719, d(i10)));
                                                                                m(treeMap, 710, n("BRAND"));
                                                                                m(treeMap, 711, n("DEVICE"));
                                                                                m(treeMap, 712, n("PRODUCT"));
                                                                                m(treeMap, 716, n("MANUFACTURER"));
                                                                                m(treeMap, 717, n("MODEL"));
                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                while (i11 < arrayListA9.size()) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                }
                                                                                bArrG2 = g(arrayList4);
                                                                            } else {
                                                                                bArrB = null;
                                                                                aVar = null;
                                                                            }
                                                                            bArrDigest = null;
                                                                            extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                            if (extensionValue != null) {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr3 = bArrB;
                                                                                bArr4 = null;
                                                                            } else {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr3 = bArrB;
                                                                                bArr4 = null;
                                                                            }
                                                                            String str19 = "SHA-256";
                                                                            if (bArr4 == null) {
                                                                                encoded = x509Certificate2.getEncoded();
                                                                                if (!k(bArrDigest)) {
                                                                                    bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                }
                                                                                bArr4 = bArrDigest;
                                                                            }
                                                                            str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                            if (str10 != null) {
                                                                                str7 = "SHA-256";
                                                                                bArr5 = bArr4;
                                                                                bArrDigest2 = null;
                                                                                break;
                                                                            }
                                                                            str7 = "SHA-256";
                                                                            bArr5 = bArr4;
                                                                            bArrDigest2 = null;
                                                                            break;
                                                                            if (k(bArr3)) {
                                                                                bArrDigest2 = bArr3;
                                                                            } else if (!k(bArrDigest2)) {
                                                                                bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                if (k(null)) {
                                                                                    bArrDigest2 = null;
                                                                                } else {
                                                                                    bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                }
                                                                            }
                                                                            arrayList5 = new ArrayList(4);
                                                                            arrayList5.add(e(bArr5));
                                                                            arrayList5.add(new byte[]{1, 1, -1});
                                                                            arrayList5.add(new byte[]{10, 1, 0});
                                                                            if (iIntValue < 3) {
                                                                                arrayList5.add(e(bArrDigest2));
                                                                            } else {
                                                                                arrayList5.add(e(bArrDigest2));
                                                                            }
                                                                            treeMap.put(704, c(704, g(arrayList5)));
                                                                            treeMap.put(705, c(705, d(170000L)));
                                                                            str8 = null;
                                                                            obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                            if (obj instanceof String) {
                                                                                str9 = (String) obj;
                                                                            } else {
                                                                                str9 = str8;
                                                                            }
                                                                            int i3114 = 20261105;
                                                                            int i3115 = 202611;
                                                                            if (str9 != null) {
                                                                                strReplace = str9.trim().replace("-", "");
                                                                                i12 = i17;
                                                                                if (strReplace.length() >= i12) {
                                                                                    i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                    int i3116 = i13 % 100;
                                                                                    if (i13 < 200001) {
                                                                                        i6 = 6;
                                                                                        i10 = 20261105;
                                                                                    } else {
                                                                                        i6 = 6;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                } else {
                                                                                    i6 = i12;
                                                                                    i10 = 20261105;
                                                                                }
                                                                            } else {
                                                                                i6 = i17;
                                                                                i10 = 20261105;
                                                                            }
                                                                            treeMap.put(706, c(706, d(i3115)));
                                                                            treeMap.put(718, c(718, d(i3114)));
                                                                            treeMap.put(719, c(719, d(i10)));
                                                                            m(treeMap, 710, n("BRAND"));
                                                                            m(treeMap, 711, n("DEVICE"));
                                                                            m(treeMap, 712, n("PRODUCT"));
                                                                            m(treeMap, 716, n("MANUFACTURER"));
                                                                            m(treeMap, 717, n("MODEL"));
                                                                            arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                            while (i11 < arrayListA9.size()) {
                                                                                arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                            }
                                                                            bArrG2 = g(arrayList4);
                                                                        }
                                                                        if (i7 != 0) {
                                                                            bArrB3 = ((a) arrayListA9.get(2)).b();
                                                                            if (bArrB3 != null) {
                                                                                i5 = i20;
                                                                                iIntValue2 = 4;
                                                                            } else {
                                                                                i5 = i20;
                                                                                iIntValue2 = 4;
                                                                            }
                                                                            if (iIntValue2 < 200) {
                                                                                bArrC2 = d(300L);
                                                                            }
                                                                            arrayList4.add(bArrC2);
                                                                            while (i8 < 7) {
                                                                                arrayList4.add(((a) arrayListA9.get(i8)).c());
                                                                            }
                                                                            a aVar11 = (a) arrayListA9.get(7);
                                                                            treeMap = new TreeMap();
                                                                            arrayListA = aVar11.a();
                                                                            size = arrayListA.size();
                                                                            i9 = 0;
                                                                            while (i9 < size) {
                                                                                Object obj6 = arrayListA.get(i9);
                                                                                int i212 = i9 + 1;
                                                                                a aVar12 = (a) obj6;
                                                                                treeMap.put(Integer.valueOf(aVar12.f), aVar12.c());
                                                                                arrayListA = arrayListA;
                                                                                i9 = i212;
                                                                            }
                                                                            if (treeMap.containsKey(704)) {
                                                                                aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                arrayListA2 = aVarD.a();
                                                                                if (arrayListA2.isEmpty()) {
                                                                                    arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                    aVar = aVarD;
                                                                                    arrayList7 = arrayList7;
                                                                                    if (arrayListA3.size() >= 1) {
                                                                                        i14 = 4;
                                                                                    } else {
                                                                                        i14 = 4;
                                                                                    }
                                                                                    if (arrayListA3.size() >= i14) {
                                                                                        bArrDigest = bArrB2;
                                                                                        bArrB = null;
                                                                                    } else {
                                                                                        bArrDigest = bArrB2;
                                                                                        bArrB = null;
                                                                                    }
                                                                                } else {
                                                                                    aVar = aVarD;
                                                                                    bArrB = null;
                                                                                }
                                                                                extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                if (extensionValue != null) {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr3 = bArrB;
                                                                                    bArr4 = null;
                                                                                } else {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr3 = bArrB;
                                                                                    bArr4 = null;
                                                                                }
                                                                                String str110 = "SHA-256";
                                                                                if (bArr4 == null) {
                                                                                    encoded = x509Certificate2.getEncoded();
                                                                                    if (!k(bArrDigest)) {
                                                                                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                    }
                                                                                    bArr4 = bArrDigest;
                                                                                }
                                                                                str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                if (str10 != null) {
                                                                                    str7 = "SHA-256";
                                                                                    bArr5 = bArr4;
                                                                                    bArrDigest2 = null;
                                                                                    break;
                                                                                }
                                                                                str7 = "SHA-256";
                                                                                bArr5 = bArr4;
                                                                                bArrDigest2 = null;
                                                                                break;
                                                                                if (k(bArr3)) {
                                                                                    bArrDigest2 = bArr3;
                                                                                } else if (!k(bArrDigest2)) {
                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                    if (k(null)) {
                                                                                        bArrDigest2 = null;
                                                                                    } else {
                                                                                        bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                    }
                                                                                }
                                                                                arrayList5 = new ArrayList(4);
                                                                                arrayList5.add(e(bArr5));
                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                if (iIntValue < 3) {
                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                } else {
                                                                                    arrayList5.add(e(bArrDigest2));
                                                                                }
                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                treeMap.put(705, c(705, d(170000L)));
                                                                                str8 = null;
                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                if (obj instanceof String) {
                                                                                    str9 = (String) obj;
                                                                                } else {
                                                                                    str9 = str8;
                                                                                }
                                                                                int i3117 = 20261105;
                                                                                int i3118 = 202611;
                                                                                if (str9 != null) {
                                                                                    strReplace = str9.trim().replace("-", "");
                                                                                    i12 = i17;
                                                                                    if (strReplace.length() >= i12) {
                                                                                        i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                        int i3119 = i13 % 100;
                                                                                        if (i13 < 200001) {
                                                                                            i6 = 6;
                                                                                            i10 = 20261105;
                                                                                        } else {
                                                                                            i6 = 6;
                                                                                            i10 = 20261105;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = i12;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                } else {
                                                                                    i6 = i17;
                                                                                    i10 = 20261105;
                                                                                }
                                                                                treeMap.put(706, c(706, d(i3118)));
                                                                                treeMap.put(718, c(718, d(i3117)));
                                                                                treeMap.put(719, c(719, d(i10)));
                                                                                m(treeMap, 710, n("BRAND"));
                                                                                m(treeMap, 711, n("DEVICE"));
                                                                                m(treeMap, 712, n("PRODUCT"));
                                                                                m(treeMap, 716, n("MANUFACTURER"));
                                                                                m(treeMap, 717, n("MODEL"));
                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                while (i11 < arrayListA9.size()) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                }
                                                                                bArrG2 = g(arrayList4);
                                                                            } else {
                                                                                bArrB = null;
                                                                                aVar = null;
                                                                            }
                                                                            bArrDigest = null;
                                                                            extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                            if (extensionValue != null) {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr3 = bArrB;
                                                                                bArr4 = null;
                                                                            } else {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr3 = bArrB;
                                                                                bArr4 = null;
                                                                            }
                                                                            String str111 = "SHA-256";
                                                                            if (bArr4 == null) {
                                                                                encoded = x509Certificate2.getEncoded();
                                                                                if (!k(bArrDigest)) {
                                                                                    bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                }
                                                                                bArr4 = bArrDigest;
                                                                            }
                                                                            str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                            if (str10 != null) {
                                                                                str7 = "SHA-256";
                                                                                bArr5 = bArr4;
                                                                                bArrDigest2 = null;
                                                                                break;
                                                                            }
                                                                            str7 = "SHA-256";
                                                                            bArr5 = bArr4;
                                                                            bArrDigest2 = null;
                                                                            break;
                                                                            if (k(bArr3)) {
                                                                                bArrDigest2 = bArr3;
                                                                            } else if (!k(bArrDigest2)) {
                                                                                bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                if (k(null)) {
                                                                                    bArrDigest2 = null;
                                                                                } else {
                                                                                    bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                }
                                                                            }
                                                                            arrayList5 = new ArrayList(4);
                                                                            arrayList5.add(e(bArr5));
                                                                            arrayList5.add(new byte[]{1, 1, -1});
                                                                            arrayList5.add(new byte[]{10, 1, 0});
                                                                            if (iIntValue < 3) {
                                                                                arrayList5.add(e(bArrDigest2));
                                                                            } else {
                                                                                arrayList5.add(e(bArrDigest2));
                                                                            }
                                                                            treeMap.put(704, c(704, g(arrayList5)));
                                                                            treeMap.put(705, c(705, d(170000L)));
                                                                            str8 = null;
                                                                            obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                            if (obj instanceof String) {
                                                                                str9 = (String) obj;
                                                                            } else {
                                                                                str9 = str8;
                                                                            }
                                                                            int i31110 = 20261105;
                                                                            int i31111 = 202611;
                                                                            if (str9 != null) {
                                                                                strReplace = str9.trim().replace("-", "");
                                                                                i12 = i17;
                                                                                if (strReplace.length() >= i12) {
                                                                                    i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                    int i31112 = i13 % 100;
                                                                                    if (i13 < 200001) {
                                                                                        i6 = 6;
                                                                                        i10 = 20261105;
                                                                                    } else {
                                                                                        i6 = 6;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                } else {
                                                                                    i6 = i12;
                                                                                    i10 = 20261105;
                                                                                }
                                                                            } else {
                                                                                i6 = i17;
                                                                                i10 = 20261105;
                                                                            }
                                                                            treeMap.put(706, c(706, d(i31111)));
                                                                            treeMap.put(718, c(718, d(i31110)));
                                                                            treeMap.put(719, c(719, d(i10)));
                                                                            m(treeMap, 710, n("BRAND"));
                                                                            m(treeMap, 711, n("DEVICE"));
                                                                            m(treeMap, 712, n("PRODUCT"));
                                                                            m(treeMap, 716, n("MANUFACTURER"));
                                                                            m(treeMap, 717, n("MODEL"));
                                                                            arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                            while (i11 < arrayListA9.size()) {
                                                                                arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                            }
                                                                            bArrG2 = g(arrayList4);
                                                                        } else {
                                                                            i5 = i20;
                                                                        }
                                                                        if (treeMap.containsKey(704)) {
                                                                            aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                            arrayListA2 = aVarD.a();
                                                                            if (arrayListA2.isEmpty()) {
                                                                                arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                aVar = aVarD;
                                                                                arrayList7 = arrayList7;
                                                                                if (arrayListA3.size() >= 1) {
                                                                                    i14 = 4;
                                                                                } else {
                                                                                    i14 = 4;
                                                                                }
                                                                                if (arrayListA3.size() >= i14) {
                                                                                    bArrDigest = bArrB2;
                                                                                    bArrB = null;
                                                                                } else {
                                                                                    bArrDigest = bArrB2;
                                                                                    bArrB = null;
                                                                                }
                                                                            } else {
                                                                                aVar = aVarD;
                                                                                bArrB = null;
                                                                            }
                                                                            extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                            if (extensionValue != null) {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr3 = bArrB;
                                                                                bArr4 = null;
                                                                            } else {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr3 = bArrB;
                                                                                bArr4 = null;
                                                                            }
                                                                            String str112 = "SHA-256";
                                                                            if (bArr4 == null) {
                                                                                encoded = x509Certificate2.getEncoded();
                                                                                if (!k(bArrDigest)) {
                                                                                    bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                }
                                                                                bArr4 = bArrDigest;
                                                                            }
                                                                            str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                            if (str10 != null) {
                                                                                str7 = "SHA-256";
                                                                                bArr5 = bArr4;
                                                                                bArrDigest2 = null;
                                                                                break;
                                                                            }
                                                                            str7 = "SHA-256";
                                                                            bArr5 = bArr4;
                                                                            bArrDigest2 = null;
                                                                            break;
                                                                            if (k(bArr3)) {
                                                                                bArrDigest2 = bArr3;
                                                                            } else if (!k(bArrDigest2)) {
                                                                                bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                if (k(null)) {
                                                                                    bArrDigest2 = null;
                                                                                } else {
                                                                                    bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                                                }
                                                                            }
                                                                            arrayList5 = new ArrayList(4);
                                                                            arrayList5.add(e(bArr5));
                                                                            arrayList5.add(new byte[]{1, 1, -1});
                                                                            arrayList5.add(new byte[]{10, 1, 0});
                                                                            if (iIntValue < 3) {
                                                                                arrayList5.add(e(bArrDigest2));
                                                                            } else {
                                                                                arrayList5.add(e(bArrDigest2));
                                                                            }
                                                                            treeMap.put(704, c(704, g(arrayList5)));
                                                                            treeMap.put(705, c(705, d(170000L)));
                                                                            str8 = null;
                                                                            obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                            if (obj instanceof String) {
                                                                                str9 = (String) obj;
                                                                            } else {
                                                                                str9 = str8;
                                                                            }
                                                                            int i31113 = 20261105;
                                                                            int i31114 = 202611;
                                                                            if (str9 != null) {
                                                                                strReplace = str9.trim().replace("-", "");
                                                                                i12 = i17;
                                                                                if (strReplace.length() >= i12) {
                                                                                    i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                                    int i31115 = i13 % 100;
                                                                                    if (i13 < 200001) {
                                                                                        i6 = 6;
                                                                                        i10 = 20261105;
                                                                                    } else {
                                                                                        i6 = 6;
                                                                                        i10 = 20261105;
                                                                                    }
                                                                                } else {
                                                                                    i6 = i12;
                                                                                    i10 = 20261105;
                                                                                }
                                                                            } else {
                                                                                i6 = i17;
                                                                                i10 = 20261105;
                                                                            }
                                                                            treeMap.put(706, c(706, d(i31114)));
                                                                            treeMap.put(718, c(718, d(i31113)));
                                                                            treeMap.put(719, c(719, d(i10)));
                                                                            m(treeMap, 710, n("BRAND"));
                                                                            m(treeMap, 711, n("DEVICE"));
                                                                            m(treeMap, 712, n("PRODUCT"));
                                                                            m(treeMap, 716, n("MANUFACTURER"));
                                                                            m(treeMap, 717, n("MODEL"));
                                                                            arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                            while (i11 < arrayListA9.size()) {
                                                                                arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                            }
                                                                            bArrG2 = g(arrayList4);
                                                                        } else {
                                                                            bArrB = null;
                                                                            aVar = null;
                                                                        }
                                                                        extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                        if (extensionValue != null) {
                                                                            x509Certificate2 = x509Certificate4;
                                                                            bArr3 = bArrB;
                                                                            bArr4 = null;
                                                                        } else {
                                                                            x509Certificate2 = x509Certificate4;
                                                                            bArr3 = bArrB;
                                                                            bArr4 = null;
                                                                        }
                                                                    } catch (Throwable unused11) {
                                                                    }
                                                                    obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                    if (obj instanceof String) {
                                                                        str9 = (String) obj;
                                                                    } else {
                                                                        str9 = str8;
                                                                    }
                                                                } catch (Throwable unused12) {
                                                                }
                                                                str8 = null;
                                                            } catch (Throwable unused13) {
                                                                str8 = null;
                                                            }
                                                            str10 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                            if (str10 != null) {
                                                                str7 = "SHA-256";
                                                                bArr5 = bArr4;
                                                                bArrDigest2 = null;
                                                                break;
                                                            }
                                                            str7 = "SHA-256";
                                                            bArr5 = bArr4;
                                                            bArrDigest2 = null;
                                                            break;
                                                        } catch (Throwable unused14) {
                                                            str7 = "SHA-256";
                                                        }
                                                        iIntValue = 3;
                                                        if (x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30") != null) {
                                                            i7 = i21;
                                                        } else {
                                                            i7 = 0;
                                                        }
                                                        if (i7 != 0) {
                                                            iIntValue = 300;
                                                        }
                                                        arrayList4 = new ArrayList(arrayListA9.size());
                                                        arrayList4.add(d(iIntValue));
                                                        arrayList4.add(((a) arrayListA9.get(i21)).c());
                                                        bArrC2 = ((a) arrayListA9.get(2)).c();
                                                        arrayList4.add(bArrC2);
                                                        while (i8 < 7) {
                                                            arrayList4.add(((a) arrayListA9.get(i8)).c());
                                                        }
                                                        a aVar13 = (a) arrayListA9.get(7);
                                                        treeMap = new TreeMap();
                                                        arrayListA = aVar13.a();
                                                        size = arrayListA.size();
                                                        i9 = 0;
                                                        while (i9 < size) {
                                                            Object obj7 = arrayListA.get(i9);
                                                            int i213 = i9 + 1;
                                                            a aVar14 = (a) obj7;
                                                            treeMap.put(Integer.valueOf(aVar14.f), aVar14.c());
                                                            arrayListA = arrayListA;
                                                            i9 = i213;
                                                        }
                                                        bArrDigest = null;
                                                        String str113 = "SHA-256";
                                                        if (bArr4 == null) {
                                                            encoded = x509Certificate2.getEncoded();
                                                            if (!k(bArrDigest)) {
                                                                bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                            }
                                                            bArr4 = bArrDigest;
                                                        }
                                                        if (k(bArr3)) {
                                                            bArrDigest2 = bArr3;
                                                        } else if (!k(bArrDigest2)) {
                                                            bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                            if (k(null)) {
                                                                bArrDigest2 = null;
                                                            } else {
                                                                bArrDigest2 = MessageDigest.getInstance(str7).digest(bytes);
                                                            }
                                                        }
                                                        arrayList5 = new ArrayList(4);
                                                        arrayList5.add(e(bArr5));
                                                        arrayList5.add(new byte[]{1, 1, -1});
                                                        arrayList5.add(new byte[]{10, 1, 0});
                                                        if (iIntValue < 3) {
                                                            arrayList5.add(e(bArrDigest2));
                                                        } else {
                                                            arrayList5.add(e(bArrDigest2));
                                                        }
                                                        treeMap.put(704, c(704, g(arrayList5)));
                                                        treeMap.put(705, c(705, d(170000L)));
                                                        int i31116 = 20261105;
                                                        int i31117 = 202611;
                                                        if (str9 != null) {
                                                            strReplace = str9.trim().replace("-", "");
                                                            i12 = i17;
                                                            if (strReplace.length() >= i12) {
                                                                i13 = Integer.parseInt(strReplace.substring(0, i12));
                                                                int i31118 = i13 % 100;
                                                                if (i13 < 200001) {
                                                                    i6 = 6;
                                                                    i10 = 20261105;
                                                                } else {
                                                                    i6 = 6;
                                                                    i10 = 20261105;
                                                                }
                                                            } else {
                                                                i6 = i12;
                                                                i10 = 20261105;
                                                            }
                                                        } else {
                                                            i6 = i17;
                                                            i10 = 20261105;
                                                        }
                                                        treeMap.put(706, c(706, d(i31117)));
                                                        treeMap.put(718, c(718, d(i31116)));
                                                        treeMap.put(719, c(719, d(i10)));
                                                        m(treeMap, 710, n("BRAND"));
                                                        m(treeMap, 711, n("DEVICE"));
                                                        m(treeMap, 712, n("PRODUCT"));
                                                        m(treeMap, 716, n("MANUFACTURER"));
                                                        m(treeMap, 717, n("MODEL"));
                                                        arrayList4.add(g(new ArrayList(treeMap.values())));
                                                        while (i11 < arrayListA9.size()) {
                                                            arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                        }
                                                        bArrG2 = g(arrayList4);
                                                    }
                                                    ArrayList arrayList9 = new ArrayList();
                                                    for (int i40 = 0; i40 < size3; i40++) {
                                                        arrayList9.add(((a) arrayListA8.get(i40)).c());
                                                    }
                                                    arrayList9.add(e(bArrG2));
                                                    arrayList8.add(g(arrayList9));
                                                } else {
                                                    x509Certificate2 = x509Certificate4;
                                                    privateKey2 = privateKey2;
                                                    str5 = str11;
                                                    arrayList6 = arrayList6;
                                                    bArrG = bArrG;
                                                    arrayList7 = arrayList7;
                                                    i4 = i22;
                                                    str6 = str2;
                                                    size2 = size2;
                                                    z2 = z2;
                                                    i5 = i20;
                                                    i6 = i17;
                                                    if ("2.5.29.35".equals(strA)) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        arrayList10.add(((a) arrayListA8.get(0)).c());
                                                        if (arrayListA8.size() == 3) {
                                                            arrayList10.add(((a) arrayListA8.get(1)).c());
                                                        }
                                                        arrayList10.add(e(bArrG3));
                                                        arrayList8.add(g(arrayList10));
                                                        z2 = true;
                                                    } else {
                                                        arrayList8.add(aVar4.c());
                                                    }
                                                    i17 = i6;
                                                    str11 = str5;
                                                    i22 = i4;
                                                    str2 = str6;
                                                    i20 = i5;
                                                    size2 = size2;
                                                    bArrG = bArrG;
                                                    arrayList6 = arrayList6;
                                                    privateKey2 = privateKey2;
                                                    arrayList7 = arrayList7;
                                                    x509Certificate4 = x509Certificate2;
                                                    i21 = 1;
                                                }
                                                z2 = z2;
                                                i17 = i6;
                                                str11 = str5;
                                                i22 = i4;
                                                str2 = str6;
                                                i20 = i5;
                                                size2 = size2;
                                                bArrG = bArrG;
                                                arrayList6 = arrayList6;
                                                privateKey2 = privateKey2;
                                                arrayList7 = arrayList7;
                                                x509Certificate4 = x509Certificate2;
                                                i21 = 1;
                                            }
                                        }
                                        i2 = i17;
                                        x509Certificate = x509Certificate4;
                                        privateKey = privateKey2;
                                        arrayList = arrayListA5;
                                        str3 = str11;
                                        arrayList2 = arrayList6;
                                        bArr = bArrG;
                                        bArr2 = bArrG3;
                                        ArrayList arrayList11 = arrayList7;
                                        str4 = str2;
                                        i3 = i20;
                                        if (!z2) {
                                            arrayList8.add(g(Arrays.asList(f("2.5.29.35"), e(bArr2))));
                                        }
                                        bArrC = c(3, g(arrayList8));
                                        arrayList3 = arrayList11;
                                    }
                                    arrayList3.add(bArrC);
                                    z = true;
                                }
                                arrayList7 = arrayList3;
                                i17 = i2;
                                arrayListA5 = arrayList;
                                bArrG3 = bArr2;
                                str11 = str3;
                                str2 = str4;
                                i19 = i3;
                                bArrG = bArr;
                                arrayList6 = arrayList2;
                                privateKey2 = privateKey;
                                x509Certificate4 = x509Certificate;
                                i15 = 1;
                            }
                            PrivateKey privateKey3 = privateKey2;
                            ArrayList arrayList12 = arrayList6;
                            byte[] bArr7 = bArrG;
                            byte[] bArr8 = bArrG3;
                            ArrayList arrayList13 = arrayList7;
                            String str20 = str2;
                            if (!z) {
                                arrayList13.add(c(3, g(Arrays.asList(g(Arrays.asList(f("2.5.29.35"), e(bArr8)))))));
                            }
                            byte[] bArrG4 = g(arrayList13);
                            Signature signature = Signature.getInstance(str20);
                            signature.initSign(privateKey3);
                            signature.update(bArrG4);
                            byte[] bArrSign = signature.sign();
                            byte[] bArr9 = new byte[bArrSign.length + 1];
                            bArr9[0] = 0;
                            System.arraycopy(bArrSign, 0, bArr9, 1, bArrSign.length);
                            X509Certificate x509Certificate6 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(g(Arrays.asList(bArrG4, bArr7, h(new byte[]{3}, bArr9)))));
                            Certificate[] certificateArr2 = new Certificate[arrayList12.size() + 1];
                            certificateArr2[0] = x509Certificate6;
                            int i41 = 0;
                            while (i41 < arrayList12.size()) {
                                int i42 = i41 + 1;
                                certificateArr2[i42] = (Certificate) arrayList12.get(i41);
                                i41 = i42;
                            }
                            return certificateArr2;
                        }
                    }
                }
            }
        }
        return certificateArr;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ed  */
    public static c l(File file) throws Exception {
        String str;
        PrivateKey privateKeyGeneratePrivate;
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(false);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(fileInputStream);
            fileInputStream.close();
            NodeList elementsByTagName = document.getElementsByTagName("Key");
            ArrayList arrayList = new ArrayList();
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                Element element = (Element) elementsByTagName.item(i);
                String str2 = element.getAttribute("algorithm").trim().toLowerCase(Locale.ROOT).contains("rsa") ? "RSA" : "EC";
                NodeList elementsByTagName2 = element.getElementsByTagName("PrivateKey");
                if (elementsByTagName2.getLength() != 0) {
                    String textContent = elementsByTagName2.item(0).getTextContent();
                    byte[] bArrB = b(textContent);
                    if (bArrB.length == 0) {
                        privateKeyGeneratePrivate = null;
                    } else {
                        boolean zContains = textContent.contains("BEGIN EC PRIVATE KEY");
                        boolean zContains2 = textContent.contains("BEGIN RSA PRIVATE KEY");
                        if (zContains) {
                            privateKeyGeneratePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(r(bArrB)));
                        } else if (zContains2) {
                            privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(q(bArrB)));
                        } else {
                            try {
                                ArrayList arrayListA = a.d(0, bArrB).a();
                                if (arrayListA.size() >= 2) {
                                    ArrayList arrayListA2 = ((a) arrayListA.get(1)).a();
                                    if (arrayListA2.isEmpty()) {
                                        str = str2;
                                    } else {
                                        String strA = a(((a) arrayListA2.get(0)).b());
                                        if ("1.2.840.10045.2.1".equals(strA)) {
                                            str = "EC";
                                        } else if ("1.2.840.113549.1.1.1".equals(strA)) {
                                            str = "RSA";
                                        } else {
                                            str = str2;
                                        }
                                    }
                                } else {
                                    str = str2;
                                }
                            } catch (Exception unused) {
                            }
                            try {
                                privateKeyGeneratePrivate = KeyFactory.getInstance(str).generatePrivate(new PKCS8EncodedKeySpec(bArrB));
                            } catch (Exception e) {
                                if ("EC".equals(str2)) {
                                    privateKeyGeneratePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(r(bArrB)));
                                } else if ("RSA".equals(str2)) {
                                    privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(q(bArrB)));
                                } else {
                                    throw e;
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    NodeList elementsByTagName3 = element.getElementsByTagName("Certificate");
                    for (int i2 = 0; i2 < elementsByTagName3.getLength(); i2++) {
                        byte[] bArrB2 = b(elementsByTagName3.item(i2).getTextContent());
                        if (bArrB2.length > 0) {
                            arrayList2.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrB2)));
                        }
                    }
                    if (privateKeyGeneratePrivate != null && !arrayList2.isEmpty()) {
                        arrayList.add(new b(str2, privateKeyGeneratePrivate, arrayList2));
                    }
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No valid Key entries found in keybox: ".concat(String.valueOf(file)));
            }
            return new c(arrayList);
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] b(String str) {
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

    public static byte[] r(byte[] bArr) {
        String str;
        ArrayList arrayListA = a.d(0, bArr).a();
        int size = arrayListA.size();
        byte[] bArrF = null;
        int length = 32;
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            a aVar = (a) obj;
            int i2 = aVar.e;
            int i3 = aVar.f;
            if (i2 == 0 && i3 == 4) {
                length = aVar.b().length;
            } else if (i2 == 2 && i3 == 0) {
                ArrayList arrayListA2 = aVar.a();
                if (!arrayListA2.isEmpty()) {
                    bArrF = ((a) arrayListA2.get(0)).c();
                }
            }
        }
        if (bArrF == null) {
            if (length >= 60) {
                str = "1.3.132.0.35";
            } else {
                str = length >= 44 ? "1.3.132.0.34" : "1.2.840.10045.3.1.7";
            }
            bArrF = f(str);
        }
        return g(Arrays.asList(d(0L), g(Arrays.asList(f("1.2.840.10045.2.1"), bArrF)), e(bArr)));
    }

    public static byte[] q(byte[] bArr) throws IOException {
        return g(Arrays.asList(d(0L), g(Arrays.asList(f("1.2.840.113549.1.1.1"), new byte[]{5, 0})), e(bArr)));
    }

    public static void m(TreeMap treeMap, int i, String str) {
        if (!treeMap.containsKey(Integer.valueOf(i)) || str == null || str.isEmpty()) {
            return;
        }
        treeMap.put(Integer.valueOf(i), c(i, e(str.getBytes(StandardCharsets.UTF_8))));
    }

    public static boolean k(byte[] bArr) {
        if (bArr != null && bArr.length == 32) {
            for (byte b2 : bArr) {
                if (b2 != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String n(String str) {
        try {
            Object obj = Class.forName("android.os.Build").getField(str).get(null);
            if (obj instanceof String) {
                return (String) obj;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static byte[] c(int i, byte[] bArr) {
        byte[] byteArray;
        int i2 = 0;
        if (i < 31) {
            byteArray = new byte[]{(byte) (i | 160)};
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(191);
            while (true) {
                int i3 = i2 + 7;
                if ((i >> i3) <= 0) {
                    break;
                }
                i2 = i3;
            }
            while (i2 > 0) {
                byteArrayOutputStream.write(((i >> i2) & 127) | 128);
                i2 -= 7;
            }
            byteArrayOutputStream.write(i & 127);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        return h(byteArray, bArr);
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr);
        int length = bArr2.length;
        if (length < 128) {
            byteArrayOutputStream.write(length);
        } else if (length <= 255) {
            byteArrayOutputStream.write(129);
            byteArrayOutputStream.write(length);
        } else if (length <= 65535) {
            byteArrayOutputStream.write(130);
            byteArrayOutputStream.write((length >> 8) & 255);
            byteArrayOutputStream.write(length & 255);
        } else {
            byteArrayOutputStream.write(131);
            byteArrayOutputStream.write((length >> 16) & 255);
            byteArrayOutputStream.write((length >> 8) & 255);
            byteArrayOutputStream.write(length & 255);
        }
        byteArrayOutputStream.write(bArr2);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] i(Date date) {
        SimpleDateFormat simpleDateFormat;
        byte b2;
        if (date.getTime() >= 2524608000000L) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", Locale.US);
            b2 = 24;
        } else {
            simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", Locale.US);
            b2 = 23;
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return h(new byte[]{b2}, simpleDateFormat.format(date).getBytes(StandardCharsets.US_ASCII));
    }

    public static byte[] g(List list) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byteArrayOutputStream.write((byte[]) it.next());
        }
        return h(new byte[]{48}, byteArrayOutputStream.toByteArray());
    }

    public static byte[] e(byte[] bArr) {
        return h(new byte[]{4}, bArr);
    }

    public static byte[] d(long j) {
        return h(new byte[]{2}, BigInteger.valueOf(j).toByteArray());
    }

    public static byte[] f(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 2) {
            throw new IllegalArgumentException("Invalid OID: ".concat(str));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(Integer.parseInt(strArrSplit[1]) + (Integer.parseInt(strArrSplit[0]) * 40));
        for (int i = 2; i < strArrSplit.length; i++) {
            long j = Long.parseLong(strArrSplit[i]);
            if (j < 128) {
                byteArrayOutputStream.write((int) j);
            } else {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 7;
                    if ((j >> i3) <= 0) {
                        break;
                    }
                    i2 = i3;
                }
                while (i2 > 0) {
                    byteArrayOutputStream.write((int) ((127 & (j >> i2)) | 128));
                    i2 -= 7;
                }
                byteArrayOutputStream.write((int) (j & 127));
            }
        }
        return h(new byte[]{6}, byteArrayOutputStream.toByteArray());
    }

    public static String a(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = bArr[0] & 255;
        sb.append(i / 40);
        sb.append('.');
        sb.append(i % 40);
        long j = 0;
        for (int i2 = 1; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            j = (j << 7) | ((long) (b2 & 127));
            if ((b2 & 128) == 0) {
                sb.append('.');
                sb.append(j);
                j = 0;
            }
        }
        return sb.toString();
    }
}
