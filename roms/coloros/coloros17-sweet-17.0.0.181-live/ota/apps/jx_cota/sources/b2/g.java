package b2;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Properties;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Properties f2459a = new Properties();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f2460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean[] f2461c;
    public static final boolean[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f2462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f2463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean[] f2464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean[] f2465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f2466i;
    public static final char[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final char[] f2467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f2468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final char[] f2469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f2470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final char[] f2471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f2472p;

    static {
        Charset.forName("UTF-8");
        f2460b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        f2461c = new boolean[CpioConstants.C_IRUSR];
        d = new boolean[CpioConstants.C_IRUSR];
        char c5 = 0;
        while (true) {
            boolean[] zArr = f2461c;
            if (c5 >= zArr.length) {
                break;
            }
            if (c5 >= 'A' && c5 <= 'Z') {
                zArr[c5] = true;
            } else if (c5 >= 'a' && c5 <= 'z') {
                zArr[c5] = true;
            } else if (c5 == '_' || c5 == '$') {
                zArr[c5] = true;
            }
            c5 = (char) (c5 + 1);
        }
        char c10 = 0;
        while (true) {
            boolean[] zArr2 = d;
            if (c10 < zArr2.length) {
                if (c10 >= 'A' && c10 <= 'Z') {
                    zArr2[c10] = true;
                } else if (c10 >= 'a' && c10 <= 'z') {
                    zArr2[c10] = true;
                } else if (c10 == '_') {
                    zArr2[c10] = true;
                } else if (c10 >= '0' && c10 <= '9') {
                    zArr2[c10] = true;
                }
                c10 = (char) (c10 + 1);
            } else {
                try {
                    break;
                } catch (Throwable unused) {
                }
            }
        }
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new a(1));
        if (inputStream != null) {
            f2459a.load(inputStream);
            inputStream.close();
        }
        byte[] bArr = new byte[161];
        f2462e = bArr;
        byte[] bArr2 = new byte[161];
        f2463f = bArr2;
        f2464g = new boolean[161];
        f2465h = new boolean[161];
        f2466i = new char[93];
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i7 = 14; i7 <= 31; i7++) {
            f2462e[i7] = 4;
            f2463f[i7] = 4;
        }
        for (int i10 = 127; i10 < 160; i10++) {
            f2462e[i10] = 4;
            f2463f[i10] = 4;
        }
        for (int i11 = 0; i11 < 161; i11++) {
            f2464g[i11] = f2462e[i11] != 0;
            f2465h[i11] = f2463f[i11] != 0;
        }
        char[] cArr = f2466i;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = '\"';
        cArr[39] = '\'';
        cArr[47] = IOUtils.DIR_SEPARATOR_UNIX;
        cArr[92] = IOUtils.DIR_SEPARATOR_WINDOWS;
        j = new char[]{'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
        f2467k = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        f2468l = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        f2469m = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        f2470n = new int[]{9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f2471o = charArray;
        int[] iArr = new int[CpioConstants.C_IRUSR];
        f2472p = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i12 = 0; i12 < length; i12++) {
            f2472p[f2471o[i12]] = i12;
        }
        f2472p[61] = 0;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] b(String str) {
        int[] iArr;
        int i7;
        int i10;
        int length = str.length();
        if (length == 0) {
            return new byte[0];
        }
        int i11 = length - 1;
        int i12 = 0;
        while (true) {
            iArr = f2472p;
            if (i12 >= i11 || iArr[str.charAt(i12) & 255] >= 0) {
                break;
            }
            i12++;
        }
        while (i11 > 0 && iArr[str.charAt(i11) & 255] < 0) {
            i11--;
        }
        boolean z10 = true;
        if (str.charAt(i11) == '=') {
            i7 = str.charAt(i11 + (-1)) == '=' ? 2 : 1;
        } else {
            i7 = 0;
        }
        int i13 = (i11 - i12) + 1;
        if (length > 76) {
            i10 = (str.charAt(76) == '\r' ? i13 / 78 : 0) << 1;
        } else {
            i10 = 0;
        }
        int i14 = (((i13 - i10) * 6) >> 3) - i7;
        byte[] bArr = new byte[i14];
        int i15 = (i14 / 3) * 3;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i15) {
            int i18 = i12 + 4;
            int i19 = (iArr[str.charAt(i12 + 1)] << 12) | (iArr[str.charAt(i12)] << 18) | (iArr[str.charAt(i12 + 2)] << 6) | iArr[str.charAt(i12 + 3)];
            bArr[i16] = (byte) (i19 >> 16);
            int i20 = i16 + 2;
            boolean z11 = z10;
            bArr[i16 + 1] = (byte) (i19 >> 8);
            i16 += 3;
            bArr[i20] = (byte) i19;
            if (i10 <= 0 || (i17 = i17 + 1) != 19) {
                i12 = i18;
            } else {
                i12 += 6;
                i17 = 0;
            }
            z10 = z11;
        }
        if (i16 < i14) {
            int i21 = 0;
            int i22 = 0;
            while (i12 <= i11 - i7) {
                i21 |= iArr[str.charAt(i12)] << (18 - (i22 * 6));
                i22++;
                i12++;
            }
            int i23 = 16;
            while (i16 < i14) {
                bArr[i16] = (byte) (i21 >> i23);
                i23 -= 8;
                i16++;
            }
        }
        return bArr;
    }

    public static void c(long j3, int i7, char[] cArr) {
        char c5;
        char[] cArr2;
        char[] cArr3;
        if (j3 < 0) {
            j3 = -j3;
            c5 = '-';
        } else {
            c5 = 0;
        }
        while (true) {
            cArr2 = f2468l;
            cArr3 = f2469m;
            if (j3 <= 2147483647L) {
                break;
            }
            long j4 = j3 / 100;
            int i10 = (int) (j3 - (((j4 << 6) + (j4 << 5)) + (j4 << 2)));
            cArr[i7 - 1] = cArr3[i10];
            i7 -= 2;
            cArr[i7] = cArr2[i10];
            j3 = j4;
        }
        int i11 = (int) j3;
        while (i11 >= 65536) {
            int i12 = i11 / 100;
            int i13 = i11 - (((i12 << 6) + (i12 << 5)) + (i12 << 2));
            cArr[i7 - 1] = cArr3[i13];
            i7 -= 2;
            cArr[i7] = cArr2[i13];
            i11 = i12;
        }
        while (true) {
            int i14 = (52429 * i11) >>> 19;
            int i15 = i7 - 1;
            cArr[i15] = f2467k[i11 - ((i14 << 3) + (i14 << 1))];
            if (i14 == 0) {
                break;
            }
            i11 = i14;
            i7 = i15;
        }
        if (c5 != 0) {
            cArr[i7 - 2] = c5;
        }
    }

    public static void d(char[] cArr, int i7, int i10) {
        char c5;
        if (i7 < 0) {
            i7 = -i7;
            c5 = '-';
        } else {
            c5 = 0;
        }
        while (i7 >= 65536) {
            int i11 = i7 / 100;
            int i12 = i7 - (((i11 << 6) + (i11 << 5)) + (i11 << 2));
            cArr[i10 - 1] = f2469m[i12];
            i10 -= 2;
            cArr[i10] = f2468l[i12];
            i7 = i11;
        }
        while (true) {
            int i13 = (52429 * i7) >>> 19;
            int i14 = i10 - 1;
            cArr[i14] = f2467k[i7 - ((i13 << 3) + (i13 << 1))];
            if (i13 == 0) {
                break;
            }
            i7 = i13;
            i10 = i14;
        }
        if (c5 != 0) {
            cArr[i10 - 2] = c5;
        }
    }

    public static String e(String str) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        return property == null ? f2459a.getProperty(str) : property;
    }

    public static int f(int i7) {
        int i10 = 0;
        while (i7 > f2470n[i10]) {
            i10++;
        }
        return i10 + 1;
    }

    public static int g(long j3) {
        long j4 = 10;
        for (int i7 = 1; i7 < 19; i7++) {
            if (j3 < j4) {
                return i7;
            }
            j4 *= 10;
        }
        return 19;
    }
}
