package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class c9 implements Iterator {
    public e9 a;
    public e9 b = null;
    public int c;
    public final /* synthetic */ f9 d;
    public final /* synthetic */ int e;

    public c9(f9 f9Var, int i) {
        this.e = i;
        this.d = f9Var;
        this.a = f9Var.f.d;
        this.c = f9Var.e;
    }

    public final Object a() {
        return b();
    }

    public final e9 b() {
        e9 e9Var = this.a;
        f9 f9Var = this.d;
        if (e9Var == f9Var.f) {
            throw new NoSuchElementException();
        }
        if (f9Var.e != this.c) {
            throw new ConcurrentModificationException();
        }
        this.a = e9Var.d;
        this.b = e9Var;
        return e9Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != this.d.f;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.e) {
            case 1:
                return b().f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        e9 e9Var = this.b;
        if (e9Var == null) {
            throw new IllegalStateException();
        }
        f9 f9Var = this.d;
        f9Var.c(e9Var, true);
        this.b = null;
        this.c = f9Var.e;
    }
}
