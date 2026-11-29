package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class w2 extends x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f6518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6519b;
    public boolean c;

    public w2(int i9) {
        u6.o(i9, "initialCapacity");
        this.f6518a = new Object[i9];
        this.f6519b = 0;
    }

    public final void d(Object obj) {
        obj.getClass();
        f(1);
        Object[] objArr = this.f6518a;
        int i9 = this.f6519b;
        this.f6519b = i9 + 1;
        objArr[i9] = obj;
    }

    public final void e(int i9, Object[] objArr) {
        u6.m(i9, objArr);
        f(i9);
        System.arraycopy(objArr, 0, this.f6518a, this.f6519b, i9);
        this.f6519b += i9;
    }

    public final void f(int i9) {
        Object[] objArr = this.f6518a;
        int iC = x2.c(objArr.length, this.f6519b + i9);
        if (iC > objArr.length || this.c) {
            this.f6518a = Arrays.copyOf(this.f6518a, iC);
            this.c = false;
        }
    }
}
