package kotlin;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short[] f10927b;
    public int c;

    public m(short[] array, int i9) {
        this.f10926a = i9;
        switch (i9) {
            case 1:
                kotlin.jvm.internal.j.g(array, "array");
                this.f10927b = array;
                break;
            default:
                kotlin.jvm.internal.j.g(array, "array");
                this.f10927b = array;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10926a) {
            case 0:
                return this.c < this.f10927b.length;
            default:
                return this.c < this.f10927b.length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10926a) {
            case 0:
                int i9 = this.c;
                short[] sArr = this.f10927b;
                if (i9 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.c));
                }
                this.c = i9 + 1;
                return new l(sArr[i9]);
            default:
                try {
                    short[] sArr2 = this.f10927b;
                    int i10 = this.c;
                    this.c = i10 + 1;
                    return Short.valueOf(sArr2[i10]);
                } catch (ArrayIndexOutOfBoundsException e3) {
                    this.c--;
                    throw new NoSuchElementException(e3.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f10926a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
