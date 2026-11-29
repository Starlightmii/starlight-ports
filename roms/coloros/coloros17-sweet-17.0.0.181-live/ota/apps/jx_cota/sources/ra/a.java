package ra;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f8702a;

    public a(h hVar) {
        this.f8702a = new AtomicReference(hVar);
    }

    @Override // ra.d
    public final Iterator iterator() {
        d dVar = (d) this.f8702a.getAndSet(null);
        if (dVar != null) {
            return dVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
