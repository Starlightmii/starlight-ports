package com.google.common.collect;

import com.allawn.cryptography.noiseprotocol.entity.HandshakePattern;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class u6 {
    public /* synthetic */ u6(te.a aVar) {
    }

    public static a0.d A(Class cls, String str) {
        try {
            return new a0.d(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e3) {
            throw new AssertionError(e3);
        }
    }

    public static Object B(Iterator it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object C(Collection collection) {
        Iterator it = collection.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder("expected one element but was: <");
        sb2.append(next);
        for (int i9 = 0; i9 < 4 && it.hasNext(); i9++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static boolean D(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = j7.natural();
            }
        } else {
            if (!(iterable instanceof u7)) {
                return false;
            }
            comparator2 = ((u7) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }

    public static int E(Set set) {
        Iterator it = set.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i9 = ~(~(i9 + (next != null ? next.hashCode() : 0)));
        }
        return i9;
    }

    public static z6 F(int i9, Object obj) {
        return new Multisets$ImmutableEntry(obj, i9);
    }

    public static ImmutableMap G(Collection collection) {
        e3 e3Var = new e3(collection.size());
        Iterator it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            e3Var.g(it.next(), Integer.valueOf(i9));
            i9++;
        }
        return e3Var.b(true);
    }

    public static c7 H(a7 a7Var) {
        return new c7(a7Var, a7Var.entrySet().iterator());
    }

    public static Object I(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static List J(List list, Object obj) {
        return list instanceof RandomAccess ? new Synchronized$SynchronizedRandomAccessList(list, obj) : new Synchronized$SynchronizedList(list, obj);
    }

    public static int K(int i9, int i10, int i11) {
        return (i9 & (~i11)) | (i10 & i11);
    }

    public static ArrayList L(Iterator it) {
        ArrayList arrayList = new ArrayList();
        h(arrayList, it);
        return arrayList;
    }

    public static ArrayList M(Object... objArr) {
        int length = objArr.length;
        o(length, "arraySize");
        ArrayList arrayList = new ArrayList(e9.a.W(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static int N(int i9) {
        return (i9 + 1) * (i9 < 32 ? 4 : 2);
    }

    public static l4 O(Iterator it) {
        return it instanceof l4 ? (l4) it : new l4(it);
    }

    public static Object P(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static void Q(Map map, ObjectInputStream objectInputStream, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static void R(t6 t6Var, ObjectInputStream objectInputStream, int i9) throws IOException {
        for (int i10 = 0; i10 < i9; i10++) {
            Collection collection = t6Var.get(objectInputStream.readObject());
            int i11 = objectInputStream.readInt();
            for (int i12 = 0; i12 < i11; i12++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    public static void S(e0 e0Var, ObjectInputStream objectInputStream, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            e0Var.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static int T(Object obj, Object obj2, int i9, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iC0 = c0(obj);
        int i10 = iC0 & i9;
        int iD0 = d0(i10, obj3);
        if (iD0 == 0) {
            return -1;
        }
        int i11 = ~i9;
        int i12 = iC0 & i11;
        int i13 = -1;
        while (true) {
            int i14 = iD0 - 1;
            int i15 = iArr[i14];
            if ((i15 & i11) == i12 && Objects.equals(obj, objArr[i14]) && (objArr2 == null || Objects.equals(obj2, objArr2[i14]))) {
                int i16 = i15 & i9;
                if (i13 == -1) {
                    e0(i10, i16, obj3);
                } else {
                    iArr[i13] = K(iArr[i13], i16, i9);
                }
                return i14;
            }
            int i17 = i15 & i9;
            if (i17 == 0) {
                return -1;
            }
            i13 = i14;
            iD0 = i17;
        }
    }

    public static boolean U(Collection collection, Iterator it) {
        collection.getClass();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean V(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof a7) {
            collection = ((a7) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? W(set, collection.iterator()) : U(collection, set.iterator());
    }

    public static boolean W(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    public static boolean X(Map map, Object obj) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static Object Y(Map map, Object obj) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static boolean Z(a7 a7Var, Object obj, int i9, int i10) {
        o(i9, "oldCount");
        o(i10, "newCount");
        if (a7Var.count(obj) != i9) {
            return false;
        }
        a7Var.setCount(obj, i10);
        return true;
    }

    public static Collection a(Collection collection) {
        if (collection instanceof SortedSet) {
            return Collections.unmodifiableSortedSet((SortedSet) collection);
        }
        if (collection instanceof Set) {
            return Collections.unmodifiableSet((Set) collection);
        }
        return collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static int a0(Iterator it) {
        long j2 = 0;
        while (it.hasNext()) {
            it.next();
            j2++;
        }
        return e9.a.W(j2);
    }

    public static Object b(z6 z6Var) {
        if (z6Var == null) {
            return null;
        }
        return z6Var.getElement();
    }

    public static int b0(int i9) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i9) * (-862048943)), 15)) * 461845907);
    }

    public static Set c(Set set, Object obj) {
        return set instanceof SortedSet ? new Synchronized$SynchronizedSortedSet((SortedSet) set, obj) : new Synchronized$SynchronizedSet(set, obj);
    }

    public static int c0(Object obj) {
        return b0(obj == null ? 0 : obj.hashCode());
    }

    public static Collection d(Collection collection, Object obj) {
        if (collection instanceof SortedSet) {
            return new Synchronized$SynchronizedSortedSet((SortedSet) collection, obj);
        }
        if (collection instanceof Set) {
            return new Synchronized$SynchronizedSet((Set) collection, obj);
        }
        return collection instanceof List ? J((List) collection, obj) : new Synchronized$SynchronizedCollection(collection, obj, null);
    }

    public static int d0(int i9, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i9] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i9] & HandshakePattern.NULL : ((int[]) obj)[i9];
    }

    public static Map.Entry e(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new Synchronized$SynchronizedEntry(entry, obj);
    }

    public static void e0(int i9, int i10, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i9] = (byte) i10;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i9] = (short) i10;
        } else {
            ((int[]) obj)[i9] = i10;
        }
    }

    public static h6 f(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return new h6(entry);
    }

    public static int f0(int i9) {
        return Math.max(4, t(i9 + 1, 1.0d));
    }

    public static boolean g(Collection collection, Iterable iterable) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        iterable.getClass();
        return h(collection, iterable.iterator());
    }

    public static Object[] g0(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            if (objArr.length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        }
        z(collection, objArr);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    public static boolean h(Collection collection, Iterator it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static String h0(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    public static boolean i(a7 a7Var, Collection collection) {
        collection.getClass();
        if (!(collection instanceof a7)) {
            if (collection.isEmpty()) {
                return false;
            }
            return h(a7Var, collection.iterator());
        }
        a7 a7Var2 = (a7) collection;
        if (a7Var2 instanceof AbstractMapBasedMultiset) {
            AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) a7Var2;
            if (abstractMapBasedMultiset.isEmpty()) {
                return false;
            }
            abstractMapBasedMultiset.addTo(a7Var);
        } else {
            if (a7Var2.isEmpty()) {
                return false;
            }
            for (z6 z6Var : a7Var2.entrySet()) {
                a7Var.add(z6Var.getElement(), z6Var.getCount());
            }
        }
        return true;
    }

    public static String i0(Map map) {
        int size = map.size();
        o(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public static int j(List list, com.google.common.base.o oVar, Comparable comparable, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        comparable.getClass();
        return k(list, oVar, comparable, j7.natural(), sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
    }

    public static AbstractList j0(List list, com.google.common.base.o oVar) {
        return list instanceof RandomAccess ? new Lists$TransformingRandomAccessList(list, oVar) : new Lists$TransformingSequentialList(list, oVar);
    }

    public static int k(List list, com.google.common.base.o oVar, Object obj, j7 j7Var, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        AbstractList abstractListJ0 = j0(list, oVar);
        j7Var.getClass();
        sortedLists$KeyPresentBehavior.getClass();
        sortedLists$KeyAbsentBehavior.getClass();
        if (!(abstractListJ0 instanceof RandomAccess)) {
            abstractListJ0 = new ArrayList(abstractListJ0);
        }
        int size = abstractListJ0.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) >>> 1;
            int iCompare = j7Var.compare(obj, abstractListJ0.get(i10));
            if (iCompare < 0) {
                size = i10 - 1;
            } else {
                if (iCompare <= 0) {
                    return i9 + sortedLists$KeyPresentBehavior.resultIndex(j7Var, obj, abstractListJ0.subList(i9, size + 1), i10 - i9);
                }
                i9 = i10 + 1;
            }
        }
        return sortedLists$KeyAbsentBehavior.resultIndex(i9);
    }

    public static o6 k0(Map map, com.google.common.base.o oVar) {
        return new o6(map, new f6(oVar, 0));
    }

    public static int l(int i9) {
        if (i9 >= 3) {
            return i9 < 1073741824 ? (int) Math.ceil(((double) i9) / 0.75d) : CborTagType.MAX_VALUE;
        }
        o(i9, "expectedSize");
        return i9 + 1;
    }

    public static h9 l0(Iterator it) {
        it.getClass();
        return it instanceof h9 ? (h9) it : new f4(it, 0);
    }

    public static void m(int i9, Object[] objArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(androidx.view.e.f(i10, "at index "));
            }
        }
    }

    public static NavigableSet m0(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof Sets$UnmodifiableNavigableSet)) ? navigableSet : new Sets$UnmodifiableNavigableSet(navigableSet);
    }

    public static void n(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void n0(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public static void o(int i9, String str) {
        if (i9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i9);
    }

    public static void o0(b0 b0Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(b0Var.asMap().size());
        for (Map.Entry entry : b0Var.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public static void p(long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException(androidx.view.e.k("distance cannot be negative but was: ", j2));
        }
    }

    public static void p0(e0 e0Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(e0Var.entrySet().size());
        for (z6 z6Var : e0Var.entrySet()) {
            objectOutputStream.writeObject(z6Var.getElement());
            objectOutputStream.writeInt(z6Var.getCount());
        }
    }

    public static void q(int i9, String str) {
        if (i9 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " must be positive but was: " + i9);
    }

    public static void r(boolean z10) {
        com.google.common.base.y.p("no calls to next() since the last call to remove()", z10);
    }

    public static void s(Iterator it) {
        it.getClass();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static int t(int i9, double d) {
        int iMax = Math.max(i9, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i10 = iHighestOneBit << 1;
        if (i10 > 0) {
            return i10;
        }
        return 1073741824;
    }

    public static boolean u(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean v(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static Object w(int i9) {
        if (i9 < 2 || i9 > 1073741824 || Integer.highestOneBit(i9) != i9) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i9 <= 256) {
            return new byte[i9];
        }
        return i9 <= 65536 ? new short[i9] : new int[i9];
    }

    public static boolean x(a7 a7Var, Object obj) {
        if (obj == a7Var) {
            return true;
        }
        if (obj instanceof a7) {
            a7 a7Var2 = (a7) obj;
            if (a7Var.size() == a7Var2.size() && a7Var.entrySet().size() == a7Var2.entrySet().size()) {
                for (z6 z6Var : a7Var2.entrySet()) {
                    if (a7Var.count(z6Var.getElement()) != z6Var.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean y(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static void z(Collection collection, Object[] objArr) {
        Iterator it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            objArr[i9] = it.next();
            i9++;
        }
    }
}
