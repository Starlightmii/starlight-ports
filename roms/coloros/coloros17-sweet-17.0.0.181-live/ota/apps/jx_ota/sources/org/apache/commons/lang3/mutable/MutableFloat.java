package org.apache.commons.lang3.mutable;

import yg.a;

/* JADX INFO: loaded from: classes2.dex */
public class MutableFloat extends Number implements Comparable<MutableFloat>, a {
    private static final long serialVersionUID = 5787169186L;
    private float value;

    public MutableFloat() {
    }

    public void add(float f3) {
        this.value += f3;
    }

    public float addAndGet(float f3) {
        float f10 = this.value + f3;
        this.value = f10;
        return f10;
    }

    public void decrement() {
        this.value -= 1.0f;
    }

    public float decrementAndGet() {
        float f3 = this.value - 1.0f;
        this.value = f3;
        return f3;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableFloat) && Float.floatToIntBits(((MutableFloat) obj).value) == Float.floatToIntBits(this.value);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.value;
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return getValue();
    }

    public float getAndAdd(float f3) {
        float f10 = this.value;
        this.value = f3 + f10;
        return f10;
    }

    public float getAndDecrement() {
        float f3 = this.value;
        this.value = f3 - 1.0f;
        return f3;
    }

    public float getAndIncrement() {
        float f3 = this.value;
        this.value = 1.0f + f3;
        return f3;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.value);
    }

    public void increment() {
        this.value += 1.0f;
    }

    public float incrementAndGet() {
        float f3 = this.value + 1.0f;
        this.value = f3;
        return f3;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    public boolean isInfinite() {
        return Float.isInfinite(this.value);
    }

    public boolean isNaN() {
        return Float.isNaN(this.value);
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.value;
    }

    public void subtract(float f3) {
        this.value -= f3;
    }

    public Float toFloat() {
        return Float.valueOf(floatValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public MutableFloat(float f3) {
        this.value = f3;
    }

    public void add(Number number) {
        this.value = number.floatValue() + this.value;
    }

    public float addAndGet(Number number) {
        float fFloatValue = number.floatValue() + this.value;
        this.value = fFloatValue;
        return fFloatValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(MutableFloat mutableFloat) {
        return Float.compare(this.value, mutableFloat.value);
    }

    @Override // yg.a
    @Deprecated
    public Float getValue() {
        return Float.valueOf(this.value);
    }

    public void setValue(float f3) {
        this.value = f3;
    }

    public void subtract(Number number) {
        this.value -= number.floatValue();
    }

    public float getAndAdd(Number number) {
        float f3 = this.value;
        this.value = number.floatValue() + f3;
        return f3;
    }

    public void setValue(Number number) {
        this.value = number.floatValue();
    }

    public MutableFloat(Number number) {
        this.value = number.floatValue();
    }

    public MutableFloat(String str) {
        this.value = Float.parseFloat(str);
    }
}
