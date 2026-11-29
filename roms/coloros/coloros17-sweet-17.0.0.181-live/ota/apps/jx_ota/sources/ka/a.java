package ka;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f10752b;

    public /* synthetic */ a(b bVar, int i9) {
        this.f10751a = i9;
        this.f10752b = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f10751a) {
            case 0:
                b bVar = this.f10752b;
                try {
                    b.a(bVar);
                    return null;
                } finally {
                    bVar.f10756e.set(false);
                }
            case 1:
                b.a(this.f10752b);
                return null;
            case 2:
                b.a(this.f10752b);
                return null;
            default:
                b.a(this.f10752b);
                return null;
        }
    }
}
