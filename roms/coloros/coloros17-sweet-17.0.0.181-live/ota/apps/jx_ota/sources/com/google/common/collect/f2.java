package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class f2 extends i2 implements Map.Entry {
    public abstract Map.Entry a();

    public boolean equals(Object obj) {
        return a().equals(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return a().getKey();
    }

    public Object getValue() {
        return a().getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return a().hashCode();
    }

    public Object setValue(Object obj) {
        return a().setValue(obj);
    }
}
