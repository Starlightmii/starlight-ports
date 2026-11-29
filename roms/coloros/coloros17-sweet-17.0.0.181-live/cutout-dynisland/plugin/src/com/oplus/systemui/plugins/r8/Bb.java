package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class Bb implements Iterator, KMappedMarker {
    public Object b;
    public int c = -2;
    public final /* synthetic */ Fa d;

    public Bb(Fa fa) {
        this.d = fa;
    }

    public final void a() {
        Object objInvoke;
        int i = this.c;
        Fa fa = this.d;
        if (i == -2) {
            objInvoke = ((Aj) fa.b).invoke();
        } else {
            Function1 function1 = (Function1) fa.c;
            Object obj = this.b;
            Intrinsics.checkNotNull(obj);
            objInvoke = function1.invoke(obj);
        }
        this.b = objInvoke;
        this.c = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c < 0) {
            a();
        }
        return this.c == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c < 0) {
            a();
        }
        if (this.c == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.b;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.c = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
