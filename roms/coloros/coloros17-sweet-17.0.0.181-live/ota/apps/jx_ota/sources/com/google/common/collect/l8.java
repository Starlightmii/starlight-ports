package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l8 implements com.google.common.base.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Synchronized$SynchronizedTable f6420b;

    public /* synthetic */ l8(Synchronized$SynchronizedTable synchronized$SynchronizedTable, int i9) {
        this.f6419a = i9;
        this.f6420b = synchronized$SynchronizedTable;
    }

    @Override // com.google.common.base.o
    public final Object apply(Object obj) {
        Map map = (Map) obj;
        switch (this.f6419a) {
            case 0:
                break;
        }
        return new Synchronized$SynchronizedMap(map, this.f6420b.mutex);
    }
}
