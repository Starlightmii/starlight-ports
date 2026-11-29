package com.google.android.setupcompat.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class SetupCompatServiceProvider$State {
    public static final SetupCompatServiceProvider$State BINDING;
    public static final SetupCompatServiceProvider$State BIND_FAILED;
    public static final SetupCompatServiceProvider$State CONNECTED;
    public static final SetupCompatServiceProvider$State DISCONNECTED;
    public static final SetupCompatServiceProvider$State NOT_STARTED;
    public static final SetupCompatServiceProvider$State REBIND_REQUIRED;
    public static final SetupCompatServiceProvider$State SERVICE_NOT_USABLE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SetupCompatServiceProvider$State[] f5930a;

    static {
        SetupCompatServiceProvider$State setupCompatServiceProvider$State = new SetupCompatServiceProvider$State("NOT_STARTED", 0);
        NOT_STARTED = setupCompatServiceProvider$State;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State2 = new SetupCompatServiceProvider$State("BIND_FAILED", 1);
        BIND_FAILED = setupCompatServiceProvider$State2;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State3 = new SetupCompatServiceProvider$State("BINDING", 2);
        BINDING = setupCompatServiceProvider$State3;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State4 = new SetupCompatServiceProvider$State("CONNECTED", 3);
        CONNECTED = setupCompatServiceProvider$State4;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State5 = new SetupCompatServiceProvider$State("DISCONNECTED", 4);
        DISCONNECTED = setupCompatServiceProvider$State5;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State6 = new SetupCompatServiceProvider$State("SERVICE_NOT_USABLE", 5);
        SERVICE_NOT_USABLE = setupCompatServiceProvider$State6;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State7 = new SetupCompatServiceProvider$State("REBIND_REQUIRED", 6);
        REBIND_REQUIRED = setupCompatServiceProvider$State7;
        f5930a = new SetupCompatServiceProvider$State[]{setupCompatServiceProvider$State, setupCompatServiceProvider$State2, setupCompatServiceProvider$State3, setupCompatServiceProvider$State4, setupCompatServiceProvider$State5, setupCompatServiceProvider$State6, setupCompatServiceProvider$State7};
    }

    public static SetupCompatServiceProvider$State valueOf(String str) {
        return (SetupCompatServiceProvider$State) Enum.valueOf(SetupCompatServiceProvider$State.class, str);
    }

    public static SetupCompatServiceProvider$State[] values() {
        return (SetupCompatServiceProvider$State[]) f5930a.clone();
    }
}
