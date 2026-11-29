package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ta.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa.k f6756a;

    public d(aa.k kVar) {
        this.f6756a = kVar;
    }

    @Override // ta.r
    public final aa.k c() {
        return this.f6756a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f6756a + ')';
    }
}
