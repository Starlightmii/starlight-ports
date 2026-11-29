package com.oplus.drs.track.init;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[InitState.values().length];
        iArr[InitState.READY.ordinal()] = 1;
        iArr[InitState.FAILED.ordinal()] = 2;
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[PendingTrackEvent$EventType.values().length];
        iArr2[PendingTrackEvent$EventType.TRACK.ordinal()] = 1;
        iArr2[PendingTrackEvent$EventType.TRACK_TIMER_START.ordinal()] = 2;
        iArr2[PendingTrackEvent$EventType.TRACK_TIMER_END.ordinal()] = 3;
        $EnumSwitchMapping$1 = iArr2;
    }
}
