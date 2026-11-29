package ob;

import com.oplus.drs.track.config.TrackApiRouteType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[TrackApiRouteType.values().length];
        iArr[TrackApiRouteType.PREV_TRACK_API.ordinal()] = 1;
        iArr[TrackApiRouteType.DRS_REMOTE_IPC.ordinal()] = 2;
        iArr[TrackApiRouteType.DRS_LOCAL_IPC.ordinal()] = 3;
        iArr[TrackApiRouteType.DRS_LOCAL_DIRECT.ordinal()] = 4;
        $EnumSwitchMapping$0 = iArr;
    }
}
