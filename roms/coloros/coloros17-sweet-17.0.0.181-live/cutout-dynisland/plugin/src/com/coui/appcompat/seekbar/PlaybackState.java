package com.coui.appcompat.seekbar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackState {
    public static final PlaybackState b;
    public static final PlaybackState c;
    public static final PlaybackState d;
    public static final PlaybackState e;
    public static final PlaybackState f;
    public static final /* synthetic */ PlaybackState[] g;

    static {
        PlaybackState playbackState = new PlaybackState("IDLE", 0);
        b = playbackState;
        PlaybackState playbackState2 = new PlaybackState("LOADING_INITIAL", 1);
        c = playbackState2;
        PlaybackState playbackState3 = new PlaybackState("PLAYING", 2);
        d = playbackState3;
        PlaybackState playbackState4 = new PlaybackState("PAUSED", 3);
        e = playbackState4;
        PlaybackState playbackState5 = new PlaybackState("LOADING_BUFFERING", 4);
        f = playbackState5;
        PlaybackState[] playbackStateArr = {playbackState, playbackState2, playbackState3, playbackState4, playbackState5};
        g = playbackStateArr;
        kotlin.enums.a.a(playbackStateArr);
    }

    public static PlaybackState valueOf(String str) {
        return (PlaybackState) Enum.valueOf(PlaybackState.class, str);
    }

    public static PlaybackState[] values() {
        return (PlaybackState[]) g.clone();
    }
}
