package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10854b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.f10853a;
        if (i9 == 0) {
            this.f10853a = 3;
            a();
            if (this.f10853a != 1) {
                return false;
            }
        } else if (i9 != 1) {
            if (i9 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f10853a;
        if (i9 == 1) {
            this.f10853a = 0;
            return this.f10854b;
        }
        if (i9 != 2) {
            this.f10853a = 3;
            a();
            if (this.f10853a == 1) {
                this.f10853a = 0;
                return this.f10854b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
