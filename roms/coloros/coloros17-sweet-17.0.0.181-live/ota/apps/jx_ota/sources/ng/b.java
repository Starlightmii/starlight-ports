package ng;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f11921a = new byte[0];

    public static long a(int i9, byte[] bArr, int i10) {
        if (i10 > 8) {
            throw new IllegalArgumentException("Can't read more than eight bytes into a long value");
        }
        long j2 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j2 |= (((long) bArr[i9 + i11]) & 255) << (i11 * 8);
        }
        return j2;
    }

    public static void b(long j2, byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i9 + i11] = (byte) (255 & j2);
            j2 >>= 8;
        }
    }
}
