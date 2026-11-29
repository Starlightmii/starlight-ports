package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0358m implements Iterator, KMappedMarker {
    public final /* synthetic */ int b = 0;
    public int c;
    public final Object d;

    public C0358m(Iterator iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.d = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                return this.c < ((AbstractC0442p) this.d).size();
            default:
                return ((Iterator) this.d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.c;
                this.c = i + 1;
                return ((AbstractC0442p) this.d).get(i);
            default:
                int i2 = this.c;
                this.c = i2 + 1;
                if (i2 >= 0) {
                    return new Ec(i2, ((Iterator) this.d).next());
                }
                H6.V();
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0358m(AbstractC0442p abstractC0442p) {
        this.d = abstractC0442p;
    }
}
