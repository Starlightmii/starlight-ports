package com.oplus.nearx.protobuff.wire;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {
    @Override // com.oplus.nearx.protobuff.wire.g
    public final Object b(h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final void d(a0.d dVar, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        d dVar2 = g.f7912i;
        dVar2.f(dVar, 1, key);
        dVar2.f(dVar, 2, entry.getValue());
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final int g(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        d dVar = g.f7912i;
        return dVar.h(2, entry.getValue()) + dVar.h(1, key);
    }
}
