package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a8 extends t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6272b;

    public /* synthetic */ a8(Object obj, int i9) {
        this.f6271a = i9;
        this.f6272b = obj;
    }

    public Map a() {
        return (Map) this.f6272b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f6271a) {
            case 0:
                ((c8) this.f6272b).d(com.google.common.base.y.b());
                break;
            case 1:
            default:
                super.clear();
                break;
            case 2:
                a().clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f6271a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                c8 c8Var = (c8) this.f6272b;
                return StandardTable.access$300(c8Var.f6297e, entry.getKey(), c8Var.d, entry.getValue());
            case 1:
                return ((LinkedListMultimap) this.f6272b).containsKey(obj);
            default:
                return a().containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f6271a) {
            case 0:
                c8 c8Var = (c8) this.f6272b;
                return !c8Var.f6297e.containsColumn(c8Var.d);
            case 1:
            default:
                return super.isEmpty();
            case 2:
                return a().isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f6271a) {
            case 0:
                return new g4((c8) this.f6272b);
            case 1:
                return new u4((LinkedListMultimap) this.f6272b);
            default:
                return new g6(a().entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f6271a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                c8 c8Var = (c8) this.f6272b;
                return StandardTable.access$400(c8Var.f6297e, entry.getKey(), c8Var.d, entry.getValue());
            case 1:
                return !((LinkedListMultimap) this.f6272b).removeAll(obj).isEmpty();
            default:
                if (!contains(obj)) {
                    return false;
                }
                a().remove(obj);
                return true;
        }
    }

    @Override // com.google.common.collect.t7, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f6271a) {
            case 0:
                return ((c8) this.f6272b).d(com.google.common.base.y.A(com.google.common.base.y.x(collection)));
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6271a) {
            case 0:
                c8 c8Var = (c8) this.f6272b;
                Iterator it = c8Var.f6297e.backingMap.values().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    if (((Map) it.next()).containsKey(c8Var.d)) {
                        i9++;
                    }
                }
                return i9;
            case 1:
                return ((LinkedListMultimap) this.f6272b).f6223h.size();
            default:
                return a().size();
        }
    }

    public a8(Map map) {
        this.f6271a = 2;
        map.getClass();
        this.f6272b = map;
    }
}
