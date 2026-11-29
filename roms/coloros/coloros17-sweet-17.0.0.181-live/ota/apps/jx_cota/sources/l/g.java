package l;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6856c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f6857e;

    public g(k kVar, int i7) {
        this.f6857e = kVar;
        this.f6854a = i7;
        this.f6855b = kVar.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6856c < this.f6855b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objC = this.f6857e.c(this.f6856c, this.f6854a);
        this.f6856c++;
        this.d = true;
        return objC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.d) {
            throw new IllegalStateException();
        }
        int i7 = this.f6856c - 1;
        this.f6856c = i7;
        this.f6855b--;
        this.d = false;
        this.f6857e.i(i7);
    }
}
