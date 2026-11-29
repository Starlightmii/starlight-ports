package com.google.common.hash;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class LongAdder extends Striped64 implements Serializable, s {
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

    @Override // com.google.common.hash.s
    public void add(long j2) {
        int length;
        d0 d0Var;
        d0[] d0VarArr = this.cells;
        if (d0VarArr == null) {
            long j3 = this.base;
            if (casBase(j3, j3 + j2)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zA = true;
        if (iArr != null && d0VarArr != null && (length = d0VarArr.length) >= 1 && (d0Var = d0VarArr[(length - 1) & iArr[0]]) != null) {
            long j4 = d0Var.f6608a;
            zA = d0Var.a(j4, j4 + j2);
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

    @Override // com.google.common.hash.Striped64
    public final long fn(long j2, long j3) {
        return j2 + j3;
    }

    @Override // com.google.common.hash.s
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

    @Override // com.google.common.hash.s
    public long sum() {
        long j2 = this.base;
        d0[] d0VarArr = this.cells;
        if (d0VarArr != null) {
            for (d0 d0Var : d0VarArr) {
                if (d0Var != null) {
                    j2 += d0Var.f6608a;
                }
            }
        }
        return j2;
    }

    public long sumThenReset() {
        long j2 = this.base;
        d0[] d0VarArr = this.cells;
        this.base = 0L;
        if (d0VarArr != null) {
            for (d0 d0Var : d0VarArr) {
                if (d0Var != null) {
                    j2 += d0Var.f6608a;
                    d0Var.f6608a = 0L;
                }
            }
        }
        return j2;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
