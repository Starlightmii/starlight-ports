package k;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /home/starlight/rom-work/v176/native/framework/dex/classes.dex */
public final class a {
    public final byte[] a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public a(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public static a d(int i, byte[] bArr) {
        int i2;
        if (i >= bArr.length) {
            throw new IllegalArgumentException("Unexpected end of DER at " + i);
        }
        int i3 = i + 1;
        byte b = bArr[i];
        int i4 = ((b & 255) >> 6) & 3;
        int i5 = b & 31;
        int i6 = 0;
        if (i5 == 31) {
            i5 = 0;
            while (true) {
                if (i3 >= bArr.length) {
                    throw new IllegalArgumentException("Truncated DER high tag");
                }
                int i7 = i3 + 1;
                byte b2 = bArr[i3];
                i5 = (i5 << 7) | (b2 & 127);
                if ((b2 & 128) == 0) {
                    i3 = i7;
                    break;
                }
                i3 = i7;
            }
        }
        int i8 = i5;
        if (i3 >= bArr.length) {
            throw new IllegalArgumentException("Truncated DER length");
        }
        int i9 = i3 + 1;
        byte b3 = bArr[i3];
        int i10 = b3 & 255;
        if ((b3 & 128) != 0) {
            int i11 = b3 & 127;
            if (i11 == 0 || i11 > 4 || i9 + i11 > bArr.length) {
                throw new IllegalArgumentException("Invalid DER length at " + i);
            }
            i10 = 0;
            while (i6 < i11) {
                i10 = (i10 << 8) | (bArr[i9] & 255);
                i6++;
                i9++;
            }
        }
        int i12 = i9;
        if (i10 < 0 || (i2 = i12 + i10) > bArr.length) {
            throw new IllegalArgumentException("DER length out of bounds: " + i10);
        }
        return new a(bArr, i, i12, i2, i4, i8);
    }

    public final byte[] b() {
        return Arrays.copyOfRange(this.a, this.c, this.d);
    }

    public final byte[] c() {
        return Arrays.copyOfRange(this.a, this.b, this.d);
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int i = this.c;
        while (i < this.d) {
            a aVarD = d(i, this.a);
            arrayList.add(aVarD);
            i = aVarD.d;
        }
        return arrayList;
    }
}
