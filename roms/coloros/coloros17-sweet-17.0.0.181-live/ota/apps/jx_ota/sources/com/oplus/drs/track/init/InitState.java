package com.oplus.drs.track.init;

import com.oplus.thirdkit.sdk.util.Constants;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/drs/track/init/InitState;", "", "NOT_STARTED", "IN_PROGRESS", "READY", Constants.REPAIR_RESULT_FAILED, "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InitState {
    public static final InitState FAILED;
    public static final InitState IN_PROGRESS;
    public static final InitState NOT_STARTED;
    public static final InitState READY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ InitState[] f7816a;

    static {
        InitState initState = new InitState("NOT_STARTED", 0);
        NOT_STARTED = initState;
        InitState initState2 = new InitState("IN_PROGRESS", 1);
        IN_PROGRESS = initState2;
        InitState initState3 = new InitState("READY", 2);
        READY = initState3;
        InitState initState4 = new InitState(Constants.REPAIR_RESULT_FAILED, 3);
        FAILED = initState4;
        f7816a = new InitState[]{initState, initState2, initState3, initState4};
    }

    public static InitState valueOf(String str) {
        return (InitState) Enum.valueOf(InitState.class, str);
    }

    public static InitState[] values() {
        return (InitState[]) f7816a.clone();
    }
}
