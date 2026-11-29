package androidx.emoji2.text;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1398a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f1399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f1400c;
    public s d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1402f;

    public p(s sVar) {
        this.f1399b = sVar;
        this.f1400c = sVar;
    }

    public final void a() {
        this.f1398a = 1;
        this.f1400c = this.f1399b;
        this.f1402f = 0;
    }

    public final boolean b() {
        r0.a aVarB = this.f1400c.f1411b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.d).get(iA + aVarB.f6300a) == 0) || this.f1401e == 65039;
    }
}
