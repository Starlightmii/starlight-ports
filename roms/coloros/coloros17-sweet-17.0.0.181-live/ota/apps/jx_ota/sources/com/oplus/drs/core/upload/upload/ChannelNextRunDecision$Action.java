package com.oplus.drs.core.upload.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ChannelNextRunDecision$Action {
    public static final ChannelNextRunDecision$Action DELAY_RETRY;
    public static final ChannelNextRunDecision$Action IMMEDIATE_FOLLOW_UP;
    public static final ChannelNextRunDecision$Action IMMEDIATE_RETRY;
    public static final ChannelNextRunDecision$Action NONE;
    public static final ChannelNextRunDecision$Action STOP_RETRY;
    public static final ChannelNextRunDecision$Action WAIT_FOR_RECOVERY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ChannelNextRunDecision$Action[] f7609a;

    static {
        ChannelNextRunDecision$Action channelNextRunDecision$Action = new ChannelNextRunDecision$Action("NONE", 0);
        NONE = channelNextRunDecision$Action;
        ChannelNextRunDecision$Action channelNextRunDecision$Action2 = new ChannelNextRunDecision$Action("IMMEDIATE_FOLLOW_UP", 1);
        IMMEDIATE_FOLLOW_UP = channelNextRunDecision$Action2;
        ChannelNextRunDecision$Action channelNextRunDecision$Action3 = new ChannelNextRunDecision$Action("IMMEDIATE_RETRY", 2);
        IMMEDIATE_RETRY = channelNextRunDecision$Action3;
        ChannelNextRunDecision$Action channelNextRunDecision$Action4 = new ChannelNextRunDecision$Action("DELAY_RETRY", 3);
        DELAY_RETRY = channelNextRunDecision$Action4;
        ChannelNextRunDecision$Action channelNextRunDecision$Action5 = new ChannelNextRunDecision$Action("WAIT_FOR_RECOVERY", 4);
        WAIT_FOR_RECOVERY = channelNextRunDecision$Action5;
        ChannelNextRunDecision$Action channelNextRunDecision$Action6 = new ChannelNextRunDecision$Action("STOP_RETRY", 5);
        STOP_RETRY = channelNextRunDecision$Action6;
        f7609a = new ChannelNextRunDecision$Action[]{channelNextRunDecision$Action, channelNextRunDecision$Action2, channelNextRunDecision$Action3, channelNextRunDecision$Action4, channelNextRunDecision$Action5, channelNextRunDecision$Action6};
    }

    public static ChannelNextRunDecision$Action valueOf(String str) {
        return (ChannelNextRunDecision$Action) Enum.valueOf(ChannelNextRunDecision$Action.class, str);
    }

    public static ChannelNextRunDecision$Action[] values() {
        return (ChannelNextRunDecision$Action[]) f7609a.clone();
    }
}
