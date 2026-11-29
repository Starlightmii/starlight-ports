package retrofit2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f12872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f12873b;

    public k(Executor executor, c cVar) {
        this.f12872a = executor;
        this.f12873b = cVar;
    }

    @Override // retrofit2.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c clone() {
        return new k(this.f12872a, this.f12873b.clone());
    }

    @Override // retrofit2.c
    public final void cancel() {
        this.f12873b.cancel();
    }

    @Override // retrofit2.c
    public final k0 execute() {
        return this.f12873b.execute();
    }

    @Override // retrofit2.c
    public final void k(f fVar) {
        this.f12873b.k(new a8.d(this, 18, fVar, false));
    }

    @Override // retrofit2.c
    public final boolean m() {
        return this.f12873b.m();
    }

    @Override // retrofit2.c
    public final okhttp3.f0 request() {
        return this.f12873b.request();
    }
}
