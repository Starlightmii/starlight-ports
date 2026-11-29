package i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f9732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f9733b;
    public final /* synthetic */ int c;

    public b(c cVar, c cVar2, int i9) {
        this.c = i9;
        this.f9732a = cVar2;
        this.f9733b = cVar;
    }

    @Override // i.e
    public final void a(c cVar) {
        c cVar2;
        c cVarC = null;
        if (this.f9732a == cVar && cVar == this.f9733b) {
            this.f9733b = null;
            this.f9732a = null;
        }
        c cVar3 = this.f9732a;
        if (cVar3 == cVar) {
            switch (this.c) {
                case 0:
                    cVar2 = cVar3.d;
                    break;
                default:
                    cVar2 = cVar3.c;
                    break;
            }
            this.f9732a = cVar2;
        }
        c cVar4 = this.f9733b;
        if (cVar4 == cVar) {
            c cVar5 = this.f9732a;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarC = c(cVar4);
            }
            this.f9733b = cVarC;
        }
    }

    public final c c(c cVar) {
        switch (this.c) {
            case 0:
                return cVar.c;
            default:
                return cVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9733b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f9733b;
        c cVar2 = this.f9732a;
        this.f9733b = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
        return cVar;
    }
}
