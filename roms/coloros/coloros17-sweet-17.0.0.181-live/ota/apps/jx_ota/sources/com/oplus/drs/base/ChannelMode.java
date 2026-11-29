package com.oplus.drs.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ChannelMode {
    public static final ChannelMode DRS;
    public static final ChannelMode STANDALONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ChannelMode[] f7372a;

    static {
        ChannelMode channelMode = new ChannelMode("DRS", 0);
        DRS = channelMode;
        ChannelMode channelMode2 = new ChannelMode("STANDALONE", 1);
        STANDALONE = channelMode2;
        f7372a = new ChannelMode[]{channelMode, channelMode2};
    }

    public static ChannelMode valueOf(String str) {
        return (ChannelMode) Enum.valueOf(ChannelMode.class, str);
    }

    public static ChannelMode[] values() {
        return (ChannelMode[]) f7372a.clone();
    }
}
