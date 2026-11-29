package com.oplus.drs.rom.sdk.comm.router;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IpcChannelDispatcher$RtSendOutcome {
    public static final IpcChannelDispatcher$RtSendOutcome FALLBACK_FAILED;
    public static final IpcChannelDispatcher$RtSendOutcome FALLBACK_OK;
    public static final IpcChannelDispatcher$RtSendOutcome FAST_PATH_OK;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IpcChannelDispatcher$RtSendOutcome[] f7719a;

    static {
        IpcChannelDispatcher$RtSendOutcome ipcChannelDispatcher$RtSendOutcome = new IpcChannelDispatcher$RtSendOutcome("FAST_PATH_OK", 0);
        FAST_PATH_OK = ipcChannelDispatcher$RtSendOutcome;
        IpcChannelDispatcher$RtSendOutcome ipcChannelDispatcher$RtSendOutcome2 = new IpcChannelDispatcher$RtSendOutcome("FALLBACK_OK", 1);
        FALLBACK_OK = ipcChannelDispatcher$RtSendOutcome2;
        IpcChannelDispatcher$RtSendOutcome ipcChannelDispatcher$RtSendOutcome3 = new IpcChannelDispatcher$RtSendOutcome("FALLBACK_FAILED", 2);
        FALLBACK_FAILED = ipcChannelDispatcher$RtSendOutcome3;
        f7719a = new IpcChannelDispatcher$RtSendOutcome[]{ipcChannelDispatcher$RtSendOutcome, ipcChannelDispatcher$RtSendOutcome2, ipcChannelDispatcher$RtSendOutcome3};
    }

    public static IpcChannelDispatcher$RtSendOutcome valueOf(String str) {
        return (IpcChannelDispatcher$RtSendOutcome) Enum.valueOf(IpcChannelDispatcher$RtSendOutcome.class, str);
    }

    public static IpcChannelDispatcher$RtSendOutcome[] values() {
        return (IpcChannelDispatcher$RtSendOutcome[]) f7719a.clone();
    }
}
