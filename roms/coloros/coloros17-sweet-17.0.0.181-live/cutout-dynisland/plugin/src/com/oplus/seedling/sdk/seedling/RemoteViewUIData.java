package com.oplus.seedling.sdk.seedling;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteViewUIData {
    private final Map<String, String> extraMap;
    private final Map<String, RemoteViewImage> imageDataMap;
    private final Map<String, RemoteViewProgress> progressDataMap;
    private final Map<String, RemoteViewText> textDataMap;
    private final String version;

    public RemoteViewUIData(String str, Map<String, RemoteViewText> map, Map<String, RemoteViewImage> map2, Map<String, RemoteViewProgress> map3, Map<String, String> map4) {
        this.version = str;
        this.textDataMap = map;
        this.imageDataMap = map2;
        this.progressDataMap = map3;
        this.extraMap = map4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteViewUIData copy$default(RemoteViewUIData remoteViewUIData, String str, Map map, Map map2, Map map3, Map map4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteViewUIData.version;
        }
        if ((i & 2) != 0) {
            map = remoteViewUIData.textDataMap;
        }
        if ((i & 4) != 0) {
            map2 = remoteViewUIData.imageDataMap;
        }
        if ((i & 8) != 0) {
            map3 = remoteViewUIData.progressDataMap;
        }
        if ((i & 16) != 0) {
            map4 = remoteViewUIData.extraMap;
        }
        Map map5 = map4;
        Map map6 = map2;
        return remoteViewUIData.copy(str, map, map6, map3, map5);
    }

    public final String component1() {
        return this.version;
    }

    public final Map<String, RemoteViewText> component2() {
        return this.textDataMap;
    }

    public final Map<String, RemoteViewImage> component3() {
        return this.imageDataMap;
    }

    public final Map<String, RemoteViewProgress> component4() {
        return this.progressDataMap;
    }

    public final Map<String, String> component5() {
        return this.extraMap;
    }

    public final RemoteViewUIData copy(String str, Map<String, RemoteViewText> map, Map<String, RemoteViewImage> map2, Map<String, RemoteViewProgress> map3, Map<String, String> map4) {
        return new RemoteViewUIData(str, map, map2, map3, map4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteViewUIData)) {
            return false;
        }
        RemoteViewUIData remoteViewUIData = (RemoteViewUIData) obj;
        return Intrinsics.areEqual(this.version, remoteViewUIData.version) && Intrinsics.areEqual(this.textDataMap, remoteViewUIData.textDataMap) && Intrinsics.areEqual(this.imageDataMap, remoteViewUIData.imageDataMap) && Intrinsics.areEqual(this.progressDataMap, remoteViewUIData.progressDataMap) && Intrinsics.areEqual(this.extraMap, remoteViewUIData.extraMap);
    }

    public final Map<String, String> getExtraMap() {
        return this.extraMap;
    }

    public final Map<String, RemoteViewImage> getImageDataMap() {
        return this.imageDataMap;
    }

    public final Map<String, RemoteViewProgress> getProgressDataMap() {
        return this.progressDataMap;
    }

    public final Map<String, RemoteViewText> getTextDataMap() {
        return this.textDataMap;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, RemoteViewText> map = this.textDataMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, RemoteViewImage> map2 = this.imageDataMap;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, RemoteViewProgress> map3 = this.progressDataMap;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.extraMap;
        return iHashCode4 + (map4 != null ? map4.hashCode() : 0);
    }

    public String toString() {
        return "RemoteViewUIData(version=" + this.version + ", textDataMap=" + this.textDataMap + ", imageDataMap=" + this.imageDataMap + ", progressDataMap=" + this.progressDataMap + ", extraMap=" + this.extraMap + ")";
    }

    public /* synthetic */ RemoteViewUIData(String str, Map map, Map map2, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : map2, (i & 8) != 0 ? null : map3, (i & 16) != 0 ? null : map4);
    }
}
