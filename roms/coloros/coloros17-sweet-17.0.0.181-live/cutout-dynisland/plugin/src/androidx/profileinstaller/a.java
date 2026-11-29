package androidx.profileinstaller;

import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.L8;
import com.oplus.systemui.plugins.r8.fr;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(L8[] l8Arr, byte[] bArr) throws IOException {
        int length = 0;
        for (L8 l8 : l8Arr) {
            length += ((((l8.g * 2) + 7) & (-8)) / 8) + (l8.e * 2) + b(l8.a, l8.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + l8.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, AbstractC0423o8.N0)) {
            for (L8 l9 : l8Arr) {
                j(byteArrayOutputStream, l9, b(l9.a, l9.b, bArr));
                l(byteArrayOutputStream, l9);
                int[] iArr = l9.h;
                int length2 = iArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length2) {
                    int i3 = iArr[i];
                    fr.S(byteArrayOutputStream, i3 - i2);
                    i++;
                    i2 = i3;
                }
                k(byteArrayOutputStream, l9);
            }
        } else {
            for (L8 l10 : l8Arr) {
                j(byteArrayOutputStream, l10, b(l10.a, l10.b, bArr));
            }
            for (L8 l11 : l8Arr) {
                l(byteArrayOutputStream, l11);
                int[] iArr2 = l11.h;
                int length3 = iArr2.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length3) {
                    int i6 = iArr2[i4];
                    fr.S(byteArrayOutputStream, i6 - i5);
                    i4++;
                    i5 = i6;
                }
                k(byteArrayOutputStream, l11);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = AbstractC0423o8.P0;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = AbstractC0423o8.O0;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return com.heytap.log.a.j(com.heytap.log.a.m(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iK = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iK += (int) fr.K(byteArrayInputStream, 2);
            iArr[i2] = iK;
        }
        return iArr;
    }

    public static L8[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, L8[] l8Arr) throws IOException {
        byte[] bArr3 = AbstractC0423o8.Q0;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, AbstractC0423o8.R0)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iK = (int) fr.K(fileInputStream, 2);
            byte[] bArrJ = fr.J(fileInputStream, (int) fr.K(fileInputStream, 4), (int) fr.K(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrJ);
            try {
                L8[] l8ArrF = f(byteArrayInputStream, bArr2, iK, l8Arr);
                byteArrayInputStream.close();
                return l8ArrF;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(AbstractC0423o8.L0, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iK2 = (int) fr.K(fileInputStream, 1);
        byte[] bArrJ2 = fr.J(fileInputStream, (int) fr.K(fileInputStream, 4), (int) fr.K(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrJ2);
        try {
            L8[] l8ArrE = e(byteArrayInputStream2, iK2, l8Arr);
            byteArrayInputStream2.close();
            return l8ArrE;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static L8[] e(ByteArrayInputStream byteArrayInputStream, int i, L8[] l8Arr) {
        if (byteArrayInputStream.available() == 0) {
            return new L8[0];
        }
        if (i != l8Arr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iK = (int) fr.K(byteArrayInputStream, 2);
            iArr[i2] = (int) fr.K(byteArrayInputStream, 2);
            strArr[i2] = new String(fr.I(byteArrayInputStream, iK), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            L8 l8 = l8Arr[i3];
            if (!l8.b.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            l8.e = i4;
            l8.h = c(byteArrayInputStream, i4);
        }
        return l8Arr;
    }

    public static L8[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, L8[] l8Arr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new L8[0];
        }
        if (i != l8Arr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            fr.K(byteArrayInputStream, 2);
            String str = new String(fr.I(byteArrayInputStream, (int) fr.K(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jK = fr.K(byteArrayInputStream, 4);
            int iK = (int) fr.K(byteArrayInputStream, 2);
            L8 l8 = null;
            if (l8Arr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i3 = 0; i3 < l8Arr.length; i3++) {
                    if (l8Arr[i3].b.equals(strSubstring)) {
                        l8 = l8Arr[i3];
                        break;
                    }
                }
            }
            if (l8 == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            l8.d = jK;
            int[] iArrC = c(byteArrayInputStream, iK);
            if (Arrays.equals(bArr, AbstractC0423o8.P0)) {
                l8.e = iK;
                l8.h = iArrC;
            }
        }
        return l8Arr;
    }

    public static L8[] g(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, AbstractC0423o8.M0)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iK = (int) fr.K(fileInputStream, 1);
        byte[] bArrJ = fr.J(fileInputStream, (int) fr.K(fileInputStream, 4), (int) fr.K(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrJ);
        try {
            L8[] l8ArrH = h(byteArrayInputStream, str, iK);
            byteArrayInputStream.close();
            return l8ArrH;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static L8[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new L8[0];
        }
        L8[] l8Arr = new L8[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iK = (int) fr.K(byteArrayInputStream, 2);
            int iK2 = (int) fr.K(byteArrayInputStream, 2);
            l8Arr[i2] = new L8(str, new String(fr.I(byteArrayInputStream, iK), StandardCharsets.UTF_8), fr.K(byteArrayInputStream, 4), iK2, (int) fr.K(byteArrayInputStream, 4), (int) fr.K(byteArrayInputStream, 4), new int[iK2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            L8 l8 = l8Arr[i3];
            int iAvailable = byteArrayInputStream.available() - l8.f;
            int iK3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = l8.i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iK3 += (int) fr.K(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iK3), 1);
                for (int iK4 = (int) fr.K(byteArrayInputStream, 2); iK4 > 0; iK4--) {
                    fr.K(byteArrayInputStream, 2);
                    int iK5 = (int) fr.K(byteArrayInputStream, 1);
                    if (iK5 != 6 && iK5 != 7) {
                        while (iK5 > 0) {
                            fr.K(byteArrayInputStream, 1);
                            for (int iK6 = (int) fr.K(byteArrayInputStream, 1); iK6 > 0; iK6--) {
                                fr.K(byteArrayInputStream, 2);
                            }
                            iK5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            l8.h = c(byteArrayInputStream, l8.e);
            int i4 = l8.g;
            BitSet bitSetValueOf = BitSet.valueOf(fr.I(byteArrayInputStream, (((i4 * 2) + 7) & (-8)) / 8));
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = bitSetValueOf.get(i5) ? 2 : 0;
                if (bitSetValueOf.get(i5 + i4)) {
                    i6 |= 4;
                }
                if (i6 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i5));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i5), Integer.valueOf(i6 | num.intValue()));
                }
            }
        }
        return l8Arr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, L8[] l8Arr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = AbstractC0423o8.L0;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = AbstractC0423o8.M0;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(l8Arr, bArr3);
                fr.R(byteArrayOutputStream, l8Arr.length, 1);
                fr.R(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrK = fr.k(bArrA);
                fr.R(byteArrayOutputStream, bArrK.length, 4);
                byteArrayOutputStream.write(bArrK);
                return true;
            }
            byte[] bArr4 = AbstractC0423o8.O0;
            if (Arrays.equals(bArr, bArr4)) {
                fr.R(byteArrayOutputStream, l8Arr.length, 1);
                for (L8 l8 : l8Arr) {
                    int size = l8.i.size() * 4;
                    String strB = b(l8.a, l8.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    fr.S(byteArrayOutputStream, strB.getBytes(charset).length);
                    fr.S(byteArrayOutputStream, l8.h.length);
                    fr.R(byteArrayOutputStream, size, 4);
                    fr.R(byteArrayOutputStream, l8.c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = l8.i.keySet().iterator();
                    while (it.hasNext()) {
                        fr.S(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        fr.S(byteArrayOutputStream, 0);
                    }
                    for (int i2 : l8.h) {
                        fr.S(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = AbstractC0423o8.N0;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA2 = a(l8Arr, bArr5);
                fr.R(byteArrayOutputStream, l8Arr.length, 1);
                fr.R(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrK2 = fr.k(bArrA2);
                fr.R(byteArrayOutputStream, bArrK2.length, 4);
                byteArrayOutputStream.write(bArrK2);
                return true;
            }
            byte[] bArr6 = AbstractC0423o8.P0;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            fr.S(byteArrayOutputStream, l8Arr.length);
            for (L8 l9 : l8Arr) {
                String strB2 = b(l9.a, l9.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                fr.S(byteArrayOutputStream, strB2.getBytes(charset2).length);
                TreeMap treeMap = l9.i;
                fr.S(byteArrayOutputStream, treeMap.size());
                fr.S(byteArrayOutputStream, l9.h.length);
                fr.R(byteArrayOutputStream, l9.c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    fr.S(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : l9.h) {
                    fr.S(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            fr.S(byteArrayOutputStream2, l8Arr.length);
            int i4 = 2;
            int i5 = 2;
            for (L8 l10 : l8Arr) {
                fr.R(byteArrayOutputStream2, l10.c, 4);
                fr.R(byteArrayOutputStream2, l10.d, 4);
                fr.R(byteArrayOutputStream2, l10.g, 4);
                String strB3 = b(l10.a, l10.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                fr.S(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            b bVar = new b(FileSectionType.b, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(bVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            for (int i7 = 0; i7 < l8Arr.length; i7++) {
                try {
                    L8 l11 = l8Arr[i7];
                    fr.S(byteArrayOutputStream3, i7);
                    fr.S(byteArrayOutputStream3, l11.e);
                    i6 = i6 + 4 + (l11.e * i4);
                    int[] iArr = l11.h;
                    int length3 = iArr.length;
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < length3) {
                        int i10 = iArr[i8];
                        fr.S(byteArrayOutputStream3, i10 - i9);
                        i8++;
                        i4 = i4;
                        i9 = i10;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i6 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray2.length);
            }
            b bVar2 = new b(FileSectionType.c, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(bVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < l8Arr.length) {
                try {
                    L8 l12 = l8Arr[i11];
                    Iterator it3 = l12.i.entrySet().iterator();
                    int iIntValue = i;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream5, l12);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream6, l12);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            fr.S(byteArrayOutputStream4, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i13 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            fr.R(byteArrayOutputStream4, length4, 4);
                            fr.S(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i13 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                            i = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            b bVar3 = new b(FileSectionType.d, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(bVar3);
            long j = 4;
            long size2 = j + j + 4 + ((long) (arrayList2.size() * 16));
            fr.R(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                b bVar4 = (b) arrayList2.get(i14);
                fr.R(byteArrayOutputStream, bVar4.a.a(), 4);
                fr.R(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = bVar4.b;
                if (bVar4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrK3 = fr.k(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrK3);
                    fr.R(byteArrayOutputStream, bArrK3.length, 4);
                    fr.R(byteArrayOutputStream, length5, 4);
                    length = bArrK3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    fr.R(byteArrayOutputStream, bArr7.length, 4);
                    fr.R(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i14++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, L8 l8, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        fr.S(byteArrayOutputStream, str.getBytes(charset).length);
        fr.S(byteArrayOutputStream, l8.e);
        fr.R(byteArrayOutputStream, l8.f, 4);
        fr.R(byteArrayOutputStream, l8.c, 4);
        fr.R(byteArrayOutputStream, l8.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, L8 l8) throws IOException {
        byte[] bArr = new byte[(((l8.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : l8.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i = iIntValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i2 = iIntValue + l8.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, L8 l8) throws IOException {
        int i = 0;
        for (Map.Entry entry : l8.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                fr.S(byteArrayOutputStream, iIntValue - i);
                fr.S(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }
}
