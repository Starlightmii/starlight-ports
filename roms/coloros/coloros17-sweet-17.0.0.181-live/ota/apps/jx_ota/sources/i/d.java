package i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f9736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9737b = true;
    public final /* synthetic */ f c;

    public d(f fVar) {
        this.c = fVar;
    }

    @Override // i.e
    public final void a(c cVar) {
        c cVar2 = this.f9736a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.d;
            this.f9736a = cVar3;
            this.f9737b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f9737b) {
            return this.c.f9738a != null;
        }
        c cVar = this.f9736a;
        return (cVar == null || cVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f9737b) {
            this.f9737b = false;
            this.f9736a = this.c.f9738a;
        } else {
            c cVar = this.f9736a;
            this.f9736a = cVar != null ? cVar.c : null;
        }
        return this.f9736a;
    }
}
