package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10874a;

    public abstract char a();

    public abstract int c();

    public abstract long d();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        switch (this.f10874a) {
            case 0:
                return Character.valueOf(a());
            case 1:
                return Integer.valueOf(c());
            default:
                return Long.valueOf(d());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f10874a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
