package com.google.common.util.concurrent;

import com.google.common.primitives.ImmutableLongArray;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient AtomicLongArray f6721a;

    public AtomicDoubleArray(int i9) {
        this.f6721a = new AtomicLongArray(i9);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i9 = objectInputStream.readInt();
        com.google.common.primitives.g gVarBuilder = ImmutableLongArray.builder();
        for (int i10 = 0; i10 < i9; i10++) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(objectInputStream.readDouble());
            gVarBuilder.a(1);
            long[] jArr = gVarBuilder.f6679a;
            int i11 = gVarBuilder.f6680b;
            jArr[i11] = jDoubleToRawLongBits;
            gVarBuilder.f6680b = i11 + 1;
        }
        int i12 = gVarBuilder.f6680b;
        this.f6721a = new AtomicLongArray((i12 == 0 ? ImmutableLongArray.f6664b : new ImmutableLongArray(gVarBuilder.f6679a, 0, i12)).toArray());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int length = length();
        objectOutputStream.writeInt(length);
        for (int i9 = 0; i9 < length; i9++) {
            objectOutputStream.writeDouble(get(i9));
        }
    }

    public double addAndGet(int i9, double d) {
        long j2;
        double dLongBitsToDouble;
        do {
            j2 = this.f6721a.get(i9);
            dLongBitsToDouble = Double.longBitsToDouble(j2) + d;
        } while (!this.f6721a.compareAndSet(i9, j2, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean compareAndSet(int i9, double d, double d10) {
        return this.f6721a.compareAndSet(i9, Double.doubleToRawLongBits(d), Double.doubleToRawLongBits(d10));
    }

    public final double get(int i9) {
        return Double.longBitsToDouble(this.f6721a.get(i9));
    }

    public final double getAndAdd(int i9, double d) {
        long j2;
        double dLongBitsToDouble;
        do {
            j2 = this.f6721a.get(i9);
            dLongBitsToDouble = Double.longBitsToDouble(j2);
        } while (!this.f6721a.compareAndSet(i9, j2, Double.doubleToRawLongBits(dLongBitsToDouble + d)));
        return dLongBitsToDouble;
    }

    public final double getAndSet(int i9, double d) {
        return Double.longBitsToDouble(this.f6721a.getAndSet(i9, Double.doubleToRawLongBits(d)));
    }

    public final void lazySet(int i9, double d) {
        this.f6721a.lazySet(i9, Double.doubleToRawLongBits(d));
    }

    public final int length() {
        return this.f6721a.length();
    }

    public final void set(int i9, double d) {
        this.f6721a.set(i9, Double.doubleToRawLongBits(d));
    }

    public String toString() {
        int length = length();
        int i9 = length - 1;
        if (i9 == -1) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length * 19);
        sb2.append('[');
        int i10 = 0;
        while (true) {
            sb2.append(Double.longBitsToDouble(this.f6721a.get(i10)));
            if (i10 == i9) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            i10++;
        }
    }

    public final boolean weakCompareAndSet(int i9, double d, double d10) {
        return this.f6721a.weakCompareAndSet(i9, Double.doubleToRawLongBits(d), Double.doubleToRawLongBits(d10));
    }

    public AtomicDoubleArray(double[] dArr) {
        int length = dArr.length;
        long[] jArr = new long[length];
        for (int i9 = 0; i9 < length; i9++) {
            jArr[i9] = Double.doubleToRawLongBits(dArr[i9]);
        }
        this.f6721a = new AtomicLongArray(jArr);
    }
}
