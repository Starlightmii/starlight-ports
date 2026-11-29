package k;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c7.h f10568b;

    public /* synthetic */ g(c7.h hVar, int i9) {
        this.f10567a = i9;
        this.f10568b = hVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f10567a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f10567a) {
            case 0:
                c7.h hVar = this.f10568b;
                int iE = hVar.e();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    hVar.h(entry.getKey(), entry.getValue());
                }
                return iE != hVar.e();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f10567a) {
            case 0:
                this.f10568b.b();
                break;
            default:
                this.f10568b.b();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f10567a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                c7.h hVar = this.f10568b;
                int iF = hVar.f(key);
                if (iF < 0) {
                    return false;
                }
                Object objC = hVar.c(iF, 1);
                Object value = entry.getValue();
                return objC == value || (objC != null && objC.equals(value));
            default:
                return this.f10568b.f(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f10567a) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Map mapD = this.f10568b.d();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mapD.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f10567a) {
            case 0:
                break;
        }
        return c7.h.k(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.f10567a) {
            case 0:
                c7.h hVar = this.f10568b;
                int iHashCode = 0;
                for (int iE = hVar.e() - 1; iE >= 0; iE--) {
                    Object objC = hVar.c(iE, 0);
                    Object objC2 = hVar.c(iE, 1);
                    iHashCode += (objC == null ? 0 : objC.hashCode()) ^ (objC2 == null ? 0 : objC2.hashCode());
                }
                return iHashCode;
            default:
                c7.h hVar2 = this.f10568b;
                int iHashCode2 = 0;
                for (int iE2 = hVar2.e() - 1; iE2 >= 0; iE2--) {
                    Object objC3 = hVar2.c(iE2, 0);
                    iHashCode2 += objC3 == null ? 0 : objC3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f10567a) {
            case 0:
                return this.f10568b.e() == 0;
            default:
                return this.f10568b.e() == 0;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f10567a) {
            case 0:
                return new h(this.f10568b);
            default:
                return new f(this.f10568b, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f10567a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                c7.h hVar = this.f10568b;
                int iF = hVar.f(obj);
                if (iF < 0) {
                    return false;
                }
                hVar.i(iF);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f10567a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapD = this.f10568b.d();
                int size = mapD.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mapD.remove(it.next());
                }
                return size != mapD.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f10567a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mapD = this.f10568b.d();
                int size = mapD.size();
                Iterator it = mapD.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != mapD.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f10567a) {
            case 0:
                break;
        }
        return this.f10568b.e();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f10567a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f10568b.u(0, objArr);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f10567a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                c7.h hVar = this.f10568b;
                int iE = hVar.e();
                Object[] objArr = new Object[iE];
                for (int i9 = 0; i9 < iE; i9++) {
                    objArr[i9] = hVar.c(i9, 0);
                }
                return objArr;
        }
    }
}
