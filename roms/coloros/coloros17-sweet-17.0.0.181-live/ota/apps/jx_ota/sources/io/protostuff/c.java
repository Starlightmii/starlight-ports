package io.protostuff;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final c c = new c(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f9995b = 0;

    public c(byte[] bArr) {
        this.f9994a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof c)) {
                return false;
            }
            byte[] bArr = this.f9994a;
            int length = bArr.length;
            byte[] bArr2 = ((c) obj).f9994a;
            if (length != bArr2.length) {
                return false;
            }
            for (int i9 = 0; i9 < length; i9++) {
                if (bArr[i9] != bArr2[i9]) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        int i9 = this.f9995b;
        if (i9 == 0) {
            byte[] bArr = this.f9994a;
            int length = bArr.length;
            for (byte b4 : bArr) {
                length = (length * 31) + b4;
            }
            i9 = length == 0 ? 1 : length;
            this.f9995b = i9;
        }
        return i9;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(this.f9994a.length));
    }
}
