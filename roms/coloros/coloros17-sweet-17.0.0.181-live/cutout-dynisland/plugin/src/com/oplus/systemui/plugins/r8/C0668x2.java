package com.oplus.systemui.plugins.r8;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0668x2 extends Xl implements Map {
    public C0528s2 e;
    public C0584u2 f;
    public C0640w2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0668x2(Xl map) {
        super(0);
        Intrinsics.checkNotNullParameter(map, "map");
        int i = map.d;
        b(this.d + i);
        if (this.d != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(map.f(i2), map.i(i2));
            }
        } else if (i > 0) {
            AbstractC0423o8.j(0, 0, map.b, this.b, i);
            AbstractC0423o8.k(map.c, this.c, 0, 0, i << 1);
            this.d = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0528s2 c0528s2 = this.e;
        if (c0528s2 != null) {
            return c0528s2;
        }
        C0528s2 c0528s3 = new C0528s2(this);
        this.e = c0528s3;
        return c0528s3;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.d;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0584u2 c0584u2 = this.f;
        if (c0584u2 != null) {
            return c0584u2;
        }
        C0584u2 c0584u3 = new C0584u2(this);
        this.f = c0584u3;
        return c0584u3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.d);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0640w2 c0640w2 = this.g;
        if (c0640w2 != null) {
            return c0640w2;
        }
        C0640w2 c0640w3 = new C0640w2(this);
        this.g = c0640w3;
        return c0640w3;
    }
}
