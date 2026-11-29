package com.oplus.threadtask;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ResultState {
    public static final ResultState FAIL;
    public static final ResultState SUCCESS;
    public static final ResultState TIMEOUT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ResultState[] f8353a;

    static {
        ResultState resultState = new ResultState(Constants.REPAIR_RESULT_SUCCESS, 0);
        SUCCESS = resultState;
        ResultState resultState2 = new ResultState("FAIL", 1);
        FAIL = resultState2;
        ResultState resultState3 = new ResultState("TIMEOUT", 2);
        TIMEOUT = resultState3;
        f8353a = new ResultState[]{resultState, resultState2, resultState3};
    }

    public static ResultState valueOf(String str) {
        return (ResultState) Enum.valueOf(ResultState.class, str);
    }

    public static ResultState[] values() {
        return (ResultState[]) f8353a.clone();
    }
}
