package ra;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8707b;

    public c(d dVar, int i7) {
        this.f8706a = dVar;
        this.f8707b = i7;
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i7 + '.').toString());
    }

    @Override // ra.d
    public final Iterator iterator() {
        return new b(this);
    }
}
