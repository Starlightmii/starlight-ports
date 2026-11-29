package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f6320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6321b = 0;
    public d3 c;

    public e3(int i9) {
        this.f6320a = new Object[i9 * 2];
    }

    public ImmutableMap a() {
        return d();
    }

    public final ImmutableMap b(boolean z10) {
        d3 d3Var;
        d3 d3Var2;
        if (z10 && (d3Var2 = this.c) != null) {
            throw d3Var2.a();
        }
        RegularImmutableMap regularImmutableMapCreate = RegularImmutableMap.create(this.f6321b, this.f6320a, this);
        if (!z10 || (d3Var = this.c) == null) {
            return regularImmutableMapCreate;
        }
        throw d3Var.a();
    }

    public ImmutableMap c() {
        return b(false);
    }

    public ImmutableMap d() {
        return b(true);
    }

    public e3 e(e3 e3Var) {
        e3Var.getClass();
        f(this.f6321b + e3Var.f6321b);
        System.arraycopy(e3Var.f6320a, 0, this.f6320a, this.f6321b * 2, e3Var.f6321b * 2);
        this.f6321b += e3Var.f6321b;
        return this;
    }

    public final void f(int i9) {
        int i10 = i9 * 2;
        Object[] objArr = this.f6320a;
        if (i10 > objArr.length) {
            this.f6320a = Arrays.copyOf(objArr, x2.c(objArr.length, i10));
        }
    }

    public e3 g(Object obj, Object obj2) {
        f(this.f6321b + 1);
        u6.n(obj, obj2);
        Object[] objArr = this.f6320a;
        int i9 = this.f6321b;
        objArr[i9 * 2] = obj;
        objArr[(i9 * 2) + 1] = obj2;
        this.f6321b = i9 + 1;
        return this;
    }

    public e3 h(Iterable iterable) {
        if (iterable instanceof Collection) {
            f(((Collection) iterable).size() + this.f6321b);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void i(ImmutableMap immutableMap) {
        h(immutableMap.entrySet());
    }
}
