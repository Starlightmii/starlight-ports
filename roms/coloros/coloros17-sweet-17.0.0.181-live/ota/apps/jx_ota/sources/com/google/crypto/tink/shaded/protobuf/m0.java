package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends b implements n0, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6841b;

    static {
        new m0(10).f6808a = false;
    }

    public m0(int i9) {
        this(new ArrayList(i9));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        a();
        this.f6841b.add(i9, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f6841b.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k0
    public final k0 c(int i9) {
        ArrayList arrayList = this.f6841b;
        if (i9 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i9);
        arrayList2.addAll(arrayList);
        return new m0(arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f6841b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final void d(ByteString byteString) {
        a();
        this.f6841b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final n0 e() {
        return this.f6808a ? new s1(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final Object f(int i9) {
        return this.f6841b.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final List g() {
        return Collections.unmodifiableList(this.f6841b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        String str;
        ArrayList arrayList = this.f6841b;
        Object obj = arrayList.get(i9);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            str = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                arrayList.set(i9, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, l0.f6837a);
            y1 y1Var = z1.f6917a;
            if (z1.f6917a.U(0, bArr, bArr.length)) {
                arrayList.set(i9, str);
            }
        }
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        a();
        Object objRemove = this.f6841b.remove(i9);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        return objRemove instanceof ByteString ? ((ByteString) objRemove).toStringUtf8() : new String((byte[]) objRemove, l0.f6837a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        a();
        Object obj2 = this.f6841b.set(i9, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return obj2 instanceof ByteString ? ((ByteString) obj2).toStringUtf8() : new String((byte[]) obj2, l0.f6837a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6841b.size();
    }

    public m0(ArrayList arrayList) {
        this.f6841b = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        a();
        if (collection instanceof n0) {
            collection = ((n0) collection).g();
        }
        boolean zAddAll = this.f6841b.addAll(i9, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
