package i;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6291b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f6292c;

    public d(f fVar) {
        this.f6292c = fVar;
    }

    @Override // i.e
    public final void a(c cVar) {
        c cVar2 = this.f6290a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.d;
            this.f6290a = cVar3;
            this.f6291b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6291b) {
            return this.f6292c.f6293a != null;
        }
        c cVar = this.f6290a;
        return (cVar == null || cVar.f6289c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6291b) {
            this.f6291b = false;
            this.f6290a = this.f6292c.f6293a;
        } else {
            c cVar = this.f6290a;
            this.f6290a = cVar != null ? cVar.f6289c : null;
        }
        return this.f6290a;
    }
}
