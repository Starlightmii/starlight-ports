package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b8 extends k1 {
    public final /* synthetic */ int c;
    public final /* synthetic */ s6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b8(s6 s6Var, int i9) {
        super(s6Var);
        this.c = i9;
        this.d = s6Var;
    }

    @Override // com.google.common.collect.k1, java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.c) {
            case 0:
                if (obj != null) {
                    if (((c8) this.d).d(com.google.common.base.y.u(com.google.common.base.y.v(obj), Maps$EntryFunction.VALUE))) {
                        return true;
                    }
                }
                return false;
            default:
                g8 g8Var = (g8) this.d;
                for (Map.Entry entry : g8Var.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        StandardTable.access$1000((StandardTable) g8Var.f6367e, entry.getKey());
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // com.google.common.collect.k1, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.c) {
            case 0:
                return ((c8) this.d).d(com.google.common.base.y.u(com.google.common.base.y.x(collection), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                g8 g8Var = (g8) this.d;
                boolean z10 = false;
                for (Object obj : u6.L(((StandardTable) g8Var.f6367e).columnKeySet().iterator())) {
                    if (collection.contains(((StandardTable) g8Var.f6367e).column(obj))) {
                        StandardTable.access$1000((StandardTable) g8Var.f6367e, obj);
                        z10 = true;
                    }
                }
                return z10;
        }
    }

    @Override // com.google.common.collect.k1, java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.c) {
            case 0:
                return ((c8) this.d).d(com.google.common.base.y.u(com.google.common.base.y.A(com.google.common.base.y.x(collection)), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                g8 g8Var = (g8) this.d;
                boolean z10 = false;
                for (Object obj : u6.L(((StandardTable) g8Var.f6367e).columnKeySet().iterator())) {
                    if (!collection.contains(((StandardTable) g8Var.f6367e).column(obj))) {
                        StandardTable.access$1000((StandardTable) g8Var.f6367e, obj);
                        z10 = true;
                    }
                }
                return z10;
        }
    }
}
