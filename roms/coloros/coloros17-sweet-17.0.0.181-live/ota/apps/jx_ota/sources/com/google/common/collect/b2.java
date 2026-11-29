package com.google.common.collect;

import com.google.common.base.Optional;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Optional f6281a;

    public b2() {
        this.f6281a = Optional.absent();
    }

    public static b2 a(Iterable iterable) {
        return iterable instanceof b2 ? (b2) iterable : new a2(iterable, iterable);
    }

    public final String toString() {
        return u6.h0((Iterable) this.f6281a.or(this));
    }

    public b2(Iterable iterable) {
        this.f6281a = Optional.of(iterable);
    }
}
