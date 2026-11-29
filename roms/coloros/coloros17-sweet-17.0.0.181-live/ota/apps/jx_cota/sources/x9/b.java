package x9;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(int i7, int i10) {
        if (i7 < 0 || i7 >= i10) {
            throw new IndexOutOfBoundsException(okio.a.i("index: ", i7, i10, ", size: "));
        }
    }

    public static void b(int i7, int i10) {
        if (i7 < 0 || i7 > i10) {
            throw new IndexOutOfBoundsException(okio.a.i("index: ", i7, i10, ", size: "));
        }
    }

    public static void c(int i7, int i10, int i11) {
        if (i7 < 0 || i10 > i11) {
            StringBuilder sbR = a0.c.r("fromIndex: ", i7, i10, ", toIndex: ", ", size: ");
            sbR.append(i11);
            throw new IndexOutOfBoundsException(sbR.toString());
        }
        if (i7 > i10) {
            throw new IllegalArgumentException(okio.a.i("fromIndex: ", i7, i10, " > toIndex: "));
        }
    }

    public static int d(int i7, int i10) {
        int i11 = i7 + (i7 >> 1);
        if (i11 - i10 < 0) {
            i11 = i10;
        }
        if (i11 - 2147483639 > 0) {
            return i10 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        return i11;
    }
}
