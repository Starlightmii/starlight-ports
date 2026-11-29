package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k extends a8 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(c8 c8Var) {
        super(c8Var);
        this.d = c8Var;
    }

    @Override // com.google.common.collect.a8, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.c) {
            case 0:
                u6.s(iterator());
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // com.google.common.collect.a8, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.c) {
            case 1:
                c8 c8Var = (c8) this.d;
                return c8Var.f6297e.contains(obj, c8Var.d);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.c) {
            case 0:
                return ((Map) this.f6272b).keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.c) {
            case 0:
                return this == obj || ((Map) this.f6272b).keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.c) {
            case 0:
                return ((Map) this.f6272b).keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // com.google.common.collect.a8, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.c) {
            case 0:
                return new i(this, ((Map) this.f6272b).entrySet().iterator());
            default:
                return super.iterator();
        }
    }

    @Override // com.google.common.collect.a8, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        switch (this.c) {
            case 0:
                Collection collection = (Collection) ((Map) this.f6272b).remove(obj);
                if (collection != null) {
                    size = collection.size();
                    collection.clear();
                    AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) this.d, size);
                } else {
                    size = 0;
                }
                return size > 0;
            default:
                c8 c8Var = (c8) this.d;
                return c8Var.f6297e.remove(obj, c8Var.d) != null;
        }
    }

    @Override // com.google.common.collect.a8, com.google.common.collect.t7, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.c) {
            case 1:
                return ((c8) this.d).d(com.google.common.base.y.u(com.google.common.base.y.A(com.google.common.base.y.x(collection)), Maps$EntryFunction.KEY));
            default:
                return super.retainAll(collection);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        super(map);
        this.d = abstractMapBasedMultimap;
    }
}
