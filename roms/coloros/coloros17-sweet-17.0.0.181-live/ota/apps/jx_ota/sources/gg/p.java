package gg;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f9284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f9286g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, q qVar, int i9, long j2) {
        super(str, true);
        this.f9284e = qVar;
        this.f9285f = i9;
        this.f9286g = j2;
    }

    @Override // dg.a
    public final long a() {
        q qVar = this.f9284e;
        try {
            qVar.D.h(this.f9285f, this.f9286g);
            return -1L;
        } catch (IOException e3) {
            qVar.b(e3);
            return -1L;
        }
    }
}
