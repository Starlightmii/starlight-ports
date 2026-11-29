package com.heytap.log.env.cn.cn;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final int[] a = {121, 101, 101, 97, 98, 43, 62, 62};
    public static final int[] b = {124, 117, 97};
    public static final int[] c = {60, 100, 98, 116, 99, 101, 99, 112, 114, 116};
    public static final int[] d = {60, 114, 127};
    public static final int[] e = {63, 121, 116, 104, 101, 112, 97, 117, 126, 102, 127, 125, 126, 112, 117};
    public static final int[] f = {63, 114, 126, 124};

    public static String a() {
        int[][] iArr = {a, b, c, d, e, f};
        int length = 0;
        for (int i = 0; i < 6; i++) {
            length += iArr[i].length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            int[] iArr2 = iArr[i2];
            int length3 = iArr2.length;
            byte[] bArr2 = new byte[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                bArr2[i3] = (byte) (iArr2[i3] ^ 17);
            }
            System.arraycopy(bArr2, 0, bArr, length2, iArr[i2].length);
            length2 += iArr[i2].length;
        }
        return new String(bArr);
    }
}
