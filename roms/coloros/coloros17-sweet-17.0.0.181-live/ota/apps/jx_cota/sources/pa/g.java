package pa;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8310c;
    public int d;

    public g(int i7, int i10, int i11) {
        this.f8308a = i11;
        this.f8309b = i10;
        boolean z10 = false;
        if (i11 <= 0 ? i7 >= i10 : i7 <= i10) {
            z10 = true;
        }
        this.f8310c = z10;
        this.d = z10 ? i7 : i10;
    }

    public final int a() {
        int i7 = this.d;
        if (i7 != this.f8309b) {
            this.d = this.f8308a + i7;
            return i7;
        }
        if (!this.f8310c) {
            throw new NoSuchElementException();
        }
        this.f8310c = false;
        return i7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8310c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
