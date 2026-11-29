package defpackage;

import java.io.UnsupportedEncodingException;
import java.lang.invoke.VarHandle;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {
    public static final byte[] c = {13, 10};
    public static final byte[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ConstantPoolEntry.CP_InterfaceMethodref, ConstantPoolEntry.CP_NameAndType, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR};
    public byte[] a;
    public int b;

    public static byte[] b(byte[] bArr) {
        byte[] bArr2;
        String str;
        k1 k1Var = new k1();
        k1Var.a = d;
        int i = 0;
        while (true) {
            if (i >= 2) {
                k1Var.b = 3;
                VarHandle.storeStoreFence();
                if (bArr == null || bArr.length == 0) {
                    return bArr;
                }
                j1 j1Var = new j1();
                k1Var.a(bArr, bArr.length, j1Var);
                k1Var.a(bArr, -1, j1Var);
                int i2 = j1Var.c;
                byte[] bArr3 = new byte[i2];
                if (j1Var.b != null) {
                    int iMin = Math.min(i2 - j1Var.d, i2);
                    System.arraycopy(j1Var.b, j1Var.d, bArr3, 0, iMin);
                    int i3 = j1Var.d + iMin;
                    j1Var.d = i3;
                    if (i3 >= j1Var.c) {
                        j1Var.b = null;
                    }
                }
                return bArr3;
            }
            bArr2 = c;
            byte b = bArr2[i];
            if (61 == b) {
                break;
            }
            if (b >= 0) {
                byte[] bArr4 = k1Var.a;
                if (b < bArr4.length && bArr4[b] != -1) {
                    break;
                }
            }
            i++;
        }
        try {
            str = new String(bArr2, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str = null;
        }
        k3.w(a9.d("lineSeparator must not contain base64 characters: [", str, "]"));
        return null;
    }

    public static byte[] c(int i, j1 j1Var) {
        byte[] bArr = j1Var.b;
        if (bArr != null && bArr.length >= j1Var.c + i) {
            return bArr;
        }
        if (bArr == null) {
            j1Var.b = new byte[CpioConstants.C_ISCHR];
            j1Var.c = 0;
            j1Var.d = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            j1Var.b = bArr2;
        }
        return j1Var.b;
    }

    public final void a(byte[] bArr, int i, j1 j1Var) {
        byte b;
        int i2 = this.b;
        if (j1Var.e) {
            return;
        }
        if (i < 0) {
            j1Var.e = true;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            byte[] bArrC = c(i2, j1Var);
            int i5 = i4 + 1;
            byte b2 = bArr[i4];
            if (b2 == 61) {
                j1Var.e = true;
                break;
            }
            if (b2 >= 0 && b2 < 123 && (b = d[b2]) >= 0) {
                int i6 = (j1Var.f + 1) % 4;
                j1Var.f = i6;
                int i7 = (j1Var.a << 6) + b;
                j1Var.a = i7;
                if (i6 == 0) {
                    int i8 = j1Var.c;
                    int i9 = i8 + 1;
                    j1Var.c = i9;
                    bArrC[i8] = (byte) ((i7 >> 16) & 255);
                    int i10 = i8 + 2;
                    j1Var.c = i10;
                    bArrC[i9] = (byte) ((i7 >> 8) & 255);
                    j1Var.c = i8 + 3;
                    bArrC[i10] = (byte) (i7 & 255);
                }
            }
            i3++;
            i4 = i5;
        }
        if (!j1Var.e || j1Var.f == 0) {
            return;
        }
        byte[] bArrC2 = c(i2, j1Var);
        int i11 = j1Var.f;
        if (i11 != 1) {
            if (i11 == 2) {
                int i12 = j1Var.a >> 4;
                j1Var.a = i12;
                int i13 = j1Var.c;
                j1Var.c = i13 + 1;
                bArrC2[i13] = (byte) (i12 & 255);
                return;
            }
            if (i11 != 3) {
                k3.q(j1Var.f, "Impossible modulus ");
                return;
            }
            int i14 = j1Var.a;
            int i15 = i14 >> 2;
            j1Var.a = i15;
            int i16 = j1Var.c;
            int i17 = i16 + 1;
            j1Var.c = i17;
            bArrC2[i16] = (byte) ((i14 >> 10) & 255);
            j1Var.c = i16 + 2;
            bArrC2[i17] = (byte) (i15 & 255);
        }
    }
}
