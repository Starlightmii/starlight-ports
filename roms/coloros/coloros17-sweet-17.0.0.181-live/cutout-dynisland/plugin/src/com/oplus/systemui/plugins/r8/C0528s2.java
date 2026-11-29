package com.oplus.systemui.plugins.r8;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0528s2 extends AbstractSet {
    public final /* synthetic */ C0668x2 b;

    public C0528s2(C0668x2 c0668x2) {
        this.b = c0668x2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0612v2(this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b.d;
    }
}
