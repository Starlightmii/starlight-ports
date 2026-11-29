package com.oplus.systemui.plugins.seedling.engine.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ListenerContainer$RepeatStrategy {
    public static final ListenerContainer$RepeatStrategy b;
    public static final /* synthetic */ ListenerContainer$RepeatStrategy[] c;

    /* JADX INFO: Fake field, exist only in values array */
    ListenerContainer$RepeatStrategy EF0;

    static {
        ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = new ListenerContainer$RepeatStrategy("IGNORE", 0);
        ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy2 = new ListenerContainer$RepeatStrategy("MOVE_TO_TAIL", 1);
        b = listenerContainer$RepeatStrategy2;
        ListenerContainer$RepeatStrategy[] listenerContainer$RepeatStrategyArr = {listenerContainer$RepeatStrategy, listenerContainer$RepeatStrategy2, new ListenerContainer$RepeatStrategy("ADD_TO_TAIL", 2)};
        c = listenerContainer$RepeatStrategyArr;
        kotlin.enums.a.a(listenerContainer$RepeatStrategyArr);
    }

    public static ListenerContainer$RepeatStrategy valueOf(String str) {
        return (ListenerContainer$RepeatStrategy) Enum.valueOf(ListenerContainer$RepeatStrategy.class, str);
    }

    public static ListenerContainer$RepeatStrategy[] values() {
        return (ListenerContainer$RepeatStrategy[]) c.clone();
    }
}
