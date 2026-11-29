package ka;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6730a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6732c;

    public a(Object[] objArr) {
        i.e(objArr, "array");
        this.f6732c = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6730a) {
            case 0:
                return this.f6731b < ((Object[]) this.f6732c).length;
            default:
                return this.f6731b < ((x9.e) this.f6732c).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6730a) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f6732c;
                    int i7 = this.f6731b;
                    this.f6731b = i7 + 1;
                    return objArr[i7];
                } catch (ArrayIndexOutOfBoundsException e10) {
                    this.f6731b--;
                    throw new NoSuchElementException(e10.getMessage());
                }
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f6731b;
                this.f6731b = i10 + 1;
                return ((x9.e) this.f6732c).get(i10);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6730a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(x9.e eVar) {
        this.f6732c = eVar;
    }
}
