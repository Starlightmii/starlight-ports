package org.apache.commons.lang3.util;

import java.io.Serializable;
import java.util.BitSet;
import java.util.Objects;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public final class FluentBitSet implements Cloneable, Serializable {
    private static final long serialVersionUID = 1;
    private final BitSet bitSet;

    public FluentBitSet() {
        this(new BitSet());
    }

    public FluentBitSet and(BitSet bitSet) {
        this.bitSet.and(bitSet);
        return this;
    }

    public FluentBitSet andNot(BitSet bitSet) {
        this.bitSet.andNot(bitSet);
        return this;
    }

    public BitSet bitSet() {
        return this.bitSet;
    }

    public int cardinality() {
        return this.bitSet.cardinality();
    }

    public FluentBitSet clear() {
        this.bitSet.clear();
        return this;
    }

    public Object clone() {
        return new FluentBitSet((BitSet) this.bitSet.clone());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FluentBitSet) {
            return Objects.equals(this.bitSet, ((FluentBitSet) obj).bitSet);
        }
        return false;
    }

    public FluentBitSet flip(int i9) {
        this.bitSet.flip(i9);
        return this;
    }

    public boolean get(int i9) {
        return this.bitSet.get(i9);
    }

    public int hashCode() {
        return this.bitSet.hashCode();
    }

    public boolean intersects(BitSet bitSet) {
        return this.bitSet.intersects(bitSet);
    }

    public boolean isEmpty() {
        return this.bitSet.isEmpty();
    }

    public int length() {
        return this.bitSet.length();
    }

    public int nextClearBit(int i9) {
        return this.bitSet.nextClearBit(i9);
    }

    public int nextSetBit(int i9) {
        return this.bitSet.nextSetBit(i9);
    }

    public FluentBitSet or(BitSet bitSet) {
        this.bitSet.or(bitSet);
        return this;
    }

    public int previousClearBit(int i9) {
        return this.bitSet.previousClearBit(i9);
    }

    public int previousSetBit(int i9) {
        return this.bitSet.previousSetBit(i9);
    }

    public FluentBitSet set(int... iArr) {
        for (int i9 : iArr) {
            this.bitSet.set(i9);
        }
        return this;
    }

    public FluentBitSet setInclusive(int i9, int i10) {
        this.bitSet.set(i9, i10 + 1);
        return this;
    }

    public int size() {
        return this.bitSet.size();
    }

    public IntStream stream() {
        return this.bitSet.stream();
    }

    public byte[] toByteArray() {
        return this.bitSet.toByteArray();
    }

    public long[] toLongArray() {
        return this.bitSet.toLongArray();
    }

    public String toString() {
        return this.bitSet.toString();
    }

    public FluentBitSet xor(BitSet bitSet) {
        this.bitSet.xor(bitSet);
        return this;
    }

    public FluentBitSet(BitSet bitSet) {
        Objects.requireNonNull(bitSet, "set");
        this.bitSet = bitSet;
    }

    public FluentBitSet and(FluentBitSet fluentBitSet) {
        this.bitSet.and(fluentBitSet.bitSet);
        return this;
    }

    public FluentBitSet andNot(FluentBitSet fluentBitSet) {
        this.bitSet.andNot(fluentBitSet.bitSet);
        return this;
    }

    public FluentBitSet clear(int... iArr) {
        for (int i9 : iArr) {
            this.bitSet.clear(i9);
        }
        return this;
    }

    public FluentBitSet flip(int i9, int i10) {
        this.bitSet.flip(i9, i10);
        return this;
    }

    public FluentBitSet get(int i9, int i10) {
        return new FluentBitSet(this.bitSet.get(i9, i10));
    }

    public boolean intersects(FluentBitSet fluentBitSet) {
        return this.bitSet.intersects(fluentBitSet.bitSet);
    }

    public FluentBitSet or(FluentBitSet... fluentBitSetArr) {
        for (FluentBitSet fluentBitSet : fluentBitSetArr) {
            this.bitSet.or(fluentBitSet.bitSet);
        }
        return this;
    }

    public FluentBitSet xor(FluentBitSet fluentBitSet) {
        this.bitSet.xor(fluentBitSet.bitSet);
        return this;
    }

    public FluentBitSet set(int i9) {
        this.bitSet.set(i9);
        return this;
    }

    public FluentBitSet(int i9) {
        this(new BitSet(i9));
    }

    public FluentBitSet clear(int i9) {
        this.bitSet.clear(i9);
        return this;
    }

    public FluentBitSet or(FluentBitSet fluentBitSet) {
        this.bitSet.or(fluentBitSet.bitSet);
        return this;
    }

    public FluentBitSet set(int i9, boolean z10) {
        this.bitSet.set(i9, z10);
        return this;
    }

    public FluentBitSet clear(int i9, int i10) {
        this.bitSet.clear(i9, i10);
        return this;
    }

    public FluentBitSet set(int i9, int i10) {
        this.bitSet.set(i9, i10);
        return this;
    }

    public FluentBitSet set(int i9, int i10, boolean z10) {
        this.bitSet.set(i9, i10, z10);
        return this;
    }
}
