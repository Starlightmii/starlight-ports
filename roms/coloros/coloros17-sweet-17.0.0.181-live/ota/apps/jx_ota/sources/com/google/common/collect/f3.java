package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f3 extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f6336a;

    public f3(Map.Entry entry) {
        this.f6336a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6336a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return ImmutableSet.of(this.f6336a.getValue());
    }
}
