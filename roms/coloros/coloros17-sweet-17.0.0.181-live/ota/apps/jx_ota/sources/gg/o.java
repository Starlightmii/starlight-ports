package gg;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f9282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f9283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, q qVar, long j2) {
        super(str, true);
        this.f9282e = qVar;
        this.f9283f = j2;
    }

    @Override // dg.a
    public final long a() {
        q qVar;
        boolean z10;
        synchronized (this.f9282e) {
            qVar = this.f9282e;
            long j2 = qVar.f9297s;
            long j3 = qVar.f9296r;
            if (j2 < j3) {
                z10 = true;
            } else {
                qVar.f9296r = j3 + 1;
                z10 = false;
            }
        }
        if (z10) {
            qVar.b(null);
            return -1L;
        }
        try {
            qVar.D.f(1, 0, false);
        } catch (IOException e3) {
            qVar.b(e3);
        }
        return this.f9283f;
    }
}
