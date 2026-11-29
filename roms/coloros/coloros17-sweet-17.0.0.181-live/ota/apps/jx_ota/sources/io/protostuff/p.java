package io.protostuff;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends v {
    public final void a(int i9, boolean z10) throws IOException {
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeByte(z10 ? (byte) 1 : (byte) 0, this, writeSink.writeVarInt32(i9 << 3, this, hVar));
    }

    public final void b(int i9, byte[] bArr) {
        int length = bArr.length;
        int length2 = bArr.length;
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeByteArray(bArr, 0, length, this, writeSink.writeVarInt32(length2, this, writeSink.writeVarInt32((i9 << 3) | 2, this, hVar)));
    }

    public final void c(int i9, c cVar, boolean z10) {
        b(i9, cVar.f9994a);
    }

    public final void d(int i9, double d) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeInt64LE(jDoubleToRawLongBits, this, writeSink.writeVarInt32((i9 << 3) | 1, this, hVar));
    }

    public final void e(int i9, long j2) {
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeInt64LE(j2, this, writeSink.writeVarInt32((i9 << 3) | 1, this, hVar));
    }

    public final void f(float f3, int i9) {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeInt32LE(iFloatToRawIntBits, this, writeSink.writeVarInt32((i9 << 3) | 5, this, hVar));
    }

    public final void g(int i9, int i10) {
        WriteSink writeSink = this.c;
        if (i10 < 0) {
            this.f10247a = writeSink.writeVarInt64(i10, this, writeSink.writeVarInt32(i9 << 3, this, this.f10247a));
        } else {
            this.f10247a = writeSink.writeVarInt32(i10, this, writeSink.writeVarInt32(i9 << 3, this, this.f10247a));
        }
    }

    public final void h(int i9, long j2) {
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeVarInt64(j2, this, writeSink.writeVarInt32(i9 << 3, this, hVar));
    }

    public final void i(int i9, Object obj, q qVar) {
        int i10 = i9 << 3;
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeVarInt32(i10 | 3, this, hVar);
        qVar.f(this, obj);
        this.f10247a = writeSink.writeVarInt32(i10 | 4, this, this.f10247a);
    }

    public final void j(int i9, CharSequence charSequence) {
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeStrUTF8VarDelimited(charSequence, this, writeSink.writeVarInt32((i9 << 3) | 2, this, hVar));
    }

    public final void k(int i9, int i10) {
        h hVar = this.f10247a;
        WriteSink writeSink = this.c;
        this.f10247a = writeSink.writeVarInt32(i10, this, writeSink.writeVarInt32(i9 << 3, this, hVar));
    }
}
