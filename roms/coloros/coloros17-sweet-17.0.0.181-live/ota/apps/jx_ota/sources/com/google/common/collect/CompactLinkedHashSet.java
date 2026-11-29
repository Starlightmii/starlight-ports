package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f6169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int[] f6170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f6171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f6172h;

    public CompactLinkedHashSet() {
    }

    public static <E> CompactLinkedHashSet<E> create() {
        return new CompactLinkedHashSet<>();
    }

    public static <E> CompactLinkedHashSet<E> createWithExpectedSize(int i9) {
        return new CompactLinkedHashSet<>(i9);
    }

    @Override // com.google.common.collect.CompactHashSet
    public int adjustAfterRemove(int i9, int i10) {
        return i9 >= size() ? i10 : i9;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.f6169e = new int[iAllocArrays];
        this.f6170f = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f6171g = -2;
        this.f6172h = -2;
        int[] iArr = this.f6169e;
        if (iArr != null && this.f6170f != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f6170f, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.f6169e = null;
        this.f6170f = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int firstEntryIndex() {
        return this.f6171g;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int getSuccessor(int i9) {
        int[] iArr = this.f6170f;
        Objects.requireNonNull(iArr);
        return iArr[i9] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void init(int i9) {
        super.init(i9);
        this.f6171g = -2;
        this.f6172h = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void insertEntry(int i9, E e3, int i10, int i11) {
        super.insertEntry(i9, e3, i10, i11);
        j(this.f6172h, i9);
        j(i9, -2);
    }

    public final void j(int i9, int i10) {
        if (i9 == -2) {
            this.f6171g = i10;
        } else {
            int[] iArr = this.f6170f;
            Objects.requireNonNull(iArr);
            iArr[i9] = i10 + 1;
        }
        if (i10 == -2) {
            this.f6172h = i9;
            return;
        }
        int[] iArr2 = this.f6169e;
        Objects.requireNonNull(iArr2);
        iArr2[i10] = i9 + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void moveLastEntry(int i9, int i10) {
        int size = size() - 1;
        super.moveLastEntry(i9, i10);
        int[] iArr = this.f6169e;
        Objects.requireNonNull(iArr);
        j(iArr[i9] - 1, getSuccessor(i9));
        if (i9 < size) {
            int[] iArr2 = this.f6169e;
            Objects.requireNonNull(iArr2);
            j(iArr2[size] - 1, i9);
            j(i9, getSuccessor(size));
        }
        int[] iArr3 = this.f6169e;
        Objects.requireNonNull(iArr3);
        iArr3[size] = 0;
        int[] iArr4 = this.f6170f;
        Objects.requireNonNull(iArr4);
        iArr4[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void resizeEntries(int i9) {
        super.resizeEntries(i9);
        int[] iArr = this.f6169e;
        Objects.requireNonNull(iArr);
        this.f6169e = Arrays.copyOf(iArr, i9);
        int[] iArr2 = this.f6170f;
        Objects.requireNonNull(iArr2);
        this.f6170f = Arrays.copyOf(iArr2, i9);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        u6.z(this, objArr);
        return objArr;
    }

    public CompactLinkedHashSet(int i9) {
        super(i9);
    }

    public static <E> CompactLinkedHashSet<E> create(Collection<? extends E> collection) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactLinkedHashSetCreateWithExpectedSize.addAll(collection);
        return compactLinkedHashSetCreateWithExpectedSize;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) u6.g0(this, tArr);
    }

    @SafeVarargs
    public static <E> CompactLinkedHashSet<E> create(E... eArr) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactLinkedHashSetCreateWithExpectedSize, eArr);
        return compactLinkedHashSetCreateWithExpectedSize;
    }
}
