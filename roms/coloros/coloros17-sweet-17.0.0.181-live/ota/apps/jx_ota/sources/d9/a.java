package d9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f8540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8541b;
    public final /* synthetic */ b c;

    public a(b bVar, Iterator it) {
        this.c = bVar;
        this.f8540a = it;
        a();
    }

    public final void a() {
        this.f8541b = null;
        while (true) {
            Iterator it = this.f8540a;
            if (!it.hasNext() || this.f8541b != null) {
                return;
            }
            Object next = it.next();
            if (this.c.contains(next)) {
                this.f8541b = next;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8541b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f8541b;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        a();
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
