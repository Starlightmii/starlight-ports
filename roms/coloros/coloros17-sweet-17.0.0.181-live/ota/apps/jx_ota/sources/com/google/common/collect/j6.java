package com.google.common.collect;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class j6 extends t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6403a;

    public abstract Map a();

    public abstract a7 b();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f6403a) {
            case 0:
                a().clear();
                break;
            case 1:
                b().clear();
                break;
            default:
                b().clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f6403a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objY = u6.Y(a(), key);
                if (Objects.equals(objY, entry.getValue())) {
                    return objY != null || a().containsKey(key);
                }
                return false;
            case 1:
                return b().contains(obj);
            default:
                if (!(obj instanceof z6)) {
                    return false;
                }
                z6 z6Var = (z6) obj;
                return z6Var.getCount() > 0 && b().count(z6Var.getElement()) == z6Var.getCount();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f6403a) {
            case 1:
                return b().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f6403a) {
            case 0:
                return a().isEmpty();
            case 1:
                return b().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f6403a) {
            case 0:
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    return a().keySet().remove(((Map.Entry) obj).getKey());
                }
                return false;
            case 1:
                return b().remove(obj, CborTagType.MAX_VALUE) > 0;
            default:
                if (!(obj instanceof z6)) {
                    return false;
                }
                z6 z6Var = (z6) obj;
                Object element = z6Var.getElement();
                int count = z6Var.getCount();
                if (count != 0) {
                    return b().setCount(element, count, 0);
                }
                return false;
        }
    }

    @Override // com.google.common.collect.t7, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f6403a) {
            case 0:
                try {
                    collection.getClass();
                    return u6.V(this, collection);
                } catch (UnsupportedOperationException unused) {
                    return u6.W(this, collection.iterator());
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.t7, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f6403a) {
            case 0:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet(u6.l(collection.size()));
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    return a().keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        switch (this.f6403a) {
            case 0:
                return a().size();
            default:
                return b().entrySet().size();
        }
    }
}
