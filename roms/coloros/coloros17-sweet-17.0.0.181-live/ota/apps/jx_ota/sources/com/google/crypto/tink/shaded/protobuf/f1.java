package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends b implements RandomAccess {
    public static final f1 d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f6822b;
    public int c;

    static {
        f1 f1Var = new f1(new Object[0], 0);
        d = f1Var;
        f1Var.f6808a = false;
    }

    public f1(Object[] objArr, int i9) {
        this.f6822b = objArr;
        this.c = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i9 = this.c;
        Object[] objArr = this.f6822b;
        if (i9 == objArr.length) {
            this.f6822b = Arrays.copyOf(objArr, ((i9 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6822b;
        int i10 = this.c;
        this.c = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k0
    public final k0 c(int i9) {
        if (i9 >= this.c) {
            return new f1(Arrays.copyOf(this.f6822b, i9), this.c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        h(i9);
        return this.f6822b[i9];
    }

    public final void h(int i9) {
        if (i9 < 0 || i9 >= this.c) {
            StringBuilder sbR = androidx.view.e.r(i9, "Index:", ", Size:");
            sbR.append(this.c);
            throw new IndexOutOfBoundsException(sbR.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        a();
        h(i9);
        Object[] objArr = this.f6822b;
        Object obj = objArr[i9];
        int i10 = this.c;
        if (i9 < i10 - 1) {
            System.arraycopy(objArr, i9 + 1, objArr, i9, (i10 - i9) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        a();
        h(i9);
        Object[] objArr = this.f6822b;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int i10;
        a();
        if (i9 >= 0 && i9 <= (i10 = this.c)) {
            Object[] objArr = this.f6822b;
            if (i10 < objArr.length) {
                System.arraycopy(objArr, i9, objArr, i9 + 1, i10 - i9);
            } else {
                Object[] objArr2 = new Object[((i10 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i9);
                System.arraycopy(this.f6822b, i9, objArr2, i9 + 1, this.c - i9);
                this.f6822b = objArr2;
            }
            this.f6822b[i9] = obj;
            this.c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbR = androidx.view.e.r(i9, "Index:", ", Size:");
        sbR.append(this.c);
        throw new IndexOutOfBoundsException(sbR.toString());
    }
}
