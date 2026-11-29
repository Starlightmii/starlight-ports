package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11259f = AtomicIntegerFieldUpdater.newUpdater(v0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sf.b f11260e;

    public v0(sf.b bVar) {
        this.f11260e = bVar;
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        return true;
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        if (f11259f.compareAndSet(this, 0, 1)) {
            this.f11260e.invoke(th);
        }
    }
}
