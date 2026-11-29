package vb;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f13448a = {121, 101, 101, 97, 98, 43, 62, 62};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f13449b = {124, 117, 97, 60, 112, 97, 97, 114, 126, 127, 119};
    public static final int[] c = {121, 116, 104, 101, 112, 97};
    public static final int[] d = {117, 126, 102, 127, 125, 126, 112, 117};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f13450e = {114, 126, 124};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f13451f = {117, 125};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f13452g = {63};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f13453h = {60, 52, 98};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f13454i = {60, 114, 127};

    public static final String a(int[]... iArr) {
        int length = iArr.length;
        int length2 = 0;
        for (int[] iArr2 : iArr) {
            length2 += iArr2.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            int[] iArr3 = iArr[i9];
            int length4 = iArr3.length;
            byte[] bArr2 = new byte[length4];
            for (int i10 = 0; i10 < length4; i10++) {
                bArr2[i10] = (byte) (iArr3[i10] ^ 17);
            }
            System.arraycopy(bArr2, 0, bArr, length3, iArr[i9].length);
            length3 += iArr[i9].length;
        }
        return new String(bArr);
    }
}
