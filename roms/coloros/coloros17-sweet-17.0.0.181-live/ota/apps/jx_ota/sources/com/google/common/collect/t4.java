package com.google.common.collect;

import java.util.AbstractList;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t4 extends u8 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6498b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t4(AbstractList abstractList, ListIterator listIterator, int i9) {
        super(listIterator);
        this.f6498b = i9;
        this.c = abstractList;
    }

    @Override // com.google.common.collect.u8
    public final Object a(Object obj) {
        switch (this.f6498b) {
            case 0:
                return ((Map.Entry) obj).getValue();
            case 1:
                return ((Lists$TransformingRandomAccessList) this.c).function.apply(obj);
            default:
                return ((Lists$TransformingSequentialList) this.c).function.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f6506a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f6506a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f6506a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f6506a).previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        switch (this.f6498b) {
            case 0:
                w4 w4Var = (w4) this.c;
                com.google.common.base.y.q(w4Var.c != null);
                w4Var.c.setValue(obj);
                break;
            default:
                c(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(w4 w4Var, w4 w4Var2) {
        super(w4Var);
        this.f6498b = 0;
        this.c = w4Var2;
    }
}
