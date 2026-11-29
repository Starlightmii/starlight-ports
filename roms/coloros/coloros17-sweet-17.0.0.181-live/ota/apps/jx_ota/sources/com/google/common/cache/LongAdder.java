package com.google.common.cache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class LongAdder extends Striped64 implements Serializable, n0 {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    @Override // com.google.common.cache.n0
    public void add(long j2) {
        int length;
        u0 u0Var;
        u0[] u0VarArr = this.cells;
        if (u0VarArr == null) {
            long j3 = this.base;
            if (casBase(j3, j3 + j2)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zA = true;
        if (iArr != null && u0VarArr != null && (length = u0VarArr.length) >= 1 && (u0Var = u0VarArr[(length - 1) & iArr[0]]) != null) {
            long j4 = u0Var.value;
            zA = u0Var.a(j4, j4 + j2);
            if (zA) {
                return;
            }
        }
        retryUpdate(j2, iArr, zA);
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // com.google.common.cache.Striped64
    public final long fn(long j2, long j3) {
        return j2 + j3;
    }

    @Override // com.google.common.cache.n0
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        internalReset(0L);
    }

    @Override // com.google.common.cache.n0
    public long sum() {
        long j2 = this.base;
        u0[] u0VarArr = this.cells;
        if (u0VarArr != null) {
            for (u0 u0Var : u0VarArr) {
                if (u0Var != null) {
                    j2 += u0Var.value;
                }
            }
        }
        return j2;
    }

    public long sumThenReset() {
        long j2 = this.base;
        u0[] u0VarArr = this.cells;
        this.base = 0L;
        if (u0VarArr != null) {
            for (u0 u0Var : u0VarArr) {
                if (u0Var != null) {
                    j2 += u0Var.value;
                    u0Var.value = 0L;
                }
            }
        }
        return j2;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
