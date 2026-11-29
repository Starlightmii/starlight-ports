package id;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f9944b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9947g;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[buffer=");
        sb2.append(Arrays.toString(this.f9944b));
        sb2.append(" currentLinePos=");
        sb2.append(this.f9946f);
        sb2.append(" eof=");
        sb2.append(this.f9945e);
        sb2.append(" ibitWorkArea=");
        sb2.append(this.f9943a);
        sb2.append(" lbitWorkArea=0 modulus=");
        sb2.append(this.f9947g);
        sb2.append(" pos=");
        sb2.append(this.c);
        sb2.append(" readPos=");
        return dc.a.h(sb2, this.d, "]");
    }
}
