package com.oplus.drs.track.config;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/drs/track/config/TrackRouteConfigManager;", "", "Lcom/oplus/drs/track/config/TrackApiRouteType;", "itemType", "Lcom/oplus/drs/track/config/TrackApiRouteType;", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackRouteConfigManager {
    public static final TrackRouteConfigManager INSTANCE = new TrackRouteConfigManager();
    private static TrackApiRouteType itemType = TrackApiRouteType.DRS_REMOTE_IPC;

    public static TrackApiRouteType a() {
        return itemType;
    }

    public static void b(TrackApiRouteType type) {
        j.g(type, "type");
        itemType = type;
    }
}
