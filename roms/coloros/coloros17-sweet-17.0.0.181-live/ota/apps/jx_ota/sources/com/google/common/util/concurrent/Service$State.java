package com.google.common.util.concurrent;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Service$State {
    public static final Service$State FAILED;
    public static final Service$State NEW;
    public static final Service$State RUNNING;
    public static final Service$State STARTING;
    public static final Service$State STOPPING;
    public static final Service$State TERMINATED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Service$State[] f6732a;

    static {
        Service$State service$State = new Service$State("NEW", 0);
        NEW = service$State;
        Service$State service$State2 = new Service$State("STARTING", 1);
        STARTING = service$State2;
        Service$State service$State3 = new Service$State("RUNNING", 2);
        RUNNING = service$State3;
        Service$State service$State4 = new Service$State("STOPPING", 3);
        STOPPING = service$State4;
        Service$State service$State5 = new Service$State("TERMINATED", 4);
        TERMINATED = service$State5;
        Service$State service$State6 = new Service$State(Constants.REPAIR_RESULT_FAILED, 5);
        FAILED = service$State6;
        f6732a = new Service$State[]{service$State, service$State2, service$State3, service$State4, service$State5, service$State6};
    }

    public static Service$State valueOf(String str) {
        return (Service$State) Enum.valueOf(Service$State.class, str);
    }

    public static Service$State[] values() {
        return (Service$State[]) f6732a.clone();
    }
}
