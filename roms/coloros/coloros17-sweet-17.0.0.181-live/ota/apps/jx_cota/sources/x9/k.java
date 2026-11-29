package x9;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class k extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f10711a;

    public k(int[] iArr) {
        this.f10711a = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[RETURN] */
    @Override // x9.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            int[] iArr = this.f10711a;
            ka.i.e(iArr, "<this>");
            int length = iArr.length;
            int i7 = 0;
            while (i7 < length) {
                if (iIntValue != iArr[i7]) {
                    i7++;
                } else if (i7 >= 0) {
                    return true;
                }
            }
            i7 = -1;
            if (i7 >= 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return Integer.valueOf(this.f10711a[i7]);
    }

    @Override // x9.a
    public final int getSize() {
        return this.f10711a.length;
    }

    @Override // x9.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10711a;
        ka.i.e(iArr, "<this>");
        int length = iArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (iIntValue == iArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // x9.a, java.util.Collection
    public final boolean isEmpty() {
        return this.f10711a.length == 0;
    }

    @Override // x9.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10711a;
        ka.i.e(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i7 = length - 1;
                if (iIntValue == iArr[length]) {
                    return length;
                }
                if (i7 >= 0) {
                    length = i7;
                }
            }
        }
        return -1;
    }
}
