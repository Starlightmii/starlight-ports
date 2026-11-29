package com.oplus.drs.core.upload.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class ChannelTaskRunner$TaskSubmitMode {
    public static final ChannelTaskRunner$TaskSubmitMode NEW_TASK;
    public static final ChannelTaskRunner$TaskSubmitMode YIELDED_CONTINUATION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ChannelTaskRunner$TaskSubmitMode[] f7610a;

    static {
        ChannelTaskRunner$TaskSubmitMode channelTaskRunner$TaskSubmitMode = new ChannelTaskRunner$TaskSubmitMode("NEW_TASK", 0);
        NEW_TASK = channelTaskRunner$TaskSubmitMode;
        ChannelTaskRunner$TaskSubmitMode channelTaskRunner$TaskSubmitMode2 = new ChannelTaskRunner$TaskSubmitMode("YIELDED_CONTINUATION", 1);
        YIELDED_CONTINUATION = channelTaskRunner$TaskSubmitMode2;
        f7610a = new ChannelTaskRunner$TaskSubmitMode[]{channelTaskRunner$TaskSubmitMode, channelTaskRunner$TaskSubmitMode2};
    }

    public static ChannelTaskRunner$TaskSubmitMode valueOf(String str) {
        return (ChannelTaskRunner$TaskSubmitMode) Enum.valueOf(ChannelTaskRunner$TaskSubmitMode.class, str);
    }

    public static ChannelTaskRunner$TaskSubmitMode[] values() {
        return (ChannelTaskRunner$TaskSubmitMode[]) f7610a.clone();
    }
}
