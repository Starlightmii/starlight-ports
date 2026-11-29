package org.apache.commons.lang3.mutable;

import yg.a;

/* JADX INFO: loaded from: classes2.dex */
public class MutableInt extends Number implements Comparable<MutableInt>, a {
    private static final long serialVersionUID = 512176391864L;
    private int value;

    public MutableInt() {
    }

    public void add(int i9) {
        this.value += i9;
    }

    public int addAndGet(int i9) {
        int i10 = this.value + i9;
        this.value = i10;
        return i10;
    }

    public void decrement() {
        this.value--;
    }

    public int decrementAndGet() {
        int i9 = this.value - 1;
        this.value = i9;
        return i9;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableInt) && this.value == ((MutableInt) obj).intValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return getValue();
    }

    public int getAndAdd(int i9) {
        int i10 = this.value;
        this.value = i9 + i10;
        return i10;
    }

    public int getAndDecrement() {
        int i9 = this.value;
        this.value = i9 - 1;
        return i9;
    }

    public int getAndIncrement() {
        int i9 = this.value;
        this.value = i9 + 1;
        return i9;
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value++;
    }

    public int incrementAndGet() {
        int i9 = this.value + 1;
        this.value = i9;
        return i9;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void subtract(int i9) {
        this.value -= i9;
    }

    public Integer toInteger() {
        return Integer.valueOf(intValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableInt(int i9) {
        this.value = i9;
    }

    public void add(Number number) {
        this.value = number.intValue() + this.value;
    }

    public int addAndGet(Number number) {
        int iIntValue = number.intValue() + this.value;
        this.value = iIntValue;
        return iIntValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableInt mutableInt) {
        int i9 = this.value;
        int i10 = mutableInt.value;
        if (i9 == i10) {
            return 0;
        }
        return i9 < i10 ? -1 : 1;
    }

    @Override // yg.a
    @Deprecated
    public Integer getValue() {
        return Integer.valueOf(this.value);
    }

    public void setValue(int i9) {
        this.value = i9;
    }

    public void subtract(Number number) {
        this.value -= number.intValue();
    }

    public int getAndAdd(Number number) {
        int i9 = this.value;
        this.value = number.intValue() + i9;
        return i9;
    }

    public void setValue(Number number) {
        this.value = number.intValue();
    }

    public MutableInt(Number number) {
        this.value = number.intValue();
    }

    public MutableInt(String str) {
        this.value = Integer.parseInt(str);
    }
}
