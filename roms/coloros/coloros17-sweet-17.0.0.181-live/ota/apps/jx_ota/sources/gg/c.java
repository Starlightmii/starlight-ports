package gg;

import java.io.IOException;
import java.util.ArrayList;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public final BufferedSource c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9249g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9245a = 4096;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9246b = new ArrayList();
    public b[] d = new b[8];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9247e = 7;

    public c(t tVar) {
        this.c = Okio.buffer(tVar);
    }

    public final int a(int i9) {
        int i10;
        int i11 = 0;
        if (i9 > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i10 = this.f9247e;
                if (length < i10 || i9 <= 0) {
                    break;
                }
                b bVar = this.d[length];
                kotlin.jvm.internal.j.d(bVar);
                int i12 = bVar.c;
                i9 -= i12;
                this.f9249g -= i12;
                this.f9248f--;
                i11++;
            }
            b[] bVarArr = this.d;
            System.arraycopy(bVarArr, i10 + 1, bVarArr, i10 + 1 + i11, this.f9248f);
            this.f9247e += i11;
        }
        return i11;
    }

    public final ByteString b(int i9) throws IOException {
        if (i9 >= 0) {
            b[] bVarArr = e.f9259a;
            if (i9 <= bVarArr.length - 1) {
                return bVarArr[i9].f9242a;
            }
        }
        int length = this.f9247e + 1 + (i9 - e.f9259a.length);
        if (length >= 0) {
            b[] bVarArr2 = this.d;
            if (length < bVarArr2.length) {
                b bVar = bVarArr2[length];
                kotlin.jvm.internal.j.d(bVar);
                return bVar.f9242a;
            }
        }
        throw new IOException("Header index too large " + (i9 + 1));
    }

    public final void c(b bVar) {
        this.f9246b.add(bVar);
        int i9 = this.f9245a;
        int i10 = bVar.c;
        if (i10 > i9) {
            b[] bVarArr = this.d;
            kotlin.collections.k.P(bVarArr, null, 0, bVarArr.length);
            this.f9247e = this.d.length - 1;
            this.f9248f = 0;
            this.f9249g = 0;
            return;
        }
        a((this.f9249g + i10) - i9);
        int i11 = this.f9248f + 1;
        b[] bVarArr2 = this.d;
        if (i11 > bVarArr2.length) {
            b[] bVarArr3 = new b[bVarArr2.length * 2];
            System.arraycopy(bVarArr2, 0, bVarArr3, bVarArr2.length, bVarArr2.length);
            this.f9247e = this.d.length - 1;
            this.d = bVarArr3;
        }
        int i12 = this.f9247e;
        this.f9247e = i12 - 1;
        this.d[i12] = bVar;
        this.f9248f++;
        this.f9249g += i10;
    }

    public final ByteString d() {
        int i9;
        BufferedSource source = this.c;
        byte b4 = source.readByte();
        byte[] bArr = cg.b.f2947a;
        int i10 = b4 & 255;
        int i11 = 0;
        boolean z10 = (b4 & 128) == 128;
        long jE = e(i10, 127);
        if (!z10) {
            return source.readByteString(jE);
        }
        Buffer buffer = new Buffer();
        int[] iArr = a0.f9235a;
        kotlin.jvm.internal.j.g(source, "source");
        com.google.android.material.datepicker.s sVar = a0.c;
        com.google.android.material.datepicker.s sVar2 = sVar;
        int i12 = 0;
        for (long j2 = 0; j2 < jE; j2++) {
            byte b6 = source.readByte();
            byte[] bArr2 = cg.b.f2947a;
            i11 = (i11 << 8) | (b6 & 255);
            i12 += 8;
            while (i12 >= 8) {
                com.google.android.material.datepicker.s[] sVarArr = (com.google.android.material.datepicker.s[]) sVar2.d;
                kotlin.jvm.internal.j.d(sVarArr);
                sVar2 = sVarArr[(i11 >>> (i12 - 8)) & 255];
                kotlin.jvm.internal.j.d(sVar2);
                if (((com.google.android.material.datepicker.s[]) sVar2.d) == null) {
                    buffer.writeByte(sVar2.f5539b);
                    i12 -= sVar2.c;
                    sVar2 = sVar;
                } else {
                    i12 -= 8;
                }
            }
        }
        while (i12 > 0) {
            com.google.android.material.datepicker.s[] sVarArr2 = (com.google.android.material.datepicker.s[]) sVar2.d;
            kotlin.jvm.internal.j.d(sVarArr2);
            com.google.android.material.datepicker.s sVar3 = sVarArr2[(i11 << (8 - i12)) & 255];
            kotlin.jvm.internal.j.d(sVar3);
            if (((com.google.android.material.datepicker.s[]) sVar3.d) != null || (i9 = sVar3.c) > i12) {
                break;
            }
            buffer.writeByte(sVar3.f5539b);
            i12 -= i9;
            sVar2 = sVar;
        }
        return buffer.readByteString();
    }

    public final int e(int i9, int i10) {
        int i11 = i9 & i10;
        if (i11 < i10) {
            return i11;
        }
        int i12 = 0;
        while (true) {
            byte b4 = this.c.readByte();
            byte[] bArr = cg.b.f2947a;
            int i13 = b4 & 255;
            if ((b4 & 128) == 0) {
                return i10 + (i13 << i12);
            }
            i10 += (b4 & 127) << i12;
            i12 += 7;
        }
    }
}
