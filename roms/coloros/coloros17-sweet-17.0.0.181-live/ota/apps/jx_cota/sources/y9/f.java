package y9;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends x9.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f10843b;

    public /* synthetic */ f(e eVar, int i7) {
        this.f10842a = i7;
        this.f10843b = eVar;
    }

    @Override // x9.g
    public final int a() {
        switch (this.f10842a) {
            case 0:
                break;
        }
        return this.f10843b.f10838i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f10842a) {
            case 0:
                ka.i.e((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f10842a) {
            case 0:
                ka.i.e(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                ka.i.e(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f10842a) {
            case 0:
                this.f10843b.clear();
                break;
            default:
                this.f10843b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f10842a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                ka.i.e(entry, "element");
                return this.f10843b.d(entry);
            default:
                return this.f10843b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f10842a) {
            case 0:
                ka.i.e(collection, "elements");
                return this.f10843b.c(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f10842a) {
            case 0:
                break;
        }
        return this.f10843b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f10842a) {
            case 0:
                e eVar = this.f10843b;
                eVar.getClass();
                return new c(eVar, 0);
            default:
                e eVar2 = this.f10843b;
                eVar2.getClass();
                return new c(eVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f10842a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                ka.i.e(entry, "element");
                e eVar = this.f10843b;
                eVar.getClass();
                eVar.b();
                int iF = eVar.f(entry.getKey());
                if (iF < 0) {
                    return false;
                }
                Object[] objArr = eVar.f10832b;
                ka.i.b(objArr);
                if (!ka.i.a(objArr[iF], entry.getValue())) {
                    return false;
                }
                eVar.j(iF);
                return true;
            default:
                e eVar2 = this.f10843b;
                eVar2.b();
                int iF2 = eVar2.f(obj);
                if (iF2 < 0) {
                    iF2 = -1;
                } else {
                    eVar2.j(iF2);
                }
                return iF2 >= 0;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f10842a) {
            case 0:
                ka.i.e(collection, "elements");
                this.f10843b.b();
                break;
            default:
                ka.i.e(collection, "elements");
                this.f10843b.b();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f10842a) {
            case 0:
                ka.i.e(collection, "elements");
                this.f10843b.b();
                break;
            default:
                ka.i.e(collection, "elements");
                this.f10843b.b();
                break;
        }
        return super.retainAll(collection);
    }
}
