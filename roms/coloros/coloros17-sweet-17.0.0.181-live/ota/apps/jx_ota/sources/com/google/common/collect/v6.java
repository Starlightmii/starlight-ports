package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v6 extends b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f6511a;

    public v6(Map.Entry entry) {
        this.f6511a = entry;
    }

    @Override // com.google.common.collect.z6
    public final int getCount() {
        return ((Collection) this.f6511a.getValue()).size();
    }

    @Override // com.google.common.collect.z6
    public final Object getElement() {
        return this.f6511a.getKey();
    }
}
