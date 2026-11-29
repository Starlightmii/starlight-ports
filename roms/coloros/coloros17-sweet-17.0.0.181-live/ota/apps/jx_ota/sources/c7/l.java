package c7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2755a;

    public l(byte[] bArr) {
        this.f2755a = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l lVar = (l) obj;
        byte[] bArr = this.f2755a;
        int length = bArr.length;
        byte[] bArr2 = lVar.f2755a;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b4 = bArr[i9];
            byte b6 = lVar.f2755a[i9];
            if (b4 != b6) {
                return b4 - b6;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return Arrays.equals(this.f2755a, ((l) obj).f2755a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2755a);
    }

    public final String toString() {
        return hg.c.m(this.f2755a);
    }
}
