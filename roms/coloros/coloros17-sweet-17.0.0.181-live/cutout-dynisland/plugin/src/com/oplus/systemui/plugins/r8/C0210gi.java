package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0210gi implements InterfaceC0186fm {
    public final InterfaceC0501r3 b;
    public final okio.a c;
    public C0268il d;
    public int e;
    public boolean f;
    public long g;

    public C0210gi(InterfaceC0501r3 interfaceC0501r3) {
        this.b = interfaceC0501r3;
        okio.a aVarF = interfaceC0501r3.f();
        this.c = aVarF;
        C0268il c0268il = aVarF.b;
        this.d = c0268il;
        this.e = c0268il != null ? c0268il.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f = true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0186fm
    public final long q(okio.a aVar, long j) {
        C0268il c0268il;
        C0268il c0268il2;
        if (this.f) {
            throw new IllegalStateException("closed");
        }
        C0268il c0268il3 = this.d;
        okio.a aVar2 = this.c;
        if (c0268il3 != null && (c0268il3 != (c0268il2 = aVar2.b) || this.e != c0268il2.b)) {
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (!this.b.i(this.g + 1)) {
            return -1L;
        }
        if (this.d == null && (c0268il = aVar2.b) != null) {
            this.d = c0268il;
            this.e = c0268il.b;
        }
        long jMin = Math.min(8192L, aVar2.c - this.g);
        long j2 = this.g;
        AbstractC0523rp.a(aVar2.c, j2, jMin);
        if (jMin != 0) {
            aVar.c += jMin;
            C0268il c0268il4 = aVar2.b;
            while (true) {
                long j3 = c0268il4.c - c0268il4.b;
                if (j2 < j3) {
                    break;
                }
                j2 -= j3;
                c0268il4 = c0268il4.f;
            }
            long j4 = jMin;
            while (j4 > 0) {
                C0268il c0268ilC = c0268il4.c();
                int i = (int) (((long) c0268ilC.b) + j2);
                c0268ilC.b = i;
                c0268ilC.c = Math.min(i + ((int) j4), c0268ilC.c);
                C0268il c0268il5 = aVar.b;
                if (c0268il5 == null) {
                    c0268ilC.g = c0268ilC;
                    c0268ilC.f = c0268ilC;
                    aVar.b = c0268ilC;
                } else {
                    c0268il5.g.b(c0268ilC);
                }
                j4 -= (long) (c0268ilC.c - c0268ilC.b);
                c0268il4 = c0268il4.f;
                j2 = 0;
            }
        }
        this.g += jMin;
        return jMin;
    }
}
