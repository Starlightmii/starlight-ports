package d9;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f8542a = new ConcurrentHashMap();
    public final AtomicLong c = new AtomicLong(System.currentTimeMillis());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8543b = 300000;

    public final void a(boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = this.c;
        long j2 = atomicLong.get();
        if (z10 || jCurrentTimeMillis - j2 >= 300000) {
            if (atomicLong.compareAndSet(j2, jCurrentTimeMillis) || z10) {
                ConcurrentHashMap concurrentHashMap = this.f8542a;
                int iMax = Math.max(10, concurrentHashMap.size() / 10);
                Iterator it = concurrentHashMap.entrySet().iterator();
                int i9 = 0;
                while (it.hasNext() && i9 < iMax) {
                    if (jCurrentTimeMillis > ((Long) ((Map.Entry) it.next()).getValue()).longValue()) {
                        it.remove();
                        i9++;
                    }
                }
            }
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        this.f8542a.put(obj, Long.valueOf(System.currentTimeMillis() + this.f8543b));
        a(false);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            add(it.next());
            z10 = true;
        }
        return z10;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f8542a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        ConcurrentHashMap concurrentHashMap = this.f8542a;
        Long l4 = (Long) concurrentHashMap.get(obj);
        if (l4 == null) {
            return false;
        }
        if (System.currentTimeMillis() <= l4.longValue()) {
            return true;
        }
        concurrentHashMap.remove(obj);
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        a(false);
        return new a(this, this.f8542a.keySet().iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f8542a.remove(obj) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (remove(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        Iterator it = iterator();
        boolean z10 = false;
        while (true) {
            a aVar = (a) it;
            if (!aVar.hasNext()) {
                return z10;
            }
            Object next = aVar.next();
            if (!collection.contains(next)) {
                remove(next);
                z10 = true;
            }
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        a(false);
        return this.f8542a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        a(true);
        return this.f8542a.keySet().toArray();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        a(true);
        return this.f8542a.keySet().toArray(objArr);
    }
}
