package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class ImmutableIntArray implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ImmutableIntArray f6662b = new ImmutableIntArray(new int[0], 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f6663a;
    private final int[] array;
    private final int end;

    public static final class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private final ImmutableIntArray parent;

        public AsList(ImmutableIntArray immutableIntArray, d dVar) {
            this.parent = immutableIntArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.parent.equals(((AsList) obj).parent);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i9 = this.parent.f6663a;
            for (Object obj2 : list) {
                if (obj2 instanceof Integer) {
                    int i10 = i9 + 1;
                    if (this.parent.array[i9] == ((Integer) obj2).intValue()) {
                        i9 = i10;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.parent.indexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.parent.lastIndexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.List
        public Spliterator<Integer> spliterator() {
            return this.parent.spliterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i9, int i10) {
            return this.parent.subArray(i9, i10).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i9) {
            return Integer.valueOf(this.parent.get(i9));
        }
    }

    public static e builder(int i9) {
        y.e("Invalid initialCapacity: %s", i9, i9 >= 0);
        return new e(i9);
    }

    public static ImmutableIntArray copyOf(int[] iArr) {
        return iArr.length == 0 ? f6662b : new ImmutableIntArray(Arrays.copyOf(iArr, iArr.length));
    }

    public static ImmutableIntArray of() {
        return f6662b;
    }

    public List<Integer> asList() {
        return new AsList(this, null);
    }

    public boolean contains(int i9) {
        return indexOf(i9) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (length() != immutableIntArray.length()) {
            return false;
        }
        for (int i9 = 0; i9 < length(); i9++) {
            if (get(i9) != immutableIntArray.get(i9)) {
                return false;
            }
        }
        return true;
    }

    public void forEach(IntConsumer intConsumer) {
        intConsumer.getClass();
        for (int i9 = this.f6663a; i9 < this.end; i9++) {
            intConsumer.accept(this.array[i9]);
        }
    }

    public int get(int i9) {
        y.k(i9, length());
        return this.array[this.f6663a + i9];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.f6663a; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    public int indexOf(int i9) {
        int i10 = this.f6663a;
        for (int i11 = i10; i11 < this.end; i11++) {
            if (this.array[i11] == i9) {
                return i11 - i10;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.f6663a;
    }

    public int lastIndexOf(int i9) {
        int i10;
        int i11 = this.end;
        do {
            i11--;
            i10 = this.f6663a;
            if (i11 < i10) {
                return -1;
            }
        } while (this.array[i11] != i9);
        return i11 - i10;
    }

    public int length() {
        return this.end - this.f6663a;
    }

    public Object readResolve() {
        return isEmpty() ? f6662b : this;
    }

    public Spliterator.OfInt spliterator() {
        return Spliterators.spliterator(this.array, this.f6663a, this.end, 1040);
    }

    public IntStream stream() {
        return Arrays.stream(this.array, this.f6663a, this.end);
    }

    public ImmutableIntArray subArray(int i9, int i10) {
        y.n(i9, i10, length());
        if (i9 == i10) {
            return f6662b;
        }
        int[] iArr = this.array;
        int i11 = this.f6663a;
        return new ImmutableIntArray(iArr, i9 + i11, i11 + i10);
    }

    public int[] toArray() {
        return Arrays.copyOfRange(this.array, this.f6663a, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        int[] iArr = this.array;
        int i9 = this.f6663a;
        sb2.append(iArr[i9]);
        while (true) {
            i9++;
            if (i9 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.array[i9]);
        }
    }

    public ImmutableIntArray trimmed() {
        return (this.f6663a > 0 || this.end < this.array.length) ? new ImmutableIntArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    public ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static ImmutableIntArray copyOf(Collection<Integer> collection) {
        int[] intArray;
        if (collection.isEmpty()) {
            return f6662b;
        }
        if (collection instanceof Ints$IntArrayAsList) {
            intArray = ((Ints$IntArrayAsList) collection).toIntArray();
        } else {
            Object[] array = collection.toArray();
            int length = array.length;
            int[] iArr = new int[length];
            for (int i9 = 0; i9 < length; i9++) {
                Object obj = array[i9];
                obj.getClass();
                iArr[i9] = ((Number) obj).intValue();
            }
            intArray = iArr;
        }
        return new ImmutableIntArray(intArray);
    }

    public static ImmutableIntArray of(int i9) {
        return new ImmutableIntArray(new int[]{i9}, 0, 1);
    }

    public ImmutableIntArray(int[] iArr, int i9, int i10) {
        this.array = iArr;
        this.f6663a = i9;
        this.end = i10;
    }

    public static e builder() {
        return new e(10);
    }

    public static ImmutableIntArray of(int i9, int i10) {
        return new ImmutableIntArray(new int[]{i9, i10}, 0, 2);
    }

    public static ImmutableIntArray of(int i9, int i10, int i11) {
        return new ImmutableIntArray(new int[]{i9, i10, i11}, 0, 3);
    }

    public static ImmutableIntArray of(int i9, int i10, int i11, int i12) {
        return new ImmutableIntArray(new int[]{i9, i10, i11, i12}, 0, 4);
    }

    public static ImmutableIntArray of(int i9, int i10, int i11, int i12, int i13) {
        return new ImmutableIntArray(new int[]{i9, i10, i11, i12, i13}, 0, 5);
    }

    public static ImmutableIntArray copyOf(Iterable<Integer> iterable) {
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            return copyOf((Collection<Integer>) iterable);
        }
        e eVarBuilder = builder();
        eVarBuilder.getClass();
        if (z10) {
            Collection<Integer> collection = (Collection) iterable;
            eVarBuilder.a(collection.size());
            for (Integer num : collection) {
                int[] iArr = eVarBuilder.f6677a;
                int i9 = eVarBuilder.f6678b;
                eVarBuilder.f6678b = i9 + 1;
                iArr[i9] = num.intValue();
            }
        } else {
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                eVarBuilder.a(1);
                int[] iArr2 = eVarBuilder.f6677a;
                int i10 = eVarBuilder.f6678b;
                iArr2[i10] = iIntValue;
                eVarBuilder.f6678b = i10 + 1;
            }
        }
        int i11 = eVarBuilder.f6678b;
        return i11 == 0 ? f6662b : new ImmutableIntArray(eVarBuilder.f6677a, 0, i11);
    }

    public static ImmutableIntArray of(int i9, int i10, int i11, int i12, int i13, int i14) {
        return new ImmutableIntArray(new int[]{i9, i10, i11, i12, i13, i14}, 0, 6);
    }

    public static ImmutableIntArray of(int i9, int... iArr) {
        y.f("the total number of elements must fit in an int", iArr.length <= 2147483646);
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        iArr2[0] = i9;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new ImmutableIntArray(iArr2, 0, length);
    }

    public static ImmutableIntArray copyOf(IntStream intStream) {
        int[] array = intStream.toArray();
        return array.length == 0 ? f6662b : new ImmutableIntArray(array, 0, array.length);
    }
}
