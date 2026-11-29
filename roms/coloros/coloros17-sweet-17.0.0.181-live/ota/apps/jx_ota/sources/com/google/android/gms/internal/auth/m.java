package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5215b;
    public final int c;
    public final /* synthetic */ Object d;

    public m(zzee zzeeVar) {
        this.f5214a = 0;
        this.d = zzeeVar;
        this.f5215b = 0;
        this.c = zzeeVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5214a) {
            case 0:
                return this.f5215b < this.c;
            default:
                return this.f5215b < this.c && ((Iterator) this.d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5214a) {
            case 0:
                int i9 = this.f5215b;
                if (i9 >= this.c) {
                    throw new NoSuchElementException();
                }
                this.f5215b = i9 + 1;
                return Byte.valueOf(((zzee) this.d).zzb(i9));
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f5215b++;
                return ((Iterator) this.d).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5214a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ((Iterator) this.d).remove();
                return;
        }
    }

    public m(Iterator it, int i9) {
        this.f5214a = 1;
        this.c = i9;
        this.d = it;
    }
}
