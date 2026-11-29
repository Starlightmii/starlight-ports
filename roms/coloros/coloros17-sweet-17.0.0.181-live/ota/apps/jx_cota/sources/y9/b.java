package y9;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class b extends x9.f implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f10821g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f10822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10824c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f10825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f10826f;

    static {
        b bVar = new b(0);
        bVar.d = true;
        f10821g = bVar;
    }

    public b(Object[] objArr, int i7, int i10, boolean z10, b bVar, b bVar2) {
        this.f10822a = objArr;
        this.f10823b = i7;
        this.f10824c = i10;
        this.d = z10;
        this.f10825e = bVar;
        this.f10826f = bVar2;
        if (bVar != null) {
            ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        b bVar;
        if (this.d || ((bVar = this.f10826f) != null && bVar.d)) {
            return new h(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // x9.f
    public final int a() {
        f();
        return this.f10824c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.f10823b + this.f10824c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ka.i.e(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.f10823b + this.f10824c, collection, size);
        return size > 0;
    }

    @Override // x9.f
    public final Object b(int i7) {
        g();
        f();
        x9.b bVar = x9.e.Companion;
        int i10 = this.f10824c;
        bVar.getClass();
        x9.b.a(i7, i10);
        return i(this.f10823b + i7);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        j(this.f10823b, this.f10824c);
    }

    public final void d(int i7, Collection collection, int i10) {
        ((AbstractList) this).modCount++;
        b bVar = this.f10825e;
        if (bVar != null) {
            bVar.d(i7, collection, i10);
            this.f10822a = bVar.f10822a;
            this.f10824c += i10;
        } else {
            h(i7, i10);
            Iterator it = collection.iterator();
            for (int i11 = 0; i11 < i10; i11++) {
                this.f10822a[i7 + i11] = it.next();
            }
        }
    }

    public final void e(int i7, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f10825e;
        if (bVar == null) {
            h(i7, 1);
            this.f10822a[i7] = obj;
        } else {
            bVar.e(i7, obj);
            this.f10822a = bVar.f10822a;
            this.f10824c++;
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f10822a;
            int i7 = this.f10824c;
            if (i7 == list.size()) {
                for (int i10 = 0; i10 < i7; i10++) {
                    if (ka.i.a(objArr[this.f10823b + i10], list.get(i10))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f() {
        b bVar = this.f10826f;
        if (bVar != null && ((AbstractList) bVar).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        b bVar;
        if (this.d || ((bVar = this.f10826f) != null && bVar.d)) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        f();
        x9.b bVar = x9.e.Companion;
        int i10 = this.f10824c;
        bVar.getClass();
        x9.b.a(i7, i10);
        return this.f10822a[this.f10823b + i7];
    }

    public final void h(int i7, int i10) {
        int i11 = this.f10824c + i10;
        if (i11 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f10822a;
        if (i11 > objArr.length) {
            x9.b bVar = x9.e.Companion;
            int length = objArr.length;
            bVar.getClass();
            int iD = x9.b.d(length, i11);
            Object[] objArr2 = this.f10822a;
            ka.i.e(objArr2, "<this>");
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, iD);
            ka.i.d(objArrCopyOf, "copyOf(...)");
            this.f10822a = objArrCopyOf;
        }
        Object[] objArr3 = this.f10822a;
        x9.j.B(i7 + i10, i7, objArr3, this.f10823b + this.f10824c, objArr3);
        this.f10824c += i10;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f10822a;
        int i7 = this.f10824c;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i7; i10++) {
            Object obj = objArr[this.f10823b + i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final Object i(int i7) {
        ((AbstractList) this).modCount++;
        b bVar = this.f10825e;
        if (bVar != null) {
            Object objI = bVar.i(i7);
            this.f10824c--;
            return objI;
        }
        Object[] objArr = this.f10822a;
        Object obj = objArr[i7];
        int i10 = this.f10824c;
        int i11 = this.f10823b;
        x9.j.B(i7, i7 + 1, objArr, i10 + i11, objArr);
        Object[] objArr2 = this.f10822a;
        int i12 = (i11 + this.f10824c) - 1;
        ka.i.e(objArr2, "<this>");
        objArr2[i12] = null;
        this.f10824c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i7 = 0; i7 < this.f10824c; i7++) {
            if (ka.i.a(this.f10822a[this.f10823b + i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f10824c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i7, int i10) {
        if (i10 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.f10825e;
        if (bVar != null) {
            bVar.j(i7, i10);
        } else {
            Object[] objArr = this.f10822a;
            x9.j.B(i7, i7 + i10, objArr, this.f10824c, objArr);
            Object[] objArr2 = this.f10822a;
            int i11 = this.f10824c;
            z7.d.s(objArr2, i11 - i10, i11);
        }
        this.f10824c -= i10;
    }

    public final int k(int i7, int i10, Collection collection, boolean z10) {
        int iK;
        b bVar = this.f10825e;
        if (bVar != null) {
            iK = bVar.k(i7, i10, collection, z10);
        } else {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i7 + i11;
                if (collection.contains(this.f10822a[i13]) == z10) {
                    Object[] objArr = this.f10822a;
                    i11++;
                    objArr[i12 + i7] = objArr[i13];
                    i12++;
                } else {
                    i11++;
                }
            }
            int i14 = i10 - i12;
            Object[] objArr2 = this.f10822a;
            x9.j.B(i7 + i12, i10 + i7, objArr2, this.f10824c, objArr2);
            Object[] objArr3 = this.f10822a;
            int i15 = this.f10824c;
            z7.d.s(objArr3, i15 - i14, i15);
            iK = i14;
        }
        if (iK > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f10824c -= iK;
        return iK;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i7 = this.f10824c - 1; i7 >= 0; i7--) {
            if (ka.i.a(this.f10822a[this.f10823b + i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        ka.i.e(collection, "elements");
        g();
        f();
        return k(this.f10823b, this.f10824c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        ka.i.e(collection, "elements");
        g();
        f();
        return k(this.f10823b, this.f10824c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        g();
        f();
        x9.b bVar = x9.e.Companion;
        int i10 = this.f10824c;
        bVar.getClass();
        x9.b.a(i7, i10);
        Object[] objArr = this.f10822a;
        int i11 = this.f10823b + i7;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i10) {
        x9.b bVar = x9.e.Companion;
        int i11 = this.f10824c;
        bVar.getClass();
        x9.b.c(i7, i10, i11);
        Object[] objArr = this.f10822a;
        int i12 = this.f10823b + i7;
        int i13 = i10 - i7;
        boolean z10 = this.d;
        b bVar2 = this.f10826f;
        return new b(objArr, i12, i13, z10, this, bVar2 == null ? this : bVar2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        ka.i.e(objArr, "destination");
        f();
        int length = objArr.length;
        int i7 = this.f10824c;
        int i10 = this.f10823b;
        if (length < i7) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f10822a, i10, i7 + i10, objArr.getClass());
            ka.i.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        x9.j.B(0, i10, this.f10822a, i7 + i10, objArr);
        int i11 = this.f10824c;
        if (i11 < objArr.length) {
            objArr[i11] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        Object[] objArr = this.f10822a;
        int i7 = this.f10824c;
        StringBuilder sb = new StringBuilder((i7 * 3) + 2);
        sb.append("[");
        for (int i10 = 0; i10 < i7; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[this.f10823b + i10];
            if (obj == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        f();
        x9.b bVar = x9.e.Companion;
        int i10 = this.f10824c;
        bVar.getClass();
        x9.b.b(i7, i10);
        return new a(this, i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        g();
        f();
        x9.b bVar = x9.e.Companion;
        int i10 = this.f10824c;
        bVar.getClass();
        x9.b.b(i7, i10);
        e(this.f10823b + i7, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        ka.i.e(collection, "elements");
        g();
        f();
        x9.b bVar = x9.e.Companion;
        int i10 = this.f10824c;
        bVar.getClass();
        x9.b.b(i7, i10);
        int size = collection.size();
        d(this.f10823b + i7, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f10822a;
        int i7 = this.f10824c;
        int i10 = this.f10823b;
        return x9.j.F(objArr, i10, i7 + i10);
    }

    public b() {
        this(10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(int i7) {
        this(new Object[i7], 0, 0, false, null, null);
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}
