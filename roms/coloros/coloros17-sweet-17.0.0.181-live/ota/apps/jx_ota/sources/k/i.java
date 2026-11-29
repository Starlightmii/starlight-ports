package k;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Collection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c7.h f10571a;

    public i(c7.h hVar) {
        this.f10571a = hVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f10571a.b();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f10571a.g(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f10571a.e() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new f(this.f10571a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        c7.h hVar = this.f10571a;
        int iG = hVar.g(obj);
        if (iG < 0) {
            return false;
        }
        hVar.i(iG);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        c7.h hVar = this.f10571a;
        int iE = hVar.e();
        int i9 = 0;
        boolean z10 = false;
        while (i9 < iE) {
            if (collection.contains(hVar.c(i9, 1))) {
                hVar.i(i9);
                i9--;
                iE--;
                z10 = true;
            }
            i9++;
        }
        return z10;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        c7.h hVar = this.f10571a;
        int iE = hVar.e();
        int i9 = 0;
        boolean z10 = false;
        while (i9 < iE) {
            if (!collection.contains(hVar.c(i9, 1))) {
                hVar.i(i9);
                i9--;
                iE--;
                z10 = true;
            }
            i9++;
        }
        return z10;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f10571a.e();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        c7.h hVar = this.f10571a;
        int iE = hVar.e();
        Object[] objArr = new Object[iE];
        for (int i9 = 0; i9 < iE; i9++) {
            objArr[i9] = hVar.c(i9, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f10571a.u(1, objArr);
    }
}
