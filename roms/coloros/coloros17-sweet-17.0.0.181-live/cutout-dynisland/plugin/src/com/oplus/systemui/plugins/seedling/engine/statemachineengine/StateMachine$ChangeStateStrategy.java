package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class StateMachine$ChangeStateStrategy {
    public static final StateMachine$ChangeStateStrategy b;
    public static final StateMachine$ChangeStateStrategy c;
    public static final StateMachine$ChangeStateStrategy d;
    public static final /* synthetic */ StateMachine$ChangeStateStrategy[] e;

    static {
        StateMachine$ChangeStateStrategy stateMachine$ChangeStateStrategy = new StateMachine$ChangeStateStrategy("AFTER_EXIT", 0);
        b = stateMachine$ChangeStateStrategy;
        StateMachine$ChangeStateStrategy stateMachine$ChangeStateStrategy2 = new StateMachine$ChangeStateStrategy("AFTER_TRANSFER", 1);
        c = stateMachine$ChangeStateStrategy2;
        StateMachine$ChangeStateStrategy stateMachine$ChangeStateStrategy3 = new StateMachine$ChangeStateStrategy("AFTER_ENTRY", 2);
        d = stateMachine$ChangeStateStrategy3;
        StateMachine$ChangeStateStrategy[] stateMachine$ChangeStateStrategyArr = {stateMachine$ChangeStateStrategy, stateMachine$ChangeStateStrategy2, stateMachine$ChangeStateStrategy3};
        e = stateMachine$ChangeStateStrategyArr;
        kotlin.enums.a.a(stateMachine$ChangeStateStrategyArr);
    }

    public static StateMachine$ChangeStateStrategy valueOf(String str) {
        return (StateMachine$ChangeStateStrategy) Enum.valueOf(StateMachine$ChangeStateStrategy.class, str);
    }

    public static StateMachine$ChangeStateStrategy[] values() {
        return (StateMachine$ChangeStateStrategy[]) e.clone();
    }
}
