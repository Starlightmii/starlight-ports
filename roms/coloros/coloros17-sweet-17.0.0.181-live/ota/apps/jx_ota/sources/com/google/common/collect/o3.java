package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class o3 extends x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f7 f6441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6442b = false;

    public o3(int i9) {
        this.f6441a = new f7(i9, 0);
    }

    @Override // com.google.common.collect.x2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public o3 a(Object obj) {
        return f(1, obj);
    }

    public o3 e(Object... objArr) {
        for (Object obj : objArr) {
            a(obj);
        }
        return this;
    }

    public o3 f(int i9, Object obj) {
        Objects.requireNonNull(this.f6441a);
        if (i9 == 0) {
            return this;
        }
        if (this.f6442b) {
            f7 f7Var = this.f6441a;
            f7 f7Var2 = new f7();
            f7Var2.g(f7Var.c);
            for (int iC = f7Var.c(); iC != -1; iC = f7Var.j(iC)) {
                com.google.common.base.y.k(iC, f7Var.c);
                f7Var2.l(f7Var.e(iC), f7Var.f6347a[iC]);
            }
            this.f6441a = f7Var2;
        }
        this.f6442b = false;
        obj.getClass();
        f7 f7Var3 = this.f6441a;
        f7Var3.l(f7Var3.d(obj) + i9, obj);
        return this;
    }

    @Override // com.google.common.collect.x2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ImmutableMultiset b() {
        Objects.requireNonNull(this.f6441a);
        if (this.f6441a.c == 0) {
            return ImmutableMultiset.of();
        }
        this.f6442b = true;
        return new RegularImmutableMultiset(this.f6441a);
    }
}
