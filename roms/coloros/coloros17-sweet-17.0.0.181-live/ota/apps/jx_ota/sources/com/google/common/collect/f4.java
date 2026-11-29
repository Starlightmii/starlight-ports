package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f4 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f6338b;

    public /* synthetic */ f4(Iterator it, int i9) {
        this.f6337a = i9;
        this.f6338b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6337a) {
            case 0:
                break;
        }
        return this.f6338b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6337a) {
            case 0:
                return this.f6338b.next();
            default:
                Map.Entry entry = (Map.Entry) this.f6338b.next();
                entry.getClass();
                return new h6(entry);
        }
    }
}
