package com.google.common.util.concurrent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class ClosingFuture$State {
    public static final ClosingFuture$State CLOSED;
    public static final ClosingFuture$State CLOSING;
    public static final ClosingFuture$State OPEN;
    public static final ClosingFuture$State SUBSUMED;
    public static final ClosingFuture$State WILL_CLOSE;
    public static final ClosingFuture$State WILL_CREATE_VALUE_AND_CLOSER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ClosingFuture$State[] f6723a;

    static {
        ClosingFuture$State closingFuture$State = new ClosingFuture$State("OPEN", 0);
        OPEN = closingFuture$State;
        ClosingFuture$State closingFuture$State2 = new ClosingFuture$State("SUBSUMED", 1);
        SUBSUMED = closingFuture$State2;
        ClosingFuture$State closingFuture$State3 = new ClosingFuture$State("WILL_CLOSE", 2);
        WILL_CLOSE = closingFuture$State3;
        ClosingFuture$State closingFuture$State4 = new ClosingFuture$State("CLOSING", 3);
        CLOSING = closingFuture$State4;
        ClosingFuture$State closingFuture$State5 = new ClosingFuture$State("CLOSED", 4);
        CLOSED = closingFuture$State5;
        ClosingFuture$State closingFuture$State6 = new ClosingFuture$State("WILL_CREATE_VALUE_AND_CLOSER", 5);
        WILL_CREATE_VALUE_AND_CLOSER = closingFuture$State6;
        f6723a = new ClosingFuture$State[]{closingFuture$State, closingFuture$State2, closingFuture$State3, closingFuture$State4, closingFuture$State5, closingFuture$State6};
    }

    public static ClosingFuture$State valueOf(String str) {
        return (ClosingFuture$State) Enum.valueOf(ClosingFuture$State.class, str);
    }

    public static ClosingFuture$State[] values() {
        return (ClosingFuture$State[]) f6723a.clone();
    }
}
