package kotlinx.coroutines.sync;

import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ta.d f6823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f6824f;

    public d(i iVar, ta.d dVar) {
        this.f6824f = iVar;
        this.f6823e = dVar;
    }

    @Override // kotlinx.coroutines.sync.e
    public final void o() {
        ta.d dVar = this.f6823e;
        dVar.k(dVar.f9488c);
    }

    @Override // kotlinx.coroutines.sync.e
    public final boolean p() {
        if (e.d.compareAndSet(this, 0, 1)) {
            if (this.f6823e.u(k.f10214a, new c(this.f6824f, this)) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.coroutines.internal.j
    public final String toString() {
        return "LockCont[null, " + this.f6823e + "] for " + this.f6824f;
    }
}
