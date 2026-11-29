package com.oplus.drs.track.init;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"com/oplus/drs/track/init/PendingTrackEvent$EventType", "", "Lcom/oplus/drs/track/init/PendingTrackEvent$EventType;", "TRACK", "TRACK_TIMER_START", "TRACK_TIMER_END", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PendingTrackEvent$EventType {
    public static final PendingTrackEvent$EventType TRACK;
    public static final PendingTrackEvent$EventType TRACK_TIMER_END;
    public static final PendingTrackEvent$EventType TRACK_TIMER_START;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PendingTrackEvent$EventType[] f7817a;

    static {
        PendingTrackEvent$EventType pendingTrackEvent$EventType = new PendingTrackEvent$EventType("TRACK", 0);
        TRACK = pendingTrackEvent$EventType;
        PendingTrackEvent$EventType pendingTrackEvent$EventType2 = new PendingTrackEvent$EventType("TRACK_TIMER_START", 1);
        TRACK_TIMER_START = pendingTrackEvent$EventType2;
        PendingTrackEvent$EventType pendingTrackEvent$EventType3 = new PendingTrackEvent$EventType("TRACK_TIMER_END", 2);
        TRACK_TIMER_END = pendingTrackEvent$EventType3;
        f7817a = new PendingTrackEvent$EventType[]{pendingTrackEvent$EventType, pendingTrackEvent$EventType2, pendingTrackEvent$EventType3};
    }

    public static PendingTrackEvent$EventType valueOf(String str) {
        return (PendingTrackEvent$EventType) Enum.valueOf(PendingTrackEvent$EventType.class, str);
    }

    public static PendingTrackEvent$EventType[] values() {
        return (PendingTrackEvent$EventType[]) f7817a.clone();
    }
}
