package ra;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Iterable, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f8718a;

    public j(l lVar) {
        this.f8718a = lVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new sa.b(this.f8718a);
    }
}
