package org.apache.commons.lang3.time;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class StopWatch$SplitState {
    public static final StopWatch$SplitState SPLIT;
    public static final StopWatch$SplitState UNSPLIT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ StopWatch$SplitState[] f12417a;

    static {
        StopWatch$SplitState stopWatch$SplitState = new StopWatch$SplitState("SPLIT", 0);
        SPLIT = stopWatch$SplitState;
        StopWatch$SplitState stopWatch$SplitState2 = new StopWatch$SplitState("UNSPLIT", 1);
        UNSPLIT = stopWatch$SplitState2;
        f12417a = new StopWatch$SplitState[]{stopWatch$SplitState, stopWatch$SplitState2};
    }

    public static StopWatch$SplitState valueOf(String str) {
        return (StopWatch$SplitState) Enum.valueOf(StopWatch$SplitState.class, str);
    }

    public static StopWatch$SplitState[] values() {
        return (StopWatch$SplitState[]) f12417a.clone();
    }
}
