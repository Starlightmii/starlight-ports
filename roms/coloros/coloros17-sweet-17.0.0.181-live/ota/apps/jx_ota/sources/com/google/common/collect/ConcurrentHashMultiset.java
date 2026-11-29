package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ConcurrentHashMultiset<E> extends e0 implements Serializable {
    private static final long serialVersionUID = 1;
    public final transient ConcurrentMap c;

    public ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        com.google.common.base.y.i(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.c = concurrentMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        s1.f6485a.q(this, (ConcurrentMap) object);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList a() {
        int size = size();
        u6.o(size, "arraySize");
        ArrayList arrayList = new ArrayList(e9.a.W(((long) size) + 5 + ((long) (size / 10))));
        for (z6 z6Var : entrySet()) {
            Object element = z6Var.getElement();
            for (int count = z6Var.getCount(); count > 0; count--) {
                arrayList.add(element);
            }
        }
        return arrayList;
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public int add(E e3, int i9) {
        ConcurrentMap concurrentMap;
        AtomicInteger atomicInteger;
        int i10;
        AtomicInteger atomicInteger2;
        e3.getClass();
        if (i9 == 0) {
            return count(e3);
        }
        u6.q(i9, "occurrences");
        do {
            concurrentMap = this.c;
            atomicInteger = (AtomicInteger) u6.Y(concurrentMap, e3);
            if (atomicInteger == null && (atomicInteger = (AtomicInteger) concurrentMap.putIfAbsent(e3, new AtomicInteger(i9))) == null) {
                return 0;
            }
            do {
                i10 = atomicInteger.get();
                if (i10 == 0) {
                    atomicInteger2 = new AtomicInteger(i9);
                    if (concurrentMap.putIfAbsent(e3, atomicInteger2) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException(androidx.view.e.g(i9, "Overflow adding ", i10, " occurrences to a count of "));
                    }
                }
            } while (!atomicInteger.compareAndSet(i10, Math.addExact(i10, i9)));
            return i10;
        } while (!concurrentMap.replace(e3, atomicInteger, atomicInteger2));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.c.clear();
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.a7
    public int count(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) u6.Y(this.c, obj);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.e0
    public Set<E> createElementSet() {
        return new d(this.c.keySet(), 1);
    }

    @Override // com.google.common.collect.e0
    @Deprecated
    public Set<z6> createEntrySet() {
        return new r1(this);
    }

    @Override // com.google.common.collect.e0
    public int distinctElements() {
        return this.c.size();
    }

    @Override // com.google.common.collect.e0
    public Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.e0
    public Iterator<z6> entryIterator() {
        return new q1(this, new p1(this));
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return u6.H(this);
    }

    @Override // com.google.common.collect.a7
    public int remove(Object obj, int i9) {
        int i10;
        int iMax;
        if (i9 == 0) {
            return count(obj);
        }
        u6.q(i9, "occurrences");
        ConcurrentMap concurrentMap = this.c;
        AtomicInteger atomicInteger = (AtomicInteger) u6.Y(concurrentMap, obj);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i10 = atomicInteger.get();
            if (i10 == 0) {
                return 0;
            }
            iMax = Math.max(0, i10 - i9);
        } while (!atomicInteger.compareAndSet(i10, iMax));
        if (iMax == 0) {
            concurrentMap.remove(obj, atomicInteger);
        }
        return i10;
    }

    public boolean removeExactly(Object obj, int i9) {
        int i10;
        int i11;
        if (i9 == 0) {
            return true;
        }
        u6.q(i9, "occurrences");
        ConcurrentMap concurrentMap = this.c;
        AtomicInteger atomicInteger = (AtomicInteger) u6.Y(concurrentMap, obj);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i10 = atomicInteger.get();
            if (i10 < i9) {
                return false;
            }
            i11 = i10 - i9;
        } while (!atomicInteger.compareAndSet(i10, i11));
        if (i11 == 0) {
            concurrentMap.remove(obj, atomicInteger);
        }
        return true;
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public int setCount(E e3, int i9) {
        ConcurrentMap concurrentMap;
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        e3.getClass();
        u6.o(i9, "count");
        do {
            concurrentMap = this.c;
            atomicInteger = (AtomicInteger) u6.Y(concurrentMap, e3);
            if (atomicInteger != null || (i9 != 0 && (atomicInteger = (AtomicInteger) concurrentMap.putIfAbsent(e3, new AtomicInteger(i9))) != null)) {
                while (true) {
                    int i10 = atomicInteger.get();
                    if (i10 == 0) {
                        break;
                    }
                    if (atomicInteger.compareAndSet(i10, i9)) {
                        if (i9 == 0) {
                            concurrentMap.remove(e3, atomicInteger);
                        }
                        return i10;
                    }
                }
                if (i9 != 0) {
                    atomicInteger2 = new AtomicInteger(i9);
                    if (concurrentMap.putIfAbsent(e3, atomicInteger2) == null) {
                        break;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } while (!concurrentMap.replace(e3, atomicInteger, atomicInteger2));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        Iterator<E> it = this.c.values().iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += (long) ((AtomicInteger) it.next()).get();
        }
        return e9.a.W(j2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return a().toArray();
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        u6.g(concurrentHashMultisetCreate, iterable);
        return concurrentHashMultisetCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) a().toArray(tArr);
    }

    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        return new ConcurrentHashMultiset<>(concurrentMap);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public boolean setCount(E e3, int i9, int i10) {
        e3.getClass();
        u6.o(i9, "oldCount");
        u6.o(i10, "newCount");
        ConcurrentMap concurrentMap = this.c;
        AtomicInteger atomicInteger = (AtomicInteger) u6.Y(concurrentMap, e3);
        if (atomicInteger == null) {
            if (i9 != 0) {
                return false;
            }
            return i10 == 0 || concurrentMap.putIfAbsent(e3, new AtomicInteger(i10)) == null;
        }
        int i11 = atomicInteger.get();
        if (i11 == i9) {
            if (i11 == 0) {
                if (i10 == 0) {
                    concurrentMap.remove(e3, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i10);
                return concurrentMap.putIfAbsent(e3, atomicInteger2) == null || concurrentMap.replace(e3, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i11, i10)) {
                if (i10 == 0) {
                    concurrentMap.remove(e3, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }
}
