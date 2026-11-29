package defpackage;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends OutputStream {
    public final ArrayList a = new ArrayList();
    public int b;
    public int c;
    public byte[] d;
    public int e;

    public final void A(int i) {
        int i2 = this.e;
        int i3 = i2 - this.c;
        if (i3 == this.d.length) {
            x(i2 + 1);
            i3 = 0;
        }
        this.d[i3] = (byte) i;
        this.e++;
    }

    public final void B(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        int i4 = i3 + i2;
        int i5 = i3 - this.c;
        int i6 = i2;
        while (i6 > 0) {
            int iMin = Math.min(i6, this.d.length - i5);
            System.arraycopy(bArr, (i + i2) - i6, this.d, i5, iMin);
            i6 -= iMin;
            if (i6 > 0) {
                x(i4);
                i5 = 0;
            }
        }
        this.e = i4;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final String toString() {
        return new String(y(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        A(i);
    }

    public final void x(int i) {
        int i2 = this.b;
        ArrayList arrayList = this.a;
        if (i2 < arrayList.size() - 1) {
            this.c += this.d.length;
            int i3 = this.b + 1;
            this.b = i3;
            this.d = (byte[]) arrayList.get(i3);
            return;
        }
        byte[] bArr = this.d;
        if (bArr == null) {
            this.c = 0;
        } else {
            i = Math.max(bArr.length << 1, i - this.c);
            this.c += this.d.length;
        }
        this.b++;
        byte[] bArr2 = c8.a;
        byte[] bArr3 = new byte[i];
        this.d = bArr3;
        arrayList.add(bArr3);
    }

    public abstract byte[] y();

    public final byte[] z() {
        int i = this.e;
        if (i == 0) {
            return c8.a;
        }
        byte[] bArr = c8.a;
        byte[] bArr2 = new byte[i];
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            byte[] bArr3 = (byte[]) obj;
            int iMin = Math.min(bArr3.length, i);
            System.arraycopy(bArr3, 0, bArr2, i2, iMin);
            i2 += iMin;
            i -= iMin;
            if (i == 0) {
                break;
            }
        }
        return bArr2;
    }
}
