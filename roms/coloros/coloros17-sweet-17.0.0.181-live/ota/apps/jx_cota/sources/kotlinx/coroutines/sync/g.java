package kotlinx.coroutines.sync;

/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlinx.coroutines.internal.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f6825b;

    public g(f fVar) {
        this.f6825b = fVar;
    }

    @Override // kotlinx.coroutines.internal.b
    public final void b(Object obj, Object obj2) {
        i.f6828a.compareAndSet((i) obj, this, obj2 == null ? j.f6832e : this.f6825b);
    }

    @Override // kotlinx.coroutines.internal.b
    public final n1.c c(Object obj) {
        f fVar = this.f6825b;
        if (fVar.h() == fVar) {
            return null;
        }
        return j.f6829a;
    }
}
