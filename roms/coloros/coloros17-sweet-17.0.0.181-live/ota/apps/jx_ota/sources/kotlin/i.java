package kotlin;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class i implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10893a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10894b;
    public final Object c;

    public i(Object[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        this.c = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f10893a) {
            case 0:
                return this.f10894b < ((int[]) this.c).length;
            case 1:
                return this.f10894b < ((long[]) this.c).length;
            case 2:
                return this.f10894b < ((kotlin.collections.e) this.c).size();
            case 3:
                return this.f10894b < ((boolean[]) this.c).length;
            case 4:
                return this.f10894b < ((double[]) this.c).length;
            case 5:
                return this.f10894b < ((float[]) this.c).length;
            case 6:
                return this.f10894b < ((Object[]) this.c).length;
        }
        while (true) {
            int i9 = this.f10894b;
            it = (Iterator) this.c;
            if (i9 > 0 && it.hasNext()) {
                it.next();
                this.f10894b--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f10893a) {
            case 0:
                int i9 = this.f10894b;
                int[] iArr = (int[]) this.c;
                if (i9 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f10894b));
                }
                this.f10894b = i9 + 1;
                return new h(iArr[i9]);
            case 1:
                int i10 = this.f10894b;
                long[] jArr = (long[]) this.c;
                if (i10 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f10894b));
                }
                this.f10894b = i10 + 1;
                return new j(jArr[i10]);
            case 2:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i11 = this.f10894b;
                this.f10894b = i11 + 1;
                return ((kotlin.collections.e) this.c).get(i11);
            case 3:
                try {
                    boolean[] zArr = (boolean[]) this.c;
                    int i12 = this.f10894b;
                    this.f10894b = i12 + 1;
                    return Boolean.valueOf(zArr[i12]);
                } catch (ArrayIndexOutOfBoundsException e3) {
                    this.f10894b--;
                    throw new NoSuchElementException(e3.getMessage());
                }
            case 4:
                try {
                    double[] dArr = (double[]) this.c;
                    int i13 = this.f10894b;
                    this.f10894b = i13 + 1;
                    return Double.valueOf(dArr[i13]);
                } catch (ArrayIndexOutOfBoundsException e10) {
                    this.f10894b--;
                    throw new NoSuchElementException(e10.getMessage());
                }
            case 5:
                try {
                    float[] fArr = (float[]) this.c;
                    int i14 = this.f10894b;
                    this.f10894b = i14 + 1;
                    return Float.valueOf(fArr[i14]);
                } catch (ArrayIndexOutOfBoundsException e11) {
                    this.f10894b--;
                    throw new NoSuchElementException(e11.getMessage());
                }
            case 6:
                try {
                    Object[] objArr = (Object[]) this.c;
                    int i15 = this.f10894b;
                    this.f10894b = i15 + 1;
                    return objArr[i15];
                } catch (ArrayIndexOutOfBoundsException e12) {
                    this.f10894b--;
                    throw new NoSuchElementException(e12.getMessage());
                }
        }
        while (true) {
            int i16 = this.f10894b;
            it = (Iterator) this.c;
            if (i16 > 0 && it.hasNext()) {
                it.next();
                this.f10894b--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f10893a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(int[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        this.c = array;
    }

    public i(long[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        this.c = array;
    }

    public i(float[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        this.c = array;
    }

    public i(double[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        this.c = array;
    }

    public i(boolean[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        this.c = array;
    }

    public i(kotlin.collections.e eVar) {
        this.c = eVar;
    }

    public i(kotlin.sequences.c cVar) {
        this.c = cVar.f10945a.iterator();
        this.f10894b = cVar.f10946b;
    }
}
