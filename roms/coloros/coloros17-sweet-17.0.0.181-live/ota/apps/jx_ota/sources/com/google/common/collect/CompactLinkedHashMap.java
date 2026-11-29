package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private final boolean accessOrder;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f6167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f6168i;
    transient long[] links;

    public CompactLinkedHashMap() {
        this(3);
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i9) {
        return new CompactLinkedHashMap<>(i9);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void accessEntry(int i9) {
        if (this.accessOrder) {
            i(((int) (h()[i9] >>> 32)) - 1, getSuccessor(i9));
            i(this.f6168i, i9);
            i(i9, -2);
            incrementModCount();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public int adjustAfterRemove(int i9, int i10) {
        return i9 >= size() ? i10 : i9;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f6167h = -2;
        this.f6168i = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> createHashFloodingResistantDelegate(int i9) {
        return new LinkedHashMap(i9, 1.0f, this.accessOrder);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int firstEntryIndex() {
        return this.f6167h;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int getSuccessor(int i9) {
        return ((int) h()[i9]) - 1;
    }

    public final long[] h() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public final void i(int i9, int i10) {
        if (i9 == -2) {
            this.f6167h = i10;
        } else {
            h()[i9] = (h()[i9] & (-4294967296L)) | (((long) (i10 + 1)) & 4294967295L);
        }
        if (i10 == -2) {
            this.f6168i = i9;
        } else {
            h()[i10] = (4294967295L & h()[i10]) | (((long) (i9 + 1)) << 32);
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public void init(int i9) {
        super.init(i9);
        this.f6167h = -2;
        this.f6168i = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void insertEntry(int i9, K k3, V v5, int i10, int i11) {
        super.insertEntry(i9, k3, v5, i10, i11);
        i(this.f6168i, i9);
        i(i9, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void moveLastEntry(int i9, int i10) {
        int size = size() - 1;
        super.moveLastEntry(i9, i10);
        i(((int) (h()[i9] >>> 32)) - 1, getSuccessor(i9));
        if (i9 < size) {
            i(((int) (h()[size] >>> 32)) - 1, i9);
            i(i9, getSuccessor(size));
        }
        h()[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void resizeEntries(int i9) {
        super.resizeEntries(i9);
        this.links = Arrays.copyOf(h(), i9);
    }

    public CompactLinkedHashMap(int i9) {
        this(i9, false);
    }

    public CompactLinkedHashMap(int i9, boolean z10) {
        super(i9);
        this.accessOrder = z10;
    }
}
