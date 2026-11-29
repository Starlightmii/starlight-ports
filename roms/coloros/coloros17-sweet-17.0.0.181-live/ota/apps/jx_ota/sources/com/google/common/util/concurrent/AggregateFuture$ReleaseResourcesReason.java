package com.google.common.util.concurrent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class AggregateFuture$ReleaseResourcesReason {
    public static final AggregateFuture$ReleaseResourcesReason ALL_INPUT_FUTURES_PROCESSED;
    public static final AggregateFuture$ReleaseResourcesReason OUTPUT_FUTURE_DONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AggregateFuture$ReleaseResourcesReason[] f6720a;

    static {
        AggregateFuture$ReleaseResourcesReason aggregateFuture$ReleaseResourcesReason = new AggregateFuture$ReleaseResourcesReason("OUTPUT_FUTURE_DONE", 0);
        OUTPUT_FUTURE_DONE = aggregateFuture$ReleaseResourcesReason;
        AggregateFuture$ReleaseResourcesReason aggregateFuture$ReleaseResourcesReason2 = new AggregateFuture$ReleaseResourcesReason("ALL_INPUT_FUTURES_PROCESSED", 1);
        ALL_INPUT_FUTURES_PROCESSED = aggregateFuture$ReleaseResourcesReason2;
        f6720a = new AggregateFuture$ReleaseResourcesReason[]{aggregateFuture$ReleaseResourcesReason, aggregateFuture$ReleaseResourcesReason2};
    }

    public static AggregateFuture$ReleaseResourcesReason valueOf(String str) {
        return (AggregateFuture$ReleaseResourcesReason) Enum.valueOf(AggregateFuture$ReleaseResourcesReason.class, str);
    }

    public static AggregateFuture$ReleaseResourcesReason[] values() {
        return (AggregateFuture$ReleaseResourcesReason[]) f6720a.clone();
    }
}
