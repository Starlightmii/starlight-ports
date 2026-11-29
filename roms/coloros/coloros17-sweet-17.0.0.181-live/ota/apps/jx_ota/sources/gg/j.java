package gg;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f9267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, q qVar, int i9, int i10) {
        super(str, true);
        this.f9267e = qVar;
        this.f9268f = i9;
        this.f9269g = i10;
    }

    @Override // dg.a
    public final long a() {
        int i9 = this.f9268f;
        int i10 = this.f9269g;
        q qVar = this.f9267e;
        qVar.getClass();
        try {
            qVar.D.f(i9, i10, true);
            return -1L;
        } catch (IOException e3) {
            qVar.b(e3);
            return -1L;
        }
    }
}
