package org.apache.commons.compress.archivers.zip;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: loaded from: classes.dex */
final class BinaryTree {
    private static final int NODE = -2;
    private static final int UNDEFINED = -1;
    private final int[] tree;

    public BinaryTree(int i7) {
        if (i7 < 0 || i7 > 30) {
            throw new IllegalArgumentException(okio.a.f(i7, "depth must be bigger than 0 and not bigger than 30 but is "));
        }
        int[] iArr = new int[(int) ((1 << (i7 + 1)) - 1)];
        this.tree = iArr;
        Arrays.fill(iArr, -1);
    }

    public static BinaryTree decode(InputStream inputStream, int i7) throws IOException {
        if (i7 < 0) {
            throw new IllegalArgumentException(okio.a.f(i7, "totalNumberOfValues must be bigger than 0, is "));
        }
        int i10 = inputStream.read() + 1;
        if (i10 == 0) {
            throw new IOException("Cannot read the size of the encoded tree, unexpected end of stream");
        }
        byte[] range = IOUtils.readRange(inputStream, i10);
        if (range.length != i10) {
            throw new EOFException();
        }
        int[] iArr = new int[i7];
        int i11 = 0;
        int iMax = 0;
        for (byte b10 : range) {
            int i12 = ((b10 & 240) >> 4) + 1;
            if (i11 + i12 > i7) {
                throw new IOException("Number of values exceeds given total number of values");
            }
            int i13 = (b10 & 15) + 1;
            int i14 = 0;
            while (i14 < i12) {
                iArr[i11] = i13;
                i14++;
                i11++;
            }
            iMax = Math.max(iMax, i13);
        }
        int[] iArr2 = new int[i7];
        for (int i15 = 0; i15 < i7; i15++) {
            iArr2[i15] = i15;
        }
        int[] iArr3 = new int[i7];
        int i16 = 0;
        for (int i17 = 0; i17 < i7; i17++) {
            for (int i18 = 0; i18 < i7; i18++) {
                if (iArr[i18] == i17) {
                    iArr3[i16] = i17;
                    iArr2[i16] = i18;
                    i16++;
                }
            }
        }
        int[] iArr4 = new int[i7];
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        for (int i22 = i7 - 1; i22 >= 0; i22--) {
            i19 += i20;
            int i23 = iArr3[i22];
            if (i23 != i21) {
                i20 = 1 << (16 - i23);
                i21 = i23;
            }
            iArr4[iArr2[i22]] = i19;
        }
        BinaryTree binaryTree = new BinaryTree(iMax);
        for (int i24 = 0; i24 < i7; i24++) {
            int i25 = iArr[i24];
            if (i25 > 0) {
                binaryTree.addLeaf(0, Integer.reverse(iArr4[i24] << 16), i25, i24);
            }
        }
        return binaryTree;
    }

    public void addLeaf(int i7, int i10, int i11, int i12) {
        if (i11 != 0) {
            this.tree[i7] = -2;
            addLeaf((i7 * 2) + 1 + (i10 & 1), i10 >>> 1, i11 - 1, i12);
        } else {
            int[] iArr = this.tree;
            if (iArr[i7] != -1) {
                throw new IllegalArgumentException(okio.a.l(a0.c.s("Tree value at index ", i7, " has already been assigned ("), this.tree[i7], ")"));
            }
            iArr[i7] = i12;
        }
    }

    public int read(BitStream bitStream) throws IOException {
        int i7 = 0;
        while (true) {
            int iNextBit = bitStream.nextBit();
            if (iNextBit == -1) {
                return -1;
            }
            int i10 = (i7 * 2) + 1 + iNextBit;
            int i11 = this.tree[i10];
            if (i11 != -2) {
                if (i11 != -1) {
                    return i11;
                }
                throw new IOException("The child " + iNextBit + " of node at index " + i7 + " is not defined");
            }
            i7 = i10;
        }
    }
}
