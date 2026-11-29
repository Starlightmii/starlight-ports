package org.apache.commons.lang3.mutable;

import yg.a;

/* JADX INFO: loaded from: classes2.dex */
public class MutableByte extends Number implements Comparable<MutableByte>, a {
    private static final long serialVersionUID = -1585823265;
    private byte value;

    public MutableByte() {
    }

    public void add(byte b4) {
        this.value = (byte) (this.value + b4);
    }

    public byte addAndGet(byte b4) {
        byte b6 = (byte) (this.value + b4);
        this.value = b6;
        return b6;
    }

    @Override // java.lang.Number
    public byte byteValue() {
        return this.value;
    }

    public void decrement() {
        this.value = (byte) (this.value - 1);
    }

    public byte decrementAndGet() {
        byte b4 = (byte) (this.value - 1);
        this.value = b4;
        return b4;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableByte) && this.value == ((MutableByte) obj).byteValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return getValue();
    }

    public byte getAndAdd(byte b4) {
        byte b6 = this.value;
        this.value = (byte) (b4 + b6);
        return b6;
    }

    public byte getAndDecrement() {
        byte b4 = this.value;
        this.value = (byte) (b4 - 1);
        return b4;
    }

    public byte getAndIncrement() {
        byte b4 = this.value;
        this.value = (byte) (b4 + 1);
        return b4;
    }

    public int hashCode() {
        return this.value;
    }

    public void increment() {
        this.value = (byte) (this.value + 1);
    }

    public byte incrementAndGet() {
        byte b4 = (byte) (this.value + 1);
        this.value = b4;
        return b4;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public void subtract(byte b4) {
        this.value = (byte) (this.value - b4);
    }

    public Byte toByte() {
        return Byte.valueOf(byteValue());
    }

    public String toString() {
        return String.valueOf((int) this.value);
    }

    public MutableByte(byte b4) {
        this.value = b4;
    }

    public void add(Number number) {
        this.value = (byte) (number.byteValue() + this.value);
    }

    public byte addAndGet(Number number) {
        byte bByteValue = (byte) (number.byteValue() + this.value);
        this.value = bByteValue;
        return bByteValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableByte mutableByte) {
        return this.value - mutableByte.value;
    }

    @Override // yg.a
    @Deprecated
    public Byte getValue() {
        return Byte.valueOf(this.value);
    }

    public void setValue(byte b4) {
        this.value = b4;
    }

    public void subtract(Number number) {
        this.value = (byte) (this.value - number.byteValue());
    }

    public byte getAndAdd(Number number) {
        byte b4 = this.value;
        this.value = (byte) (number.byteValue() + b4);
        return b4;
    }

    public void setValue(Number number) {
        this.value = number.byteValue();
    }

    public MutableByte(Number number) {
        this.value = number.byteValue();
    }

    public MutableByte(String str) {
        this.value = Byte.parseByte(str);
    }
}
