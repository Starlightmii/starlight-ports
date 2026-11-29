package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0556t2 implements Iterator, KMutableIterator {
    public int b;
    public int c;
    public boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public C0556t2(int i) {
        this.b = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objF;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.c;
        switch (this.e) {
            case 0:
                objF = ((C0668x2) this.f).f(i);
                break;
            case 1:
                objF = ((C0668x2) this.f).i(i);
                break;
            default:
                objF = ((B2) this.f).c[i];
                break;
        }
        this.c++;
        this.d = true;
        return objF;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.d) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.c - 1;
        this.c = i;
        switch (this.e) {
            case 0:
                ((C0668x2) this.f).g(i);
                break;
            case 1:
                ((C0668x2) this.f).g(i);
                break;
            default:
                ((B2) this.f).a(i);
                break;
        }
        this.b--;
        this.d = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0556t2(B2 b2) {
        this(b2.d);
        this.e = 2;
        this.f = b2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0556t2(C0668x2 c0668x2, int i) {
        this(c0668x2.d);
        this.e = i;
        switch (i) {
            case 1:
                this.f = c0668x2;
                this(c0668x2.d);
                break;
            default:
                this.f = c0668x2;
                break;
        }
    }
}
