package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g8 extends s6 {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6367e;

    public /* synthetic */ g8(StandardTable standardTable, int i9) {
        this.d = i9;
        this.f6367e = standardTable;
    }

    @Override // com.google.common.collect.s6
    public final Set a() {
        switch (this.d) {
            case 0:
                return new e8(this);
            case 1:
                return new e8(this, (byte) 0);
            default:
                return new h(3, this);
        }
    }

    @Override // com.google.common.collect.s6
    public Collection c() {
        switch (this.d) {
            case 0:
                return new b8(this, 1);
            default:
                return super.c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        switch (this.d) {
            case 2:
                ((b0) this.f6367e).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.d) {
            case 0:
                return ((StandardTable) this.f6367e).containsColumn(obj);
            case 1:
                return ((StandardTable) this.f6367e).containsRow(obj);
            default:
                return ((b0) this.f6367e).containsKey(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        switch (this.d) {
            case 0:
                StandardTable standardTable = (StandardTable) this.f6367e;
                if (!standardTable.containsColumn(obj)) {
                    return null;
                }
                Objects.requireNonNull(obj);
                return standardTable.column(obj);
            case 1:
                StandardTable standardTable2 = (StandardTable) this.f6367e;
                if (!standardTable2.containsRow(obj)) {
                    return null;
                }
                Objects.requireNonNull(obj);
                return standardTable2.row(obj);
            default:
                b0 b0Var = (b0) this.f6367e;
                if (b0Var.containsKey(obj)) {
                    return b0Var.get(obj);
                }
                return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        switch (this.d) {
            case 2:
                return ((b0) this.f6367e).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // com.google.common.collect.s6, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        switch (this.d) {
            case 0:
                return ((StandardTable) this.f6367e).columnKeySet();
            case 1:
            default:
                return super.keySet();
            case 2:
                return ((b0) this.f6367e).keySet();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        switch (this.d) {
            case 0:
                StandardTable standardTable = (StandardTable) this.f6367e;
                if (standardTable.containsColumn(obj)) {
                    return StandardTable.access$1000(standardTable, obj);
                }
                return null;
            case 1:
                if (obj == null) {
                    return null;
                }
                return (Map) ((StandardTable) this.f6367e).backingMap.remove(obj);
            default:
                b0 b0Var = (b0) this.f6367e;
                if (b0Var.containsKey(obj)) {
                    return b0Var.removeAll(obj);
                }
                return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        switch (this.d) {
            case 2:
                return ((b0) this.f6367e).keySet().size();
            default:
                return super.size();
        }
    }

    public g8(b0 b0Var) {
        this.d = 2;
        this.f6367e = b0Var;
    }
}
