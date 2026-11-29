package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e7 extends b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6327b;
    public final /* synthetic */ f7 c;

    public e7(f7 f7Var, int i9) {
        this.c = f7Var;
        this.f6326a = f7Var.f6347a[i9];
        this.f6327b = i9;
    }

    @Override // com.google.common.collect.z6
    public final int getCount() {
        int i9 = this.f6327b;
        f7 f7Var = this.c;
        Object obj = this.f6326a;
        if (i9 == -1 || i9 >= f7Var.c || !Objects.equals(obj, f7Var.f6347a[i9])) {
            this.f6327b = f7Var.f(obj);
        }
        int i10 = this.f6327b;
        if (i10 == -1) {
            return 0;
        }
        return f7Var.f6348b[i10];
    }

    @Override // com.google.common.collect.z6
    public final Object getElement() {
        return this.f6326a;
    }
}
