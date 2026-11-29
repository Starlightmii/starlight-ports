package x9;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ka.a implements ListIterator {
    public final /* synthetic */ e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i7) {
        super(eVar);
        this.d = eVar;
        b bVar = e.Companion;
        int size = eVar.size();
        bVar.getClass();
        b.b(i7, size);
        this.f6731b = i7;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6731b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6731b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f6731b - 1;
        this.f6731b = i7;
        return this.d.get(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6731b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
