package com.oplus.drs.core.message.processor;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessResult$Status {
    public static final ProcessResult$Status COMPLETE;
    public static final ProcessResult$Status CONTINUE;
    public static final ProcessResult$Status FAILED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ProcessResult$Status[] f7489a;

    static {
        ProcessResult$Status processResult$Status = new ProcessResult$Status("CONTINUE", 0);
        CONTINUE = processResult$Status;
        ProcessResult$Status processResult$Status2 = new ProcessResult$Status("COMPLETE", 1);
        COMPLETE = processResult$Status2;
        ProcessResult$Status processResult$Status3 = new ProcessResult$Status(Constants.REPAIR_RESULT_FAILED, 2);
        FAILED = processResult$Status3;
        f7489a = new ProcessResult$Status[]{processResult$Status, processResult$Status2, processResult$Status3};
    }

    public static ProcessResult$Status valueOf(String str) {
        return (ProcessResult$Status) Enum.valueOf(ProcessResult$Status.class, str);
    }

    public static ProcessResult$Status[] values() {
        return (ProcessResult$Status[]) f7489a.clone();
    }
}
