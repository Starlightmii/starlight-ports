package i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f6285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6286c;

    public b(c cVar, c cVar2, int i7) {
        this.f6286c = i7;
        this.f6284a = cVar2;
        this.f6285b = cVar;
    }

    @Override // i.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f6284a == cVar && cVar == this.f6285b) {
            this.f6285b = null;
            this.f6284a = null;
        }
        c cVar3 = this.f6284a;
        if (cVar3 == cVar) {
            switch (this.f6286c) {
                case 0:
                    cVar2 = cVar3.d;
                    break;
                default:
                    cVar2 = cVar3.f6289c;
                    break;
            }
            this.f6284a = cVar2;
        }
        c cVar4 = this.f6285b;
        if (cVar4 == cVar) {
            c cVar5 = this.f6284a;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f6285b = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f6286c) {
            case 0:
                return cVar.f6289c;
            default:
                return cVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6285b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f6285b;
        c cVar2 = this.f6284a;
        this.f6285b = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
