package k;

import android.util.Log;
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
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: /home/starlight/rom-work/v176/native/framework/dex/classes.dex */
public abstract class d {
    public static volatile int a = 0;
    public static volatile String b = null;
    public static volatile long c = -1;
    public static volatile long d = -1;
    public static volatile c e = null;
    public static volatile long f = -1;
    public static volatile long g = -1;
    public static volatile int[] h;

    public static File q() {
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
        File fileQ = q();
        if (fileQ == null) {
            return null;
        }
        String absolutePath = fileQ.getAbsolutePath();
        long jLastModified = fileQ.lastModified();
        long length = fileQ.length();
        c cVar = e;
        if (cVar != null && absolutePath.equals(b) && jLastModified == c && length == d) {
            return cVar;
        }
        synchronized (d.class) {
            c cVar2 = e;
            if (cVar2 != null && absolutePath.equals(b) && jLastModified == c && length == d) {
                return cVar2;
            }
            try {
                c cVarL = l(fileQ);
                b = absolutePath;
                c = jLastModified;
                d = length;
                e = cVarL;
                return cVarL;
            } catch (Exception e2) {
                Log.e("CosKeybox", "Failed to parse keybox " + absolutePath + ", keeping fallback", e2);
                if (cVar2 != null) {
                    return cVar2;
                }
                if (!"/system/etc/security/cos_attest.xml".equals(absolutePath)) {
                    File file = new File("/system/etc/security/cos_attest.xml");
                    if (file.isFile() && file.canRead()) {
                        c cVarL2 = l(file);
                        b = file.getAbsolutePath();
                        c = file.lastModified();
                        d = file.length();
                        e = cVarL2;
                        return cVarL2;
                    }
                }
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0351  */
    /* JADX WARN: Code duplicated, block: B:119:0x035a  */
    /* JADX WARN: Code duplicated, block: B:124:0x036e A[LOOP:3: B:122:0x036b->B:124:0x036e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x039e A[LOOP:4: B:126:0x039c->B:127:0x039e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:132:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:139:0x040e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0416  */
    /* JADX WARN: Code duplicated, block: B:148:0x043d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0443  */
    /* JADX WARN: Code duplicated, block: B:152:0x044b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0456 A[Catch: all -> 0x045b, TryCatch #18 {all -> 0x045b, blocks: (B:153:0x0450, B:155:0x0456, B:158:0x045f), top: B:448:0x0450 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x045b  */
    /* JADX WARN: Code duplicated, block: B:185:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:188:0x04df  */
    /* JADX WARN: Code duplicated, block: B:197:0x0510 A[Catch: all -> 0x0518, TryCatch #16 {all -> 0x0518, blocks: (B:195:0x04f7, B:197:0x0510, B:200:0x051b, B:202:0x0522, B:206:0x0534), top: B:444:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x0518 A[PHI: r34
      0x0518: PHI (r34v4 byte[]) = (r34v3 byte[]), (r34v8 byte[]), (r34v8 byte[]), (r34v8 byte[]) binds: [B:217:0x055e, B:409:0x0518, B:196:0x050e, B:198:0x0516] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:221:0x056a  */
    /* JADX WARN: Code duplicated, block: B:222:0x056d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0574  */
    /* JADX WARN: Code duplicated, block: B:227:0x0583  */
    /* JADX WARN: Code duplicated, block: B:228:0x0585  */
    /* JADX WARN: Code duplicated, block: B:232:0x05af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:240:0x05dc A[Catch: all -> 0x05df, TRY_LEAVE, TryCatch #23 {all -> 0x05df, blocks: (B:238:0x05d4, B:240:0x05dc), top: B:457:0x05d4 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x05df A[PHI: r5
      0x05df: PHI (r5v31 java.lang.String) = (r5v30 java.lang.String), (r5v42 java.lang.String), (r5v42 java.lang.String) binds: [B:243:0x05e1, B:408:0x05df, B:239:0x05da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:246:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:248:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:251:0x060a  */
    /* JADX WARN: Code duplicated, block: B:365:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:371:0x085a A[LOOP:9: B:369:0x0854->B:371:0x085a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02f5  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Certificate[] p(Certificate[] certificateArr, c cVar) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, CertificateEncodingException {
        b bVar;
        byte[] bArrG;
        String str;
        int i;
        byte[] bArr;
        X509Certificate x509Certificate;
        ArrayList arrayList;
        String str2;
        b bVar2;
        byte[] bArr2;
        String str3;
        byte[] bArr3;
        ArrayList arrayList2;
        int i2;
        byte[] bArrC;
        X509Certificate x509Certificate2;
        ArrayList arrayList3;
        String str4;
        byte[] bArr4;
        int i3;
        int iIntValue;
        int i4;
        boolean z;
        ArrayList arrayList4;
        boolean z2;
        int i5;
        byte[] bArrC2;
        int i6;
        TreeMap treeMap;
        ArrayList arrayListA;
        int size;
        int i7;
        byte[] bArrB;
        a aVarD;
        byte[] bArrDigest;
        byte[] bArr5;
        byte[] bArr6;
        byte[] bArr7;
        byte[] bytes;
        byte[] bArrDigest2;
        ArrayList arrayList5;
        String str5;
        String str6;
        int[] iArrM;
        int i8;
        int i9;
        File file;
        int i10;
        int[] iArr;
        int i11;
        byte[] bArrG2;
        Throwable th;
        Throwable th2;
        int i12;
        int[] iArrM2;
        Object obj;
        String str7;
        byte[] encoded;
        byte[] extensionValue;
        int i13;
        ArrayList arrayListA2;
        ArrayList arrayListA3;
        int i14;
        byte[] bArrB2;
        int iIntValue2;
        if (certificateArr.length != 0) {
            int i15 = 0;
            Certificate certificate = certificateArr[0];
            if (certificate instanceof X509Certificate) {
                X509Certificate x509Certificate3 = (X509Certificate) certificate;
                String str8 = "1.3.6.1.4.1.11129.2.1.17";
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
                    if (bVar != null && !bVar.c.isEmpty()) {
                        X509Certificate x509Certificate4 = (X509Certificate) bVar.c.get(0);
                        if (bVar.b.getAlgorithm().toUpperCase(Locale.ROOT).contains("EC")) {
                            bArrG = g(Arrays.asList(f("1.2.840.10045.4.3.2")));
                            str = "SHA256withECDSA";
                        } else {
                            bArrG = g(Arrays.asList(f("1.2.840.113549.1.1.11"), new byte[]{5, 0}));
                            str = "SHA256withRSA";
                        }
                        String str9 = str;
                        byte[] bArr8 = bArrG;
                        ArrayList arrayListA4 = a.d(0, x509Certificate3.getEncoded()).a();
                        if (arrayListA4.isEmpty()) {
                            throw new IllegalArgumentException("Invalid X.509 certificate");
                        }
                        ArrayList arrayListA5 = ((a) arrayListA4.get(0)).a();
                        if (arrayListA5.size() < 6) {
                            throw new IllegalArgumentException("Invalid TBSCertificate");
                        }
                        ArrayList arrayList6 = new ArrayList();
                        a aVar = (a) arrayListA5.get(0);
                        int i16 = 1;
                        if (aVar.e == 2 && aVar.f == 0) {
                            arrayList6.add(aVar.c());
                            i = 1;
                        } else {
                            arrayList6.add(c(0, d(2L)));
                            i = 0;
                        }
                        byte[] bArr9 = new byte[16];
                        new SecureRandom().nextBytes(bArr9);
                        byte b2 = (byte) (bArr9[0] & 127);
                        bArr9[0] = b2;
                        if (b2 == 0) {
                            bArr9[0] = 1;
                        }
                        arrayList6.add(h(new byte[]{2}, bArr9));
                        arrayList6.add(bArr8);
                        arrayList6.add(x509Certificate4.getSubjectX500Principal().getEncoded());
                        int i17 = i + 4;
                        Date notBefore = x509Certificate4.getNotBefore();
                        Date date = new Date();
                        if (date.after(notBefore) && date.before(x509Certificate4.getNotAfter())) {
                            bArr = bArr8;
                            notBefore = new Date(date.getTime() - 60000);
                            if (notBefore.before(x509Certificate4.getNotBefore())) {
                                notBefore = x509Certificate4.getNotBefore();
                            }
                        } else {
                            bArr = bArr8;
                        }
                        arrayList6.add(g(Arrays.asList(i(notBefore), i(x509Certificate4.getNotAfter()))));
                        int i18 = i + 5;
                        arrayList6.add(((a) arrayListA5.get(i17)).c());
                        int i19 = i + 6;
                        arrayList6.add(((a) arrayListA5.get(i18)).c());
                        byte[] extensionValue2 = x509Certificate4.getExtensionValue("2.5.29.14");
                        byte[] bArrB3 = extensionValue2 != null ? a.d(0, a.d(0, extensionValue2).b()).b() : null;
                        if (bArrB3 == null || bArrB3.length == 0) {
                            byte[] bArrB4 = ((a) a.d(0, x509Certificate4.getPublicKey().getEncoded()).a().get(1)).b();
                            bArrB3 = MessageDigest.getInstance("SHA-1").digest(Arrays.copyOfRange(bArrB4, 1, bArrB4.length));
                        }
                        byte[] bArrG3 = g(Arrays.asList(h(new byte[]{-128}, bArrB3)));
                        boolean z3 = false;
                        while (i19 < arrayListA5.size()) {
                            int i20 = i19 + 1;
                            a aVar2 = (a) arrayListA5.get(i19);
                            int i21 = i16;
                            if (aVar2.e != 2 || aVar2.f != 3) {
                                x509Certificate = x509Certificate4;
                                arrayList = arrayListA5;
                                str2 = str8;
                                bVar2 = bVar;
                                bArr2 = bArrG3;
                                str3 = str9;
                                bArr3 = bArr;
                                arrayList2 = arrayList6;
                                i2 = i20;
                                arrayList2.add(aVar2.c());
                            } else {
                                ArrayList arrayListA6 = aVar2.a();
                                if (arrayListA6.isEmpty()) {
                                    bArrC = aVar2.c();
                                    x509Certificate = x509Certificate4;
                                    arrayList = arrayListA5;
                                    str2 = str8;
                                    bVar2 = bVar;
                                    bArr2 = bArrG3;
                                    str3 = str9;
                                    bArr3 = bArr;
                                    arrayList2 = arrayList6;
                                    i2 = i20;
                                } else {
                                    ArrayList arrayListA7 = ((a) arrayListA6.get(i15)).a();
                                    ArrayList arrayList7 = new ArrayList();
                                    int size2 = arrayListA7.size();
                                    int i22 = i15;
                                    int i23 = i22;
                                    while (i22 < size2) {
                                        i22++;
                                        a aVar3 = (a) arrayListA7.get(i22);
                                        ArrayList arrayListA8 = aVar3.a();
                                        if (arrayListA8.size() < 2) {
                                            arrayList7.add(aVar3.c());
                                        } else {
                                            String strA = a(((a) arrayListA8.get(0)).b());
                                            if (str8.equals(strA)) {
                                                int size3 = arrayListA8.size() - 1;
                                                byte[] bArrB5 = ((a) arrayListA8.get(size3)).b();
                                                arrayList3 = arrayListA5;
                                                ArrayList arrayListA9 = a.d(0, bArrB5).a();
                                                str4 = str8;
                                                if (arrayListA9.size() < 8) {
                                                    x509Certificate2 = x509Certificate4;
                                                    bVar = bVar;
                                                    bArr4 = bArrG3;
                                                    i3 = i20;
                                                    bArrG2 = bArrB5;
                                                } else {
                                                    byte[] bArrB6 = ((a) arrayListA9.get(0)).b();
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (bArrB6 == null || bArrB6.length == 0) {
                                                                            bArr4 = bArrG3;
                                                                        } else {
                                                                            bArr4 = bArrG3;
                                                                            if (bArrB6.length <= 4) {
                                                                                iIntValue = new BigInteger(bArrB6).intValue();
                                                                            }
                                                                            if (x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30") != null) {
                                                                                i4 = i21;
                                                                            } else {
                                                                                i4 = 0;
                                                                            }
                                                                            if (a == i21) {
                                                                                z = true;
                                                                            } else {
                                                                                z = false;
                                                                            }
                                                                            if (!z && i4 != 0 && iIntValue < 200) {
                                                                                iIntValue = 300;
                                                                            }
                                                                            z2 = z;
                                                                            arrayList4 = new ArrayList(arrayListA9.size());
                                                                            i5 = i20;
                                                                            arrayList4.add(d(iIntValue));
                                                                            arrayList4.add(((a) arrayListA9.get(1)).c());
                                                                            if (!z2 || i4 == 0) {
                                                                                i3 = i5;
                                                                            } else {
                                                                                byte[] bArrB7 = ((a) arrayListA9.get(2)).b();
                                                                                if (bArrB7 == null || bArrB7.length == 0) {
                                                                                    i3 = i5;
                                                                                } else {
                                                                                    i3 = i5;
                                                                                    if (bArrB7.length <= 4) {
                                                                                        iIntValue2 = new BigInteger(bArrB7).intValue();
                                                                                    }
                                                                                    if (iIntValue2 < 200) {
                                                                                        bArrC2 = d(300L);
                                                                                    }
                                                                                    arrayList4.add(bArrC2);
                                                                                    for (i6 = 3; i6 < 7; i6++) {
                                                                                        arrayList4.add(((a) arrayListA9.get(i6)).c());
                                                                                    }
                                                                                    a aVar4 = (a) arrayListA9.get(7);
                                                                                    treeMap = new TreeMap();
                                                                                    arrayListA = aVar4.a();
                                                                                    size = arrayListA.size();
                                                                                    i7 = 0;
                                                                                    while (i7 < size) {
                                                                                        Object obj2 = arrayListA.get(i7);
                                                                                        i7++;
                                                                                        ArrayList arrayList8 = arrayListA;
                                                                                        a aVar5 = (a) obj2;
                                                                                        treeMap.put(Integer.valueOf(aVar5.f), aVar5.c());
                                                                                        size = size;
                                                                                        arrayListA = arrayList8;
                                                                                    }
                                                                                    if (treeMap.containsKey(704)) {
                                                                                        aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                        arrayListA2 = aVarD.a();
                                                                                        if (arrayListA2.isEmpty()) {
                                                                                            bArrB = null;
                                                                                        } else {
                                                                                            arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                            bVar = bVar;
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
                                                                                                        aVarD = aVarD;
                                                                                                    }
                                                                                                }
                                                                                                aVarD = aVarD;
                                                                                                bArrB = null;
                                                                                            }
                                                                                            if (arrayListA3.size() >= i14) {
                                                                                                bArrDigest = bArrB2;
                                                                                                aVarD = aVarD;
                                                                                                bArrB = null;
                                                                                            } else {
                                                                                                bArrDigest = bArrB2;
                                                                                                aVarD = aVarD;
                                                                                                bArrB = null;
                                                                                            }
                                                                                        }
                                                                                        extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                        if (extensionValue == null || extensionValue.length < 68) {
                                                                                            x509Certificate2 = x509Certificate4;
                                                                                        } else {
                                                                                            String str10 = new String(extensionValue, StandardCharsets.US_ASCII);
                                                                                            int i24 = 0;
                                                                                            while (true) {
                                                                                                x509Certificate2 = x509Certificate4;
                                                                                                try {
                                                                                                    if (i24 + 64 <= str10.length()) {
                                                                                                        while (i13 < 64) {
                                                                                                            char cCharAt = str10.charAt(i24 + i13);
                                                                                                            i13 = ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'f')) ? i13 + 1 : 0;
                                                                                                            i24++;
                                                                                                            x509Certificate4 = x509Certificate2;
                                                                                                        }
                                                                                                        bArr5 = new byte[32];
                                                                                                        int i25 = i24;
                                                                                                        int i26 = 0;
                                                                                                        for (int i27 = 32; i26 < i27; i27 = 32) {
                                                                                                            int i28 = (i26 * 2) + i25;
                                                                                                            int i29 = i26;
                                                                                                            bArr5[i29] = (byte) ((Character.digit(str10.charAt(i28), 16) << 4) | Character.digit(str10.charAt(i28 + 1), 16));
                                                                                                            i26 = i29 + 1;
                                                                                                        }
                                                                                                        break;
                                                                                                    }
                                                                                                } catch (Throwable unused) {
                                                                                                }
                                                                                            }
                                                                                            if (bArr5 == null) {
                                                                                                encoded = x509Certificate2.getEncoded();
                                                                                                if (!k(bArrDigest)) {
                                                                                                    bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                                }
                                                                                                bArr5 = bArrDigest;
                                                                                            }
                                                                                            bArr6 = bArrB;
                                                                                            str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                            if (str7 == null && str7.length() == 64) {
                                                                                                int i30 = 32;
                                                                                                byte[] bArr10 = new byte[32];
                                                                                                int i31 = 0;
                                                                                                while (true) {
                                                                                                    if (i31 >= i30) {
                                                                                                        bArr7 = bArr10;
                                                                                                        break;
                                                                                                    }
                                                                                                    int i32 = i31 * 2;
                                                                                                    byte[] bArr11 = bArr10;
                                                                                                    try {
                                                                                                        int iDigit = Character.digit(str7.charAt(i32), 16);
                                                                                                        String str11 = str7;
                                                                                                        try {
                                                                                                            int iDigit2 = Character.digit(str7.charAt(i32 + 1), 16);
                                                                                                            if (iDigit >= 0 && iDigit2 >= 0) {
                                                                                                                bArr11[i31] = (byte) (iDigit2 | (iDigit << 4));
                                                                                                                i31++;
                                                                                                                bArr10 = bArr11;
                                                                                                                str7 = str11;
                                                                                                                i30 = 32;
                                                                                                            }
                                                                                                        } catch (Throwable unused2) {
                                                                                                        }
                                                                                                    } catch (Throwable unused3) {
                                                                                                    }
                                                                                                }
                                                                                                if (k(bArr6)) {
                                                                                                    bArr7 = bArr6;
                                                                                                } else if (!k(bArr7)) {
                                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                                    if (k(null)) {
                                                                                                        bArrDigest2 = null;
                                                                                                    } else {
                                                                                                        bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                                    }
                                                                                                    bArr7 = bArrDigest2;
                                                                                                }
                                                                                                arrayList5 = new ArrayList(4);
                                                                                                arrayList5.add(e(bArr5));
                                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                                if (iIntValue < 3 || bArr6 != null || aVarD == null) {
                                                                                                    arrayList5.add(e(bArr7));
                                                                                                }
                                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                                str5 = null;
                                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                                if (obj instanceof String) {
                                                                                                    str6 = (String) obj;
                                                                                                } else {
                                                                                                    str6 = str5;
                                                                                                }
                                                                                                iArrM = m(str6, 20261105);
                                                                                                if (iArrM != null) {
                                                                                                    i9 = iArrM[0];
                                                                                                    i8 = iArrM[1];
                                                                                                } else {
                                                                                                    i8 = 20261105;
                                                                                                    i9 = 202611;
                                                                                                }
                                                                                                int i33 = i8;
                                                                                                file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                                if (file.isFile() || !file.canRead()) {
                                                                                                    i9 = i9;
                                                                                                } else {
                                                                                                    long jLastModified = file.lastModified();
                                                                                                    long length = file.length();
                                                                                                    iArr = h;
                                                                                                    if (iArr == null || jLastModified != f || length != g) {
                                                                                                        try {
                                                                                                            FileInputStream fileInputStream = new FileInputStream(file);
                                                                                                            try {
                                                                                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                                                try {
                                                                                                                    byte[] bArr12 = new byte[1024];
                                                                                                                    while (true) {
                                                                                                                        int i34 = fileInputStream.read(bArr12);
                                                                                                                        if (i34 <= 0) {
                                                                                                                            i12 = i9;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            i12 = i9;
                                                                                                                            if (byteArrayOutputStream.size() >= 4096) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                byteArrayOutputStream.write(bArr12, 0, i34);
                                                                                                                                i9 = i12;
                                                                                                                            } catch (Throwable th3) {
                                                                                                                                th = th3;
                                                                                                                                i9 = i12;
                                                                                                                                i10 = 170000;
                                                                                                                                th2 = th;
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        byteArrayOutputStream.close();
                                                                                                                                    } catch (Throwable th4) {
                                                                                                                                        th2.addSuppressed(th4);
                                                                                                                                    }
                                                                                                                                    throw th2;
                                                                                                                                } catch (Throwable th5) {
                                                                                                                                    th = th5;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            fileInputStream.close();
                                                                                                                                        } catch (Throwable unused4) {
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th6) {
                                                                                                                                        th.addSuppressed(th6);
                                                                                                                                    }
                                                                                                                                    throw th;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (Throwable th7) {
                                                                                                                            th = th7;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        String[] strArrSplit = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8).split("\\r?\\n");
                                                                                                                        int i35 = i12;
                                                                                                                        int i36 = 0;
                                                                                                                        i10 = 170000;
                                                                                                                        for (int length2 = strArrSplit.length; i36 < length2; length2 = length2) {
                                                                                                                            try {
                                                                                                                                int i37 = i36;
                                                                                                                                String strTrim = strArrSplit[i36].trim();
                                                                                                                                byteArrayOutputStream = byteArrayOutputStream;
                                                                                                                                try {
                                                                                                                                    int iIndexOf = strTrim.indexOf(35);
                                                                                                                                    if (iIndexOf >= 0) {
                                                                                                                                        strTrim = strTrim.substring(0, iIndexOf).trim();
                                                                                                                                    }
                                                                                                                                    if (!strTrim.isEmpty()) {
                                                                                                                                        int iIndexOf2 = strTrim.indexOf(61);
                                                                                                                                        if (iIndexOf2 < 0) {
                                                                                                                                            int[] iArrM3 = m(strTrim, i8);
                                                                                                                                            if (iArrM3 != null) {
                                                                                                                                                i9 = iArrM3[0];
                                                                                                                                                try {
                                                                                                                                                    i8 = iArrM3[1];
                                                                                                                                                    i33 = i8;
                                                                                                                                                    i35 = i9;
                                                                                                                                                } catch (Throwable th8) {
                                                                                                                                                    th = th8;
                                                                                                                                                    th2 = th;
                                                                                                                                                    byteArrayOutputStream.close();
                                                                                                                                                    throw th2;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                continue;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            String lowerCase = strTrim.substring(0, iIndexOf2).trim().toLowerCase(Locale.ROOT);
                                                                                                                                            String strTrim2 = strTrim.substring(iIndexOf2 + 1).trim();
                                                                                                                                            if ("os_version".equals(lowerCase)) {
                                                                                                                                                try {
                                                                                                                                                    int i38 = Integer.parseInt(strTrim2);
                                                                                                                                                    if (i38 >= 100000 && i38 <= 999999) {
                                                                                                                                                        i10 = i38;
                                                                                                                                                    }
                                                                                                                                                } catch (NumberFormatException unused5) {
                                                                                                                                                }
                                                                                                                                            } else if ("all".equals(lowerCase)) {
                                                                                                                                                int[] iArrM4 = m(strTrim2, i8);
                                                                                                                                                if (iArrM4 != null) {
                                                                                                                                                    int i39 = iArrM4[0];
                                                                                                                                                    i8 = iArrM4[1];
                                                                                                                                                    i35 = i39;
                                                                                                                                                    i33 = i8;
                                                                                                                                                }
                                                                                                                                            } else if ("system".equals(lowerCase)) {
                                                                                                                                                int[] iArrM5 = m(strTrim2, i8);
                                                                                                                                                if (iArrM5 != null) {
                                                                                                                                                    i35 = iArrM5[0];
                                                                                                                                                }
                                                                                                                                            } else if ("vendor".equals(lowerCase)) {
                                                                                                                                                int[] iArrM6 = m(strTrim2, i8);
                                                                                                                                                if (iArrM6 != null) {
                                                                                                                                                    i8 = iArrM6[1];
                                                                                                                                                }
                                                                                                                                            } else if ("boot".equals(lowerCase) && (iArrM2 = m(strTrim2, i8)) != null) {
                                                                                                                                                i33 = iArrM2[1];
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    i36 = i37 + 1;
                                                                                                                                    byteArrayOutputStream = byteArrayOutputStream;
                                                                                                                                } catch (Throwable th9) {
                                                                                                                                    th = th9;
                                                                                                                                    th2 = th;
                                                                                                                                    i9 = i35;
                                                                                                                                    byteArrayOutputStream.close();
                                                                                                                                    throw th2;
                                                                                                                                }
                                                                                                                            } catch (Throwable th10) {
                                                                                                                                th = th10;
                                                                                                                                byteArrayOutputStream = byteArrayOutputStream;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                                                                                                                        int[] iArr2 = {i10, i35, i8, i33};
                                                                                                                        f = jLastModified;
                                                                                                                        g = length;
                                                                                                                        h = iArr2;
                                                                                                                        try {
                                                                                                                            byteArrayOutputStream2.close();
                                                                                                                            try {
                                                                                                                                fileInputStream.close();
                                                                                                                                iArr = iArr2;
                                                                                                                            } catch (Throwable unused6) {
                                                                                                                                i9 = i35;
                                                                                                                                iArr = new int[]{i10, i9, i8, i33};
                                                                                                                            }
                                                                                                                        } catch (Throwable th11) {
                                                                                                                            th = th11;
                                                                                                                            i9 = i35;
                                                                                                                            fileInputStream.close();
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                    } catch (Throwable th12) {
                                                                                                                        th2 = th12;
                                                                                                                        i9 = i12;
                                                                                                                        i10 = 170000;
                                                                                                                        byteArrayOutputStream.close();
                                                                                                                        throw th2;
                                                                                                                    }
                                                                                                                } catch (Throwable th13) {
                                                                                                                    th2 = th13;
                                                                                                                }
                                                                                                            } catch (Throwable th14) {
                                                                                                                th = th14;
                                                                                                                i10 = 170000;
                                                                                                            }
                                                                                                        } catch (Throwable unused7) {
                                                                                                            i10 = 170000;
                                                                                                        }
                                                                                                    }
                                                                                                    int i40 = iArr[0];
                                                                                                    int i41 = iArr[1];
                                                                                                    int i42 = iArr[2];
                                                                                                    int i43 = iArr[3];
                                                                                                    treeMap.put(705, c(705, d(i40)));
                                                                                                    treeMap.put(706, c(706, d(i41)));
                                                                                                    treeMap.put(718, c(718, d(i42)));
                                                                                                    treeMap.put(719, c(719, d(i43)));
                                                                                                    n(treeMap, 710, o("BRAND"));
                                                                                                    n(treeMap, 711, o("DEVICE"));
                                                                                                    n(treeMap, 712, o("PRODUCT"));
                                                                                                    n(treeMap, 716, o("MANUFACTURER"));
                                                                                                    n(treeMap, 717, o("MODEL"));
                                                                                                    arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                                    for (i11 = 8; i11 < arrayListA9.size(); i11++) {
                                                                                                        arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                                    }
                                                                                                    bArrG2 = g(arrayList4);
                                                                                                }
                                                                                                i10 = 170000;
                                                                                                iArr = new int[]{i10, i9, i8, i33};
                                                                                                int i44 = iArr[0];
                                                                                                int i45 = iArr[1];
                                                                                                int i46 = iArr[2];
                                                                                                int i47 = iArr[3];
                                                                                                treeMap.put(705, c(705, d(i44)));
                                                                                                treeMap.put(706, c(706, d(i45)));
                                                                                                treeMap.put(718, c(718, d(i46)));
                                                                                                treeMap.put(719, c(719, d(i47)));
                                                                                                n(treeMap, 710, o("BRAND"));
                                                                                                n(treeMap, 711, o("DEVICE"));
                                                                                                n(treeMap, 712, o("PRODUCT"));
                                                                                                n(treeMap, 716, o("MANUFACTURER"));
                                                                                                n(treeMap, 717, o("MODEL"));
                                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                                while (i11 < arrayListA9.size()) {
                                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                                }
                                                                                                bArrG2 = g(arrayList4);
                                                                                            }
                                                                                            bArr7 = null;
                                                                                            if (k(bArr6)) {
                                                                                                bArr7 = bArr6;
                                                                                            } else if (!k(bArr7)) {
                                                                                                bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                                if (k(null)) {
                                                                                                    bArrDigest2 = null;
                                                                                                } else {
                                                                                                    bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                                }
                                                                                                bArr7 = bArrDigest2;
                                                                                            }
                                                                                            arrayList5 = new ArrayList(4);
                                                                                            arrayList5.add(e(bArr5));
                                                                                            arrayList5.add(new byte[]{1, 1, -1});
                                                                                            arrayList5.add(new byte[]{10, 1, 0});
                                                                                            if (iIntValue < 3) {
                                                                                                arrayList5.add(e(bArr7));
                                                                                            } else {
                                                                                                arrayList5.add(e(bArr7));
                                                                                            }
                                                                                            treeMap.put(704, c(704, g(arrayList5)));
                                                                                            str5 = null;
                                                                                            obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                            if (obj instanceof String) {
                                                                                                str6 = (String) obj;
                                                                                            } else {
                                                                                                str6 = str5;
                                                                                            }
                                                                                            iArrM = m(str6, 20261105);
                                                                                            if (iArrM != null) {
                                                                                                i9 = iArrM[0];
                                                                                                i8 = iArrM[1];
                                                                                            } else {
                                                                                                i8 = 20261105;
                                                                                                i9 = 202611;
                                                                                            }
                                                                                            int i310 = i8;
                                                                                            file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                            if (file.isFile()) {
                                                                                                i9 = i9;
                                                                                                i10 = 170000;
                                                                                                iArr = new int[]{i10, i9, i8, i310};
                                                                                            } else {
                                                                                                i9 = i9;
                                                                                                i10 = 170000;
                                                                                                iArr = new int[]{i10, i9, i8, i310};
                                                                                            }
                                                                                            int i48 = iArr[0];
                                                                                            int i49 = iArr[1];
                                                                                            int i410 = iArr[2];
                                                                                            int i411 = iArr[3];
                                                                                            treeMap.put(705, c(705, d(i48)));
                                                                                            treeMap.put(706, c(706, d(i49)));
                                                                                            treeMap.put(718, c(718, d(i410)));
                                                                                            treeMap.put(719, c(719, d(i411)));
                                                                                            n(treeMap, 710, o("BRAND"));
                                                                                            n(treeMap, 711, o("DEVICE"));
                                                                                            n(treeMap, 712, o("PRODUCT"));
                                                                                            n(treeMap, 716, o("MANUFACTURER"));
                                                                                            n(treeMap, 717, o("MODEL"));
                                                                                            arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                            while (i11 < arrayListA9.size()) {
                                                                                                arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                            }
                                                                                            bArrG2 = g(arrayList4);
                                                                                        }
                                                                                        bArr5 = null;
                                                                                        if (bArr5 == null) {
                                                                                            encoded = x509Certificate2.getEncoded();
                                                                                            if (!k(bArrDigest)) {
                                                                                                bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                            }
                                                                                            bArr5 = bArrDigest;
                                                                                        }
                                                                                        bArr6 = bArrB;
                                                                                        str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                        if (str7 == null) {
                                                                                            bArr7 = null;
                                                                                            break;
                                                                                        }
                                                                                        bArr7 = null;
                                                                                        break;
                                                                                        if (k(bArr6)) {
                                                                                            bArr7 = bArr6;
                                                                                        } else if (!k(bArr7)) {
                                                                                            bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                            if (k(null)) {
                                                                                                bArrDigest2 = null;
                                                                                            } else {
                                                                                                bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                            }
                                                                                            bArr7 = bArrDigest2;
                                                                                        }
                                                                                        arrayList5 = new ArrayList(4);
                                                                                        arrayList5.add(e(bArr5));
                                                                                        arrayList5.add(new byte[]{1, 1, -1});
                                                                                        arrayList5.add(new byte[]{10, 1, 0});
                                                                                        if (iIntValue < 3) {
                                                                                            arrayList5.add(e(bArr7));
                                                                                        } else {
                                                                                            arrayList5.add(e(bArr7));
                                                                                        }
                                                                                        treeMap.put(704, c(704, g(arrayList5)));
                                                                                        str5 = null;
                                                                                        obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                        if (obj instanceof String) {
                                                                                            str6 = (String) obj;
                                                                                        } else {
                                                                                            str6 = str5;
                                                                                        }
                                                                                        iArrM = m(str6, 20261105);
                                                                                        if (iArrM != null) {
                                                                                            i9 = iArrM[0];
                                                                                            i8 = iArrM[1];
                                                                                        } else {
                                                                                            i8 = 20261105;
                                                                                            i9 = 202611;
                                                                                        }
                                                                                        int i311 = i8;
                                                                                        file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                        if (file.isFile()) {
                                                                                            i9 = i9;
                                                                                            i10 = 170000;
                                                                                            iArr = new int[]{i10, i9, i8, i311};
                                                                                        } else {
                                                                                            i9 = i9;
                                                                                            i10 = 170000;
                                                                                            iArr = new int[]{i10, i9, i8, i311};
                                                                                        }
                                                                                        int i412 = iArr[0];
                                                                                        int i413 = iArr[1];
                                                                                        int i414 = iArr[2];
                                                                                        int i415 = iArr[3];
                                                                                        treeMap.put(705, c(705, d(i412)));
                                                                                        treeMap.put(706, c(706, d(i413)));
                                                                                        treeMap.put(718, c(718, d(i414)));
                                                                                        treeMap.put(719, c(719, d(i415)));
                                                                                        n(treeMap, 710, o("BRAND"));
                                                                                        n(treeMap, 711, o("DEVICE"));
                                                                                        n(treeMap, 712, o("PRODUCT"));
                                                                                        n(treeMap, 716, o("MANUFACTURER"));
                                                                                        n(treeMap, 717, o("MODEL"));
                                                                                        arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                        while (i11 < arrayListA9.size()) {
                                                                                            arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                        }
                                                                                        bArrG2 = g(arrayList4);
                                                                                    } else {
                                                                                        bArrB = null;
                                                                                        aVarD = null;
                                                                                    }
                                                                                    bArrDigest = null;
                                                                                    extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                    if (extensionValue == null) {
                                                                                        x509Certificate2 = x509Certificate4;
                                                                                        bArr5 = null;
                                                                                        break;
                                                                                    }
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr5 = null;
                                                                                    break;
                                                                                    if (bArr5 == null) {
                                                                                        encoded = x509Certificate2.getEncoded();
                                                                                        if (!k(bArrDigest)) {
                                                                                            bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                        }
                                                                                        bArr5 = bArrDigest;
                                                                                    }
                                                                                    bArr6 = bArrB;
                                                                                    str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                    if (str7 == null) {
                                                                                        bArr7 = null;
                                                                                        break;
                                                                                    }
                                                                                    bArr7 = null;
                                                                                    break;
                                                                                    if (k(bArr6)) {
                                                                                        bArr7 = bArr6;
                                                                                    } else if (!k(bArr7)) {
                                                                                        bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                        if (k(null)) {
                                                                                            bArrDigest2 = null;
                                                                                        } else {
                                                                                            bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                        }
                                                                                        bArr7 = bArrDigest2;
                                                                                    }
                                                                                    arrayList5 = new ArrayList(4);
                                                                                    arrayList5.add(e(bArr5));
                                                                                    arrayList5.add(new byte[]{1, 1, -1});
                                                                                    arrayList5.add(new byte[]{10, 1, 0});
                                                                                    if (iIntValue < 3) {
                                                                                        arrayList5.add(e(bArr7));
                                                                                    } else {
                                                                                        arrayList5.add(e(bArr7));
                                                                                    }
                                                                                    treeMap.put(704, c(704, g(arrayList5)));
                                                                                    str5 = null;
                                                                                    obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                    if (obj instanceof String) {
                                                                                        str6 = (String) obj;
                                                                                    } else {
                                                                                        str6 = str5;
                                                                                    }
                                                                                    iArrM = m(str6, 20261105);
                                                                                    if (iArrM != null) {
                                                                                        i9 = iArrM[0];
                                                                                        i8 = iArrM[1];
                                                                                    } else {
                                                                                        i8 = 20261105;
                                                                                        i9 = 202611;
                                                                                    }
                                                                                    int i312 = i8;
                                                                                    file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                    if (file.isFile()) {
                                                                                        i9 = i9;
                                                                                        i10 = 170000;
                                                                                        iArr = new int[]{i10, i9, i8, i312};
                                                                                    } else {
                                                                                        i9 = i9;
                                                                                        i10 = 170000;
                                                                                        iArr = new int[]{i10, i9, i8, i312};
                                                                                    }
                                                                                    int i416 = iArr[0];
                                                                                    int i417 = iArr[1];
                                                                                    int i418 = iArr[2];
                                                                                    int i419 = iArr[3];
                                                                                    treeMap.put(705, c(705, d(i416)));
                                                                                    treeMap.put(706, c(706, d(i417)));
                                                                                    treeMap.put(718, c(718, d(i418)));
                                                                                    treeMap.put(719, c(719, d(i419)));
                                                                                    n(treeMap, 710, o("BRAND"));
                                                                                    n(treeMap, 711, o("DEVICE"));
                                                                                    n(treeMap, 712, o("PRODUCT"));
                                                                                    n(treeMap, 716, o("MANUFACTURER"));
                                                                                    n(treeMap, 717, o("MODEL"));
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
                                                                                while (i6 < 7) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i6)).c());
                                                                                }
                                                                                a aVar6 = (a) arrayListA9.get(7);
                                                                                treeMap = new TreeMap();
                                                                                arrayListA = aVar6.a();
                                                                                size = arrayListA.size();
                                                                                i7 = 0;
                                                                                while (i7 < size) {
                                                                                    Object obj3 = arrayListA.get(i7);
                                                                                    i7++;
                                                                                    ArrayList arrayList9 = arrayListA;
                                                                                    a aVar7 = (a) obj3;
                                                                                    treeMap.put(Integer.valueOf(aVar7.f), aVar7.c());
                                                                                    size = size;
                                                                                    arrayListA = arrayList9;
                                                                                }
                                                                                if (treeMap.containsKey(704)) {
                                                                                    aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                    arrayListA2 = aVarD.a();
                                                                                    if (arrayListA2.isEmpty()) {
                                                                                        arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                        bVar = bVar;
                                                                                        if (arrayListA3.size() >= 1) {
                                                                                            i14 = 4;
                                                                                        } else {
                                                                                            i14 = 4;
                                                                                        }
                                                                                        if (arrayListA3.size() >= i14) {
                                                                                            bArrDigest = bArrB2;
                                                                                            aVarD = aVarD;
                                                                                            bArrB = null;
                                                                                        } else {
                                                                                            bArrDigest = bArrB2;
                                                                                            aVarD = aVarD;
                                                                                            bArrB = null;
                                                                                        }
                                                                                    } else {
                                                                                        bArrB = null;
                                                                                    }
                                                                                    extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                    if (extensionValue == null) {
                                                                                        x509Certificate2 = x509Certificate4;
                                                                                        bArr5 = null;
                                                                                        break;
                                                                                    }
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr5 = null;
                                                                                    break;
                                                                                    if (bArr5 == null) {
                                                                                        encoded = x509Certificate2.getEncoded();
                                                                                        if (!k(bArrDigest)) {
                                                                                            bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                        }
                                                                                        bArr5 = bArrDigest;
                                                                                    }
                                                                                    bArr6 = bArrB;
                                                                                    str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                    if (str7 == null) {
                                                                                        bArr7 = null;
                                                                                        break;
                                                                                    }
                                                                                    bArr7 = null;
                                                                                    break;
                                                                                    if (k(bArr6)) {
                                                                                        bArr7 = bArr6;
                                                                                    } else if (!k(bArr7)) {
                                                                                        bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                        if (k(null)) {
                                                                                            bArrDigest2 = null;
                                                                                        } else {
                                                                                            bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                        }
                                                                                        bArr7 = bArrDigest2;
                                                                                    }
                                                                                    arrayList5 = new ArrayList(4);
                                                                                    arrayList5.add(e(bArr5));
                                                                                    arrayList5.add(new byte[]{1, 1, -1});
                                                                                    arrayList5.add(new byte[]{10, 1, 0});
                                                                                    if (iIntValue < 3) {
                                                                                        arrayList5.add(e(bArr7));
                                                                                    } else {
                                                                                        arrayList5.add(e(bArr7));
                                                                                    }
                                                                                    treeMap.put(704, c(704, g(arrayList5)));
                                                                                    str5 = null;
                                                                                    obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                    if (obj instanceof String) {
                                                                                        str6 = (String) obj;
                                                                                    } else {
                                                                                        str6 = str5;
                                                                                    }
                                                                                    iArrM = m(str6, 20261105);
                                                                                    if (iArrM != null) {
                                                                                        i9 = iArrM[0];
                                                                                        i8 = iArrM[1];
                                                                                    } else {
                                                                                        i8 = 20261105;
                                                                                        i9 = 202611;
                                                                                    }
                                                                                    int i313 = i8;
                                                                                    file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                    if (file.isFile()) {
                                                                                        i9 = i9;
                                                                                        i10 = 170000;
                                                                                        iArr = new int[]{i10, i9, i8, i313};
                                                                                    } else {
                                                                                        i9 = i9;
                                                                                        i10 = 170000;
                                                                                        iArr = new int[]{i10, i9, i8, i313};
                                                                                    }
                                                                                    int i4110 = iArr[0];
                                                                                    int i4111 = iArr[1];
                                                                                    int i4112 = iArr[2];
                                                                                    int i4113 = iArr[3];
                                                                                    treeMap.put(705, c(705, d(i4110)));
                                                                                    treeMap.put(706, c(706, d(i4111)));
                                                                                    treeMap.put(718, c(718, d(i4112)));
                                                                                    treeMap.put(719, c(719, d(i4113)));
                                                                                    n(treeMap, 710, o("BRAND"));
                                                                                    n(treeMap, 711, o("DEVICE"));
                                                                                    n(treeMap, 712, o("PRODUCT"));
                                                                                    n(treeMap, 716, o("MANUFACTURER"));
                                                                                    n(treeMap, 717, o("MODEL"));
                                                                                    arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                    while (i11 < arrayListA9.size()) {
                                                                                        arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                    }
                                                                                    bArrG2 = g(arrayList4);
                                                                                } else {
                                                                                    bArrB = null;
                                                                                    aVarD = null;
                                                                                }
                                                                                bArrDigest = null;
                                                                                extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                if (extensionValue == null) {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr5 = null;
                                                                                    break;
                                                                                }
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr5 = null;
                                                                                break;
                                                                                if (bArr5 == null) {
                                                                                    encoded = x509Certificate2.getEncoded();
                                                                                    if (!k(bArrDigest)) {
                                                                                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                    }
                                                                                    bArr5 = bArrDigest;
                                                                                }
                                                                                bArr6 = bArrB;
                                                                                str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                if (str7 == null) {
                                                                                    bArr7 = null;
                                                                                    break;
                                                                                }
                                                                                bArr7 = null;
                                                                                break;
                                                                                if (k(bArr6)) {
                                                                                    bArr7 = bArr6;
                                                                                } else if (!k(bArr7)) {
                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                    if (k(null)) {
                                                                                        bArrDigest2 = null;
                                                                                    } else {
                                                                                        bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                    }
                                                                                    bArr7 = bArrDigest2;
                                                                                }
                                                                                arrayList5 = new ArrayList(4);
                                                                                arrayList5.add(e(bArr5));
                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                if (iIntValue < 3) {
                                                                                    arrayList5.add(e(bArr7));
                                                                                } else {
                                                                                    arrayList5.add(e(bArr7));
                                                                                }
                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                str5 = null;
                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                if (obj instanceof String) {
                                                                                    str6 = (String) obj;
                                                                                } else {
                                                                                    str6 = str5;
                                                                                }
                                                                                iArrM = m(str6, 20261105);
                                                                                if (iArrM != null) {
                                                                                    i9 = iArrM[0];
                                                                                    i8 = iArrM[1];
                                                                                } else {
                                                                                    i8 = 20261105;
                                                                                    i9 = 202611;
                                                                                }
                                                                                int i314 = i8;
                                                                                file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                if (file.isFile()) {
                                                                                    i9 = i9;
                                                                                    i10 = 170000;
                                                                                    iArr = new int[]{i10, i9, i8, i314};
                                                                                } else {
                                                                                    i9 = i9;
                                                                                    i10 = 170000;
                                                                                    iArr = new int[]{i10, i9, i8, i314};
                                                                                }
                                                                                int i4114 = iArr[0];
                                                                                int i4115 = iArr[1];
                                                                                int i4116 = iArr[2];
                                                                                int i4117 = iArr[3];
                                                                                treeMap.put(705, c(705, d(i4114)));
                                                                                treeMap.put(706, c(706, d(i4115)));
                                                                                treeMap.put(718, c(718, d(i4116)));
                                                                                treeMap.put(719, c(719, d(i4117)));
                                                                                n(treeMap, 710, o("BRAND"));
                                                                                n(treeMap, 711, o("DEVICE"));
                                                                                n(treeMap, 712, o("PRODUCT"));
                                                                                n(treeMap, 716, o("MANUFACTURER"));
                                                                                n(treeMap, 717, o("MODEL"));
                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                while (i11 < arrayListA9.size()) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                }
                                                                                bArrG2 = g(arrayList4);
                                                                            }
                                                                            bArrC2 = ((a) arrayListA9.get(2)).c();
                                                                            arrayList4.add(bArrC2);
                                                                            while (i6 < 7) {
                                                                                arrayList4.add(((a) arrayListA9.get(i6)).c());
                                                                            }
                                                                            a aVar8 = (a) arrayListA9.get(7);
                                                                            treeMap = new TreeMap();
                                                                            arrayListA = aVar8.a();
                                                                            size = arrayListA.size();
                                                                            i7 = 0;
                                                                            while (i7 < size) {
                                                                                Object obj4 = arrayListA.get(i7);
                                                                                i7++;
                                                                                ArrayList arrayList10 = arrayListA;
                                                                                a aVar9 = (a) obj4;
                                                                                treeMap.put(Integer.valueOf(aVar9.f), aVar9.c());
                                                                                size = size;
                                                                                arrayListA = arrayList10;
                                                                            }
                                                                            if (treeMap.containsKey(704)) {
                                                                                aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                                arrayListA2 = aVarD.a();
                                                                                if (arrayListA2.isEmpty()) {
                                                                                    arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                    bVar = bVar;
                                                                                    if (arrayListA3.size() >= 1) {
                                                                                        i14 = 4;
                                                                                    } else {
                                                                                        i14 = 4;
                                                                                    }
                                                                                    if (arrayListA3.size() >= i14) {
                                                                                        bArrDigest = bArrB2;
                                                                                        aVarD = aVarD;
                                                                                        bArrB = null;
                                                                                    } else {
                                                                                        bArrDigest = bArrB2;
                                                                                        aVarD = aVarD;
                                                                                        bArrB = null;
                                                                                    }
                                                                                } else {
                                                                                    bArrB = null;
                                                                                }
                                                                                extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                                if (extensionValue == null) {
                                                                                    x509Certificate2 = x509Certificate4;
                                                                                    bArr5 = null;
                                                                                    break;
                                                                                }
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr5 = null;
                                                                                break;
                                                                                if (bArr5 == null) {
                                                                                    encoded = x509Certificate2.getEncoded();
                                                                                    if (!k(bArrDigest)) {
                                                                                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                    }
                                                                                    bArr5 = bArrDigest;
                                                                                }
                                                                                bArr6 = bArrB;
                                                                                str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                                if (str7 == null) {
                                                                                    bArr7 = null;
                                                                                    break;
                                                                                }
                                                                                bArr7 = null;
                                                                                break;
                                                                                if (k(bArr6)) {
                                                                                    bArr7 = bArr6;
                                                                                } else if (!k(bArr7)) {
                                                                                    bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                    if (k(null)) {
                                                                                        bArrDigest2 = null;
                                                                                    } else {
                                                                                        bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                    }
                                                                                    bArr7 = bArrDigest2;
                                                                                }
                                                                                arrayList5 = new ArrayList(4);
                                                                                arrayList5.add(e(bArr5));
                                                                                arrayList5.add(new byte[]{1, 1, -1});
                                                                                arrayList5.add(new byte[]{10, 1, 0});
                                                                                if (iIntValue < 3) {
                                                                                    arrayList5.add(e(bArr7));
                                                                                } else {
                                                                                    arrayList5.add(e(bArr7));
                                                                                }
                                                                                treeMap.put(704, c(704, g(arrayList5)));
                                                                                str5 = null;
                                                                                obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                                if (obj instanceof String) {
                                                                                    str6 = (String) obj;
                                                                                } else {
                                                                                    str6 = str5;
                                                                                }
                                                                                iArrM = m(str6, 20261105);
                                                                                if (iArrM != null) {
                                                                                    i9 = iArrM[0];
                                                                                    i8 = iArrM[1];
                                                                                } else {
                                                                                    i8 = 20261105;
                                                                                    i9 = 202611;
                                                                                }
                                                                                int i315 = i8;
                                                                                file = new File("/data/misc/oplus_hal/patch.txt");
                                                                                if (file.isFile()) {
                                                                                    i9 = i9;
                                                                                    i10 = 170000;
                                                                                    iArr = new int[]{i10, i9, i8, i315};
                                                                                } else {
                                                                                    i9 = i9;
                                                                                    i10 = 170000;
                                                                                    iArr = new int[]{i10, i9, i8, i315};
                                                                                }
                                                                                int i4118 = iArr[0];
                                                                                int i4119 = iArr[1];
                                                                                int i41110 = iArr[2];
                                                                                int i41111 = iArr[3];
                                                                                treeMap.put(705, c(705, d(i4118)));
                                                                                treeMap.put(706, c(706, d(i4119)));
                                                                                treeMap.put(718, c(718, d(i41110)));
                                                                                treeMap.put(719, c(719, d(i41111)));
                                                                                n(treeMap, 710, o("BRAND"));
                                                                                n(treeMap, 711, o("DEVICE"));
                                                                                n(treeMap, 712, o("PRODUCT"));
                                                                                n(treeMap, 716, o("MANUFACTURER"));
                                                                                n(treeMap, 717, o("MODEL"));
                                                                                arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                                while (i11 < arrayListA9.size()) {
                                                                                    arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                                }
                                                                                bArrG2 = g(arrayList4);
                                                                            } else {
                                                                                bArrB = null;
                                                                                aVarD = null;
                                                                            }
                                                                            bArrDigest = null;
                                                                            extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                            if (extensionValue == null) {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr5 = null;
                                                                                break;
                                                                            }
                                                                            x509Certificate2 = x509Certificate4;
                                                                            bArr5 = null;
                                                                            break;
                                                                            if (bArr5 == null) {
                                                                                encoded = x509Certificate2.getEncoded();
                                                                                if (!k(bArrDigest)) {
                                                                                    bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                }
                                                                                bArr5 = bArrDigest;
                                                                            }
                                                                            bArr6 = bArrB;
                                                                            str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                            if (str7 == null) {
                                                                                bArr7 = null;
                                                                                break;
                                                                            }
                                                                            bArr7 = null;
                                                                            break;
                                                                            if (k(bArr6)) {
                                                                                bArr7 = bArr6;
                                                                            } else if (!k(bArr7)) {
                                                                                bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                if (k(null)) {
                                                                                    bArrDigest2 = null;
                                                                                } else {
                                                                                    bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                }
                                                                                bArr7 = bArrDigest2;
                                                                            }
                                                                            arrayList5 = new ArrayList(4);
                                                                            arrayList5.add(e(bArr5));
                                                                            arrayList5.add(new byte[]{1, 1, -1});
                                                                            arrayList5.add(new byte[]{10, 1, 0});
                                                                            if (iIntValue < 3) {
                                                                                arrayList5.add(e(bArr7));
                                                                            } else {
                                                                                arrayList5.add(e(bArr7));
                                                                            }
                                                                            treeMap.put(704, c(704, g(arrayList5)));
                                                                            str5 = null;
                                                                            obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                            if (obj instanceof String) {
                                                                                str6 = (String) obj;
                                                                            } else {
                                                                                str6 = str5;
                                                                            }
                                                                            iArrM = m(str6, 20261105);
                                                                            if (iArrM != null) {
                                                                                i9 = iArrM[0];
                                                                                i8 = iArrM[1];
                                                                            } else {
                                                                                i8 = 20261105;
                                                                                i9 = 202611;
                                                                            }
                                                                            int i316 = i8;
                                                                            file = new File("/data/misc/oplus_hal/patch.txt");
                                                                            if (file.isFile()) {
                                                                                i9 = i9;
                                                                                i10 = 170000;
                                                                                iArr = new int[]{i10, i9, i8, i316};
                                                                            } else {
                                                                                i9 = i9;
                                                                                i10 = 170000;
                                                                                iArr = new int[]{i10, i9, i8, i316};
                                                                            }
                                                                            int i41112 = iArr[0];
                                                                            int i41113 = iArr[1];
                                                                            int i41114 = iArr[2];
                                                                            int i41115 = iArr[3];
                                                                            treeMap.put(705, c(705, d(i41112)));
                                                                            treeMap.put(706, c(706, d(i41113)));
                                                                            treeMap.put(718, c(718, d(i41114)));
                                                                            treeMap.put(719, c(719, d(i41115)));
                                                                            n(treeMap, 710, o("BRAND"));
                                                                            n(treeMap, 711, o("DEVICE"));
                                                                            n(treeMap, 712, o("PRODUCT"));
                                                                            n(treeMap, 716, o("MANUFACTURER"));
                                                                            n(treeMap, 717, o("MODEL"));
                                                                            arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                            while (i11 < arrayListA9.size()) {
                                                                                arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                            }
                                                                            bArrG2 = g(arrayList4);
                                                                        }
                                                                        if (treeMap.containsKey(704)) {
                                                                            aVarD = a.d(0, (byte[]) treeMap.get(704));
                                                                            arrayListA2 = aVarD.a();
                                                                            if (arrayListA2.isEmpty()) {
                                                                                arrayListA3 = ((a) arrayListA2.get(0)).a();
                                                                                bVar = bVar;
                                                                                if (arrayListA3.size() >= 1) {
                                                                                    i14 = 4;
                                                                                } else {
                                                                                    i14 = 4;
                                                                                }
                                                                                if (arrayListA3.size() >= i14) {
                                                                                    bArrDigest = bArrB2;
                                                                                    aVarD = aVarD;
                                                                                    bArrB = null;
                                                                                } else {
                                                                                    bArrDigest = bArrB2;
                                                                                    aVarD = aVarD;
                                                                                    bArrB = null;
                                                                                }
                                                                            } else {
                                                                                bArrB = null;
                                                                            }
                                                                            extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                                            if (extensionValue == null) {
                                                                                x509Certificate2 = x509Certificate4;
                                                                                bArr5 = null;
                                                                                break;
                                                                            }
                                                                            x509Certificate2 = x509Certificate4;
                                                                            bArr5 = null;
                                                                            break;
                                                                            if (bArr5 == null) {
                                                                                encoded = x509Certificate2.getEncoded();
                                                                                if (!k(bArrDigest)) {
                                                                                    bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                                                }
                                                                                bArr5 = bArrDigest;
                                                                            }
                                                                            bArr6 = bArrB;
                                                                            str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                            if (str7 == null) {
                                                                                bArr7 = null;
                                                                                break;
                                                                            }
                                                                            bArr7 = null;
                                                                            break;
                                                                            if (k(bArr6)) {
                                                                                bArr7 = bArr6;
                                                                            } else if (!k(bArr7)) {
                                                                                bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                                                if (k(null)) {
                                                                                    bArrDigest2 = null;
                                                                                } else {
                                                                                    bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                                                }
                                                                                bArr7 = bArrDigest2;
                                                                            }
                                                                            arrayList5 = new ArrayList(4);
                                                                            arrayList5.add(e(bArr5));
                                                                            arrayList5.add(new byte[]{1, 1, -1});
                                                                            arrayList5.add(new byte[]{10, 1, 0});
                                                                            if (iIntValue < 3) {
                                                                                arrayList5.add(e(bArr7));
                                                                            } else {
                                                                                arrayList5.add(e(bArr7));
                                                                            }
                                                                            treeMap.put(704, c(704, g(arrayList5)));
                                                                            str5 = null;
                                                                            obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                            if (obj instanceof String) {
                                                                                str6 = (String) obj;
                                                                            } else {
                                                                                str6 = str5;
                                                                            }
                                                                            iArrM = m(str6, 20261105);
                                                                            if (iArrM != null) {
                                                                                i9 = iArrM[0];
                                                                                i8 = iArrM[1];
                                                                            } else {
                                                                                i8 = 20261105;
                                                                                i9 = 202611;
                                                                            }
                                                                            int i317 = i8;
                                                                            file = new File("/data/misc/oplus_hal/patch.txt");
                                                                            if (file.isFile()) {
                                                                                i9 = i9;
                                                                                i10 = 170000;
                                                                                iArr = new int[]{i10, i9, i8, i317};
                                                                            } else {
                                                                                i9 = i9;
                                                                                i10 = 170000;
                                                                                iArr = new int[]{i10, i9, i8, i317};
                                                                            }
                                                                            int i41116 = iArr[0];
                                                                            int i41117 = iArr[1];
                                                                            int i41118 = iArr[2];
                                                                            int i41119 = iArr[3];
                                                                            treeMap.put(705, c(705, d(i41116)));
                                                                            treeMap.put(706, c(706, d(i41117)));
                                                                            treeMap.put(718, c(718, d(i41118)));
                                                                            treeMap.put(719, c(719, d(i41119)));
                                                                            n(treeMap, 710, o("BRAND"));
                                                                            n(treeMap, 711, o("DEVICE"));
                                                                            n(treeMap, 712, o("PRODUCT"));
                                                                            n(treeMap, 716, o("MANUFACTURER"));
                                                                            n(treeMap, 717, o("MODEL"));
                                                                            arrayList4.add(g(new ArrayList(treeMap.values())));
                                                                            while (i11 < arrayListA9.size()) {
                                                                                arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                                            }
                                                                            bArrG2 = g(arrayList4);
                                                                        } else {
                                                                            bArrB = null;
                                                                            aVarD = null;
                                                                        }
                                                                        obj = Class.forName("android.os.Build$VERSION").getField("SECURITY_PATCH").get(null);
                                                                        if (obj instanceof String) {
                                                                            str6 = (String) obj;
                                                                        } else {
                                                                            str6 = str5;
                                                                        }
                                                                    } catch (Throwable unused8) {
                                                                    }
                                                                    str7 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "ro.boot.vbmeta.digest", "");
                                                                    if (str7 == null) {
                                                                        bArr7 = null;
                                                                        break;
                                                                    }
                                                                    bArr7 = null;
                                                                    break;
                                                                } catch (Throwable unused9) {
                                                                }
                                                                bArr6 = bArrB;
                                                            } catch (Throwable unused10) {
                                                                bArr6 = bArrB;
                                                            }
                                                            extensionValue = x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30");
                                                            if (extensionValue == null) {
                                                                x509Certificate2 = x509Certificate4;
                                                                bArr5 = null;
                                                                break;
                                                            }
                                                            x509Certificate2 = x509Certificate4;
                                                            bArr5 = null;
                                                            break;
                                                        } catch (Throwable unused11) {
                                                        }
                                                        str5 = null;
                                                    } catch (Throwable unused12) {
                                                        str5 = null;
                                                    }
                                                    iIntValue = 3;
                                                    if (x509Certificate4.getExtensionValue("1.3.6.1.4.1.11129.2.1.30") != null) {
                                                        i4 = i21;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    if (a == i21) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        iIntValue = 300;
                                                    }
                                                    z2 = z;
                                                    arrayList4 = new ArrayList(arrayListA9.size());
                                                    i5 = i20;
                                                    arrayList4.add(d(iIntValue));
                                                    arrayList4.add(((a) arrayListA9.get(1)).c());
                                                    if (z2) {
                                                        i3 = i5;
                                                        bArrC2 = ((a) arrayListA9.get(2)).c();
                                                    } else {
                                                        i3 = i5;
                                                        bArrC2 = ((a) arrayListA9.get(2)).c();
                                                    }
                                                    arrayList4.add(bArrC2);
                                                    while (i6 < 7) {
                                                        arrayList4.add(((a) arrayListA9.get(i6)).c());
                                                    }
                                                    a aVar10 = (a) arrayListA9.get(7);
                                                    treeMap = new TreeMap();
                                                    arrayListA = aVar10.a();
                                                    size = arrayListA.size();
                                                    i7 = 0;
                                                    while (i7 < size) {
                                                        Object obj5 = arrayListA.get(i7);
                                                        i7++;
                                                        ArrayList arrayList11 = arrayListA;
                                                        a aVar11 = (a) obj5;
                                                        treeMap.put(Integer.valueOf(aVar11.f), aVar11.c());
                                                        size = size;
                                                        arrayListA = arrayList11;
                                                    }
                                                    bArrDigest = null;
                                                    if (bArr5 == null) {
                                                        encoded = x509Certificate2.getEncoded();
                                                        if (!k(bArrDigest)) {
                                                            bArrDigest = MessageDigest.getInstance("SHA-256").digest(encoded);
                                                        }
                                                        bArr5 = bArrDigest;
                                                    }
                                                    if (k(bArr6)) {
                                                        bArr7 = bArr6;
                                                    } else if (!k(bArr7)) {
                                                        bytes = "cos_verified_boot_hash_v1".getBytes(StandardCharsets.UTF_8);
                                                        if (k(null)) {
                                                            bArrDigest2 = null;
                                                        } else {
                                                            bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bytes);
                                                        }
                                                        bArr7 = bArrDigest2;
                                                    }
                                                    arrayList5 = new ArrayList(4);
                                                    arrayList5.add(e(bArr5));
                                                    arrayList5.add(new byte[]{1, 1, -1});
                                                    arrayList5.add(new byte[]{10, 1, 0});
                                                    if (iIntValue < 3) {
                                                        arrayList5.add(e(bArr7));
                                                    } else {
                                                        arrayList5.add(e(bArr7));
                                                    }
                                                    treeMap.put(704, c(704, g(arrayList5)));
                                                    iArrM = m(str6, 20261105);
                                                    if (iArrM != null) {
                                                        i9 = iArrM[0];
                                                        i8 = iArrM[1];
                                                    } else {
                                                        i8 = 20261105;
                                                        i9 = 202611;
                                                    }
                                                    int i318 = i8;
                                                    file = new File("/data/misc/oplus_hal/patch.txt");
                                                    if (file.isFile()) {
                                                        i9 = i9;
                                                        i10 = 170000;
                                                        iArr = new int[]{i10, i9, i8, i318};
                                                    } else {
                                                        i9 = i9;
                                                        i10 = 170000;
                                                        iArr = new int[]{i10, i9, i8, i318};
                                                    }
                                                    int i411110 = iArr[0];
                                                    int i411111 = iArr[1];
                                                    int i411112 = iArr[2];
                                                    int i411113 = iArr[3];
                                                    treeMap.put(705, c(705, d(i411110)));
                                                    treeMap.put(706, c(706, d(i411111)));
                                                    treeMap.put(718, c(718, d(i411112)));
                                                    treeMap.put(719, c(719, d(i411113)));
                                                    n(treeMap, 710, o("BRAND"));
                                                    n(treeMap, 711, o("DEVICE"));
                                                    n(treeMap, 712, o("PRODUCT"));
                                                    n(treeMap, 716, o("MANUFACTURER"));
                                                    n(treeMap, 717, o("MODEL"));
                                                    arrayList4.add(g(new ArrayList(treeMap.values())));
                                                    while (i11 < arrayListA9.size()) {
                                                        arrayList4.add(((a) arrayListA9.get(i11)).c());
                                                    }
                                                    bArrG2 = g(arrayList4);
                                                }
                                                ArrayList arrayList12 = new ArrayList();
                                                for (int i50 = 0; i50 < size3; i50++) {
                                                    arrayList12.add(((a) arrayListA8.get(i50)).c());
                                                }
                                                arrayList12.add(e(bArrG2));
                                                arrayList7.add(g(arrayList12));
                                            } else {
                                                x509Certificate2 = x509Certificate4;
                                                arrayList3 = arrayListA5;
                                                str4 = str8;
                                                bVar = bVar;
                                                bArr4 = bArrG3;
                                                str9 = str9;
                                                bArr = bArr;
                                                arrayList6 = arrayList6;
                                                arrayListA7 = arrayListA7;
                                                size2 = size2;
                                                i3 = i20;
                                                if ("2.5.29.35".equals(strA)) {
                                                    ArrayList arrayList13 = new ArrayList();
                                                    arrayList13.add(((a) arrayListA8.get(0)).c());
                                                    if (arrayListA8.size() == 3) {
                                                        arrayList13.add(((a) arrayListA8.get(1)).c());
                                                    }
                                                    arrayList13.add(e(bArr4));
                                                    arrayList7.add(g(arrayList13));
                                                    i23 = 1;
                                                } else {
                                                    arrayList7.add(aVar3.c());
                                                }
                                            }
                                            arrayList6 = arrayList6;
                                            arrayListA5 = arrayList3;
                                            str8 = str4;
                                            bArrG3 = bArr4;
                                            i20 = i3;
                                            str9 = str9;
                                            bArr = bArr;
                                            size2 = size2;
                                            arrayListA7 = arrayListA7;
                                            bVar = bVar;
                                            x509Certificate4 = x509Certificate2;
                                            i21 = 1;
                                        }
                                    }
                                    x509Certificate = x509Certificate4;
                                    arrayList = arrayListA5;
                                    str2 = str8;
                                    bVar2 = bVar;
                                    bArr2 = bArrG3;
                                    str3 = str9;
                                    bArr3 = bArr;
                                    arrayList2 = arrayList6;
                                    i2 = i20;
                                    if (i23 == 0) {
                                        arrayList7.add(g(Arrays.asList(f("2.5.29.35"), e(bArr2))));
                                    }
                                    bArrC = c(3, g(arrayList7));
                                }
                                arrayList2.add(bArrC);
                                z3 = true;
                            }
                            arrayList6 = arrayList2;
                            arrayListA5 = arrayList;
                            str8 = str2;
                            bArrG3 = bArr2;
                            i19 = i2;
                            str9 = str3;
                            bArr = bArr3;
                            bVar = bVar2;
                            x509Certificate4 = x509Certificate;
                            i15 = 0;
                            i16 = 1;
                        }
                        b bVar3 = bVar;
                        byte[] bArr13 = bArrG3;
                        String str12 = str9;
                        byte[] bArr14 = bArr;
                        ArrayList arrayList14 = arrayList6;
                        if (!z3) {
                            arrayList14.add(c(3, g(Arrays.asList(g(Arrays.asList(f("2.5.29.35"), e(bArr13)))))));
                        }
                        byte[] bArrG4 = g(arrayList14);
                        Signature signature = Signature.getInstance(str12);
                        signature.initSign(bVar3.b);
                        signature.update(bArrG4);
                        byte[] bArrSign = signature.sign();
                        byte[] bArr15 = new byte[bArrSign.length + 1];
                        bArr15[0] = 0;
                        System.arraycopy(bArrSign, 0, bArr15, 1, bArrSign.length);
                        X509Certificate x509Certificate5 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(g(Arrays.asList(bArrG4, bArr14, h(new byte[]{3}, bArr15)))));
                        Certificate[] certificateArr2 = new Certificate[bVar3.c.size() + 1];
                        certificateArr2[0] = x509Certificate5;
                        int i51 = 0;
                        while (i51 < bVar3.c.size()) {
                            int i52 = i51 + 1;
                            certificateArr2[i52] = (Certificate) bVar3.c.get(i51);
                            i51 = i52;
                        }
                        return certificateArr2;
                    }
                }
            }
        }
        return certificateArr;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x019c  */
    public static c l(File file) throws Exception {
        String str;
        PrivateKey privateKeyGeneratePrivate;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    try {
                        fileInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                fileInputStream.close();
                String str2 = new String(byteArray, StandardCharsets.UTF_8);
                StringBuilder sb = new StringBuilder(str2.length());
                for (int i2 = 0; i2 < str2.length(); i2++) {
                    char cCharAt = str2.charAt(i2);
                    if (cCharAt != 65279 && cCharAt != 8203 && cCharAt != 8204 && cCharAt != 8205 && cCharAt != 8288 && cCharAt != 173) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder(string.length());
                int i3 = 0;
                while (i3 < string.length()) {
                    int iIndexOf = string.indexOf("<!--", i3);
                    if (iIndexOf < 0) {
                        sb2.append((CharSequence) string, i3, string.length());
                        break;
                    }
                    sb2.append((CharSequence) string, i3, iIndexOf);
                    int iIndexOf2 = string.indexOf("-->", iIndexOf + 4);
                    if (iIndexOf2 < 0) {
                        break;
                    }
                    i3 = iIndexOf2 + 3;
                }
                String strTrim = sb2.toString().trim();
                DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
                documentBuilderFactoryNewInstance.setNamespaceAware(false);
                try {
                    documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                    documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
                    documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
                } catch (Throwable unused) {
                }
                NodeList elementsByTagName = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new ByteArrayInputStream(strTrim.getBytes(StandardCharsets.UTF_8))).getElementsByTagName("Key");
                ArrayList arrayList = new ArrayList();
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                for (int i4 = 0; i4 < elementsByTagName.getLength(); i4++) {
                    Element element = (Element) elementsByTagName.item(i4);
                    String str3 = element.getAttribute("algorithm").trim().toLowerCase(Locale.ROOT).contains("rsa") ? "RSA" : "EC";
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
                                privateKeyGeneratePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(s(bArrB)));
                            } else if (zContains2) {
                                privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(r(bArrB)));
                            } else {
                                try {
                                    ArrayList arrayListA = a.d(0, bArrB).a();
                                    if (arrayListA.size() >= 2) {
                                        ArrayList arrayListA2 = ((a) arrayListA.get(1)).a();
                                        if (arrayListA2.isEmpty()) {
                                            str = str3;
                                        } else {
                                            String strA = a(((a) arrayListA2.get(0)).b());
                                            if ("1.2.840.10045.2.1".equals(strA)) {
                                                str = "EC";
                                            } else if ("1.2.840.113549.1.1.1".equals(strA)) {
                                                str = "RSA";
                                            } else {
                                                str = str3;
                                            }
                                        }
                                    } else {
                                        str = str3;
                                    }
                                } catch (Exception unused2) {
                                }
                                try {
                                    privateKeyGeneratePrivate = KeyFactory.getInstance(str).generatePrivate(new PKCS8EncodedKeySpec(bArrB));
                                } catch (Exception e2) {
                                    if ("EC".equals(str3)) {
                                        privateKeyGeneratePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(s(bArrB)));
                                    } else if ("RSA".equals(str3)) {
                                        privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(r(bArrB)));
                                    } else {
                                        throw e2;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        NodeList elementsByTagName3 = element.getElementsByTagName("Certificate");
                        for (int i5 = 0; i5 < elementsByTagName3.getLength(); i5++) {
                            byte[] bArrB2 = b(elementsByTagName3.item(i5).getTextContent());
                            if (bArrB2.length > 0) {
                                arrayList2.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrB2)));
                            }
                        }
                        if (privateKeyGeneratePrivate != null && !arrayList2.isEmpty()) {
                            arrayList.add(new b(str3, privateKeyGeneratePrivate, arrayList2));
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    throw new IllegalStateException("No valid Key entries found in keybox: ".concat(String.valueOf(file)));
                }
                return new c(arrayList);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream.close();
            throw th4;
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

    public static byte[] s(byte[] bArr) {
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

    public static byte[] r(byte[] bArr) throws IOException {
        return g(Arrays.asList(d(0L), g(Arrays.asList(f("1.2.840.113549.1.1.1"), new byte[]{5, 0})), e(bArr)));
    }

    public static int[] m(String str, int i) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        if (lowerCase.isEmpty()) {
            return null;
        }
        if ("today".equals(lowerCase)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            int i2 = Integer.parseInt(simpleDateFormat.format(new Date()));
            return new int[]{i2, (i2 * 100) + 5};
        }
        String strReplace = lowerCase.replace("-", "").replace("/", "").replace(".", "");
        try {
            if (strReplace.length() < 6) {
                return null;
            }
            int i3 = Integer.parseInt(strReplace.substring(0, 6));
            int i4 = i3 % 100;
            if (i3 < 200001 || i4 < 1 || i4 > 12) {
                return null;
            }
            if (strReplace.length() >= 8) {
                int i5 = Integer.parseInt(strReplace.substring(0, 8));
                int i6 = i5 % 100;
                if (i6 >= 1 && i6 <= 31) {
                    i = i5;
                }
            } else {
                i = (i3 * 100) + 5;
            }
            return new int[]{i3, i};
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static void n(TreeMap treeMap, int i, String str) {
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

    public static String o(String str) {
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
