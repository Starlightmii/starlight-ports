package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e8 extends t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StandardTable f6328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6329b;
    public final /* synthetic */ Object c;

    public e8(StandardTable standardTable, byte b4) {
        this.f6328a = standardTable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f6328a.backingMap.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapColumn;
        boolean zContains;
        switch (this.f6329b) {
            case 0:
                return ((StandardTable) this.c).containsColumn(obj);
            case 1:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    g8 g8Var = (g8) this.c;
                    if (((StandardTable) g8Var.f6367e).containsColumn(entry.getKey())) {
                        Object key = entry.getKey();
                        StandardTable standardTable = (StandardTable) g8Var.f6367e;
                        if (standardTable.containsColumn(key)) {
                            Objects.requireNonNull(key);
                            mapColumn = standardTable.column(key);
                        } else {
                            mapColumn = null;
                        }
                        Objects.requireNonNull(mapColumn);
                        return mapColumn.equals(entry.getValue());
                    }
                }
                return false;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                if (entry2.getKey() == null || !(entry2.getValue() instanceof Map)) {
                    return false;
                }
                Set setEntrySet = ((StandardTable) ((g8) this.c).f6367e).backingMap.entrySet();
                setEntrySet.getClass();
                try {
                    zContains = setEntrySet.contains(entry2);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f6328a.backingMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6329b) {
            case 0:
                return ((StandardTable) this.c).createColumnKeyIterator();
            case 1:
                g8 g8Var = (g8) this.c;
                Set setColumnKeySet = ((StandardTable) g8Var.f6367e).columnKeySet();
                final StandardTable standardTable = (StandardTable) g8Var.f6367e;
                Objects.requireNonNull(standardTable);
                final int i9 = 0;
                return new h4(setColumnKeySet.iterator(), new com.google.common.base.o() { // from class: com.google.common.collect.f8
                    @Override // com.google.common.base.o
                    public final Object apply(Object obj) {
                        int i10 = i9;
                        StandardTable standardTable2 = standardTable;
                        switch (i10) {
                            case 0:
                                return standardTable2.column(obj);
                            default:
                                return standardTable2.row(obj);
                        }
                    }
                }, 1);
            default:
                g8 g8Var2 = (g8) this.c;
                Set setKeySet = ((StandardTable) g8Var2.f6367e).backingMap.keySet();
                final StandardTable standardTable2 = (StandardTable) g8Var2.f6367e;
                Objects.requireNonNull(standardTable2);
                final int i10 = 1;
                return new h4(setKeySet.iterator(), new com.google.common.base.o() { // from class: com.google.common.collect.f8
                    @Override // com.google.common.base.o
                    public final Object apply(Object obj) {
                        int i11 = i10;
                        StandardTable standardTable3 = standardTable2;
                        switch (i11) {
                            case 0:
                                return standardTable3.column(obj);
                            default:
                                return standardTable3.row(obj);
                        }
                    }
                }, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f6329b) {
            case 0:
                boolean z10 = false;
                if (obj != null) {
                    Iterator it = ((StandardTable) this.c).backingMap.values().iterator();
                    while (it.hasNext()) {
                        Map map = (Map) it.next();
                        if (map.keySet().remove(obj)) {
                            if (map.isEmpty()) {
                                it.remove();
                            }
                            z10 = true;
                        }
                    }
                }
                return z10;
            case 1:
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                StandardTable.access$1000((StandardTable) ((g8) this.c).f6367e, ((Map.Entry) obj).getKey());
                return true;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && ((StandardTable) ((g8) this.c).f6367e).backingMap.entrySet().remove(entry);
        }
    }

    @Override // com.google.common.collect.t7, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f6329b) {
            case 0:
                collection.getClass();
                Iterator it = ((StandardTable) this.c).backingMap.values().iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    if (u6.U(collection, map.keySet().iterator())) {
                        if (map.isEmpty()) {
                            it.remove();
                        }
                        z10 = true;
                    }
                }
                return z10;
            case 1:
                collection.getClass();
                return u6.W(this, collection.iterator());
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.t7, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f6329b) {
            case 0:
                collection.getClass();
                Iterator it = ((StandardTable) this.c).backingMap.values().iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    if (map.keySet().retainAll(collection)) {
                        if (map.isEmpty()) {
                            it.remove();
                        }
                        z10 = true;
                    }
                }
                return z10;
            case 1:
                collection.getClass();
                g8 g8Var = (g8) this.c;
                boolean z11 = false;
                for (Object obj : u6.L(((StandardTable) g8Var.f6367e).columnKeySet().iterator())) {
                    if (!collection.contains(new AbstractMap.SimpleImmutableEntry(obj, ((StandardTable) g8Var.f6367e).column(obj)))) {
                        StandardTable.access$1000((StandardTable) g8Var.f6367e, obj);
                        z11 = true;
                    }
                }
                return z11;
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6329b) {
            case 0:
                return u6.a0(((StandardTable) this.c).createColumnKeyIterator());
            case 1:
                return ((StandardTable) ((g8) this.c).f6367e).columnKeySet().size();
            default:
                return ((StandardTable) ((g8) this.c).f6367e).backingMap.size();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e8(StandardTable standardTable) {
        this(standardTable, (byte) 0);
        this.f6329b = 0;
        this.c = standardTable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e8(g8 g8Var, byte b4) {
        this((StandardTable) g8Var.f6367e, (byte) 0);
        this.f6329b = 2;
        this.c = g8Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e8(g8 g8Var) {
        this((StandardTable) g8Var.f6367e, (byte) 0);
        this.f6329b = 1;
        this.c = g8Var;
    }
}
