package com.oplus.systemui.plugins.r8;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0386n extends C0358m implements ListIterator {
    public final /* synthetic */ AbstractC0442p e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0386n(AbstractC0442p abstractC0442p, int i) {
        super(abstractC0442p);
        this.e = abstractC0442p;
        C0330l c0330l = AbstractC0442p.Companion;
        int size = abstractC0442p.size();
        c0330l.getClass();
        C0330l.c(i, size);
        this.c = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.c > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.c - 1;
        this.c = i;
        return this.e.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
