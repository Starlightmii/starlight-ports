package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h4 {
    private static final int NODE = -2;
    private static final int UNDEFINED = -1;
    private final int[] tree;

    public h4(int i) {
        if (i < 0 || i > 30) {
            k3.w(a9.a(i, "depth must be bigger than 0 and not bigger than 30 but is "));
            throw null;
        }
        int[] iArr = new int[(int) ((1 << (i + 1)) - 1)];
        this.tree = iArr;
        Arrays.fill(iArr, -1);
    }

    public static h4 decode(InputStream inputStream, int i) throws IOException {
        if (i < 0) {
            k3.w(a9.a(i, "totalNumberOfValues must be bigger than 0, is "));
            return null;
        }
        int i2 = inputStream.read() + 1;
        if (i2 == 0) {
            k3.y("Cannot read the size of the encoded tree, unexpected end of stream");
            return null;
        }
        byte[] range = IOUtils.readRange(inputStream, i2);
        if (range.length != i2) {
            k3.d();
            return null;
        }
        int[] iArr = new int[i];
        int i3 = 0;
        int iMax = 0;
        for (byte b : range) {
            int i4 = ((b & 240) >> 4) + 1;
            if (i3 + i4 > i) {
                k3.y("Number of values exceeds given total number of values");
                return null;
            }
            int i5 = (b & 15) + 1;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i3] = i5;
                i6++;
                i3++;
            }
            iMax = Math.max(iMax, i5);
        }
        int[] iArr2 = new int[i];
        for (int i7 = 0; i7 < i; i7++) {
            iArr2[i7] = i7;
        }
        int[] iArr3 = new int[i];
        int i8 = 0;
        for (int i9 = 0; i9 < i; i9++) {
            for (int i10 = 0; i10 < i; i10++) {
                if (iArr[i10] == i9) {
                    iArr3[i8] = i9;
                    iArr2[i8] = i10;
                    i8++;
                }
            }
        }
        int[] iArr4 = new int[i];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i - 1; i14 >= 0; i14--) {
            i11 += i12;
            int i15 = iArr3[i14];
            if (i15 != i13) {
                i12 = 1 << (16 - i15);
                i13 = i15;
            }
            iArr4[iArr2[i14]] = i11;
        }
        h4 h4Var = new h4(iMax);
        for (int i16 = 0; i16 < i; i16++) {
            int i17 = iArr[i16];
            if (i17 > 0) {
                h4Var.addLeaf(0, Integer.reverse(iArr4[i16] << 16), i17, i16);
            }
        }
        return h4Var;
    }

    public void addLeaf(int i, int i2, int i3, int i4) {
        int[] iArr = this.tree;
        if (i3 != 0) {
            iArr[i] = -2;
            addLeaf((i * 2) + 1 + (i2 & 1), i2 >>> 1, i3 - 1, i4);
        } else {
            if (iArr[i] == -1) {
                iArr[i] = i4;
                return;
            }
            StringBuilder sbH = a9.h("Tree value at index ", i, " has already been assigned (");
            sbH.append(this.tree[i]);
            sbH.append(")");
            throw new IllegalArgumentException(sbH.toString());
        }
    }

    public int read(i4 i4Var) throws IOException {
        int i = 0;
        while (true) {
            int iNextBit = i4Var.nextBit();
            if (iNextBit == -1) {
                return -1;
            }
            int i2 = (i * 2) + 1 + iNextBit;
            int i3 = this.tree[i2];
            if (i3 != -2) {
                if (i3 != -1) {
                    return i3;
                }
                throw new IOException("The child " + iNextBit + " of node at index " + i + " is not defined");
            }
            i = i2;
        }
    }
}
