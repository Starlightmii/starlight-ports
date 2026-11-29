package k;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10565b;
    public int c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7.h f10566e;

    public f(c7.h hVar, int i9) {
        this.f10566e = hVar;
        this.f10564a = i9;
        this.f10565b = hVar.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.f10565b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objC = this.f10566e.c(this.c, this.f10564a);
        this.c++;
        this.d = true;
        return objC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.d) {
            throw new IllegalStateException();
        }
        int i9 = this.c - 1;
        this.c = i9;
        this.f10565b--;
        this.d = false;
        this.f10566e.i(i9);
    }
}
