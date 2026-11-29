package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzauj implements Iterator {
    private final /* synthetic */ Iterator zza;

    public zzauj(Iterator delegate) {
        j.g(delegate, "delegate");
        this.zza = delegate;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
