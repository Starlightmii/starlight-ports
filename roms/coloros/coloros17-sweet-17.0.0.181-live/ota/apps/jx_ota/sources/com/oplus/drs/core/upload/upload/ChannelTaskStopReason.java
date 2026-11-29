package com.oplus.drs.core.upload.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ChannelTaskStopReason {
    public static final ChannelTaskStopReason ALL_DATA_UPLOADED;
    public static final ChannelTaskStopReason ENV_ERROR;
    public static final ChannelTaskStopReason TASK_COMPLETED;
    public static final ChannelTaskStopReason TASK_YIELDED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ChannelTaskStopReason[] f7611a;

    static {
        ChannelTaskStopReason channelTaskStopReason = new ChannelTaskStopReason("ALL_DATA_UPLOADED", 0);
        ALL_DATA_UPLOADED = channelTaskStopReason;
        ChannelTaskStopReason channelTaskStopReason2 = new ChannelTaskStopReason("ENV_ERROR", 1);
        ENV_ERROR = channelTaskStopReason2;
        ChannelTaskStopReason channelTaskStopReason3 = new ChannelTaskStopReason("TASK_YIELDED", 2);
        TASK_YIELDED = channelTaskStopReason3;
        ChannelTaskStopReason channelTaskStopReason4 = new ChannelTaskStopReason("TASK_COMPLETED", 3);
        TASK_COMPLETED = channelTaskStopReason4;
        f7611a = new ChannelTaskStopReason[]{channelTaskStopReason, channelTaskStopReason2, channelTaskStopReason3, channelTaskStopReason4};
    }

    public static ChannelTaskStopReason valueOf(String str) {
        return (ChannelTaskStopReason) Enum.valueOf(ChannelTaskStopReason.class, str);
    }

    public static ChannelTaskStopReason[] values() {
        return (ChannelTaskStopReason[]) f7611a.clone();
    }
}
