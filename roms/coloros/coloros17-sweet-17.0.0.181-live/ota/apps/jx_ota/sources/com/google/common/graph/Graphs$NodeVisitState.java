package com.google.common.graph;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Graphs$NodeVisitState {
    public static final Graphs$NodeVisitState COMPLETE;
    public static final Graphs$NodeVisitState PENDING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Graphs$NodeVisitState[] f6576a;

    static {
        Graphs$NodeVisitState graphs$NodeVisitState = new Graphs$NodeVisitState("PENDING", 0);
        PENDING = graphs$NodeVisitState;
        Graphs$NodeVisitState graphs$NodeVisitState2 = new Graphs$NodeVisitState("COMPLETE", 1);
        COMPLETE = graphs$NodeVisitState2;
        f6576a = new Graphs$NodeVisitState[]{graphs$NodeVisitState, graphs$NodeVisitState2};
    }

    public static Graphs$NodeVisitState valueOf(String str) {
        return (Graphs$NodeVisitState) Enum.valueOf(Graphs$NodeVisitState.class, str);
    }

    public static Graphs$NodeVisitState[] values() {
        return (Graphs$NodeVisitState[]) f6576a.clone();
    }
}
