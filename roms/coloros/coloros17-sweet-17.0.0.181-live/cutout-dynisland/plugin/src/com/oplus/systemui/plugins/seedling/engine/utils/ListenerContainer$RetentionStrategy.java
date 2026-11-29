package com.oplus.systemui.plugins.seedling.engine.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ListenerContainer$RetentionStrategy {
    public static final ListenerContainer$RetentionStrategy b;
    public static final ListenerContainer$RetentionStrategy c;
    public static final ListenerContainer$RetentionStrategy d;
    public static final /* synthetic */ ListenerContainer$RetentionStrategy[] e;

    static {
        ListenerContainer$RetentionStrategy listenerContainer$RetentionStrategy = new ListenerContainer$RetentionStrategy("ALWAYS", 0);
        b = listenerContainer$RetentionStrategy;
        ListenerContainer$RetentionStrategy listenerContainer$RetentionStrategy2 = new ListenerContainer$RetentionStrategy("FAILED", 1);
        c = listenerContainer$RetentionStrategy2;
        ListenerContainer$RetentionStrategy listenerContainer$RetentionStrategy3 = new ListenerContainer$RetentionStrategy("ONCE", 2);
        d = listenerContainer$RetentionStrategy3;
        ListenerContainer$RetentionStrategy[] listenerContainer$RetentionStrategyArr = {listenerContainer$RetentionStrategy, listenerContainer$RetentionStrategy2, listenerContainer$RetentionStrategy3};
        e = listenerContainer$RetentionStrategyArr;
        kotlin.enums.a.a(listenerContainer$RetentionStrategyArr);
    }

    public static ListenerContainer$RetentionStrategy valueOf(String str) {
        return (ListenerContainer$RetentionStrategy) Enum.valueOf(ListenerContainer$RetentionStrategy.class, str);
    }

    public static ListenerContainer$RetentionStrategy[] values() {
        return (ListenerContainer$RetentionStrategy[]) e.clone();
    }
}
