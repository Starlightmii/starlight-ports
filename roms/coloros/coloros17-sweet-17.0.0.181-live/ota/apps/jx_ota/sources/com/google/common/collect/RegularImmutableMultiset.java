package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY;
    final transient f7 contents;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f6243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient ImmutableSet f6244f;

    public final class ElementSet extends IndexedImmutableSet<E> {
        public ElementSet(p7 p7Var) {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public E get(int i9) {
            f7 f7Var = RegularImmutableMultiset.this.contents;
            com.google.common.base.y.k(i9, f7Var.c);
            return (E) f7Var.f6347a[i9];
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.contents.c;
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(a7 a7Var) {
            int size = a7Var.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i9 = 0;
            for (z6 z6Var : a7Var.entrySet()) {
                this.elements[i9] = z6Var.getElement();
                this.counts[i9] = z6Var.getCount();
                i9++;
            }
        }

        public Object readResolve() {
            int i9 = 0;
            f7 f7Var = new f7(this.elements.length, 0);
            while (true) {
                Object[] objArr = this.elements;
                if (i9 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i9];
                int i10 = this.counts[i9];
                if (i10 != 0) {
                    obj.getClass();
                    f7Var.l(f7Var.d(obj) + i10, obj);
                }
                i9++;
            }
            return f7Var.c == 0 ? ImmutableMultiset.of() : new RegularImmutableMultiset(f7Var);
        }
    }

    static {
        f7 f7Var = new f7();
        f7Var.g(3);
        EMPTY = new RegularImmutableMultiset<>(f7Var);
    }

    public RegularImmutableMultiset(f7 f7Var) {
        this.contents = f7Var;
        long jE = 0;
        for (int i9 = 0; i9 < f7Var.c; i9++) {
            jE += (long) f7Var.e(i9);
        }
        this.f6243e = e9.a.W(jE);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.a7
    public int count(Object obj) {
        return this.contents.d(obj);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public z6 getEntry(int i9) {
        f7 f7Var = this.contents;
        com.google.common.base.y.k(i9, f7Var.c);
        return new e7(f7Var, i9);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f6243e;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.a7
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.f6244f;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet(null);
        this.f6244f = elementSet;
        return elementSet;
    }
}
