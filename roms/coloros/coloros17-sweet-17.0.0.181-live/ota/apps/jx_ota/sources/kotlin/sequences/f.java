package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f10948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10949b = -1;
    public Object c;
    public final /* synthetic */ g d;

    public f(g gVar) {
        this.d = gVar;
        this.f10948a = gVar.f10950a.iterator();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.Lambda, sf.b] */
    public final void a() {
        Object next;
        g gVar;
        do {
            Iterator it = this.f10948a;
            if (!it.hasNext()) {
                this.f10949b = 0;
                return;
            } else {
                next = it.next();
                gVar = this.d;
            }
        } while (((Boolean) gVar.c.invoke(next)).booleanValue() != gVar.f10951b);
        this.c = next;
        this.f10949b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f10949b == -1) {
            a();
        }
        return this.f10949b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f10949b == -1) {
            a();
        }
        if (this.f10949b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.c;
        this.c = null;
        this.f10949b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
