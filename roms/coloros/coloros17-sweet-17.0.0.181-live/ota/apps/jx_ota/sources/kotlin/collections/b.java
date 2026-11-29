package kotlin.collections;

import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static void a(int i9, int i10) {
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(androidx.view.e.g(i9, "index: ", i10, ", size: "));
        }
    }

    public static void b(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(androidx.view.e.g(i9, "index: ", i10, ", size: "));
        }
    }

    public static void c(int i9, int i10, int i11) {
        if (i9 < 0 || i10 > i11) {
            StringBuilder sbT = androidx.view.e.t("fromIndex: ", i9, ", toIndex: ", i10, ", size: ");
            sbT.append(i11);
            throw new IndexOutOfBoundsException(sbT.toString());
        }
        if (i9 > i10) {
            throw new IllegalArgumentException(androidx.view.e.g(i9, "fromIndex: ", i10, " > toIndex: "));
        }
    }

    public static int d(int i9, int i10) {
        int i11 = i9 + (i9 >> 1);
        if (i11 - i10 < 0) {
            i11 = i10;
        }
        if (i11 - 2147483639 <= 0) {
            return i11;
        }
        if (i10 > 2147483639) {
            return CborTagType.MAX_VALUE;
        }
        return 2147483639;
    }
}
