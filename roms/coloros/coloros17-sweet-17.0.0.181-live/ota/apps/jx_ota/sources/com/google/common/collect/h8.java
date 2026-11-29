package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h8 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6379a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f6380b;
    public final /* synthetic */ Object c;

    public h8(kotlin.sequences.i iVar) {
        this.c = iVar;
        this.f6380b = ((kotlin.sequences.j) iVar.c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6379a) {
            case 0:
                break;
        }
        return this.f6380b.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.jvm.internal.Lambda, sf.b] */
    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6379a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f6380b.next();
                ((i8) this.c).getClass();
                return new d7(entry, 1);
            default:
                return ((kotlin.sequences.i) this.c).f10955b.invoke(this.f6380b.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6379a) {
            case 0:
                this.f6380b.remove();
                ((i8) this.c).c();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h8(i8 i8Var, Iterator it) {
        this.f6380b = it;
        this.c = i8Var;
    }
}
