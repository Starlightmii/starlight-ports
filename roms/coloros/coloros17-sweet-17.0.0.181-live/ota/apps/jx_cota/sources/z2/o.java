package z2;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o3.f f10989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f10990c;

    public /* synthetic */ o(r rVar, o3.f fVar, int i7) {
        this.f10988a = i7;
        this.f10990c = rVar;
        this.f10989b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10988a) {
            case 0:
                o3.f fVar = this.f10989b;
                fVar.f7552b.a();
                synchronized (fVar.f7553c) {
                    synchronized (this.f10990c) {
                        try {
                            q qVar = this.f10990c.f10995a;
                            o3.f fVar2 = this.f10989b;
                            qVar.getClass();
                            if (qVar.f10993a.contains(new p(fVar2, s3.g.f8866b))) {
                                r rVar = this.f10990c;
                                o3.f fVar3 = this.f10989b;
                                rVar.getClass();
                                try {
                                    fVar3.g(rVar.f11009q, 5);
                                } catch (Throwable th) {
                                    throw new b(th);
                                }
                            }
                            this.f10990c.d();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                o3.f fVar4 = this.f10989b;
                fVar4.f7552b.a();
                synchronized (fVar4.f7553c) {
                    synchronized (this.f10990c) {
                        try {
                            q qVar2 = this.f10990c.f10995a;
                            o3.f fVar5 = this.f10989b;
                            qVar2.getClass();
                            if (qVar2.f10993a.contains(new p(fVar5, s3.g.f8866b))) {
                                this.f10990c.f11011s.a();
                                r rVar2 = this.f10990c;
                                o3.f fVar6 = this.f10989b;
                                rVar2.getClass();
                                try {
                                    fVar6.j(rVar2.f11011s, rVar2.f11007o, rVar2.f11014v);
                                    this.f10990c.h(this.f10989b);
                                } catch (Throwable th3) {
                                    throw new b(th3);
                                }
                            }
                            this.f10990c.d();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
