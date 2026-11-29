package kotlin.collections;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends kotlin.i implements ListIterator {
    public final /* synthetic */ e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i9) {
        super(eVar);
        this.d = eVar;
        b bVar = e.Companion;
        int size = eVar.size();
        bVar.getClass();
        b.b(i9, size);
        this.f10894b = i9;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10894b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10894b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f10894b - 1;
        this.f10894b = i9;
        return this.d.get(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10894b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
