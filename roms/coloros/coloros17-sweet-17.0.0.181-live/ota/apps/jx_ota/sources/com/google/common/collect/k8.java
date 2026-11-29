package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k8 extends u8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6410b;
    public final /* synthetic */ Synchronized$SynchronizedCollection c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k8(Synchronized$SynchronizedCollection synchronized$SynchronizedCollection, Iterator it, int i9) {
        super(it);
        this.f6410b = i9;
        this.c = synchronized$SynchronizedCollection;
    }

    @Override // com.google.common.collect.u8
    public final Object a(Object obj) {
        switch (this.f6410b) {
            case 0:
                return new b(this, (Map.Entry) obj, 1);
            default:
                return u6.d((Collection) obj, ((Synchronized$SynchronizedAsMapValues) this.c).mutex);
        }
    }
}
