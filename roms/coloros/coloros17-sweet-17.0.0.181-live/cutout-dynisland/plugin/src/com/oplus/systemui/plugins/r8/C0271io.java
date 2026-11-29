package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0271io implements Iterator, KMappedMarker {
    public final Iterator b;
    public final /* synthetic */ Fa c;

    public C0271io(Fa fa) {
        this.c = fa;
        this.b = ((InterfaceC0464pl) fa.b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Function1) this.c.c).invoke(this.b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
