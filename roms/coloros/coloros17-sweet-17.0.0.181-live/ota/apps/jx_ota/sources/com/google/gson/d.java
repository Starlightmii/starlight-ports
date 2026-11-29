package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6957a = new ArrayList();

    @Override // com.google.gson.f
    public final String b() {
        ArrayList arrayList = this.f6957a;
        int size = arrayList.size();
        if (size == 1) {
            return ((f) arrayList.get(0)).b();
        }
        throw new IllegalStateException(androidx.view.e.f(size, "Array must have size 1, but has size "));
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof d) && ((d) obj).f6957a.equals(this.f6957a));
    }

    public final int hashCode() {
        return this.f6957a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f6957a.iterator();
    }
}
