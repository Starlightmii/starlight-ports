package defpackage;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class q3 extends yd implements Map {
    public p3 h;

    @Override // java.util.Map
    public final Set entrySet() {
        p3 p3VarH = h();
        if (p3VarH.a == null) {
            u9 u9Var = new u9(0);
            u9Var.b = p3VarH;
            VarHandle.storeStoreFence();
            p3VarH.a = u9Var;
        }
        return p3VarH.a;
    }

    public final p3 h() {
        if (this.h == null) {
            p3 p3Var = new p3(0);
            p3Var.e = this;
            VarHandle.storeStoreFence();
            this.h = p3Var;
        }
        return this.h;
    }

    @Override // java.util.Map
    public final Set keySet() {
        p3 p3VarH = h();
        if (p3VarH.b == null) {
            u9 u9Var = new u9(1);
            u9Var.b = p3VarH;
            VarHandle.storeStoreFence();
            p3VarH.b = u9Var;
        }
        return p3VarH.b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.c;
        int i = this.c;
        int[] iArr = this.a;
        if (iArr.length < size) {
            Object[] objArr = this.b;
            a(size);
            if (this.c > 0) {
                System.arraycopy(iArr, 0, this.a, 0, i);
                System.arraycopy(objArr, 0, this.b, 0, i << 1);
            }
            yd.b(iArr, objArr, i);
        }
        if (this.c != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        p3 p3VarH = h();
        if (p3VarH.c == null) {
            w9 w9Var = new w9();
            w9Var.a = p3VarH;
            VarHandle.storeStoreFence();
            p3VarH.c = w9Var;
        }
        return p3VarH.c;
    }
}
