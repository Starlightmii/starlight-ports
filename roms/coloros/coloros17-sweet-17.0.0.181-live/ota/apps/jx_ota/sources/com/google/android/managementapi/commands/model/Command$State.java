package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Command$State {
    public static final Command$State COMPLETE;
    public static final Command$State GENERIC_ERROR;
    public static final Command$State PENDING;
    public static final Command$State UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Command$State[] f5257a;

    static {
        Command$State command$State = new Command$State("UNSPECIFIED", 0);
        UNSPECIFIED = command$State;
        Command$State command$State2 = new Command$State("GENERIC_ERROR", 1);
        GENERIC_ERROR = command$State2;
        Command$State command$State3 = new Command$State("PENDING", 2);
        PENDING = command$State3;
        Command$State command$State4 = new Command$State("COMPLETE", 3);
        COMPLETE = command$State4;
        f5257a = new Command$State[]{command$State, command$State2, command$State3, command$State4};
    }

    public static Command$State valueOf(String str) {
        return (Command$State) Enum.valueOf(Command$State.class, str);
    }

    public static Command$State[] values() {
        return (Command$State[]) f5257a.clone();
    }
}
