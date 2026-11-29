package com.oplus.drs.rom.sdk.comm.log;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class TrackLogger$Level {
    public static final TrackLogger$Level D;
    public static final TrackLogger$Level E;
    public static final TrackLogger$Level I;
    public static final TrackLogger$Level V;
    public static final TrackLogger$Level W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ TrackLogger$Level[] f7714a;

    static {
        TrackLogger$Level trackLogger$Level = new TrackLogger$Level("V", 0);
        V = trackLogger$Level;
        TrackLogger$Level trackLogger$Level2 = new TrackLogger$Level("D", 1);
        D = trackLogger$Level2;
        TrackLogger$Level trackLogger$Level3 = new TrackLogger$Level("I", 2);
        I = trackLogger$Level3;
        TrackLogger$Level trackLogger$Level4 = new TrackLogger$Level("W", 3);
        W = trackLogger$Level4;
        TrackLogger$Level trackLogger$Level5 = new TrackLogger$Level("E", 4);
        E = trackLogger$Level5;
        f7714a = new TrackLogger$Level[]{trackLogger$Level, trackLogger$Level2, trackLogger$Level3, trackLogger$Level4, trackLogger$Level5};
    }

    public static TrackLogger$Level valueOf(String str) {
        return (TrackLogger$Level) Enum.valueOf(TrackLogger$Level.class, str);
    }

    public static TrackLogger$Level[] values() {
        return (TrackLogger$Level[]) f7714a.clone();
    }
}
