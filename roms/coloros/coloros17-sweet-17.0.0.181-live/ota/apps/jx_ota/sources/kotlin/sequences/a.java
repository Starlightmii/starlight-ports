package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f10943a;

    public a(j jVar) {
        this.f10943a = new AtomicReference(jVar);
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        j jVar = (j) this.f10943a.getAndSet(null);
        if (jVar != null) {
            return jVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
