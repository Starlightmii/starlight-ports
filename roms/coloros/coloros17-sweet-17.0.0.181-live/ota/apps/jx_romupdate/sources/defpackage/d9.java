package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class d9 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ f9 b;

    public /* synthetic */ d9(f9 f9Var, int i) {
        this.a = i;
        this.b = f9Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        f9 f9Var = this.b;
        switch (i) {
            case 0:
                f9Var.clear();
                break;
            default:
                f9Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        e9 e9VarA;
        int i = this.a;
        f9 f9Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                e9 e9Var = null;
                if (key != null) {
                    try {
                        e9VarA = f9Var.a(key, false);
                    } catch (ClassCastException unused) {
                        e9VarA = null;
                    }
                    break;
                } else {
                    e9VarA = null;
                }
                if (e9VarA != null && Objects.equals(e9VarA.h, entry.getValue())) {
                    e9Var = e9VarA;
                }
                return e9Var != null;
            default:
                return f9Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        f9 f9Var = this.b;
        switch (i) {
            case 0:
                return new c9(f9Var, 0);
            default:
                return new c9(f9Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        e9 e9VarA;
        int i = this.a;
        e9 e9VarA2 = null;
        f9 f9Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key != null) {
                    try {
                        e9VarA = f9Var.a(key, false);
                    } catch (ClassCastException unused) {
                        e9VarA = null;
                    }
                    break;
                } else {
                    e9VarA = null;
                }
                if (e9VarA != null && Objects.equals(e9VarA.h, entry.getValue())) {
                    e9VarA2 = e9VarA;
                }
                if (e9VarA2 == null) {
                    return false;
                }
                f9Var.c(e9VarA2, true);
                return true;
            default:
                if (obj != null) {
                    try {
                        e9VarA2 = f9Var.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (e9VarA2 != null) {
                    f9Var.c(e9VarA2, true);
                }
                return e9VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        f9 f9Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return f9Var.d;
    }
}
