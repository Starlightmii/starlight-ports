package io.protostuff;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m implements q {
    public static final HashSet c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f10002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.view.h f10003b;

    static {
        MapSchema$MessageFactories[] mapSchema$MessageFactoriesArrValues = MapSchema$MessageFactories.values();
        c = new HashSet(mapSchema$MessageFactoriesArrValues.length);
        for (MapSchema$MessageFactories mapSchema$MessageFactories : mapSchema$MessageFactoriesArrValues) {
            c.add(mapSchema$MessageFactories.name());
        }
    }

    public m(l lVar) {
        new i(this);
        androidx.core.view.h hVar = new androidx.core.view.h(this);
        this.f10003b = hVar;
        new j(this, hVar);
        this.f10002a = lVar;
    }

    @Override // io.protostuff.q
    public final /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // io.protostuff.q
    public final Class b() {
        return Map.class;
    }

    @Override // io.protostuff.q
    public final void d(b bVar, Object obj) throws ProtostuffException {
        Map map = (Map) obj;
        int i9 = bVar.i();
        k kVar = null;
        while (i9 != 0) {
            if (i9 != 1) {
                throw new ProtostuffException("The map was incorrectly serialized.");
            }
            if (kVar == null) {
                kVar = new k(map);
            }
            if (kVar != bVar.c(kVar, this.f10003b)) {
                throw new IllegalStateException("A Map.Entry will always be unique, hence it cannot be a reference obtained from ".concat(b.class.getName()));
            }
            i9 = bVar.i();
        }
    }

    @Override // io.protostuff.q
    public final void f(p pVar, Object obj) {
        Iterator it = ((Map) obj).entrySet().iterator();
        while (it.hasNext()) {
            pVar.i(1, (Map.Entry) it.next(), this.f10003b);
        }
    }

    @Override // io.protostuff.q
    public final Object newMessage() {
        return this.f10002a.newMessage();
    }
}
