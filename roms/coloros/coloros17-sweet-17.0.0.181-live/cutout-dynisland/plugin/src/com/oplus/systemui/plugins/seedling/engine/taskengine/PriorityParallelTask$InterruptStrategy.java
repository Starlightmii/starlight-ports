package com.oplus.systemui.plugins.seedling.engine.taskengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class PriorityParallelTask$InterruptStrategy {
    public static final PriorityParallelTask$InterruptStrategy b;
    public static final PriorityParallelTask$InterruptStrategy c;
    public static final /* synthetic */ PriorityParallelTask$InterruptStrategy[] d;

    static {
        PriorityParallelTask$InterruptStrategy priorityParallelTask$InterruptStrategy = new PriorityParallelTask$InterruptStrategy("AS_SOON_AS_POSSIBLE", 0);
        b = priorityParallelTask$InterruptStrategy;
        PriorityParallelTask$InterruptStrategy priorityParallelTask$InterruptStrategy2 = new PriorityParallelTask$InterruptStrategy("SKIP_ALL_INTERRUPT_ACTION", 1);
        c = priorityParallelTask$InterruptStrategy2;
        PriorityParallelTask$InterruptStrategy[] priorityParallelTask$InterruptStrategyArr = {priorityParallelTask$InterruptStrategy, priorityParallelTask$InterruptStrategy2};
        d = priorityParallelTask$InterruptStrategyArr;
        kotlin.enums.a.a(priorityParallelTask$InterruptStrategyArr);
    }

    public static PriorityParallelTask$InterruptStrategy valueOf(String str) {
        return (PriorityParallelTask$InterruptStrategy) Enum.valueOf(PriorityParallelTask$InterruptStrategy.class, str);
    }

    public static PriorityParallelTask$InterruptStrategy[] values() {
        return (PriorityParallelTask$InterruptStrategy[]) d.clone();
    }
}
