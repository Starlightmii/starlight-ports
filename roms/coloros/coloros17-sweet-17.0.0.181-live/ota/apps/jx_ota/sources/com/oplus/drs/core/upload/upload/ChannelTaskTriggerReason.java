package com.oplus.drs.core.upload.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ChannelTaskTriggerReason {
    public static final ChannelTaskTriggerReason APP_STARTUP;
    public static final ChannelTaskTriggerReason BACKGROUND_FLUSH;
    public static final ChannelTaskTriggerReason DEBUG_TRIGGER;
    public static final ChannelTaskTriggerReason ENV_RECOVERED;
    public static final ChannelTaskTriggerReason FOLLOW_UP;
    public static final ChannelTaskTriggerReason MANUAL_TRIGGER;
    public static final ChannelTaskTriggerReason NR_PERIODIC;
    public static final ChannelTaskTriggerReason PSEUDO_PERIODIC;
    public static final ChannelTaskTriggerReason REALTIME_INGEST;
    public static final ChannelTaskTriggerReason SCHEDULED_RETRY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ChannelTaskTriggerReason[] f7612a;

    static {
        ChannelTaskTriggerReason channelTaskTriggerReason = new ChannelTaskTriggerReason("APP_STARTUP", 0);
        APP_STARTUP = channelTaskTriggerReason;
        ChannelTaskTriggerReason channelTaskTriggerReason2 = new ChannelTaskTriggerReason("REALTIME_INGEST", 1);
        REALTIME_INGEST = channelTaskTriggerReason2;
        ChannelTaskTriggerReason channelTaskTriggerReason3 = new ChannelTaskTriggerReason("FOLLOW_UP", 2);
        FOLLOW_UP = channelTaskTriggerReason3;
        ChannelTaskTriggerReason channelTaskTriggerReason4 = new ChannelTaskTriggerReason("PSEUDO_PERIODIC", 3);
        PSEUDO_PERIODIC = channelTaskTriggerReason4;
        ChannelTaskTriggerReason channelTaskTriggerReason5 = new ChannelTaskTriggerReason("NR_PERIODIC", 4);
        NR_PERIODIC = channelTaskTriggerReason5;
        ChannelTaskTriggerReason channelTaskTriggerReason6 = new ChannelTaskTriggerReason("ENV_RECOVERED", 5);
        ENV_RECOVERED = channelTaskTriggerReason6;
        ChannelTaskTriggerReason channelTaskTriggerReason7 = new ChannelTaskTriggerReason("BACKGROUND_FLUSH", 6);
        BACKGROUND_FLUSH = channelTaskTriggerReason7;
        ChannelTaskTriggerReason channelTaskTriggerReason8 = new ChannelTaskTriggerReason("SCHEDULED_RETRY", 7);
        SCHEDULED_RETRY = channelTaskTriggerReason8;
        ChannelTaskTriggerReason channelTaskTriggerReason9 = new ChannelTaskTriggerReason("DEBUG_TRIGGER", 8);
        DEBUG_TRIGGER = channelTaskTriggerReason9;
        ChannelTaskTriggerReason channelTaskTriggerReason10 = new ChannelTaskTriggerReason("MANUAL_TRIGGER", 9);
        MANUAL_TRIGGER = channelTaskTriggerReason10;
        f7612a = new ChannelTaskTriggerReason[]{channelTaskTriggerReason, channelTaskTriggerReason2, channelTaskTriggerReason3, channelTaskTriggerReason4, channelTaskTriggerReason5, channelTaskTriggerReason6, channelTaskTriggerReason7, channelTaskTriggerReason8, channelTaskTriggerReason9, channelTaskTriggerReason10};
    }

    public static ChannelTaskTriggerReason valueOf(String str) {
        return (ChannelTaskTriggerReason) Enum.valueOf(ChannelTaskTriggerReason.class, str);
    }

    public static ChannelTaskTriggerReason[] values() {
        return (ChannelTaskTriggerReason[]) f7612a.clone();
    }
}
