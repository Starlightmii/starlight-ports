package ra;

import java.util.Iterator;
import x9.m;
import x9.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8703a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f8704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8705c;

    public b(Iterator it) {
        ka.i.e(it, "iterator");
        this.f8704b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f8703a) {
            case 0:
                break;
            default:
                return this.f8704b.hasNext();
        }
        while (true) {
            int i7 = this.f8705c;
            it = this.f8704b;
            if (i7 > 0 && it.hasNext()) {
                it.next();
                this.f8705c--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f8703a) {
            case 0:
                break;
            default:
                int i7 = this.f8705c;
                this.f8705c = i7 + 1;
                if (i7 >= 0) {
                    return new w(i7, this.f8704b.next());
                }
                m.x();
                throw null;
        }
        while (true) {
            int i10 = this.f8705c;
            it = this.f8704b;
            if (i10 > 0 && it.hasNext()) {
                it.next();
                this.f8705c--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8703a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(c cVar) {
        this.f8704b = cVar.f8706a.iterator();
        this.f8705c = cVar.f8707b;
    }
}
