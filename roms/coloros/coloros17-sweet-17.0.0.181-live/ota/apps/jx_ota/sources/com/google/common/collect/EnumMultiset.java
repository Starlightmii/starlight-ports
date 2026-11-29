package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class EnumMultiset<E extends Enum<E>> extends e0 implements Serializable {
    private static final long serialVersionUID = 0;
    public transient Class c;
    public transient Enum[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f6180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f6181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient long f6182g;

    public EnumMultiset(Class cls) {
        this.c = cls;
        com.google.common.base.y.g(cls.isEnum());
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.d = enumArr;
        this.f6180e = new int[enumArr.length];
    }

    public static /* synthetic */ int access$210(EnumMultiset enumMultiset) {
        int i9 = enumMultiset.f6181f;
        enumMultiset.f6181f = i9 - 1;
        return i9;
    }

    public static /* synthetic */ long access$322(EnumMultiset enumMultiset, long j2) {
        long j3 = enumMultiset.f6182g - j2;
        enumMultiset.f6182g = j3;
        return j3;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> cls) {
        return new EnumMultiset<>(cls);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Class cls = (Class) object;
        this.c = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.d = enumArr;
        this.f6180e = new int[enumArr.length];
        u6.S(this, objectInputStream, objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.c);
        u6.p0(this, objectOutputStream);
    }

    public final void a(Enum r6) {
        r6.getClass();
        if (b(r6)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.c + " but got " + r6);
    }

    public final boolean b(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r6 = (Enum) obj;
        int iOrdinal = r6.ordinal();
        Enum[] enumArr = this.d;
        return iOrdinal < enumArr.length && enumArr[iOrdinal] == r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.f6180e, 0);
        this.f6182g = 0L;
        this.f6181f = 0;
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.a7
    public int count(Object obj) {
        if (obj == null || !b(obj)) {
            return 0;
        }
        return this.f6180e[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.e0
    public int distinctElements() {
        return this.f6181f;
    }

    @Override // com.google.common.collect.e0
    public Iterator<E> elementIterator() {
        return new y1(this, 0);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.e0
    public Iterator<z6> entryIterator() {
        return new y1(this, 1);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return u6.H(this);
    }

    @Override // com.google.common.collect.a7
    public int remove(Object obj, int i9) {
        if (obj == null || !b(obj)) {
            return 0;
        }
        Enum r1 = (Enum) obj;
        u6.o(i9, "occurrences");
        if (i9 == 0) {
            return count(obj);
        }
        int iOrdinal = r1.ordinal();
        int[] iArr = this.f6180e;
        int i10 = iArr[iOrdinal];
        if (i10 == 0) {
            return 0;
        }
        if (i10 <= i9) {
            iArr[iOrdinal] = 0;
            this.f6181f--;
            this.f6182g -= (long) i10;
        } else {
            iArr[iOrdinal] = i10 - i9;
            this.f6182g -= (long) i9;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return e9.a.W(this.f6182g);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        com.google.common.base.y.f("EnumMultiset constructor passed empty Iterable", it.hasNext());
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        u6.g(enumMultiset, iterable);
        return enumMultiset;
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public int add(E e3, int i9) {
        a(e3);
        u6.o(i9, "occurrences");
        if (i9 == 0) {
            return count(e3);
        }
        int iOrdinal = e3.ordinal();
        int i10 = this.f6180e[iOrdinal];
        long j2 = i9;
        long j3 = ((long) i10) + j2;
        com.google.common.base.y.h(j3 <= 2147483647L, "too many occurrences: %s", j3);
        this.f6180e[iOrdinal] = (int) j3;
        if (i10 == 0) {
            this.f6181f++;
        }
        this.f6182g += j2;
        return i10;
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public boolean setCount(Object obj, int i9, int i10) {
        return u6.Z(this, obj, i9, i10);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public int setCount(E e3, int i9) {
        a(e3);
        u6.o(i9, "count");
        int iOrdinal = e3.ordinal();
        int[] iArr = this.f6180e;
        int i10 = iArr[iOrdinal];
        iArr[iOrdinal] = i9;
        this.f6182g += (long) (i9 - i10);
        if (i10 == 0 && i9 > 0) {
            this.f6181f++;
        } else if (i10 > 0 && i9 == 0) {
            this.f6181f--;
        }
        return i10;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable, Class<E> cls) {
        EnumMultiset<E> enumMultisetCreate = create(cls);
        u6.g(enumMultisetCreate, iterable);
        return enumMultisetCreate;
    }
}
