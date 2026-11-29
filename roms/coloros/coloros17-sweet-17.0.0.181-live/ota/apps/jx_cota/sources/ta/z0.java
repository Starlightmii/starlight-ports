package ta;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements x0, ja.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9489a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.internal.j f9490b;

    public z0(kotlinx.coroutines.sync.d dVar) {
        this.f9490b = dVar;
    }

    public final void a(Throwable th) {
        switch (this.f9489a) {
            case 0:
                ((kotlinx.coroutines.sync.d) this.f9490b).m();
                break;
            default:
                ((va.a) this.f9490b).m();
                break;
        }
    }

    @Override // ja.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f9489a) {
            case 0:
                a((Throwable) obj);
                break;
            default:
                a((Throwable) obj);
                break;
        }
        return w9.k.f10214a;
    }

    public final String toString() {
        switch (this.f9489a) {
            case 0:
                return "RemoveOnCancel[" + ((kotlinx.coroutines.sync.d) this.f9490b) + ']';
            default:
                return "RemoveReceiveOnCancel[" + ((va.a) this.f9490b) + ']';
        }
    }

    public z0(va.a aVar, va.f fVar) {
        this.f9490b = aVar;
    }
}
