package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0268il {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public C0268il f;
    public C0268il g;

    public C0268il() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final C0268il a() {
        C0268il c0268il = this.f;
        C0268il c0268il2 = c0268il != this ? c0268il : null;
        C0268il c0268il3 = this.g;
        c0268il3.f = c0268il;
        this.f.g = c0268il3;
        this.f = null;
        this.g = null;
        return c0268il2;
    }

    public final void b(C0268il c0268il) {
        c0268il.g = this;
        c0268il.f = this.f;
        this.f.g = c0268il;
        this.f = c0268il;
    }

    public final C0268il c() {
        this.d = true;
        return new C0268il(this.a, this.b, this.c);
    }

    public final void d(C0268il c0268il, int i) {
        if (!c0268il.e) {
            throw new IllegalArgumentException();
        }
        int i2 = c0268il.c;
        int i3 = i2 + i;
        byte[] bArr = c0268il.a;
        if (i3 > 8192) {
            if (c0268il.d) {
                throw new IllegalArgumentException();
            }
            int i4 = c0268il.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(bArr, i4, bArr, 0, i2 - i4);
            c0268il.c -= c0268il.b;
            c0268il.b = 0;
        }
        System.arraycopy(this.a, this.b, bArr, c0268il.c, i);
        c0268il.c += i;
        this.b += i;
    }

    public C0268il(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = true;
        this.e = false;
    }
}
