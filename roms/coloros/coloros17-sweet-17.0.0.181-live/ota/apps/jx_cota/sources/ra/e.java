package ra;

import java.util.Iterator;
import java.util.NoSuchElementException;
import okio.Path;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f implements Iterator, aa.f, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f8709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public aa.f f8710c;

    public final RuntimeException a() {
        int i7 = this.f8708a;
        if (i7 == 4) {
            return new NoSuchElementException();
        }
        if (i7 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f8708a);
    }

    @Override // aa.f
    public final aa.k getContext() {
        return aa.l.f198a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7;
        while (true) {
            i7 = this.f8708a;
            if (i7 != 0) {
                break;
            }
            this.f8708a = 5;
            aa.f fVar = this.f8710c;
            ka.i.b(fVar);
            this.f8710c = null;
            fVar.resumeWith(w9.k.f10214a);
        }
        if (i7 == 1) {
            ka.i.b(null);
            throw null;
        }
        if (i7 == 2 || i7 == 3) {
            return true;
        }
        if (i7 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f8708a;
        if (i7 == 0 || i7 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i7 == 2) {
            this.f8708a = 1;
            ka.i.b(null);
            throw null;
        }
        if (i7 != 3) {
            throw a();
        }
        this.f8708a = 0;
        Path path = this.f8709b;
        this.f8709b = null;
        return path;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // aa.f
    public final void resumeWith(Object obj) throws Throwable {
        i.n(obj);
        this.f8708a = 4;
    }
}
