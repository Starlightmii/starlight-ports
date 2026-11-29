package kotlin.collections;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f10873a;

    public l(int[] iArr) {
        this.f10873a = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10873a;
        kotlin.jvm.internal.j.g(iArr, "<this>");
        int length = iArr.length;
        int i9 = 0;
        while (i9 < length) {
            if (iIntValue == iArr[i9]) {
                if (i9 >= 0) {
                    return true;
                }
                return false;
            }
            i9++;
        }
        i9 = -1;
        if (i9 >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        return Integer.valueOf(this.f10873a[i9]);
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.f10873a.length;
    }

    @Override // kotlin.collections.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10873a;
        kotlin.jvm.internal.j.g(iArr, "<this>");
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (iIntValue == iArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f10873a.length == 0;
    }

    @Override // kotlin.collections.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10873a;
        kotlin.jvm.internal.j.g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i9 = length - 1;
            if (iIntValue == iArr[length]) {
                return length;
            }
            if (i9 < 0) {
                return -1;
            }
            length = i9;
        }
    }
}
