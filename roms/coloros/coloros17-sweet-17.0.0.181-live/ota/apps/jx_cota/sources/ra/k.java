package ra;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f8719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f8720b;

    public k(l lVar) {
        this.f8720b = lVar;
        this.f8719a = ((d) lVar.f8723c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8719a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ja.l, ka.j] */
    @Override // java.util.Iterator
    public final Object next() {
        return this.f8720b.f8722b.invoke(this.f8719a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
