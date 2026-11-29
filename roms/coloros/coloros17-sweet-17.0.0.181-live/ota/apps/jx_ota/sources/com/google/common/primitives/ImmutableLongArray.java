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
import java.util.function.LongConsumer;
import java.util.stream.LongStream;

/* JADX INFO: loaded from: classes.dex */
public final class ImmutableLongArray implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ImmutableLongArray f6664b = new ImmutableLongArray(new long[0], 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f6665a;
    private final long[] array;
    private final int end;

    public static final class AsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private final ImmutableLongArray parent;

        public AsList(ImmutableLongArray immutableLongArray, f fVar) {
            this.parent = immutableLongArray;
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
            int i9 = this.parent.f6665a;
            for (Object obj2 : list) {
                if (obj2 instanceof Long) {
                    int i10 = i9 + 1;
                    if (this.parent.array[i9] == ((Long) obj2).longValue()) {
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
            if (obj instanceof Long) {
                return this.parent.indexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return this.parent.lastIndexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.List
        public Spliterator<Long> spliterator() {
            return this.parent.spliterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i9, int i10) {
            return this.parent.subArray(i9, i10).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int i9) {
            return Long.valueOf(this.parent.get(i9));
        }
    }

    public static g builder(int i9) {
        y.e("Invalid initialCapacity: %s", i9, i9 >= 0);
        return new g(i9);
    }

    public static ImmutableLongArray copyOf(long[] jArr) {
        return jArr.length == 0 ? f6664b : new ImmutableLongArray(Arrays.copyOf(jArr, jArr.length));
    }

    public static ImmutableLongArray of() {
        return f6664b;
    }

    public List<Long> asList() {
        return new AsList(this, null);
    }

    public boolean contains(long j2) {
        return indexOf(j2) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (length() != immutableLongArray.length()) {
            return false;
        }
        for (int i9 = 0; i9 < length(); i9++) {
            if (get(i9) != immutableLongArray.get(i9)) {
                return false;
            }
        }
        return true;
    }

    public void forEach(LongConsumer longConsumer) {
        longConsumer.getClass();
        for (int i9 = this.f6665a; i9 < this.end; i9++) {
            longConsumer.accept(this.array[i9]);
        }
    }

    public long get(int i9) {
        y.k(i9, length());
        return this.array[this.f6665a + i9];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.f6665a; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Long.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    public int indexOf(long j2) {
        int i9 = this.f6665a;
        for (int i10 = i9; i10 < this.end; i10++) {
            if (this.array[i10] == j2) {
                return i10 - i9;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.f6665a;
    }

    public int lastIndexOf(long j2) {
        int i9;
        int i10 = this.end;
        do {
            i10--;
            i9 = this.f6665a;
            if (i10 < i9) {
                return -1;
            }
        } while (this.array[i10] != j2);
        return i10 - i9;
    }

    public int length() {
        return this.end - this.f6665a;
    }

    public Object readResolve() {
        return isEmpty() ? f6664b : this;
    }

    public Spliterator.OfLong spliterator() {
        return Spliterators.spliterator(this.array, this.f6665a, this.end, 1040);
    }

    public LongStream stream() {
        return Arrays.stream(this.array, this.f6665a, this.end);
    }

    public ImmutableLongArray subArray(int i9, int i10) {
        y.n(i9, i10, length());
        if (i9 == i10) {
            return f6664b;
        }
        long[] jArr = this.array;
        int i11 = this.f6665a;
        return new ImmutableLongArray(jArr, i9 + i11, i11 + i10);
    }

    public long[] toArray() {
        return Arrays.copyOfRange(this.array, this.f6665a, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        long[] jArr = this.array;
        int i9 = this.f6665a;
        sb2.append(jArr[i9]);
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

    public ImmutableLongArray trimmed() {
        return (this.f6665a > 0 || this.end < this.array.length) ? new ImmutableLongArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    public ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    public static ImmutableLongArray of(long j2) {
        return new ImmutableLongArray(new long[]{j2}, 0, 1);
    }

    public ImmutableLongArray(long[] jArr, int i9, int i10) {
        this.array = jArr;
        this.f6665a = i9;
        this.end = i10;
    }

    public static g builder() {
        return new g(10);
    }

    public static ImmutableLongArray copyOf(Collection<Long> collection) {
        long[] longArray;
        if (collection.isEmpty()) {
            return f6664b;
        }
        if (collection instanceof Longs$LongArrayAsList) {
            longArray = ((Longs$LongArrayAsList) collection).toLongArray();
        } else {
            Object[] array = collection.toArray();
            int length = array.length;
            long[] jArr = new long[length];
            for (int i9 = 0; i9 < length; i9++) {
                Object obj = array[i9];
                obj.getClass();
                jArr[i9] = ((Number) obj).longValue();
            }
            longArray = jArr;
        }
        return new ImmutableLongArray(longArray);
    }

    public static ImmutableLongArray of(long j2, long j3) {
        return new ImmutableLongArray(new long[]{j2, j3}, 0, 2);
    }

    public static ImmutableLongArray of(long j2, long j3, long j4) {
        return new ImmutableLongArray(new long[]{j2, j3, j4}, 0, 3);
    }

    public static ImmutableLongArray of(long j2, long j3, long j4, long j10) {
        return new ImmutableLongArray(new long[]{j2, j3, j4, j10}, 0, 4);
    }

    public static ImmutableLongArray of(long j2, long j3, long j4, long j10, long j11) {
        return new ImmutableLongArray(new long[]{j2, j3, j4, j10, j11}, 0, 5);
    }

    public static ImmutableLongArray of(long j2, long j3, long j4, long j10, long j11, long j12) {
        return new ImmutableLongArray(new long[]{j2, j3, j4, j10, j11, j12}, 0, 6);
    }

    public static ImmutableLongArray copyOf(Iterable<Long> iterable) {
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            return copyOf((Collection<Long>) iterable);
        }
        g gVarBuilder = builder();
        gVarBuilder.getClass();
        if (z10) {
            Collection<Long> collection = (Collection) iterable;
            gVarBuilder.a(collection.size());
            for (Long l4 : collection) {
                long[] jArr = gVarBuilder.f6679a;
                int i9 = gVarBuilder.f6680b;
                gVarBuilder.f6680b = i9 + 1;
                jArr[i9] = l4.longValue();
            }
        } else {
            Iterator<Long> it = iterable.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                gVarBuilder.a(1);
                long[] jArr2 = gVarBuilder.f6679a;
                int i10 = gVarBuilder.f6680b;
                jArr2[i10] = jLongValue;
                gVarBuilder.f6680b = i10 + 1;
            }
        }
        int i11 = gVarBuilder.f6680b;
        return i11 == 0 ? f6664b : new ImmutableLongArray(gVarBuilder.f6679a, 0, i11);
    }

    public static ImmutableLongArray of(long j2, long... jArr) {
        y.f("the total number of elements must fit in an int", jArr.length <= 2147483646);
        int length = jArr.length + 1;
        long[] jArr2 = new long[length];
        jArr2[0] = j2;
        System.arraycopy(jArr, 0, jArr2, 1, jArr.length);
        return new ImmutableLongArray(jArr2, 0, length);
    }

    public static ImmutableLongArray copyOf(LongStream longStream) {
        long[] array = longStream.toArray();
        return array.length == 0 ? f6664b : new ImmutableLongArray(array, 0, array.length);
    }
}
