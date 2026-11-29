package pa;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8295c;
    public int d;

    public b(char c5, int i7) {
        this.f8293a = i7;
        this.f8294b = c5;
        boolean z10 = false;
        if (i7 <= 0 ? ka.i.f(1, c5) >= 0 : ka.i.f(1, c5) <= 0) {
            z10 = true;
        }
        this.f8295c = z10;
        this.d = z10 ? (char) 1 : c5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8295c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.d;
        if (i7 != this.f8294b) {
            this.d = this.f8293a + i7;
        } else {
            if (!this.f8295c) {
                throw new NoSuchElementException();
            }
            this.f8295c = false;
        }
        return Character.valueOf((char) i7);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
