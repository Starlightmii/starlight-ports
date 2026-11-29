package gg;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Buffer f9253b;
    public boolean d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9258i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9252a = true;
    public int c = CborTagType.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9254e = 4096;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f9255f = new b[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9256g = 7;

    public d(Buffer buffer) {
        this.f9253b = buffer;
    }

    public final void a(int i9) {
        int i10;
        if (i9 > 0) {
            int length = this.f9255f.length - 1;
            int i11 = 0;
            while (true) {
                i10 = this.f9256g;
                if (length < i10 || i9 <= 0) {
                    break;
                }
                b bVar = this.f9255f[length];
                kotlin.jvm.internal.j.d(bVar);
                i9 -= bVar.c;
                int i12 = this.f9258i;
                b bVar2 = this.f9255f[length];
                kotlin.jvm.internal.j.d(bVar2);
                this.f9258i = i12 - bVar2.c;
                this.f9257h--;
                i11++;
                length--;
            }
            b[] bVarArr = this.f9255f;
            int i13 = i10 + 1;
            System.arraycopy(bVarArr, i13, bVarArr, i13 + i11, this.f9257h);
            b[] bVarArr2 = this.f9255f;
            int i14 = this.f9256g + 1;
            Arrays.fill(bVarArr2, i14, i14 + i11, (Object) null);
            this.f9256g += i11;
        }
    }

    public final void b(b bVar) {
        int i9 = this.f9254e;
        int i10 = bVar.c;
        if (i10 > i9) {
            b[] bVarArr = this.f9255f;
            kotlin.collections.k.P(bVarArr, null, 0, bVarArr.length);
            this.f9256g = this.f9255f.length - 1;
            this.f9257h = 0;
            this.f9258i = 0;
            return;
        }
        a((this.f9258i + i10) - i9);
        int i11 = this.f9257h + 1;
        b[] bVarArr2 = this.f9255f;
        if (i11 > bVarArr2.length) {
            b[] bVarArr3 = new b[bVarArr2.length * 2];
            System.arraycopy(bVarArr2, 0, bVarArr3, bVarArr2.length, bVarArr2.length);
            this.f9256g = this.f9255f.length - 1;
            this.f9255f = bVarArr3;
        }
        int i12 = this.f9256g;
        this.f9256g = i12 - 1;
        this.f9255f[i12] = bVar;
        this.f9257h++;
        this.f9258i += i10;
    }

    public final void c(ByteString data) throws IOException {
        kotlin.jvm.internal.j.g(data, "data");
        boolean z10 = this.f9252a;
        Buffer buffer = this.f9253b;
        if (z10) {
            int[] iArr = a0.f9235a;
            int size = data.size();
            long j2 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                byte b4 = data.getByte(i9);
                byte[] bArr = cg.b.f2947a;
                j2 += (long) a0.f9236b[b4 & 255];
            }
            if (((int) ((j2 + ((long) 7)) >> 3)) < data.size()) {
                Buffer buffer2 = new Buffer();
                int[] iArr2 = a0.f9235a;
                int size2 = data.size();
                long j3 = 0;
                int i10 = 0;
                for (int i11 = 0; i11 < size2; i11++) {
                    byte b6 = data.getByte(i11);
                    byte[] bArr2 = cg.b.f2947a;
                    int i12 = b6 & 255;
                    int i13 = a0.f9235a[i12];
                    byte b10 = a0.f9236b[i12];
                    j3 = (j3 << b10) | ((long) i13);
                    i10 += b10;
                    while (i10 >= 8) {
                        i10 -= 8;
                        buffer2.writeByte((int) (j3 >> i10));
                    }
                }
                if (i10 > 0) {
                    buffer2.writeByte((int) ((255 >>> i10) | (j3 << (8 - i10))));
                }
                ByteString byteString = buffer2.readByteString();
                e(byteString.size(), 127, 128);
                buffer.write(byteString);
                return;
            }
        }
        e(data.size(), 127, 0);
        buffer.write(data);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws IOException {
        int length;
        int length2;
        if (this.d) {
            int i9 = this.c;
            if (i9 < this.f9254e) {
                e(i9, 31, 32);
            }
            this.d = false;
            this.c = CborTagType.MAX_VALUE;
            e(this.f9254e, 31, 32);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) arrayList.get(i10);
            ByteString asciiLowercase = bVar.f9242a.toAsciiLowercase();
            Integer num = (Integer) e.f9260b.get(asciiLowercase);
            ByteString byteString = bVar.f9243b;
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    b[] bVarArr = e.f9259a;
                    if (kotlin.jvm.internal.j.b(bVarArr[iIntValue].f9243b, byteString)) {
                        length = length2;
                    } else if (kotlin.jvm.internal.j.b(bVarArr[length2].f9243b, byteString)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f9255f.length;
                for (int i11 = this.f9256g + 1; i11 < length3; i11++) {
                    b bVar2 = this.f9255f[i11];
                    kotlin.jvm.internal.j.d(bVar2);
                    if (kotlin.jvm.internal.j.b(bVar2.f9242a, asciiLowercase)) {
                        b bVar3 = this.f9255f[i11];
                        kotlin.jvm.internal.j.d(bVar3);
                        if (kotlin.jvm.internal.j.b(bVar3.f9243b, byteString)) {
                            length2 = e.f9259a.length + (i11 - this.f9256g);
                            break;
                        } else if (length == -1) {
                            length = (i11 - this.f9256g) + e.f9259a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.f9253b.writeByte(64);
                c(asciiLowercase);
                c(byteString);
                b(bVar);
            } else if (!asciiLowercase.startsWith(b.d) || kotlin.jvm.internal.j.b(b.f9241i, asciiLowercase)) {
                e(length, 63, 64);
                c(byteString);
                b(bVar);
            } else {
                e(length, 15, 0);
                c(byteString);
            }
        }
    }

    public final void e(int i9, int i10, int i11) {
        Buffer buffer = this.f9253b;
        if (i9 < i10) {
            buffer.writeByte(i9 | i11);
            return;
        }
        buffer.writeByte(i11 | i10);
        int i12 = i9 - i10;
        while (i12 >= 128) {
            buffer.writeByte(128 | (i12 & 127));
            i12 >>>= 7;
        }
        buffer.writeByte(i12);
    }
}
