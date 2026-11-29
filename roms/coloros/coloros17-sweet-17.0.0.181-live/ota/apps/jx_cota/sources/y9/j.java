package y9;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends x9.g implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f10848b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10849a;

    static {
        e eVar = e.f10830n;
        f10848b = new j(e.f10830n);
    }

    public j(e eVar) {
        ka.i.e(eVar, "backing");
        this.f10849a = eVar;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f10849a.f10841m) {
            return new h(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // x9.g
    public final int a() {
        return this.f10849a.f10838i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f10849a.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        ka.i.e(collection, "elements");
        this.f10849a.b();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f10849a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f10849a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f10849a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        e eVar = this.f10849a;
        eVar.getClass();
        return new c(eVar, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        e eVar = this.f10849a;
        eVar.b();
        int iF = eVar.f(obj);
        if (iF < 0) {
            iF = -1;
        } else {
            eVar.j(iF);
        }
        return iF >= 0;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        ka.i.e(collection, "elements");
        this.f10849a.b();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        ka.i.e(collection, "elements");
        this.f10849a.b();
        return super.retainAll(collection);
    }
}
