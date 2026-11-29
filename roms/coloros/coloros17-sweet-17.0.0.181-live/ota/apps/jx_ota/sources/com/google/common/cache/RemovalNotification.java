package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;
    private final RemovalCause cause;

    public RemovalNotification(Object obj, Object obj2, RemovalCause removalCause) {
        super(obj, obj2);
        removalCause.getClass();
        this.cause = removalCause;
    }

    public static <K, V> RemovalNotification<K, V> create(K k3, V v5, RemovalCause removalCause) {
        return new RemovalNotification<>(k3, v5, removalCause);
    }

    public RemovalCause getCause() {
        return this.cause;
    }

    public boolean wasEvicted() {
        return this.cause.wasEvicted();
    }
}
