package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends AbstractList implements n0, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f6877a;

    public s1(m0 m0Var) {
        this.f6877a = m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final void d(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final n0 e() {
        return this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final Object f(int i9) {
        return this.f6877a.f6841b.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final List g() {
        return Collections.unmodifiableList(this.f6877a.f6841b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        return (String) this.f6877a.get(i9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new r1(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        return new q1(this, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6877a.size();
    }
}
