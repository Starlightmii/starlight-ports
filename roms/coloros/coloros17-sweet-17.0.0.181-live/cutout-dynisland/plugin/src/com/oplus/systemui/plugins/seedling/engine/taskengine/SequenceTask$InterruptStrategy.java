package com.oplus.systemui.plugins.seedling.engine.taskengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SequenceTask$InterruptStrategy {
    public static final SequenceTask$InterruptStrategy b;
    public static final SequenceTask$InterruptStrategy c;
    public static final SequenceTask$InterruptStrategy d;
    public static final /* synthetic */ SequenceTask$InterruptStrategy[] e;

    static {
        SequenceTask$InterruptStrategy sequenceTask$InterruptStrategy = new SequenceTask$InterruptStrategy("AS_SOON_AS_POSSIBLE", 0);
        b = sequenceTask$InterruptStrategy;
        SequenceTask$InterruptStrategy sequenceTask$InterruptStrategy2 = new SequenceTask$InterruptStrategy("UNTIL_INTERRUPT_ACTION", 1);
        c = sequenceTask$InterruptStrategy2;
        SequenceTask$InterruptStrategy sequenceTask$InterruptStrategy3 = new SequenceTask$InterruptStrategy("SKIP_ALL_INTERRUPT_ACTION", 2);
        d = sequenceTask$InterruptStrategy3;
        SequenceTask$InterruptStrategy[] sequenceTask$InterruptStrategyArr = {sequenceTask$InterruptStrategy, sequenceTask$InterruptStrategy2, sequenceTask$InterruptStrategy3};
        e = sequenceTask$InterruptStrategyArr;
        kotlin.enums.a.a(sequenceTask$InterruptStrategyArr);
    }

    public static SequenceTask$InterruptStrategy valueOf(String str) {
        return (SequenceTask$InterruptStrategy) Enum.valueOf(SequenceTask$InterruptStrategy.class, str);
    }

    public static SequenceTask$InterruptStrategy[] values() {
        return (SequenceTask$InterruptStrategy[]) e.clone();
    }
}
