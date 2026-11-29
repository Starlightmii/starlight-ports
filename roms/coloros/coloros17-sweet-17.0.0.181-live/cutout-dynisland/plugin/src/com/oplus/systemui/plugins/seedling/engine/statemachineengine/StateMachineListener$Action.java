package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class StateMachineListener$Action {
    public static final StateMachineListener$Action b;
    public static final StateMachineListener$Action c;
    public static final /* synthetic */ StateMachineListener$Action[] d;

    static {
        StateMachineListener$Action stateMachineListener$Action = new StateMachineListener$Action("DOO", 0);
        b = stateMachineListener$Action;
        StateMachineListener$Action stateMachineListener$Action2 = new StateMachineListener$Action("TRANSFER", 1);
        c = stateMachineListener$Action2;
        StateMachineListener$Action[] stateMachineListener$ActionArr = {stateMachineListener$Action, stateMachineListener$Action2};
        d = stateMachineListener$ActionArr;
        kotlin.enums.a.a(stateMachineListener$ActionArr);
    }

    public static StateMachineListener$Action valueOf(String str) {
        return (StateMachineListener$Action) Enum.valueOf(StateMachineListener$Action.class, str);
    }

    public static StateMachineListener$Action[] values() {
        return (StateMachineListener$Action[]) d.clone();
    }
}
