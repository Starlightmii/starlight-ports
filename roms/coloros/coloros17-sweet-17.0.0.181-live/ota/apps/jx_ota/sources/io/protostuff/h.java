package io.protostuff;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9999b;
    public int c;
    public final h d;

    public h(int i9, h hVar) {
        this(new byte[i9], 0, 0, hVar);
    }

    public h(byte[] bArr, int i9, int i10) {
        this.f9998a = bArr;
        this.f9999b = i9;
        this.c = i10;
    }

    public h(byte[] bArr, h hVar) {
        this(bArr, 0, 0);
        hVar.d = this;
    }

    public h(byte[] bArr, int i9, int i10, h hVar) {
        this(bArr, i9, i10);
        hVar.d = this;
    }

    public h(h hVar, h hVar2) {
        this.f9998a = hVar.f9998a;
        int i9 = hVar.c;
        this.f9999b = i9;
        this.c = i9;
        hVar2.d = this;
    }
}
