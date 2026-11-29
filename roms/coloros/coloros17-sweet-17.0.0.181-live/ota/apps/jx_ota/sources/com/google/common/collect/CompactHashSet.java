package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f6165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f6166b;
    public transient int c;
    public transient int d;
    transient Object[] elements;

    public CompactHashSet() {
        init(3);
    }

    public static Object access$100(CompactHashSet compactHashSet, int i9) {
        return compactHashSet.b()[i9];
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i9) {
        return new CompactHashSet<>(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i9 = objectInputStream.readInt();
        if (i9 < 0) {
            throw new InvalidObjectException(androidx.view.e.f(i9, "Invalid size: "));
        }
        init(i9);
        for (int i10 = 0; i10 < i9; i10++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public final int a() {
        return (1 << (this.c & 31)) - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e3) {
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e3);
        }
        int[] iArrH = h();
        Object[] objArrB = b();
        int i9 = this.d;
        int i10 = i9 + 1;
        int iC0 = u6.c0(e3);
        int iA = a();
        int i11 = iC0 & iA;
        Object obj = this.f6165a;
        Objects.requireNonNull(obj);
        int iD0 = u6.d0(i11, obj);
        if (iD0 != 0) {
            int i12 = ~iA;
            int i13 = iC0 & i12;
            int i14 = 0;
            while (true) {
                int i15 = iD0 - 1;
                int i16 = iArrH[i15];
                if ((i16 & i12) == i13 && Objects.equals(e3, objArrB[i15])) {
                    return false;
                }
                int i17 = i16 & iA;
                i14++;
                if (i17 == 0) {
                    if (i14 < 9) {
                        if (i10 <= iA) {
                            iArrH[i15] = u6.K(i16, i10, iA);
                            break;
                        }
                        iA = i(iA, u6.N(iA), iC0, i9);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().add(e3);
                }
                iD0 = i17;
            }
        } else if (i10 > iA) {
            iA = i(iA, u6.N(iA), iC0, i9);
        } else {
            Object obj2 = this.f6165a;
            Objects.requireNonNull(obj2);
            u6.e0(i11, i10, obj2);
        }
        int length = h().length;
        if (i10 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i9, e3, iC0, iA);
        this.d = i10;
        incrementModCount();
        return true;
    }

    public int adjustAfterRemove(int i9, int i10) {
        return i9 - 1;
    }

    public int allocArrays() {
        com.google.common.base.y.p("Arrays already allocated", needsAllocArrays());
        int i9 = this.c;
        int iF0 = u6.f0(i9);
        this.f6165a = u6.w(iF0);
        this.c = u6.K(this.c, 32 - Integer.numberOfLeadingZeros(iF0 - 1), 31);
        this.f6166b = new int[i9];
        this.elements = new Object[i9];
        return i9;
    }

    public final Object[] b() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.c = e9.a.h(size(), 3);
            setDelegateOrNull.clear();
            this.f6165a = null;
            this.d = 0;
            return;
        }
        Arrays.fill(b(), 0, this.d, (Object) null);
        Object obj = this.f6165a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(h(), 0, this.d, 0);
        this.d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iC0 = u6.c0(obj);
        int iA = a();
        Object obj2 = this.f6165a;
        Objects.requireNonNull(obj2);
        int iD0 = u6.d0(iC0 & iA, obj2);
        if (iD0 == 0) {
            return false;
        }
        int i9 = ~iA;
        int i10 = iC0 & i9;
        do {
            int i11 = iD0 - 1;
            int i12 = h()[i11];
            if ((i12 & i9) == i10 && Objects.equals(obj, b()[i11])) {
                return true;
            }
            iD0 = i12 & iA;
        } while (iD0 != 0);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set<E> convertToHashFloodingResistantImplementation() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(a() + 1, 1.0f);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            linkedHashSet.add(b()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f6165a = linkedHashSet;
        this.f6166b = null;
        this.elements = null;
        incrementModCount();
        return linkedHashSet;
    }

    public Set<E> delegateOrNull() {
        Object obj = this.f6165a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int i9) {
        int i10 = i9 + 1;
        if (i10 < this.d) {
            return i10;
        }
        return -1;
    }

    public final int[] h() {
        int[] iArr = this.f6166b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int i(int i9, int i10, int i11, int i12) {
        Object objW = u6.w(i10);
        int i13 = i10 - 1;
        if (i12 != 0) {
            u6.e0(i11 & i13, i12 + 1, objW);
        }
        Object obj = this.f6165a;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        for (int i14 = 0; i14 <= i9; i14++) {
            int iD0 = u6.d0(i14, obj);
            while (iD0 != 0) {
                int i15 = iD0 - 1;
                int i16 = iArrH[i15];
                int i17 = ((~i9) & i16) | i14;
                int i18 = i17 & i13;
                int iD1 = u6.d0(i18, objW);
                u6.e0(i18, iD0, objW);
                iArrH[i15] = u6.K(i17, iD1, i13);
                iD0 = i16 & i9;
            }
        }
        this.f6165a = objW;
        this.c = u6.K(this.c, 32 - Integer.numberOfLeadingZeros(i13), 31);
        return i13;
    }

    public void incrementModCount() {
        this.c += 32;
    }

    public void init(int i9) {
        com.google.common.base.y.f("Expected size must be >= 0", i9 >= 0);
        this.c = e9.a.h(i9, 1);
    }

    public void insertEntry(int i9, E e3, int i10, int i11) {
        h()[i9] = u6.K(i10, 0, i11);
        b()[i9] = e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new l1(this);
    }

    public void moveLastEntry(int i9, int i10) {
        Object obj = this.f6165a;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        Object[] objArrB = b();
        int size = size();
        int i11 = size - 1;
        if (i9 >= i11) {
            objArrB[i9] = null;
            iArrH[i9] = 0;
            return;
        }
        Object obj2 = objArrB[i11];
        objArrB[i9] = obj2;
        objArrB[i11] = null;
        iArrH[i9] = iArrH[i11];
        iArrH[i11] = 0;
        int iC0 = u6.c0(obj2) & i10;
        int iD0 = u6.d0(iC0, obj);
        if (iD0 == size) {
            u6.e0(iC0, i9 + 1, obj);
            return;
        }
        while (true) {
            int i12 = iD0 - 1;
            int i13 = iArrH[i12];
            int i14 = i13 & i10;
            if (i14 == size) {
                iArrH[i12] = u6.K(i13, i9 + 1, i10);
                return;
            }
            iD0 = i14;
        }
    }

    public boolean needsAllocArrays() {
        return this.f6165a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iA = a();
        Object obj2 = this.f6165a;
        Objects.requireNonNull(obj2);
        int iT = u6.T(obj, null, iA, obj2, h(), b(), null);
        if (iT == -1) {
            return false;
        }
        moveLastEntry(iT, iA);
        this.d--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i9) {
        this.f6166b = Arrays.copyOf(h(), i9);
        this.elements = Arrays.copyOf(b(), i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(b(), this.d);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(size(), 1.0f);
            linkedHashSet.addAll(setDelegateOrNull);
            this.f6165a = linkedHashSet;
            return;
        }
        int i9 = this.d;
        if (i9 < h().length) {
            resizeEntries(i9);
        }
        int iF0 = u6.f0(i9);
        int iA = a();
        if (iF0 < iA) {
            i(iA, iF0, 0, 0);
        }
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    public CompactHashSet(int i9) {
        init(i9);
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        Object[] objArrB = b();
        int i9 = this.d;
        com.google.common.base.y.n(0, i9, objArrB.length);
        if (tArr.length < i9) {
            if (tArr.length != 0) {
                tArr = (T[]) Arrays.copyOf(tArr, 0);
            }
            tArr = (T[]) Arrays.copyOf(tArr, i9);
        } else if (tArr.length > i9) {
            tArr[i9] = null;
        }
        System.arraycopy(objArrB, 0, tArr, 0, i9);
        return tArr;
    }
}
